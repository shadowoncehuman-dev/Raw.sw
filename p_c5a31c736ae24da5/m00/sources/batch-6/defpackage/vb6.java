package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class vb6 {
    public final dp1 a;
    public final yb6 b;
    public final tb6 c;

    public vb6(dp1 dp1Var, yb6 yb6Var, tb6 tb6Var) {
        dp1Var.getClass();
        yb6Var.getClass();
        this.a = dp1Var;
        this.b = yb6Var;
        this.c = tb6Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vb6)) {
            return false;
        }
        vb6 vb6Var = (vb6) obj;
        return t73.d(this.a, vb6Var.a) && this.b == vb6Var.b && this.c.equals(vb6Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "SafeAreaViewLocalData(insets=" + this.a + ", mode=" + this.b + ", edges=" + this.c + ")";
    }
}
