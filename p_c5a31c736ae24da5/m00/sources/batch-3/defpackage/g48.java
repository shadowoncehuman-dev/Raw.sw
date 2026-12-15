package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class g48 {
    public static int a(int i) {
        int iA;
        int i2 = 0;
        for (int i3 = 1; i3 <= 512; i3 <<= 1) {
            if ((i & i3) != 0) {
                if (i3 == 1) {
                    iA = p38.a();
                } else if (i3 == 2) {
                    iA = p38.m();
                } else if (i3 == 4) {
                    iA = p38.s();
                } else if (i3 == 8) {
                    iA = ar5.x();
                } else if (i3 == 16) {
                    iA = p38.v();
                } else if (i3 == 32) {
                    iA = p38.y();
                } else if (i3 == 64) {
                    iA = p38.A();
                } else if (i3 == 128) {
                    iA = p38.B();
                } else if (i3 == 512) {
                    iA = a44.a();
                }
                i2 |= iA;
            }
        }
        return i2;
    }
}
