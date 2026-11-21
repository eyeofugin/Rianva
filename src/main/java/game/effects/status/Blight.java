package game.effects.status;

import framework.connector.ConnectionPayload;
import game.effects.Effect;
import game.effects.stat.Brittle;

public class Blight extends Effect {
  public void onDamage(ConnectionPayload pl) {
    this.addStack();
  }
  @Override
  public void addStacks(int amount) {
    this.stacks += amount;
    if (this.stacks == (int) this.keyValues.get("MaxStack")) {
      this.hero.energy((int) keyValues.get("NrgLoss"), null, null, this, null, false);
      this.stacks = 0;
    }
  }
}
