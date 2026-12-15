package defpackage;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class rq0 implements dj6 {
    public final AtomicReference a;

    public rq0(dj6 dj6Var) {
        this.a = new AtomicReference(dj6Var);
    }

    public final Iterator iterator() {
        dj6 dj6Var = (dj6) this.a.getAndSet(null);
        if (dj6Var != null) {
            return dj6Var.iterator();
        }
        a66.m("This sequence can be consumed only once.");
        return null;
    }
}
