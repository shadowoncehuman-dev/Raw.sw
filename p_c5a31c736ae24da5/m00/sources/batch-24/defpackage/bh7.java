package defpackage;

import io.github.expo.kolibri.binary.BinaryTag;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class bh7 extends vv {
    public static final bh7 h = new bh7(0);
    public static final bh7 i = new bh7(1);
    public static final bh7 j = new bh7(2);
    public final /* synthetic */ int g;

    public /* synthetic */ bh7(int i2) {
        this.g = i2;
    }

    public final u56 K(ch7 ch7Var, zn3 zn3Var) {
        switch (this.g) {
            case BinaryTag.BOOLEAN /* 0 */:
                ch7Var.getClass();
                zn3Var.getClass();
                return ch7Var.c.s(zn3Var);
            case 1:
                ch7Var.getClass();
                zn3Var.getClass();
                throw new UnsupportedOperationException("Should not be called");
            default:
                ch7Var.getClass();
                zn3Var.getClass();
                return ch7Var.c.O(zn3Var);
        }
    }
}
