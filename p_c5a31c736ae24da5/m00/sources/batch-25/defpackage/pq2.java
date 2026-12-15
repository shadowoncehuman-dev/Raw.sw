package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class pq2 extends hv0 implements wc1 {
    public final Handler x;
    public final boolean y;
    public final pq2 z;

    public pq2(Handler handler, boolean z) {
        this.x = handler;
        this.y = z;
        this.z = z ? this : new pq2(handler, true);
    }

    public final ck1 J(long j, final pb7 pb7Var, fv0 fv0Var) {
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.x.postDelayed(pb7Var, j)) {
            return new ck1() { // from class: oq2
                public final void c() {
                    this.x.x.removeCallbacks(pb7Var);
                }
            };
        }
        o0(fv0Var, pb7Var);
        return gp4.x;
    }

    public final void K(long j, xc0 xc0Var) {
        e eVar = new e(xc0Var, 27, this);
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.x.postDelayed(eVar, j)) {
            xc0Var.w(new sw0(this, 1, eVar));
        } else {
            o0(xc0Var.B, eVar);
        }
    }

    public final void dispatch(fv0 fv0Var, Runnable runnable) {
        if (this.x.post(runnable)) {
            return;
        }
        o0(fv0Var, runnable);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof pq2)) {
            return false;
        }
        pq2 pq2Var = (pq2) obj;
        return pq2Var.x == this.x && pq2Var.y == this.y;
    }

    public final int hashCode() {
        return (this.y ? 1231 : 1237) ^ System.identityHashCode(this.x);
    }

    public final boolean isDispatchNeeded(fv0 fv0Var) {
        return (this.y && t73.d(Looper.myLooper(), this.x.getLooper())) ? false : true;
    }

    public final hv0 limitedParallelism(int i, String str) {
        u53.g(i);
        return str != null ? new yi4(this, str) : this;
    }

    public final void o0(fv0 fv0Var, Runnable runnable) {
        qx4.d(fv0Var, new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed"));
        ra1 ra1Var = xj1.a;
        m91.x.dispatch(fv0Var, runnable);
    }

    public final String toString() {
        pq2 pq2Var;
        String str;
        ra1 ra1Var = xj1.a;
        pq2 pq2Var2 = n04.a;
        if (this == pq2Var2) {
            str = "Dispatchers.Main";
        } else {
            try {
                pq2Var = pq2Var2.z;
            } catch (UnsupportedOperationException unused) {
                pq2Var = null;
            }
            str = this == pq2Var ? "Dispatchers.Main.immediate" : null;
        }
        if (str != null) {
            return str;
        }
        String string = this.x.toString();
        return this.y ? dr0.t(string, ".immediate") : string;
    }
}
