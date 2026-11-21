package game.effects.globals;

import framework.connector.ConnectionPayload;
import game.effects.Effect;
import utils.MyMaths;

public class GloriousDay extends Effect {

  public void healChanges(ConnectionPayload pl) {
    pl.heal = MyMaths.percentageOf(100 + (int) keyValues.get("Heal"), pl.heal);
  }

  public void shieldChanges(ConnectionPayload pl) {
    pl.shield = MyMaths.percentageOf(100 + (int) keyValues.get("Shield"), pl.shield);

  }
}
