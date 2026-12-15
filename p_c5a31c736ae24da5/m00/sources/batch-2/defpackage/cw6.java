package defpackage;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import java.util.Objects;
import java.util.regex.Matcher;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class cw6 extends xx implements gu3 {
    public final boolean E;
    public final Uri F;
    public final t21 G;
    public final wq6 H;
    public final o71 I;
    public final an1 J;
    public final wo4 K;
    public final long L;
    public final qi2 M;
    public final c15 N;
    public final ArrayList O;
    public w21 P;
    public t58 Q;
    public su3 R;
    public h71 S;
    public long T;
    public uv6 U;
    public Handler V;
    public y54 W;

    static {
        z54.a("media3.exoplayer.smoothstreaming");
    }

    public cw6(y54 y54Var, t21 t21Var, c15 c15Var, wq6 wq6Var, o71 o71Var, an1 an1Var, wo4 wo4Var, long j) {
        this.W = y54Var;
        u54 u54Var = y54Var.b;
        u54Var.getClass();
        Uri uriWithAppendedPath = u54Var.a;
        this.U = null;
        if (uriWithAppendedPath.equals(Uri.EMPTY)) {
            uriWithAppendedPath = null;
        } else {
            String str = sq7.a;
            String path = uriWithAppendedPath.getPath();
            if (path != null) {
                Matcher matcher = sq7.g.matcher(path);
                if (matcher.matches() && matcher.group(1) == null) {
                    uriWithAppendedPath = Uri.withAppendedPath(uriWithAppendedPath, "Manifest");
                }
            }
        }
        this.F = uriWithAppendedPath;
        this.G = t21Var;
        this.N = c15Var;
        this.H = wq6Var;
        this.I = o71Var;
        this.J = an1Var;
        this.K = wo4Var;
        this.L = j;
        this.M = k(null);
        this.E = false;
        this.O = new ArrayList();
    }

    public final boolean a(y54 y54Var) {
        u54 u54Var = c().b;
        u54Var.getClass();
        u54 u54Var2 = y54Var.b;
        return u54Var2 != null && u54Var2.a.equals(u54Var.a) && u54Var2.e.equals(u54Var.e) && Objects.equals(u54Var2.c, u54Var.c);
    }

    public final k64 b(z84 z84Var, r9 r9Var, long j) {
        qi2 qi2VarK = k(z84Var);
        wm1 wm1Var = new wm1(((xx) this).A.c, 0, z84Var);
        bw6 bw6Var = new bw6(this.U, this.H, this.S, this.I, this.J, wm1Var, this.K, qi2VarK, this.R, r9Var);
        this.O.add(bw6Var);
        return bw6Var;
    }

    public final synchronized y54 c() {
        return this.W;
    }

    public final void d() {
        this.R.b();
    }

    public final void e(iu3 iu3Var, long j, long j2, boolean z) {
        d15 d15Var = (d15) iu3Var;
        long j3 = d15Var.x;
        f31 f31Var = d15Var.y;
        h07 h07Var = d15Var.A;
        au3 au3Var = new au3(f31Var, h07Var.z, h07Var.A, j, j2, h07Var.y);
        this.K.getClass();
        this.M.G(au3Var, d15Var.z, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public final synchronized void h(y54 y54Var) {
        this.W = y54Var;
    }

    public final void i(k64 k64Var) {
        bw6 bw6Var = (bw6) k64Var;
        for (sg0 sg0Var : bw6Var.J) {
            sg0Var.C(null);
        }
        bw6Var.H = null;
        this.O.remove(k64Var);
    }

    public final void j(iu3 iu3Var, long j, long j2) {
        d15 d15Var = (d15) iu3Var;
        long j3 = d15Var.x;
        f31 f31Var = d15Var.y;
        h07 h07Var = d15Var.A;
        au3 au3Var = new au3(f31Var, h07Var.z, h07Var.A, j, j2, h07Var.y);
        this.K.getClass();
        this.M.H(au3Var, d15Var.z);
        this.U = (uv6) d15Var.C;
        this.T = j - j2;
        y();
        if (this.U.d) {
            this.V.postDelayed(new h35(19, this), Math.max(0L, (this.T + 5000) - SystemClock.elapsedRealtime()));
        }
    }

    public final void m(iu3 iu3Var, long j, long j2, int i) {
        au3 au3Var;
        d15 d15Var = (d15) iu3Var;
        if (i == 0) {
            long j3 = d15Var.x;
            au3Var = new au3(d15Var.y, j);
        } else {
            long j4 = d15Var.x;
            f31 f31Var = d15Var.y;
            h07 h07Var = d15Var.A;
            au3Var = new au3(f31Var, h07Var.z, h07Var.A, j, j2, h07Var.y);
        }
        this.M.M(au3Var, d15Var.z, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }

    public final void r(h71 h71Var) {
        this.S = h71Var;
        Looper looperMyLooper = Looper.myLooper();
        g75 g75Var = ((xx) this).D;
        g75Var.getClass();
        an1 an1Var = this.J;
        an1Var.e(looperMyLooper, g75Var);
        an1Var.b();
        if (this.E) {
            this.R = new so4(28);
            y();
            return;
        }
        this.P = this.G.m();
        t58 t58Var = new t58("SsMediaSource", 2);
        this.Q = t58Var;
        this.R = t58Var;
        this.V = sq7.p(null);
        z();
    }

    public final void u() {
        this.U = this.E ? this.U : null;
        this.P = null;
        this.T = 0L;
        t58 t58Var = this.Q;
        if (t58Var != null) {
            t58Var.O(null);
            this.Q = null;
        }
        Handler handler = this.V;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.V = null;
        }
        this.J.a();
    }

    public final x53 w(iu3 iu3Var, long j, long j2, IOException iOException, int i) {
        long jMin;
        d15 d15Var = (d15) iu3Var;
        long j3 = d15Var.x;
        f31 f31Var = d15Var.y;
        h07 h07Var = d15Var.A;
        au3 au3Var = new au3(f31Var, h07Var.z, h07Var.A, j, j2, h07Var.y);
        int i2 = d15Var.z;
        this.K.getClass();
        Throwable cause = iOException;
        while (true) {
            if (cause == null) {
                jMin = Math.min((i - 1) * 1000, 5000);
                break;
            }
            if ((cause instanceof b15) || (cause instanceof FileNotFoundException) || (cause instanceof xu2) || (cause instanceof mu3) || ((cause instanceof z21) && ((z21) cause).x == 2008)) {
                jMin = -9223372036854775807L;
                break;
            }
            cause = cause.getCause();
        }
        x53 x53Var = jMin == -9223372036854775807L ? t58.D : new x53(0, jMin, false);
        this.M.K(au3Var, i2, iOException, !x53Var.a());
        return x53Var;
    }

    public final void y() {
        iq6 iq6Var;
        char c;
        char c2 = 0;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.O;
            if (i >= arrayList.size()) {
                break;
            }
            bw6 bw6Var = (bw6) arrayList.get(i);
            uv6 uv6Var = this.U;
            bw6Var.I = uv6Var;
            for (sg0 sg0Var : bw6Var.J) {
                jb1 jb1Var = (jb1) sg0Var.B;
                tv6[] tv6VarArr = jb1Var.f.f;
                int i2 = jb1Var.b;
                tv6 tv6Var = tv6VarArr[i2];
                int i3 = tv6Var.k;
                long[] jArr = tv6Var.o;
                tv6 tv6Var2 = uv6Var.f[i2];
                if (i3 == 0 || tv6Var2.k == 0) {
                    jb1Var.g += i3;
                } else {
                    int i4 = i3 - 1;
                    long jB = tv6Var.b(i4) + jArr[i4];
                    long j = tv6Var2.o[0];
                    int i5 = jb1Var.g;
                    if (jB <= j) {
                        jb1Var.g = i5 + i3;
                    } else {
                        jb1Var.g = sq7.f(jArr, j, true) + i5;
                    }
                }
                jb1Var.f = uv6Var;
            }
            j64 j64Var = bw6Var.H;
            j64Var.getClass();
            j64Var.h(bw6Var);
            i++;
        }
        tv6[] tv6VarArr2 = this.U.f;
        int length = tv6VarArr2.length;
        long jMax = Long.MIN_VALUE;
        int i6 = 0;
        long jMax2 = Long.MAX_VALUE;
        while (i6 < length) {
            tv6 tv6Var3 = tv6VarArr2[i6];
            int i7 = tv6Var3.k;
            long[] jArr2 = tv6Var3.o;
            if (i7 > 0) {
                c = c2;
                jMax2 = Math.min(jMax2, jArr2[c]);
                int i8 = tv6Var3.k - 1;
                jMax = Math.max(jMax, tv6Var3.b(i8) + jArr2[i8]);
            } else {
                c = c2;
            }
            i6++;
            c2 = c;
            tv6VarArr2 = tv6VarArr2;
        }
        uv6 uv6Var2 = this.U;
        if (jMax2 == Long.MAX_VALUE) {
            long j2 = uv6Var2.d ? -9223372036854775807L : 0L;
            uv6 uv6Var3 = this.U;
            boolean z = uv6Var3.d;
            iq6Var = new iq6(j2, 0L, 0L, 0L, true, z, z, uv6Var3, c());
        } else if (uv6Var2.d) {
            long j3 = uv6Var2.h;
            if (j3 != -9223372036854775807L && j3 > 0) {
                jMax2 = Math.max(jMax2, jMax - j3);
            }
            long j4 = jMax2;
            long j5 = jMax - j4;
            long jO = j5 - sq7.O(this.L);
            if (jO < 5000000) {
                jO = Math.min(5000000L, j5 / 2);
            }
            iq6Var = new iq6(-9223372036854775807L, j5, j4, jO, true, true, true, this.U, c());
        } else {
            long j6 = uv6Var2.g;
            if (j6 == -9223372036854775807L) {
                j6 = jMax - jMax2;
            }
            long j7 = j6;
            long j8 = jMax2;
            iq6Var = new iq6(-9223372036854775807L, -9223372036854775807L, j8 + j7, j7, j8, 0L, true, false, false, this.U, c(), null);
        }
        s(iq6Var);
    }

    public final void z() {
        if (this.Q.I()) {
            return;
        }
        Map map = Collections.EMPTY_MAP;
        Uri uri = this.F;
        t78.o(uri, "The uri must be set.");
        d15 d15Var = new d15(this.P, new f31(uri, 0L, 1, null, map, 0L, -1L, null, 1), 4, this.N);
        this.Q.Q(d15Var, this, this.K.t(d15Var.z));
    }
}
