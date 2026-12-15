package defpackage;

import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ye0 extends ii6 {
    public final g60 g;
    public final /* synthetic */ AtomicReferenceArray h;

    public ye0(long j, ye0 ye0Var, g60 g60Var, int i) {
        super(j, ye0Var, i);
        this.g = g60Var;
        this.h = new AtomicReferenceArray(i60.b * 2);
    }

    public final int k() {
        return i60.b;
    }

    public final void l(int i, fv0 fv0Var) {
        g60 g60Var;
        int i2 = i60.b;
        boolean z = i >= i2;
        if (z) {
            i -= i2;
        }
        this.h.get(i * 2);
        while (true) {
            Object objP = p(i);
            boolean z2 = objP instanceof g08;
            g60Var = this.g;
            if (z2 || (objP instanceof h08)) {
                if (o(objP, i, z ? i60.j : i60.k)) {
                    r(i, null);
                    q(i, !z);
                    if (z) {
                        g60Var.getClass();
                        return;
                    }
                    return;
                }
            } else {
                if (objP == i60.j || objP == i60.k) {
                    break;
                }
                if (objP != i60.g && objP != i60.f) {
                    if (objP == i60.i || objP == i60.d || objP == i60.l) {
                        return;
                    }
                    c82.q(objP, "unexpected state: ");
                    return;
                }
            }
        }
        r(i, null);
        if (z) {
            g60Var.getClass();
        }
    }

    public final boolean o(Object obj, int i, Object obj2) {
        AtomicReferenceArray atomicReferenceArray;
        int i2 = (i * 2) + 1;
        do {
            atomicReferenceArray = this.h;
            if (atomicReferenceArray.compareAndSet(i2, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceArray.get(i2) == obj);
        return false;
    }

    public final Object p(int i) {
        return this.h.get((i * 2) + 1);
    }

    public final void q(int i, boolean z) {
        if (z) {
            g60 g60Var = this.g;
            g60Var.getClass();
            g60Var.P((((ii6) this).e * ((long) i60.b)) + ((long) i));
        }
        m();
    }

    public final void r(int i, Object obj) {
        this.h.set(i * 2, obj);
    }

    public final void s(int i, Object obj) {
        this.h.set((i * 2) + 1, obj);
    }
}
