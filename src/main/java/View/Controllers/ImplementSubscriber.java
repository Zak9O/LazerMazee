package View.Controllers;

import Main.Models.Game;
import Main.Subscriber.Subscriber;

public class OnlineViewForGameController implements Subscriber<Game> {

    public OnlineViewForGameController() {
        update(new Game());
    }

    @Override
    public void update(Game state) {
        System.out.println("Player has joined the game");
        state.getPlayers().forEach(player -> System.out.println(player.getName()));

    }
}
