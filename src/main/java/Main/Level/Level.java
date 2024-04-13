package Main.Level;

import Main.Board;
import Main.Pieces.Piece;
import java.util.List;

public class Level {
    
    private Board initialBoard;
    private Board solutionBoard;
    private List<Piece> inventory;
    private int targetPiecesToHit;
    private final String difficulty;


    public Level(Board initialBoard, Board solutionBoard, List<Piece> inventory, int targetPiecesToHit, String difficulty) {
        this.initialBoard = initialBoard;
        this.solutionBoard = solutionBoard;
        this.inventory = inventory;
        this.targetPiecesToHit = targetPiecesToHit;
        this.difficulty = difficulty;
    }

    public Board getInitialBoard() {
        return initialBoard;
    }
    public void setInitialBoard(Board initBoard) {
        this.initialBoard = initBoard;
    }

    public Board getSolutionBoard() {
        return solutionBoard;
    }
    public void setSolutionBoard(Board solutionBoard) {
        this.solutionBoard = solutionBoard;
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

    public int getTargetPiecesToHit() {
        return targetPiecesToHit;
    }

    public void setTargetPiecesToHit(int targetPiecesToHit) {
        this.targetPiecesToHit = targetPiecesToHit;
    }

    public String getDifficulty() {
        return difficulty;
    }
}
