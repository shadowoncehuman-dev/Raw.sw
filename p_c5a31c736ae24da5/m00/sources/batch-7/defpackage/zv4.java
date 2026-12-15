package defpackage;

import android.content.Context;
import java.io.File;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class zv4 {
    public static final zv4 a = new zv4();
    public static yv4 b;
    public static ck4 c;

    public static final yv4 a() {
        return c != null ? ck4.g() : new yv4(c());
    }

    public static final yv4 b(Context context) {
        if (c != null) {
            return ck4.g();
        }
        xv4 xv4VarC = c();
        xv4VarC.k = new x90(new File(context.getCacheDir(), "http-cache"), 10485760L);
        return new yv4(xv4VarC);
    }

    public static final xv4 c() {
        xv4 xv4Var = new xv4();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        xv4Var.a(0L, timeUnit);
        xv4Var.z = rq7.b(0L, timeUnit);
        xv4Var.A = rq7.b(0L, timeUnit);
        xv4Var.j = new qn5();
        return xv4Var;
    }
}
