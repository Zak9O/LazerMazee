package Main;

import Main.Pieces.Piece;
import Main.Pieces.PieceFactory;
import Main.Pieces.TargetPiece;

public class BoardBuilder {
    
    private final Board board;

    public BoardBuilder() {
        board = new Board();
    }

    public void placeNonRotatableTargetPiece(boolean mustBeHit, Orientation orientation, int x, int y) {
        Piece piece = new TargetPiece(false, false, mustBeHit);
        placePiece(piece, orientation, x, y);
    }

    public void placeRotatableTargetPiece(boolean mustBeHit, Orientation orientation, int x, int y) {
        Piece piece = new TargetPiece(false, true, mustBeHit);
        placePiece(piece, orientation, x, y);
    }

    public void placeRotatableTargetPiece(boolean mustBeHit, int x, int y) {
        placeRotatableTargetPiece(mustBeHit, Board.DEFAULT_ORIENTATION, x, y);
    }

    public void placeRotatablePiece(Class<? extends Piece> PieceType, int x, int y) {
        placeRotatablePiece(PieceType, Board.DEFAULT_ORIENTATION, x, y);
    }

    public void placeRotatablePiece(Class<? extends Piece> PieceType, Orientation orientation, int x, int y) {
        Piece piece = PieceFactory.CreatePieceFromClassType(PieceType, false, true);
        placePiece(piece, orientation, x, y);
    }

    public void placeNonRotatablePiece(Class<? extends Piece> PieceType, Orientation orientation, int x, int y) {
        Piece piece = PieceFactory.CreatePieceFromClassType(PieceType, false, false);
        placePiece(piece, orientation, x, y);
    }

    private void placePiece(Piece piece, Orientation orientation, int x, int y) {
        board.placePiece(piece, orientation, x, y);
    }
    
    public Board build() {
        return board;
    }

}
