package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class vc6 {
    public final Map a;
    public final int b;

    public vc6(LinkedHashMap linkedHashMap, int i) {
        this.a = linkedHashMap;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vc6)) {
            return false;
        }
        vc6 vc6Var = (vc6) obj;
        return t73.d(this.a, vc6Var.a) && this.b == vc6Var.b;
    }

    public final int hashCode() {
        Map map = this.a;
        return Integer.hashCode(this.b) + ((map == null ? 0 : map.hashCode()) * 31);
    }

    public final String toString() {
        return "SanitizedLogAttributes(attributes=" + this.a + ", droppedCount=" + this.b + ")";
    }
}
