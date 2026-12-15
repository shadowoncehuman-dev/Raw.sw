package defpackage;

import android.os.SystemClock;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class y17 {
    public final int a;
    public Object b;
    public int c;
    public int d;
    public long e;
    public long f;
    public boolean g;
    public long h;
    public final /* synthetic */ aq1 i;

    public y17(aq1 aq1Var, int i) {
        this.i = aq1Var;
        this.a = i;
    }

    public final void a() {
        Object obj;
        aq1 aq1Var = this.i;
        p57 p57Var = (p57) aq1Var.f;
        wx1 wx1Var = (wx1) aq1Var.a;
        if (wx1Var.b0() != 2 || !wx1Var.m() || wx1Var.v0() != 0) {
            if (this.g) {
                p57Var.d(1);
            }
            this.g = false;
            return;
        }
        kb7 kb7VarY0 = wx1Var.y0();
        Object objL = kb7VarY0.p() ? null : kb7VarY0.l(wx1Var.u());
        int iK0 = wx1Var.k0();
        int iG = wx1Var.G();
        long jY = wx1Var.Y();
        long jMax = Math.max(0L, wx1Var.i() - Math.max(0L, jY - wx1Var.Q0()));
        if (objL != null && iK0 == -1) {
            jY -= sq7.c0(kb7VarY0.g(objL, (hb7) aq1Var.e).e);
        }
        ((j57) aq1Var.d).getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = this.g;
        int i = this.a;
        if (z && Objects.equals(objL, this.b) && iK0 == this.c && iG == this.d) {
            obj = objL;
            if (jY == this.e && jMax == this.f) {
                if (jElapsedRealtime - this.h >= i) {
                    ((rx1) aq1Var.c).x.u1(new fx1(2, new c27(1, i), 1003));
                    return;
                }
                return;
            }
        } else {
            obj = objL;
        }
        this.g = true;
        this.h = jElapsedRealtime;
        this.b = obj;
        this.c = iK0;
        this.d = iG;
        this.e = jY;
        this.f = jMax;
        p57Var.d(1);
        p57Var.a.sendEmptyMessageDelayed(1, i);
    }
}
