package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class n4 extends ic2 implements Runnable {
    public et3 E;
    public kk2 F;

    public final void b() {
        et3 et3Var = this.E;
        boolean z = false;
        if ((et3Var != null) & (((s2) this).x instanceof v1)) {
            Object obj = ((s2) this).x;
            if ((obj instanceof v1) && ((v1) obj).a) {
                z = true;
            }
            et3Var.cancel(z);
        }
        this.E = null;
        this.F = null;
    }

    public final String i() {
        String str;
        et3 et3Var = this.E;
        kk2 kk2Var = this.F;
        String strI = super.i();
        if (et3Var != null) {
            str = "inputFuture=[" + et3Var + "], ";
        } else {
            str = "";
        }
        if (kk2Var == null) {
            if (strI != null) {
                return str.concat(strI);
            }
            return null;
        }
        return str + "function=[" + kk2Var + "]";
    }

    @Override // java.lang.Runnable
    public final void run() {
        et3 et3Var = this.E;
        kk2 kk2Var = this.F;
        if (((((s2) this).x instanceof v1) | (et3Var == null)) || (kk2Var == null)) {
            return;
        }
        this.E = null;
        if (et3Var.isCancelled()) {
            m(et3Var);
            return;
        }
        try {
            try {
                Object objApply = kk2Var.apply(vv.s(et3Var));
                this.F = null;
                k(objApply);
            } catch (Throwable th) {
                try {
                    if (th instanceof InterruptedException) {
                        Thread.currentThread().interrupt();
                    }
                    l(th);
                } finally {
                    this.F = null;
                }
            }
        } catch (Error e) {
            l(e);
        } catch (CancellationException unused) {
            cancel(false);
        } catch (ExecutionException e2) {
            l(e2.getCause());
        } catch (Exception e3) {
            l(e3);
        }
    }
}
