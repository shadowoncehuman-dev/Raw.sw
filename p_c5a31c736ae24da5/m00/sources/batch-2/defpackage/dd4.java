package defpackage;

import java.util.Map;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@xj6
public final class dd4 {
    public static final cd4 Companion = new cd4();
    public static final Lazy[] d = {null, null, ej2.A(fq3.y, new uk3(5))};
    public final String a;
    public final String b;
    public final Map c;

    public /* synthetic */ dd4(int i, String str, String str2, Map map) {
        if (7 != (i & 7)) {
            f66.C(i, 7, bd4.a.d());
            throw null;
        }
        this.a = str;
        this.b = str2;
        this.c = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dd4)) {
            return false;
        }
        dd4 dd4Var = (dd4) obj;
        return t73.d(this.a, dd4Var.a) && t73.d(this.b, dd4Var.b) && t73.d(this.c, dd4Var.c);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Map map = this.c;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbO = dr0.o("AppUpdatesInfo(updateId=", this.a, ", runtimeVersion=", this.b, ", requestHeaders=");
        sbO.append(this.c);
        sbO.append(")");
        return sbO.toString();
    }

    public dd4(String str, Map map, String str2) {
        this.a = str;
        this.b = str2;
        this.c = map;
    }
}
