package game.skills.heroes.marximus;

import game.effects.status.Bleeding;
import game.effects.status.Poisoned;
import game.entities.Hero;
import game.skills.Skill;

public class S_KeepGoing extends Skill {

    @Override
    public void customTargetEffect(Hero target) {
        target.removeEffectByName(Bleeding.class.getName());
        target.removeEffectByName(Poisoned.class.getName());
    }
}
