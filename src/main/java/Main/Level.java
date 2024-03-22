package Main;

import Main.Pieces.Piece;

import java.util.ArrayList;
import java.util.List;

public class Level {
    
    private Board board;
    private List<Piece> inventory;
    
    public Level() {
        board = new Board();
        inventory = new ArrayList<>();
    }
    
    public Level(Board board) {
        this();
        this.board = board;
    }

    public Board getBoard() {
        return board;
    }

    public List<Piece> getInventory() {
        return inventory;
    }

    public void addPieceToInventory(Piece piece) {
        inventory.add(piece);
    }
}
