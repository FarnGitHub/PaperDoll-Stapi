package farn.paperdoll;

import net.mine_diver.unsafeevents.listener.EventListener;
import net.modificationstation.stationapi.api.event.mod.InitEvent;
import net.modificationstation.stationapi.api.mod.entrypoint.Entrypoint;
import net.modificationstation.stationapi.api.util.Null;
import org.apache.logging.log4j.Logger;

@SuppressWarnings("unused")
public class PaperDollStapi {

    @Entrypoint.Logger
    public static Logger LOGGER = Null.get();

    @EventListener
    public void init(InitEvent event) {
        PaperDoll.stapiLoad = true;
    }
}
