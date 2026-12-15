package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class nn6 implements ck1 {
    public final xc0 A;
    public final pn6 x;
    public final long y;
    public final Object z;

    public nn6(pn6 pn6Var, long j, Object obj, xc0 xc0Var) {
        this.x = pn6Var;
        this.y = j;
        this.z = obj;
        this.A = xc0Var;
    }

    public final void c() {
        pn6 pn6Var = this.x;
        synchronized (pn6Var) {
            if (this.y < pn6Var.m()) {
                return;
            }
            Object[] objArr = pn6Var.C;
            objArr.getClass();
            long j = this.y;
            if (objArr[((int) j) & (objArr.length - 1)] != this) {
                return;
            }
            pb6.f(objArr, j, pb6.j);
            pn6Var.i();
        }
    }
}
