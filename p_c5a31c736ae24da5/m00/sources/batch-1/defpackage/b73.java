package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class b73 extends ty2 {
    public final String b;
    public final String c;
    public final String d;

    public b73(String str, String str2, String str3) {
        super("----");
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b73.class != obj.getClass()) {
            return false;
        }
        b73 b73Var = (b73) obj;
        return this.c.equals(b73Var.c) && this.b.equals(b73Var.b) && this.d.equals(b73Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + dr0.c(dr0.c(527, 31, this.b), 31, this.c);
    }

    @Override // defpackage.ty2
    public final String toString() {
        return this.a + ": domain=" + this.b + ", description=" + this.c;
    }
}
