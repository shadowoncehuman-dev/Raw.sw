package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class oc5 implements pd7 {
    public final rc6 a;
    public final rc6 b;
    public final ii1 c = new ii1();
    public final AtomicReference d = new AtomicReference(nc5.x);

    public oc5(rc6 rc6Var) {
        this.a = rc6Var;
        this.b = rc6Var;
    }

    public final void a(long j, int i, int i2, int i3, od7 od7Var) {
        h().a(j, i, i2, i3, od7Var);
        AtomicReference atomicReference = this.d;
        if (atomicReference.get() == nc5.y) {
            this.b.D(false);
            atomicReference.set(nc5.z);
        }
    }

    public final void b(y05 y05Var, int i, int i2) {
        h().b(y05Var, i, i2);
    }

    public final int c(o21 o21Var, int i, boolean z) {
        return h().c(o21Var, i, z);
    }

    public final void e(int i, y05 y05Var) {
        h().e(i, y05Var);
    }

    public final int f(o21 o21Var, int i, boolean z) {
        return h().f(o21Var, i, z);
    }

    public final void g(ue2 ue2Var) {
        this.a.g(ue2Var);
    }

    public final pd7 h() {
        return this.d.get() == nc5.z ? this.c : this.b;
    }

    public final void d(long j) {
    }
}
