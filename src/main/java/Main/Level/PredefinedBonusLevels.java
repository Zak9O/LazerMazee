package Main.Level;

import Main.Boards.StandardBoard;
import Main.Difficulty;
import Main.Orientations.*;
import Main.Orientations.Orientation;
import Main.Pieces.*;

import java.util.ArrayList;
import java.util.List;

import static Main.Difficulty.*;
import static Main.Orientations.OrientationENUM.*;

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
        LevelBuilder builder = new LevelBuilder(StandardBoard.class,2, INSANE, 1);

        builder.initialBoard.placeRotatablePiece(LaserPiece.class, 3, 4);
        builder.initialBoard.placeNonRotatablePiece(CellBlocker.class, new Orientation(DOWN.degrees), 0, 4);
        builder.initialBoard.placeNonRotatablePiece(Checkpoint.class, new Orientation(DOWN.degrees), 0, 2);
        builder.initialBoard.placeNonRotatablePiece(DoubleMirror.class, new Orientation(DOWN.degrees), 1, 3);

        builder.addPieceToInventory(TargetAndMirror.class);
        builder.addPieceToInventory(TargetAndMirror.class);
        builder.addPieceToInventory(TargetAndMirror.class);
        builder.addPieceToInventory(TargetAndMirror.class);
        builder.addPieceToInventory(BeamSplitter.class);
        builder.addPieceToInventory(BeamSplitter.class);

        return builder.build();
    }

    private static Level createLevel_2() {
        LevelBuilder builder = new LevelBuilder(StandardBoard.class,2, INSANE, 2);

        builder.initialBoard.placeRotatablePiece(BeamSplitter.class, 3, 0);
        builder.initialBoard.placeNonRotatablePiece(CellBlocker.class, new Orientation(DOWN.degrees), 4, 4);
        builder.initialBoard.placeNonRotatablePiece(Checkpoint.class, new Orientation(RIGHT.degrees), 2, 4);
        builder.initialBoard.placeNonRotatablePiece(DoubleMirror.class, new Orientation(DOWN.degrees), 3, 3);

        builder.addPieceToInventory(TargetAndMirror.class);
        builder.addPieceToInventory(TargetAndMirror.class);
        builder.addPieceToInventory(TargetAndMirror.class);
        builder.addPieceToInventory(TargetAndMirror.class);
        builder.addPieceToInventory(LaserPiece.class);
        builder.addPieceToInventory(BeamSplitter.class);

        return builder.build();
    }

    private static Level createLevel_3() {
        LevelBuilder builder = new LevelBuilder(StandardBoard.class,3, INSANE, 3);

        builder.initialBoard.placeRotatablePiece(BeamSplitter.class, 1, 1);
        builder.initialBoard.placeRotatablePiece(Checkpoint.class, 3, 2);
        builder.initialBoard.placeNonRotatableTargetAndMirrorPiece(false, new Orientation(UP.degrees), 2, 2);
        builder.initialBoard.placeNonRotatableTargetAndMirrorPiece(false, new Orientation(DOWN.degrees), 4, 3);
        builder.initialBoard.placeRotatableTargetAndMirrorPiece(false, 0, 1);
        builder.initialBoard.placeRotatableTargetAndMirrorPiece(false, 0, 3);

        builder.addPieceToInventory(TargetAndMirror.class);
        builder.addPieceToInventory(DoubleMirror.class);
        builder.addPieceToInventory(LaserPiece.class);
        builder.addPieceToInventory(BeamSplitter.class);

        return builder.build();
    }

    private static Level createLevel_4() {
        LevelBuilder builder = new LevelBuilder(StandardBoard.class,3, INSANE, 4);

        builder.initialBoard.placeRotatablePiece(DoubleMirror.class, 1, 2);
        builder.initialBoard.placeRotatablePiece(CellBlocker.class, 3, 3);
        builder.initialBoard.placeRotatableTargetAndMirrorPiece(false, new Orientation(UP.degrees), 4, 3);
        builder.initialBoard.placeNonRotatableTargetAndMirrorPiece(false, new Orientation(DOWN.degrees), 4, 2);
        builder.initialBoard.placeNonRotatableTargetAndMirrorPiece(false, new Orientation(RIGHT.degrees), 1, 0);
        builder.initialBoard.placeNonRotatableTargetAndMirrorPiece(false, new Orientation(RIGHT.degrees), 2, 1);

        builder.addPieceToInventory(TargetAndMirror.class);
        builder.addPieceToInventory(Checkpoint.class);
        builder.addPieceToInventory(LaserPiece.class);
        builder.addPieceToInventory(BeamSplitter.class);
        builder.addPieceToInventory(BeamSplitter.class);

        return builder.build();
    }

    private static Level createLevel_5() {
        LevelBuilder builder = new LevelBuilder(StandardBoard.class,3, INSANE, 5);

        builder.initialBoard.placeNonRotatablePiece(LaserPiece.class, new Orientation(RIGHT.degrees), 1, 2);
        builder.initialBoard.placeRotatablePiece(BeamSplitter.class, 1, 2);
        builder.initialBoard.placeRotatableTargetAndMirrorPiece(true, 4, 4);
        builder.initialBoard.placeRotatableTargetAndMirrorPiece(false, 4, 2);
        builder.initialBoard.placeRotatableTargetAndMirrorPiece(false, 4, 2);

        builder.addPieceToInventory(TargetAndMirror.class);
        builder.addPieceToInventory(TargetAndMirror.class);
        builder.addPieceToInventory(DoubleMirror.class);
        builder.addPieceToInventory(BeamSplitter.class);

        return builder.build();
    }

    private static Level createLevel_6() {
        LevelBuilder builder = new LevelBuilder(StandardBoard.class,3, INSANE, 6);

        builder.initialBoard.placeRotatablePiece(LaserPiece.class, 1, 3);
        builder.initialBoard.placeRotatablePiece(CellBlocker.class, 2, 3);
        builder.initialBoard.placeRotatablePiece(BeamSplitter.class, 3, 3);
        builder.initialBoard.placeRotatablePiece(BeamSplitter.class, 4, 1);
        builder.initialBoard.placeRotatableTargetAndMirrorPiece(true, 2, 0);
        builder.initialBoard.placeRotatableTargetAndMirrorPiece(false, 3, 0);
        builder.initialBoard.placeRotatableTargetAndMirrorPiece(false, 4, 0);
        builder.initialBoard.placeRotatableTargetAndMirrorPiece(false, 4, 2);


        builder.addPieceToInventory(TargetAndMirror.class);
        builder.addPieceToInventory(TargetAndMirror.class);
        builder.addPieceToInventory(DoubleMirror.class);
        builder.addPieceToInventory(BeamSplitter.class);

        return builder.build();
    }

    public static Level getLevel(int levelNumber) {
        return getPredefinedBonusLevels().get(Math.abs(levelNumber) - 1);
    }

}

