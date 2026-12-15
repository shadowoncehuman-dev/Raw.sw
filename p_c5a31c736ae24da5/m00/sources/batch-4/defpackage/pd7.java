package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public interface pd7 {
    void a(long j, int i, int i2, int i3, od7 od7Var);

    void b(y05 y05Var, int i, int i2);

    int c(o21 o21Var, int i, boolean z);

    default void e(int i, y05 y05Var) {
        b(y05Var, i, 0);
    }

    default int f(o21 o21Var, int i, boolean z) {
        return c(o21Var, i, z);
    }

    void g(ue2 ue2Var);

    default void d(long j) {
    }
}
