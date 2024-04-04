package Main;

import Main.Pieces.LaserPiece;
import Main.Pieces.TargetPiece;

public class Main {


    public static void main(String[] args) {

        GameEngine dab = new GameEngine();
        boolean didWeWin;
        Board configuration;

        //Scenario 1 - succeding laser
        System.out.println("\n Scenario 1 - succeding laser");
        configuration = new Board();
        configuration.PlacePieceWithOrientation(new LaserPiece(), Orientation.UP, 0, 0);

        configuration.PlacePieceWithOrientation(new TargetPiece(false, false, false), Orientation.RIGHT, 0, 1);
        configuration.PlacePieceWithOrientation(new TargetPiece(false, false, true), Orientation.RIGHT, 1, 1);

        didWeWin = dab.isSolutionCorrect(configuration, null);
        System.out.println(didWeWin);

        //Scenario 2 - hits a wall
        System.out.println("\n Scenario 2 - hits a wall");
        configuration = new Board();
        configuration.PlacePieceWithOrientation(new LaserPiece(), Orientation.UP, 0, 0);

        configuration.PlacePieceWithOrientation(new TargetPiece(false, false, true), Orientation.RIGHT, 4, 4);

        didWeWin = dab.isSolutionCorrect(configuration, null);
        System.out.println(didWeWin);


        //Scenario 3 and 4- Hitting bad side of a piece (however this one is the same as hitting any other piece on its bad side, so we sh
        System.out.println("\n Scenario 3 and 4 - Hitting bad side of a piece");
        configuration = new Board();
        configuration.PlacePieceWithOrientation(new LaserPiece(), Orientation.UP, 0, 0);


        configuration.PlacePieceWithOrientation(new TargetPiece(false, false, true), Orientation.LEFT, 0, 1);

        didWeWin = dab.isSolutionCorrect(configuration, null);
        System.out.println(didWeWin);


        //Scenario 5 - Hitting all targets, but not all tokens
        System.out.println("\n Scenario 5 - Hitting all targets, but not all tokens");
        configuration = new Board();
        configuration.PlacePieceWithOrientation(new LaserPiece(), Orientation.UP, 0, 0);

        configuration.PlacePieceWithOrientation(new TargetPiece(false, false, true), Orientation.UP, 0, 1);
        configuration.PlacePieceWithOrientation(new TargetPiece(false, false, false), Orientation.UP, 4, 4);

        didWeWin = dab.isSolutionCorrect(configuration, null);
        System.out.println(didWeWin);


        //Scenario 6 - Hitting tall tokens, but not all targets
        System.out.println("\n Scenario 6 - Hitting tall tokens, but not all targets");
        configuration = new Board();
        configuration.PlacePieceWithOrientation(new LaserPiece(), Orientation.UP, 0, 0);

        configuration.PlacePieceWithOrientation(new TargetPiece(false, false, true), Orientation.RIGHT, 0, 1);
        configuration.PlacePieceWithOrientation(new TargetPiece(false, false, true), Orientation.RIGHT, 1, 1);

        didWeWin = dab.isSolutionCorrect(configuration, null);
        System.out.println(didWeWin);












    }
}
