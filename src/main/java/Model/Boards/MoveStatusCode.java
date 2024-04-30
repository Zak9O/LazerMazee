package Model.Boards;

public enum MoveStatusCode {
  OK,
  TriedToMoveFixedPiece,
  OccupiedPosition,
  OutOfBounds,
  PieceNotOnBoard,
  NonRotatablePiece
}
