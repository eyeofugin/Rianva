package game.effects.status;

import framework.connector.ConnectionPayload;
import game.effects.Effect;
import game.skills.logic.DamageMode;
import utils.MyMaths;

public class Burning extends Effect {

  public void onDamage(ConnectionPayload pl) {
    this.addStack();
  }

  public void statChange(ConnectionPayload pl) {
    pl.value = MyMaths.percentageOf(100 - (int) keyValues.get("Percentage"), pl.value);
  }
  @Override
  public void addStacks(int amount) {
    this.stacks += amount;
    if (this.stacks == (int) this.keyValues.get("MaxStacks")) {
      this.hero.percentageDamage(
          (int) keyValues.get("MaxStackDmgPercentage"),
          DamageMode.EFFECT,
          this.origin,
          null,
          this,
          null,
          0);
      this.stacks = 0;
    }
  }
}
