package defpackage;

import androidx.core.util.Pools;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class d95 extends Pools.SimplePool {
    public final Object z;

    public d95(int i) {
        super(i);
        this.z = new Object();
    }

    public final boolean c(Object obj) {
        boolean zC;
        obj.getClass();
        synchronized (this.z) {
            zC = super.c(obj);
        }
        return zC;
    }

    public final Object f() {
        Object objF;
        synchronized (this.z) {
            objF = super.f();
        }
        return objF;
    }
}
