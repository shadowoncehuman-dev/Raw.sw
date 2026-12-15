package defpackage;

import android.util.Log;
import com.facebook.react.bridge.ReactMarker;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class dj {
    public static int c;
    public static boolean d;
    public static volatile Long e;
    public static volatile Long f;
    public static volatile boolean g;
    public static volatile boolean h;
    public static zo1 j;
    public static final zh2 k;
    public static final dj a = new dj();
    public static final CopyOnWriteArrayList b = new CopyOnWriteArrayList();
    public static volatile iz6 i = iz6.x;

    static {
        zh2 zh2Var = new zh2();
        zh2Var.a = new yh2();
        k = zh2Var;
        Log.d("ExpoAppMetrics", "Creating manager");
        ReactMarker.addListener(new bj(0));
    }

    public final synchronized void a(ej ejVar, long j2, String str, Map map) {
        try {
            if (d) {
                return;
            }
            CopyOnWriteArrayList copyOnWriteArrayList = b;
            String str2 = ejVar.x;
            ej.y.getClass();
            copyOnWriteArrayList.add(new zd4("", eb7.c(), ej.z.x, str2, j2 / 1000.0d, str, null, map != null ? new JSONObject(map).toString() : null, 129));
        } catch (Throwable th) {
            throw th;
        }
    }
}
