package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ag7 implements Serializable {
    public final Object x;
    public final Object y;
    public final Object z;

    public ag7(Object obj, Object obj2, Object obj3) {
        this.x = obj;
        this.y = obj2;
        this.z = obj3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ag7)) {
            return false;
        }
        ag7 ag7Var = (ag7) obj;
        return t73.d(this.x, ag7Var.x) && t73.d(this.y, ag7Var.y) && this.z.equals(ag7Var.z);
    }

    public final int hashCode() {
        Object obj = this.x;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.y;
        return this.z.hashCode() + ((iHashCode + (obj2 != null ? obj2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "(" + this.x + ", " + this.y + ", " + this.z + ')';
    }
}
