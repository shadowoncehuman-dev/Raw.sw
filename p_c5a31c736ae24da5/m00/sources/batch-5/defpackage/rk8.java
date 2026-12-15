package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class rk8 {
    public static final ok a = new ok(0);

    public static synchronized void a() {
        ok okVar = a;
        Iterator it = ((mk) okVar.values()).iterator();
        if (it.hasNext()) {
            ((rk8) it.next()).getClass();
            throw null;
        }
        okVar.clear();
    }
}
