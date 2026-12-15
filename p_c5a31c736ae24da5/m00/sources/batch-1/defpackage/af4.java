package defpackage;

import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class af4 extends e71 {
    @Override // defpackage.e71
    public final void c(Object obj, Object obj2) {
        bf4 bf4Var = (bf4) obj;
        bf4Var.getClass();
        ArrayDeque arrayDeque = bf4.b;
        synchronized (arrayDeque) {
            arrayDeque.offer(bf4Var);
        }
    }
}
