package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class pb5 {
    public final rn7 a;
    public final boolean b;

    public pb5(rn7 rn7Var, boolean z) {
        this.a = rn7Var;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pb5)) {
            return false;
        }
        pb5 pb5Var = (pb5) obj;
        return t73.d(this.a, pb5Var.a) && this.b == pb5Var.b;
    }

    public final int hashCode() {
        rn7 rn7Var = this.a;
        return Boolean.hashCode(this.b) + ((rn7Var == null ? 0 : rn7Var.hashCode()) * 31);
    }

    public final String toString() {
        return "ProcessSuccessLoaderResult(availableUpdate=" + this.a + ", didRollBackToEmbedded=" + this.b + ")";
    }
}
