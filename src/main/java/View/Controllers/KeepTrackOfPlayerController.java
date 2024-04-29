package View.Controllers;

import Main.Models.Player;

public class KeepTrackOfPlayerController {

    private static Player player;

    public static void setInstanceOfPlayer(String playerName) {
        player = new Player();
        player.setName(playerName);
    }

    public static Player getInstanceOfPlayer() {
        return player;
    }

}
