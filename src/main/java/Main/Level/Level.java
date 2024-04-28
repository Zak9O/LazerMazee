package Main.Level;


import Main.Boards.Board;
import Main.Boards.StandardBoard;
import Main.Difficulty;
import Main.Pieces.Piece;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public class Level {

    @JsonProperty("initialBoard")
    private StandardBoard initialBoard;

    @JsonProperty("inventory")
    private List<Piece> inventory;

    @JsonProperty("difficulty")
    private Difficulty difficulty;

    @JsonProperty("targetsToHit")
    private int targetsToHit;
    @JsonProperty("id")
    private int id;

    @JsonCreator
    public Level(@JsonProperty("initialBoard") StandardBoard initialBoard,
                 @JsonProperty("inventory") List<Piece> inventory,
                 @JsonProperty("targetsToHit") int targetsToHit,
                 @JsonProperty("difficulty") Difficulty difficulty, @JsonProperty("id") int id) {
        this.initialBoard = initialBoard;
        this.inventory = inventory;
        this.difficulty = difficulty;
        this.targetsToHit = targetsToHit;
        this.id = id;
    }

    public StandardBoard getInitialBoard() {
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
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Level other = (Level) obj;
        return (this.targetsToHit == other.getTargetsToHit()) && (this.difficulty == other.getDifficulty()) && (this.id == other.id);
    }
}
