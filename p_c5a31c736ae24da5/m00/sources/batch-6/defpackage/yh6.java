package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class yh6 {
    public final bi6 a;
    public final bi6 b;

    public yh6(bi6 bi6Var, bi6 bi6Var2) {
        this.a = bi6Var;
        this.b = bi6Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && yh6.class == obj.getClass()) {
            yh6 yh6Var = (yh6) obj;
            if (this.a.equals(yh6Var.a) && this.b.equals(yh6Var.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("[");
        bi6 bi6Var = this.a;
        sb.append(bi6Var);
        bi6 bi6Var2 = this.b;
        if (bi6Var.equals(bi6Var2)) {
            str = "";
        } else {
            str = ", " + bi6Var2;
        }
        return bv0.j(sb, str, "]");
    }
}
