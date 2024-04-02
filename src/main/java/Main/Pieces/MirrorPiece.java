package Main.Pieces;

import Main.Orientation;

public class MirrorPiece extends Piece {
    
    public MirrorPiece() {
        super();
    }

    public MirrorPiece(boolean isMovable, boolean isRotatable, Orientation orientation) {
        super(isMovable, isRotatable, orientation);
    }

    public MirrorPiece(boolean isMovable, boolean isRotatable) {
        super(isMovable, isRotatable);
    }
}
