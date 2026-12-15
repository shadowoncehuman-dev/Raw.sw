package defpackage;

import android.os.SystemClock;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class z71 implements tg0 {
    public final su3 a;
    public final fk6 b;
    public final int[] c;
    public final int d;
    public final w21 e;
    public final long f;
    public final int g;
    public final l65 h;
    public final x71[] i;
    public jy1 j;
    public o11 k;
    public int l;
    public pz m;
    public boolean n;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, z71] */
    public z71(y81 y81Var, su3 su3Var, o11 o11Var, fk6 fk6Var, int i, int[] iArr, jy1 jy1Var, int i2, w21 w21Var, long j, int i3, boolean z, ArrayList arrayList, l65 l65Var) {
        a12 nh2Var;
        q70 q70Var;
        ?? obj = new Object();
        obj.a = su3Var;
        obj.k = o11Var;
        obj.b = fk6Var;
        obj.c = iArr;
        obj.j = jy1Var;
        obj.d = i2;
        obj.e = w21Var;
        obj.l = i;
        obj.f = j;
        obj.g = i3;
        l65 l65Var2 = l65Var;
        obj.h = l65Var2;
        long jD = o11Var.d(i);
        ArrayList arrayListI = obj.i();
        obj.i = new x71[jy1Var.length()];
        int i4 = 0;
        int i5 = 0;
        z71 z71Var = obj;
        while (i5 < z71Var.i.length) {
            g26 g26Var = (g26) arrayListI.get(jy1Var.i(i5));
            bz bzVarS = fk6Var.S(g26Var.y);
            x71[] x71VarArr = z71Var.i;
            bz bzVar = bzVarS == null ? (bz) g26Var.y.get(i4) : bzVarS;
            ue2 ue2Var = g26Var.x;
            y81Var.getClass();
            String str = ue2Var.m;
            if (je4.n(str)) {
                if (y81Var.b) {
                    nh2Var = new q27(y81Var.a.k(ue2Var), ue2Var);
                } else {
                    q70Var = null;
                    i5 = i5;
                    g26Var = g26Var;
                    x71VarArr = x71VarArr;
                }
                long j2 = jD;
                x71VarArr[i5] = new x71(j2, g26Var, bzVar, q70Var, 0L, g26Var.b());
                i5++;
                z71Var = this;
                l65Var2 = l65Var;
                jD = j2;
                i4 = 0;
            } else {
                if (str != null && (str.startsWith("video/webm") || str.startsWith("audio/webm") || str.startsWith("application/webm") || str.startsWith("video/x-matroska") || str.startsWith("audio/x-matroska") || str.startsWith("application/x-matroska"))) {
                    nh2Var = new v34(y81Var.a, y81Var.b ? 1 : 3);
                } else if (Objects.equals(str, "image/jpeg")) {
                    nh2Var = new fa1(1);
                } else if (Objects.equals(str, "image/png")) {
                    nh2Var = new d30(1);
                } else {
                    int i6 = z ? 4 : 0;
                    nh2Var = new nh2(y81Var.a, y81Var.b ? i6 : i6 | 32, null, null, arrayList, l65Var2);
                }
                q70Var = new q70(nh2Var, i2, ue2Var);
                long j3 = jD;
                x71VarArr[i5] = new x71(j3, g26Var, bzVar, q70Var, 0L, g26Var.b());
                i5++;
                z71Var = this;
                l65Var2 = l65Var;
                jD = j3;
                i4 = 0;
            }
            q70Var = new q70(nh2Var, i2, ue2Var);
            long j4 = jD;
            x71VarArr[i5] = new x71(j4, g26Var, bzVar, q70Var, 0L, g26Var.b());
            i5++;
            z71Var = this;
            l65Var2 = l65Var;
            jD = j4;
            i4 = 0;
        }
    }

    public final void a() {
        for (x71 x71Var : this.i) {
            q70 q70Var = (q70) x71Var.d;
            if (q70Var != null) {
                q70Var.x.a();
            }
        }
    }

    public final void b() throws pz {
        pz pzVar = this.m;
        if (pzVar != null) {
            throw pzVar;
        }
        this.a.b();
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0058 */
    public final long c(long j, ai6 ai6Var) {
        long jE;
        for (x71 x71Var : this.i) {
            z11 z11Var = (z11) x71Var.g;
            long j2 = x71Var.c;
            z11 z11Var2 = (z11) x71Var.g;
            if (z11Var != null) {
                long jC = x71Var.c();
                if (jC != 0) {
                    z11Var2.getClass();
                    long jS = z11Var2.s(j, x71Var.b) + j2;
                    long jE2 = x71Var.e(jS);
                    if (jE2 >= j) {
                        jE = jE2;
                    } else {
                        if (jC != -1) {
                            z11Var2.getClass();
                            if (jS >= ((z11Var2.D() + j2) + jC) - 1) {
                                jE = jE2;
                            }
                        }
                        jE = x71Var.e(jS + 1);
                    }
                    return ai6Var.a(j, jE2, jE);
                }
            }
        }
        return j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d(hv3 hv3Var, long j, List list, b40 b40Var) {
        long j2;
        long j3;
        List list2;
        d44 d44Var;
        x71[] x71VarArr;
        long j4;
        long jMax;
        long j5;
        long jK;
        int i;
        Object gs0Var;
        long jK2;
        boolean z;
        if (this.m != null) {
            return;
        }
        long j6 = hv3Var.a;
        long j7 = j - j6;
        long jO = sq7.O(this.k.b(this.l).b) + sq7.O(this.k.a) + j;
        int i2 = 0;
        l65 l65Var = this.h;
        if (l65Var != null) {
            m65 m65Var = l65Var.e;
            o11 o11Var = m65Var.C;
            j3 = -9223372036854775807L;
            jm4 jm4Var = m65Var.y;
            if (!o11Var.d) {
                j2 = j6;
                z = false;
            } else if (m65Var.E) {
                j2 = j6;
                z = true;
            } else {
                j2 = j6;
                Map.Entry entryCeilingEntry = m65Var.B.ceilingEntry(Long.valueOf(o11Var.h));
                if (entryCeilingEntry == null || ((Long) entryCeilingEntry.getValue()).longValue() >= jO) {
                    z = false;
                } else {
                    long jLongValue = ((Long) entryCeilingEntry.getKey()).longValue();
                    y11 y11Var = (y11) jm4Var.y;
                    long j8 = y11Var.j0;
                    if (j8 == -9223372036854775807L || j8 < jLongValue) {
                        y11Var.j0 = jLongValue;
                    }
                    z = true;
                }
                if (z && m65Var.D) {
                    m65Var.E = true;
                    m65Var.D = false;
                    y11 y11Var2 = (y11) jm4Var.y;
                    y11Var2.a0.removeCallbacks(y11Var2.T);
                    y11Var2.E();
                }
            }
            if (z) {
                return;
            }
        } else {
            j2 = j6;
            j3 = -9223372036854775807L;
        }
        long jO2 = sq7.O(sq7.A(this.f));
        o11 o11Var2 = this.k;
        long j9 = o11Var2.a;
        long jO3 = j9 == j3 ? j3 : jO2 - sq7.O(j9 + o11Var2.b(this.l).b);
        if (list.isEmpty()) {
            list2 = list;
            d44Var = null;
        } else {
            list2 = list;
            d44Var = (d44) list2.get(list.size() - 1);
        }
        int length = this.j.length();
        e44[] e44VarArr = new e44[length];
        int i3 = 0;
        while (true) {
            x71VarArr = this.i;
            if (i3 >= length) {
                break;
            }
            x71 x71Var = x71VarArr[i3];
            int i4 = i2;
            z11 z11Var = (z11) x71Var.g;
            long j10 = jO3;
            long j11 = x71Var.c;
            long j12 = x71Var.b;
            vo4 vo4Var = e44.j;
            if (z11Var == null) {
                e44VarArr[i3] = vo4Var;
            } else {
                z11Var.getClass();
                long j13 = z11Var.j(j12, jO2) + j11;
                long jB = x71Var.b(jO2);
                if (d44Var != null) {
                    jK2 = d44Var.a();
                } else {
                    z11 z11Var2 = (z11) x71Var.g;
                    z11Var2.getClass();
                    jK2 = sq7.k(z11Var2.s(j, j12) + j11, j13, jB);
                }
                long j14 = jK2;
                if (j14 < j13) {
                    e44VarArr[i3] = vo4Var;
                } else {
                    e44VarArr[i3] = new y71(j(i3), j14, jB);
                }
            }
            i3++;
            i2 = i4;
            jO3 = j10;
        }
        long j15 = jO3;
        int i5 = i2;
        if (!this.k.d || x71VarArr[i5].c() == 0) {
            j7 = j7;
            j4 = 0;
            jMax = j3;
        } else {
            long jD = x71VarArr[i5].d(x71VarArr[i5].b(jO2));
            o11 o11Var3 = this.k;
            long j16 = o11Var3.a;
            long jMin = Math.min(j16 == j3 ? j3 : jO2 - sq7.O(j16 + o11Var3.b(this.l).b), jD) - j2;
            j4 = 0;
            jMax = Math.max(0L, jMin);
        }
        long j17 = j4;
        this.j.b(j2, j7, jMax, list2, e44VarArr);
        int iD = this.j.d();
        SystemClock.elapsedRealtime();
        x71 x71VarJ = j(iD);
        long j18 = x71VarJ.b;
        long j19 = x71VarJ.c;
        z11 z11Var3 = (z11) x71VarJ.g;
        bz bzVar = (bz) x71VarJ.f;
        q70 q70Var = (q70) x71VarJ.d;
        g26 g26Var = (g26) x71VarJ.e;
        if (q70Var != null) {
            rl5 rl5Var = q70Var.G == null ? g26Var.D : null;
            rl5 rl5VarD = z11Var3 == null ? g26Var.d() : null;
            if (rl5Var != null || rl5VarD != null) {
                ue2 ue2VarL = this.j.l();
                int iM = this.j.m();
                Object objP = this.j.p();
                if (rl5Var != null) {
                    rl5 rl5VarA = rl5Var.a(rl5VarD, bzVar.a);
                    if (rl5VarA != null) {
                        rl5Var = rl5VarA;
                    }
                } else {
                    rl5VarD.getClass();
                    rl5Var = rl5VarD;
                }
                b40Var.z = new v43(this.e, eo7.e(g26Var, bzVar.a, rl5Var, i5), ue2VarL, iM, objP, (q70) x71VarJ.d);
                return;
            }
        }
        o11 o11Var4 = this.k;
        int i6 = (o11Var4.d && this.l == o11Var4.m.size() + (-1)) ? 1 : i5;
        boolean z2 = (i6 == 0 || j18 != j3) ? 1 : i5;
        if (x71VarJ.c() == j17) {
            b40Var.y = z2;
            return;
        }
        z11Var3.getClass();
        long j20 = z11Var3.j(j18, jO2) + j19;
        long jB2 = x71VarJ.b(jO2);
        boolean z3 = z2;
        if (i6 != 0) {
            long jD2 = x71VarJ.d(jB2);
            z3 = (z2 ? 1 : 0) & ((jD2 - x71VarJ.e(jB2)) + jD2 >= j18 ? 1 : i5);
        }
        if (d44Var != null) {
            jK = d44Var.a();
            j5 = jB2;
        } else {
            z11Var3.getClass();
            j5 = jB2;
            jK = sq7.k(z11Var3.s(j, j18) + j19, j20, j5);
        }
        long j21 = jK;
        if (j21 < j20) {
            this.m = new pz();
            return;
        }
        if (j21 > j5 || (this.n && j21 >= j5)) {
            b40Var.y = z3;
            return;
        }
        if (z3 != 0 && x71VarJ.e(j21) >= j18) {
            b40Var.y = true;
            return;
        }
        int iMin = (int) Math.min(this.g, (j5 - j21) + 1);
        int i7 = (j18 > j3 ? 1 : (j18 == j3 ? 0 : -1));
        int i8 = 1;
        if (i7 != 0) {
            while (iMin > 1 && x71VarJ.e((((long) iMin) + j21) - 1) >= j18) {
                iMin--;
            }
        }
        long j22 = list.isEmpty() ? j : j3;
        ue2 ue2VarL2 = this.j.l();
        int iM2 = this.j.m();
        Object objP2 = this.j.p();
        long jE = x71VarJ.e(j21);
        z11Var3.getClass();
        rl5 rl5VarM = z11Var3.m(j21 - j19);
        w21 w21Var = this.e;
        if (q70Var == null) {
            gs0Var = new pq6(w21Var, eo7.e(g26Var, bzVar.a, rl5VarM, x71VarJ.f(j21, j15) ? 0 : 8), ue2VarL2, iM2, objP2, jE, x71VarJ.d(j21), j21, this.d, ue2VarL2);
        } else {
            rl5 rl5Var2 = rl5VarM;
            int i9 = 1;
            while (true) {
                if (i8 >= iMin) {
                    i = i7;
                    break;
                }
                int i10 = iMin;
                i = i7;
                z11Var3.getClass();
                rl5 rl5VarA2 = rl5Var2.a(z11Var3.m((j21 + ((long) i8)) - j19), bzVar.a);
                if (rl5VarA2 == null) {
                    break;
                }
                i9++;
                i8++;
                i7 = i;
                rl5Var2 = rl5VarA2;
                iMin = i10;
            }
            long j23 = (j21 + ((long) i9)) - 1;
            long jD3 = x71VarJ.d(j23);
            long j24 = (i == 0 || j18 > jD3) ? j3 : j18;
            f31 f31VarE = eo7.e(g26Var, bzVar.a, rl5Var2, x71VarJ.f(j23, j15) ? 0 : 8);
            long j25 = -g26Var.z;
            if (je4.m(ue2VarL2.n)) {
                j25 += jE;
            }
            gs0Var = new gs0(w21Var, f31VarE, ue2VarL2, iM2, objP2, jE, jD3, j22, j24, j21, i9, j25, (q70) x71VarJ.d);
        }
        b40Var.z = gs0Var;
    }

    public final boolean e(og0 og0Var, boolean z, sw swVar, wo4 wo4Var) {
        x53 x53VarP;
        long jMax;
        if (z) {
            l65 l65Var = this.h;
            if (l65Var != null) {
                long j = l65Var.d;
                boolean z2 = j != -9223372036854775807L && j < og0Var.D;
                m65 m65Var = l65Var.e;
                if (m65Var.C.d) {
                    if (!m65Var.E) {
                        if (z2) {
                            if (m65Var.D) {
                                m65Var.E = true;
                                m65Var.D = false;
                                y11 y11Var = (y11) m65Var.y.y;
                                y11Var.a0.removeCallbacks(y11Var.T);
                                y11Var.E();
                                return true;
                            }
                        }
                    }
                    return true;
                }
            }
            boolean z3 = this.k.d;
            x71[] x71VarArr = this.i;
            if (!z3 && (og0Var instanceof d44)) {
                IOException iOException = (IOException) swVar.z;
                if ((iOException instanceof av2) && ((av2) iOException).z == 404) {
                    x71 x71Var = x71VarArr[this.j.e(og0Var.A)];
                    long jC = x71Var.c();
                    if (jC != -1 && jC != 0) {
                        z11 z11Var = (z11) x71Var.g;
                        z11Var.getClass();
                        if (((d44) og0Var).a() > ((z11Var.D() + x71Var.c) + jC) - 1) {
                            this.n = true;
                            return true;
                        }
                    }
                }
            }
            x71 x71Var2 = x71VarArr[this.j.e(og0Var.A)];
            g26 g26Var = (g26) x71Var2.e;
            bz bzVar = (bz) x71Var2.f;
            e33 e33Var = g26Var.y;
            fk6 fk6Var = this.b;
            bz bzVarS = fk6Var.S(e33Var);
            if (bzVarS == null || bzVar.equals(bzVarS)) {
                jy1 jy1Var = this.j;
                e33 e33Var2 = ((g26) x71Var2.e).y;
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                int length = jy1Var.length();
                int i = 0;
                for (int i2 = 0; i2 < length; i2++) {
                    if (jy1Var.a(i2, jElapsedRealtime)) {
                        i++;
                    }
                }
                HashSet hashSet = new HashSet();
                for (int i3 = 0; i3 < e33Var2.size(); i3++) {
                    hashSet.add(Integer.valueOf(((bz) e33Var2.get(i3)).c));
                }
                int size = hashSet.size();
                HashSet hashSet2 = new HashSet();
                ArrayList arrayListR = fk6Var.r(e33Var2);
                for (int i4 = 0; i4 < arrayListR.size(); i4++) {
                    hashSet2.add(Integer.valueOf(((bz) arrayListR.get(i4)).c));
                }
                zt3 zt3Var = new zt3(size, size - hashSet2.size(), length, i);
                if ((zt3Var.a(2) || zt3Var.a(1)) && (x53VarP = wo4Var.p(zt3Var, swVar)) != null) {
                    long j2 = x53VarP.y;
                    int i5 = x53VarP.x;
                    if (zt3Var.a(i5)) {
                        if (i5 == 2) {
                            jy1 jy1Var2 = this.j;
                            return jy1Var2.n(jy1Var2.e(og0Var.A), j2);
                        }
                        if (i5 == 1) {
                            long jElapsedRealtime2 = SystemClock.elapsedRealtime() + j2;
                            String str = bzVar.b;
                            HashMap map = (HashMap) fk6Var.x;
                            if (map.containsKey(str)) {
                                Long l = (Long) map.get(str);
                                String str2 = sq7.a;
                                jMax = Math.max(jElapsedRealtime2, l.longValue());
                            } else {
                                jMax = jElapsedRealtime2;
                            }
                            map.put(str, Long.valueOf(jMax));
                            int i6 = bzVar.c;
                            if (i6 != Integer.MIN_VALUE) {
                                Integer numValueOf = Integer.valueOf(i6);
                                HashMap map2 = (HashMap) fk6Var.y;
                                if (map2.containsKey(numValueOf)) {
                                    Long l2 = (Long) map2.get(numValueOf);
                                    String str3 = sq7.a;
                                    jElapsedRealtime2 = Math.max(jElapsedRealtime2, l2.longValue());
                                }
                                map2.put(numValueOf, Long.valueOf(jElapsedRealtime2));
                            }
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final void f(og0 og0Var) {
        if (og0Var instanceof v43) {
            int iE = this.j.e(((og0) ((v43) og0Var)).A);
            x71[] x71VarArr = this.i;
            x71 x71Var = x71VarArr[iE];
            if (((z11) x71Var.g) == null) {
                q70 q70Var = (q70) x71Var.d;
                q70Var.getClass();
                pg0 pg0VarA = q70Var.a();
                if (pg0VarA != null) {
                    g26 g26Var = (g26) x71Var.e;
                    x71VarArr[iE] = new x71(x71Var.b, g26Var, (bz) x71Var.f, (q70) x71Var.d, x71Var.c, new eg0(pg0VarA, g26Var.z, 1));
                }
            }
        }
        l65 l65Var = this.h;
        if (l65Var != null) {
            long j = l65Var.d;
            if (j == -9223372036854775807L || og0Var.E > j) {
                l65Var.d = og0Var.E;
            }
            l65Var.e.D = true;
        }
    }

    public final boolean g(long j, og0 og0Var, List list) {
        if (this.m != null) {
            return false;
        }
        return this.j.f(j, og0Var, list);
    }

    public final int h(long j, List list) {
        return (this.m != null || this.j.length() < 2) ? list.size() : this.j.j(j, list);
    }

    public final ArrayList i() {
        List list = this.k.b(this.l).c;
        ArrayList arrayList = new ArrayList();
        for (int i : this.c) {
            arrayList.addAll(((i8) list.get(i)).c);
        }
        return arrayList;
    }

    public final x71 j(int i) {
        x71[] x71VarArr = this.i;
        x71 x71Var = x71VarArr[i];
        bz bzVarS = this.b.S(((g26) x71Var.e).y);
        if (bzVarS == null || bzVarS.equals((bz) x71Var.f)) {
            return x71Var;
        }
        x71 x71Var2 = new x71(x71Var.b, (g26) x71Var.e, bzVarS, (q70) x71Var.d, x71Var.c, (z11) x71Var.g);
        x71VarArr[i] = x71Var2;
        return x71Var2;
    }
}
