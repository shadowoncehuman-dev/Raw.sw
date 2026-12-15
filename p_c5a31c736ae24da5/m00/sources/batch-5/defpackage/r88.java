package defpackage;

import android.os.DeadObjectException;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class r88 extends a98 {
    public final x98 b;

    public r88(x98 x98Var) {
        super(1);
        this.b = x98Var;
    }

    public final void a(Status status) {
        try {
            this.b.g(status);
        } catch (IllegalStateException e) {
            Log.w("ApiCallRunner", "Exception reporting failure", e);
        }
    }

    public final void b(Exception exc) {
        try {
            this.b.g(new Status(10, bv0.i(exc.getClass().getSimpleName(), ": ", exc.getLocalizedMessage()), null, null));
        } catch (IllegalStateException e) {
            Log.w("ApiCallRunner", "Exception reporting failure", e);
        }
    }

    public final void c(d88 d88Var) throws DeadObjectException {
        try {
            x98 x98Var = this.b;
            ud udVar = d88Var.h;
            x98Var.getClass();
            try {
                x98Var.f(udVar);
            } catch (DeadObjectException e) {
                x98Var.g(new Status(8, e.getLocalizedMessage(), null, null));
                throw e;
            } catch (RemoteException e2) {
                x98Var.g(new Status(8, e2.getLocalizedMessage(), null, null));
            }
        } catch (RuntimeException e3) {
            b(e3);
        }
    }

    public final void d(ca7 ca7Var, boolean z) {
        Boolean boolValueOf = Boolean.valueOf(z);
        Map map = (Map) ca7Var.x;
        x98 x98Var = this.b;
        map.put(x98Var, boolValueOf);
        x98Var.a(new z78(ca7Var, x98Var));
    }
}
