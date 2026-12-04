package game.skills.heroes.wielder;

import framework.connector.ConnectionPayload;
import game.effects.Effect;
import game.effects.field.RecoveryField;
import game.libraries.EffectLibrary;
import game.skills.Skill;

public class S_PlantCrops extends Skill {
    public void onLeave(ConnectionPayload pl) {
        Effect effect = EffectLibrary.getEffect(RecoveryField.class.getName(), 0, 1, null);
        hero.arena.addFieldEffect(pl.value, effect, hero);
    }
}
