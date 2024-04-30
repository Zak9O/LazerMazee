package Main;

import Main.Boards.Board;
import Main.Boards.SandboxBoard;
import Main.Boards.StandardBoard;
import Main.Orientations.*;
import Main.Pieces.Piece;
import Main.Pieces.PieceFactory;
import Main.Pieces.TargetAndMirror;

public class BoardBuilder {

    private final Board board;

    public BoardBuilder(Class<? extends Board> boardType) {
        if (boardType == StandardBoard.class) {
            this.board = new StandardBoard();
        } else {
            this.board = new SandboxBoard();
        }
    }

    public void placeNonRotatableTargetAndMirrorPiece(boolean mustBeHit, Orientation orientation, double x, double y) {
        Piece piece = new TargetAndMirror(false, false, mustBeHit);
        placePiece(piece, orientation, x, y);
    }

    public void placeRotatableTargetAndMirrorPiece(boolean mustBeHit, Orientation orientation, double x, double y) {
        Piece piece = new TargetAndMirror(false, true, mustBeHit);
        placePiece(piece, orientation, x, y);
    }

    public void placeRotatableTargetAndMirrorPiece(boolean mustBeHit, double x, double y) {
        placeRotatableTargetAndMirrorPiece(mustBeHit, Board.DEFAULT_ORIENTATION, x, y);
    }

    public void placeMovableAndRotatableTargetAndMirrorPiece(boolean mustBeHit, Orientation orientation, double x, double y) {
        Piece piece = new TargetAndMirror(true, true, mustBeHit);
        placePiece(piece, orientation, x, y);
    }


    public void placeRotatablePiece(Class<? extends Piece> PieceType, double x, double y) {
        placeRotatablePiece(PieceType, Board.DEFAULT_ORIENTATION, x, y);
    }

    public void placeRotatablePiece(Class<? extends Piece> PieceType, Orientation orientation, double x, double y) {
        Piece piece = PieceFactory.CreatePieceFromClassType(PieceType, false, true);
        placePiece(piece, orientation, x, y);
    }


    public void placeNonRotatablePiece(Class<? extends Piece> PieceType, Orientation orientation, double x, double y) {
        Piece piece = PieceFactory.CreatePieceFromClassType(PieceType, false, false);
        placePiece(piece, orientation, x, y);
    }


    public void placeMovableAndRotatablePiece(Class<? extends Piece> PieceType, Orientation orientation, double x, double y) {
        Piece piece = PieceFactory.CreatePieceFromClassType(PieceType, true, true);
        placePiece(piece, orientation, x, y);
    }


    private void placePiece(Piece piece, Orientation orientation, double x, double y) {
        board.placePiece(piece, orientation, x, y);
    }


    public Board build() {
        return board;
    }

}
