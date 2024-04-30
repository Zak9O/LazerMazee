package Model.Models;

import java.util.ArrayList;
import java.util.List;

public class Game {

  private final List<Player> players = new ArrayList<>();
  private Player winner;
  private GameStatus status = GameStatus.WAITING;
  private int idOfLevelToBePlayer;

  public Game() {}

  public int getIdOfLevelToBePlayer() {
    return idOfLevelToBePlayer;
  }

  public void setIdOfLevelToBePlayer(int idOfLevelToBePlayer) {
    this.idOfLevelToBePlayer = idOfLevelToBePlayer;
  }

  public List<Player> getPlayers() {
    return players;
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
