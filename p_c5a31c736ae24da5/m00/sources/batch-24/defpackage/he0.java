package defpackage;

import java.util.ArrayList;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class he0 {
    public static final he0 c = new he0(gl0.f1(new ArrayList()), null);
    public final Set a;
    public final ak4 b;

    public he0(Set set, ak4 ak4Var) {
        this.a = set;
        this.b = ak4Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof he0)) {
            return false;
        }
        he0 he0Var = (he0) obj;
        return he0Var.a.equals(this.a) && t73.d(he0Var.b, this.b);
    }

    public final int hashCode() {
        int iHashCode = (this.a.hashCode() + 1517) * 41;
        ak4 ak4Var = this.b;
        return iHashCode + (ak4Var != null ? ak4Var.hashCode() : 0);
    }
}
