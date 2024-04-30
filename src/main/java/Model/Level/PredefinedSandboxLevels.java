package Model.Level;

import static Model.GameEngine.Difficulty.Insane;

import Model.Boards.SandboxBoard;
import Model.Orientations.Orientation;
import Model.Pieces.*;
import java.util.ArrayList;
import java.util.List;

public class PredefinedSandboxLevels {

  public static List<Level> getPredefinedSandboxLevels() {
    List<Level> predefinedSandboxLevels = new ArrayList<>();
    predefinedSandboxLevels.add(createLevel1());
    predefinedSandboxLevels.add(createLevel2());
    predefinedSandboxLevels.add(createLevel3());
    predefinedSandboxLevels.add(createLevel4());
    return predefinedSandboxLevels;
  }

  private static Level createLevel4() {
    LevelBuilder builder = new LevelBuilder(SandboxBoard.class, 1, Insane, 4);
    builder.initialBoard.placeMovableAndRotatablePiece(Flicker.class, new Orientation(0), 600, 200);
    builder.initialBoard.placeMovableAndRotatablePiece(Flicker.class, new Orientation(0), 500, 200);
    builder.initialBoard.placeMovableAndRotatablePiece(Flicker.class, new Orientation(0), 400, 200);
    builder.initialBoard.placeMovableAndRotatablePiece(Flicker.class, new Orientation(0), 300, 400);

    builder.initialBoard.placeMovableAndRotatablePiece(
        DoubleMirror.class, new Orientation(0), 200, 200);
    builder.initialBoard.placeMovableAndRotatablePiece(
        DoubleMirror.class, new Orientation(0), 100, 200);
    builder.initialBoard.placeMovableAndRotatablePiece(
        TargetAndMirror.class, new Orientation(0), 500, 500);

    builder.initialBoard.placeMovableAndRotatablePiece(
        LaserPiece.class, new Orientation(0), 100, 100);

    return builder.build();
  }

  private static Level createLevel1() {
    LevelBuilder builder = new LevelBuilder(SandboxBoard.class, 1, Insane, 1);
    builder.initialBoard.placeMovableAndRotatablePiece(
        LaserPiece.class, new Orientation(0), 200, 100);
    builder.initialBoard.placeMovableAndRotatablePiece(Flicker.class, new Orientation(0), 600, 200);
    builder.initialBoard.placeMovableAndRotatablePiece(
        BeamSplitter.class, new Orientation(0), 350, 200);
    builder.initialBoard.placeMovableAndRotatablePiece(
        WallPiece.class, new Orientation(0), 400, 400);
    builder.initialBoard.placeMovableAndRotatableTargetAndMirrorPiece(
        true, new Orientation(0), 500, 500);
    return builder.build();
  }

  private static Level createLevel2() {
    LevelBuilder builder = new LevelBuilder(SandboxBoard.class, 1, Insane, 2);
    builder.initialBoard.placeMovableAndRotatablePiece(
        LaserPiece.class, new Orientation(0), 200, 200);
    builder.initialBoard.placeMovableAndRotatableTargetAndMirrorPiece(
        true, new Orientation(0), 600, 300);
    builder.initialBoard.placeMovableAndRotatablePiece(
        WallPiece.class, new Orientation(0), 400, 300);
    return builder.build();
  }

  private static Level createLevel3() {
    LevelBuilder builder = new LevelBuilder(SandboxBoard.class, 2, Insane, 1);
    builder.initialBoard.placeMovableAndRotatablePiece(
        LaserPiece.class, new Orientation(0), 200, 50);
    builder.initialBoard.placeMovableAndRotatablePiece(Flicker.class, new Orientation(0), 600, 200);
    builder.initialBoard.placeMovableAndRotatablePiece(
        BeamSplitter.class, new Orientation(0), 200, 200);
    builder.initialBoard.placeMovableAndRotatablePiece(
        BeamSplitter.class, new Orientation(0), 400, 200);
    builder.initialBoard.placeMovableAndRotatablePiece(
        WallPiece.class, new Orientation(0), 400, 400);
    builder.initialBoard.placeMovableAndRotatableTargetAndMirrorPiece(
        true, new Orientation(0), 500, 500);
    builder.initialBoard.placeMovableAndRotatableTargetAndMirrorPiece(
        true, new Orientation(0), 400, 500);
    return builder.build();
  }

  public static Level stringToSandboxLevel(String stringLevel) {
    Level level;
    List<Level> predefinedSandboxLevels = getPredefinedSandboxLevels();
    level =
        switch (stringLevel) {
          default -> null;
          case "Level 1" -> predefinedSandboxLevels.get(0);
          case "Level 2" -> predefinedSandboxLevels.get(1);
          case "Level 3" -> predefinedSandboxLevels.get(2);
          case "Level 4" -> predefinedSandboxLevels.get(3);
          case "Level 5" -> predefinedSandboxLevels.get(4);
          case "Level 6" -> predefinedSandboxLevels.get(5);
        };
    return level;
  }
}
