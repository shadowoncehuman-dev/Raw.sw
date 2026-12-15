package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ky3 implements Cloneable {
    public /* synthetic */ int A;
    public /* synthetic */ boolean x;
    public /* synthetic */ long[] y;
    public /* synthetic */ Object[] z;

    public ky3(int i) {
        if (i == 0) {
            this.y = u53.d;
            this.z = u53.e;
            return;
        }
        int i2 = i * 8;
        for (int i3 = 4; i3 < 32; i3++) {
            int i4 = (1 << i3) - 12;
            if (i2 <= i4) {
                i2 = i4;
                break;
            }
        }
        int i5 = i2 / 8;
        this.y = new long[i5];
        this.z = new Object[i5];
    }

    public final void a() {
        int i = this.A;
        Object[] objArr = this.z;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = null;
        }
        this.A = 0;
        this.x = false;
    }

    public final Object b(long j) {
        Object obj;
        int iD = u53.d(this.y, this.A, j);
        if (iD < 0 || (obj = this.z[iD]) == l70.b) {
            return null;
        }
        return obj;
    }

    public final int c(long j) {
        if (this.x) {
            int i = this.A;
            long[] jArr = this.y;
            Object[] objArr = this.z;
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                Object obj = objArr[i3];
                if (obj != l70.b) {
                    if (i3 != i2) {
                        jArr[i2] = jArr[i3];
                        objArr[i2] = obj;
                        objArr[i3] = null;
                    }
                    i2++;
                }
            }
            this.x = false;
            this.A = i2;
        }
        return u53.d(this.y, this.A, j);
    }

    public final Object clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        objClone.getClass();
        ky3 ky3Var = (ky3) objClone;
        ky3Var.y = (long[]) this.y.clone();
        ky3Var.z = (Object[]) this.z.clone();
        return ky3Var;
    }

    public final long d(int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.A)) {
            p70.s(pa3.g(i, "Expected index to be within 0..size()-1, but was "));
            return 0L;
        }
        if (this.x) {
            long[] jArr = this.y;
            Object[] objArr = this.z;
            int i3 = 0;
            for (int i4 = 0; i4 < i2; i4++) {
                Object obj = objArr[i4];
                if (obj != l70.b) {
                    if (i4 != i3) {
                        jArr[i3] = jArr[i4];
                        objArr[i3] = obj;
                        objArr[i4] = null;
                    }
                    i3++;
                }
            }
            this.x = false;
            this.A = i3;
        }
        return this.y[i];
    }

    public final void e(long j, Object obj) {
        Object obj2 = l70.b;
        int iD = u53.d(this.y, this.A, j);
        if (iD >= 0) {
            this.z[iD] = obj;
            return;
        }
        int i = ~iD;
        int i2 = this.A;
        if (i < i2) {
            Object[] objArr = this.z;
            if (objArr[i] == obj2) {
                this.y[i] = j;
                objArr[i] = obj;
                return;
            }
        }
        if (this.x) {
            long[] jArr = this.y;
            if (i2 >= jArr.length) {
                Object[] objArr2 = this.z;
                int i3 = 0;
                for (int i4 = 0; i4 < i2; i4++) {
                    Object obj3 = objArr2[i4];
                    if (obj3 != obj2) {
                        if (i4 != i3) {
                            jArr[i3] = jArr[i4];
                            objArr2[i3] = obj3;
                            objArr2[i4] = null;
                        }
                        i3++;
                    }
                }
                this.x = false;
                this.A = i3;
                i = ~u53.d(this.y, i3, j);
            }
        }
        int i5 = this.A;
        if (i5 >= this.y.length) {
            int i6 = (i5 + 1) * 8;
            for (int i7 = 4; i7 < 32; i7++) {
                int i8 = (1 << i7) - 12;
                if (i6 <= i8) {
                    i6 = i8;
                    break;
                }
            }
            int i9 = i6 / 8;
            this.y = Arrays.copyOf(this.y, i9);
            this.z = Arrays.copyOf(this.z, i9);
        }
        int i10 = this.A - i;
        if (i10 != 0) {
            long[] jArr2 = this.y;
            int i11 = i + 1;
            jArr2.getClass();
            System.arraycopy(jArr2, i, jArr2, i11, i10);
            Object[] objArr3 = this.z;
            zk.T(i11, i, this.A, objArr3, objArr3);
        }
        this.y[i] = j;
        this.z[i] = obj;
        this.A++;
    }

    public final int f() {
        if (this.x) {
            int i = this.A;
            long[] jArr = this.y;
            Object[] objArr = this.z;
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                Object obj = objArr[i3];
                if (obj != l70.b) {
                    if (i3 != i2) {
                        jArr[i2] = jArr[i3];
                        objArr[i2] = obj;
                        objArr[i3] = null;
                    }
                    i2++;
                }
            }
            this.x = false;
            this.A = i2;
        }
        return this.A;
    }

    public final Object g(int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.A)) {
            p70.s(pa3.g(i, "Expected index to be within 0..size()-1, but was "));
            return null;
        }
        if (this.x) {
            long[] jArr = this.y;
            Object[] objArr = this.z;
            int i3 = 0;
            for (int i4 = 0; i4 < i2; i4++) {
                Object obj = objArr[i4];
                if (obj != l70.b) {
                    if (i4 != i3) {
                        jArr[i3] = jArr[i4];
                        objArr[i3] = obj;
                        objArr[i4] = null;
                    }
                    i3++;
                }
            }
            this.x = false;
            this.A = i3;
        }
        return this.z[i];
    }

    public final String toString() {
        if (f() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.A * 28);
        sb.append('{');
        int i = this.A;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            sb.append(d(i2));
            sb.append('=');
            Object objG = g(i2);
            if (objG != sb) {
                sb.append(objG);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public ky3() {
        this(10);
    }
}
