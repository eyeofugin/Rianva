package game.effects.status;

import framework.connector.ConnectionPayload;
import game.effects.Effect;

public class Taunted extends Effect {
  public void canPerformCheck(ConnectionPayload pl) {
    pl.failure = pl.failure || performFail(pl);
  }

  private boolean performFail(ConnectionPayload pl) {
    return !pl.target.equals(origin);
  }
}
