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
                imagePath = "file:src/Main/Resources/TargetAndMirrorPiece.png";
                break;
            case "LaserPiece":
                imagePath = "file:src/Main/Resources/LaserPiece.png";
                break;
            case "BeamSplitter" :
                imagePath = "file:src/Main/Resources/BeamSplitterPiece.png";
                break;
            case "DoubleMirror" :
                imagePath = "file:src/Main/Resources/DoubleMirrorPiece.png";
                break;
            case "Checkpoint" :
                imagePath = "file:src/Main/Resources/CheckpointPiece.png";
                break;
            case "CellBlocker" :
                imagePath = "file:src/Main/Resources/CellBlockerPiece.png";
                break;
            default:
                imagePath = "";
                break;
        }

        return new Image(imagePath);
    }
}
