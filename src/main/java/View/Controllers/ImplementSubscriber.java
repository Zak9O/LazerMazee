package View.Controllers;

import Main.Models.Game;
import Main.Subscriber.Subscriber;

public class ImplementSubscriber implements Subscriber<Game> {

    public ImplementSubscriber() {
        update(new Game());
    }

    @Override
    public void update(Game state) {
        System.out.println("Player has joined the game");
        state.getPlayers().forEach(player -> System.out.println(player.getName()));

    }
}
