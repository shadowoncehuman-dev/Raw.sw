package defpackage;

import java.io.IOException;
import java.util.ConcurrentModificationException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class x11 implements gu3 {
    public final /* synthetic */ int x;
    public final Object y;

    public /* synthetic */ x11(int i, Object obj) {
        this.x = i;
        this.y = obj;
    }

    public final void e(iu3 iu3Var, long j, long j2, boolean z) {
        switch (this.x) {
            case 0:
                ((y11) this.y).A((d15) iu3Var, j, j2);
                break;
        }
    }

    public final void j(iu3 iu3Var, long j, long j2) {
        boolean z;
        switch (this.x) {
            case 0:
                d15 d15Var = (d15) iu3Var;
                y11 y11Var = (y11) this.y;
                long j3 = d15Var.x;
                f31 f31Var = d15Var.y;
                h07 h07Var = d15Var.A;
                au3 au3Var = new au3(f31Var, h07Var.z, h07Var.A, j, j2, h07Var.y);
                y11Var.J.getClass();
                y11Var.N.H(au3Var, d15Var.z);
                y11Var.h0 = ((Long) d15Var.C).longValue() - j;
                y11Var.C(true);
                return;
            default:
                no2 no2Var = (no2) this.y;
                synchronized (hj7.d) {
                    z = hj7.e;
                    break;
                }
                if (z) {
                    no2Var.a0();
                    return;
                } else {
                    ((y11) no2Var.x).B(new IOException(new ConcurrentModificationException()));
                    return;
                }
        }
    }

    public final x53 w(iu3 iu3Var, long j, long j2, IOException iOException, int i) {
        int i2 = this.x;
        x53 x53Var = t58.C;
        Object obj = this.y;
        switch (i2) {
            case 0:
                d15 d15Var = (d15) iu3Var;
                y11 y11Var = (y11) obj;
                qi2 qi2Var = y11Var.N;
                long j3 = d15Var.x;
                f31 f31Var = d15Var.y;
                h07 h07Var = d15Var.A;
                qi2Var.K(new au3(f31Var, h07Var.z, h07Var.A, j, j2, h07Var.y), d15Var.z, iOException, true);
                y11Var.J.getClass();
                y11Var.B(iOException);
                break;
            default:
                ((y11) ((no2) obj).x).B(iOException);
                break;
        }
        return x53Var;
    }

    private final void a(iu3 iu3Var, long j, long j2, boolean z) {
    }
}
