package Main;

import Main.Pieces.LaserPiece;
import Main.Pieces.Piece;
import Main.Pieces.TargetPiece;

import java.awt.*;
import java.util.List;

public class GameEngine {
    
    private Level level;
    private Board board;
    private List<Piece> inventory;

    private int tokensHit=0;
    private int targetsHit=0;



    public boolean isSolutionCorrect(Board configuration, Laser initlaser) {




        return shootLaser(configuration, initlaser) & wereAllTargetsAndTokensHit(configuration);
        
        
    }

    private boolean shootLaser(Board configuration, Laser initlaser) {

        Laser laser = initlaser;

        if (initlaser == null) {
            laser = initializeLaser(configuration);

            if (laser==null) {
                return false;
            }
        }

        System.out.println(laser.coordinates.x + " " + laser.coordinates.y);

        //testing walls
        int walls = configuration.getLengthOfBoard();
        if (DoesLaserHitWall(laser.coordinates, walls)) {
            return false;
        }


        //testing pieces
        Piece piece = configuration.getPiece(laser.coordinates);

        if (piece == null) {
            laser.setCoordinates(calculateNextLaserPosition(laser));
            return shootLaser(configuration, laser);
        }

        else {
            System.out.println("I hit a piece");

            //same piece can be hit multiple times, so this is guarded
            if (piece.notHitByLaserYet) {
                this.tokensHit +=1;
            }
            
            laser = piece.isHit(configuration.getOrientationOf(piece),laser);

            if (laser.DidICrash) {
                System.out.println("crashed");
                return false;

            } else if (!laser.DidICrash) {
                System.out.println("hit acceptable side");

                if (piece instanceof TargetPiece && ((TargetPiece) piece).AmIATarget && ((TargetPiece) piece).WasMyTargetHitByLaser) {
                    this.targetsHit +=1;
                    return true;
                }

                laser.setCoordinates(calculateNextLaserPosition(laser));
                return shootLaser(configuration, laser);



            } else {
                laser.setCoordinates(calculateNextLaserPosition(laser));
                return shootLaser(configuration, laser);
            }

        }
    }
    
    private boolean wereAllTargetsAndTokensHit (Board configuration) {

        int TokensToBeHit=0;
        int TargetsToBeHit=0;
        boolean wereAllTargetsAndTokensHit = false;

        for (int i = 0; i < configuration.getLengthOfBoard(); i++) {
            for (int j = 0; j < configuration.getLengthOfBoard(); j++) {
                Piece piece = configuration.getPiece(j, i);

                if (piece != null) {
                    TokensToBeHit += 1;

                    if (piece instanceof TargetPiece && (((TargetPiece) piece).AmIATarget))
                        TargetsToBeHit += 1;
                }
            }
        }
        
        if (TokensToBeHit==this.tokensHit+1 && TargetsToBeHit==this.targetsHit) {
            wereAllTargetsAndTokensHit = true;

        }

        System.out.println("\ntargets that was hit: " + targetsHit);
        System.out.println("tokens that was hit: " + (tokensHit+1));

        System.out.println("targets expected to be hit "+TargetsToBeHit);
        System.out.println("tokens expected to be hit "+TokensToBeHit);

        System.out.println("\n");


        targetsHit=0;
        tokensHit=0;

        return wereAllTargetsAndTokensHit;
    }

    
    private boolean DoesLaserHitWall(Point coordinates, int size) {
        return (coordinates.x >= size || coordinates.x < 0 || coordinates.y >= size || coordinates.y < 0 );
    }

    private Laser initializeLaser(Board configuration) {

        LaserPiece laserPiece = configuration.tryFindLaserPiece();

        if ( laserPiece == null) {
            return null;
        }

        Orientation orientation = configuration.getOrientationOf(laserPiece);
        Point coordinates = configuration.positionOfPiece(laserPiece);

        Laser laser = new Laser();
        laser.setOrientation(orientation);
        laser.setCoordinates(coordinates);
        laser.setCoordinates(calculateNextLaserPosition(laser));

        return laser;

    }


    private Point calculateNextLaserPosition(Laser laser) {

        laser.coordinates.x += (int) Math.cos(Math.toRadians(laser.orientation.getDegrees()));
        laser.coordinates.y += (int) Math.sin(Math.toRadians(laser.orientation.getDegrees()));

        return laser.coordinates;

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
