package Main.Pieces;

import Main.Point;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class classToPNGPiecesFactory {


    static String targetAndMirrorPath = "file:src/main/Resources/Pieces/TargetAndMirrorPiece.png";
    static String laserPiecePath = "file:src/main/Resources/Pieces/LaserPiece.png";
    static String beamSplitterPath = "file:src/main/Resources/Pieces/BeamSplitterPiece.png";
    static String doubleMirrorPath = "file:src/main/Resources/Pieces/DoubleMirrorPiece.png";
    static String checkpointPath = "file:src/main/Resources/Pieces/CheckpointPiece.png";
    static String cellBlockerPath = "file:src/main/Resources/Pieces/CellBlockerPiece.png";
    static String flickerPath = "file:src/main/Resources/Pieces/FlickerPiece.png";
    static String wallPath = "file:src/main/Resources/Pieces/WallPiece.png";


    public static Image pieceClassToPNG(Class<? extends Piece> piece) {

        String imagePath;

        Image image;

        imagePath = switch (piece.getSimpleName()) {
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
