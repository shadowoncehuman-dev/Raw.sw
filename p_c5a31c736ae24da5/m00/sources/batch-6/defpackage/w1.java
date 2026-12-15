package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class w1 {
    public static final w1 c;
    public static final w1 d;
    public final boolean a;
    public final Throwable b;

    static {
        if (t2.A) {
            d = null;
            c = null;
        } else {
            d = new w1(null, false);
            c = new w1(null, true);
        }
    }

    public w1(Throwable th, boolean z) {
        this.a = z;
        this.b = th;
    }
}
