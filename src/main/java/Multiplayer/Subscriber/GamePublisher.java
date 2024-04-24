package Multiplayer.Subscriber;

import Multiplayer.Game;
import Multiplayer.GameStatus;

import java.util.ArrayList;
import java.util.List;

public class GamePublisher extends Publisher<Game> {

    @Override
    protected void onStateChanged(Game newState) {
        if (state == null) {
            state = newState;
            return;
        }
        if (newState.getStatus() == GameStatus.WAITING) {
            System.out.println("The game is waiting for players");
            System.out.println("Current players: " + newState.getPlayers().size());
        } else if (newState.getStatus() == GameStatus.RUNNING) {
            System.out.println("The game is running");
        } else if (newState.getStatus() == GameStatus.ENDED) {
            System.out.println("The game has ended");
            System.out.println("The winner is: " + newState.getWinner().getName());
        } else if (newState.getStatus() == GameStatus.PLAYER_JOINED) {
            System.out.println("Player joined: " + newState.getPlayers().get(newState.getPlayers().size() - 1).getName());
        }
        state = newState;
    }
}
