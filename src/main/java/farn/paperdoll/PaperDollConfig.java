package farn.paperdoll;

import net.glasslauncher.mods.gcapi3.api.ConfigEntry;
import net.glasslauncher.mods.gcapi3.api.ConfigRoot;

public class PaperDollConfig {

    @ConfigRoot(value = "paperdoll_config", visibleName = "PaperDoll Config")
    public static Instance instance = new Instance();

    public static class Instance {
        @ConfigEntry(name="Position X", maxValue = Float.MAX_VALUE, minValue = Float.NEGATIVE_INFINITY)
        public Float positionX = (Float)50.0F;

        @ConfigEntry(name="Position Y", maxValue = Float.MAX_VALUE, minValue = Float.NEGATIVE_INFINITY)
        public Float positionY = (Float)320.0F;

        @ConfigEntry(name="Scale", maxValue = Float.MAX_VALUE, minValue = Float.NEGATIVE_INFINITY)
        public Float scale = (Float)80.0F;

        @ConfigEntry(name="Yaw Offset", maxValue = Float.MAX_VALUE, minValue = Float.NEGATIVE_INFINITY)
        public Float yawOffset = (Float)5.0F;
    }

}
