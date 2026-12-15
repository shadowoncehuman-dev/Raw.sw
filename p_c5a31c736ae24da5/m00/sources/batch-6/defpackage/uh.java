package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class uh {
    public final ph a;
    public final i7 b;
    public final oh c;

    public uh(ph phVar, qh qhVar, oh ohVar) {
        this.a = phVar;
        this.b = qhVar;
        this.c = ohVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uh)) {
            return false;
        }
        uh uhVar = (uh) obj;
        return this.a.equals(uhVar.a) && t73.d(this.b, uhVar.b) && this.c.equals(uhVar.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        i7 i7Var = this.b;
        return this.c.hashCode() + ((iHashCode + (i7Var == null ? 0 : i7Var.hashCode())) * 31);
    }

    public final String toString() {
        return "CallbacksAndContract(fallbackCallback=" + this.a + ", mainCallback=" + this.b + ", contract=" + this.c + ")";
    }
}
