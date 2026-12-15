package defpackage;

import java.io.Serializable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class m37 implements j37, Serializable {
    public final Object x;

    public m37(Object obj) {
        this.x = obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof m37) {
            return vl8.g(this.x, ((m37) obj).x);
        }
        return false;
    }

    public final Object get() {
        return this.x;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.x});
    }

    public final String toString() {
        return "Suppliers.ofInstance(" + this.x + ")";
    }
}
