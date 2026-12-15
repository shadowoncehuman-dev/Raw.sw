package defpackage;

import android.graphics.SurfaceTexture;
import android.media.MediaFormat;
import android.opengl.GLES20;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class od6 implements xt7, nc0 {
    public int F;
    public SurfaceTexture G;
    public byte[] J;
    public final AtomicBoolean x = new AtomicBoolean();
    public final AtomicBoolean y = new AtomicBoolean(true);
    public final yc5 z = new yc5();
    public final cj2 A = new cj2();
    public final z40 B = new z40();
    public final z40 C = new z40();
    public final float[] D = new float[16];
    public final float[] E = new float[16];
    public volatile int H = 0;
    public int I = -1;

    public final void a(long j, float[] fArr) {
        ((z40) this.A.B).f(j, fArr);
    }

    public final void b() {
        this.B.k();
        cj2 cj2Var = this.A;
        ((z40) cj2Var.B).k();
        cj2Var.y = false;
        this.y.set(true);
    }

    public final SurfaceTexture c() {
        try {
            GLES20.glClearColor(0.5f, 0.5f, 0.5f, 1.0f);
            ve2.g();
            this.z.a();
            ve2.g();
            int[] iArr = new int[1];
            GLES20.glGenTextures(1, iArr, 0);
            ve2.g();
            int i = iArr[0];
            ve2.d(36197, i);
            this.F = i;
        } catch (qn2 e) {
            q40.m("SceneRenderer", "Failed to initialize the renderer", e);
        }
        SurfaceTexture surfaceTexture = new SurfaceTexture(this.F);
        this.G = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(new nd6(this));
        return this.G;
    }

    public final void d(long j, long j2, ue2 ue2Var, MediaFormat mediaFormat) {
        int i;
        ArrayList arrayListX;
        this.B.f(j2, Long.valueOf(j));
        byte[] bArr = ue2Var.B;
        int i2 = ue2Var.C;
        byte[] bArr2 = this.J;
        int i3 = this.I;
        this.J = bArr;
        if (i2 == -1) {
            i2 = this.H;
        }
        this.I = i2;
        if (i3 == i2 && Arrays.equals(bArr2, this.J)) {
            return;
        }
        byte[] bArr3 = this.J;
        xc5 xc5Var = null;
        if (bArr3 != null) {
            int i4 = this.I;
            y05 y05Var = new y05(bArr3);
            try {
                y05Var.O(4);
                int iM = y05Var.m();
                y05Var.N(0);
                if (iM == 1886547818) {
                    y05Var.O(8);
                    int i5 = y05Var.b;
                    int i6 = y05Var.c;
                    while (true) {
                        if (i5 < i6) {
                            int iM2 = y05Var.m() + i5;
                            if (iM2 > i5 && iM2 <= i6) {
                                int iM3 = y05Var.m();
                                if (iM3 != 2037673328 && iM3 != 1836279920) {
                                    y05Var.N(iM2);
                                    i5 = iM2;
                                }
                                y05Var.M(iM2);
                                arrayListX = hl0.X(y05Var);
                            }
                        }
                        arrayListX = null;
                    }
                } else {
                    arrayListX = hl0.X(y05Var);
                }
            } catch (ArrayIndexOutOfBoundsException unused) {
            }
            if (arrayListX != null) {
                int size = arrayListX.size();
                if (size == 1) {
                    wc5 wc5Var = (wc5) arrayListX.get(0);
                    xc5Var = new xc5(wc5Var, wc5Var, i4);
                } else if (size == 2) {
                    xc5Var = new xc5((wc5) arrayListX.get(0), (wc5) arrayListX.get(1), i4);
                }
            }
        }
        if (xc5Var == null || !yc5.c(xc5Var)) {
            int i7 = this.I;
            float radians = (float) Math.toRadians(180.0d);
            float radians2 = (float) Math.toRadians(360.0d);
            float f = radians / 36.0f;
            float f2 = radians2 / 72.0f;
            float[] fArr = new float[15984];
            float[] fArr2 = new float[10656];
            int i8 = 0;
            int i9 = 0;
            for (int i10 = 0; i10 < 36; i10 = i) {
                float f3 = radians / 2.0f;
                float f4 = (i10 * f) - f3;
                i = i10 + 1;
                float f5 = (i * f) - f3;
                int i11 = 0;
                while (i11 < 73) {
                    int i12 = i;
                    int i13 = 0;
                    int i14 = 2;
                    while (i13 < i14) {
                        float f6 = radians;
                        float f7 = i11 * f2;
                        float f8 = radians2;
                        double d = (f7 + 3.1415927f) - (radians2 / 2.0f);
                        double d2 = i13 == 0 ? f4 : f5;
                        fArr[i8] = -((float) (Math.cos(d2) * Math.sin(d) * 50.0d));
                        fArr[i8 + 1] = (float) (Math.sin(d2) * 50.0d);
                        int i15 = i8 + 3;
                        float f9 = f;
                        fArr[i8 + 2] = (float) (Math.cos(d2) * Math.cos(d) * 50.0d);
                        fArr2[i9] = f7 / f8;
                        int i16 = i9 + 2;
                        fArr2[i9 + 1] = ((i10 + i13) * f9) / f6;
                        if ((i11 == 0 && i13 == 0) || (i11 == 72 && i13 == 1)) {
                            System.arraycopy(fArr, i8, fArr, i15, 3);
                            i8 += 6;
                            i14 = 2;
                            System.arraycopy(fArr2, i9, fArr2, i16, 2);
                            i9 += 4;
                        } else {
                            i14 = 2;
                            i8 = i15;
                            i9 = i16;
                        }
                        i13++;
                        radians = f6;
                        f = f9;
                        radians2 = f8;
                    }
                    i11++;
                    i = i12;
                }
            }
            wc5 wc5Var2 = new wc5(new z40[]{new z40(0, 1, fArr, fArr2)});
            xc5Var = new xc5(wc5Var2, wc5Var2, i7);
        }
        this.C.f(j2, xc5Var);
    }
}
