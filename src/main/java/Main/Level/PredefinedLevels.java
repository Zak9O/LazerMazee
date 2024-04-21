package Main.Level;

import Main.Difficulty;
import Main.Orientation;
import Main.Pieces.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import static Main.Difficulty.*;

public class PredefinedLevels {

    private static final List<Level> predefinedLevels = new ArrayList<>();

    static {
        predefinedLevels.add(createLevel1());
        predefinedLevels.add(createLevel2());
        predefinedLevels.add(createLevel3());
        predefinedLevels.add(createLevel4());
        predefinedLevels.add(createLevel5());
        predefinedLevels.add(createLevel6());
        predefinedLevels.add(createLevel7());
        predefinedLevels.add(createLevel8());
        predefinedLevels.add(createLevel9());
        predefinedLevels.add(createLevel10());
        predefinedLevels.add(createLevel11());
        predefinedLevels.add(createLevel12());
        predefinedLevels.add(createLevel13());
        predefinedLevels.add(createLevel14());
        predefinedLevels.add(createLevel15());
    }

    private static Level createLevel1() {
        LevelBuilder builder = new LevelBuilder(1, EASY);

        builder.initialBoard.placeNonRotatablePiece(LaserPiece.class, Orientation.DOWN, 1, 3);
        builder.initialBoard.placeNonRotatableTargetAndMirrorPiece(true, Orientation.RIGHT, 3, 1);

        builder.addPieceToInventory(DoubleMirror.class);

        return builder.build();
    }

    private static Level createLevel2() {
        LevelBuilder builder = new LevelBuilder(1, EASY);

        builder.initialBoard.placeRotatablePiece(LaserPiece.class, 0, 0);

        builder.initialBoard.placeNonRotatableTargetAndMirrorPiece(true, Orientation.RIGHT, 0, 1);
        builder.initialBoard.placeNonRotatableTargetAndMirrorPiece(true, Orientation.UP, 4, 4);

        builder.addPieceToInventory(TargetAndMirror.class);

        return  builder.build();
    }

    private static Level createLevel3() {
        LevelBuilder builder = new LevelBuilder(1,EASY);

        builder.initialBoard.placeRotatableTargetAndMirrorPiece(false, 0, 0);
        builder.initialBoard.placeRotatableTargetAndMirrorPiece(false, 0,1 );
        builder.initialBoard.placeRotatableTargetAndMirrorPiece(true, 1, 0);
        builder.initialBoard.placeNonRotatableTargetAndMirrorPiece(false, Orientation.DOWN, 4, 1);

        builder.addPieceToInventory(LaserPiece.class);

        return  builder.build();
    }

    private static Level createLevel4() {
        LevelBuilder builder = new LevelBuilder(1,EASY);

        builder.initialBoard.placeNonRotatablePiece(LaserPiece.class, Orientation.DOWN, 1, 4);

        builder.initialBoard.placeNonRotatablePiece(Checkpoint.class, Orientation.UP,0, 3);
        builder.initialBoard.placeRotatablePiece(TargetAndMirror.class, 0, 0);

        builder.addPieceToInventory(TargetAndMirror.class);
        builder.addPieceToInventory(TargetAndMirror.class);

        return  builder.build();
    }

    private static Level createLevel5() {
        LevelBuilder builder = new LevelBuilder(1,INTERMEDIATE);

        builder.initialBoard.placeRotatablePiece(LaserPiece.class, 4, 2);

        builder.initialBoard.placeNonRotatablePiece(CellBlocker.class, Orientation.UP,3, 3);
        builder.initialBoard.placeNonRotatablePiece(DoubleMirror.class, Orientation.UP,2, 2);
        builder.initialBoard.placeNonRotatablePiece(TargetAndMirror.class, Orientation.LEFT, 1, 2);
        builder.initialBoard.placeNonRotatablePiece(TargetAndMirror.class, Orientation.LEFT, 3,1 );

        builder.addPieceToInventory(TargetAndMirror.class);
        builder.addPieceToInventory(TargetAndMirror.class);
        builder.addPieceToInventory(TargetAndMirror.class);
        builder.addPieceToInventory(Checkpoint.class);

        return  builder.build();
    }

