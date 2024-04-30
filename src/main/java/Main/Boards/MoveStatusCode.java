package Main.Boards;

public enum MoveStatusCode {
  OK,
  TriedToMoveFixedPiece,
  OccupiedPosition,
  OutOfBounds,
  PieceNotOnBoard,
  NonRotatablePiece
}
