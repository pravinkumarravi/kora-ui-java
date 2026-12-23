/**
 * Default-package bridge matching kbc's HostMap::default_kora() directly
 * without modifying kbc/KoraVM/kora-emu.
 */
public final class KoraHost {
    private KoraHost() {}

    public static native void printInt(int value);
    public static native void log(String msg);
    public static native void gpioWrite(int pin, int value);
    public static native int gpioRead(int pin);
    public static native int sensorTempC();

    public static native int displayCreateView(int viewId);
    public static native int displayImportBuffer(int vmoId, int width, int height, int stride);
    public static native int displayPresent(int acquireFence, int releaseFence);
}
