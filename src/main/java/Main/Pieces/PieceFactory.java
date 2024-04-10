package Main.Pieces;

public class PieceFactory {


    public static Piece StringToPiece(String PieceName, boolean isMovable, boolean isRotatable, boolean MustBeHit) {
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
            case "DoubleMirrorPiece":
                piece = new DoubleMirror(isMovable, isRotatable);
                break;
            case "Checkpoint":
                piece = new Checkpoint(isMovable, isRotatable);
                break;
        }
        return piece;
    }

    public static void main(String[] args) {
        Piece piece = StringToPiece("TargetAndMirror", true, true, true);
        System.out.println(piece);
    }


}
