package Main;

public enum MoveStatusCode {
    OK,
    TriedToMoveFixedPiece,
    OccupiedPosition, 
    OutOfBounds,
    PieceNotOnBoard,
    NonRotatablePiece
}
