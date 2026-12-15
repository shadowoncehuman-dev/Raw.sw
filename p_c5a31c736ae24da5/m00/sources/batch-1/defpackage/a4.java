package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a4 {
    public static final a4 c;
    public static final a4 d;
    public final boolean a;
    public final Throwable b;

    static {
        if (h4.A) {
            d = null;
            c = null;
        } else {
            d = new a4(null, false);
            c = new a4(null, true);
        }
    }

    public a4(Throwable th, boolean z) {
        this.a = z;
        this.b = th;
    }
}
