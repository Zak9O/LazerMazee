package Main.Level;

import Main.Difficulty;
import Main.Orientations.*;
import Main.Pieces.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import static Main.Difficulty.*;

public class PredefinedLevels {

    public static List<Level> getPredefinedLevels() {
        List<Level> predefinedLevels = new ArrayList<>();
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
        return predefinedLevels;
    }

    private static Level createLevel1() {
        LevelBuilder builder = new LevelBuilder(1, EASY,1);

        builder.initialBoard.placeNonRotatablePiece(LaserPiece.class, new Orientation(OrientationENUM.DOWN.degrees), 1, 3);
        builder.initialBoard.placeNonRotatableTargetAndMirrorPiece(true, new Orientation(OrientationENUM.RIGHT.degrees), 3, 1);

        builder.addPieceToInventory(DoubleMirror.class);

        return builder.build();
    }

    private static Level createLevel2() {
        LevelBuilder builder = new LevelBuilder(1, EASY,2);

        builder.initialBoard.placeRotatablePiece(LaserPiece.class, 0, 0);

        builder.initialBoard.placeNonRotatableTargetAndMirrorPiece(false, new Orientation(OrientationENUM.RIGHT.degrees), 0, 1);
        builder.initialBoard.placeNonRotatableTargetAndMirrorPiece(true, new Orientation(OrientationENUM.UP.degrees), 4, 4);

        builder.addPieceToInventory(TargetAndMirror.class);

        return  builder.build();
    }

    private static Level createLevel3() {
        LevelBuilder builder = new LevelBuilder(1,EASY,3);

        builder.initialBoard.placeRotatableTargetAndMirrorPiece(false, 0, 0);
        builder.initialBoard.placeRotatableTargetAndMirrorPiece(false, 0,1 );
        builder.initialBoard.placeRotatableTargetAndMirrorPiece(true, 1, 0);
        builder.initialBoard.placeNonRotatableTargetAndMirrorPiece(false, new Orientation(OrientationENUM.DOWN.degrees), 4, 1);

        builder.addPieceToInventory(LaserPiece.class);

        return  builder.build();
    }

    private static Level createLevel4() {
        LevelBuilder builder = new LevelBuilder(1,EASY,4);

        builder.initialBoard.placeNonRotatablePiece(LaserPiece.class, new Orientation(OrientationENUM.DOWN.degrees), 1, 4);

        builder.initialBoard.placeNonRotatablePiece(Checkpoint.class, new Orientation(OrientationENUM.UP.degrees),0, 3);
        builder.initialBoard.placeRotatablePiece(TargetAndMirror.class, 0, 0);

        builder.addPieceToInventory(TargetAndMirror.class);
        builder.addPieceToInventory(TargetAndMirror.class);

        return  builder.build();
    }

    private static Level createLevel5() {
        LevelBuilder builder = new LevelBuilder(1,INTERMEDIATE,5);

        builder.initialBoard.placeRotatablePiece(LaserPiece.class, 4, 2);

        builder.initialBoard.placeNonRotatablePiece(CellBlocker.class, new Orientation(OrientationENUM.UP.degrees),3, 3);
        builder.initialBoard.placeNonRotatablePiece(DoubleMirror.class, new Orientation(OrientationENUM.UP.degrees),2, 2);
        builder.initialBoard.placeNonRotatablePiece(TargetAndMirror.class, new Orientation(OrientationENUM.LEFT.degrees), 1, 2);
        builder.initialBoard.placeNonRotatablePiece(TargetAndMirror.class, new Orientation(OrientationENUM.LEFT.degrees), 3,1 );

        builder.addPieceToInventory(TargetAndMirror.class);
        builder.addPieceToInventory(TargetAndMirror.class);
        builder.addPieceToInventory(TargetAndMirror.class);
        builder.addPieceToInventory(Checkpoint.class);

        return  builder.build();
    }

