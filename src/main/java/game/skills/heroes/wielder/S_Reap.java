package game.skills.heroes.wielder;

import game.entities.Hero;
import game.skills.Skill;

public class S_Reap extends Skill {
    @Override
    public void customTargetEffect(Hero target) {
        if (hero.arena.hasFieldEffect(target.getPosition())) {
            target.removeNegativeEffects();
        }
    }
}
