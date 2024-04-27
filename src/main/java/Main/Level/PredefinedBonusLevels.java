package Main.Level;

import Main.Difficulty;
import Main.Orientations.*;
import Main.Pieces.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import static Main.Difficulty.*;

public class PredefinedBonusLevels {

    public static List<Level> getPredefinedBonusLevels() {
        List<Level> predefinedBonusLevels = new ArrayList<>();
        predefinedBonusLevels.add(createLevel_1());
        predefinedBonusLevels.add(createLevel_2());
        predefinedBonusLevels.add(createLevel_3());
        predefinedBonusLevels.add(createLevel_4());
        predefinedBonusLevels.add(createLevel_5());
        predefinedBonusLevels.add(createLevel_6());



        return predefinedBonusLevels;
    }


    private static Level createLevel_1() {
        LevelBuilder builder = new LevelBuilder(2, INSANE, 1);

        builder.initialBoard.placeRotatablePiece(LaserPiece.class, 3, 4);
        builder.initialBoard.placeNonRotatablePiece(CellBlocker.class, new Orientation(OrientationENUM.DOWN.degrees), 0, 4);
        builder.initialBoard.placeNonRotatablePiece(Checkpoint.class, new Orientation(OrientationENUM.DOWN.degrees), 0, 2);
        builder.initialBoard.placeNonRotatablePiece(DoubleMirror.class, new Orientation(OrientationENUM.DOWN.degrees), 1, 3);

        builder.addPieceToInventory(TargetAndMirror.class);
        builder.addPieceToInventory(TargetAndMirror.class);
        builder.addPieceToInventory(TargetAndMirror.class);
        builder.addPieceToInventory(TargetAndMirror.class);
        builder.addPieceToInventory(BeamSplitter.class);
        builder.addPieceToInventory(BeamSplitter.class);

        return builder.build();
    }

    private static Level createLevel_2() {
        LevelBuilder builder = new LevelBuilder(2, INSANE, 2);

        builder.initialBoard.placeRotatablePiece(BeamSplitter.class, 3, 0);
        builder.initialBoard.placeNonRotatablePiece(CellBlocker.class, new Orientation(OrientationENUM.DOWN.degrees), 4, 4);
        builder.initialBoard.placeNonRotatablePiece(Checkpoint.class, new Orientation(OrientationENUM.RIGHT.degrees), 2, 4);
        builder.initialBoard.placeNonRotatablePiece(DoubleMirror.class, new Orientation(OrientationENUM.DOWN.degrees), 3, 3);

        builder.addPieceToInventory(TargetAndMirror.class);
        builder.addPieceToInventory(TargetAndMirror.class);
        builder.addPieceToInventory(TargetAndMirror.class);
        builder.addPieceToInventory(TargetAndMirror.class);
        builder.addPieceToInventory(LaserPiece.class);
        builder.addPieceToInventory(BeamSplitter.class);

        return builder.build();
    }

    private static Level createLevel_3() {
        LevelBuilder builder = new LevelBuilder(3, INSANE, 3);

        builder.initialBoard.placeRotatablePiece(BeamSplitter.class, 1, 1);
        builder.initialBoard.placeRotatablePiece(Checkpoint.class, 3, 2);
        builder.initialBoard.placeNonRotatableTargetAndMirrorPiece(false, new Orientation(OrientationENUM.UP.degrees), 2, 2);
        builder.initialBoard.placeNonRotatableTargetAndMirrorPiece(false, new Orientation(OrientationENUM.DOWN.degrees), 4, 3);
        builder.initialBoard.placeRotatableTargetAndMirrorPiece(false, 0, 1);
        builder.initialBoard.placeRotatableTargetAndMirrorPiece(false, 0, 3);

        builder.addPieceToInventory(TargetAndMirror.class);
        builder.addPieceToInventory(DoubleMirror.class);
        builder.addPieceToInventory(LaserPiece.class);
        builder.addPieceToInventory(BeamSplitter.class);

        return builder.build();
    }

