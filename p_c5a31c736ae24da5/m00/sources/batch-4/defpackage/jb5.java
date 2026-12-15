package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class jb5 extends sk {
    public ts6[] f;
    public ts6[] g;
    public int h;
    public d74 i;

    @Override // defpackage.sk
    public final ts6 d(boolean[] zArr) {
        int i = -1;
        for (int i2 = 0; i2 < this.h; i2++) {
            ts6[] ts6VarArr = this.f;
            ts6 ts6Var = ts6VarArr[i2];
            if (!zArr[ts6Var.y]) {
                d74 d74Var = this.i;
                d74Var.y = ts6Var;
                int i3 = 8;
                if (i != -1) {
                    ts6 ts6Var2 = ts6VarArr[i];
                    while (i3 >= 0) {
                        float f = ts6Var2.E[i3];
                        float f2 = ((ts6) d74Var.y).E[i3];
                        if (f2 != f) {
                            if (f2 >= f) {
                                break;
                            }
                            i = i2;
                            break;
                            break;
                        }
                        i3--;
                    }
                } else {
                    while (i3 >= 0) {
                        float f3 = ((ts6) d74Var.y).E[i3];
                        if (f3 > 0.0f) {
                            break;
                        }
                        if (f3 < 0.0f) {
                            i = i2;
                            break;
                        }
                        i3--;
                    }
                }
            }
        }
        if (i == -1) {
            return null;
        }
        return this.f[i];
    }

    @Override // defpackage.sk
    public final boolean e() {
        return this.h == 0;
    }

    @Override // defpackage.sk
    public final void i(as3 as3Var, sk skVar, boolean z) {
        ts6 ts6Var = skVar.a;
        if (ts6Var == null) {
            return;
        }
        float[] fArr = ts6Var.E;
        fk fkVar = skVar.d;
        int iD = fkVar.d();
        for (int i = 0; i < iD; i++) {
            ts6 ts6VarE = fkVar.e(i);
            float f = fkVar.f(i);
            d74 d74Var = this.i;
            d74Var.y = ts6VarE;
            if (ts6VarE.x) {
                boolean z2 = true;
                for (int i2 = 0; i2 < 9; i2++) {
                    float[] fArr2 = ((ts6) d74Var.y).E;
                    float f2 = (fArr[i2] * f) + fArr2[i2];
                    fArr2[i2] = f2;
                    if (Math.abs(f2) < 1.0E-4f) {
                        ((ts6) d74Var.y).E[i2] = 0.0f;
                    } else {
                        z2 = false;
                    }
                }
                if (z2) {
                    ((jb5) d74Var.z).k((ts6) d74Var.y);
                }
            } else {
                for (int i3 = 0; i3 < 9; i3++) {
                    float f3 = fArr[i3];
                    if (f3 != 0.0f) {
                        float f4 = f3 * f;
                        if (Math.abs(f4) < 1.0E-4f) {
                            f4 = 0.0f;
                        }
                        ((ts6) d74Var.y).E[i3] = f4;
                    } else {
                        ((ts6) d74Var.y).E[i3] = 0.0f;
                    }
                }
                j(ts6VarE);
            }
            this.b = (skVar.b * f) + this.b;
        }
        k(ts6Var);
    }

    public final void j(ts6 ts6Var) {
        int i;
        ts6[] ts6VarArr;
        int i2 = this.h + 1;
        ts6[] ts6VarArr2 = this.f;
        if (i2 > ts6VarArr2.length) {
            ts6[] ts6VarArr3 = (ts6[]) Arrays.copyOf(ts6VarArr2, ts6VarArr2.length * 2);
            this.f = ts6VarArr3;
            this.g = (ts6[]) Arrays.copyOf(ts6VarArr3, ts6VarArr3.length * 2);
        }
        ts6[] ts6VarArr4 = this.f;
        int i3 = this.h;
        ts6VarArr4[i3] = ts6Var;
        int i4 = i3 + 1;
        this.h = i4;
        if (i4 > 1 && ts6VarArr4[i3].y > ts6Var.y) {
            int i5 = 0;
            while (true) {
                i = this.h;
                ts6VarArr = this.g;
                if (i5 >= i) {
                    break;
                }
                ts6VarArr[i5] = this.f[i5];
                i5++;
            }
            Arrays.sort(ts6VarArr, 0, i, new y94(15));
            for (int i6 = 0; i6 < this.h; i6++) {
                this.f[i6] = this.g[i6];
            }
        }
        ts6Var.x = true;
        ts6Var.a(this);
    }

    public final void k(ts6 ts6Var) {
        int i = 0;
        while (i < this.h) {
            if (this.f[i] == ts6Var) {
                while (true) {
                    int i2 = this.h;
                    if (i >= i2 - 1) {
                        this.h = i2 - 1;
                        ts6Var.x = false;
                        return;
                    } else {
                        ts6[] ts6VarArr = this.f;
                        int i3 = i + 1;
                        ts6VarArr[i] = ts6VarArr[i3];
                        i = i3;
                    }
                }
            } else {
                i++;
            }
        }
    }

    @Override // defpackage.sk
    public final String toString() {
        d74 d74Var = this.i;
        String str = " goal -> (" + this.b + ") : ";
        for (int i = 0; i < this.h; i++) {
            d74Var.y = this.f[i];
            str = str + d74Var + " ";
        }
        return str;
    }
}
