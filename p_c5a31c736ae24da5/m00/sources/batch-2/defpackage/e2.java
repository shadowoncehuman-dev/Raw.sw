package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class e2 extends f66 {
    public final AtomicReferenceFieldUpdater d;
    public final AtomicReferenceFieldUpdater e;
    public final AtomicReferenceFieldUpdater f;
    public final AtomicReferenceFieldUpdater g;
    public final AtomicReferenceFieldUpdater h;

    public e2(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.d = atomicReferenceFieldUpdater;
        this.e = atomicReferenceFieldUpdater2;
        this.f = atomicReferenceFieldUpdater3;
        this.g = atomicReferenceFieldUpdater4;
        this.h = atomicReferenceFieldUpdater5;
    }

    @Override // defpackage.f66
    public final boolean f(t2 t2Var, c2 c2Var, c2 c2Var2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.g;
            if (atomicReferenceFieldUpdater.compareAndSet(t2Var, c2Var, c2Var2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(t2Var) == c2Var);
        return false;
    }

    @Override // defpackage.f66
    public final boolean g(t2 t2Var, Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.h;
            if (atomicReferenceFieldUpdater.compareAndSet(t2Var, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(t2Var) == obj);
        return false;
    }

    @Override // defpackage.f66
    public final boolean h(t2 t2Var, r2 r2Var, r2 r2Var2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f;
            if (atomicReferenceFieldUpdater.compareAndSet(t2Var, r2Var, r2Var2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(t2Var) == r2Var);
        return false;
    }

    @Override // defpackage.f66
    public final void y(r2 r2Var, r2 r2Var2) {
        this.e.lazySet(r2Var, r2Var2);
    }

    @Override // defpackage.f66
    public final void z(r2 r2Var, Thread thread) {
        this.d.lazySet(r2Var, thread);
    }
}
