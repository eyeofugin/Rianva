package game.effects.status;

import framework.connector.ConnectionPayload;
import game.effects.Effect;

public class Flawless extends Effect {
  public void castChange(ConnectionPayload pl) {
    pl.skill.setMaxCd(pl.skill.getMaxCd()-1);
  }
}
