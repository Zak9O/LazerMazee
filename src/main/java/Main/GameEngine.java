package Main;

import Main.Level.Level;
import Main.Pieces.BeamSplitter;
import Main.Pieces.LaserPiece;
import Main.Pieces.Piece;
import Main.Pieces.TargetAndMirror;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

import static Main.LaserTracker.addLaserTrackers;
import static Main.Main.printArrayList;

public class GameEngine {
    
    private Level level;
    private Board board;
    private List<Piece> inventory;

    private final ArrayList<LaserShot> laserTracker=new ArrayList<>();

    private int tokensHit=0;
    private int targetsHit=0;

    public void printLaserTracker() {

        for (int i = 0; i < getLaserTracker().size(); i++) {
            System.out.println("LaserShot" + (i + 1) );
            printArrayList(getLaserTracker().get(i).getLaserTracker());
        }
        resetTracker();
    }

    public void resetTracker() {
        laserTracker.clear();
    }



    private ArrayList<LaserShot> getLaserTracker() {
        return laserTracker;
    }
    public void addlaserTolaserTracker (LaserShot laser){
        laserTracker.add(laser);
    }


    public LaserStatusCode isSolutionCorrect(Board configuration, LaserShot initlaser) {


        LaserTracker lasertracker = shootLaser(configuration, initlaser);

        LaserTracker lasertracker1 = wereAllTargetsAndTokensHit(configuration, lasertracker);


        return findStatusCodeFromTracker(lasertracker1);

    }

    private LaserStatusCode findStatusCodeFromTracker(LaserTracker laserTracker) {

        LaserStatusCode statusCode;

        if (laserTracker.DidINotSpawn()) {
            statusCode = LaserStatusCode.BroINeverSpawned;

        } else if (laserTracker.DidIHitwall()) {
            statusCode = LaserStatusCode.LaserHitsWall;

        } else if (laserTracker.DidICrash()) {
            statusCode = LaserStatusCode.LaserHitsCrashableSideOfPiece;

        } else if (!laserTracker.WereAllTargetsHit()) {
            statusCode = LaserStatusCode.NotAllTargetsWasHit;

        } else if (!laserTracker.WereAllTokensHit()) {
            statusCode = LaserStatusCode.NotAllTokensWasHit;
        } else {
            statusCode = LaserStatusCode.LevelSolved;
        }

        return statusCode;
    }

    private LaserTracker shootLaser(Board configuration, LaserShot initlaser) {

        LaserShot laser = initlaser;

        LaserTracker lasertracker = new LaserTracker();

        if (initlaser == null) {
            //change laser init, so the laser piece and its coordinate is in the game engine class.
            laser = initializeLaser(configuration);

            if (laser==null) {

                lasertracker.setDidINotSpawn(true);

                return lasertracker;
            }
        }

        //add laser movement to tracker
        laser.addPointToTracker(laser.getCoordinates());

        //testing walls
        int walls = configuration.getLengthOfBoard();
        if (DoesLaserHitWall(laser.getCoordinates(), walls)) {
            System.out.println("I hit a wall");
            addlaserTolaserTracker (laser);

            lasertracker.setDidIHitwall(true);
            return lasertracker;
        }


        //testing pieces
        Piece piece = configuration.getPiece(laser.getCoordinates());

        if (piece == null) {
            laser.setCoordinates(calculateNextLaserPosition(laser));
            return shootLaser(configuration, laser);
        }


        System.out.println("I hit a piece");
        //same piece can be hit multiple times, so this is guarded
        if (piece.notHitByLaserYet) {
            this.tokensHit +=1;
        }

        if (piece instanceof BeamSplitter) {

            LaserShot laser_second = piece.isHit(configuration.getOrientationOf(piece),laser);

            laser.setCoordinates(calculateNextLaserPosition(laser));
            laser_second.setCoordinates(calculateNextLaserPosition(laser_second));

            return addLaserTrackers(shootLaser(configuration,laser), shootLaser(configuration,laser_second));
        }


        laser = piece.isHit(configuration.getOrientationOf(piece),laser);

        if (laser.getDidICrash()) {
            System.out.println("crashed");
            addlaserTolaserTracker (laser);

            lasertracker.setDidICrash(true);
            return lasertracker;
        }

        System.out.println("hit acceptable side");


        if (piece instanceof TargetAndMirror && ((TargetAndMirror) piece).AmIATarget && ((TargetAndMirror) piece).WasMyTargetHitByLaser) {
            this.targetsHit += 1;
            addlaserTolaserTracker (laser);
            return lasertracker;
        }

        laser.setCoordinates(calculateNextLaserPosition(laser));
        return shootLaser(configuration, laser);
    }




    private LaserTracker wereAllTargetsAndTokensHit (Board configuration,LaserTracker laserTracker) {

        int TokensToBeHit=0;
        int TargetsToBeHit=0;

        for (int i = 0; i < configuration.getLengthOfBoard(); i++) {
            for (int j = 0; j < configuration.getLengthOfBoard(); j++) {
                Piece piece = configuration.getPiece(j, i);

                if (piece != null) {
                    TokensToBeHit += 1;

                    if (piece instanceof TargetAndMirror && (((TargetAndMirror) piece).AmIATarget))
                        TargetsToBeHit += 1;
                }
            }
        }
        
        if (TokensToBeHit==this.tokensHit+1) {
            laserTracker.setWereAllTokensHit(true);

        }

        if (TargetsToBeHit==this.targetsHit) {
            laserTracker.setWereAllTargetsHit(true);
        }

        System.out.println("\ntargets that was hit: " + targetsHit);
        System.out.println("tokens that was hit: " + (tokensHit+1));

        System.out.println("targets expected to be hit "+TargetsToBeHit);
        System.out.println("tokens expected to be hit "+TokensToBeHit);

        System.out.println("\n");


        targetsHit=0;
        tokensHit=0;

        return laserTracker;
    }

    
    private boolean DoesLaserHitWall(Point coordinates, int size) {
        return (coordinates.x >= size || coordinates.x < 0 || coordinates.y >= size || coordinates.y < 0 );
    }

    private LaserShot initializeLaser(Board configuration) {

        LaserPiece LaserPiece = configuration.tryFindLaserPiece();

        if ( LaserPiece == null) {
            return null;
        }

        Orientation orientation = configuration.getOrientationOf(LaserPiece);
        Point coordinates = configuration.positionOfPiece(LaserPiece);

        LaserShot laser = new LaserShot();
        laser.setOrientation(orientation);
        laser.setCoordinates(coordinates);
        laser.setCoordinates(calculateNextLaserPosition(laser));

        return laser;

    }


    private Point calculateNextLaserPosition(LaserShot laser) {

        int x = laser.getCoordinates().x + (int) Math.cos(Math.toRadians(laser.getOrientation().getDegrees()));
        int y =  laser.getCoordinates().y + (int) Math.sin(Math.toRadians(laser.getOrientation().getDegrees()));

        return new Point(x,y);

    }








    public Level getLevel() {
        return level;
    }

    public void setLevel(Level level) {
        this.level = level;
    }

    public Board getBoard() {
        return board;
    }

    public List<Piece> getInventory() {
        return inventory;
    }

    public void setInventory(List<Piece> inventory) {
        this.inventory = inventory;
    }

}
