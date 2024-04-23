package Multiplayer;

import java.util.ArrayList;
import java.util.List;

public class Game {

    public Game(boolean isSubscriptionCheck) {
        this.isSubscriptionCheck = isSubscriptionCheck;
    }

    public Game() {
    }

    public List<Player> players = new ArrayList<>();
    
    public boolean isSubscriptionCheck = false;
    
    public boolean isGameRunning = false;
    
    public Player winner;
    
    public GameStatus status = GameStatus.WAITING;
    
}
