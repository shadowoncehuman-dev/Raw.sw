package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ta5 {
    public static final ta5 c = new ta5(sa5.x, 0);
    public static final ta5 d = new ta5(sa5.C, 1);
    public final sa5 a;
    public final int b;

    public ta5(sa5 sa5Var, int i) {
        this.a = sa5Var;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ta5.class != obj.getClass()) {
            return false;
        }
        ta5 ta5Var = (ta5) obj;
        return this.a == ta5Var.a && this.b == ta5Var.b;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(this.a);
        sb.append(" ");
        int i = this.b;
        if (i != 1) {
            str = i != 2 ? "null" : "slice";
        } else {
            str = "meet";
        }
        sb.append(str);
        return sb.toString();
    }
}
