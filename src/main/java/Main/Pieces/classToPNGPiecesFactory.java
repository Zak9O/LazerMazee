package Main.Pieces;

import java.awt.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class classToPNGPiecesFactory {

    public static Image pieceClassToPNG(Class<? extends Piece> piece) {

        String imagePath;

        Image image;

        switch (piece.getSimpleName()) {
            case "TargetAndMirror" :
                imagePath = "file:src/main/java/Main/Resources/TargetAndMirrorPiece.png";
                break;
            case "LaserPiece":
                imagePath = "file:src/main/java/Main/Resources/LaserPiece.png";
                break;
            case "BeamSplitter" :
                imagePath = "file:src/main/java/Main/Resources/BeamSplitterPiece.png";
                break;
            case "DoubleMirror" :
                imagePath = "file:src/main/java/Main/Resources/DoubleMirrorPiece.png";
                break;
            case "Checkpoint" :
                imagePath = "file:src/main/java/Main/Resources/CheckpointPiece.png";
                break;
            case "CellBlocker" :
                imagePath = "file:src/main/java/Main/Resources/CellBlockerPiece.png";
                break;
            default:
                // Default image path or handle unknown piece types
                imagePath = ""; // We could provide a default image path or handle this case appropriately
                break;
        }

        return new Image(imagePath);
    }
}
