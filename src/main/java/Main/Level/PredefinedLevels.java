package Main.Level;

import Main.Orientation;
import Main.Pieces.*;

import java.util.ArrayList;

import static Main.Difficulty.EASY;
import static Main.Difficulty.HARD;

import java.util.Map;

public class PredefinedLevels {
    public final static Level levelOwn1;
    public final static Level levelOwn2;
    public final static Level level1;
    public final static Level level2;
    public final static Level level3;
    public final static Level level4;
    public final static Level level5;
    public final static Level level6;
    public final static Level level7;
    public final static Level level8;
    public final static Level level9;
    public final static Level level10;
    public final static Level level11;
    public final static Level level12;
    public final static Level level13;
    public final static Level level14;
    public final static Level level15;

    private static final ArrayList<Level> predefinedEasyLevels = new ArrayList<>();
    private static final ArrayList<Level> predefinedMediumLevels = new ArrayList<>();
    private static final ArrayList<Level> predefinedHardLevels = new ArrayList<>();

    static {levelOwn1 = createLevelOwn1();
            levelOwn2 = createLevelOwn2();
    }

    static {
        level1 = createLevel1();
        level2 = createLevel2();
        level3 = createLevel3();
        level4 = createLevel4();
        level5 = createLevel5();
        level6 = createLevel6();
        level7 = createLevel7();
        level8 = createLevel8();
        level9 = createLevel9();
        level10 = createLevel10();
        level11 = createLevel11();
        level12 = createLevel12();
        level13 = createLevel13();
        level14 = createLevel14();
        level15 = createLevel15();

        predefinedEasyLevels.add(level1);
        predefinedHardLevels.add(level2);

    }

