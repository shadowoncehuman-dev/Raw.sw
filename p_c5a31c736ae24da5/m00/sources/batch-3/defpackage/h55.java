package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import android.os.Trace;
import android.util.Pair;
import android.view.Surface;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class h55 implements lv7 {
    public e33 a;
    public ue2 b;
    public long c;
    public long d;
    public int e;
    public Executor f;
    public final /* synthetic */ l55 g;

    public h55(l55 l55Var, Context context) {
        this.g = l55Var;
        sq7.K(context);
        c33 c33Var = e33.y;
        this.a = g06.B;
        this.d = -9223372036854775807L;
        this.f = l55.q;
    }

    @Override // defpackage.lv7
    public final void a() {
        l55 l55Var = this.g;
        if (l55Var.n == 2) {
            return;
        }
        p57 p57Var = l55Var.k;
        if (p57Var != null) {
            p57Var.a.removeCallbacksAndMessages(null);
        }
        l55Var.l = null;
        l55Var.n = 2;
    }

    @Override // defpackage.lv7
    public final boolean b() {
        return false;
    }

    @Override // defpackage.lv7
    public final void c(float f) {
        l55 l55Var = this.g;
        l55Var.i.c(f);
        l55Var.e.c(f);
    }

    @Override // defpackage.lv7
    public final Surface d() {
        t78.s(false);
        throw null;
    }

    @Override // defpackage.lv7
    public final void e(Surface surface, zq6 zq6Var) {
        l55 l55Var = this.g;
        Pair pair = l55Var.l;
        if (pair != null && ((Surface) pair.first).equals(surface) && ((zq6) l55Var.l.second).equals(zq6Var)) {
            return;
        }
        l55Var.l = Pair.create(surface, zq6Var);
        int i = zq6Var.a;
    }

    @Override // defpackage.lv7
    public final boolean f() {
        return false;
    }

    @Override // defpackage.lv7
    public final void g() {
        l55 l55Var = this.g;
        if (l55Var.d) {
            l55Var.e.g();
        }
    }

    @Override // defpackage.lv7
    public final void h() {
        l55 l55Var = this.g;
        if (l55Var.d) {
            l55Var.e.h();
        }
    }

    @Override // defpackage.lv7
    public final void i(ue2 ue2Var, long j, int i, List list) {
        t78.s(false);
        this.a = e33.k(list);
        this.b = ue2Var;
        te2 te2VarA = ue2Var.a();
        sl0 sl0Var = ue2Var.D;
        if (sl0Var == null || !sl0Var.d()) {
            sl0Var = sl0.h;
        }
        te2VarA.C = sl0Var;
        te2VarA.a();
        throw null;
    }

    @Override // defpackage.lv7
    public final void j(long j) {
        this.c = j;
    }

    @Override // defpackage.lv7
    public final void k() {
        long j = this.d;
        l55 l55Var = this.g;
        if (l55Var.o >= j) {
            l55Var.e.k();
        }
    }

    @Override // defpackage.lv7
    public final void l(int i) {
        this.g.e.l(i);
    }

    @Override // defpackage.lv7
    public final void m() {
        int i = zq6.c.a;
        this.g.l = null;
    }

    @Override // defpackage.lv7
    public final void n(u44 u44Var) {
        this.f = zh1.x;
    }

    @Override // defpackage.lv7
    public final boolean o(long j, v44 v44Var) {
        int i;
        t78.s(false);
        long j2 = j + this.c;
        l55 l55Var = this.g;
        au7 au7Var = l55Var.i;
        long j3 = au7Var.a;
        long j4 = j3 == -9223372036854775807L ? -9223372036854775807L : (long) (((j2 - j3) * au7Var.c) + au7Var.b);
        if (j4 != -9223372036854775807L) {
            long j5 = l55Var.h;
            if (j5 != -9223372036854775807L && j4 < j5 && (i = this.e) < 2) {
                this.e = i + 1;
                y44 y44Var = v44Var.c;
                h44 h44Var = v44Var.a;
                int i2 = v44Var.b;
                Trace.beginSection("dropVideoBuffer");
                h44Var.e(i2);
                Trace.endSection();
                y44Var.R0(0, 1);
                return true;
            }
        }
        int i3 = l55Var.p;
        if (i3 == -1 || i3 != 0) {
            return false;
        }
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0042 */
    /* JADX WARN: Code duplicated, block: B:33:0x004d */
    /* JADX WARN: Code duplicated, block: B:34:0x004f */
    /* JADX WARN: Code duplicated, block: B:35:0x0051 */
    /* JADX WARN: Code duplicated, block: B:41:0x007b */
    /* JADX WARN: Code duplicated, block: B:43:0x007e */
    /* JADX WARN: Code duplicated, block: B:45:0x0082 */
    @Override // defpackage.lv7
    public final boolean p(ue2 ue2Var) throws kv7 {
        int i;
        l55 l55Var = this.g;
        boolean zP = true;
        t78.s(l55Var.n == 0);
        sl0 sl0Var = ue2Var.D;
        if (sl0Var == null || !sl0Var.d()) {
            sl0Var = sl0.h;
        }
        int i2 = sl0Var.c;
        try {
            if (i2 != 7 || (i = Build.VERSION.SDK_INT) >= 34) {
                if (i2 == 6) {
                    if (Build.VERSION.SDK_INT >= 33 || !ve2.p("EGL_EXT_gl_colorspace_bt2020_pq")) {
                        zP = false;
                    }
                } else if (i2 == 7) {
                    zP = ve2.p("EGL_EXT_gl_colorspace_bt2020_hlg");
                }
                if (zP && Build.VERSION.SDK_INT >= 29) {
                    Locale locale = Locale.US;
                    q40.I("PlaybackVidGraphWrapper", "Color transfer " + i2 + " is not supported. Falling back to OpenGl tone mapping.");
                    sl0 sl0Var2 = sl0.h;
                } else if (i2 != 2 || i2 == 10) {
                    sl0 sl0Var3 = sl0.h;
                }
            } else {
                if (!(i >= 33 && ve2.p("EGL_EXT_gl_colorspace_bt2020_pq"))) {
                    if (i2 == 6) {
                        if (Build.VERSION.SDK_INT >= 33) {
                            zP = false;
                        } else {
                            zP = false;
                        }
                    } else if (i2 == 7) {
                        zP = ve2.p("EGL_EXT_gl_colorspace_bt2020_hlg");
                    }
                    if (zP) {
                        if (i2 != 2) {
                            sl0 sl0Var4 = sl0.h;
                        } else {
                            sl0 sl0Var5 = sl0.h;
                        }
                    } else if (i2 != 2) {
                        sl0 sl0Var6 = sl0.h;
                    } else {
                        sl0 sl0Var7 = sl0.h;
                    }
                }
            }
            j57 j57Var = l55Var.f;
            Looper looperMyLooper = Looper.myLooper();
            looperMyLooper.getClass();
            l55Var.k = j57Var.a(looperMyLooper, null);
            l55Var.b.a();
            throw null;
        } catch (qn2 e) {
            throw new kv7(e, ue2Var);
        }
    }

    @Override // defpackage.lv7
    public final void q(boolean z) {
        z40 z40Var;
        this.d = -9223372036854775807L;
        l55 l55Var = this.g;
        kc1 kc1Var = l55Var.e;
        if (l55Var.n == 1) {
            l55Var.m++;
            kc1Var.q(z);
            while (true) {
                int iP = l55Var.j.P();
                z40Var = l55Var.j;
                if (iP <= 1) {
                    break;
                } else {
                    z40Var.K();
                }
            }
            if (z40Var.P() == 1) {
                ((k55) l55Var.j.K()).getClass();
                throw null;
            }
            l55Var.o = -9223372036854775807L;
            p57 p57Var = l55Var.k;
            p57Var.getClass();
            p57Var.c(new h35(1, l55Var));
        }
    }

    @Override // defpackage.lv7
    public final void r(List list) {
        if (this.a.equals(list)) {
            return;
        }
        this.a = e33.k(list);
        ue2 ue2Var = this.b;
        if (ue2Var == null) {
            return;
        }
        te2 te2VarA = ue2Var.a();
        sl0 sl0Var = ue2Var.D;
        if (sl0Var == null || !sl0Var.d()) {
            sl0Var = sl0.h;
        }
        te2VarA.C = sl0Var;
        te2VarA.a();
        throw null;
    }

    @Override // defpackage.lv7
    public final void s(long j, long j2) {
        this.g.e.s(j + this.c, j2);
    }

    @Override // defpackage.lv7
    public final void t(boolean z) {
        l55 l55Var = this.g;
        if (l55Var.d) {
            l55Var.e.t(z);
        }
    }

    @Override // defpackage.lv7
    public final boolean u(boolean z) {
        return this.g.e.a.b(false);
    }

    @Override // defpackage.lv7
    public final void v(xt7 xt7Var) {
        this.g.e.j = xt7Var;
    }

    @Override // defpackage.lv7
    public final void x() {
        l55 l55Var = this.g;
        if (l55Var.j.P() == 0) {
            l55Var.e.x();
            return;
        }
        z40 z40Var = new z40();
        if (l55Var.j.P() <= 0) {
            l55Var.j = z40Var;
        } else {
            ((k55) l55Var.j.K()).getClass();
            throw null;
        }
    }

    @Override // defpackage.lv7
    public final void w() {
    }
}
