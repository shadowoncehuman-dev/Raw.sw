package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class jp3 {
    public final vi4 a;
    public final my5 b;

    public jp3(vi4 vi4Var, my5 my5Var) {
        vi4Var.getClass();
        this.a = vi4Var;
        this.b = my5Var;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof jp3) {
            return t73.d(this.a, ((jp3) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
