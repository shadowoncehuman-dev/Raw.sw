package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class wt {
    public final zc4 a;
    public final ku b;

    public wt(zc4 zc4Var, ku kuVar) {
        this.a = zc4Var;
        this.b = kuVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof wt) {
            wt wtVar = (wt) obj;
            if (this.a != wtVar.a) {
                return false;
            }
            Object obj2 = hb5.x;
            if (obj2.equals(obj2) && this.b.equals(wtVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() ^ (((((1000003 * 1000003) ^ this.a.hashCode()) * 1000003) ^ hb5.x.hashCode()) * 1000003);
    }

    public final String toString() {
        return "Event{code=null, payload=" + this.a + ", priority=" + hb5.x + ", productData=" + this.b + "}";
    }
}
