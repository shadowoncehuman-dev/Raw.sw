package defpackage;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class d7 extends WeakReference {
    public final rk3 a;
    public final boolean b;
    public p36 c;

    public d7(rk3 rk3Var, ns1 ns1Var, ReferenceQueue referenceQueue) {
        super(ns1Var, referenceQueue);
        xq7.j(rk3Var, "Argument must not be null");
        this.a = rk3Var;
        boolean z = ns1Var.x;
        this.c = null;
        this.b = z;
    }
}
