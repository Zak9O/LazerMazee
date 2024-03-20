package Main;

import java.util.ArrayList;
import java.util.List;

public class Level {
    
    private Board board;
    private List<Piece> inventory;
    
    public Level(Board board, List<Piece> inventory) {
        this.board = board;
        this.inventory = inventory;
    }

    public Board getBoard() {
        return board;
    }

    public List<Piece> getInventory() {
        return inventory;
    }
}
