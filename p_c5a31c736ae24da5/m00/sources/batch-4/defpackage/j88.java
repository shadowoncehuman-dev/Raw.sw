package defpackage;

import android.app.Activity;
import com.google.android.gms.common.api.Status;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class j88 extends h98 {
    public t77 C;

    public final void d() {
        this.C.c(new CancellationException("Host activity was destroyed before Google Play services could be made available."));
    }

    public final void h(xp0 xp0Var, int i) {
        String str = xp0Var.A;
        if (str == null) {
            str = "Error connecting to Google Play services";
        }
        this.C.a(new zd(new Status(xp0Var.y, str, xp0Var.z, xp0Var)));
    }

    public final void i() {
        Activity activityG = ((h98) this).x.g();
        if (activityG == null) {
            this.C.c(new zd(new Status(8, null, null, null)));
            return;
        }
        int iB = ((h98) this).B.b(activityG, wo2.a);
        t77 t77Var = this.C;
        if (iB == 0) {
            t77Var.d(null);
        } else {
            if (t77Var.a.f()) {
                return;
            }
            j(new xp0(iB, null, null), 0);
        }
    }
}
