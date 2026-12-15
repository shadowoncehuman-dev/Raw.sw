package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class p81 {
    public static final wc1 a;

    static {
        String property;
        wc1 wc1Var;
        int i = y57.a;
        try {
            property = System.getProperty("kotlinx.coroutines.main.delay");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property != null ? Boolean.parseBoolean(property) : false) {
            ra1 ra1Var = xj1.a;
            pq2 pq2Var = n04.a;
            pq2 pq2Var2 = pq2Var.z;
            wc1Var = pq2Var;
            if (pq2Var == null) {
                wc1Var = o81.G;
            }
        } else {
            wc1Var = o81.G;
        }
        a = wc1Var;
    }
}
