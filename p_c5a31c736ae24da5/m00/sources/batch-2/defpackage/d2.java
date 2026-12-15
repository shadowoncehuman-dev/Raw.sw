package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class d2 extends qs5 {
    public final AtomicReferenceFieldUpdater f;
    public final AtomicReferenceFieldUpdater g;
    public final AtomicReferenceFieldUpdater h;
    public final AtomicReferenceFieldUpdater i;
    public final AtomicReferenceFieldUpdater j;

    public d2(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.f = atomicReferenceFieldUpdater;
        this.g = atomicReferenceFieldUpdater2;
        this.h = atomicReferenceFieldUpdater3;
        this.i = atomicReferenceFieldUpdater4;
        this.j = atomicReferenceFieldUpdater5;
    }

    @Override // defpackage.qs5
    public final void D(q2 q2Var, q2 q2Var2) {
        this.g.lazySet(q2Var, q2Var2);
    }

    @Override // defpackage.qs5
    public final void E(q2 q2Var, Thread thread) {
        this.f.lazySet(q2Var, thread);
    }

    @Override // defpackage.qs5
    public final boolean f(s2 s2Var, b2 b2Var, b2 b2Var2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.i;
            if (atomicReferenceFieldUpdater.compareAndSet(s2Var, b2Var, b2Var2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(s2Var) == b2Var);
        return false;
    }

    @Override // defpackage.qs5
    public final boolean g(s2 s2Var, Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.j;
            if (atomicReferenceFieldUpdater.compareAndSet(s2Var, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(s2Var) == obj);
        return false;
    }

    @Override // defpackage.qs5
    public final boolean h(s2 s2Var, q2 q2Var, q2 q2Var2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.h;
            if (atomicReferenceFieldUpdater.compareAndSet(s2Var, q2Var, q2Var2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(s2Var) == q2Var);
        return false;
    }

    @Override // defpackage.qs5
    public final b2 l(s2 s2Var) {
        return (b2) this.i.getAndSet(s2Var, b2.d);
    }

    @Override // defpackage.qs5
    public final q2 m(s2 s2Var) {
        return (q2) this.h.getAndSet(s2Var, q2.c);
    }
}
