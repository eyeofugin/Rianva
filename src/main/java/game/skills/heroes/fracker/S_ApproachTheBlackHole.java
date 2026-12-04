package game.skills.heroes.fracker;

import framework.connector.ConnectionPayload;
import game.effects.globals.Darkness;
import game.skills.Skill;

public class S_ApproachTheBlackHole extends Skill {
    public void castChange(ConnectionPayload pl) {
        if (hero.arena.hasGlobalEffect(Darkness.class)) {
            pl.skill.addLifeSteal(10);
        }
    }
}
