package game.skills.heroes.shootingstar;

import framework.connector.ConnectionPayload;
import game.skills.Skill;

public class S_ShootingStar extends Skill {
    public void onSingleTarget(ConnectionPayload pl) {
        hero.coolDown((int)keyValues.get("Cooldown"));
    }
}
