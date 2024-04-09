package Main.Level;

import Main.Board;
import Main.Pieces.Piece;
import java.util.List;

public class Level {

    private Board initialBoard;
    private Board solutionBoard;
    private List<Piece> inventory;
    private int TargetAndMirrorsToHit;


    public Level(Board initialBoard, Board solutionBoard, List<Piece> inventory, int TargetAndMirrorsToHit) {
        this.initialBoard = initialBoard;
        this.solutionBoard = solutionBoard;
        this.inventory = inventory;
        this.TargetAndMirrorsToHit = TargetAndMirrorsToHit;
    }

    public Level() {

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

    public int getTargetAndMirrorsToHit() {
        return TargetAndMirrorsToHit;
    }

    public void setTargetAndMirrorsToHit(int TargetAndMirrorsToHit) {
        this.TargetAndMirrorsToHit = TargetAndMirrorsToHit;
    }
}
