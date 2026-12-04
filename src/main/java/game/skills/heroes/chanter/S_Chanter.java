package game.skills.heroes.chanter;

import framework.connector.ConnectionPayload;
import game.effects.status.Advantage;
import game.libraries.EffectLibrary;
import game.skills.Skill;
import game.skills.logic.Stat;
import utils.MyMaths;

public class S_Chanter extends Skill {
    public void onSingleTarget(ConnectionPayload pl) {
        if (MyMaths.success(hero.getStat(Stat.CURRENT_ENERGY))) {
            pl.target.addEffect(EffectLibrary.getEffect(Advantage.class.getName(), 0,0,null), hero);
        }
    }
}
