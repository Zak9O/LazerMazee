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
        builder.initialBoard.placeRotatablePiece(TargetAndMirror.class, 1, 4);
        builder.initialBoard.placeRotatablePiece(TargetAndMirror.class, 4, 4);
        builder.initialBoard.placeNonRotatablePiece(TargetAndMirror.class, Orientation.LEFT, 4, 0);
        builder.initialBoard.placeRotatablePiece(CellBlocker.class, 1, 1);
        builder.initialBoard.placeNonRotatablePiece(BeamSplitter.class, Orientation.RIGHT, 2, 1);
        builder.initialBoard.placeRotatablePiece(Checkpoint.class, 3, 1);

        builder.addPieceToInventory(TargetAndMirror.class);
        builder.addPieceToInventory(TargetAndMirror.class);
        builder.addPieceToInventory(DoubleMirror.class);
        builder.addPieceToInventory(BeamSplitter.class);

        return builder.build();
    }

    private static Level createLevel2() {
        LevelBuilder builder = new LevelBuilder(3);
        
        builder.initialBoard.placeRotatablePiece(CellBlocker.class, 0, 2);
        builder.initialBoard.placeRotatablePiece(DoubleMirror.class, 2, 2);
        builder.initialBoard.placeRotatablePiece(LaserPiece.class, 4, 0);
        builder.initialBoard.placeRotatablePiece(TargetAndMirror.class, 0, 4);

        builder.addPieceToInventory(TargetAndMirror.class);
        builder.addPieceToInventory(TargetAndMirror.class);

        return builder.build();
    }
    
    public static Level[] values() {
        return new Level[] {level1, level2};
    }
}
