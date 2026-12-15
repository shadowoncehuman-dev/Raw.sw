package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ym3 {
    public static final ym3 c = new ym3(null, null);
    public final an3 a;
    public final wm3 b;

    public ym3(an3 an3Var, wm3 wm3Var) {
        this.a = an3Var;
        this.b = wm3Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ym3)) {
            return false;
        }
        ym3 ym3Var = (ym3) obj;
        return this.a == ym3Var.a && t73.d(this.b, ym3Var.b);
    }

    public final int hashCode() {
        an3 an3Var = this.a;
        int iHashCode = (an3Var == null ? 0 : an3Var.hashCode()) * 31;
        wm3 wm3Var = this.b;
        return iHashCode + (wm3Var != null ? wm3Var.hashCode() : 0);
    }

    public final String toString() {
        return "KmTypeProjection(variance=" + this.a + ", type=" + this.b + ')';
    }
}
