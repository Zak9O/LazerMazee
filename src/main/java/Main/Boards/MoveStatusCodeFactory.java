package Main.Boards;

import static Main.Boards.MoveStatusCode.*;

public class MoveStatusCodeFactory {

  public static MoveStatusCode StringToMoveStatusCode(String status) {

    return switch (status) {
      default -> null;
      case "OK" -> OK;
      case "TriedToMoveFixedPiece" -> TriedToMoveFixedPiece;
      case "OccupiedPosition" -> OccupiedPosition;
      case "OutOfBounds" -> OutOfBounds;
      case "PieceNotOnBoard" -> PieceNotOnBoard;
      case "NonRotatablePiece" -> NonRotatablePiece;
    };
  }
}
