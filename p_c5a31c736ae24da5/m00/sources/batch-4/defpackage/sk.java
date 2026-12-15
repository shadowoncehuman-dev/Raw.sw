package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class sk {
    public final fk d;
    public ts6 a = null;
    public float b = 0.0f;
    public final ArrayList c = new ArrayList();
    public boolean e = false;

    public sk(n21 n21Var) {
        this.d = new fk(this, n21Var);
    }

    public final void a(as3 as3Var, int i) {
        ts6 ts6VarJ = as3Var.j(i);
        fk fkVar = this.d;
        fkVar.g(ts6VarJ, 1.0f);
        fkVar.g(as3Var.j(i), -1.0f);
    }

    public final void b(ts6 ts6Var, ts6 ts6Var2, ts6 ts6Var3, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.b = i;
        }
        fk fkVar = this.d;
        if (z) {
            fkVar.g(ts6Var, 1.0f);
            fkVar.g(ts6Var2, -1.0f);
            fkVar.g(ts6Var3, -1.0f);
        } else {
            fkVar.g(ts6Var, -1.0f);
            fkVar.g(ts6Var2, 1.0f);
            fkVar.g(ts6Var3, 1.0f);
        }
    }

    public final void c(ts6 ts6Var, ts6 ts6Var2, ts6 ts6Var3, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.b = i;
        }
        fk fkVar = this.d;
        if (z) {
            fkVar.g(ts6Var, 1.0f);
            fkVar.g(ts6Var2, -1.0f);
            fkVar.g(ts6Var3, 1.0f);
        } else {
            fkVar.g(ts6Var, -1.0f);
            fkVar.g(ts6Var2, 1.0f);
            fkVar.g(ts6Var3, -1.0f);
        }
    }

    public ts6 d(boolean[] zArr) {
        return f(zArr, null);
    }

    public boolean e() {
        return this.a == null && this.b == 0.0f && this.d.d() == 0;
    }

    public final ts6 f(boolean[] zArr, ts6 ts6Var) {
        int i;
        fk fkVar = this.d;
        int iD = fkVar.d();
        ts6 ts6Var2 = null;
        float f = 0.0f;
        for (int i2 = 0; i2 < iD; i2++) {
            float f2 = fkVar.f(i2);
            if (f2 < 0.0f) {
                ts6 ts6VarE = fkVar.e(i2);
                if ((zArr == null || !zArr[ts6VarE.y]) && ts6VarE != ts6Var && (((i = ts6VarE.I) == 3 || i == 4) && f2 < f)) {
                    f = f2;
                    ts6Var2 = ts6VarE;
                }
            }
        }
        return ts6Var2;
    }

    public final void g(ts6 ts6Var) {
        ts6 ts6Var2 = this.a;
        fk fkVar = this.d;
        if (ts6Var2 != null) {
            fkVar.g(ts6Var2, -1.0f);
            this.a.z = -1;
            this.a = null;
        }
        float fH = fkVar.h(ts6Var, true) * (-1.0f);
        this.a = ts6Var;
        if (fH == 1.0f) {
            return;
        }
        this.b /= fH;
        int i = fkVar.d;
        for (int i2 = 0; i != -1 && i2 < fkVar.b; i2++) {
            float[] fArr = (float[]) fkVar.k;
            fArr[i] = fArr[i] / fH;
            i = ((int[]) fkVar.j)[i];
        }
    }

    public final void h(as3 as3Var, ts6 ts6Var, boolean z) {
        if (ts6Var.C) {
            fk fkVar = this.d;
            float fC = fkVar.c(ts6Var);
            this.b = (ts6Var.B * fC) + this.b;
            fkVar.h(ts6Var, z);
            if (z) {
                ts6Var.b(this);
            }
            if (fkVar.d() == 0) {
                this.e = true;
                as3Var.b = true;
            }
        }
    }

    public void i(as3 as3Var, sk skVar, boolean z) {
        fk fkVar = this.d;
        fkVar.getClass();
        float fC = fkVar.c(skVar.a);
        fkVar.h(skVar.a, z);
        fk fkVar2 = skVar.d;
        int iD = fkVar2.d();
        for (int i = 0; i < iD; i++) {
            ts6 ts6VarE = fkVar2.e(i);
            fkVar.a(ts6VarE, fkVar2.c(ts6VarE) * fC, z);
        }
        this.b = (skVar.b * fC) + this.b;
        if (z) {
            skVar.a.b(this);
        }
        if (this.a == null || fkVar.d() != 0) {
            return;
        }
        this.e = true;
        as3Var.b = true;
    }

    public String toString() {
        boolean z;
        String strConcat = (this.a == null ? "0" : "" + this.a).concat(" = ");
        if (this.b != 0.0f) {
            StringBuilder sbM = bv0.m(strConcat);
            sbM.append(this.b);
            strConcat = sbM.toString();
            z = true;
        } else {
            z = false;
        }
        fk fkVar = this.d;
        int iD = fkVar.d();
        for (int i = 0; i < iD; i++) {
            ts6 ts6VarE = fkVar.e(i);
            if (ts6VarE != null) {
                float f = fkVar.f(i);
                if (f != 0.0f) {
                    String string = ts6VarE.toString();
                    if (z) {
                        if (f > 0.0f) {
                            strConcat = strConcat.concat(" + ");
                        } else {
                            strConcat = strConcat.concat(" - ");
                            f *= -1.0f;
                        }
                    } else if (f < 0.0f) {
                        strConcat = strConcat.concat("- ");
                        f *= -1.0f;
                    }
                    strConcat = f == 1.0f ? strConcat.concat(string) : strConcat + f + " " + string;
                    z = true;
                }
            }
        }
        return !z ? strConcat.concat("0.0") : strConcat;
    }
}
