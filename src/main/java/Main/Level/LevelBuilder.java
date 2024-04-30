package Main.Level;

import Main.BoardBuilder;
import Main.Boards.Board;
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

    private final int id;


    public LevelBuilder(Class<? extends Board> boardType, int targetPiecesToHit, Difficulty difficulty, int id) {
        this.piecesToHit = targetPiecesToHit;
        initialBoard = new BoardBuilder(boardType);
        inventory = new ArrayList<>();
        this.difficulty = difficulty;
        this.id = id;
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
        return new Level(initialBoard.build(), inventory, piecesToHit, difficulty, id);
    }
}
