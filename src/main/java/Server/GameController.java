package Server;

import Main.Models.Game;
import Main.Models.GameStatus;
import Main.Models.Player;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

import java.util.Random;

@Controller
public class GameController {

    private Game game = new Game();

    @MessageMapping("/triggerUpdate")
    @SendTo("/topic/sessions")
    public Game triggerUpdate() throws Exception {
        game.setStatus(GameStatus.WAITING);
        return game;
    }

    @MessageMapping("/joinGame")
    @SendTo("/topic/sessions")
    public Game joinSession(Player player) throws Exception {
        System.out.println("Player joined: " + player.getName());
        game.getPlayers().add(player);
        game.setStatus(GameStatus.WAITING);
        return game;
    }
    
    @MessageMapping("/startGame")
    @SendTo("/topic/sessions")
    public Game startGame() throws Exception {
        System.out.println("Starting game");
        int levelNumber = new Random().nextInt(1,16);
        game.setIdOfLevelToBePlayer(levelNumber);
        game.setGameRunning(true);
        game.setStatus(GameStatus.RUNNING);
        return game;
    }
    
    @MessageMapping("/endGame")
    @SendTo("/topic/sessions")
    public Game endGame(Player player) throws Exception {
        System.out.println("Ending game with winner " + player.getName());
        Game innerGame = game;
        innerGame.setWinner(player);
        innerGame.setStatus(GameStatus.ENDED);
        game = new Game();
        return innerGame;
    }

}
