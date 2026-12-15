package defpackage;

import android.os.Handler;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class yb {
    public static final AtomicInteger a = new AtomicInteger(0);
    public static final AtomicInteger b = new AtomicInteger(0);
    public static final AtomicInteger c = new AtomicInteger(0);
    public static final ConcurrentHashMap d = new ConcurrentHashMap();
    public static final z47 e;
    public static final e9 f;
    public static final e9 g;

    static {
        z47 z47Var = new z47(new u7(3));
        e = z47Var;
        e9 e9Var = new e9(1);
        f = e9Var;
        e9 e9Var2 = new e9(2);
        g = e9Var2;
        ((Handler) z47Var.getValue()).post(e9Var);
        ((Handler) z47Var.getValue()).post(e9Var2);
    }

    public static void a(vh2 vh2Var, int i) {
        int i2 = vh2Var.a;
        wh2 wh2Var = vh2Var.b;
        float f2 = i2 * 0.5f;
        if (f2 < 1.0f) {
            f2 = 1.0f;
        }
        int iH = j93.h(wh2Var.G + i, (int) f2, i2);
        int i3 = wh2Var.G;
        if (iH == i3 || iH == i3 || !wh2Var.H) {
            return;
        }
        wh2Var.G = j93.h(iH, 1, wh2Var.F);
        z50 z50VarC = wh2Var.c();
        if (z50VarC != null) {
            z50VarC.b(wh2Var.G);
        }
    }
}
