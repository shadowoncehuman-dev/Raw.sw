package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class nd7 {
    public static final nd7 d = new nd7(new md7[0]);
    public static final String e;
    public final int a;
    public final g06 b;
    public int c;

    static {
        String str = sq7.a;
        e = Integer.toString(0, 36);
    }

    public nd7(md7... md7VarArr) {
        g06 g06VarL = e33.l(md7VarArr);
        this.b = g06VarL;
        this.a = md7VarArr.length;
        int i = 0;
        while (i < g06VarL.A) {
            int i2 = i + 1;
            for (int i3 = i2; i3 < g06VarL.A; i3++) {
                if (((md7) g06VarL.get(i)).equals(g06VarL.get(i3))) {
                    q40.m("TrackGroupArray", "", new IllegalArgumentException("Multiple identical TrackGroups added to one TrackGroupArray."));
                }
            }
            i = i2;
        }
    }

    public final md7 a(int i) {
        return (md7) this.b.get(i);
    }

    public final int b(md7 md7Var) {
        int iIndexOf = this.b.indexOf(md7Var);
        if (iIndexOf >= 0) {
            return iIndexOf;
        }
        return -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || nd7.class != obj.getClass()) {
            return false;
        }
        nd7 nd7Var = (nd7) obj;
        return this.a == nd7Var.a && this.b.equals(nd7Var.b);
    }

    public final int hashCode() {
        if (this.c == 0) {
            this.c = this.b.hashCode();
        }
        return this.c;
    }

    public final String toString() {
        return this.b.toString();
    }
}
