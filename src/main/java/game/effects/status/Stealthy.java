package game.effects.status;

import framework.connector.ConnectionPayload;
import game.effects.Effect;

public class Stealthy extends Effect {
  public void canPerform(ConnectionPayload pl) {
    pl.failure = true;
  }
}
