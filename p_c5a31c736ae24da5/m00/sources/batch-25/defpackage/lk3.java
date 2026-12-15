package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class lk3 {
    public static final lk3 c = new lk3(null, null);
    public final mk3 a;
    public final fk3 b;

    public lk3(mk3 mk3Var, fk3 fk3Var) {
        String str;
        this.a = mk3Var;
        this.b = fk3Var;
        if ((mk3Var == null) == (fk3Var == null)) {
            return;
        }
        if (mk3Var == null) {
            str = "Star projection must have no type specified.";
        } else {
            str = "The projection variance " + mk3Var + " requires type to be specified.";
        }
        p70.q(str);
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lk3)) {
            return false;
        }
        lk3 lk3Var = (lk3) obj;
        return this.a == lk3Var.a && t73.d(this.b, lk3Var.b);
    }

    public final int hashCode() {
        mk3 mk3Var = this.a;
        int iHashCode = (mk3Var == null ? 0 : mk3Var.hashCode()) * 31;
        fk3 fk3Var = this.b;
        return iHashCode + (fk3Var != null ? fk3Var.hashCode() : 0);
    }

    public final String toString() {
        mk3 mk3Var = this.a;
        int i = mk3Var == null ? -1 : kk3.a[mk3Var.ordinal()];
        if (i == -1) {
            return "*";
        }
        fk3 fk3Var = this.b;
        if (i == 1) {
            return String.valueOf(fk3Var);
        }
        if (i == 2) {
            return "in " + fk3Var;
        }
        if (i != 3) {
            c82.b();
            return null;
        }
        return "out " + fk3Var;
    }
}
