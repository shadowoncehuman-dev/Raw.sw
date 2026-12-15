package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class xj extends sn2 {
    public static volatile xj m;
    public static final wj n = new wj(0);
    public final nb1 l = new nb1();

    public static xj E() {
        if (m != null) {
            return m;
        }
        synchronized (xj.class) {
            try {
                if (m == null) {
                    m = new xj();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return m;
    }
}
