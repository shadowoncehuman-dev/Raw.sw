package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class sm6 implements ws0 {
    public final String a;
    public final int b;
    public final xa c;
    public final boolean d;

    public sm6(String str, int i, xa xaVar, boolean z) {
        this.a = str;
        this.b = i;
        this.c = xaVar;
        this.d = z;
    }

    public final hs0 a(oz3 oz3Var, zy3 zy3Var, ux uxVar) {
        return new cm6(oz3Var, uxVar, this);
    }

    public final String toString() {
        return "ShapePath{name=" + this.a + ", index=" + this.b + '}';
    }
}
