package Main.Pieces;

import java.lang.reflect.InvocationTargetException;

public class PieceFactory {


    public static Piece stringToPiece(String PieceName, boolean isMovable, boolean isRotatable, boolean MustBeHit) {
        Piece piece;

        switch (PieceName) {
            default:
                piece = null;
                break;
            case "TargetAndMirror":
                piece = new TargetAndMirror(isMovable, isRotatable, MustBeHit);
                break;
            case "BeamSplitter":
                piece = new BeamSplitter(isMovable, isRotatable);
                break;
            case "CellBlocker":
                piece = new CellBlocker(isMovable, isRotatable);
                break;
            case "LaserPiece":
                piece = new LaserPiece(isMovable, isRotatable);
                break;
            case "DoubleMirror":
                piece = new DoubleMirror(isMovable, isRotatable);
                break;
            case "Checkpoint":
                piece = new Checkpoint(isMovable, isRotatable);
                break;
            case  "Flicker":
                piece = new Flicker(isMovable,isRotatable);
                break;
            case  "Wall":
                piece = new WallPiece(isMovable,isRotatable);
        }
        return piece;
    }

    public static Piece stringToPiece(String pieceName) {
        return stringToPiece(pieceName,true,true,false);
    }

    public static Piece stringToPiece_MustBeHitTrue(String pieceName) {
        return stringToPiece(pieceName,true,true,true);
    }

    public static Piece stringToPieceNonRotatablePiece(String pieceName) {
        return stringToPiece(pieceName,false,false,false);
    }

    public static Piece stringToPieceNonMoveablePiece(String pieceName) {
        return stringToPiece(pieceName,false,false,false);
    }




    public static Piece CreatePieceFromClassType(Class<? extends Piece> PieceType, boolean isMovable, boolean isRotatable, boolean isATarget) {
        try {
            if (PieceType == TargetAndMirror.class) {
                return PieceType.getConstructor(boolean.class, boolean.class, boolean.class).newInstance(isMovable, isRotatable, isATarget);
            } else {
                return PieceType.getConstructor(boolean.class, boolean.class).newInstance(isMovable, isRotatable);
            }
        } catch (InvocationTargetException | InstantiationException | IllegalAccessException |
                 NoSuchMethodException e) {
            throw new RuntimeException(e);
        }
    }

    public static Piece CreatePieceFromClassType(Class<? extends Piece> PieceType, boolean isMovable, boolean isRotatable) {
        return CreatePieceFromClassType(PieceType, isMovable, isRotatable, false);
    }

}
