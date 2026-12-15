package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class rk {
    public static final int a;

    static {
        Object z46Var;
        try {
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            z46Var = property != null ? t17.Y(property) : null;
        } catch (Throwable th) {
            z46Var = new z46(th);
        }
        Integer num = (Integer) (z46Var instanceof z46 ? null : z46Var);
        a = num != null ? num.intValue() : 2097152;
    }
}
