package farn.paperdoll.modmenu;

public enum Options {
    X("X Multiplier", "x",0.2F),
    Y("Y Multiplier", "y",1.3F),
    SCALE("Scale", "scale",0.15F),
    YAW("Yaw", "yaw",5.0F);

    public final String displayName;
    public final String key;
    public final float defaultVal;
    @SuppressWarnings("NonFinalFieldInEnum")
    public float value;

    Options(String displayName, String key, float value) {
        this.displayName = displayName;
        this.key = key;
        this.defaultVal = value;
        this.value = this.defaultVal;
    }
}
