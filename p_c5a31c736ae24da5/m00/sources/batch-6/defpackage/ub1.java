package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ub1 implements Comparable {
    public final boolean x;
    public final boolean y;

    public ub1(ue2 ue2Var, int i) {
        this.x = (ue2Var.e & 1) != 0;
        this.y = py.n(i, false);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        ub1 ub1Var = (ub1) obj;
        return ym0.a.c(this.y, ub1Var.y).c(this.x, ub1Var.x).e();
    }
}
