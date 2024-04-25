package Main.Pieces;

import java.awt.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class classToPNGPiecesFactory {


    static String targetAndMirrorPath = "file:src/main/Resources/Pieces/TargetAndMirrorPiece.png";
    static String laserPiecePath = "file:src/main/Resources/Pieces/LaserPiece.png";
    static String beamSplitterPath = "file:src/main/Resources/Pieces/BeamSplitterPiece.png";
    static String doubleMirrorPath = "file:src/main/Resources/Pieces/DoubleMirrorPiece.png";
    static String checkpointPath = "file:src/main/Resources/Pieces/CheckpointPiece.png";
    static String cellBlockerPath = "file:src/main/Resources/Pieces/CellBlockerPiece.png";


    public static Image pieceClassToPNG(Class<? extends Piece> piece) {

        String imagePath;

        Image image;

        switch (piece.getSimpleName()) {
            case "TargetAndMirror" :
                imagePath = targetAndMirrorPath;
                break;
            case "LaserPiece":
                imagePath = laserPiecePath;
                break;
            case "BeamSplitter" :
                imagePath = beamSplitterPath;
                break;
            case "DoubleMirror" :
                imagePath = doubleMirrorPath;
                break;
            case "Checkpoint" :
                imagePath = checkpointPath;
                break;
            case "CellBlocker" :
                imagePath = cellBlockerPath;
                break;
            default:
                imagePath = "";
                break;
        }

        return new Image(imagePath);
    }
}
