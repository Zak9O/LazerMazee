package Main;

import Main.Level.Level;
import Main.Level.PredefinedLevels;
import Main.Pieces.Piece;
import java.util.Random;
import java.util.List;
import static Main.Difficulty.EASY;
import static Main.Difficulty.MEDIUM;

public class GameEngine {
    
    private Level level;
    private Board board;
    private List<Piece> inventory;
    private GameModes gameMode;

    public Board getBoard() {
        return board;
    }
    private int currentLevel;
    private int lives;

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

    public void setGameMode(GameModes gameMode) {
        this.gameMode = gameMode;
    }
    public void selectGameMode(GameModes gameMode) {
        this.setGameMode(gameMode);
        this.level = PredefinedLevels.level1;
        this.currentLevel = 1;
        this.lives = 3;
    }
    public void selectGameMode(GameModes gameMode, Difficulty difficulty) {
        this.setGameMode(gameMode);
        this.setLevel(chooseRandomLevel(difficulty));
    }

    public Level chooseRandomLevel(Difficulty difficulty) {
        Random random = new Random();
        if (difficulty.equals(EASY)) {
            int range = PredefinedLevels.getSizeEasy();
            int randomNumber = random.nextInt(range);
            return PredefinedLevels.getEasyLevel(randomNumber);
        }
        else if (difficulty.equals(MEDIUM)) {
            int range = PredefinedLevels.getSizeMedium();
            int randomNumber = random.nextInt(range);
            return PredefinedLevels.getMediumLevel(randomNumber);
        } else {
            int range = PredefinedLevels.getSizeHard();
            int randomNumber = random.nextInt(range);
            return PredefinedLevels.getHardLevel(randomNumber);
        }
    }
    public void loadNextLevel() {
        this.level = PredefinedLevels.values()[currentLevel];
    }
    public void setBoard(Board board) {
        this.board = board;
    }

    public void setLives(int lives) {
        this.lives = lives;
    }

    public int getLives() {
        return this.lives;
    }

    public void decreaseLives(int lives) {
        this.lives = this.lives - lives;
    }
}
