package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ht3 extends it3 {
    public final a21 a;

    public ht3(a21 a21Var) {
        this.a = a21Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ht3.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((ht3) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode() + (ht3.class.getName().hashCode() * 31);
    }

    public final String toString() {
        return "Success {mOutputData=" + this.a + '}';
    }
}
