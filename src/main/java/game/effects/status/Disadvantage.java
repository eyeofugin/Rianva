package game.effects.status;

import framework.connector.ConnectionPayload;
import game.effects.Effect;
import utils.MyMaths;

public class Disadvantage extends Effect {
  public void dmgChangeMult(ConnectionPayload pl) {
    pl.dmg = MyMaths.percentageOf(100 - (double) keyValues.get("Change"), pl.dmg);
    this.used = true;
  }
  public void dmgReceivedChangeMult(ConnectionPayload pl) {
    pl.dmg = MyMaths.percentageOf(100 + (double) keyValues.get("Change"), pl.dmg);
    this.used = true;
  }
}
