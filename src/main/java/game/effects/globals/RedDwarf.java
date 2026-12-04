package game.effects.globals;

import framework.connector.ConnectionPayload;
import game.effects.Effect;
import game.effects.status.Advantage;
import game.libraries.EffectLibrary;

public class RedDwarf extends Effect {

    public void dmgChanges(ConnectionPayload pl) {
        pl.value *= 2;
    }
    public void startOfRound(ConnectionPayload pl) {
        pl.arena.queue.peek().addEffect(EffectLibrary.getEffect(Advantage.class.getName(), 0, 0, null), null);
    }
}