    private static Level createLevel1() {
        LevelBuilder builder = new LevelBuilder(3, EASY);
        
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

    private static Level createLevelOwn2() {
        LevelBuilder builder = new LevelBuilder(3, HARD);

        builder.initialBoard.placeRotatablePiece(CellBlocker.class, 0, 2);
        builder.initialBoard.placeRotatablePiece(DoubleMirror.class, 2, 2);
        builder.initialBoard.placeRotatablePiece(LaserPiece.class, 4, 0);
        builder.initialBoard.placeRotatablePiece(TargetAndMirror.class, 0, 4);

        builder.addPieceToInventory(TargetAndMirror.class);
        builder.addPieceToInventory(TargetAndMirror.class);

        return builder.build();
    }

    private static Level createLevel1() {
        LevelBuilder builder = new LevelBuilder(1, HARD);

        builder.initialBoard.placeNonRotatablePiece(LaserPiece.class, Orientation.DOWN, 1, 3);
        builder.initialBoard.placeNonRotatableTargetAndMirrorPiece(true, Orientation.RIGHT, 3, 1);

        builder.addPieceToInventory(DoubleMirror.class);

        return builder.build();
    }


    private static Level createLevel2() {
        LevelBuilder builder = new LevelBuilder(3, HARD);
        
        builder.initialBoard.placeRotatablePiece(CellBlockerPiece.class, 0, 2);
        builder.initialBoard.placeRotatablePiece(DoubleMirrorPiece.class, 2, 2);
        builder.initialBoard.placeRotatablePiece(LaserPiece.class, 4, 0);
        builder.initialBoard.placeRotatablePiece(TargetPiece.class, 0, 4);
        LevelBuilder builder = new LevelBuilder(1);

        builder.initialBoard.placeRotatablePiece(LaserPiece.class, 0, 0);

        builder.initialBoard.placeNonRotatableTargetAndMirrorPiece(true, Orientation.RIGHT, 1, 0);
        builder.initialBoard.placeNonRotatableTargetAndMirrorPiece(true, Orientation.DOWN, 4, 4);

        builder.addPieceToInventory(TargetAndMirror.class);

        return  builder.build();
    }

    private static Level createLevel3() {
        LevelBuilder builder = new LevelBuilder(1);

        builder.initialBoard.placeRotatableTargetAndMirrorPiece(false, 0, 0);
        builder.initialBoard.placeRotatableTargetAndMirrorPiece(true, 1, 0);
        builder.initialBoard.placeRotatableTargetAndMirrorPiece(false, 0, 1);
        builder.initialBoard.placeNonRotatableTargetAndMirrorPiece(false, Orientation.UP, 4, 1);

        builder.addPieceToInventory(LaserPiece.class);

        return  builder.build();
    }

    private static Level createLevel4() {
        LevelBuilder builder = new LevelBuilder(1);

        builder.initialBoard.placeNonRotatablePiece(LaserPiece.class, Orientation.DOWN, 1, 4);

        builder.initialBoard.placeNonRotatablePiece(Checkpoint.class, Orientation.UP,0, 3);
        builder.initialBoard.placeRotatablePiece(TargetAndMirror.class, 0, 0);

        builder.addPieceToInventory(TargetAndMirror.class);
        builder.addPieceToInventory(TargetAndMirror.class);

        return  builder.build();
    }

    private static Level createLevel5() {
        LevelBuilder builder = new LevelBuilder(1);

        builder.initialBoard.placeRotatablePiece(LaserPiece.class, 4, 2);

        builder.initialBoard.placeNonRotatablePiece(CellBlocker.class, Orientation.UP,3, 3);
        builder.initialBoard.placeNonRotatablePiece(DoubleMirror.class, Orientation.UP,2, 2);
        builder.initialBoard.placeNonRotatablePiece(TargetAndMirror.class, Orientation.LEFT, 3, 1);
        builder.initialBoard.placeNonRotatablePiece(TargetAndMirror.class, Orientation.LEFT, 1,2 );

        builder.addPieceToInventory(TargetAndMirror.class);
        builder.addPieceToInventory(TargetAndMirror.class);
        builder.addPieceToInventory(TargetAndMirror.class);
        builder.addPieceToInventory(Checkpoint.class);

        return  builder.build();
    }

    private static Level createLevel6() {
        LevelBuilder builder = new LevelBuilder(2);

        builder.initialBoard.placeRotatablePiece(Checkpoint.class,2, 0);
        builder.initialBoard.placeRotatablePiece(BeamSplitter.class,1, 2);

        builder.initialBoard.placeRotatablePiece(TargetAndMirror.class, 3,1 );
        builder.initialBoard.placeRotatablePiece(TargetAndMirror.class, 1,3 );
        builder.initialBoard.placeRotatablePiece(TargetAndMirror.class, 3,3 );
        builder.initialBoard.placeRotatablePiece(TargetAndMirror.class, 2,4 );

        builder.initialBoard.placeRotatableTargetAndMirrorPiece(true, 1,1 );

        builder.addPieceToInventory(LaserPiece.class);

        return  builder.build();
    }

    private static Level createLevel7() {
        LevelBuilder builder = new LevelBuilder(2);

        builder.initialBoard.placeRotatablePiece(LaserPiece.class, 0, 4);

        builder.initialBoard.placeRotatableTargetAndMirrorPiece(true, 4, 4);
        builder.initialBoard.placeNonRotatablePiece(DoubleMirror.class, Orientation.DOWN, 3, 3);

        builder.addPieceToInventory(TargetAndMirror.class);
        builder.addPieceToInventory(BeamSplitter.class);

        return  builder.build();
    }

    private static Level createLevel8() {
        LevelBuilder builder = new LevelBuilder(1);

        builder.initialBoard.placeRotatablePiece(Checkpoint.class,2, 3);

        builder.initialBoard.placeRotatablePiece(TargetAndMirror.class, 1,0 );
        builder.initialBoard.placeRotatablePiece(TargetAndMirror.class, 3,0 );
        builder.initialBoard.placeRotatablePiece(TargetAndMirror.class, 1,1 );
        builder.initialBoard.placeRotatablePiece(TargetAndMirror.class, 3,1 );
        builder.initialBoard.placeRotatableTargetAndMirrorPiece(true, 2, 0);

        builder.initialBoard.placeRotatableTargetAndMirrorPiece(true, 1,1 );

        builder.addPieceToInventory(LaserPiece.class);

        return  builder.build();
    }

    private static Level createLevel9() {
        LevelBuilder builder = new LevelBuilder(2);

        builder.initialBoard.placeRotatablePiece(LaserPiece.class, 3, 3);
        builder.initialBoard.placeRotatablePiece(Checkpoint.class,1, 3);
        builder.initialBoard.placeRotatablePiece(BeamSplitter.class, 2, 2);

        builder.initialBoard.placeRotatablePiece(TargetAndMirror.class, 0,1 );
        builder.initialBoard.placeRotatablePiece(TargetAndMirror.class, 0,3 );
        builder.initialBoard.placeRotatablePiece(TargetAndMirror.class, 2,1 );
        builder.initialBoard.placeRotatablePiece(TargetAndMirror.class, 1,2 );
        builder.initialBoard.placeRotatableTargetAndMirrorPiece(true, 2, 4);


        builder.addPieceToInventory(DoubleMirror.class);

        return  builder.build();
    }

    private static Level createLevel10() {
        LevelBuilder builder = new LevelBuilder(2);

        builder.initialBoard.placeRotatablePiece(LaserPiece.class, 0, 4);
        builder.initialBoard.placeRotatablePiece(Checkpoint.class,2, 3);
        builder.initialBoard.placeNonRotatablePiece(DoubleMirror.class, Orientation.DOWN, 1, 2);

        builder.initialBoard.placeNonRotatableTargetAndMirrorPiece(true, Orientation.DOWN, 3, 0);
        builder.initialBoard.placeNonRotatableTargetAndMirrorPiece(true, Orientation.RIGHT, 4, 1);

        builder.addPieceToInventory(BeamSplitter.class);
        builder.addPieceToInventory(TargetAndMirror.class);
        builder.addPieceToInventory(TargetAndMirror.class);
        builder.addPieceToInventory(TargetAndMirror.class);

        return  builder.build();
    }

    private static Level createLevel11() {
        LevelBuilder builder = new LevelBuilder(1);

        builder.initialBoard.placeNonRotatablePiece(LaserPiece.class, Orientation.DOWN, 2, 4);
        builder.initialBoard.placeNonRotatableTargetAndMirrorPiece(true,Orientation.RIGHT, 3, 3);
        builder.initialBoard.placeRotatablePiece(Checkpoint.class, 3, 2);
        builder.initialBoard.placeRotatablePiece(DoubleMirror.class, 0, 1);

        builder.addPieceToInventory(TargetAndMirror.class);
        builder.addPieceToInventory(TargetAndMirror.class);
        builder.addPieceToInventory(TargetAndMirror.class);
        builder.addPieceToInventory(TargetAndMirror.class);

        return  builder.build();
    }

    private static Level createLevel12() {
        LevelBuilder builder = new LevelBuilder(2);

        builder.initialBoard.placeRotatablePiece(LaserPiece.class, 0, 1);
        builder.initialBoard.placeRotatableTargetAndMirrorPiece(true, 3, 0);
        builder.initialBoard.placeRotatableTargetAndMirrorPiece(true, 4, 3);

        builder.initialBoard.placeRotatablePiece(CellBlocker.class, 2, 1);
        builder.initialBoard.placeRotatablePiece(DoubleMirror.class, 2, 3);

        builder.addPieceToInventory(TargetAndMirror.class);
        builder.addPieceToInventory(BeamSplitter.class);

        return  builder.build();
    }

    private static Level createLevel13() {
        LevelBuilder builder = new LevelBuilder(2);

        builder.initialBoard.placeRotatablePiece(LaserPiece.class, 2, 1);

        builder.initialBoard.placeRotatablePiece(TargetAndMirror.class, 3, 0);
        builder.initialBoard.placeNonRotatablePiece(TargetAndMirror.class, Orientation.UP,0, 0);
        builder.initialBoard.placeNonRotatablePiece(TargetAndMirror.class, Orientation.UP,0, 2);

        builder.initialBoard.placeNonRotatablePiece(CellBlocker.class, Orientation.UP, 4, 0);
        builder.initialBoard.placeRotatablePiece(Checkpoint.class, 2, 3);

        builder.addPieceToInventory(TargetAndMirror.class);
        builder.addPieceToInventory(TargetAndMirror.class);
        builder.addPieceToInventory(BeamSplitter.class);

        return  builder.build();
    }

    private static Level createLevel14() {
        LevelBuilder builder = new LevelBuilder(2);

        builder.initialBoard.placeNonRotatablePiece(LaserPiece.class, Orientation.LEFT, 4, 2);

        builder.initialBoard.placeRotatablePiece(TargetAndMirror.class, 4, 3);
        builder.initialBoard.placeRotatablePiece(BeamSplitter.class,1, 0);
        builder.initialBoard.placeRotatablePiece(BeamSplitter.class,2, 3);

        builder.addPieceToInventory(TargetAndMirror.class);
        builder.addPieceToInventory(TargetAndMirror.class);
        builder.addPieceToInventory(TargetAndMirror.class);
        builder.addPieceToInventory(TargetAndMirror.class);

        return  builder.build();
    }

    private static Level createLevel15() {
        LevelBuilder builder = new LevelBuilder(3);

        builder.initialBoard.placeNonRotatableTargetAndMirrorPiece(true, Orientation.DOWN, 1, 1);
        builder.initialBoard.placeNonRotatableTargetAndMirrorPiece(true, Orientation.UP, 2, 2);

        builder.initialBoard.placeRotatablePiece(TargetAndMirror.class, 3, 0);
        builder.initialBoard.placeRotatablePiece(TargetAndMirror.class, 4, 4);

        builder.initialBoard.placeRotatablePiece(BeamSplitter.class,1, 4);
        builder.initialBoard.placeRotatablePiece(DoubleMirror.class,3, 3);

        builder.addPieceToInventory(TargetAndMirror.class);
        builder.addPieceToInventory(BeamSplitter.class);

        builder.addPieceToInventory(LaserPiece.class);

        return  builder.build();
    }

    public static Level[] values() {
        return new Level[] {
                level1, level2, level3, level4, // easy
                level5, level6, level7, level8, // intermediate
                level9, level10, level11, level12, // advanced
                level13, level14, level15}; // expert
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

    public static Level stringToLevel(String stringLevel) {
        Level level;

        switch (stringLevel) {
            default:
                level = null;
                break;
            case "Level 1":
                level = level1;
                break;
            case "Level 2":
                level = level2;
                break;
            case "Level 3":
                level = level3;
                break;
            case "Level 4":
                level = level4;
                break;
            case "Level 5":
                level = level5;
                break;
            case "Level 6":
                level = level6;
                break;
            case "Level 7":
                level = level7;
                break;
            case "Level 8":
                level = level8;
                break;
            case "Level 9":
                level = level9;
                break;
            case "Level 10":
                level = level10;
                break;
            case "Level 11":
                level = level11;
                break;
            case "Level 12":
                level = level12;
                break;
            case "Level 13":
                level = level13;
                break;
            case "Level 14":
                level = level14;
                break;
            case "Level 15":
                level = level15;
                break;
        }

        return level;
    }


}
