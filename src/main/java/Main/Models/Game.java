package Main.Models;

import java.util.ArrayList;
import java.util.List;

public class Game {

    public Game() {
    }

    private List<Player> players = new ArrayList<>();
    
    private boolean isGameRunning = false;
    
    private Player winner;
    
    private GameStatus status = GameStatus.WAITING;

    private int idOfLevelToBePlayer;
    
    public int getIdOfLevelToBePlayer() {
        return idOfLevelToBePlayer;
    }

    public void setIdOfLevelToBePlayer(int idOfLevelToBePlayer) {
        this.idOfLevelToBePlayer = idOfLevelToBePlayer;
    }

    public List<Player> getPlayers() {
        return players;
    }

    public void setPlayers(List<Player> players) {
        this.players = players;
    }

    public boolean isGameRunning() {
        return isGameRunning;
    }

    public void setGameRunning(boolean gameRunning) {
        isGameRunning = gameRunning;
    }

    public Player getWinner() {
        return winner;
    }

    public void setWinner(Player winner) {
        this.winner = winner;
    }

    public GameStatus getStatus() {
        return status;
    }

    public void setStatus(GameStatus status) {
        this.status = status;
    }
}