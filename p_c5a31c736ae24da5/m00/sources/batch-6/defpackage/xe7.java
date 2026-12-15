package defpackage;

import android.view.animation.AnimationUtils;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class xe7 extends af7 {
    public boolean b;
    public boolean c;
    public nv6 e;
    public final qi2 f;
    public Runnable g;
    public final /* synthetic */ ff7 h;
    public long a = -1L;
    public int d = 0;

    public xe7(ff7 ff7Var) {
        this.h = ff7Var;
        qi2 qi2Var = new qi2(19, (byte) 0);
        long[] jArr = new long[20];
        qi2Var.z = jArr;
        qi2Var.A = new float[20];
        qi2Var.y = 0;
        Arrays.fill(jArr, Long.MIN_VALUE);
        this.f = qi2Var;
    }

    public final void g(ze7 ze7Var) {
        this.c = true;
    }

    public final void h() {
        if (this.b) {
            i();
            this.e.a(((ze7) this.h).V + 1);
        } else {
            this.d = 1;
            this.g = null;
        }
    }

    public final void i() {
        if (this.e != null) {
            return;
        }
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        float f = this.a;
        qi2 qi2Var = this.f;
        int i = qi2Var.y;
        float[] fArr = (float[]) qi2Var.A;
        long[] jArr = (long[]) qi2Var.z;
        char c = 20;
        int i2 = (i + 1) % 20;
        qi2Var.y = i2;
        jArr[i2] = jCurrentAnimationTimeMillis;
        fArr[i2] = f;
        qb2 qb2Var = new qb2();
        float fSqrt = 0.0f;
        qb2Var.x = 0.0f;
        this.e = new nv6(qb2Var);
        ov6 ov6Var = new ov6();
        ov6Var.a(1.0f);
        ov6Var.b(200.0f);
        nv6 nv6Var = this.e;
        nv6Var.m = ov6Var;
        nv6Var.b = this.a;
        nv6Var.c = true;
        ArrayList arrayList = nv6Var.l;
        if (nv6Var.f) {
            c82.r("Error: Update listeners must be added beforethe animation.");
            return;
        }
        if (!arrayList.contains(this)) {
            arrayList.add(this);
        }
        nv6 nv6Var2 = this.e;
        int i3 = qi2Var.y;
        long j = Long.MIN_VALUE;
        if (i3 != 0 || jArr[i3] != Long.MIN_VALUE) {
            long j2 = jArr[i3];
            int i4 = 0;
            long j3 = j2;
            while (true) {
                long j4 = jArr[i3];
                if (j4 == j) {
                    break;
                }
                float f2 = j2 - j4;
                float fAbs = Math.abs(j4 - j3);
                if (f2 > 100.0f || fAbs > 40.0f) {
                    break;
                }
                if (i3 == 0) {
                    i3 = 20;
                }
                i3--;
                i4++;
                if (i4 >= 20) {
                    break;
                }
                j3 = j4;
                j = Long.MIN_VALUE;
            }
            if (i4 >= 2) {
                int i5 = qi2Var.y;
                float f3 = 1000.0f;
                if (i4 == 2) {
                    int i6 = i5 == 0 ? 19 : i5 - 1;
                    float f4 = jArr[i5] - jArr[i6];
                    if (f4 != 0.0f) {
                        fSqrt = ((fArr[i5] - fArr[i6]) / f4) * 1000.0f;
                    }
                } else {
                    int i7 = ((i5 - i4) + 21) % 20;
                    int i8 = (i5 + 21) % 20;
                    long j5 = jArr[i7];
                    float f5 = fArr[i7];
                    int i9 = i7 + 1;
                    int i10 = i9 % 20;
                    float f6 = 0.0f;
                    while (i10 != i8) {
                        long j6 = jArr[i10];
                        float f7 = fSqrt;
                        int i11 = i8;
                        float f8 = j6 - j5;
                        if (f8 != f7) {
                            float f9 = fArr[i10];
                            float f10 = (f9 - f5) / f8;
                            float fAbs2 = (Math.abs(f10) * (f10 - ((float) (Math.sqrt(2.0f * Math.abs(f6)) * ((double) Math.signum(f6)))))) + f6;
                            if (i10 == i9) {
                                fAbs2 *= 0.5f;
                            }
                            f6 = fAbs2;
                            f5 = f9;
                            j5 = j6;
                        }
                        i10 = (i10 + 1) % 20;
                        fSqrt = f7;
                        i8 = i11;
                        c = c;
                        f3 = f3;
                    }
                    fSqrt = ((float) (Math.sqrt(Math.abs(f6) * 2.0f) * ((double) Math.signum(f6)))) * f3;
                }
            }
        }
        nv6Var2.a = fSqrt;
        nv6 nv6Var3 = this.e;
        nv6Var3.g = ((ze7) this.h).V + 1;
        nv6Var3.h = -1.0f;
        nv6Var3.j = 4.0f;
        Object obj = new Object() { // from class: we7
        };
        ArrayList arrayList2 = nv6Var3.k;
        if (arrayList2.contains(obj)) {
            return;
        }
        arrayList2.add(obj);
    }
}
