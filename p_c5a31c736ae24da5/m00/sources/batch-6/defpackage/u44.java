package defpackage;

import android.os.Handler;
import android.os.SystemClock;
import android.view.Surface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class u44 implements jv7 {
    public final /* synthetic */ y44 b;

    public u44(y44 y44Var) {
        this.b = y44Var;
    }

    public final void b() {
        y44 y44Var = this.b;
        Surface surface = y44Var.w1;
        if (surface != null) {
            hv7 hv7Var = y44Var.h1;
            Handler handler = (Handler) hv7Var.x;
            if (handler != null) {
                handler.post(new gv7(hv7Var, surface, SystemClock.elapsedRealtime(), 0));
            }
            y44Var.z1 = true;
        }
    }

    public final void c() {
        y44 y44Var = this.b;
        if (y44Var.w1 != null) {
            y44Var.R0(0, 1);
        }
    }

    public final void d() {
        yx1 yx1Var = ((o44) this.b).g0;
        if (yx1Var != null) {
            yx1Var.a();
        }
    }

    public final void a(nv7 nv7Var) {
    }
}
