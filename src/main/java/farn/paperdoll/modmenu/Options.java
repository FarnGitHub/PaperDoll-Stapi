package farn.paperdoll.modmenu;

public enum Options {
    X("X Offset", 0.2F),
    Y("Y Offset", 1.3F),
    SCALE("Scale", 0.15F),
    YAW("Yaw", 5.0F);

    public final String displayName;
    public final float defaultVal;
    @SuppressWarnings("NonFinalFieldInEnum")
    public float value;

    Options(String displayName, float value) {
        this.displayName = displayName;
        this.defaultVal = value;
        this.value = this.defaultVal;

    }
}
