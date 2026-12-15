package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class wm6 implements ws0 {
    public final int a;
    public final ya b;
    public final ya c;
    public final ya d;
    public final boolean e;

    public wm6(String str, int i, ya yaVar, ya yaVar2, ya yaVar3, boolean z) {
        this.a = i;
        this.b = yaVar;
        this.c = yaVar2;
        this.d = yaVar3;
        this.e = z;
    }

    public final hs0 a(oz3 oz3Var, zy3 zy3Var, ux uxVar) {
        return new yf7(uxVar, this);
    }

    public final String toString() {
        return "Trim Path: {start: " + this.b + ", end: " + this.c + ", offset: " + this.d + "}";
    }
}