    private static Level createLevel6() {
        LevelBuilder builder = new LevelBuilder(2,INTERMEDIATE,6);

        builder.initialBoard.placeRotatablePiece(Checkpoint.class,1, 2);
        builder.initialBoard.placeNonRotatablePiece(BeamSplitter.class, new Orientation(OrientationENUM.UP.degrees), 2,1);

        builder.initialBoard.placeRotatablePiece(TargetAndMirror.class, 3,1 );
        builder.initialBoard.placeRotatablePiece(TargetAndMirror.class, 1,3 );
        builder.initialBoard.placeRotatablePiece(TargetAndMirror.class, 3,3 );
        builder.initialBoard.placeRotatablePiece(TargetAndMirror.class, 2,4 );

        builder.initialBoard.placeRotatableTargetAndMirrorPiece(true, 1,1 );

        builder.addPieceToInventory(LaserPiece.class);

        return  builder.build();
    }

    private static Level createLevel7() {
        LevelBuilder builder = new LevelBuilder(2,INTERMEDIATE,7);

        builder.initialBoard.placeRotatablePiece(LaserPiece.class, 0, 4);

        builder.initialBoard.placeRotatableTargetAndMirrorPiece(true, 4, 4);
        builder.initialBoard.placeNonRotatablePiece(DoubleMirror.class, new Orientation(OrientationENUM.UP.degrees), 3, 3);

        // use this when a T&M piece is a target to be hit from the inventory
        builder.addTargetAndMirrorPieceToInventory(TargetAndMirror.class);
        builder.addPieceToInventory(BeamSplitter.class);

        return  builder.build();
    }

    private static Level createLevel8() {
        LevelBuilder builder = new LevelBuilder(1,INTERMEDIATE,8);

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
        LevelBuilder builder = new LevelBuilder(2,ADVANCED,9);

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
        LevelBuilder builder = new LevelBuilder(2,ADVANCED,10);

        builder.initialBoard.placeRotatablePiece(LaserPiece.class, 0, 4);
        builder.initialBoard.placeRotatablePiece(Checkpoint.class,2, 3);
        builder.initialBoard.placeNonRotatablePiece(DoubleMirror.class, new Orientation(OrientationENUM.RIGHT.degrees), 1, 2);

        builder.initialBoard.placeNonRotatableTargetAndMirrorPiece(true, new Orientation(OrientationENUM.DOWN.degrees), 3, 0);
        builder.initialBoard.placeNonRotatableTargetAndMirrorPiece(true, new Orientation(OrientationENUM.RIGHT.degrees), 4, 1);

        builder.addPieceToInventory(BeamSplitter.class);
        builder.addPieceToInventory(TargetAndMirror.class);
        builder.addPieceToInventory(TargetAndMirror.class);
        builder.addPieceToInventory(TargetAndMirror.class);

        return  builder.build();
    }

    private static Level createLevel11() {
        LevelBuilder builder = new LevelBuilder(1,ADVANCED,11);

        builder.initialBoard.placeNonRotatablePiece(LaserPiece.class, new Orientation(OrientationENUM.DOWN.degrees), 2, 4);
        builder.initialBoard.placeNonRotatableTargetAndMirrorPiece(true,new Orientation(OrientationENUM.RIGHT.degrees), 3, 3);
        builder.initialBoard.placeRotatablePiece(Checkpoint.class, 3, 2);
        builder.initialBoard.placeRotatablePiece(DoubleMirror.class, 0, 1);

        builder.addPieceToInventory(TargetAndMirror.class);
        builder.addPieceToInventory(TargetAndMirror.class);
        builder.addPieceToInventory(TargetAndMirror.class);
        builder.addPieceToInventory(TargetAndMirror.class);

        return  builder.build();
    }

    private static Level createLevel12() {
        LevelBuilder builder = new LevelBuilder(2,ADVANCED,12);

        builder.initialBoard.placeRotatablePiece(LaserPiece.class, 1, 0);
        builder.initialBoard.placeRotatableTargetAndMirrorPiece(true, 4, 3);
        builder.initialBoard.placeRotatableTargetAndMirrorPiece(true, 3, 0);

        builder.initialBoard.placeNonRotatablePiece(CellBlocker.class,new Orientation(OrientationENUM.DOWN.degrees), 2, 1);
        builder.initialBoard.placeRotatablePiece(DoubleMirror.class, 2, 3);

        builder.addPieceToInventory(TargetAndMirror.class);
        builder.addPieceToInventory(BeamSplitter.class);

        return  builder.build();
    }

