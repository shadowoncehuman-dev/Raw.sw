package defpackage;

import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class dc4 implements ws0 {
    public final int a;
    public final boolean b;

    public dc4(String str, int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    public final hs0 a(oz3 oz3Var, zy3 zy3Var, ux uxVar) {
        if (((HashSet) oz3Var.K.x).contains(pz3.x)) {
            return new ec4(this);
        }
        mx3.b("Animation contains merge paths but they are disabled.");
        return null;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("MergePaths{mode=");
        int i = this.a;
        if (i == 1) {
            str = "MERGE";
        } else if (i == 2) {
            str = "ADD";
        } else if (i == 3) {
            str = "SUBTRACT";
        } else if (i != 4) {
            str = i != 5 ? "null" : "EXCLUDE_INTERSECTIONS";
        } else {
            str = "INTERSECT";
        }
        sb.append(str);
        sb.append('}');
        return sb.toString();
    }
}
