package androidx.media3.exoplayer.dash;

import defpackage.b94;
import defpackage.t21;
import defpackage.y84;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class DashMediaSource$Factory implements y84 {
    public final qi2 a;
    public final t21 b;
    public final t58 c;
    public final o71 d;
    public wo4 e;
    public final long f;
    public final long g;

    public DashMediaSource$Factory(t21 t21Var) {
        qi2 qi2Var = new qi2(t21Var);
        this.a = qi2Var;
        this.b = t21Var;
        this.c = new t58();
        this.e = new wo4(20);
        this.f = 30000L;
        this.g = 5000000L;
        this.d = new o71(20);
        ((y81) qi2Var.A).b = true;
    }

    @Override // defpackage.y84
    public final void a(v60 v60Var) {
        y81 y81Var = (y81) this.a.A;
        y81Var.getClass();
        y81Var.a = v60Var;
    }

    @Override // defpackage.y84
    public final void b() {
        ((y81) this.a.A).getClass();
    }

    @Override // defpackage.y84
    public final void c(boolean z) {
        ((y81) this.a.A).b = z;
    }

    @Override // defpackage.y84
    public final b94 d(y54 y54Var) {
        y54Var.b.getClass();
        q11 q11Var = new q11();
        List list = y54Var.b.e;
        return new y11(y54Var, this.b, !list.isEmpty() ? new d74(q11Var, list, 14, false) : q11Var, this.a, this.d, this.c.A(y54Var), this.e, this.f, this.g);
    }

    @Override // defpackage.y84
    public final y84 e(wo4 wo4Var) {
        t78.o(wo4Var, "MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior.");
        this.e = wo4Var;
        return this;
    }
}