    private static Level createLevel13() {
        LevelBuilder builder = new LevelBuilder(2,EXPERT,13);

        builder.initialBoard.placeRotatablePiece(LaserPiece.class, 2, 1);

        builder.initialBoard.placeRotatablePiece(TargetAndMirror.class, 0, 2);
        builder.initialBoard.placeNonRotatablePiece(TargetAndMirror.class, new Orientation(OrientationENUM.UP.degrees),0, 3);
        builder.initialBoard.placeNonRotatablePiece(TargetAndMirror.class, new Orientation(OrientationENUM.UP.degrees),0, 0);
        builder.initialBoard.placeRotatablePiece(Checkpoint.class, 2, 3);
        builder.initialBoard.placeNonRotatablePiece(DoubleMirror.class, new Orientation(OrientationENUM.RIGHT.degrees), 4,0);

        builder.addPieceToInventory(TargetAndMirror.class);
        builder.addPieceToInventory(TargetAndMirror.class);
        builder.addPieceToInventory(BeamSplitter.class);

        return  builder.build();
    }

    private static Level createLevel14() {
        LevelBuilder builder = new LevelBuilder(2,EXPERT,14);

        builder.initialBoard.placeNonRotatablePiece(LaserPiece.class, new Orientation(OrientationENUM.LEFT.degrees), 4, 2);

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
        LevelBuilder builder = new LevelBuilder(3,EXPERT,15);

        builder.initialBoard.placeNonRotatableTargetAndMirrorPiece(true, new Orientation(OrientationENUM.DOWN.degrees), 1, 1);
        builder.initialBoard.placeNonRotatableTargetAndMirrorPiece(true, new Orientation(OrientationENUM.UP.degrees), 2, 2);
        builder.initialBoard.placeRotatablePiece(TargetAndMirror.class, 3, 0);
        builder.initialBoard.placeRotatablePiece(TargetAndMirror.class, 4, 4);

        builder.initialBoard.placeRotatablePiece(BeamSplitter.class,1, 4);
        builder.initialBoard.placeRotatablePiece(DoubleMirror.class,3, 3);

        builder.addPieceToInventory(TargetAndMirror.class);
        builder.addPieceToInventory(BeamSplitter.class);

        builder.addPieceToInventory(LaserPiece.class);

        return  builder.build();
    }

    public static Level getRandomLevelOfDifficulty(Difficulty difficulty) {
        ArrayList<Level> levelsOfDifficulty = new ArrayList<>();

        for (Level predefinedLevel : getPredefinedLevels()) {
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
        List<Level> predefinedLevels = getPredefinedLevels();

        level = switch (stringLevel) {
            default -> null;
            case "Level 1" -> predefinedLevels.get(0);
            case "Level 2" -> predefinedLevels.get(1);
            case "Level 3" -> predefinedLevels.get(2);
            case "Level 4" -> predefinedLevels.get(3);
            case "Level 5" -> predefinedLevels.get(4);
            case "Level 6" -> predefinedLevels.get(5);
            case "Level 7" -> predefinedLevels.get(6);
            case "Level 8" -> predefinedLevels.get(7);
            case "Level 9" -> predefinedLevels.get(8);
            case "Level 10" -> predefinedLevels.get(9);
            case "Level 11" -> predefinedLevels.get(10);
            case "Level 12" -> predefinedLevels.get(11);
            case "Level 13" -> predefinedLevels.get(12);
            case "Level 14" -> predefinedLevels.get(13);
            case "Level 15" -> predefinedLevels.get(14);
        };

        return level;
    }
    
    public static Level createNewLevel(int levelNumber) {
        return switch (levelNumber) {
            default -> throw new RuntimeException("Level not found");
            case 1 -> createLevel1();
            case 2 -> createLevel2();
            case 3 -> createLevel3();
            case 4 -> createLevel4();
            case 5 -> createLevel5();
            case 6 -> createLevel6();
            case 7 -> createLevel7();
            case 8 -> createLevel8();
            case 9 -> createLevel9();
            case 10 -> createLevel10();
            case 11 -> createLevel11();
            case 12 -> createLevel12();
            case 13 -> createLevel13();
            case 14 -> createLevel14();
            case 15 -> createLevel15();
        };
    }
}
