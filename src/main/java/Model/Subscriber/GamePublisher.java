package Model.Subscriber;

import Model.Models.Game;

public class GamePublisher extends Publisher<Game> {

  @Override
  protected Game onStateChanged(Game newState) {
    return newState;
  }
}
