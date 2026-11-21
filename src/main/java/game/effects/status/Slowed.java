package game.effects.status;

import framework.connector.ConnectionPayload;
import game.effects.Effect;
import utils.MyMaths;

public class Slowed extends Effect {
  public void statChangeMult(ConnectionPayload pl) {
    pl.value = MyMaths.percentageOf(100 - (int)keyValues.get("Percentage"), pl.value);
  }
}
