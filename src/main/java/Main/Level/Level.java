package Main.Level;

import Main.Board;
import Main.Pieces.Piece;
import java.util.List;

public class Level {
    
    private Board initialBoard;
    private Board solutionBoard;
    private List<Piece> inventory;
    private int targetPiecesToHit;


    public Level(Board initialBoard, Board solutionBoard, List<Piece> inventory, int targetPiecesToHit) {
        this.initialBoard = initialBoard;
        this.solutionBoard = solutionBoard;
        this.inventory = inventory;
        this.targetPiecesToHit = targetPiecesToHit;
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

    public static Level getLevel(int index) {
        Level[] levels = PredefinedLevels.values();
        if (index >= 0 && index < levels.length) {
            System.out.println("Level: " + levels[index]);
            return levels[index];
        } else {
            return null;
        }
    }
}
