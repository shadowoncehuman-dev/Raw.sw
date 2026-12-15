package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class wz6 {
    public final t78 a;
    public final zm0 b;

    public wz6(t78 t78Var, zm0 zm0Var) {
        t78Var.getClass();
        this.a = t78Var;
        this.b = zm0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof wz6) {
            wz6 wz6Var = (wz6) obj;
            return t73.d(this.a, wz6Var.a) && this.b == wz6Var.b;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "ProcedureHolder(procedure=" + this.a + ", onComplete=" + this.b + ")";
    }
}
