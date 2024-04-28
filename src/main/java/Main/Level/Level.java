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

    @JsonProperty("inventory")
    private List<Piece> inventory;

    @JsonProperty("difficulty")
    private Difficulty difficulty;

    @JsonProperty("targetsToHit")
    private int targetsToHit;
    @JsonProperty("id")
    private int id;

    @JsonCreator
    public Level(@JsonProperty("initialBoard") Board initialBoard,
                 @JsonProperty("inventory") List<Piece> inventory,
                 @JsonProperty("targetsToHit") int targetsToHit,
                 @JsonProperty("difficulty") Difficulty difficulty, @JsonProperty("id") int id) {
        this.initialBoard = initialBoard;
        this.inventory = inventory;
        this.difficulty = difficulty;
        this.targetsToHit = targetsToHit;
        this.id = id;
    }

    public Board getInitialBoard() {
        return initialBoard;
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

    public Difficulty getDifficulty() {
        return difficulty;
    }

    public int getId() {
        return id;
    }

    @Override
    public int hashCode() {
        int result = 7;
        int c1,c2,c3,c4,c5;
        c1 = this.targetsToHit;
        c2 = this.difficulty.hashCode();
        c3 = this.id;
        c4 = this.initialBoard.hashCode();
        c5 = this.inventory.hashCode();
        result = 37*result* (c1+c2+c3+c4+c5);
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Level other = (Level) obj;
        return (this.targetsToHit == other.getTargetsToHit()) && (this.difficulty == other.getDifficulty()) && (this.id == other.id) && (this.inventory.equals(other.getInventory())) && (this.initialBoard.equals(other.getInitialBoard()));
    }
}
