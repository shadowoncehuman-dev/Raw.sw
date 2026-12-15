package defpackage;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class y88 extends g88 {
    public final t77 b;

    public y88(t77 t77Var) {
        super(4);
        this.b = t77Var;
    }

    public final void a(Status status) {
        this.b.c(new zd(status));
    }

    public final void b(Exception exc) {
        this.b.c(exc);
    }

    public final void c(d88 d88Var) throws DeadObjectException {
        try {
            h(d88Var);
        } catch (DeadObjectException e) {
            a(a98.e(e));
            throw e;
        } catch (RemoteException e2) {
            a(a98.e(e2));
        } catch (RuntimeException e3) {
            this.b.c(e3);
        }
    }

    public final boolean f(d88 d88Var) {
        if (d88Var.l.get(null) == null) {
            return false;
        }
        q80.b();
        return false;
    }

    public final v22[] g(d88 d88Var) {
        if (d88Var.l.get(null) == null) {
            return null;
        }
        q80.b();
        return null;
    }

    public final void h(d88 d88Var) {
        if (d88Var.l.remove(null) == null) {
            this.b.d(Boolean.FALSE);
        } else {
            q80.b();
        }
    }

    public final /* bridge */ /* synthetic */ void d(ca7 ca7Var, boolean z) {
    }
}
