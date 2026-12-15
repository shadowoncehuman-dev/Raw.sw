package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class f56 extends ac3 {
    public final xc0 E;

    public f56(xc0 xc0Var) {
        this.E = xc0Var;
    }

    @Override // defpackage.ac3
    public final boolean r() {
        return false;
    }

    @Override // defpackage.ac3
    public final void s(Throwable th) {
        this.E.resumeWith(Unit.INSTANCE);
    }
}
