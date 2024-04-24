package Multiplayer.Server;

import Multiplayer.Game;
import Multiplayer.GameStatus;
import Multiplayer.Player;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

@Controller
public class GameController {

    private Game game = new Game();

    @MessageMapping("/triggerUpdate")
    @SendTo("/topic/sessions")
    public Game triggerUpdate() throws Exception {
        game.status = GameStatus.WAITING;
        return game;
    }

    @MessageMapping("/joinGame")
    @SendTo("/topic/sessions")
    public Game joinSession(Player player) throws Exception {
        System.out.println("Player joined: " + player.name);
        game.players.add(player);
        game.status = GameStatus.PLAYER_JOINED;
        return game;
    }
    
    @MessageMapping("/startGame")
    @SendTo("/topic/sessions")
    public Game startGame() throws Exception {
        System.out.println("Starting game");
        game.isGameRunning = true;
        game.status = GameStatus.RUNNING;
        return game;
    }
    
    @MessageMapping("/endGame")
    @SendTo("/topic/sessions")
    public Game endGame(Player player) throws Exception {
        System.out.println("Ending game with winner " + player.name);
        Game innerGame = game;
        innerGame.winner = player;
        innerGame.status = GameStatus.ENDED;
        game = new Game();
        return innerGame;
    }

}
