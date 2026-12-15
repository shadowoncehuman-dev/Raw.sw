package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class pu4 {
    public final Object a;
    public int b;
    public final /* synthetic */ qu4 c;

    public pu4(qu4 qu4Var, int i) {
        this.c = qu4Var;
        this.a = qu4Var.a[i];
        this.b = i;
    }

    public final int a() {
        int i = this.b;
        Object obj = this.a;
        qu4 qu4Var = this.c;
        if (i == -1 || i >= qu4Var.c || !vl8.g(obj, qu4Var.a[i])) {
            this.b = qu4Var.c(obj);
        }
        int i2 = this.b;
        if (i2 == -1) {
            return 0;
        }
        return qu4Var.b[i2];
    }

    public final boolean equals(Object obj) {
        if (obj instanceof pu4) {
            pu4 pu4Var = (pu4) obj;
            if (a() == pu4Var.a() && vl8.g(this.a, pu4Var.a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.a;
        return a() ^ (obj == null ? 0 : obj.hashCode());
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.a);
        int iA = a();
        if (iA == 1) {
            return strValueOf;
        }
        return strValueOf + " x " + iA;
    }
}
