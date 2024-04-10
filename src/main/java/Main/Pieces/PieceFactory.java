package Main.Pieces;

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

    public static void main(String[] args) {
        Piece piece = StringToPiece("TargetPiece", true, true, true);
        System.out.println(piece);
    }


}
