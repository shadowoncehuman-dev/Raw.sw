package defpackage;

import android.os.Looper;
import android.os.SystemClock;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class wn8 extends ag8 {
    public nm5 A;
    public boolean B;
    public final u77 C;
    public final x40 D;
    public final dz6 E;

    public wn8(ni8 ni8Var) {
        super(ni8Var);
        this.B = true;
        this.C = new u77(this);
        x40 x40Var = new x40();
        x40Var.A = this;
        ni8 ni8Var2 = (ni8) ((ko8) this).y;
        x40Var.z = new qn8(x40Var, ni8Var2, 0);
        ni8Var2.H.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        x40Var.x = jElapsedRealtime;
        x40Var.y = jElapsedRealtime;
        this.D = x40Var;
        dz6 dz6Var = new dz6();
        dz6Var.y = this;
        this.E = dz6Var;
    }

    public final boolean j1() {
        return false;
    }

    public final void k1() {
        f1();
        if (this.A == null) {
            this.A = new nm5(Looper.getMainLooper(), 3);
        }
    }
}
