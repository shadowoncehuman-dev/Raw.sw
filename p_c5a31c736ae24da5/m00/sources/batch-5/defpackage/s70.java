package defpackage;

import java.io.Serializable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class s70 extends jy4 implements Serializable {
    public final kk2 x;
    public final jy4 y;

    public s70(kk2 kk2Var, jy4 jy4Var) {
        this.x = kk2Var;
        this.y = jy4Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        kk2 kk2Var = this.x;
        return this.y.compare(kk2Var.apply(obj), kk2Var.apply(obj2));
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof s70)) {
            return false;
        }
        s70 s70Var = (s70) obj;
        return this.x.equals(s70Var.x) && this.y.equals(s70Var.y);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.x, this.y});
    }

    public final String toString() {
        return this.y + ".onResultOf(" + this.x + ")";
    }
}
