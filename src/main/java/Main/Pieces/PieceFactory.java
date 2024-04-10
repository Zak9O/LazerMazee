package Main.Pieces;

import java.lang.reflect.InvocationTargetException;

public class PieceFactory {


    public static Piece StringToPiece(String PieceName, boolean isMovable, boolean isRotatable, boolean MustBeHit) {
        Piece piece;

        switch (PieceName) {
            default:
                piece = null;
                break;
            case "TargetPiece":
                piece = new TargetPiece(isMovable, isRotatable, MustBeHit);
                break;
            case "BeamSplitterPiece":
                piece = new BeamSplitterPiece(isMovable, isRotatable);
                break;
            case "CellBlockerPiece":
                piece = new CellBlockerPiece(isMovable, isRotatable);
                break;
            case "LaserPiece":
                piece = new LaserPiece(isMovable, isRotatable);
                break;
            case "DoubleMirrorPiece":
                piece = new DoubleMirrorPiece(isMovable, isRotatable);
                break;
            case "CheckpointPiece":
                piece = new CheckpointPiece(isMovable, isRotatable);
                break;
        }
        return piece;
    }
    
    public static Piece CreatePieceFromClassType(Class<? extends Piece> PieceType, boolean isMovable, boolean isRotatable, boolean mustBeHit) {
        try {
            // Only the TargetPiece has the mustBeHit attribute
            if (PieceType == TargetPiece.class) {
                return PieceType.getConstructor(boolean.class, boolean.class, boolean.class).newInstance(isMovable, isRotatable, mustBeHit);
            } else {
                return PieceType.getConstructor(boolean.class, boolean.class).newInstance(isMovable, isRotatable);
            }
        } catch (InvocationTargetException | InstantiationException | IllegalAccessException | NoSuchMethodException e) {
            throw new RuntimeException(e);
        }

    }

    public static Piece CreatePieceFromClassType(Class<? extends Piece> PieceType, boolean isMovable, boolean isRotatable) {
        return CreatePieceFromClassType(PieceType, isMovable, isRotatable, false);
    }

}
