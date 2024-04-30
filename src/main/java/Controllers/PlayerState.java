package Controllers;

import Model.Models.Player;

public class PlayerState {

  private static Player player;

  public static Player getInstanceOfPlayer() {
    return player;
  }

  public static void setInstanceOfPlayer(String playerName) {
    player = new Player();
    player.setName(playerName);
  }
}
