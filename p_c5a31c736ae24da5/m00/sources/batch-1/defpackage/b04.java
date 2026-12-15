package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class b04 implements o85 {
    public final c04 a;
    public int b;
    public Class c;

    public b04(c04 c04Var) {
        this.a = c04Var;
    }

    @Override // defpackage.o85
    public final void a() {
        this.a.V0(this);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof b04) {
            b04 b04Var = (b04) obj;
            if (this.b == b04Var.b && this.c == b04Var.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.b * 31;
        Class cls = this.c;
        return i + (cls != null ? cls.hashCode() : 0);
    }

    public final String toString() {
        return "Key{size=" + this.b + "array=" + this.c + '}';
    }
}
