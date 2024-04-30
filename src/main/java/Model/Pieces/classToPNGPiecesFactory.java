package Model.Pieces;

import javafx.scene.image.Image;

public class classToPNGPiecesFactory {

  private static final String targetAndMirrorPath =
      "file:src/main/Resources/Pieces/TargetAndMirrorPiece.png";
  private static final String laserPiecePath = "file:src/main/Resources/Pieces/LaserPiece.png";
  private static final String beamSplitterPath =
      "file:src/main/Resources/Pieces/BeamSplitterPiece.png";
  private static final String doubleMirrorPath =
      "file:src/main/Resources/Pieces/DoubleMirrorPiece.png";
  private static final String checkpointPath = "file:src/main/Resources/Pieces/CheckpointPiece.png";
  private static final String cellBlockerPath =
      "file:src/main/Resources/Pieces/CellBlockerPiece.png";
  private static final String flickerPath = "file:src/main/Resources/Pieces/FlickerPiece.png";
  private static final String wallPath = "file:src/main/Resources/Pieces/WallPiece.png";

  public static Image pieceClassToPNG(Class<? extends Piece> piece) {

    String imagePath;

    imagePath =
        switch (piece.getSimpleName()) {
          case "TargetAndMirror" -> targetAndMirrorPath;
          case "LaserPiece" -> laserPiecePath;
          case "BeamSplitter" -> beamSplitterPath;
          case "DoubleMirror" -> doubleMirrorPath;
          case "Checkpoint" -> checkpointPath;
          case "CellBlocker" -> cellBlockerPath;
          case "Flicker" -> flickerPath;
          case "WallPiece" -> wallPath;
          default -> "";
        };

    return new Image(imagePath);
  }
}
