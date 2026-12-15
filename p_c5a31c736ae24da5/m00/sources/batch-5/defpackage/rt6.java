package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class rt6 implements Cloneable {
    public /* synthetic */ int A;
    public /* synthetic */ boolean x;
    public /* synthetic */ int[] y;
    public /* synthetic */ Object[] z;

    public rt6(int i) {
        int i2;
        int i3 = 4;
        while (true) {
            i2 = 40;
            if (i3 >= 32) {
                break;
            }
            int i4 = (1 << i3) - 12;
            if (40 <= i4) {
                i2 = i4;
                break;
            }
            i3++;
        }
        int i5 = i2 / 4;
        this.y = new int[i5];
        this.z = new Object[i5];
    }

    public final boolean a(int i) {
        if (this.x) {
            eo7.a(this);
        }
        return u53.c(this.A, i, this.y) >= 0;
    }

    public final Object b(int i) {
        Object obj;
        int iC = u53.c(this.A, i, this.y);
        if (iC < 0 || (obj = this.z[iC]) == eo7.d) {
            return null;
        }
        return obj;
    }

    public final void c(int i, Object obj) {
        int iC = u53.c(this.A, i, this.y);
        if (iC >= 0) {
            this.z[iC] = obj;
            return;
        }
        int i2 = ~iC;
        int i3 = this.A;
        if (i2 < i3) {
            Object[] objArr = this.z;
            if (objArr[i2] == eo7.d) {
                this.y[i2] = i;
                objArr[i2] = obj;
                return;
            }
        }
        if (this.x && i3 >= this.y.length) {
            eo7.a(this);
            i2 = ~u53.c(this.A, i, this.y);
        }
        int i4 = this.A;
        if (i4 >= this.y.length) {
            int i5 = (i4 + 1) * 4;
            for (int i6 = 4; i6 < 32; i6++) {
                int i7 = (1 << i6) - 12;
                if (i5 <= i7) {
                    i5 = i7;
                    break;
                }
            }
            int i8 = i5 / 4;
            this.y = Arrays.copyOf(this.y, i8);
            this.z = Arrays.copyOf(this.z, i8);
        }
        int i9 = this.A;
        if (i9 - i2 != 0) {
            int[] iArr = this.y;
            int i10 = i2 + 1;
            zk.S(i10, i2, i9, iArr, iArr);
            Object[] objArr2 = this.z;
            zk.T(i10, i2, this.A, objArr2, objArr2);
        }
        this.y[i2] = i;
        this.z[i2] = obj;
        this.A++;
    }

    public final Object clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        objClone.getClass();
        rt6 rt6Var = (rt6) objClone;
        rt6Var.y = (int[]) this.y.clone();
        rt6Var.z = (Object[]) this.z.clone();
        return rt6Var;
    }

    public final int d() {
        if (this.x) {
            eo7.a(this);
        }
        return this.A;
    }

    public final Object e(int i) {
        if (this.x) {
            eo7.a(this);
        }
        Object[] objArr = this.z;
        if (i < objArr.length) {
            return objArr[i];
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    public final String toString() {
        if (d() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.A * 28);
        sb.append('{');
        int i = this.A;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            if (this.x) {
                eo7.a(this);
            }
            sb.append(this.y[i2]);
            sb.append('=');
            Object objE = e(i2);
            if (objE != this) {
                sb.append(objE);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
