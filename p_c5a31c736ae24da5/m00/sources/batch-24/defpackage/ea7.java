package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class ea7 {
    public static final ThreadLocal a = new ThreadLocal();

    public static yu1 a() {
        ThreadLocal threadLocal = a;
        yu1 yu1Var = (yu1) threadLocal.get();
        if (yu1Var != null) {
            return yu1Var;
        }
        n20 n20Var = new n20(Thread.currentThread());
        threadLocal.set(n20Var);
        return n20Var;
    }
}
