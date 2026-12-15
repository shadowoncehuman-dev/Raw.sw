package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class dg3 extends eo7 {
    public final String e;
    public final String f;

    public dg3(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.e = str;
        this.f = str2;
    }

    public final String d() {
        return this.e + ':' + this.f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dg3)) {
            return false;
        }
        dg3 dg3Var = (dg3) obj;
        return t73.d(this.e, dg3Var.e) && t73.d(this.f, dg3Var.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + (this.e.hashCode() * 31);
    }
}
