package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class e4 extends hj7 {
    public final AtomicReferenceFieldUpdater h;
    public final AtomicReferenceFieldUpdater i;
    public final AtomicReferenceFieldUpdater j;
    public final AtomicReferenceFieldUpdater k;
    public final AtomicReferenceFieldUpdater l;

    public e4(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.h = atomicReferenceFieldUpdater;
        this.i = atomicReferenceFieldUpdater2;
        this.j = atomicReferenceFieldUpdater3;
        this.k = atomicReferenceFieldUpdater4;
        this.l = atomicReferenceFieldUpdater5;
    }

    public final void E(g4 g4Var, g4 g4Var2) {
        this.i.lazySet(g4Var, g4Var2);
    }

    public final void F(g4 g4Var, Thread thread) {
        this.h.lazySet(g4Var, thread);
    }

    public final boolean e(h4 h4Var, d4 d4Var, d4 d4Var2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.k;
            if (atomicReferenceFieldUpdater.compareAndSet(h4Var, d4Var, d4Var2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(h4Var) == d4Var);
        return false;
    }

    public final boolean f(h4 h4Var, Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.l;
            if (atomicReferenceFieldUpdater.compareAndSet(h4Var, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(h4Var) == obj);
        return false;
    }

    public final boolean g(h4 h4Var, g4 g4Var, g4 g4Var2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.j;
            if (atomicReferenceFieldUpdater.compareAndSet(h4Var, g4Var, g4Var2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(h4Var) == g4Var);
        return false;
    }
}
