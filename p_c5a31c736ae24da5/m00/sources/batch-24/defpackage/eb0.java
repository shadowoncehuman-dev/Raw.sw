package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class eb0 {
    public final nf2 a;
    public final vi4 b;

    static {
        vi4 vi4Var = cu6.f;
        nf2 nf2Var = nf2.c;
        oc8.E(vi4Var);
    }

    public eb0(nf2 nf2Var, vi4 vi4Var) {
        nf2Var.getClass();
        this.a = nf2Var;
        this.b = vi4Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eb0)) {
            return false;
        }
        eb0 eb0Var = (eb0) obj;
        return t73.d(this.a, eb0Var.a) && this.b.equals(eb0Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + ((this.a.hashCode() + 527) * 961);
    }

    public final String toString() {
        return u17.e0(this.a.a.a, '.', '/') + "/" + this.b;
    }
}
