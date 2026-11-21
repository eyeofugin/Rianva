package game.skills.heroes.marximus;

import framework.connector.ConnectionPayload;
import game.skills.Skill;

public class S_March extends Skill {

    public void castChange(ConnectionPayload pl) {
        pl.skill.addMove((int)keyValues.get("Move"));
    }
}
