package defpackage;

import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class k75 {
    public final j75 a;
    public final ey1 b;
    public int c;
    public Object d;
    public final Looper e;
    public boolean f;

    public k75(ey1 ey1Var, j75 j75Var, kb7 kb7Var, int i, Looper looper) {
        this.b = ey1Var;
        this.a = j75Var;
        this.e = looper;
    }

    public final synchronized void a(boolean z) {
        notifyAll();
    }

    public final void b() {
        t78.s(!this.f);
        this.f = true;
        ey1 ey1Var = this.b;
        if (!ey1Var.h0 && ey1Var.G.getThread().isAlive()) {
            ey1Var.E.a(14, this).b();
        } else {
            q40.I("ExoPlayerImplInternal", "Ignoring messages sent after release.");
            a(false);
        }
    }
}
