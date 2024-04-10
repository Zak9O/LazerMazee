package Main.Level;

import Main.Board;
import Main.Orientation;
import Main.Pieces.Piece;
import Main.Pieces.TargetPiece;
import com.sun.org.apache.xpath.internal.functions.FuncFalse;
import com.sun.org.apache.xpath.internal.operations.Or;

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;

public class LevelBuilder {

    private final Board initialBoard;
    private final List<Piece> inventory;

    private final int piecesToHit;

    public LevelBuilder(int targetPiecesToHit) {
        this.piecesToHit = targetPiecesToHit;
        initialBoard = new Board();
        inventory = new ArrayList<>();
    }

    private Piece createPiece(Class<? extends Piece> PieceType, boolean isMovable, boolean isRotatable) {
        try {
            return PieceType.getConstructor(boolean.class, boolean.class).newInstance(isMovable, isRotatable);
        } catch (InstantiationException | IllegalAccessException | InvocationTargetException |
                 NoSuchMethodException e) {
            throw new RuntimeException(e);
        }
    }

    public void placeNonRotatableTargetPieceOnInitialBoard(boolean mustBeHit, Orientation orientation, int x, int y) {
        Piece piece = new TargetPiece(false, false, mustBeHit);
        placePieceOnInitialBoard(piece, orientation, x, y);
    }

    public void placeRotatableTargetPieceOnInitialBoard(boolean mustBeHit, Orientation orientation, int x, int y) {
        Piece piece = new TargetPiece(false, true, mustBeHit);
        placePieceOnInitialBoard(piece, orientation, x, y);
    }

    public void placeRotatableTargetPieceOnInitialBoard(boolean mustBeHit, int x, int y) {
        placeRotatableTargetPieceOnInitialBoard(mustBeHit, Board.DEFAULT_ORIENTATION, x, y);
    }

    public void placeRotatablePieceOnInitialBoard(Class<? extends Piece> PieceType, int x, int y) {
        placeRotatablePieceOnInitialBoard(PieceType, Board.DEFAULT_ORIENTATION, x, y);
    }

    public void placeRotatablePieceOnInitialBoard(Class<? extends Piece> PieceType, Orientation orientation, int x, int y) {
        Piece piece = createPiece(PieceType, false, true);
        placePieceOnInitialBoard(piece, orientation, x, y);
    }

    public void placeNonRotatablePieceOnInitialBoard(Class<? extends Piece> PieceType, Orientation orientation, int x, int y) {
        Piece piece = createPiece(PieceType, false, false);
        placePieceOnInitialBoard(piece, orientation, x, y);
    }

    private void placePieceOnInitialBoard(Piece piece, Orientation orientation, int x, int y) {
        initialBoard.placePiece(piece, orientation, x, y);
    }

    public void addPieceToInventory(Class<? extends Piece> PieceType) {
        Piece piece = createPiece(PieceType, true, true);
        inventory.add(piece);
    }

    public Level build() {
        //TODO: Create functionality for creating solution board
        return new Level(initialBoard, new Board(), inventory, piecesToHit);
    }
}
