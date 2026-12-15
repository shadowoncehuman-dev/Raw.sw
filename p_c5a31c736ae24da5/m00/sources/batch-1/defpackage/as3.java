package defpackage;

import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class as3 {
    public static boolean q = false;
    public final jb5 d;
    public final n21 m;
    public sk p;
    public int a = 1000;
    public boolean b = false;
    public int c = 0;
    public int e = 32;
    public int f = 32;
    public boolean h = false;
    public boolean[] i = new boolean[32];
    public int j = 1;
    public int k = 0;
    public int l = 32;
    public ts6[] n = new ts6[1000];
    public int o = 0;
    public sk[] g = new sk[32];

    public as3() {
        s();
        n21 n21Var = new n21();
        n21Var.x = new sw(16, (byte) 0);
        n21Var.y = new sw(16, (byte) 0);
        n21Var.z = new ts6[32];
        this.m = n21Var;
        jb5 jb5Var = new jb5(n21Var);
        jb5Var.f = new ts6[IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT];
        jb5Var.g = new ts6[IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT];
        jb5Var.h = 0;
        jb5Var.i = new d74(jb5Var);
        this.d = jb5Var;
        this.p = new sk(n21Var);
    }

    public static int n(Object obj) {
        ts6 ts6Var = ((sq0) obj).i;
        if (ts6Var != null) {
            return (int) (ts6Var.B + 0.5f);
        }
        return 0;
    }

    public final ts6 a(int i) {
        sw swVar = (sw) this.m.y;
        int i2 = swVar.y;
        Object obj = null;
        if (i2 > 0) {
            int i3 = i2 - 1;
            Object[] objArr = (Object[]) swVar.z;
            Object obj2 = objArr[i3];
            objArr[i3] = null;
            swVar.y = i3;
            obj = obj2;
        }
        ts6 ts6Var = (ts6) obj;
        if (ts6Var == null) {
            ts6Var = new ts6(i);
            ts6Var.I = i;
        } else {
            ts6Var.c();
            ts6Var.I = i;
        }
        int i4 = this.o;
        int i5 = this.a;
        if (i4 >= i5) {
            int i6 = i5 * 2;
            this.a = i6;
            this.n = (ts6[]) Arrays.copyOf(this.n, i6);
        }
        ts6[] ts6VarArr = this.n;
        int i7 = this.o;
        this.o = i7 + 1;
        ts6VarArr[i7] = ts6Var;
        return ts6Var;
    }

    public final void b(ts6 ts6Var, ts6 ts6Var2, int i, float f, ts6 ts6Var3, ts6 ts6Var4, int i2, int i3) {
        sk skVarL = l();
        if (ts6Var2 == ts6Var3) {
            skVarL.d.g(ts6Var, 1.0f);
            skVarL.d.g(ts6Var4, 1.0f);
            skVarL.d.g(ts6Var2, -2.0f);
        } else {
            fk fkVar = skVarL.d;
            if (f == 0.5f) {
                fkVar.g(ts6Var, 1.0f);
                skVarL.d.g(ts6Var2, -1.0f);
                skVarL.d.g(ts6Var3, -1.0f);
                skVarL.d.g(ts6Var4, 1.0f);
                if (i > 0 || i2 > 0) {
                    skVarL.b = (-i) + i2;
                }
            } else if (f <= 0.0f) {
                fkVar.g(ts6Var, -1.0f);
                skVarL.d.g(ts6Var2, 1.0f);
                skVarL.b = i;
            } else if (f >= 1.0f) {
                fkVar.g(ts6Var4, -1.0f);
                skVarL.d.g(ts6Var3, 1.0f);
                skVarL.b = -i2;
            } else {
                float f2 = 1.0f - f;
                fkVar.g(ts6Var, f2 * 1.0f);
                skVarL.d.g(ts6Var2, f2 * (-1.0f));
                skVarL.d.g(ts6Var3, (-1.0f) * f);
                skVarL.d.g(ts6Var4, 1.0f * f);
                if (i > 0 || i2 > 0) {
                    skVarL.b = (i2 * f) + ((-i) * f2);
                }
            }
        }
        if (i3 != 8) {
            skVarL.a(this, i3);
        }
        c(skVarL);
    }

    /* JADX WARN: Code duplicated, block: B:119:0x01af */
    /* JADX WARN: Code duplicated, block: B:57:0x00d7 */
    /* JADX WARN: Code duplicated, block: B:75:0x00f9 */
    public final void c(sk skVar) {
        boolean z;
        boolean z2;
        ts6 ts6VarF;
        if (this.k + 1 >= this.l || this.j + 1 >= this.f) {
            o();
        }
        if (skVar.e) {
            z = false;
        } else {
            ArrayList arrayList = skVar.c;
            if (this.g.length != 0) {
                boolean z3 = false;
                while (!z3) {
                    int iD = skVar.d.d();
                    for (int i = 0; i < iD; i++) {
                        ts6 ts6VarE = skVar.d.e(i);
                        if (ts6VarE.z != -1 || ts6VarE.C) {
                            arrayList.add(ts6VarE);
                        }
                    }
                    int size = arrayList.size();
                    if (size > 0) {
                        for (int i2 = 0; i2 < size; i2++) {
                            ts6 ts6Var = (ts6) arrayList.get(i2);
                            if (ts6Var.C) {
                                skVar.h(this, ts6Var, true);
                            } else {
                                skVar.i(this, this.g[ts6Var.z], true);
                            }
                        }
                        arrayList.clear();
                    } else {
                        z3 = true;
                    }
                }
                if (skVar.a != null && skVar.d.d() == 0) {
                    skVar.e = true;
                    this.b = true;
                }
            }
            if (skVar.e()) {
                return;
            }
            float f = skVar.b;
            float f2 = 0.0f;
            if (f < 0.0f) {
                skVar.b = f * (-1.0f);
                fk fkVar = skVar.d;
                int i3 = fkVar.d;
                for (int i4 = 0; i3 != -1 && i4 < fkVar.b; i4++) {
                    float[] fArr = (float[]) fkVar.k;
                    fArr[i3] = fArr[i3] * (-1.0f);
                    i3 = ((int[]) fkVar.j)[i3];
                }
            }
            int iD2 = skVar.d.d();
            float f3 = 0.0f;
            float f4 = 0.0f;
            ts6 ts6Var2 = null;
            ts6 ts6Var3 = null;
            int i5 = 0;
            boolean z4 = false;
            boolean z5 = false;
            while (i5 < iD2) {
                float f5 = skVar.d.f(i5);
                ts6 ts6VarE2 = skVar.d.e(i5);
                float f6 = f2;
                if (ts6VarE2.I == 1) {
                    if (ts6Var2 == null) {
                        if (ts6VarE2.H <= 1) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        ts6Var2 = ts6VarE2;
                        f3 = f5;
                    } else {
                        if (f3 > f5) {
                            if (ts6VarE2.H > 1) {
                                z4 = false;
                            }
                            ts6Var2 = ts6VarE2;
                            f3 = f5;
                        } else if (z4 || ts6VarE2.H > 1) {
                        }
                        z4 = true;
                        ts6Var2 = ts6VarE2;
                        f3 = f5;
                    }
                } else if (ts6Var2 == null && f5 < f6) {
                    if (ts6Var3 == null) {
                        if (ts6VarE2.H <= 1) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        ts6Var3 = ts6VarE2;
                        f4 = f5;
                    } else {
                        if (f4 > f5) {
                            if (ts6VarE2.H > 1) {
                                z5 = false;
                            }
                            ts6Var3 = ts6VarE2;
                            f4 = f5;
                        } else if (z5 || ts6VarE2.H > 1) {
                        }
                        z5 = true;
                        ts6Var3 = ts6VarE2;
                        f4 = f5;
                    }
                }
                i5++;
                f2 = f6;
            }
            float f7 = f2;
            if (ts6Var2 == null) {
                ts6Var2 = ts6Var3;
            }
            if (ts6Var2 == null) {
                z2 = true;
            } else {
                skVar.g(ts6Var2);
                z2 = false;
            }
            if (skVar.d.d() == 0) {
                skVar.e = true;
            }
            if (z2) {
                if (this.j + 1 >= this.f) {
                    o();
                }
                ts6 ts6VarA = a(3);
                int i6 = this.c + 1;
                this.c = i6;
                this.j++;
                ts6VarA.y = i6;
                n21 n21Var = this.m;
                ((ts6[]) n21Var.z)[i6] = ts6VarA;
                skVar.a = ts6VarA;
                int i7 = this.k;
                h(skVar);
                if (this.k == i7 + 1) {
                    sk skVar2 = this.p;
                    skVar2.a = null;
                    skVar2.d.b();
                    for (int i8 = 0; i8 < skVar.d.d(); i8++) {
                        skVar2.d.a(skVar.d.e(i8), skVar.d.f(i8), true);
                    }
                    r(this.p);
                    if (ts6VarA.z == -1) {
                        if (skVar.a == ts6VarA && (ts6VarF = skVar.f(null, ts6VarA)) != null) {
                            skVar.g(ts6VarF);
                        }
                        if (!skVar.e) {
                            skVar.a.e(this, skVar);
                        }
                        ((sw) n21Var.x).F(skVar);
                        this.k--;
                    }
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            ts6 ts6Var4 = skVar.a;
            if (ts6Var4 == null) {
                return;
            }
            if (ts6Var4.I != 1 && skVar.b < f7) {
                return;
            }
        }
        if (z) {
            return;
        }
        h(skVar);
    }

    public final void d(ts6 ts6Var, int i) {
        int i2 = ts6Var.z;
        if (i2 == -1) {
            ts6Var.d(this, i);
            for (int i3 = 0; i3 < this.c + 1; i3++) {
                ts6 ts6Var2 = ((ts6[]) this.m.z)[i3];
            }
            return;
        }
        if (i2 == -1) {
            sk skVarL = l();
            skVarL.a = ts6Var;
            float f = i;
            ts6Var.B = f;
            skVarL.b = f;
            skVarL.e = true;
            c(skVarL);
            return;
        }
        sk skVar = this.g[i2];
        if (skVar.e) {
            skVar.b = i;
            return;
        }
        if (skVar.d.d() == 0) {
            skVar.e = true;
            skVar.b = i;
            return;
        }
        sk skVarL2 = l();
        if (i < 0) {
            skVarL2.b = i * (-1);
            skVarL2.d.g(ts6Var, 1.0f);
        } else {
            skVarL2.b = i;
            skVarL2.d.g(ts6Var, -1.0f);
        }
        c(skVarL2);
    }

    public final void e(ts6 ts6Var, ts6 ts6Var2, int i, int i2) {
        if (i2 == 8 && ts6Var2.C && ts6Var.z == -1) {
            ts6Var.d(this, ts6Var2.B + i);
            return;
        }
        sk skVarL = l();
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            skVarL.b = i;
        }
        fk fkVar = skVarL.d;
        if (z) {
            fkVar.g(ts6Var, 1.0f);
            skVarL.d.g(ts6Var2, -1.0f);
        } else {
            fkVar.g(ts6Var, -1.0f);
            skVarL.d.g(ts6Var2, 1.0f);
        }
        if (i2 != 8) {
            skVarL.a(this, i2);
        }
        c(skVarL);
    }

    public final void f(ts6 ts6Var, ts6 ts6Var2, int i, int i2) {
        sk skVarL = l();
        ts6 ts6VarM = m();
        ts6VarM.A = 0;
        skVarL.b(ts6Var, ts6Var2, ts6VarM, i);
        if (i2 != 8) {
            skVarL.d.g(j(i2), (int) (skVarL.d.c(ts6VarM) * (-1.0f)));
        }
        c(skVarL);
    }

    public final void g(ts6 ts6Var, ts6 ts6Var2, int i, int i2) {
        sk skVarL = l();
        ts6 ts6VarM = m();
        ts6VarM.A = 0;
        skVarL.c(ts6Var, ts6Var2, ts6VarM, i);
        if (i2 != 8) {
            skVarL.d.g(j(i2), (int) (skVarL.d.c(ts6VarM) * (-1.0f)));
        }
        c(skVarL);
    }

    public final void h(sk skVar) {
        int i;
        if (skVar.e) {
            skVar.a.d(this, skVar.b);
        } else {
            sk[] skVarArr = this.g;
            int i2 = this.k;
            skVarArr[i2] = skVar;
            ts6 ts6Var = skVar.a;
            ts6Var.z = i2;
            this.k = i2 + 1;
            ts6Var.e(this, skVar);
        }
        if (this.b) {
            int i3 = 0;
            while (i3 < this.k) {
                if (this.g[i3] == null) {
                    System.out.println("WTF");
                }
                sk skVar2 = this.g[i3];
                if (skVar2 != null && skVar2.e) {
                    skVar2.a.d(this, skVar2.b);
                    ((sw) this.m.x).F(skVar2);
                    this.g[i3] = null;
                    int i4 = i3 + 1;
                    int i5 = i4;
                    while (true) {
                        i = this.k;
                        if (i4 >= i) {
                            break;
                        }
                        sk[] skVarArr2 = this.g;
                        int i6 = i4 - 1;
                        sk skVar3 = skVarArr2[i4];
                        skVarArr2[i6] = skVar3;
                        ts6 ts6Var2 = skVar3.a;
                        if (ts6Var2.z == i4) {
                            ts6Var2.z = i6;
                        }
                        i5 = i4;
                        i4++;
                    }
                    if (i5 < i) {
                        this.g[i5] = null;
                    }
                    this.k = i - 1;
                    i3--;
                }
                i3++;
            }
            this.b = false;
        }
    }

    public final void i() {
        for (int i = 0; i < this.k; i++) {
            sk skVar = this.g[i];
            skVar.a.B = skVar.b;
        }
    }

    public final ts6 j(int i) {
        if (this.j + 1 >= this.f) {
            o();
        }
        ts6 ts6VarA = a(4);
        float[] fArr = ts6VarA.E;
        int i2 = this.c + 1;
        this.c = i2;
        this.j++;
        ts6VarA.y = i2;
        ts6VarA.A = i;
        ((ts6[]) this.m.z)[i2] = ts6VarA;
        jb5 jb5Var = this.d;
        jb5Var.i.y = ts6VarA;
        Arrays.fill(fArr, 0.0f);
        fArr[ts6VarA.A] = 1.0f;
        jb5Var.j(ts6VarA);
        return ts6VarA;
    }

    public final ts6 k(Object obj) {
        if (obj == null) {
            return null;
        }
        if (this.j + 1 >= this.f) {
            o();
        }
        if (!(obj instanceof sq0)) {
            return null;
        }
        sq0 sq0Var = (sq0) obj;
        ts6 ts6Var = sq0Var.i;
        if (ts6Var == null) {
            sq0Var.k();
            ts6Var = sq0Var.i;
        }
        int i = ts6Var.y;
        n21 n21Var = this.m;
        if (i != -1 && i <= this.c && ((ts6[]) n21Var.z)[i] != null) {
            return ts6Var;
        }
        if (i != -1) {
            ts6Var.c();
        }
        int i2 = this.c + 1;
        this.c = i2;
        this.j++;
        ts6Var.y = i2;
        ts6Var.I = 1;
        ((ts6[]) n21Var.z)[i2] = ts6Var;
        return ts6Var;
    }

    public final sk l() {
        Object obj;
        n21 n21Var = this.m;
        sw swVar = (sw) n21Var.x;
        int i = swVar.y;
        if (i > 0) {
            int i2 = i - 1;
            Object[] objArr = (Object[]) swVar.z;
            obj = objArr[i2];
            objArr[i2] = null;
            swVar.y = i2;
        } else {
            obj = null;
        }
        sk skVar = (sk) obj;
        if (skVar == null) {
            return new sk(n21Var);
        }
        skVar.a = null;
        skVar.d.b();
        skVar.b = 0.0f;
        skVar.e = false;
        return skVar;
    }

    public final ts6 m() {
        if (this.j + 1 >= this.f) {
            o();
        }
        ts6 ts6VarA = a(3);
        int i = this.c + 1;
        this.c = i;
        this.j++;
        ts6VarA.y = i;
        ((ts6[]) this.m.z)[i] = ts6VarA;
        return ts6VarA;
    }

    public final void o() {
        int i = this.e * 2;
        this.e = i;
        this.g = (sk[]) Arrays.copyOf(this.g, i);
        n21 n21Var = this.m;
        n21Var.z = (ts6[]) Arrays.copyOf((ts6[]) n21Var.z, this.e);
        int i2 = this.e;
        this.i = new boolean[i2];
        this.f = i2;
        this.l = i2;
    }

    public final void p() {
        jb5 jb5Var = this.d;
        if (jb5Var.e()) {
            i();
            return;
        }
        if (!this.h) {
            q(jb5Var);
            return;
        }
        for (int i = 0; i < this.k; i++) {
            if (!this.g[i].e) {
                q(jb5Var);
                return;
            }
        }
        i();
    }

    public final void q(jb5 jb5Var) {
        for (int i = 0; i < this.k; i++) {
            sk skVar = this.g[i];
            int i2 = 1;
            if (skVar.a.I != 1) {
                float f = 0.0f;
                if (skVar.b < 0.0f) {
                    boolean z = false;
                    int i3 = 0;
                    while (!z) {
                        i3 += i2;
                        float f2 = Float.MAX_VALUE;
                        int i4 = -1;
                        int i5 = -1;
                        int i6 = 0;
                        int i7 = 0;
                        while (i6 < this.k) {
                            sk skVar2 = this.g[i6];
                            if (skVar2.a.I != i2 && !skVar2.e && skVar2.b < f) {
                                int iD = skVar2.d.d();
                                int i8 = 0;
                                while (i8 < iD) {
                                    ts6 ts6VarE = skVar2.d.e(i8);
                                    float fC = skVar2.d.c(ts6VarE);
                                    if (fC > f) {
                                        for (int i9 = 0; i9 < 9; i9++) {
                                            float f3 = ts6VarE.D[i9] / fC;
                                            if ((f3 < f2 && i9 == i7) || i9 > i7) {
                                                i7 = i9;
                                                i5 = ts6VarE.y;
                                                i4 = i6;
                                                f2 = f3;
                                            }
                                        }
                                    }
                                    i8++;
                                    f = 0.0f;
                                }
                            }
                            i6++;
                            f = 0.0f;
                            i2 = 1;
                        }
                        if (i4 != -1) {
                            sk skVar3 = this.g[i4];
                            skVar3.a.z = -1;
                            skVar3.g(((ts6[]) this.m.z)[i5]);
                            ts6 ts6Var = skVar3.a;
                            ts6Var.z = i4;
                            ts6Var.e(this, skVar3);
                        } else {
                            z = true;
                        }
                        if (i3 > this.j / 2) {
                            z = true;
                        }
                        f = 0.0f;
                        i2 = 1;
                    }
                    break;
                }
            }
        }
        r(jb5Var);
        i();
    }

    public final void r(sk skVar) {
        boolean z;
        int i = 0;
        for (int i2 = 0; i2 < this.j; i2++) {
            this.i[i2] = false;
        }
        boolean z2 = false;
        int i3 = 0;
        while (!z2) {
            i3++;
            if (i3 >= this.j * 2) {
                return;
            }
            ts6 ts6Var = skVar.a;
            if (ts6Var != null) {
                this.i[ts6Var.y] = true;
            }
            ts6 ts6VarD = skVar.d(this.i);
            if (ts6VarD != null) {
                boolean[] zArr = this.i;
                int i4 = ts6VarD.y;
                if (zArr[i4]) {
                    return;
                } else {
                    zArr[i4] = true;
                }
            }
            if (ts6VarD != null) {
                float f = Float.MAX_VALUE;
                int i5 = i;
                int i6 = -1;
                while (i5 < this.k) {
                    sk skVar2 = this.g[i5];
                    if (skVar2.a.I != 1 && !skVar2.e) {
                        fk fkVar = skVar2.d;
                        int i7 = fkVar.d;
                        if (i7 == -1) {
                            z = false;
                            break;
                        }
                        int i8 = i;
                        while (true) {
                            if (i7 == -1 || i8 >= fkVar.b) {
                                z = false;
                                break;
                            } else if (((int[]) fkVar.i)[i7] == ts6VarD.y) {
                                z = true;
                                break;
                            } else {
                                i7 = ((int[]) fkVar.j)[i7];
                                i8++;
                            }
                        }
                        if (z) {
                            float fC = skVar2.d.c(ts6VarD);
                            if (fC < 0.0f) {
                                float f2 = (-skVar2.b) / fC;
                                if (f2 < f) {
                                    i6 = i5;
                                    f = f2;
                                }
                            }
                        }
                    }
                    i5++;
                    i = 0;
                }
                if (i6 > -1) {
                    sk skVar3 = this.g[i6];
                    skVar3.a.z = -1;
                    skVar3.g(ts6VarD);
                    ts6 ts6Var2 = skVar3.a;
                    ts6Var2.z = i6;
                    ts6Var2.e(this, skVar3);
                }
            } else {
                z2 = true;
            }
            i = 0;
        }
    }

    public final void s() {
        for (int i = 0; i < this.k; i++) {
            sk skVar = this.g[i];
            if (skVar != null) {
                ((sw) this.m.x).F(skVar);
            }
            this.g[i] = null;
        }
    }

    public final void t() {
        n21 n21Var;
        int i = 0;
        while (true) {
            n21Var = this.m;
            ts6[] ts6VarArr = (ts6[]) n21Var.z;
            if (i >= ts6VarArr.length) {
                break;
            }
            ts6 ts6Var = ts6VarArr[i];
            if (ts6Var != null) {
                ts6Var.c();
            }
            i++;
        }
        sw swVar = (sw) n21Var.y;
        ts6[] ts6VarArr2 = this.n;
        int length = this.o;
        swVar.getClass();
        if (length > ts6VarArr2.length) {
            length = ts6VarArr2.length;
        }
        for (int i2 = 0; i2 < length; i2++) {
            ts6 ts6Var2 = ts6VarArr2[i2];
            int i3 = swVar.y;
            Object[] objArr = (Object[]) swVar.z;
            if (i3 < objArr.length) {
                objArr[i3] = ts6Var2;
                swVar.y = i3 + 1;
            }
        }
        this.o = 0;
        Arrays.fill((ts6[]) n21Var.z, (Object) null);
        this.c = 0;
        jb5 jb5Var = this.d;
        jb5Var.h = 0;
        ((sk) jb5Var).b = 0.0f;
        this.j = 1;
        for (int i4 = 0; i4 < this.k; i4++) {
            sk skVar = this.g[i4];
        }
        s();
        this.k = 0;
        this.p = new sk(n21Var);
    }
}
