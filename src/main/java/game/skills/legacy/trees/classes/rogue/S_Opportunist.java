package game.skills.legacy.trees.classes.rogue;

import framework.Logger;
import framework.connector.ConnectionPayload;
import game.libraries.EffectLibrary;
import game.effects.status.Advantage;
import game.effects.hero.Initiative;
import game.skills.Skill;
import utils.Utils;

public class S_Opportunist extends Skill {
  public void onCrit(ConnectionPayload pl) {
    Logger.logLn("S_Opportunist.onCrit()");
    ConnectionPayload.CondEffectImpact impact =
        Utils.condTriggerChanges(this.hero, this, null, null);
    if (ConnectionPayload.CondEffectImpact.ALLOW.equals(impact)
        || this.hero.hasPermanentEffect(Advantage.class)) {
      this.hero.addEffect(
          EffectLibrary.getEffect(Initiative.class.getName(), 0, 0, null), this.hero);
    } else {
      this.hero.addEffect(
          EffectLibrary.getEffect(Advantage.class.getName(), 0, 0, null), this.hero);
    }
  }
}
