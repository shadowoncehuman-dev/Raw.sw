package defpackage;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract /* synthetic */ class l2 {
    public static /* synthetic */ boolean a(Unsafe unsafe, s2 s2Var, long j, q2 q2Var, q2 q2Var2) {
        while (!unsafe.compareAndSwapObject(s2Var, j, q2Var, q2Var2)) {
            if (unsafe.getObject(s2Var, j) != q2Var) {
                return false;
            }
        }
        return true;
    }
}
