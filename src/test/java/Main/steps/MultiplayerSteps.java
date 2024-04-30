package Main.steps;

import Main.Multiplayer.OnlineGameController;
import Main.Models.Game;
import Main.Models.GameStatus;
import Main.Models.Player;
import Main.Subscriber.Subscriber;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import junit.framework.Assert;

import java.util.HashMap;
import java.util.Map;

public class MultiplayerSteps {

    private final Map<Integer, OnlineGameController> clients = new HashMap<>();
    private final Map<Integer, Game> receivedGames = new HashMap<>();
    private final Map<Integer, Player> players = new HashMap<>();

    private void sleepThread() {
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    @Given("a running server")
    public void aRunningServer() {
        // You must write `mvn spring-boot:run` in the terminal in the root of the project to start the server 
        // If the server have no been started, the remaining tests will fail
    }

    @And("client{int} is connected to the server")
    public void clientIsConnectedToTheServer(int arg0) {
        OnlineGameController gameController = new TestGameController(
                new Subscriber<Game>() {
                    @Override
                    public void update(Game state) {
                        receivedGames.put(arg0, state);
                    }
                }
        );
        Player player =
                new Player("Player" + arg0);
        gameController.connectToServer(player);
        sleepThread();
        clients.put(arg0, gameController);
        players.put(arg0, player);
    }

    @When("client{int} joins the server")
    public void clientJoinsTheServer(int arg0) {
        OnlineGameController client = new TestGameController(
                new Subscriber<Game>() {
                    @Override
                    public void update(Game state) {
                        receivedGames.put(arg0, state);
                    }
                }
        );
        Player player = new Player("Player" + arg0);
        players.put(arg0, player);
        client.connectToServer(player);
        sleepThread();
    }


    @Then("client{int} receives a game with two players")
    public void clientReceivesAGameWithTwoPlayers(int arg0) {
        Game game = receivedGames.get(arg0);
        boolean samePlayers = game.getPlayers().stream().allMatch(
                player -> players.values().stream().anyMatch(
                        p -> p.getName().equals(player.getName())));
        boolean twoPlayers = game.getPlayers().size() == 2;
        Assert.assertTrue(samePlayers && twoPlayers);
    }

    @When("client{int} starts a game")
    public void clientStartsAGame(int arg0) {
        OnlineGameController client = clients.get(arg0);
        client.startGame();
        sleepThread();
    }

    @And("a running game")
    public void aRunningGame() {
        clients.values().stream().toList().get(0).startGame();
        sleepThread();
    }

    @When("client{int} ends the game")
    public void clientEndsTheGame(int arg0) {
        OnlineGameController client = clients.get(arg0);
        client.endGame(players.get(arg0));
        sleepThread();
    }

    @Then("client{int} and client{int} receives a game with a status {string}")
    public void clientAndClientReceivesAGameWithAStatus(int arg0, int arg1, String arg2) {
        Game game1 = receivedGames.get(arg0);
        Game game2 = receivedGames.get(arg1);
        GameStatus status = GameStatus.valueOf(arg2);
        Assert.assertEquals(game1.getStatus(), status);
        Assert.assertEquals(game2.getStatus(), status);
    }

    @And("client{int} is connected to the server with singleton")
    public void clientIsConnectedToTheServerWithSingleton(int num) {
        clients.put(num, OnlineGameController.getInstance());
        OnlineGameController.getInstance().connectToServer(new Player("Player" + num));
        OnlineGameController.getInstance().addSubscriber(new Subscriber<Game>() {
            @Override
            public void update(Game state) {
                receivedGames.put(num, state);
            }
        });
        sleepThread();
    }

    @Then("client{int} receives a game with a status {string}")
    public void clientReceivesAGameWithAStatus(int num, String status) {
        Game game = receivedGames.get(num);
        OnlineGameController.getInstance().stop();
        Assert.assertEquals(game.getStatus(), GameStatus.valueOf(status));
    }

    @Then("client{int} ends the game to clean up")
    public void clientEndsTheGameToCleanUp(int arg0) {
        clients.get(arg0).endGame(players.get(arg0));
    }

    private static class TestGameController extends OnlineGameController {
        public TestGameController(Subscriber<Game> subscriber) {
            super();
            addSubscriber(subscriber);
        }
    }
}
