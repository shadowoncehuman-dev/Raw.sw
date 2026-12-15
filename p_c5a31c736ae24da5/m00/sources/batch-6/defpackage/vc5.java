package defpackage;

import android.net.Uri;
import android.os.Looper;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class vc5 extends xx {
    public final t21 E;
    public final k84 F;
    public final an1 G;
    public final wo4 H;
    public final int I;
    public final ue2 J;
    public boolean K = true;
    public long L = -9223372036854775807L;
    public boolean M;
    public boolean N;
    public h71 O;
    public y54 P;

    public vc5(y54 y54Var, t21 t21Var, k84 k84Var, an1 an1Var, wo4 wo4Var, int i, ue2 ue2Var) {
        this.P = y54Var;
        this.E = t21Var;
        this.F = k84Var;
        this.G = an1Var;
        this.H = wo4Var;
        this.I = i;
        this.J = ue2Var;
    }

    public final boolean a(y54 y54Var) {
        u54 u54Var = c().b;
        u54Var.getClass();
        u54 u54Var2 = y54Var.b;
        return u54Var2 != null && u54Var2.a.equals(u54Var.a) && u54Var2.h == u54Var.h && Objects.equals(u54Var2.f, u54Var.f);
    }

    public final k64 b(z84 z84Var, r9 r9Var, long j) {
        w21 w21VarM = this.E.m();
        h71 h71Var = this.O;
        if (h71Var != null) {
            w21VarM.w(h71Var);
        }
        u54 u54Var = c().b;
        u54Var.getClass();
        Uri uri = u54Var.a;
        ((xx) this).D.getClass();
        return new sc5(uri, w21VarM, new t58(6, (d12) this.F.y), this.G, new wm1(((xx) this).A.c, 0, z84Var), this.H, k(z84Var), this, r9Var, u54Var.f, this.I, this.J, sq7.O(u54Var.h), null);
    }

    public final synchronized y54 c() {
        return this.P;
    }

    public final synchronized void h(y54 y54Var) {
        this.P = y54Var;
    }

    public final void i(k64 k64Var) {
        sc5 sc5Var = (sc5) k64Var;
        if (sc5Var.V) {
            for (rc6 rc6Var : sc5Var.S) {
                rc6Var.k();
                tm1 tm1Var = rc6Var.h;
                if (tm1Var != null) {
                    tm1Var.c(rc6Var.e);
                    rc6Var.h = null;
                    rc6Var.g = null;
                }
            }
        }
        sc5Var.J.O(sc5Var);
        sc5Var.O.removeCallbacksAndMessages(null);
        sc5Var.P = null;
        sc5Var.n0 = true;
    }

    public final void r(h71 h71Var) {
        this.O = h71Var;
        Looper looperMyLooper = Looper.myLooper();
        looperMyLooper.getClass();
        g75 g75Var = ((xx) this).D;
        g75Var.getClass();
        an1 an1Var = this.G;
        an1Var.e(looperMyLooper, g75Var);
        an1Var.b();
        y();
    }

    public final void u() {
        this.G.a();
    }

    public final void y() {
        kb7 iq6Var = new iq6(this.L, this.M, this.N, c());
        if (this.K) {
            iq6Var = new tc5(iq6Var);
        }
        s(iq6Var);
    }

    public final void z(long j, zh6 zh6Var, boolean z) {
        if (j == -9223372036854775807L) {
            j = this.L;
        }
        boolean zB = zh6Var.b();
        if (!this.K && this.L == j && this.M == zB && this.N == z) {
            return;
        }
        this.L = j;
        this.M = zB;
        this.N = z;
        this.K = false;
        y();
    }

    public final void d() {
    }
}
