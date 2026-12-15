package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class oc0 extends py {
    public final i61 P;
    public final y05 Q;
    public nc0 R;
    public long S;

    public oc0() {
        super(6);
        this.P = new i61(1);
        this.Q = new y05();
    }

    public final int D(ue2 ue2Var) {
        return "application/x-camera-motion".equals(ue2Var.n) ? py.b(4, 0, 0, 0) : py.b(0, 0, 0, 0);
    }

    public final void c(int i, Object obj) {
        if (i == 8) {
            this.R = (nc0) obj;
        }
    }

    public final String k() {
        return "CameraMotionRenderer";
    }

    public final boolean m() {
        return l();
    }

    public final boolean o() {
        return true;
    }

    public final void p() {
        nc0 nc0Var = this.R;
        if (nc0Var != null) {
            nc0Var.b();
        }
    }

    public final void r(boolean z, boolean z2, long j) {
        this.S = Long.MIN_VALUE;
        nc0 nc0Var = this.R;
        if (nc0Var != null) {
            nc0Var.b();
        }
    }

    public final void z(long j, long j2) {
        float[] fArr;
        while (!l() && this.S < 100000 + j) {
            i61 i61Var = this.P;
            i61Var.x();
            d68 d68Var = ((py) this).z;
            d68Var.l();
            if (y(d68Var, i61Var, 0) != -4 || i61Var.i(4)) {
                return;
            }
            long j3 = i61Var.D;
            this.S = j3;
            boolean z = j3 < ((py) this).I;
            if (this.R != null && !z) {
                i61Var.A();
                ByteBuffer byteBuffer = i61Var.B;
                String str = sq7.a;
                if (byteBuffer.remaining() != 16) {
                    fArr = null;
                } else {
                    byte[] bArrArray = byteBuffer.array();
                    int iLimit = byteBuffer.limit();
                    y05 y05Var = this.Q;
                    y05Var.L(bArrArray, iLimit);
                    y05Var.N(byteBuffer.arrayOffset() + 4);
                    float[] fArr2 = new float[3];
                    for (int i = 0; i < 3; i++) {
                        fArr2[i] = Float.intBitsToFloat(y05Var.o());
                    }
                    fArr = fArr2;
                }
                if (fArr != null) {
                    this.R.a(this.S - ((py) this).H, fArr);
                }
            }
        }
    }
}
