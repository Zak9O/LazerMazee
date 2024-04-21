package Main.Level;

import Main.Board;
import Main.BoardBuilder;
import Main.Difficulty;
import Main.Pieces.Piece;
import Main.Pieces.PieceFactory;

import java.util.ArrayList;
import java.util.List;

public class LevelBuilder {

    public final BoardBuilder initialBoard;
    private final List<Piece> inventory;

    private final int piecesToHit;
    private final Difficulty difficulty;

    public LevelBuilder(int targetPiecesToHit, Difficulty difficulty) {
        this.piecesToHit = targetPiecesToHit;
        initialBoard = new BoardBuilder();
        inventory = new ArrayList<>();
        this.difficulty = difficulty;
    }


    public void addPieceToInventory(Class<? extends Piece> PieceType) {
        Piece piece = PieceFactory.CreatePieceFromClassType(PieceType, true, true);
        inventory.add(piece);
    }

    public void addTargetAndMirrorPieceToInventory(Class<? extends Piece> PieceType) {
        Piece piece = PieceFactory.CreatePieceFromClassType(PieceType, true, true, true);
        inventory.add(piece);
    }


    public Level build() {
        //TODO: Create functionality for creating solution board
        return new Level(initialBoard.build(), new Board(), inventory, piecesToHit, difficulty);
    }
}
