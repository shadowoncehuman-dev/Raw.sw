package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class hx6 implements ix6 {
    public final ox6 a;
    public final fx6 b;
    public final String c;

    public hx6(ox6 ox6Var, fx6 fx6Var, String str) {
        this.a = ox6Var;
        this.b = fx6Var;
        this.c = str;
    }

    public static hx6 a(hx6 hx6Var, ox6 ox6Var, fx6 fx6Var, int i) {
        if ((i & 1) != 0) {
            ox6Var = hx6Var.a;
        }
        if ((i & 2) != 0) {
            fx6Var = hx6Var.b;
        }
        return new hx6(ox6Var, fx6Var, hx6Var.c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hx6)) {
            return false;
        }
        hx6 hx6Var = (hx6) obj;
        return this.a.equals(hx6Var.a) && this.b.equals(hx6Var.b) && t73.d(this.c, hx6Var.c);
    }

    @Override // defpackage.ix6
    public final ox6 getItem() {
        return this.a;
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        String str = this.c;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Submenu(item=");
        sb.append(this.a);
        sb.append(", menu=");
        sb.append(this.b);
        sb.append(", menuTitle=");
        return bv0.j(sb, this.c, ")");
    }
}
