package defpackage;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class u88 extends g88 {
    public final f40 b;
    public final t77 c;
    public final o71 d;

    public u88(int i, f40 f40Var, t77 t77Var, o71 o71Var) {
        super(i);
        this.c = t77Var;
        this.b = f40Var;
        this.d = o71Var;
        if (i == 2 && f40Var.c) {
            p70.s("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
            throw null;
        }
    }

    public final void a(Status status) {
        this.d.getClass();
        this.c.c(status.z != null ? new l36(status) : new zd(status));
    }

    public final void b(Exception exc) {
        this.c.c(exc);
    }

    public final void c(d88 d88Var) throws DeadObjectException {
        t77 t77Var = this.c;
        try {
            f40 f40Var = this.b;
            ((c16) ((f40) f40Var.e).d).accept(d88Var.h, t77Var);
        } catch (DeadObjectException e) {
            throw e;
        } catch (RemoteException e2) {
            a(a98.e(e2));
        } catch (RuntimeException e3) {
            t77Var.c(e3);
        }
    }

    public final void d(ca7 ca7Var, boolean z) {
        Boolean boolValueOf = Boolean.valueOf(z);
        Map map = (Map) ca7Var.y;
        t77 t77Var = this.c;
        map.put(t77Var, boolValueOf);
        t77Var.a.h(new p07(ca7Var, t77Var, false));
    }

    public final boolean f(d88 d88Var) {
        return this.b.c;
    }

    public final v22[] g(d88 d88Var) {
        return (v22[]) this.b.d;
    }
}
