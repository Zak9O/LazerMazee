package Multiplayer.Subscriber;

import Multiplayer.Game;

import java.util.ArrayList;
import java.util.List;

public class GamePublisher extends Publisher<Game> {

    @Override
    protected void onStateChanged(Game newState) {
        boolean samePlayers = state.players.stream().allMatch(player -> newState.players.stream().anyMatch(newPlayer -> newPlayer.name.equals(player.name)));
        
    }
}
