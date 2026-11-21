package game.effects.status;

import framework.connector.ConnectionPayload;
import game.effects.Effect;
import game.libraries.EffectLibrary;
import game.effects.stat.Shaken;
import utils.MyMaths;

public class Frost extends Effect {

  public void onDamage(ConnectionPayload pl) {
    addStack();
  }

  public void statChange(ConnectionPayload pl) {
    pl.value = MyMaths.percentageOf(100 - (int) keyValues.get("Percentage"), pl.value);
  }

  @Override
  public void addStacks(int amount) {
    stacks += amount;
    if (stacks == (int) keyValues.get("MaxStack")) {
      hero.addEffect(EffectLibrary.getEffect(Stunned.class.getName(), 0, 0, null), null);
      stacks = 0;
    }
  }
}
