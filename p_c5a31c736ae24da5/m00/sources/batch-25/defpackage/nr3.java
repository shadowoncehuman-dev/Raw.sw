package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class nr3 extends hv0 implements wc1 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater D = AtomicIntegerFieldUpdater.newUpdater(nr3.class, "runningWorkers$volatile");
    public final String A;
    public final lw3 B;
    public final Object C;
    private volatile /* synthetic */ int runningWorkers$volatile;
    public final /* synthetic */ wc1 x;
    public final hv0 y;
    public final int z;

    /* JADX WARN: Multi-variable type inference failed */
    public nr3(hv0 hv0Var, int i, String str) {
        wc1 wc1Var = hv0Var instanceof wc1 ? (wc1) hv0Var : null;
        this.x = wc1Var == null ? p81.a : wc1Var;
        this.y = hv0Var;
        this.z = i;
        this.A = str;
        this.B = new lw3();
        this.C = new Object();
    }

    public final ck1 J(long j, pb7 pb7Var, fv0 fv0Var) {
        return this.x.J(j, pb7Var, fv0Var);
    }

    public final void K(long j, xc0 xc0Var) {
        this.x.K(j, xc0Var);
    }

    public final void dispatch(fv0 fv0Var, Runnable runnable) {
        Runnable runnableO0;
        this.B.a(runnable);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = D;
        if (atomicIntegerFieldUpdater.get(this) >= this.z || !q0() || (runnableO0 = o0()) == null) {
            return;
        }
        try {
            qs5.K(this.y, this, new jl2(this, runnableO0, 13, false));
        } catch (Throwable th) {
            atomicIntegerFieldUpdater.decrementAndGet(this);
            throw th;
        }
    }

    public final void dispatchYield(fv0 fv0Var, Runnable runnable) {
        Runnable runnableO0;
        this.B.a(runnable);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = D;
        if (atomicIntegerFieldUpdater.get(this) >= this.z || !q0() || (runnableO0 = o0()) == null) {
            return;
        }
        try {
            this.y.dispatchYield(this, new jl2(this, runnableO0, 13, false));
        } catch (Throwable th) {
            atomicIntegerFieldUpdater.decrementAndGet(this);
            throw th;
        }
    }

    public final hv0 limitedParallelism(int i, String str) {
        u53.g(i);
        if (i >= this.z) {
            return str != null ? new yi4(this, str) : this;
        }
        return super.limitedParallelism(i, str);
    }

    public final Runnable o0() {
        while (true) {
            Runnable runnable = (Runnable) this.B.d();
            if (runnable != null) {
                return runnable;
            }
            synchronized (this.C) {
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = D;
                atomicIntegerFieldUpdater.decrementAndGet(this);
                if (this.B.c() == 0) {
                    return null;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
            }
        }
    }

    public final boolean q0() {
        synchronized (this.C) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = D;
            if (atomicIntegerFieldUpdater.get(this) >= this.z) {
                return false;
            }
            atomicIntegerFieldUpdater.incrementAndGet(this);
            return true;
        }
    }

    public final String toString() {
        String str = this.A;
        if (str != null) {
            return str;
        }
        return this.y + ".limitedParallelism(" + this.z + ')';
    }
}
