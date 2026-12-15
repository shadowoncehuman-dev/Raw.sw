package defpackage;

import android.content.Context;
import android.os.Build;
import android.util.Pair;
import android.view.accessibility.CaptioningManager;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class l64 {
    public final k64 a;
    public final Object b;
    public final tc6[] c;
    public boolean d;
    public boolean e;
    public boolean f;
    public m64 g;
    public boolean h;
    public final boolean[] i;
    public final py[] j;
    public final cc1 k;
    public final q94 l;
    public l64 m;
    public nd7 n;
    public wd7 o;
    public long p;

    public l64(py[] pyVarArr, long j, cc1 cc1Var, r9 r9Var, q94 q94Var, m64 m64Var, wd7 wd7Var) {
        this.j = pyVarArr;
        this.p = j;
        this.k = cc1Var;
        this.l = q94Var;
        z84 z84Var = m64Var.a;
        this.b = z84Var.a;
        this.g = m64Var;
        this.n = nd7.d;
        this.o = wd7Var;
        this.c = new tc6[pyVarArr.length];
        this.i = new boolean[pyVarArr.length];
        long j2 = m64Var.b;
        long j3 = m64Var.d;
        boolean z = m64Var.f;
        q94Var.getClass();
        Object obj = z84Var.a;
        int i = r75.n;
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        z84 z84VarA = z84Var.a(pair.second);
        p94 p94Var = (p94) ((HashMap) q94Var.e).get(obj2);
        p94Var.getClass();
        ((HashSet) q94Var.h).add(p94Var);
        o94 o94Var = (o94) ((HashMap) q94Var.f).get(p94Var);
        if (o94Var != null) {
            ((xx) o94Var.a).o(o94Var.b);
        }
        p94Var.c.add(z84VarA);
        k64 k64VarH = p94Var.a.H(z84VarA, r9Var, j2);
        ((IdentityHashMap) q94Var.d).put(k64VarH, p94Var);
        q94Var.d();
        this.a = j3 != -9223372036854775807L ? new pj0(k64VarH, !z, 0L, j3) : k64VarH;
    }

    public final long a(wd7 wd7Var, long j, boolean z, boolean[] zArr) {
        py[] pyVarArr;
        tc6[] tc6VarArr;
        int i = 0;
        while (true) {
            boolean z2 = true;
            if (i >= wd7Var.y) {
                break;
            }
            if (z || !wd7Var.t(this.o, i)) {
                z2 = false;
            }
            this.i[i] = z2;
            i++;
        }
        int i2 = 0;
        while (true) {
            pyVarArr = this.j;
            int length = pyVarArr.length;
            tc6VarArr = this.c;
            if (i2 >= length) {
                break;
            }
            if (pyVarArr[i2].y == -2) {
                tc6VarArr[i2] = null;
            }
            i2++;
        }
        b();
        this.o = wd7Var;
        c();
        long jF = this.a.f((jy1[]) wd7Var.A, this.i, this.c, zArr, j);
        for (int i3 = 0; i3 < pyVarArr.length; i3++) {
            if (pyVarArr[i3].y == -2 && this.o.u(i3)) {
                tc6VarArr[i3] = new gr1();
            }
        }
        this.f = false;
        for (int i4 = 0; i4 < tc6VarArr.length; i4++) {
            if (tc6VarArr[i4] != null) {
                t78.s(wd7Var.u(i4));
                if (pyVarArr[i4].y != -2) {
                    this.f = true;
                }
            } else {
                t78.s(((jy1[]) wd7Var.A)[i4] == null);
            }
        }
        return jF;
    }

    public final void b() {
        if (this.m != null) {
            return;
        }
        int i = 0;
        while (true) {
            wd7 wd7Var = this.o;
            if (i >= wd7Var.y) {
                return;
            }
            boolean zU = wd7Var.u(i);
            jy1 jy1Var = ((jy1[]) this.o.A)[i];
            if (zU && jy1Var != null) {
                jy1Var.disable();
            }
            i++;
        }
    }

    public final void c() {
        if (this.m != null) {
            return;
        }
        int i = 0;
        while (true) {
            wd7 wd7Var = this.o;
            if (i >= wd7Var.y) {
                return;
            }
            boolean zU = wd7Var.u(i);
            jy1 jy1Var = ((jy1[]) this.o.A)[i];
            if (zU && jy1Var != null) {
                jy1Var.enable();
            }
            i++;
        }
    }

    public final long d() {
        if (!this.e) {
            return this.g.b;
        }
        long jS = this.f ? this.a.s() : Long.MIN_VALUE;
        return jS == Long.MIN_VALUE ? this.g.e : jS;
    }

    public final long e() {
        return this.g.b + this.p;
    }

    public final void f(float f, kb7 kb7Var, boolean z) {
        this.e = true;
        this.n = this.a.q();
        wd7 wd7VarJ = j(f, kb7Var, z);
        m64 m64Var = this.g;
        long jMax = m64Var.b;
        long j = m64Var.e;
        if (j != -9223372036854775807L && jMax >= j) {
            jMax = Math.max(0L, j - 1);
        }
        long jA = a(wd7VarJ, jMax, false, new boolean[this.j.length]);
        long j2 = this.p;
        m64 m64Var2 = this.g;
        this.p = (m64Var2.b - jA) + j2;
        this.g = m64Var2.b(jA);
    }

    public final boolean g() {
        if (this.e) {
            return !this.f || this.a.s() == Long.MIN_VALUE;
        }
        return false;
    }

    public final boolean h() {
        if (this.e) {
            return g() || d() - this.g.b >= -9223372036854775807L;
        }
        return false;
    }

    public final void i() {
        b();
        k64 k64Var = this.a;
        try {
            boolean z = k64Var instanceof pj0;
            q94 q94Var = this.l;
            if (z) {
                q94Var.h(((pj0) k64Var).x);
            } else {
                q94Var.h(k64Var);
            }
        } catch (RuntimeException e) {
            q40.m("MediaPeriodHolder", "Period release failed.", e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final wd7 j(float f, kb7 kb7Var, boolean z) {
        wb1 wb1Var;
        boolean z2;
        String str;
        int i;
        Pair pairI;
        String languageTag;
        Pair pairI2;
        CaptioningManager captioningManager;
        Locale locale;
        g06 g06VarG;
        boolean z3;
        g06 g06VarO;
        int[] iArr;
        long[][] jArr;
        Object obj;
        int i2;
        td7 td7Var;
        int[] iArr2;
        iy1 iy1Var;
        md7 md7Var;
        int[] iArr3;
        Context context;
        int[] iArr4;
        cc1 cc1Var = this.k;
        py[] pyVarArr = this.j;
        nd7 nd7Var = this.n;
        cc1Var.getClass();
        int i3 = 1;
        int[] iArr5 = new int[pyVarArr.length + 1];
        int length = pyVarArr.length + 1;
        md7[][] md7VarArr = new md7[length][];
        int[][][] iArr6 = new int[pyVarArr.length + 1][][];
        for (int i4 = 0; i4 < length; i4++) {
            int i5 = nd7Var.a;
            md7VarArr[i4] = new md7[i5];
            iArr6[i4] = new int[i5][];
        }
        int length2 = pyVarArr.length;
        int[] iArr7 = new int[length2];
        for (int i6 = 0; i6 < length2; i6++) {
            iArr7[i6] = pyVarArr[i6].E();
        }
        int i7 = 0;
        while (i7 < nd7Var.a) {
            md7 md7VarA = nd7Var.a(i7);
            int i8 = md7VarA.c == 5 ? i3 : 0;
            int length3 = pyVarArr.length;
            int i9 = i3;
            int i10 = 0;
            int i11 = 0;
            while (i11 < pyVarArr.length) {
                py pyVar = pyVarArr[i11];
                nd7 nd7Var2 = nd7Var;
                int[] iArr8 = iArr5;
                int i12 = i3;
                int iMax = 0;
                for (int i13 = 0; i13 < md7VarA.a; i13++) {
                    iMax = Math.max(iMax, pyVar.D(md7VarA.d[i13]) & 7);
                }
                int i14 = iArr8[i11] == 0 ? i12 : 0;
                if (iMax > i10 || (iMax == i10 && i8 != 0 && i9 == 0 && i14 != 0)) {
                    i10 = iMax;
                    i9 = i14;
                    length3 = i11;
                }
                i11++;
                i3 = i12;
                nd7Var = nd7Var2;
                iArr5 = iArr8;
            }
            nd7 nd7Var3 = nd7Var;
            int[] iArr9 = iArr5;
            int i15 = i3;
            if (length3 == pyVarArr.length) {
                iArr4 = new int[md7VarA.a];
            } else {
                py pyVar2 = pyVarArr[length3];
                int[] iArr10 = new int[md7VarA.a];
                for (int i16 = 0; i16 < md7VarA.a; i16++) {
                    iArr10[i16] = pyVar2.D(md7VarA.d[i16]);
                }
                iArr4 = iArr10;
            }
            int i17 = iArr9[length3];
            md7VarArr[length3][i17] = md7VarA;
            iArr6[length3][i17] = iArr4;
            iArr9[length3] = i17 + 1;
            i7++;
            i3 = i15;
            nd7Var = nd7Var3;
            iArr5 = iArr9;
        }
        int[] iArr11 = iArr5;
        int i18 = i3;
        int i19 = 0;
        nd7[] nd7VarArr = new nd7[pyVarArr.length];
        String[] strArr = new String[pyVarArr.length];
        int[] iArr12 = new int[pyVarArr.length];
        for (int i20 = 0; i20 < pyVarArr.length; i20++) {
            int i21 = iArr11[i20];
            nd7VarArr[i20] = new nd7((md7[]) sq7.Q(i21, md7VarArr[i20]));
            iArr6[i20] = (int[][]) sq7.Q(i21, iArr6[i20]);
            strArr[i20] = pyVarArr[i20].k();
            iArr12[i20] = pyVarArr[i20].y;
        }
        s14 s14Var = new s14(iArr12, nd7VarArr, iArr7, iArr6, new nd7((md7[]) sq7.Q(iArr11[pyVarArr.length], md7VarArr[pyVarArr.length])));
        synchronized (cc1Var.c) {
            cc1Var.g = Thread.currentThread();
            wb1Var = cc1Var.f;
        }
        if (cc1Var.j == null && (context = cc1Var.d) != null) {
            cc1Var.j = Boolean.valueOf(sq7.M(context));
        }
        if (wb1Var.A0 && Build.VERSION.SDK_INT >= 32 && cc1Var.h == null) {
            cc1Var.h = new cj2(cc1Var.d, cc1Var, cc1Var.j);
        }
        int i22 = s14Var.a;
        Context context2 = cc1Var.d;
        iy1[] iy1VarArr = new iy1[i22];
        int i23 = 0;
        while (true) {
            if (i23 >= s14Var.a) {
                z2 = 0;
                break;
            }
            if (2 == iArr12[i23] && nd7VarArr[i23].a > 0) {
                z2 = i18;
                break;
            }
            i23++;
        }
        Pair pairI3 = cc1.i(i18, s14Var, iArr6, new qb1(cc1Var, wb1Var, z2, iArr7), new uy(6));
        if (pairI3 != null) {
            iy1VarArr[((Integer) pairI3.second).intValue()] = (iy1) pairI3.first;
        }
        if (pairI3 == null) {
            str = null;
        } else {
            iy1 iy1Var2 = (iy1) pairI3.first;
            str = iy1Var2.a.d[iy1Var2.b[0]].d;
        }
        td7 td7Var2 = ((vd7) wb1Var).w;
        Object obj2 = null;
        if (td7Var2.a == 2) {
            i = 2;
            pairI = null;
        } else {
            i = 2;
            pairI = cc1.i(2, s14Var, iArr6, new pb1(wb1Var, iArr7, (!((vd7) wb1Var).k || context2 == null) ? null : sq7.w(context2), str), new uy(5));
        }
        int i24 = 4;
        Pair pairI4 = ((((vd7) wb1Var).E || pairI == null) && td7Var2.a != i) ? cc1.i(4, s14Var, iArr6, new js(11, wb1Var), new uy(4)) : null;
        if (pairI4 != null) {
            iy1VarArr[((Integer) pairI4.second).intValue()] = (iy1) pairI4.first;
        } else if (pairI != null) {
            iy1VarArr[((Integer) pairI.second).intValue()] = (iy1) pairI.first;
        }
        int i25 = 3;
        if (td7Var2.a == 2) {
            pairI2 = null;
        } else {
            if (!((vd7) wb1Var).B || context2 == null || (captioningManager = (CaptioningManager) context2.getSystemService("captioning")) == null || !captioningManager.isEnabled() || (locale = captioningManager.getLocale()) == null) {
                languageTag = null;
            } else {
                String str2 = sq7.a;
                languageTag = locale.toLanguageTag();
            }
            pairI2 = cc1.i(3, s14Var, iArr6, new fm(2, wb1Var, languageTag, str), new uy(7));
        }
        if (pairI2 != null) {
            iy1VarArr[((Integer) pairI2.second).intValue()] = (iy1) pairI2.first;
        }
        int i26 = 0;
        while (i26 < i22) {
            int i27 = iArr12[i26];
            if (i27 == 2 || i27 == 1 || i27 == i25 || i27 == i24) {
                i2 = i26;
                td7Var = td7Var2;
                iArr2 = iArr12;
            } else {
                nd7 nd7Var4 = nd7VarArr[i26];
                int[][] iArr13 = iArr6[i26];
                if (td7Var2.a == 2) {
                    i2 = i26;
                    td7Var = td7Var2;
                    iArr2 = iArr12;
                } else {
                    i2 = i26;
                    md7 md7Var2 = null;
                    ub1 ub1Var = null;
                    int i28 = 0;
                    int i29 = 0;
                    while (i28 < nd7Var4.a) {
                        md7 md7VarA2 = nd7Var4.a(i28);
                        int[] iArr14 = iArr13[i28];
                        int[][] iArr15 = iArr13;
                        td7 td7Var3 = td7Var2;
                        ub1 ub1Var2 = ub1Var;
                        nd7 nd7Var5 = nd7Var4;
                        int i30 = 0;
                        while (i30 < md7VarA2.a) {
                            int i31 = i30;
                            if (py.n(iArr14[i30], wb1Var.B0)) {
                                md7Var = md7VarA2;
                                ub1 ub1Var3 = new ub1(md7VarA2.d[i31], iArr14[i31]);
                                if (ub1Var2 != null) {
                                    iArr3 = iArr12;
                                    if (ym0.a.c(ub1Var3.y, ub1Var2.y).c(ub1Var3.x, ub1Var2.x).e() > 0) {
                                    }
                                } else {
                                    iArr3 = iArr12;
                                }
                                ub1Var2 = ub1Var3;
                                i29 = i31;
                                md7Var2 = md7Var;
                            } else {
                                md7Var = md7VarA2;
                                iArr3 = iArr12;
                            }
                            i30 = i31 + 1;
                            md7VarA2 = md7Var;
                            iArr12 = iArr3;
                        }
                        i28++;
                        nd7Var4 = nd7Var5;
                        td7Var2 = td7Var3;
                        ub1Var = ub1Var2;
                        iArr13 = iArr15;
                    }
                    td7Var = td7Var2;
                    iArr2 = iArr12;
                    if (md7Var2 != null) {
                        iy1Var = new iy1(md7Var2, i29);
                    }
                    iy1VarArr[i2] = iy1Var;
                }
                iy1Var = null;
                iy1VarArr[i2] = iy1Var;
            }
            i26 = i2 + 1;
            td7Var2 = td7Var;
            iArr12 = iArr2;
            i25 = 3;
            i24 = 4;
        }
        int i32 = s14Var.a;
        nd7[] nd7VarArr2 = s14Var.c;
        HashMap map = new HashMap();
        for (int i33 = 0; i33 < i32; i33++) {
            cc1.b(nd7VarArr2[i33], wb1Var, map);
        }
        cc1.b(s14Var.f, wb1Var, map);
        for (int i34 = 0; i34 < i32; i34++) {
            rd7 rd7Var = (rd7) map.get(Integer.valueOf(s14Var.b[i34]));
            if (rd7Var != null) {
                md7 md7Var3 = rd7Var.a;
                e33 e33Var = rd7Var.b;
                iy1VarArr[i34] = (e33Var.isEmpty() || nd7VarArr2[i34].b(md7Var3) == -1) ? null : new iy1(md7Var3, ml6.P(e33Var));
            }
        }
        int i35 = s14Var.a;
        for (int i36 = 0; i36 < i35; i36++) {
            nd7 nd7Var6 = s14Var.c[i36];
            Map map2 = (Map) wb1Var.D0.get(i36);
            if (map2 != null && map2.containsKey(nd7Var6)) {
                Map map3 = (Map) wb1Var.D0.get(i36);
                if (map3 != null && map3.get(nd7Var6) != null) {
                    q80.b();
                    return null;
                }
                iy1VarArr[i36] = null;
            }
        }
        for (int i37 = 0; i37 < i22; i37++) {
            int i38 = s14Var.b[i37];
            if (wb1Var.E0.get(i37) || ((vd7) wb1Var).I.contains(Integer.valueOf(i38))) {
                iy1VarArr[i37] = null;
            }
        }
        vo4 vo4Var = cc1Var.e;
        h71 h71Var = cc1Var.b;
        h71Var.getClass();
        vo4Var.getClass();
        ArrayList arrayList = new ArrayList();
        int i39 = 0;
        while (i39 < iy1VarArr.length) {
            iy1 iy1Var3 = iy1VarArr[i39];
            if (iy1Var3 == null || iy1Var3.b.length <= 1) {
                obj = obj2;
                arrayList.add(obj);
            } else {
                b33 b33VarJ = e33.j();
                b33VarJ.c(new l8(0L, 0L));
                arrayList.add(b33VarJ);
                obj = obj2;
            }
            i39++;
            obj2 = obj;
        }
        int length4 = iy1VarArr.length;
        long[][] jArr2 = new long[length4][];
        int i40 = 0;
        while (i40 < iy1VarArr.length) {
            iy1 iy1Var4 = iy1VarArr[i40];
            if (iy1Var4 == null) {
                jArr2[i40] = new long[i19];
            } else {
                int[] iArr16 = iy1Var4.b;
                jArr2[i40] = new long[iArr16.length];
                int i41 = 0;
                while (i41 < iArr16.length) {
                    int i42 = i41;
                    long j = iy1Var4.a.d[iArr16[i41]].j;
                    long[] jArr3 = jArr2[i40];
                    if (j == -1) {
                        j = 0;
                    }
                    jArr3[i42] = j;
                    i41 = i42 + 1;
                }
                Arrays.sort(jArr2[i40]);
            }
            i40++;
            i19 = 0;
        }
        int[] iArr17 = new int[length4];
        long[] jArr4 = new long[length4];
        for (int i43 = 0; i43 < length4; i43++) {
            long[] jArr5 = jArr2[i43];
            jArr4[i43] = jArr5.length == 0 ? 0L : jArr5[0];
        }
        m8.t(arrayList, jArr4);
        ek8.f(2, "expectedValuesPerKey");
        TreeMap treeMap = new TreeMap(hl4.y);
        th4 th4Var = new th4();
        uh4 uh4Var = new uh4(treeMap);
        uh4Var.D = th4Var;
        int i44 = 0;
        loop19: while (true) {
            if (i44 >= length4) {
                int[] iArr18 = iArr17;
                long[][] jArr6 = jArr2;
                Collection u3Var = ((v3) uh4Var).z;
                if (u3Var == null) {
                    u3Var = new u3(1, uh4Var);
                    ((v3) uh4Var).z = u3Var;
                }
                e33 e33VarK = e33.k(u3Var);
                for (int i45 = 0; i45 < e33VarK.size(); i45++) {
                    int iIntValue = ((Integer) e33VarK.get(i45)).intValue();
                    int i46 = iArr18[iIntValue] + 1;
                    iArr18[iIntValue] = i46;
                    jArr4[iIntValue] = jArr6[iIntValue][i46];
                    m8.t(arrayList, jArr4);
                }
                for (int i47 = 0; i47 < iy1VarArr.length; i47++) {
                    if (arrayList.get(i47) != null) {
                        jArr4[i47] = jArr4[i47] * 2;
                    }
                }
                m8.t(arrayList, jArr4);
                b33 b33VarJ2 = e33.j();
                for (int i48 = 0; i48 < arrayList.size(); i48++) {
                    b33 b33Var = (b33) arrayList.get(i48);
                    b33VarJ2.c(b33Var == null ? g06.B : b33Var.g());
                }
                g06VarG = b33VarJ2.g();
                break;
            }
            long[] jArr7 = jArr2[i44];
            int i49 = length4;
            if (jArr7.length <= 1) {
                iArr = iArr17;
                jArr = jArr2;
            } else {
                int length5 = jArr7.length;
                double[] dArr = new double[length5];
                int i50 = 0;
                while (true) {
                    long[] jArr8 = jArr2[i44];
                    iArr = iArr17;
                    double dLog = 0.0d;
                    if (i50 >= jArr8.length) {
                        break;
                    }
                    long[][] jArr9 = jArr2;
                    long j2 = jArr8[i50];
                    if (j2 != -1) {
                        dLog = Math.log(j2);
                    }
                    dArr[i50] = dLog;
                    i50++;
                    iArr17 = iArr;
                    jArr2 = jArr9;
                }
                jArr = jArr2;
                int i51 = length5 - 1;
                double d = dArr[i51] - dArr[0];
                int i52 = 0;
                while (i52 < i51) {
                    double d2 = dArr[i52];
                    i52++;
                    int i53 = i51;
                    Double dValueOf = Double.valueOf(d == 0.0d ? 1.0d : (((d2 + dArr[i52]) * 0.5d) - dArr[0]) / d);
                    double d3 = d;
                    Integer numValueOf = Integer.valueOf(i44);
                    Map map4 = uh4Var.B;
                    int i54 = i44;
                    Collection collection = (Collection) map4.get(dValueOf);
                    if (collection == null) {
                        Collection collectionG = uh4Var.g();
                        if (!collectionG.add(numValueOf)) {
                            p70.g("New Collection violated the Collection spec");
                            g06VarG = null;
                            break loop19;
                        }
                        uh4Var.C++;
                        map4.put(dValueOf, collectionG);
                    } else if (collection.add(numValueOf)) {
                        uh4Var.C++;
                    }
                    i51 = i53;
                    d = d3;
                    i44 = i54;
                }
            }
            i44++;
            length4 = i49;
            iArr17 = iArr;
            jArr2 = jArr;
        }
        jy1[] jy1VarArr = new jy1[iy1VarArr.length];
        for (int i55 = 0; i55 < iy1VarArr.length; i55++) {
            iy1 iy1Var5 = iy1VarArr[i55];
            if (iy1Var5 != null) {
                int[] iArr19 = iy1Var5.b;
                if (iArr19.length != 0) {
                    int length6 = iArr19.length;
                    md7 md7Var4 = iy1Var5.a;
                    jy1VarArr[i55] = length6 == 1 ? new ga2(md7Var4, new int[]{iArr19[0]}) : new m8(md7Var4, iArr19, h71Var, (e33) g06VarG.get(i55));
                }
            }
        }
        q16[] q16VarArr = new q16[i22];
        for (int i56 = 0; i56 < i22; i56++) {
            q16VarArr[i56] = (wb1Var.E0.get(i56) || ((vd7) wb1Var).I.contains(Integer.valueOf(s14Var.b[i56])) || (s14Var.b[i56] != -2 && jy1VarArr[i56] == null)) ? null : q16.c;
        }
        if (((vd7) wb1Var).w.a != 0) {
            int i57 = 0;
            int i58 = -1;
            int i59 = 0;
            while (true) {
                if (i59 >= s14Var.a) {
                    if (i57 != 1) {
                        break;
                    }
                    int i60 = ((vd7) wb1Var).w.b ? 1 : 2;
                    q16 q16Var = q16VarArr[i58];
                    q16VarArr[i58] = new q16(i60, q16Var != null && q16Var.b);
                    break;
                }
                int i61 = s14Var.b[i59];
                jy1 jy1Var = jy1VarArr[i59];
                if (i61 != 1 && jy1Var != null) {
                    break;
                }
                if (i61 == 1 && jy1Var != null && jy1Var.length() == 1) {
                    if (cc1.h(wb1Var, iArr6[i59][s14Var.c[i59].b(jy1Var.c())][jy1Var.i(0)], jy1Var.l())) {
                        i57++;
                        i58 = i59;
                    }
                }
                i59++;
            }
        }
        Pair pairCreate = Pair.create(q16VarArr, jy1VarArr);
        jy1[] jy1VarArr2 = (jy1[]) pairCreate.second;
        List[] listArr = new List[jy1VarArr2.length];
        for (int i62 = 0; i62 < jy1VarArr2.length; i62++) {
            jy1 jy1Var2 = jy1VarArr2[i62];
            if (jy1Var2 != null) {
                g06VarO = e33.o(jy1Var2);
            } else {
                c33 c33Var = e33.y;
                g06VarO = g06.B;
            }
            listArr[i62] = g06VarO;
        }
        b33 b33Var2 = new b33(4);
        int i63 = 0;
        while (true) {
            int i64 = s14Var.a;
            nd7[] nd7VarArr3 = s14Var.c;
            if (i63 >= i64) {
                break;
            }
            nd7 nd7Var7 = nd7VarArr3[i63];
            List list = listArr[i63];
            int i65 = 0;
            while (i65 < nd7Var7.a) {
                md7 md7VarA3 = nd7Var7.a(i65);
                int i66 = nd7VarArr3[i63].a(i65).a;
                int[] iArr20 = new int[i66];
                int i67 = 0;
                int i68 = 0;
                while (i67 < i66) {
                    List[] listArr2 = listArr;
                    if ((s14Var.e[i63][i65][i67] & 7) == 4) {
                        iArr20[i68] = i67;
                        i68++;
                    }
                    i67++;
                    listArr = listArr2;
                }
                List[] listArr3 = listArr;
                int[] iArrCopyOf = Arrays.copyOf(iArr20, i68);
                nd7 nd7Var8 = nd7Var7;
                int iMin = 16;
                String str3 = null;
                int i69 = 0;
                boolean z4 = false;
                int i70 = 0;
                while (i69 < iArrCopyOf.length) {
                    String str4 = nd7VarArr3[i63].a(i65).d[iArrCopyOf[i69]].n;
                    int i71 = i70 + 1;
                    if (i70 == 0) {
                        str3 = str4;
                    } else {
                        z4 = (!Objects.equals(str3, str4)) | z4;
                    }
                    iMin = Math.min(iMin, s14Var.e[i63][i65][i69] & 24);
                    i69++;
                    i70 = i71;
                }
                if (z4) {
                    iMin = Math.min(iMin, s14Var.d[i63]);
                }
                boolean z5 = iMin != 0;
                int i72 = md7VarA3.a;
                int[] iArr21 = new int[i72];
                boolean[] zArr = new boolean[i72];
                for (int i73 = 0; i73 < md7VarA3.a; i73++) {
                    iArr21[i73] = s14Var.e[i63][i65][i73] & 7;
                    int i74 = 0;
                    while (true) {
                        if (i74 >= list.size()) {
                            z3 = false;
                            break;
                        }
                        jy1 jy1Var3 = (jy1) list.get(i74);
                        if (jy1Var3.c().equals(md7VarA3) && jy1Var3.s(i73) != -1) {
                            z3 = true;
                            break;
                        }
                        i74++;
                    }
                    zArr[i73] = z3;
                }
                b33Var2.c(new yd7(md7VarA3, z5, iArr21, zArr));
                i65++;
                nd7Var7 = nd7Var8;
                listArr = listArr3;
            }
            i63++;
        }
        nd7 nd7Var9 = s14Var.f;
        for (int i75 = 0; i75 < nd7Var9.a; i75++) {
            md7 md7VarA4 = nd7Var9.a(i75);
            int[] iArr22 = new int[md7VarA4.a];
            Arrays.fill(iArr22, 0);
            b33Var2.c(new yd7(md7VarA4, false, iArr22, new boolean[md7VarA4.a]));
        }
        wd7 wd7Var = new wd7((q16[]) pairCreate.first, (jy1[]) pairCreate.second, new zd7(b33Var2.g()), s14Var);
        for (int i76 = 0; i76 < wd7Var.y; i76++) {
            boolean zU = wd7Var.u(i76);
            jy1[] jy1VarArr3 = (jy1[]) wd7Var.A;
            if (zU) {
                t78.s(jy1VarArr3[i76] != null || this.j[i76].y == -2);
            } else {
                t78.s(jy1VarArr3[i76] == null);
            }
        }
        for (jy1 jy1Var4 : (jy1[]) wd7Var.A) {
            if (jy1Var4 != null) {
                jy1Var4.o(f);
                jy1Var4.g(z);
            }
        }
        return wd7Var;
    }

    public final void k() {
        k64 k64Var = this.a;
        if (k64Var instanceof pj0) {
            long j = this.g.d;
            if (j == -9223372036854775807L) {
                j = Long.MIN_VALUE;
            }
            pj0 pj0Var = (pj0) k64Var;
            pj0Var.C = 0L;
            pj0Var.D = j;
        }
    }
}
