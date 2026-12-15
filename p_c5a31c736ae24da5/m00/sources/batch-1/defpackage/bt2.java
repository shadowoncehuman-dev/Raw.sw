package defpackage;

import android.net.Uri;
import android.os.Looper;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class bt2 extends xx {
    public final y81 E;
    public final jm4 F;
    public final o71 G;
    public final an1 H;
    public final wo4 I;
    public final boolean J;
    public final int K;
    public final b91 L;
    public final long M;
    public t54 N;
    public h71 O;
    public y54 P;

    static {
        z54.a("media3.exoplayer.hls");
    }

    public bt2(y54 y54Var, jm4 jm4Var, y81 y81Var, o71 o71Var, an1 an1Var, wo4 wo4Var, b91 b91Var, long j, boolean z, int i) {
        this.P = y54Var;
        this.N = y54Var.c;
        this.F = jm4Var;
        this.E = y81Var;
        this.G = o71Var;
        this.H = an1Var;
        this.I = wo4Var;
        this.L = b91Var;
        this.M = j;
        this.J = z;
        this.K = i;
    }

    public static vs2 y(long j, List list) {
        vs2 vs2Var = null;
        for (int i = 0; i < list.size(); i++) {
            vs2 vs2Var2 = (vs2) list.get(i);
            long j2 = ((ys2) vs2Var2).B;
            if (j2 > j || !vs2Var2.I) {
                if (j2 > j) {
                    break;
                }
            } else {
                vs2Var = vs2Var2;
            }
        }
        return vs2Var;
    }

    @Override // defpackage.b94
    public final boolean a(y54 y54Var) {
        y54 y54VarC = c();
        u54 u54Var = y54VarC.b;
        u54Var.getClass();
        u54 u54Var2 = y54Var.b;
        return u54Var2 != null && u54Var2.a.equals(u54Var.a) && u54Var2.e.equals(u54Var.e) && Objects.equals(u54Var2.c, u54Var.c) && y54VarC.c.equals(y54Var.c);
    }

    @Override // defpackage.b94
    public final k64 b(z84 z84Var, r9 r9Var, long j) {
        qi2 qi2VarK = k(z84Var);
        wm1 wm1Var = new wm1(this.A.c, 0, z84Var);
        h71 h71Var = this.O;
        g75 g75Var = this.D;
        g75Var.getClass();
        return new rs2(this.E, this.L, this.F, h71Var, this.H, wm1Var, this.I, qi2VarK, r9Var, this.G, this.J, this.K, g75Var);
    }

    @Override // defpackage.b94
    public final synchronized y54 c() {
        return this.P;
    }

    @Override // defpackage.b94
    public final void d() throws IOException {
        b91 b91Var = this.L;
        t58 t58Var = b91Var.D;
        if (t58Var != null) {
            t58Var.b();
        }
        Uri uri = b91Var.H;
        if (uri != null) {
            a91 a91Var = (a91) b91Var.A.get(uri);
            a91Var.y.b();
            IOException iOException = a91Var.G;
            if (iOException != null) {
                throw iOException;
            }
        }
    }

    @Override // defpackage.b94
    public final synchronized void h(y54 y54Var) {
        this.P = y54Var;
    }

    @Override // defpackage.b94
    public final void i(k64 k64Var) {
        rs2 rs2Var = (rs2) k64Var;
        rs2Var.y.B.remove(rs2Var);
        for (qt2 qt2Var : rs2Var.Q) {
            if (qt2Var.a0) {
                for (pt2 pt2Var : qt2Var.S) {
                    pt2Var.k();
                    tm1 tm1Var = ((rc6) pt2Var).h;
                    if (tm1Var != null) {
                        tm1Var.c(((rc6) pt2Var).e);
                        ((rc6) pt2Var).h = null;
                        ((rc6) pt2Var).g = null;
                    }
                }
            }
            os2 os2Var = qt2Var.A;
            a91 a91Var = (a91) os2Var.g.A.get(os2Var.e[os2Var.r.k()]);
            if (a91Var != null) {
                a91Var.H = false;
            }
            os2Var.n = null;
            qt2Var.G.O(qt2Var);
            qt2Var.O.removeCallbacksAndMessages(null);
            qt2Var.e0 = true;
            qt2Var.P.clear();
        }
        rs2Var.N = null;
    }

    @Override // defpackage.xx
    public final void r(h71 h71Var) {
        this.O = h71Var;
        Looper looperMyLooper = Looper.myLooper();
        looperMyLooper.getClass();
        g75 g75Var = this.D;
        g75Var.getClass();
        an1 an1Var = this.H;
        an1Var.e(looperMyLooper, g75Var);
        an1Var.b();
        qi2 qi2VarK = k(null);
        u54 u54Var = c().b;
        u54Var.getClass();
        Uri uri = u54Var.a;
        b91 b91Var = this.L;
        b91Var.getClass();
        b91Var.E = sq7.p(null);
        b91Var.C = qi2VarK;
        b91Var.F = this;
        Map map = Collections.EMPTY_MAP;
        t78.o(uri, "The uri must be set.");
        d15 d15Var = new d15(((t21) b91Var.x.y).m(), new f31(uri, 0L, 1, null, map, 0L, -1L, null, 1), 4, b91Var.y.h());
        t78.s(b91Var.D == null);
        t58 t58Var = new t58("DefaultHlsPlaylistTracker:MultivariantPlaylist", 2);
        b91Var.D = t58Var;
        t58Var.Q(d15Var, b91Var, b91Var.z.t(d15Var.z));
    }

    @Override // defpackage.xx
    public final void u() {
        b91 b91Var = this.L;
        b91Var.H = null;
        b91Var.I = null;
        b91Var.G = null;
        b91Var.K = -9223372036854775807L;
        b91Var.D.O(null);
        b91Var.D = null;
        HashMap map = b91Var.A;
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            ((a91) it.next()).y.O(null);
        }
        b91Var.E.removeCallbacksAndMessages(null);
        b91Var.E = null;
        map.clear();
        this.H.a();
    }

    public final void z(at2 at2Var) {
        long j;
        iq6 iq6Var;
        long j2;
        long jO;
        long j3;
        boolean z = at2Var.p;
        boolean z2 = at2Var.g;
        e33 e33Var = at2Var.r;
        long j4 = at2Var.u;
        long jO2 = at2Var.e;
        int i = at2Var.d;
        long j5 = at2Var.h;
        long jC0 = z ? sq7.c0(j5) : -9223372036854775807L;
        long j6 = (i == 2 || i == 1) ? jC0 : -9223372036854775807L;
        b91 b91Var = this.L;
        et2 et2Var = b91Var.G;
        et2Var.getClass();
        ps2 ps2Var = new ps2(et2Var);
        long j7 = 0;
        if (b91Var.J) {
            zs2 zs2Var = at2Var.v;
            long j8 = j5 - b91Var.K;
            boolean z3 = at2Var.o;
            long j9 = z3 ? j8 + j4 : -9223372036854775807L;
            long jO3 = at2Var.p ? sq7.O(sq7.A(this.M)) - (j5 + j4) : 0L;
            long j10 = this.N.a;
            if (j10 != -9223372036854775807L) {
                jO = sq7.O(j10);
            } else {
                if (jO2 != -9223372036854775807L) {
                    j2 = j4 - jO2;
                } else {
                    j2 = zs2Var.d;
                    if (j2 == -9223372036854775807L || at2Var.n == -9223372036854775807L) {
                        j2 = zs2Var.c;
                        if (j2 == -9223372036854775807L) {
                            j2 = 3 * at2Var.m;
                        }
                    }
                }
                jO = j2 + jO3;
            }
            long j11 = j4 + jO3;
            long jK = sq7.k(jO, jO3, j11);
            t54 t54Var = c().c;
            boolean z4 = t54Var.d == -3.4028235E38f && t54Var.e == -3.4028235E38f && zs2Var.c == -9223372036854775807L && zs2Var.d == -9223372036854775807L;
            s54 s54VarA = this.N.a();
            s54VarA.a = sq7.c0(jK);
            s54VarA.d = z4 ? 1.0f : this.N.d;
            s54VarA.e = z4 ? 1.0f : this.N.e;
            t54 t54Var2 = new t54(s54VarA);
            this.N = t54Var2;
            if (jO2 == -9223372036854775807L) {
                jO2 = j11 - sq7.O(t54Var2.a);
            }
            if (z2) {
                j7 = jO2;
            } else {
                vs2 vs2VarY = y(jO2, at2Var.s);
                if (vs2VarY != null) {
                    j3 = ((ys2) vs2VarY).B;
                } else if (!e33Var.isEmpty()) {
                    xs2 xs2Var = (xs2) e33Var.get(sq7.d(e33Var, Long.valueOf(jO2), true));
                    vs2 vs2VarY2 = y(jO2, xs2Var.J);
                    j3 = vs2VarY2 != null ? ((ys2) vs2VarY2).B : ((ys2) xs2Var).B;
                }
                j7 = j3;
            }
            iq6Var = new iq6(j6, jC0, j9, at2Var.u, j8, j7, true, !z3, i == 2 && at2Var.f, ps2Var, c(), this.N);
        } else {
            if (jO2 == -9223372036854775807L || e33Var.isEmpty()) {
                j = 0;
            } else {
                if (!z2 && jO2 != j4) {
                    jO2 = ((ys2) ((xs2) e33Var.get(sq7.d(e33Var, Long.valueOf(jO2), true)))).B;
                }
                j = jO2;
            }
            long j12 = at2Var.u;
            iq6Var = new iq6(j6, jC0, j12, j12, 0L, j, true, false, true, ps2Var, c(), null);
        }
        s(iq6Var);
    }
}
