package Main;

import Main.Pieces.Piece;

import java.util.ArrayList;
import java.util.List;

public class Level {
    
    private Board initialBoard;
    private Board solutionBoard;
    private List<Piece> inventory;
    
    public Level() {
        board = new Board();
        inventory = new ArrayList<>();
    }
    
    public Level() {
        this();
    }

    public Board getInitialBoard() {
        return initialBoard;
    }
    public void setInitialBoard(Board initBoard) {
        this.initialBoard = initBoard;
    }

    public List<Piece> getInventory() {
        return inventory;
    }



    public void setInventory(List<Piece> inventory) {
        this.inventory = inventory;
    }

    public void addPieceToInventory(Piece piece) {
        inventory.add(piece);
    }
}
