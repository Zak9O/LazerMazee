package Main;

import Main.Pieces.*;

import java.awt.*;
import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        GameEngine dab = new GameEngine();
        LaserStatusCode didWeWin;
        Board configuration;


        //Scenario 7 - LaserShot does hit all targets, but not all tokens
        System.out.println("\n Scenario 7 - LaserShot hits all targets, but not all tokens");
        configuration = new Board();
        configuration.placePiece(new LaserPiece(), Orientation.UP, 0, 0);

        configuration.placePiece(new TargetAndMirror(true,true,true), Orientation.UP, 0, 1);
        MoveStatusCode status = configuration.placePiece(new TargetAndMirror(true,true,false), Orientation.UP, 10, 10);
        System.out.println(status);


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
