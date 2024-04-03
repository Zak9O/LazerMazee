package Main;

import Main.Pieces.*;

import java.util.ArrayList;
import java.util.List;

public class PredefinedLevels {
    public final static Level level1;
    public final static Level level2;
   
    static {
        level1 = createLevel1();
        level2 = createLevel2();
    }

    private static Level createLevel1() {
        Board initialBoard = new Board();
        initialBoard.placePiece(new LaserPiece(false, true), 0, 0);
        initialBoard.placePiece(new TargetPiece(false, true, false), 1, 4);
        initialBoard.placePiece(new TargetPiece(false, true, false), 4, 4);
        initialBoard.placePieceWithOrientation(new TargetPiece(false, false, false), Orientation.LEFT, 4, 0);
        initialBoard.placePiece(new CellBlockerPiece(false, true), 1, 1);
        initialBoard.placePieceWithOrientation(new BeamSplitterPiece(false, false), Orientation.RIGHT, 2, 1);
        initialBoard.placePiece(new CheckpointPiece(false, true), 3, 1);

        List<Piece> inventory = new ArrayList<>();
        inventory.add(new TargetPiece(true, true, false));
        inventory.add(new TargetPiece(true, true, false));
        inventory.add(new DoubleMirrorPiece(true, true));
        inventory.add(new BeamSplitterPiece(true, true));

        return new Level(initialBoard, new Board(), inventory, 3);
    }

    private static Level createLevel2() {
        Board initialBoard = new Board();
        initialBoard.placePiece(new CellBlockerPiece(false, true), 0, 2);
        initialBoard.placePiece(new DoubleMirrorPiece(false, true), 2, 2);
        initialBoard.placePiece(new LaserPiece(false, true), 4, 0);
        initialBoard.placePiece(new TargetPiece(false, true, true), 0, 4);

        List<Piece> inventory = new ArrayList<>();
        inventory.add(new TargetPiece(true, true, false));
        inventory.add(new TargetPiece(true, true, false));

        return new Level(initialBoard, new Board(), inventory, 3);
    }
}
