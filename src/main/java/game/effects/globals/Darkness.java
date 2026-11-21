package game.effects.globals;

import framework.connector.ConnectionPayload;
import game.effects.Effect;
import utils.MyMaths;

public class Darkness extends Effect {

  public void accChange(ConnectionPayload pl) {
    pl.skill.setAccuracy(pl.skill.getAccuracy() - (int)keyValues.get("AccuracyMinus"));
  }
  public void dmgChanges(ConnectionPayload pl) {
    pl.value = MyMaths.percentageOf(100 - (int)keyValues.get("DamageMinus"), pl.value);
  }
}