    private static Level createLevel_4() {
        LevelBuilder builder = new LevelBuilder(3, INSANE, 4);

        builder.initialBoard.placeRotatablePiece(DoubleMirror.class, 1, 2);
        builder.initialBoard.placeRotatablePiece(CellBlocker.class, 3, 3);
        builder.initialBoard.placeRotatableTargetAndMirrorPiece(false, new Orientation(OrientationENUM.UP.degrees), 4, 3);
        builder.initialBoard.placeNonRotatableTargetAndMirrorPiece(false, new Orientation(OrientationENUM.LEFT.degrees), 4, 2);
        builder.initialBoard.placeNonRotatableTargetAndMirrorPiece(false, new Orientation(OrientationENUM.RIGHT.degrees), 1, 0);
        builder.initialBoard.placeNonRotatableTargetAndMirrorPiece(false, new Orientation(OrientationENUM.RIGHT.degrees), 2, 1);

        builder.addPieceToInventory(TargetAndMirror.class);
        builder.addPieceToInventory(Checkpoint.class);
        builder.addPieceToInventory(LaserPiece.class);
        builder.addPieceToInventory(BeamSplitter.class);
        builder.addPieceToInventory(BeamSplitter.class);

        return builder.build();
    }

    private static Level createLevel_5() {
        LevelBuilder builder = new LevelBuilder(3, INSANE, 5);

        builder.initialBoard.placeNonRotatablePiece(LaserPiece.class, new Orientation(OrientationENUM.RIGHT.degrees), 1, 2);
        builder.initialBoard.placeRotatablePiece(BeamSplitter.class, 1, 2);
        builder.initialBoard.placeRotatableTargetAndMirrorPiece(true, 4,4);
        builder.initialBoard.placeRotatableTargetAndMirrorPiece(false, 4, 2);
        builder.initialBoard.placeRotatableTargetAndMirrorPiece(false, 4, 2);

        builder.addPieceToInventory(TargetAndMirror.class);
        builder.addPieceToInventory(TargetAndMirror.class);
        builder.addPieceToInventory(DoubleMirror.class);
        builder.addPieceToInventory(BeamSplitter.class);

        return builder.build();
    }

    private static Level createLevel_6() {
        LevelBuilder builder = new LevelBuilder(3, INSANE, 6);

        builder.initialBoard.placeRotatablePiece(LaserPiece.class, 1, 3);
        builder.initialBoard.placeRotatablePiece(CellBlocker.class, 2, 3);
        builder.initialBoard.placeRotatablePiece(BeamSplitter.class, 3, 3);
        builder.initialBoard.placeRotatablePiece(BeamSplitter.class, 4, 1);
        builder.initialBoard.placeRotatableTargetAndMirrorPiece(true, 2,0);
        builder.initialBoard.placeRotatableTargetAndMirrorPiece(false, 3, 0);
        builder.initialBoard.placeRotatableTargetAndMirrorPiece(false, 4, 0);
        builder.initialBoard.placeRotatableTargetAndMirrorPiece(false, 4, 2);


        builder.addPieceToInventory(TargetAndMirror.class);
        builder.addPieceToInventory(TargetAndMirror.class);
        builder.addPieceToInventory(DoubleMirror.class);
        builder.addPieceToInventory(BeamSplitter.class);

        return builder.build();
    }




    public static Level stringToBonusLevel(String stringLevel) {
        Level level;
        List<Level> predefinedBonusLevels = getPredefinedBonusLevels();

        level = switch (stringLevel) {
            default -> null;
            case "Level -1" -> predefinedBonusLevels.get(0);
            case "Level -2" -> predefinedBonusLevels.get(1);
            case "Level -3" -> predefinedBonusLevels.get(2);
            case "Level -4" -> predefinedBonusLevels.get(3);
            case "Level -5" -> predefinedBonusLevels.get(4);
            case "Level -6" -> predefinedBonusLevels.get(5);
        };

        return level;
    }

    public static Level createNewLevel(int levelNumber) {
        return switch (levelNumber) {
            default -> throw new RuntimeException("Level not found");
            case 1 -> createLevel_1();
            case 2 -> createLevel_2();
            case 3 -> createLevel_3();
            case 4 -> createLevel_4();
            case 5 -> createLevel_5();
            case 6 -> createLevel_6();
        };
    }
}

