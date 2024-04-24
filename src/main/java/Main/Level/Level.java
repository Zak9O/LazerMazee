package Main.Level;

import Main.Board;
import Main.Difficulty;
import Main.Pieces.Piece;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public class Level {

    @JsonProperty("initialBoard")
    private Board initialBoard;

    @JsonProperty("solutionBoard")
    private Board solutionBoard;

    @JsonProperty("inventory")
    private List<Piece> inventory;

    @JsonProperty("difficulty")
    private Difficulty difficulty;

    @JsonProperty("targetsToHit")
    private int targetsToHit;

    @JsonCreator
    public Level(@JsonProperty("initialBoard") Board initialBoard,
                 @JsonProperty("solutionBoard") Board solutionBoard,
                 @JsonProperty("inventory") List<Piece> inventory,
                 @JsonProperty("targetsToHit") int targetsToHit,
                 @JsonProperty("difficulty") Difficulty difficulty) {
        this.initialBoard = initialBoard;
        this.solutionBoard = solutionBoard;
        this.inventory = inventory;
        this.difficulty = difficulty;
        this.targetsToHit = targetsToHit;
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

    public int getTargetsToHit() {
        return targetsToHit;
    }

    public void setTargetsToHit(int TargetAndMirrorsToHit) {
        this.targetsToHit = TargetAndMirrorsToHit;
    }

    public Difficulty getDifficulty() {
        return difficulty;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Level other = (Level) obj;
        return (this.targetsToHit == other.getTargetsToHit()) && (this.difficulty == other.getDifficulty());
    }
}
