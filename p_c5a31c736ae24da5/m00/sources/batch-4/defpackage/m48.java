package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class m48 {
    public final r40 a;
    public final float b;

    public m48(r40 r40Var, float f) {
        this.a = r40Var;
        this.b = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!m48.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        m48 m48Var = (m48) obj;
        return this.a.equals(m48Var.a) && this.b == m48Var.b;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "WindowMetrics(_bounds=" + this.a + ", density=" + this.b + ')';
    }
}