    private static Level createLevel6() {
        LevelBuilder builder = new LevelBuilder(2,INTERMEDIATE);

        builder.initialBoard.placeRotatablePiece(Checkpoint.class,1, 2);
        builder.initialBoard.placeNonRotatablePiece(BeamSplitter.class, Orientation.UP, 2,1);

        builder.initialBoard.placeRotatablePiece(TargetAndMirror.class, 3,1 );
        builder.initialBoard.placeRotatablePiece(TargetAndMirror.class, 1,3 );
        builder.initialBoard.placeRotatablePiece(TargetAndMirror.class, 3,3 );
        builder.initialBoard.placeRotatablePiece(TargetAndMirror.class, 2,4 );

        builder.initialBoard.placeRotatableTargetAndMirrorPiece(true, 1,1 );

        builder.addPieceToInventory(LaserPiece.class);

        return  builder.build();
    }

    private static Level createLevel7() {
        LevelBuilder builder = new LevelBuilder(2,INTERMEDIATE);

        builder.initialBoard.placeRotatablePiece(LaserPiece.class, 0, 4);

        builder.initialBoard.placeRotatableTargetAndMirrorPiece(true, 4, 4);
        builder.initialBoard.placeNonRotatablePiece(DoubleMirror.class, Orientation.UP, 3, 3);

        // use this when a T&M piece is a target to be hit from the inventory
        builder.addTargetAndMirrorPieceToInventory(TargetAndMirror.class);
        builder.addPieceToInventory(BeamSplitter.class);

        return  builder.build();
    }

    private static Level createLevel8() {
        LevelBuilder builder = new LevelBuilder(1,INTERMEDIATE);

        builder.initialBoard.placeRotatablePiece(Checkpoint.class,2, 3);

        builder.initialBoard.placeRotatablePiece(TargetAndMirror.class, 1,0 );
        builder.initialBoard.placeRotatablePiece(TargetAndMirror.class, 3,0 );
        builder.initialBoard.placeRotatablePiece(TargetAndMirror.class, 3,1 );
        builder.initialBoard.placeRotatablePiece(TargetAndMirror.class, 1,1 );
        builder.initialBoard.placeRotatableTargetAndMirrorPiece(true, 2, 0);

        builder.addPieceToInventory(LaserPiece.class);

        return  builder.build();
    }

    private static Level createLevel9() {
        LevelBuilder builder = new LevelBuilder(2,ADVANCED);

        builder.initialBoard.placeRotatablePiece(LaserPiece.class, 3, 3);
        builder.initialBoard.placeRotatablePiece(Checkpoint.class,1, 3);
        builder.initialBoard.placeRotatablePiece(BeamSplitter.class, 2, 2);

        builder.initialBoard.placeRotatablePiece(TargetAndMirror.class, 0,1 );
        builder.initialBoard.placeRotatablePiece(TargetAndMirror.class, 1,2 );
        builder.initialBoard.placeRotatablePiece(TargetAndMirror.class, 0,3 );
        builder.initialBoard.placeRotatablePiece(TargetAndMirror.class, 2,1 );
        builder.initialBoard.placeRotatableTargetAndMirrorPiece(true, 2, 4);


        builder.addPieceToInventory(DoubleMirror.class);

        return  builder.build();
    }

    private static Level createLevel10() {
        LevelBuilder builder = new LevelBuilder(2,ADVANCED);

        builder.initialBoard.placeRotatablePiece(LaserPiece.class, 0, 4);
        builder.initialBoard.placeRotatablePiece(Checkpoint.class,2, 3);
        builder.initialBoard.placeNonRotatablePiece(DoubleMirror.class, Orientation.RIGHT, 1, 2);

        builder.initialBoard.placeNonRotatableTargetAndMirrorPiece(true, Orientation.DOWN, 3, 0);
        builder.initialBoard.placeNonRotatableTargetAndMirrorPiece(true, Orientation.RIGHT, 4, 1);

        builder.addPieceToInventory(BeamSplitter.class);
        builder.addPieceToInventory(TargetAndMirror.class);
        builder.addPieceToInventory(TargetAndMirror.class);
        builder.addPieceToInventory(TargetAndMirror.class);

        return  builder.build();
    }

