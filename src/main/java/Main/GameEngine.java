package Main;

import Main.Level.Level;
import Main.Level.PredefinedLevels;
import Main.Pieces.Piece;

import java.util.List;

public class GameEngine {
    
    private Level level;
    private Board board;
    private List<Piece> inventory;

    public Board getBoard() {
        return board;
    }

    public List<Piece> getInventory() {
        return inventory;
    }

    public void setInventory(List<Piece> inventory) {
        this.inventory = inventory;
    }
    
    public void placePiece(Piece piece, int x, int y) {
        inventory.remove(piece);
        board.placePiece(piece, x, y);
    }

    public Level getLevel() {
        return level;
    }

    public void setLevel(Level level) {
        this.level = level;
    }

    public int getLevelNumber() {
        Level currentLevel = getLevel();

        Level[] predefinedLevels = PredefinedLevels.values();

        for (int i = 0; i < predefinedLevels.length; i++) {
            if (predefinedLevels[i] == currentLevel) {
                return i + 1;
            }
        }
        return -1;
    }
}
