package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class sn4 {
    public final boolean a;
    public final List b;
    public final List c;
    public final z47 d;

    public sn4(boolean z, List list, List list2) {
        this.a = z;
        this.b = list;
        this.c = list2;
        this.d = new z47(new gf4(2, this));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sn4)) {
            return false;
        }
        sn4 sn4Var = (sn4) obj;
        return this.a == sn4Var.a && t73.d(this.b, sn4Var.b) && t73.d(this.c, sn4Var.c);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.a) * 31;
        List list = this.b;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List list2 = this.c;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        return "NetworkTracesConfiguration(enabled=" + this.a + ", hosts=" + this.b + ", methods=" + this.c + ")";
    }

    public /* synthetic */ sn4() {
        this(false, null, null);
    }
}
