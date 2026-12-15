package androidx.media3.exoplayer.hls;

import defpackage.an1;
import defpackage.b91;
import defpackage.b94;
import defpackage.be1;
import defpackage.bt2;
import defpackage.it2;
import defpackage.t21;
import defpackage.y84;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class HlsMediaSource$Factory implements y84 {
    public final jm4 a;
    public y81 b;
    public v60 c;
    public final t58 h = new t58();
    public final vo4 e = new vo4(20);
    public final x61 f = b91.L;
    public wo4 i = new wo4(20);
    public final o71 g = new o71(20);
    public final int k = 1;
    public final long l = -9223372036854775807L;
    public final boolean j = true;
    public boolean d = true;

    public HlsMediaSource$Factory(t21 t21Var) {
        this.a = new jm4(12, t21Var);
    }

    @Override // defpackage.y84
    public final void a(v60 v60Var) {
        this.c = v60Var;
    }

    @Override // defpackage.y84
    public final void c(boolean z) {
        this.d = z;
    }

    @Override // defpackage.y84
    public final b94 d(y54 y54Var) {
        y54Var.b.getClass();
        if (this.b == null) {
            y81 y81Var = new y81();
            y81Var.a = new v60(21);
            this.b = y81Var;
        }
        v60 v60Var = this.c;
        if (v60Var != null) {
            this.b.a = v60Var;
        }
        y81 y81Var2 = this.b;
        y81Var2.b = this.d;
        List list = y54Var.b.e;
        boolean zIsEmpty = list.isEmpty();
        it2 be1Var = this.e;
        if (!zIsEmpty) {
            be1Var = new be1(be1Var, 14, list);
        }
        an1 an1VarA = this.h.A(y54Var);
        wo4 wo4Var = this.i;
        this.f.getClass();
        jm4 jm4Var = this.a;
        return new bt2(y54Var, jm4Var, y81Var2, this.g, an1VarA, wo4Var, new b91(jm4Var, wo4Var, be1Var), this.l, this.j, this.k);
    }

    @Override // defpackage.y84
    public final y84 e(wo4 wo4Var) {
        t78.o(wo4Var, "MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior.");
        this.i = wo4Var;
        return this;
    }

    @Override // defpackage.y84
    public final void b() {
    }
}
