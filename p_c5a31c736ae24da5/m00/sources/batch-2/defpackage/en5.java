package defpackage;

import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.WritableNativeMap;
import java.util.Map;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class en5 {
    public static final Map b = x14.U(new Pair[]{new Pair(23, "select"), new Pair(66, "select"), new Pair(62, "select"), new Pair(126, "play"), new Pair(127, "pause"), new Pair(85, "playPause"), new Pair(89, "rewind"), new Pair(90, "fastForward"), new Pair(86, "stop"), new Pair(87, "next"), new Pair(88, "previous"), new Pair(19, "up"), new Pair(22, "right"), new Pair(20, "down"), new Pair(21, "left"), new Pair(165, "info"), new Pair(82, "menu"), new Pair(166, "channelUp"), new Pair(167, "channelDown")});
    public int a;

    public static void a(ReactContext reactContext, String str, int i, int i2) {
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        writableNativeMap.putString("eventType", str);
        writableNativeMap.putInt("eventKeyAction", i2);
        if (i != -1) {
            writableNativeMap.putInt("tag", i);
        }
        reactContext.emitDeviceEvent("onHWKeyEvent", writableNativeMap);
    }
}
