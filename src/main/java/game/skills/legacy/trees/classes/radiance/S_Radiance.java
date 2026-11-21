package game.skills.legacy.trees.classes.radiance;

import framework.Logger;
import framework.connector.ConnectionPayload;
import game.libraries.EffectLibrary;
import game.effects.status.Advantage;
import game.effects.status.Blinded;
import game.skills.Skill;
import game.skills.logic.Condition;

public class S_Radiance extends Skill {
  public void castChange(ConnectionPayload pl) {
    Logger.logLn("S_Radiance.castChange()");
    pl.skill
        .getEffects()
        .add(
            EffectLibrary.getEffect(
                Blinded.class.getName(), 0, 1, new Condition().setSuccessChance(20)));
  }

  public void onMiss(ConnectionPayload pl) {
    Logger.logLn("S_Radiance.onMiss()");
    pl.target.addEffect(EffectLibrary.getEffect(Advantage.class.getName(), 0, 1, null), this.hero);
  }
}
