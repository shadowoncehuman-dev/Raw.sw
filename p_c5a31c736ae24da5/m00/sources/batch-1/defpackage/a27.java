package defpackage;

import android.os.SystemClock;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a27 {
    public final int a;
    public Object b;
    public int c;
    public int d;
    public boolean e;
    public long f;
    public final /* synthetic */ aq1 g;

    public a27(aq1 aq1Var, int i) {
        this.g = aq1Var;
        this.a = i;
    }

    public final void a() {
        long duration;
        aq1 aq1Var = this.g;
        hb7 hb7Var = (hb7) aq1Var.e;
        p57 p57Var = (p57) aq1Var.f;
        wx1 wx1Var = (wx1) aq1Var.a;
        kb7 kb7VarY0 = wx1Var.y0();
        Object objL = kb7VarY0.p() ? null : kb7VarY0.l(wx1Var.u());
        int iK0 = wx1Var.k0();
        int iG = wx1Var.G();
        long jQ0 = wx1Var.Q0();
        if (objL == null || iK0 != -1) {
            duration = iK0 != -1 ? wx1Var.getDuration() : -9223372036854775807L;
        } else {
            kb7VarY0.g(objL, hb7Var);
            jQ0 -= sq7.c0(hb7Var.e);
            duration = sq7.c0(hb7Var.d);
        }
        boolean zF0 = wx1Var.f0();
        if (!zF0 || duration == -9223372036854775807L || jQ0 < duration) {
            p57Var.d(3);
            if (zF0 && duration != -9223372036854775807L) {
                p57Var.a.sendEmptyMessageDelayed(3, (int) Math.ceil((duration - jQ0) / wx1Var.e().a));
            }
            this.e = false;
            return;
        }
        ((j57) aq1Var.d).getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = this.e;
        int i = this.a;
        if (z && Objects.equals(objL, this.b) && iK0 == this.c && iG == this.d) {
            if (jElapsedRealtime - this.f >= i) {
                ((rx1) aq1Var.c).x.u1(new fx1(2, new c27(3, i), 1003));
                return;
            }
            return;
        }
        this.e = true;
        this.f = jElapsedRealtime;
        this.b = objL;
        this.c = iK0;
        this.d = iG;
        p57Var.d(3);
        p57Var.a.sendEmptyMessageDelayed(3, i);
    }
}
