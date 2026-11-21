package game.effects.status;

import framework.connector.ConnectionPayload;
import game.effects.Effect;
import utils.MyMaths;
import utils.Utils;

public class Fast extends Effect {
  public void statChangeMult(ConnectionPayload pl) {
    pl.value = MyMaths.percentageOf(100 + (int)keyValues.get("Percentage"), pl.value);
  }
}
