package Main;

public class PieceWithCoordinates {

    private int x;
    private int y;

    private Piece piece;

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public Piece getPiece() {
        return piece;
    }

    public PieceWithCoordinates(Piece piece, int x, int y) {
        this.x = x;
        this.y = y;
        this.piece = piece;
    }
}