    private static Level createLevel11() {
        LevelBuilder builder = new LevelBuilder(1,ADVANCED);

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
        LevelBuilder builder = new LevelBuilder(2,ADVANCED);

        builder.initialBoard.placeRotatablePiece(LaserPiece.class, 1, 0);
        builder.initialBoard.placeRotatableTargetAndMirrorPiece(true, 4, 3);
        builder.initialBoard.placeRotatableTargetAndMirrorPiece(true, 3, 0);

        builder.initialBoard.placeNonRotatablePiece(CellBlocker.class,Orientation.DOWN, 2, 1);
        builder.initialBoard.placeRotatablePiece(DoubleMirror.class, 2, 3);

        builder.addPieceToInventory(TargetAndMirror.class);
        builder.addPieceToInventory(BeamSplitter.class);

        return  builder.build();
    }

    private static Level createLevel13() {
        LevelBuilder builder = new LevelBuilder(2,EXPERT);

        builder.initialBoard.placeRotatablePiece(LaserPiece.class, 2, 1);

        builder.initialBoard.placeRotatablePiece(TargetAndMirror.class, 0, 2);
        builder.initialBoard.placeNonRotatablePiece(TargetAndMirror.class, Orientation.UP,0, 3);
        builder.initialBoard.placeNonRotatablePiece(TargetAndMirror.class, Orientation.UP,0, 0);
        builder.initialBoard.placeRotatablePiece(Checkpoint.class, 2, 3);
        builder.initialBoard.placeNonRotatablePiece(DoubleMirror.class, Orientation.RIGHT, 4,0);

        builder.addPieceToInventory(TargetAndMirror.class);
        builder.addPieceToInventory(TargetAndMirror.class);
        builder.addPieceToInventory(BeamSplitter.class);

        return  builder.build();
    }

    private static Level createLevel14() {
        LevelBuilder builder = new LevelBuilder(2,EXPERT);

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
        LevelBuilder builder = new LevelBuilder(3,EXPERT);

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

    public static List<Level> getPredefinedLevels() {
        return predefinedLevels;
    }
    public static Level getRandomLevelOfDifficulty(Difficulty difficulty) {
        ArrayList<Level> levelsOfDifficulty = new ArrayList<>();

        for (Level predefinedLevel : predefinedLevels) {
            if (predefinedLevel.getDifficulty() == difficulty) {
                levelsOfDifficulty.add(predefinedLevel);
            }
        }

        Random random = new Random();
        int range = levelsOfDifficulty.size();
        int randomNumber = random.nextInt(range);
        return levelsOfDifficulty.get(randomNumber);
    }

    public static Level stringToLevel(String stringLevel) {
        Level level;

        switch (stringLevel) {
            default:
                level = null;
                break;
            case "Level 1":
                level = predefinedLevels.get(0);
                break;
            case "Level 2":
                level = predefinedLevels.get(1);
                break;
            case "Level 3":
                level = predefinedLevels.get(2);
                break;
            case "Level 4":
                level = predefinedLevels.get(3);
                break;
            case "Level 5":
                level = predefinedLevels.get(4);
                break;
            case "Level 6":
                level = predefinedLevels.get(5);
                break;
            case "Level 7":
                level = predefinedLevels.get(6);
                break;
            case "Level 8":
                level = predefinedLevels.get(7);
                break;
            case "Level 9":
                level = predefinedLevels.get(8);
                break;
            case "Level 10":
                level = predefinedLevels.get(9);
                break;
            case "Level 11":
                level = predefinedLevels.get(10);
                break;
            case "Level 12":
                level = predefinedLevels.get(11);
                break;
            case "Level 13":
                level = predefinedLevels.get(12);
                break;
            case "Level 14":
                level = predefinedLevels.get(13);
                break;
            case "Level 15":
                level = predefinedLevels.get(14);
                break;
        }

        return level;
    }
    
    public static Level createNewLevel(int levelNumber) {
        switch (levelNumber) {
            default:
                throw  new RuntimeException("Level not found");
            case 1:
                return createLevel1();
            case 2:
                return createLevel2();
            case 3:
                return createLevel3();
            case 4:
                return createLevel4();
            case 5:
                return createLevel5();
            case 6:
                return createLevel6();
            case 7:
                return createLevel7();
            case 8:
                return createLevel8();
            case 9:
                return createLevel9();
            case 10:
                return createLevel10();
            case 11:
                return createLevel11();
            case 12:
                return createLevel12();
            case 13:
                return createLevel13();
            case 14:
                return createLevel14();
            case 15:
                return createLevel15();
        }
    }
}
