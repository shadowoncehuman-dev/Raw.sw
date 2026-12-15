package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class is7 {
    public static final is7 d = new is7(-1.0d, 0.0d);
    public static final is7 e = new is7(1.0d, 0.0d);
    public static final is7 f = new is7(0.0d, -1.0d);
    public static final is7 g = new is7(0.0d, 1.0d);
    public static final is7 h = new is7(1.0d, -1.0d);
    public static final is7 i = new is7(1.0d, 1.0d);
    public static final is7 j = new is7(-1.0d, -1.0d);
    public static final is7 k = new is7(-1.0d, 1.0d);
    public static final is7 l = new is7(0.0d, 0.0d);
    public final double a;
    public final double b;
    public final double c;

    public is7(double d2, double d3) {
        double dHypot = Math.hypot(d2, d3);
        this.c = dHypot;
        boolean z = dHypot > 0.1d;
        this.a = z ? d2 / dHypot : 0.0d;
        this.b = z ? d3 / dHypot : 0.0d;
    }
}
