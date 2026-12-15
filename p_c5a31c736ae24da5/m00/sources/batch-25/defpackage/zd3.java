package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class zd3 extends me3 {
    public final boolean x;
    public final pj6 y;
    public final String z;

    public zd3(Object obj, boolean z, pj6 pj6Var) {
        obj.getClass();
        this.x = z;
        this.y = pj6Var;
        this.z = obj.toString();
        if (pj6Var == null || pj6Var.isInline()) {
            return;
        }
        p70.s("Failed requirement.");
        throw null;
    }

    public final String a() {
        return this.z;
    }

    public final boolean b() {
        return this.x;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || zd3.class != obj.getClass()) {
            return false;
        }
        zd3 zd3Var = (zd3) obj;
        return this.x == zd3Var.x && t73.d(this.z, zd3Var.z);
    }

    public final int hashCode() {
        return this.z.hashCode() + (Boolean.hashCode(this.x) * 31);
    }

    public final String toString() {
        boolean z = this.x;
        String str = this.z;
        if (!z) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        e17.a(sb, str);
        return sb.toString();
    }
}
