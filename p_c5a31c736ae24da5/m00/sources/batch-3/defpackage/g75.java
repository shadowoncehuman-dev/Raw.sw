package defpackage;

import android.media.metrics.LogSessionId;
import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class g75 {
    public static final g75 c;
    public final String a;
    public final k66 b;

    static {
        new g75("");
        c = new g75("preload");
    }

    public g75(String str) {
        k66 k66Var;
        this.a = str;
        if (Build.VERSION.SDK_INT >= 31) {
            k66Var = new k66();
            k66Var.x = LogSessionId.LOG_SESSION_ID_NONE;
        } else {
            k66Var = null;
        }
        this.b = k66Var;
    }

    public final synchronized LogSessionId a() {
        k66 k66Var;
        k66Var = this.b;
        k66Var.getClass();
        return (LogSessionId) k66Var.x;
    }
}
