package defpackage;

import android.os.SystemClock;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class z17 {
    public final int a;
    public Object b;
    public int c;
    public int d;
    public long e;
    public boolean f;
    public long g;
    public final /* synthetic */ aq1 h;

    public z17(aq1 aq1Var, int i) {
        this.h = aq1Var;
        this.a = i;
    }

    public final void a() {
        aq1 aq1Var = this.h;
        p57 p57Var = (p57) aq1Var.f;
        wx1 wx1Var = (wx1) aq1Var.a;
        if (!wx1Var.f0()) {
            if (this.f) {
                p57Var.d(2);
            }
            this.f = false;
            return;
        }
        kb7 kb7VarY0 = wx1Var.y0();
        Object objL = kb7VarY0.p() ? null : kb7VarY0.l(wx1Var.u());
        int iK0 = wx1Var.k0();
        int iG = wx1Var.G();
        long jQ0 = wx1Var.Q0();
        if (objL != null && iK0 == -1) {
            jQ0 -= sq7.c0(kb7VarY0.g(objL, (hb7) aq1Var.e).e);
        }
        ((j57) aq1Var.d).getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = this.f;
        int i = this.a;
        if (z && Objects.equals(objL, this.b) && iK0 == this.c && iG == this.d && jQ0 == this.e) {
            if (jElapsedRealtime - this.g >= i) {
                ((rx1) aq1Var.c).x.u1(new fx1(2, new c27(2, i), 1003));
                return;
            }
            return;
        }
        this.f = true;
        this.g = jElapsedRealtime;
        this.b = objL;
        this.c = iK0;
        this.d = iG;
        this.e = jQ0;
        p57Var.d(2);
        p57Var.a.sendEmptyMessageDelayed(2, i);
    }
}
