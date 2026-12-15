package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class zd7 {
    public static final zd7 b;
    public static final String c;
    public final e33 a;

    static {
        c33 c33Var = e33.y;
        b = new zd7(g06.B);
        String str = sq7.a;
        c = Integer.toString(0, 36);
    }

    public zd7(g06 g06Var) {
        this.a = e33.k(g06Var);
    }

    public final boolean a(int i) {
        int i2 = 0;
        while (true) {
            e33 e33Var = this.a;
            if (i2 >= e33Var.size()) {
                return false;
            }
            yd7 yd7Var = (yd7) e33Var.get(i2);
            for (boolean z : yd7Var.e) {
                if (z) {
                    if (yd7Var.b.c != i) {
                        break;
                    }
                    return true;
                }
            }
            i2++;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || zd7.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((zd7) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
