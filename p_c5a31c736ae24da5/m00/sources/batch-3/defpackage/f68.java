package defpackage;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class f68 {
    public static final String e = fa2.r("WorkTimer");
    public final j18 a;
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public final Object d = new Object();

    public f68(j18 j18Var) {
        this.a = j18Var;
    }

    public final void a(m58 m58Var) {
        synchronized (this.d) {
            try {
                if (((e68) this.b.remove(m58Var)) != null) {
                    fa2.m().a(e, "Stopping timer for " + m58Var);
                    this.c.remove(m58Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
