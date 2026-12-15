package defpackage;

import android.os.SystemClock;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class b27 {
    public final int a;
    public int b;
    public boolean c;
    public long d;
    public final /* synthetic */ aq1 e;

    public b27(aq1 aq1Var, int i) {
        this.e = aq1Var;
        this.a = i;
    }

    public final void a() {
        aq1 aq1Var = this.e;
        p57 p57Var = (p57) aq1Var.f;
        wx1 wx1Var = (wx1) aq1Var.a;
        int iV0 = wx1Var.v0();
        if (!wx1Var.m() || wx1Var.b0() == 1 || wx1Var.b0() == 4 || iV0 == 0 || iV0 == 1) {
            if (this.c) {
                p57Var.d(4);
            }
            this.c = false;
            return;
        }
        ((j57) aq1Var.d).getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = this.c;
        int i = this.a;
        if (z && this.b == iV0) {
            if (jElapsedRealtime - this.d >= i) {
                ((rx1) aq1Var.c).x.u1(new fx1(2, new c27(4, i), 1003));
                return;
            }
            return;
        }
        this.c = true;
        this.d = jElapsedRealtime;
        this.b = iV0;
        p57Var.d(4);
        p57Var.a.sendEmptyMessageDelayed(4, i);
    }
}
