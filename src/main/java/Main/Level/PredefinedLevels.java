package Main.Level;

import Main.Orientation;
import Main.Pieces.*;

import java.util.ArrayList;

import static Main.Difficulty.EASY;
import static Main.Difficulty.HARD;

public class PredefinedLevels {
    public final static Level level1;
    public final static Level level2;
    private static final ArrayList<Level> predefinedEasyLevels = new ArrayList<>();
    private static final ArrayList<Level> predefinedMediumLevels = new ArrayList<>();
    private static final ArrayList<Level> predefinedHardLevels = new ArrayList<>();

    static {
        level1 = createLevel1();
        level2 = createLevel2();

        predefinedEasyLevels.add(level1);
        predefinedHardLevels.add(level2);
    }

    private static Level createLevel1() {
        LevelBuilder builder = new LevelBuilder(3, EASY);
        
        builder.initialBoard.placeRotatablePiece(LaserPiece.class, 0, 0);
        builder.initialBoard.placeRotatablePiece(TargetPiece.class, 1, 4);
        builder.initialBoard.placeRotatablePiece(TargetPiece.class, 4, 4);
        builder.initialBoard.placeNonRotatablePiece(TargetPiece.class, Orientation.LEFT, 4, 0);
        builder.initialBoard.placeRotatablePiece(CellBlockerPiece.class, 1, 1);
        builder.initialBoard.placeNonRotatablePiece(BeamSplitterPiece.class, Orientation.RIGHT, 2, 1);
        builder.initialBoard.placeRotatablePiece(CheckpointPiece.class, 3, 1);

        builder.addPieceToInventory(TargetPiece.class);
        builder.addPieceToInventory(TargetPiece.class);
        builder.addPieceToInventory(DoubleMirrorPiece.class);
        builder.addPieceToInventory(BeamSplitterPiece.class);

        return builder.build();
    }

    private static Level createLevel2() {
        LevelBuilder builder = new LevelBuilder(3, HARD);
        
        builder.initialBoard.placeRotatablePiece(CellBlockerPiece.class, 0, 2);
        builder.initialBoard.placeRotatablePiece(DoubleMirrorPiece.class, 2, 2);
        builder.initialBoard.placeRotatablePiece(LaserPiece.class, 4, 0);
        builder.initialBoard.placeRotatablePiece(TargetPiece.class, 0, 4);

        builder.addPieceToInventory(TargetPiece.class);
        builder.addPieceToInventory(TargetPiece.class);

        return builder.build();
    }
    
    public static Level[] values() {
        return new Level[] {level1, level2};
    }
    public static Level getHardLevel(int number) {
        return predefinedHardLevels.get(number);
    }
    public static Level getMediumLevel(int number) {
        return predefinedMediumLevels.get(number);
    }
    public static Level getEasyLevel(int number) {
        return predefinedEasyLevels.get(number);
    }
    public static int getSizeHard() {
        return predefinedHardLevels.size();
    }
    public static int getSizeEasy() {
        return predefinedEasyLevels.size();
    }
    public static int getSizeMedium() {
        return predefinedMediumLevels.size();
    }
}
