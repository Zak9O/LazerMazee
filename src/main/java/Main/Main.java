package Main;

import Main.Pieces.*;

import java.awt.*;
import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        GameEngine dab = new GameEngine();
        boolean didWeWin;
        Board configuration;

        //Scenario 1 - LaserShot moves and hits wall
        System.out.println("\nScenario 1 - LaserShot moves and hits wall");
        configuration = new Board();
        configuration.PlacePieceWithOrientation(new LaserPiece(), Orientation.UP, 0, 0);

        didWeWin = dab.isSolutionCorrect(configuration, null);

        dab.printLaserTracker();
        System.out.println(didWeWin);



//Scenario 2 - laser is reflected by reflective piece (Mirror or double mirror)
        System.out.println("\nScenario 2 - laser is reflected by reflective piece (Mirror or double mirror)");
        configuration = new Board();
        configuration.PlacePieceWithOrientation(new LaserPiece(), Orientation.UP, 0, 0);

        configuration.PlacePieceWithOrientation(new DoubleMirror(), Orientation.RIGHT, 0, 1);

        didWeWin = dab.isSolutionCorrect(configuration, null);
        dab.printLaserTracker();
        System.out.println(didWeWin);


//Scenario 3 - laser is split by BeamSplitter and hits walls
        System.out.println("\n Scenario 3 - laser is split by BeamSplitter and hits walls");
        configuration = new Board();
        configuration.PlacePieceWithOrientation(new LaserPiece(), Orientation.UP, 0, 0);

        configuration.PlacePieceWithOrientation(new BeamSplitter(), Orientation.RIGHT, 0, 1);


        didWeWin = dab.isSolutionCorrect(configuration, null);
        dab.printLaserTracker();
        System.out.println(didWeWin);


//Scenario 4 - LaserShot crashes on a crashable (LaserPiece, Checkpoint etc.)
        System.out.println("\n Scenario 4 - LaserShot crashes on a crashable (LaserPiece, Checkpoint etc.)");
        configuration = new Board();
        configuration.PlacePieceWithOrientation(new LaserPiece(), Orientation.UP, 0, 0);

        configuration.PlacePieceWithOrientation(new TargetAndMirror(), Orientation.LEFT, 0, 1);


        didWeWin = dab.isSolutionCorrect(configuration, null);
        dab.printLaserTracker();
        System.out.println(didWeWin);

        //Scenario 5 - LaserShot hits target
        System.out.println("\n //Scenario 5 - LaserShot hits target");
        configuration = new Board();
        configuration.PlacePieceWithOrientation(new LaserPiece(), Orientation.UP, 0, 0);

        configuration.PlacePieceWithOrientation(new TargetAndMirror(true,true,true), Orientation.UP, 0, 1);


        didWeWin = dab.isSolutionCorrect(configuration, null);
        dab.printLaserTracker();
        System.out.println(didWeWin);



//Scenario 6 - LaserShot does not hit all targets
        System.out.println("\n //Scenario 6 - LaserShot does not hit all tokens nor targets");
        configuration = new Board();
        configuration.PlacePieceWithOrientation(new LaserPiece(), Orientation.UP, 0, 0);

        configuration.PlacePieceWithOrientation(new TargetAndMirror(true,true,true), Orientation.UP, 0, 1);
        configuration.PlacePieceWithOrientation(new TargetAndMirror(true,true,true), Orientation.UP, 0, 2);

        didWeWin = dab.isSolutionCorrect(configuration, null);
        dab.printLaserTracker();
        System.out.println(didWeWin);


//Scenario 7 - LaserShot does hit all targets, but not all tokens
        System.out.println("\n Scenario 7 - LaserShot hits all targets, but not all tokens");
        configuration = new Board();
        configuration.PlacePieceWithOrientation(new LaserPiece(), Orientation.UP, 0, 0);

        configuration.PlacePieceWithOrientation(new TargetAndMirror(true,true,true), Orientation.UP, 0, 1);
        configuration.PlacePieceWithOrientation(new TargetAndMirror(true,true,false), Orientation.UP, 0, 2);

        didWeWin = dab.isSolutionCorrect(configuration, null);
        dab.printLaserTracker();
        System.out.println(didWeWin);


//Scenario 8 - LaserShot hits all tokens, but not all targets

        System.out.println("\n //Scenario 8 - LaserShot hits all tokens, but not all targets");
        configuration = new Board();
        configuration.PlacePieceWithOrientation(new LaserPiece(), Orientation.UP, 0, 0);

        configuration.PlacePieceWithOrientation(new TargetAndMirror(true,true,true), Orientation.RIGHT, 0, 1);
        configuration.PlacePieceWithOrientation(new TargetAndMirror(true,true,true), Orientation.RIGHT, 4, 1);

        didWeWin = dab.isSolutionCorrect(configuration, null);
        dab.printLaserTracker();
        System.out.println(didWeWin);


    }


    public static void printArrayList(ArrayList<Point> arrayList) {
        // Iterate through the elements of the ArrayList
        for (int i = 0; i < arrayList.size(); i++) {
            System.out.println(arrayList.get(i));
        }
    }


}
