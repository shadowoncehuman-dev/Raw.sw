package defpackage;

import android.util.Pair;
import android.util.SparseArray;
import io.sentry.a2;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class t11 implements k64, fj6 {
    public static final Pattern W = Pattern.compile("CC([1-4])=(.+)");
    public static final Pattern X = Pattern.compile("([1-4])=lang:(\\w+)(,.+)?");
    public final an1 A;
    public final wo4 B;
    public final fk6 C;
    public final long D;
    public final su3 E;
    public final r9 F;
    public final nd7 G;
    public final s11[] H;
    public final o71 I;
    public final m65 J;
    public final qi2 L;
    public final wm1 M;
    public j64 N;
    public po0 Q;
    public o11 R;
    public int S;
    public List T;
    public long V;
    public final int x;
    public final qi2 y;
    public final h71 z;
    public boolean U = true;
    public sg0[] O = new sg0[0];
    public kv1[] P = new kv1[0];
    public final IdentityHashMap K = new IdentityHashMap();

    public t11(int i, o11 o11Var, fk6 fk6Var, int i2, qi2 qi2Var, h71 h71Var, an1 an1Var, wm1 wm1Var, wo4 wo4Var, qi2 qi2Var2, long j, su3 su3Var, r9 r9Var, o71 o71Var, jm4 jm4Var, g75 g75Var) {
        int i3;
        int i4;
        int[][] iArr;
        boolean[] zArr;
        ue2[][] ue2VarArr;
        ue2[] ue2VarArrM;
        je1 je1VarE;
        Integer num;
        this.x = i;
        this.R = o11Var;
        this.C = fk6Var;
        this.S = i2;
        this.y = qi2Var;
        this.z = h71Var;
        this.A = an1Var;
        this.M = wm1Var;
        this.B = wo4Var;
        this.L = qi2Var2;
        this.D = j;
        this.E = su3Var;
        this.F = r9Var;
        this.I = o71Var;
        boolean z = true;
        this.J = new m65(o11Var, jm4Var, r9Var);
        int i5 = 0;
        o71Var.getClass();
        c33 c33Var = e33.y;
        g06 g06Var = g06.B;
        this.Q = new po0(g06Var, g06Var);
        m25 m25VarB = o11Var.b(i2);
        List list = m25VarB.d;
        this.T = list;
        List list2 = m25VarB.c;
        int size = list2.size();
        HashMap map = new HashMap(lq7.d(size));
        ArrayList arrayList = new ArrayList(size);
        SparseArray sparseArray = new SparseArray(size);
        for (int i6 = 0; i6 < size; i6++) {
            map.put(Long.valueOf(((i8) list2.get(i6)).a), Integer.valueOf(i6));
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Integer.valueOf(i6));
            arrayList.add(arrayList2);
            sparseArray.put(i6, arrayList2);
        }
        int i7 = 0;
        while (i7 < size) {
            i8 i8Var = (i8) list2.get(i7);
            List list3 = i8Var.e;
            List list4 = i8Var.f;
            boolean z2 = z;
            je1 je1VarE2 = e("http://dashif.org/guidelines/trickmode", list3);
            je1VarE2 = je1VarE2 == null ? e("http://dashif.org/guidelines/trickmode", list4) : je1VarE2;
            int iIntValue = (je1VarE2 == null || (num = (Integer) map.get(Long.valueOf(Long.parseLong(je1VarE2.b)))) == null || !a(i8Var, (i8) list2.get(num.intValue()))) ? i7 : num.intValue();
            if (iIntValue == i7 && (je1VarE = e("urn:mpeg:dash:adaptation-set-switching:2016", list4)) != null) {
                String str = je1VarE.b;
                String str2 = sq7.a;
                String[] strArrSplit = str.split(",", -1);
                int length = strArrSplit.length;
                for (int i8 = i5; i8 < length; i8++) {
                    Integer num2 = (Integer) map.get(Long.valueOf(Long.parseLong(strArrSplit[i8])));
                    if (num2 != null && a(i8Var, (i8) list2.get(num2.intValue()))) {
                        iIntValue = Math.min(iIntValue, num2.intValue());
                    }
                }
            }
            if (iIntValue != i7) {
                List list5 = (List) sparseArray.get(i7);
                List list6 = (List) sparseArray.get(iIntValue);
                list6.addAll(list5);
                sparseArray.put(i7, list6);
                arrayList.remove(list5);
            }
            i7++;
            z = z2;
            i5 = 0;
        }
        boolean z3 = z;
        int size2 = arrayList.size();
        int[][] iArr2 = new int[size2][];
        for (int i9 = 0; i9 < size2; i9++) {
            int[] iArrP = ml6.P((Collection) arrayList.get(i9));
            iArr2[i9] = iArrP;
            Arrays.sort(iArrP);
        }
        boolean[] zArr2 = new boolean[size2];
        ue2[][] ue2VarArr2 = new ue2[size2][];
        int i10 = 0;
        int i11 = 0;
        while (i10 < size2) {
            int[] iArr3 = iArr2[i10];
            int length2 = iArr3.length;
            int i12 = 0;
            while (true) {
                if (i12 >= length2) {
                    iArr = iArr2;
                    break;
                }
                List list7 = ((i8) list2.get(iArr3[i12])).c;
                iArr = iArr2;
                for (int i13 = 0; i13 < list7.size(); i13++) {
                    if (!((g26) list7.get(i13)).A.isEmpty()) {
                        zArr2[i10] = z3;
                        i11++;
                        break;
                    }
                }
                i12++;
                iArr2 = iArr;
            }
            int[] iArr4 = iArr[i10];
            int length3 = iArr4.length;
            int i14 = 0;
            while (true) {
                if (i14 >= length3) {
                    zArr = zArr2;
                    ue2VarArr = ue2VarArr2;
                    ue2VarArrM = new ue2[0];
                    break;
                }
                int i15 = iArr4[i14];
                i8 i8Var2 = (i8) list2.get(i15);
                List list8 = ((i8) list2.get(i15)).d;
                int[] iArr5 = iArr4;
                int i16 = 0;
                while (i16 < list8.size()) {
                    je1 je1Var = (je1) list8.get(i16);
                    zArr = zArr2;
                    ue2VarArr = ue2VarArr2;
                    if ("urn:scte:dash:cc:cea-608:2015".equals(je1Var.a)) {
                        te2 te2Var = new te2();
                        te2Var.m = je4.p("application/cea-608");
                        te2Var.a = pa3.m(new StringBuilder(), i8Var2.a, ":cea608");
                        ue2VarArrM = m(je1Var, W, new ue2(te2Var));
                        break;
                    }
                    if ("urn:scte:dash:cc:cea-708:2015".equals(je1Var.a)) {
                        te2 te2Var2 = new te2();
                        te2Var2.m = je4.p("application/cea-708");
                        te2Var2.a = pa3.m(new StringBuilder(), i8Var2.a, ":cea708");
                        ue2VarArrM = m(je1Var, X, new ue2(te2Var2));
                        break;
                    }
                    i16++;
                    ue2VarArr2 = ue2VarArr;
                    zArr2 = zArr;
                }
                i14++;
                iArr4 = iArr5;
            }
            ue2VarArr[i10] = ue2VarArrM;
            if (ue2VarArrM.length != 0) {
                i11++;
            }
            i10++;
            ue2VarArr2 = ue2VarArr;
            iArr2 = iArr;
            zArr2 = zArr;
        }
        int[][] iArr6 = iArr2;
        boolean[] zArr3 = zArr2;
        ue2[][] ue2VarArr3 = ue2VarArr2;
        int size3 = list.size() + i11 + size2;
        md7[] md7VarArr = new md7[size3];
        s11[] s11VarArr = new s11[size3];
        int i17 = 0;
        int i18 = 0;
        while (i17 < size2) {
            int[] iArr7 = iArr6[i17];
            ArrayList arrayList3 = new ArrayList();
            for (int i19 : iArr7) {
                arrayList3.addAll(((i8) list2.get(i19)).c);
            }
            int size4 = arrayList3.size();
            ue2[] ue2VarArr4 = new ue2[size4];
            int i20 = 0;
            while (i20 < size4) {
                int i21 = size2;
                ue2 ue2Var = ((g26) arrayList3.get(i20)).x;
                int i22 = i18;
                te2 te2VarA = ue2Var.a();
                te2VarA.N = an1Var.f(ue2Var);
                ue2VarArr4[i20] = new ue2(te2VarA);
                i20++;
                size2 = i21;
                i18 = i22;
            }
            int i23 = size2;
            int i24 = i18;
            i8 i8Var3 = (i8) list2.get(iArr7[0]);
            long j2 = i8Var3.a;
            String string = j2 != -1 ? Long.toString(j2) : pa3.g(i17, "unset:");
            int i25 = i24 + 1;
            if (zArr3[i17]) {
                i3 = i24 + 2;
            } else {
                i3 = i25;
                i25 = -1;
            }
            if (ue2VarArr3[i17].length != 0) {
                i4 = i3 + 1;
            } else {
                i4 = i3;
                i3 = -1;
            }
            l(qi2Var, ue2VarArr4);
            List list9 = list2;
            md7VarArr[i24] = new md7(string, ue2VarArr4);
            int i26 = i8Var3.b;
            c33 c33Var2 = e33.y;
            g06 g06Var2 = g06.B;
            s11 s11Var = new s11(i26, 0, iArr7, i24, i25, i3, -1, g06Var2);
            int i27 = i24;
            s11VarArr[i27] = s11Var;
            int i28 = -1;
            if (i25 != -1) {
                String strT = dr0.t(string, ":emsg");
                te2 te2Var3 = new te2();
                te2Var3.a = strT;
                te2Var3.m = je4.p("application/x-emsg");
                md7VarArr[i25] = new md7(strT, new ue2[]{new ue2(te2Var3)});
                s11 s11Var2 = new s11(5, 1, iArr7, i27, -1, -1, -1, g06Var2);
                i27 = i27;
                s11VarArr[i25] = s11Var2;
                i28 = -1;
            }
            if (i3 != i28) {
                String strT2 = dr0.t(string, ":cc");
                s11VarArr[i3] = new s11(3, 1, iArr7, i27, -1, -1, -1, e33.l(ue2VarArr3[i17]));
                l(qi2Var, ue2VarArr3[i17]);
                md7VarArr[i3] = new md7(strT2, ue2VarArr3[i17]);
            }
            i17++;
            size2 = i23;
            i18 = i4;
            list2 = list9;
        }
        int i29 = 0;
        while (i29 < list.size()) {
            lv1 lv1Var = (lv1) list.get(i29);
            te2 te2Var4 = new te2();
            te2Var4.a = lv1Var.a();
            te2Var4.m = je4.p("application/x-emsg");
            md7VarArr[i18] = new md7(lv1Var.a() + ":" + i29, new ue2[]{new ue2(te2Var4)});
            c33 c33Var3 = e33.y;
            s11VarArr[i18] = new s11(5, 2, new int[0], -1, -1, -1, i29, g06.B);
            i29++;
            i18++;
        }
        Pair pairCreate = Pair.create(new nd7(md7VarArr), s11VarArr);
        this.G = (nd7) pairCreate.first;
        this.H = (s11[]) pairCreate.second;
    }

    public static boolean a(i8 i8Var, i8 i8Var2) {
        int i = i8Var.b;
        List list = i8Var.c;
        int i2 = i8Var2.b;
        List list2 = i8Var2.c;
        if (i == i2) {
            if (list.isEmpty() || list2.isEmpty()) {
                return true;
            }
            ue2 ue2Var = ((g26) list.get(0)).x;
            ue2 ue2Var2 = ((g26) list2.get(0)).x;
            int i3 = ue2Var.f & (-16385);
            int i4 = ue2Var2.f & (-16385);
            if (Objects.equals(ue2Var.d, ue2Var2.d) && i3 == i4) {
                return true;
            }
        }
        return false;
    }

    public static je1 e(String str, List list) {
        for (int i = 0; i < list.size(); i++) {
            je1 je1Var = (je1) list.get(i);
            if (str.equals(je1Var.a)) {
                return je1Var;
            }
        }
        return null;
    }

    public static void l(qi2 qi2Var, ue2[] ue2VarArr) {
        for (int i = 0; i < ue2VarArr.length; i++) {
            ue2 ue2Var = ue2VarArr[i];
            y81 y81Var = (y81) qi2Var.A;
            if (y81Var.b && y81Var.a.e(ue2Var)) {
                te2 te2VarA = ue2Var.a();
                String str = ue2Var.k;
                te2VarA.m = je4.p("application/x-media3-cues");
                te2VarA.K = y81Var.a.o(ue2Var);
                StringBuilder sb = new StringBuilder();
                sb.append(ue2Var.n);
                sb.append(str != null ? " ".concat(str) : "");
                te2VarA.j = sb.toString();
                te2VarA.r = Long.MAX_VALUE;
                ue2Var = new ue2(te2VarA);
            }
            ue2VarArr[i] = ue2Var;
        }
    }

    public static ue2[] m(je1 je1Var, Pattern pattern, ue2 ue2Var) {
        String str = je1Var.b;
        if (str == null) {
            return new ue2[]{ue2Var};
        }
        String str2 = sq7.a;
        String[] strArrSplit = str.split(";", -1);
        ue2[] ue2VarArr = new ue2[strArrSplit.length];
        for (int i = 0; i < strArrSplit.length; i++) {
            Matcher matcher = pattern.matcher(strArrSplit[i]);
            if (!matcher.matches()) {
                return new ue2[]{ue2Var};
            }
            int i2 = Integer.parseInt(matcher.group(1));
            te2 te2VarA = ue2Var.a();
            te2VarA.a = ue2Var.a + ":" + i2;
            te2VarA.J = i2;
            te2VarA.d = matcher.group(2);
            ue2VarArr[i] = new ue2(te2VarA);
        }
        return ue2VarArr;
    }

    public final long c(long j, ai6 ai6Var) {
        for (sg0 sg0Var : this.O) {
            if (sg0Var.x == 2) {
                return sg0Var.B.c(j, ai6Var);
            }
        }
        return j;
    }

    public final boolean d() {
        return this.Q.d();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long f(jy1[] jy1VarArr, boolean[] zArr, tc6[] tc6VarArr, boolean[] zArr2, long j) {
        int i;
        md7 md7Var;
        boolean z;
        int[] iArr;
        int[] iArr2;
        int i2;
        int i3;
        int i4;
        md7 md7VarA;
        e33 e33Var;
        int i5;
        l65 l65Var;
        boolean z2;
        jy1[] jy1VarArr2 = jy1VarArr;
        int[] iArr3 = new int[jy1VarArr2.length];
        int i6 = 0;
        int i7 = 0;
        while (true) {
            i = -1;
            if (i7 >= jy1VarArr2.length) {
                break;
            }
            jy1 jy1Var = jy1VarArr2[i7];
            if (jy1Var != null) {
                iArr3[i7] = this.G.b(jy1Var.c());
            } else {
                iArr3[i7] = -1;
            }
            i7++;
        }
        int i8 = 0;
        while (true) {
            md7Var = null;
            if (i8 >= jy1VarArr2.length) {
                break;
            }
            if (jy1VarArr2[i8] == null || !zArr[i8]) {
                tc6 tc6Var = tc6VarArr[i8];
                if (tc6Var instanceof sg0) {
                    ((sg0) tc6Var).C(this);
                } else if (tc6Var instanceof rg0) {
                    rg0 rg0Var = (rg0) tc6Var;
                    boolean[] zArr3 = rg0Var.B.A;
                    int i9 = rg0Var.z;
                    t78.s(zArr3[i9]);
                    zArr3[i9] = false;
                }
                tc6VarArr[i8] = null;
            }
            i8++;
        }
        int i10 = 0;
        while (true) {
            z = true;
            if (i10 >= jy1VarArr2.length) {
                break;
            }
            tc6 tc6Var2 = tc6VarArr[i10];
            if ((tc6Var2 instanceof gr1) || (tc6Var2 instanceof rg0)) {
                int iJ = j(i10, iArr3);
                if (iJ == -1) {
                    z2 = tc6VarArr[i10] instanceof gr1;
                } else {
                    tc6 tc6Var3 = tc6VarArr[i10];
                    z2 = (tc6Var3 instanceof rg0) && ((rg0) tc6Var3).x == tc6VarArr[iJ];
                }
                if (!z2) {
                    tc6 tc6Var4 = tc6VarArr[i10];
                    if (tc6Var4 instanceof rg0) {
                        rg0 rg0Var2 = (rg0) tc6Var4;
                        boolean[] zArr4 = rg0Var2.B.A;
                        int i11 = rg0Var2.z;
                        t78.s(zArr4[i11]);
                        zArr4[i11] = false;
                    }
                    tc6VarArr[i10] = null;
                }
            }
            i10++;
        }
        int i12 = 0;
        while (i12 < jy1VarArr2.length) {
            jy1 jy1Var2 = jy1VarArr2[i12];
            if (jy1Var2 == null) {
                iArr2 = iArr3;
                i2 = i6;
                i3 = i12;
            } else {
                tc6 tc6Var5 = tc6VarArr[i12];
                if (tc6Var5 == null) {
                    zArr2[i12] = z;
                    s11 s11Var = this.H[iArr3[i12]];
                    int i13 = s11Var.c;
                    if (i13 == 0) {
                        int i14 = s11Var.f;
                        boolean z3 = i14 != i ? z ? 1 : 0 : i6;
                        if (z3 != 0) {
                            md7VarA = this.G.a(i14);
                            i4 = z ? 1 : 0;
                        } else {
                            i4 = i6;
                            md7VarA = md7Var;
                        }
                        int i15 = s11Var.g;
                        if (i15 != i) {
                            e33Var = this.H[i15].h;
                        } else {
                            c33 c33Var = e33.y;
                            e33Var = g06.B;
                        }
                        int size = e33Var.size() + i4;
                        ue2[] ue2VarArr = new ue2[size];
                        int[] iArr4 = new int[size];
                        if (z3 != 0) {
                            ue2VarArr[i6] = md7VarA.d[i6];
                            iArr4[i6] = 5;
                            i5 = z ? 1 : 0;
                        } else {
                            i5 = i6;
                        }
                        ArrayList arrayList = new ArrayList();
                        for (int i16 = i6; i16 < e33Var.size(); i16++) {
                            ue2 ue2Var = (ue2) e33Var.get(i16);
                            ue2VarArr[i5] = ue2Var;
                            iArr4[i5] = 3;
                            arrayList.add(ue2Var);
                            i5 += z ? 1 : 0;
                        }
                        if (!this.R.d || z3 == 0) {
                            l65Var = md7Var;
                        } else {
                            m65 m65Var = this.J;
                            l65Var = new l65(m65Var, m65Var.x);
                        }
                        qi2 qi2Var = this.y;
                        su3 su3Var = this.E;
                        o11 o11Var = this.R;
                        fk6 fk6Var = this.C;
                        int i17 = this.S;
                        int[] iArr5 = s11Var.a;
                        int i18 = s11Var.b;
                        long j2 = this.D;
                        int[] iArr6 = iArr3;
                        h71 h71Var = this.z;
                        w21 w21VarM = ((t21) qi2Var.z).m();
                        if (h71Var != null) {
                            w21VarM.w(h71Var);
                        }
                        z71 z71Var = new z71((y81) qi2Var.A, su3Var, o11Var, fk6Var, i17, iArr5, jy1Var2, i18, w21VarM, j2, qi2Var.y, z3, arrayList, l65Var);
                        Object obj = l65Var;
                        iArr2 = iArr6;
                        md7Var = null;
                        i3 = i12;
                        sg0 sg0Var = new sg0(s11Var.b, iArr4, ue2VarArr, z71Var, this, this.F, j, this.A, this.M, this.B, this.L, this.U, null);
                        synchronized (this) {
                            this.K.put(sg0Var, obj);
                        }
                        tc6VarArr[i3] = sg0Var;
                    } else {
                        iArr2 = iArr3;
                        i3 = i12;
                        if (i13 == 2) {
                            i2 = 0;
                            tc6VarArr[i3] = new kv1((lv1) this.T.get(s11Var.d), jy1Var2.c().d[0], this.R.d);
                        }
                    }
                    i2 = 0;
                } else {
                    iArr2 = iArr3;
                    i2 = i6;
                    i3 = i12;
                    if (tc6Var5 instanceof sg0) {
                        ((z71) ((sg0) tc6Var5).B).j = jy1Var2;
                    }
                }
            }
            i12 = i3 + 1;
            jy1VarArr2 = jy1VarArr;
            i6 = i2;
            iArr3 = iArr2;
            i = -1;
            z = true;
        }
        int[] iArr7 = iArr3;
        boolean z4 = i6;
        int i19 = z4 ? 1 : 0;
        while (i19 < jy1VarArr.length) {
            if (tc6VarArr[i19] != null || jy1VarArr[i19] == null) {
                iArr = iArr7;
            } else {
                iArr = iArr7;
                s11 s11Var2 = this.H[iArr[i19]];
                if (s11Var2.c == 1) {
                    int iJ2 = j(i19, iArr);
                    if (iJ2 == -1) {
                        tc6VarArr[i19] = new gr1();
                    } else {
                        sg0 sg0Var2 = (sg0) tc6VarArr[iJ2];
                        int i20 = s11Var2.b;
                        boolean[] zArr5 = sg0Var2.A;
                        rc6[] rc6VarArr = sg0Var2.K;
                        int i21 = z4 ? 1 : 0;
                        while (true) {
                            if (i21 >= rc6VarArr.length) {
                                a2.f();
                                return 0L;
                            }
                            if (sg0Var2.y[i21] == i20) {
                                t78.s(!zArr5[i21]);
                                zArr5[i21] = true;
                                rc6VarArr[i21].F(j, true);
                                tc6VarArr[i19] = new rg0(sg0Var2, sg0Var2, rc6VarArr[i21], i21);
                                break;
                            }
                            i21++;
                        }
                    }
                }
                i19++;
                iArr7 = iArr;
            }
            i19++;
            iArr7 = iArr;
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int length = tc6VarArr.length;
        for (int i22 = z4 ? 1 : 0; i22 < length; i22++) {
            tc6 tc6Var6 = tc6VarArr[i22];
            if (tc6Var6 instanceof sg0) {
                arrayList2.add((sg0) tc6Var6);
            } else if (tc6Var6 instanceof kv1) {
                arrayList3.add((kv1) tc6Var6);
            }
        }
        sg0[] sg0VarArr = new sg0[arrayList2.size()];
        this.O = sg0VarArr;
        arrayList2.toArray(sg0VarArr);
        kv1[] kv1VarArr = new kv1[arrayList3.size()];
        this.P = kv1VarArr;
        arrayList3.toArray(kv1VarArr);
        o71 o71Var = this.I;
        AbstractList abstractListE = e74.E(arrayList2, new q80(10));
        o71Var.getClass();
        this.Q = new po0(arrayList2, abstractListE);
        if (this.U) {
            this.U = z4;
            this.V = j;
        }
        return j;
    }

    public final long g() {
        return this.Q.g();
    }

    public final void h(gj6 gj6Var) {
        this.N.h(this);
    }

    public final void i() {
        this.E.b();
    }

    public final int j(int i, int[] iArr) {
        int i2 = iArr[i];
        if (i2 != -1) {
            s11[] s11VarArr = this.H;
            int i3 = s11VarArr[i2].e;
            for (int i4 = 0; i4 < iArr.length; i4++) {
                int i5 = iArr[i4];
                if (i5 == i3 && s11VarArr[i5].c == 0) {
                    return i4;
                }
            }
        }
        return -1;
    }

    public final long k(long j) {
        for (sg0 sg0Var : this.O) {
            sg0Var.D(j);
        }
        for (kv1 kv1Var : this.P) {
            int iB = sq7.b(kv1Var.z, j, true);
            kv1Var.D = iB;
            kv1Var.E = (kv1Var.A && iB == kv1Var.z.length) ? j : -9223372036854775807L;
        }
        return j;
    }

    public final long n() {
        for (sg0 sg0Var : this.O) {
            sg0Var.getClass();
            try {
                boolean z = sg0Var.U;
                sg0Var.U = false;
                if (z) {
                    return this.V;
                }
            } catch (Throwable th) {
                sg0Var.U = false;
                throw th;
            }
        }
        return -9223372036854775807L;
    }

    public final void p(j64 j64Var, long j) {
        this.N = j64Var;
        j64Var.b(this);
    }

    public final nd7 q() {
        return this.G;
    }

    public final boolean r(hv3 hv3Var) {
        return this.Q.r(hv3Var);
    }

    public final long s() {
        return this.Q.s();
    }

    public final void t(long j, boolean z) {
        for (sg0 sg0Var : this.O) {
            sg0Var.t(j, z);
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x008e */
    public final void x(long j) {
        int i;
        sg0[] sg0VarArr = this.O;
        int length = sg0VarArr.length;
        int i2 = 0;
        while (i2 < length) {
            sg0 sg0Var = sg0VarArr[i2];
            if (sg0Var.F.M()) {
                i = i2;
            } else {
                long jD = this.R.d(this.S);
                rc6 rc6Var = sg0Var.J;
                t78.s(!sg0Var.F.M());
                if (sg0Var.z() || jD == -9223372036854775807L || sg0Var.H.isEmpty()) {
                    i = i2;
                } else {
                    vx vxVarV = sg0Var.v();
                    long j2 = vxVarV.I;
                    if (j2 == -9223372036854775807L) {
                        j2 = ((og0) vxVarV).E;
                    }
                    if (j2 <= jD) {
                        i = i2;
                    } else {
                        long jQ = rc6Var.q();
                        if (jQ <= jD) {
                            i = i2;
                        } else {
                            rc6Var.l(Math.max(jD, rc6Var.r() + 1));
                            rc6[] rc6VarArr = sg0Var.K;
                            int length2 = rc6VarArr.length;
                            int i3 = 0;
                            while (i3 < length2) {
                                rc6 rc6Var2 = rc6VarArr[i3];
                                rc6Var2.l(Math.max(jD, rc6Var2.r() + 1));
                                i3++;
                                i2 = i2;
                            }
                            i = i2;
                            sg0Var.D.a0(jD, jQ, sg0Var.x);
                        }
                    }
                }
            }
            i2 = i + 1;
        }
        this.Q.x(j);
    }
}
