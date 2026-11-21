package game.effects.status;

import framework.connector.ConnectionPayload;
import game.effects.Effect;
import utils.MyMaths;
import utils.Utils;

public class Blinded extends Effect {
  public void baseStatChange(ConnectionPayload pl) {
    pl.value = MyMaths.percentageOf(100 - (int)keyValues.get("Percentage"), pl.value);
  }
}
