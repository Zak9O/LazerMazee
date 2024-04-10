package Main.Level;

import Main.Orientation;
import Main.Pieces.*;

import java.lang.reflect.Field;

public class PredefinedLevels {
    public final static Level level1;
    public final static Level level2;

    static {
        level1 = createLevel1();
        level2 = createLevel2();
    }

    private static Level createLevel1() {
        LevelBuilder builder = new LevelBuilder(3);
        
        builder.placeRotatablePieceOnInitialBoard(LaserPiece.class, 0, 0);
        builder.placeRotatablePieceOnInitialBoard(TargetPiece.class, 1, 4);
        builder.placeRotatablePieceOnInitialBoard(TargetPiece.class, 4, 4);
        builder.placeNonRotatablePieceOnInitialBoard(TargetPiece.class, Orientation.LEFT, 4, 0);
        builder.placeRotatablePieceOnInitialBoard(CellBlockerPiece.class, 1, 1);
        builder.placeNonRotatablePieceOnInitialBoard(BeamSplitterPiece.class, Orientation.RIGHT, 2, 1);
        builder.placeRotatablePieceOnInitialBoard(CheckpointPiece.class, 3, 1);

        builder.addPieceToInventory(TargetPiece.class);
        builder.addPieceToInventory(TargetPiece.class);
        builder.addPieceToInventory(DoubleMirrorPiece.class);
        builder.addPieceToInventory(BeamSplitterPiece.class);

        return builder.build();
    }

    private static Level createLevel2() {
        LevelBuilder builder = new LevelBuilder(3);
        
        builder.placeRotatablePieceOnInitialBoard(CellBlockerPiece.class, 0, 2);
        builder.placeRotatablePieceOnInitialBoard(DoubleMirrorPiece.class, 2, 2);
        builder.placeRotatablePieceOnInitialBoard(LaserPiece.class, 4, 0);
        builder.placeRotatablePieceOnInitialBoard(TargetPiece.class, 0, 4);

        builder.addPieceToInventory(TargetPiece.class);
        builder.addPieceToInventory(TargetPiece.class);

        return builder.build();
    }
    
    public static Level[] values() {
        return new Level[] {level1, level2};
    }
}
