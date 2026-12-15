package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class rh0 {
    public final uh0 a;
    public final kh0 b;

    public rh0(uh0 uh0Var, kh0 kh0Var) {
        uh0Var.getClass();
        this.a = uh0Var;
        this.b = kh0Var;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof rh0) {
            return t73.d(this.a, ((rh0) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
