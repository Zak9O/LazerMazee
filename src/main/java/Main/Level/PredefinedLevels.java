package Main.Level;

import Main.Orientation;
import Main.Pieces.*;

public class PredefinedLevels {
    public final static Level level1;
    public final static Level level2;

    static {
        level1 = createLevel1();
        level2 = createLevel2();
    }

    private static Level createLevel1() {
        LevelBuilder builder = new LevelBuilder(3);
        
        builder.initialBoard.placeRotatablePiece(LaserPiece.class, 0, 0);
        builder.initialBoard.placeRotatablePiece(TargetPiece.class, 1, 4);
        builder.initialBoard.placeRotatablePiece(TargetPiece.class, 4, 4);
        builder.initialBoard.placeNonRotatablePiece(TargetPiece.class, Orientation.LEFT, 4, 0);
        builder.initialBoard.placeRotatablePiece(CellBlockerPiece.class, 1, 1);
        builder.initialBoard.placeNonRotatablePiece(BeamSplitterPiece.class, Orientation.RIGHT, 2, 1);
        builder.initialBoard.placeRotatablePiece(CheckpointPiece.class, 3, 1);

        builder.addPieceToInventory(TargetPiece.class);
        builder.addPieceToInventory(TargetPiece.class);
        builder.addPieceToInventory(LaserPiece.class);
        builder.addPieceToInventory(DoubleMirrorPiece.class);
        builder.addPieceToInventory(BeamSplitterPiece.class);

        return builder.build();
    }

    private static Level createLevel2() {
        LevelBuilder builder = new LevelBuilder(3);
        
        builder.initialBoard.placeRotatablePiece(CellBlockerPiece.class, 0, 2);
        builder.initialBoard.placeRotatablePiece(DoubleMirrorPiece.class, 2, 2);
        builder.initialBoard.placeRotatablePiece(LaserPiece.class, 4, 0);
        builder.initialBoard.placeRotatablePiece(TargetPiece.class, 0, 4);

        builder.addPieceToInventory(TargetPiece.class);
        builder.addPieceToInventory(TargetPiece.class);
        builder.addPieceToInventory(LaserPiece.class);

        return builder.build();
    }
    
    public static Level[] values() {
        return new Level[] {level1, level2};
    }


    public static Level stringToLevel (String stringLevel) {

        Level level;

        switch (stringLevel){
            default:
                level = null;
            case "Level 1":
                level = level1;
                break;
            case "Level 2":
                level = level2;
                break;

        }

        return level;

    }



}
