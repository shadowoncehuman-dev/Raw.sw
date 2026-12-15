package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class qz6 extends k4 {
    public final AtomicReference a = new AtomicReference(null);

    @Override // defpackage.k4
    public final boolean a(j4 j4Var) {
        AtomicReference atomicReference = this.a;
        if (atomicReference.get() != null) {
            return false;
        }
        atomicReference.set(q58.c);
        return true;
    }

    @Override // defpackage.k4
    public final rt0[] b(j4 j4Var) {
        this.a.set(null);
        return l70.a;
    }
}
