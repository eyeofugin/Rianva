package game.skills.legacy.trees.roles.hunger;

import framework.Logger;
import framework.connector.ConnectionPayload;
import game.libraries.EffectLibrary;
import game.effects.status.Advantage;
import game.skills.Skill;

public class S_PreyOnTheWeak extends Skill {
    public void dmgTrigger(ConnectionPayload pl) {
        Logger.logLn("S_PreyOnTheWeak.dmgTrigger()");

        this.hero.addEffect(EffectLibrary.getEffect(Advantage.class.getName(), 0, 0, null), this.hero);
    }
}
