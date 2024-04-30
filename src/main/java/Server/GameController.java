package Server;

import Main.Models.Game;
import Main.Models.GameStatus;
import Main.Models.Player;
import java.util.Random;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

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
        game.getPlayers().add(player);
        game.setStatus(GameStatus.WAITING);
        return game;
    }
    
    @MessageMapping("/startGame")
    @SendTo("/topic/sessions")
    public Game startGame() throws Exception {
        int levelNumber = new Random().nextInt(1,16);
        game.setIdOfLevelToBePlayer(levelNumber);
        game.setGameRunning(true);
        game.setStatus(GameStatus.RUNNING);
        return game;
    }
    
    @MessageMapping("/endGame")
    @SendTo("/topic/sessions")
    public Game endGame(Player player) throws Exception {
        Game innerGame = game;
        innerGame.setWinner(player);
        innerGame.setStatus(GameStatus.ENDED);
        game = new Game();
        return innerGame;
    }

}
