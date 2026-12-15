package androidx.media3.exoplayer.smoothstreaming;

import defpackage.b94;
import defpackage.t21;
import defpackage.y84;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class SsMediaSource$Factory implements y84 {
    public final wq6 a;
    public final t21 b;
    public final o71 c;
    public final t58 d;
    public wo4 e;
    public final long f;

    public SsMediaSource$Factory(t21 t21Var) {
        wq6 wq6Var = new wq6();
        wq6Var.y = t21Var;
        wq6Var.z = new v60(21);
        this.a = wq6Var;
        this.b = t21Var;
        this.d = new t58();
        this.e = new wo4(20);
        this.f = 30000L;
        this.c = new o71(20);
        wq6Var.x = true;
    }

    @Override // defpackage.y84
    public final void a(v60 v60Var) {
        this.a.z = v60Var;
    }

    @Override // defpackage.y84
    public final void c(boolean z) {
        this.a.x = z;
    }

    @Override // defpackage.y84
    public final b94 d(y54 y54Var) {
        y54Var.b.getClass();
        r21 r21Var = new r21(28);
        List list = y54Var.b.e;
        return new cw6(y54Var, this.b, !list.isEmpty() ? new d74(r21Var, list, 14, false) : r21Var, this.a, this.c, this.d.A(y54Var), this.e, this.f);
    }

    @Override // defpackage.y84
    public final y84 e(wo4 wo4Var) {
        t78.o(wo4Var, "MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior.");
        this.e = wo4Var;
        return this;
    }
}
