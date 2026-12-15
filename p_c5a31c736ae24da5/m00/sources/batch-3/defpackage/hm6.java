package defpackage;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class hm6 implements ws0 {
    public final String a;
    public final List b;
    public final boolean c;

    public hm6(String str, List list, boolean z) {
        this.a = str;
        this.b = list;
        this.c = z;
    }

    public final hs0 a(oz3 oz3Var, zy3 zy3Var, ux uxVar) {
        return new ps0(oz3Var, uxVar, this, zy3Var);
    }

    public final String toString() {
        return "ShapeGroup{name='" + this.a + "' Shapes: " + Arrays.toString(this.b.toArray()) + '}';
    }
}
