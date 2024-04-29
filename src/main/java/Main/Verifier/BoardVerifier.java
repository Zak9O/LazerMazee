package Main.Verifier;

import Main.Boards.*;
import Main.Orientations.*;
import Main.Pieces.*;
import Main.Board;
import Main.Orientations.Orientation;
import Main.Pieces.LaserPiece;
import Main.Pieces.NotATokenPiece;
import Main.Pieces.Piece;
import Main.Pieces.TargetAndMirror;

import Main.Pieces.Types.Area;
import Main.Pieces.Types.NotATokenPiece;
import Main.Point;
import Main.Shapes.LineSegments;

import Main.Point;
import java.util.ArrayList;
import java.util.List;

import static Main.GameMode.SandboxMode;
import static Main.GameMode.StandardMode;
import static Main.Verifier.VerificationStatusCode.*;

public class BoardVerifier {

    private final Board configuration;
    private final int targetsToHit;
    private final List<LaserShot> laserShots;
    private final List<LaserFragment> fragments;
    private final List<Piece> piecesHitByLaser;
    private int stepCount;

    public BoardVerifier(Board configuration, int targetsToHit) {
        this.configuration = configuration;
        this.targetsToHit = targetsToHit;
        laserShots = new ArrayList<>();
        fragments = new ArrayList<>();
        piecesHitByLaser = new ArrayList<>();
        stepCount = 0;
    }

    private static VerificationStatusCode compareStatusCodes(VerificationStatusCode pathVerificationStatusCode, VerificationStatusCode expandLaserStatusCode) {
        return pathVerificationStatusCode == VerificationStatusCode.Ok ? expandLaserStatusCode : pathVerificationStatusCode;
    }

    public VerificationResult verifyConfiguration() {
        LaserShot shot = shootLaser();
        if (shot == null) return new VerificationResult(NoLaserPiece, null);

        VerificationStatusCode expandLaserStatusCode = expandLaser(shot);

        Laser laser = new Laser(fragments.toArray(new LaserFragment[0]));

        if (expandLaserStatusCode != Ok) return new VerificationResult(expandLaserStatusCode, laser);

        if (expandLaserStatusCode != Ok)
            return new VerificationResult(expandLaserStatusCode, laser);

        VerificationStatusCode pathVerificationStatusCode = verifyPath();

        VerificationStatusCode result = compareStatusCodes(pathVerificationStatusCode, expandLaserStatusCode);

        return new VerificationResult(result, laser);
    }

    private static VerificationStatusCode compareStatusCodes(VerificationStatusCode pathVerificationStatusCode, VerificationStatusCode expandLaserStatusCode) {
        return pathVerificationStatusCode == Ok ? expandLaserStatusCode : pathVerificationStatusCode;
    }

    private VerificationStatusCode verifyPath() {
        int targetsHit = 0;

        List<Piece> pieces = configuration.getPiecesOnBoard();

        if (isDesignatedTargetPieceNotHit(pieces)) return VerificationStatusCode.DesignatedTargetNotHit;

        for (Piece piece : pieces) {
            if (piece instanceof TargetAndMirror targetPiece) {
                if (targetPiece.isTargetHitByLaser()) {
                    targetsHit += 1;
                }
                targetPiece.resetIsTargetHitByLaser();
            }

            if (isTokenNotHit(piece)) return NotAllTokensHit;
        }

        if (targetsHit != this.targetsToHit) return NotAllTargetsHit;

        return Ok;
    }

    private boolean isDesignatedTargetPieceNotHit(List<Piece> pieces) {
        return pieces.stream().filter(piece -> piece instanceof TargetAndMirror targetAndMirror && targetAndMirror.getIsTarget()).anyMatch(piece -> {
            var target = (TargetAndMirror) piece;
            return !target.isTargetHitByLaser();
        });
    }

    private boolean isTokenNotHit(Piece piece) {
        if (piece instanceof NotATokenPiece) return false;
        return piecesHitByLaser.stream().noneMatch(arrayPiece -> piece == arrayPiece);
    }

    private void setInitialValuesOfAttributes(LaserShot shot) {
        laserShots.add(shot);
        LaserFragment initialFragment = new LaserFragment(0);
        initialFragment.addLaser(shot);
        recordHistory(shot);
    }

    private LaserShot shootLaser() {
        LaserPiece laserPiece = (LaserPiece) configuration.findFirstPiece(LaserPiece.class);
        if (laserPiece == null) return null;
        Orientation orientation = configuration.getOrientationOf(laserPiece);
        Point coordinates = configuration.getLasersFirstPosition(laserPiece);

        return new LaserShot(coordinates, orientation, 0);
    }

    private VerificationStatusCode expandLaser(LaserShot shot) {
        setInitialValuesOfAttributes(shot);

        List<VerificationStatusCode> resultOfLasers = new ArrayList<>();

        while (lasersAreMoving()) {
            VerificationStatusCode statusCode = executeStep();
            if (statusCode != VerificationStatusCode.Ok) resultOfLasers.add(statusCode);
            stepCount++;
        }

        boolean didALaserCrash = !(resultOfLasers.isEmpty());
        if (didALaserCrash) {
            return resultOfLasers.get(0);
        }

        return Ok;
    }

    private boolean lasersAreMoving() {
        return laserShots.stream().anyMatch(LaserShot::isMoving);
    }

    private VerificationStatusCode executeStep() {
        List<LaserShot> newLaserShots = new ArrayList<>();
        for (LaserShot laserShot : laserShots) {
            if (!laserShot.isMoving()) continue;

            laserShot.moveLaserShot();
            recordHistory(laserShot);

            if (isOutOfBounds(laserShot)) {
                laserShot.stop();
                return LaserOutOfBounds;
            }

            if (configuration.isPieceHit(laserShot)) {
                VerificationStatusCode result = pieceHit(laserShot, newLaserShots);
                if (result != Ok) return result;
            }
        }
        laserShots.addAll(newLaserShots);
        return Ok;
    }

    private VerificationStatusCode pieceHit(LaserShot laserShot, List<LaserShot> newLaserShots) {
        Piece piece = configuration.getPiece(laserShot.getCoordinates());
        laserShot.setMostRecentlyHitPiece(piece);

        piecesHitByLaser.add(piece);

        Orientation[] orientations = configuration.getResultOfHit(piece, laserShot);

        if (orientations == null) {
            laserShot.stop();
            return LaserCrashedIntoPiece;
        } else if (orientations.length == 0) laserShot.stop();
        else if (orientations.length == 1) laserShot.setOrientation(orientations[0]);
        else {
            for (Orientation orientation : orientations) {
                createNewLaserShot(laserShot, newLaserShots, orientation);
            }
        }
        return Ok;
    }

    private void createNewLaserShot(LaserShot laserShot, List<LaserShot> newLaserShots, Orientation orientation) {
        if (laserShot.getOrientation() != orientation) {
            LaserShot newShot = new LaserShot(laserShot.getCoordinates(), orientation, createNewLaserFragmentId());
            newLaserShots.add(newShot);
            recordHistory(newShot);
        }
    }

    private int createNewLaserFragmentId() {
        return fragments.size();
    }

    private void recordHistory(LaserShot laserShot) {
        try {
            fragments.get(laserShot.laserFragmentId).addLaser(laserShot);
        } catch (IndexOutOfBoundsException ignore) {
            LaserFragment fragment = new LaserFragment(stepCount);
            fragment.addLaser(laserShot);
            fragments.add(fragment);
        }
    }


    private boolean isOutOfBounds(LaserShot shot) {
        return configuration.isOutOfBounds(shot.getCoordinates());
    }

}
