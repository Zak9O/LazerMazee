package Main.Verifier;

import Main.Boards.*;
import Main.Orientations.*;
import Main.Pieces.*;

import Main.Point;
import Main.Shapes.LineSegment;

import java.util.ArrayList;
import java.util.List;

import static Main.GameMode.SandboxMode;
import static Main.GameMode.StandardMode;
import static Main.Verifier.VerificationStatusCode.*;

public class BoardVerifier {


    public BoardVerifier(Board configuration, int targetsToHit) {
        this.configuration = configuration;
        this.targetsToHit = targetsToHit;
        laserShots = new ArrayList<>();
        fragments = new ArrayList<>();
        piecesHitByLaser = new ArrayList<>();
        stepCount = 0;
    }

    private final Board configuration;

    private final int targetsToHit;

    private final List<LaserShot> laserShots;

    private final List<LaserFragment> fragments;

    private final List<Piece> piecesHitByLaser;

    private int stepCount;

    public VerificationResult verifyConfiguration() {
        LaserShot shot = shootLaser();
        if (shot == null) return new VerificationResult(NoLaserPiece, null);

        VerificationStatusCode expandLaserStatusCode = expandLaser(shot);

        Laser laser = new Laser(fragments.toArray(new LaserFragment[0]));

        if (expandLaserStatusCode != Ok) return new VerificationResult(expandLaserStatusCode, laser);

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

        for (Piece piece : pieces) {
            if (piece instanceof TargetAndMirror targetPiece) {

                if (targetPiece.getIsTarget() && targetPiece.isTargetHitByLaser()) {
                    targetsHit += 1;
                }
                targetPiece.resetIsTargetHitByLaser();
            }

            if (isTokenNotHit(piece)) return NotAllTokensHit;
        }

        if (targetsHit != this.targetsToHit) return NotAllTargetsHit;

        return Ok;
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

            if (isPieceHit(laserShot)) {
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

        Orientation[] orientations = getResultOfHit(piece, laserShot);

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

    private Orientation[] getResultOfHit(Piece piece, LaserShot laserShot) {
        //TODO this is bad again, we should not care about type of board
        if (configuration instanceof SandboxBoard) {

            //TODO also bad, we should not care about type of piece
            if (piece instanceof Area) {
                return piece.hitByLaser(SandboxMode, null, laserShot.getOrientation(), null);
            }

            LineSegment side = ((SandboxBoard) configuration).determineHitSide(piece, laserShot);

            return piece.hitByLaser(SandboxMode, side.getType(), laserShot.getOrientation(), side.getOrientation());
        }

        return piece.hitByLaser(StandardMode, laserShot.getOrientation(), configuration.getOrientationOf(piece));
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

    private boolean isPieceHit(LaserShot shot) {
        Piece piece = configuration.getPiece(shot.getCoordinates());

        //TODO this is bad, we should not care about type of board
        if (configuration instanceof SandboxBoard) {
            boolean isPieceHit = ((SandboxBoard) configuration).isPieceHitboxHit(shot.getCoordinates());
            boolean wasPieceJustHit = (piece == shot.getMostRecentlyHitPiece());
            
            return isPieceHit & !wasPieceJustHit | piece instanceof Area;
        }

        return piece != null;
    }

    private boolean isOutOfBounds(LaserShot shot) {
        return configuration.isOutOfBounds(shot.getCoordinates());
    }
}
