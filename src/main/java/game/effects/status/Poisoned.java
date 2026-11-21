package game.effects.status;

import framework.connector.ConnectionPayload;
import game.effects.Effect;

public class Poisoned extends Effect {
  public void endOfTurn(ConnectionPayload pl) {
    this.hero.percentageEnergy(100 - (int)keyValues.get("Percentage"), this.origin, null, this, null, false);
  }
}
