package defpackage;

import android.net.Uri;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class tq6 extends xx {
    public final f31 E;
    public final t21 F;
    public final ue2 G;
    public final wo4 I;
    public final iq6 K;
    public final y54 L;
    public h71 M;
    public final long H = -9223372036854775807L;
    public final boolean J = true;

    public tq6(x54 x54Var, t21 t21Var, wo4 wo4Var) {
        u54 u54Var;
        this.F = t21Var;
        this.I = wo4Var;
        boolean z = true;
        o54 o54Var = new o54();
        jj2 jj2Var = new jj2();
        List list = Collections.EMPTY_LIST;
        g06 g06Var = g06.B;
        s54 s54Var = new s54();
        v54 v54Var = v54.d;
        Uri uri = Uri.EMPTY;
        String string = x54Var.a.toString();
        string.getClass();
        e33 e33VarK = e33.k(e33.o(x54Var));
        if (((Uri) jj2Var.e) != null && ((UUID) jj2Var.d) == null) {
            z = false;
        }
        t78.s(z);
        if (uri != null) {
            u54Var = new u54(uri, null, ((UUID) jj2Var.d) != null ? new r54(jj2Var) : null, null, list, null, e33VarK, -9223372036854775807L);
        } else {
            u54Var = null;
        }
        y54 y54Var = new y54(string, new q54(o54Var), u54Var, new t54(s54Var), d64.K, v54Var);
        this.L = y54Var;
        te2 te2Var = new te2();
        String str = x54Var.b;
        te2Var.m = je4.p(str == null ? "text/x-unknown" : str);
        te2Var.d = x54Var.c;
        te2Var.e = x54Var.d;
        te2Var.f = x54Var.e;
        te2Var.b = x54Var.f;
        String str2 = x54Var.g;
        te2Var.a = str2 != null ? str2 : null;
        this.G = new ue2(te2Var);
        Map map = Collections.EMPTY_MAP;
        Uri uri2 = x54Var.a;
        t78.o(uri2, "The uri must be set.");
        this.E = new f31(uri2, 0L, 1, null, map, 0L, -1L, null, 1);
        this.K = new iq6(-9223372036854775807L, true, false, y54Var);
    }

    public final k64 b(z84 z84Var, r9 r9Var, long j) {
        return new sq6(this.E, this.F, this.M, this.G, this.H, this.I, k(z84Var), this.J, null);
    }

    public final y54 c() {
        return this.L;
    }

    public final void i(k64 k64Var) {
        ((sq6) k64Var).F.O(null);
    }

    public final void r(h71 h71Var) {
        this.M = h71Var;
        s(this.K);
    }

    public final void d() {
    }

    public final void u() {
    }
}
