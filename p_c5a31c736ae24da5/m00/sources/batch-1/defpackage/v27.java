package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public interface v27 {
    default l27 c(byte[] bArr, int i, int i2) {
        b33 b33VarJ = e33.j();
        f(bArr, 0, i2, u27.c, new k84(14, b33VarJ));
        return new py0(b33VarJ.g());
    }

    void f(byte[] bArr, int i, int i2, u27 u27Var, bs0 bs0Var);

    int g();

    default void reset() {
    }
}
