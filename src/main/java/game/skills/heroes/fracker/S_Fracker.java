package game.skills.heroes.fracker;

import framework.connector.ConnectionPayload;
import game.effects.hero.Consumption;
import game.libraries.EffectLibrary;
import game.skills.Skill;

public class S_Fracker extends Skill {
    public void onEffectAdded(ConnectionPayload pl) {
        hero.addEffect(EffectLibrary.getEffect(Consumption.class.getName(), 1, 0, null), hero);
    }
}
