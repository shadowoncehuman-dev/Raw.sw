package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class gh3 implements qm3 {
    public static final rm3 c = new rm3(iz5.a.b(gh3.class));
    public boolean a;
    public final ArrayList b = new ArrayList();

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!gh3.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        gh3 gh3Var = (gh3) obj;
        return this.a == gh3Var.a && t73.d(this.b, gh3Var.b);
    }

    public final rm3 getType() {
        return c;
    }

    public final int hashCode() {
        return this.b.hashCode() + (Boolean.hashCode(this.a) * 31);
    }
}
