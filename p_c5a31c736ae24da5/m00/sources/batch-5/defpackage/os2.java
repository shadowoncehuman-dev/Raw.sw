package defpackage;

import android.net.Uri;
import android.util.Pair;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class os2 {
    public final y81 a;
    public final w21 b;
    public final w21 c;
    public final hq6 d;
    public final Uri[] e;
    public final ue2[] f;
    public final b91 g;
    public final md7 h;
    public final List i;
    public final g75 k;
    public boolean l;
    public pz n;
    public Uri o;
    public Uri p;
    public boolean q;
    public jy1 r;
    public final k66 j = new k66(17);
    public byte[] m = sq7.b;
    public long s = -9223372036854775807L;

    public os2(y81 y81Var, b91 b91Var, Uri[] uriArr, ue2[] ue2VarArr, jm4 jm4Var, h71 h71Var, hq6 hq6Var, List list, g75 g75Var) {
        this.a = y81Var;
        this.g = b91Var;
        this.e = uriArr;
        this.f = ue2VarArr;
        this.d = hq6Var;
        this.i = list;
        this.k = g75Var;
        w21 w21VarM = ((t21) jm4Var.y).m();
        this.b = w21VarM;
        if (h71Var != null) {
            w21VarM.w(h71Var);
        }
        this.c = ((t21) jm4Var.y).m();
        this.h = new md7("", ue2VarArr);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < uriArr.length; i++) {
            if ((ue2VarArr[i].f & 16384) == 0) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        md7 md7Var = this.h;
        int[] iArrP = ml6.P(arrayList);
        ms2 ms2Var = new ms2(md7Var, iArrP);
        ms2Var.g = ms2Var.e(md7Var.d[iArrP[0]]);
        this.r = ms2Var;
    }

    public static ns2 d(at2 at2Var, long j, int i) {
        long j2 = at2Var.k;
        e33 e33Var = at2Var.s;
        int i2 = (int) (j - j2);
        e33 e33Var2 = at2Var.r;
        if (i2 == e33Var2.size()) {
            if (i == -1) {
                i = 0;
            }
            if (i < e33Var.size()) {
                return new ns2((ys2) e33Var.get(i), j, i);
            }
            return null;
        }
        xs2 xs2Var = (xs2) e33Var2.get(i2);
        if (i == -1) {
            return new ns2(xs2Var, j, -1);
        }
        if (i < xs2Var.J.size()) {
            return new ns2((ys2) xs2Var.J.get(i), j, i);
        }
        int i3 = i2 + 1;
        if (i3 < e33Var2.size()) {
            return new ns2((ys2) e33Var2.get(i3), j + 1, -1);
        }
        if (e33Var.isEmpty()) {
            return null;
        }
        return new ns2((ys2) e33Var.get(0), j + 1, 0);
    }

    public final e44[] a(qs2 qs2Var, long j) {
        List listUnmodifiableList;
        os2 os2Var = this;
        qs2 qs2Var2 = qs2Var;
        int iA = qs2Var2 == null ? -1 : os2Var.h.a(((og0) qs2Var2).A);
        int length = os2Var.r.length();
        e44[] e44VarArr = new e44[length];
        boolean z = false;
        int i = 0;
        while (i < length) {
            int i2 = os2Var.r.i(i);
            Uri uri = os2Var.e[i2];
            b91 b91Var = os2Var.g;
            if (b91Var.c(uri)) {
                at2 at2VarA = b91Var.a(z, uri);
                at2VarA.getClass();
                long j2 = at2VarA.h - b91Var.K;
                Pair pairC = os2Var.c(qs2Var2, i2 != iA ? true : z, at2VarA, j2, j);
                long jLongValue = ((Long) pairC.first).longValue();
                int iIntValue = ((Integer) pairC.second).intValue();
                long j3 = at2VarA.k;
                e33 e33Var = at2VarA.s;
                e33 e33Var2 = at2VarA.r;
                int i3 = (int) (jLongValue - j3);
                if (i3 < 0 || e33Var2.size() < i3) {
                    c33 c33Var = e33.y;
                    listUnmodifiableList = g06.B;
                } else {
                    ArrayList arrayList = new ArrayList();
                    if (i3 < e33Var2.size()) {
                        if (iIntValue != -1) {
                            xs2 xs2Var = (xs2) e33Var2.get(i3);
                            if (iIntValue == 0) {
                                arrayList.add(xs2Var);
                            } else if (iIntValue < xs2Var.J.size()) {
                                e33 e33Var3 = xs2Var.J;
                                arrayList.addAll(e33Var3.subList(iIntValue, e33Var3.size()));
                            }
                            i3++;
                        }
                        arrayList.addAll(e33Var2.subList(i3, e33Var2.size()));
                        iIntValue = 0;
                    }
                    if (at2VarA.n != -9223372036854775807L) {
                        if (iIntValue == -1) {
                            iIntValue = 0;
                        }
                        if (iIntValue < e33Var.size()) {
                            arrayList.addAll(e33Var.subList(iIntValue, e33Var.size()));
                        }
                    }
                    listUnmodifiableList = Collections.unmodifiableList(arrayList);
                }
                e44VarArr[i] = new ls2(j2, listUnmodifiableList);
            } else {
                e44VarArr[i] = e44.j;
            }
            i++;
            os2Var = this;
            qs2Var2 = qs2Var;
            z = false;
        }
        return e44VarArr;
    }

    public final int b(qs2 qs2Var) {
        int i = qs2Var.L;
        if (i == -1) {
            return 1;
        }
        at2 at2VarA = this.g.a(false, this.e[this.h.a(((og0) qs2Var).A)]);
        at2VarA.getClass();
        e33 e33Var = at2VarA.r;
        int i2 = (int) (((d44) qs2Var).G - at2VarA.k);
        if (i2 < 0) {
            return 1;
        }
        e33 e33Var2 = i2 < e33Var.size() ? ((xs2) e33Var.get(i2)).J : at2VarA.s;
        if (i >= e33Var2.size()) {
            return 2;
        }
        vs2 vs2Var = (vs2) e33Var2.get(i);
        if (vs2Var.J) {
            return 0;
        }
        return Objects.equals(Uri.parse(eo7.N(((ft2) at2VarA).a, ((ys2) vs2Var).x)), ((og0) qs2Var).y.a) ? 1 : 2;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00ad */
    public final Pair c(qs2 qs2Var, boolean z, at2 at2Var, long j, long j2) {
        e33 e33Var;
        int i = -1;
        boolean z2 = true;
        if (qs2Var != null) {
            long jA = ((d44) qs2Var).G;
            int i2 = qs2Var.L;
            if (!z) {
                if (!qs2Var.e0) {
                    return new Pair(Long.valueOf(jA), Integer.valueOf(i2));
                }
                if (i2 == -1) {
                    jA = qs2Var.a();
                }
                return new Pair(Long.valueOf(jA), Integer.valueOf(i2 != -1 ? i2 + 1 : -1));
            }
        }
        long j3 = at2Var.u;
        long j4 = at2Var.k;
        e33 e33Var2 = at2Var.s;
        e33 e33Var3 = at2Var.r;
        long j5 = j + j3;
        long j6 = (qs2Var == null || this.q) ? j2 : ((og0) qs2Var).D;
        if (!at2Var.o && j6 >= j5) {
            return new Pair(Long.valueOf(j4 + ((long) e33Var3.size())), -1);
        }
        long j7 = j6 - j;
        Long lValueOf = Long.valueOf(j7);
        b91 b91Var = this.g;
        if (b91Var.J && qs2Var != null) {
            z2 = false;
        }
        int iD = sq7.d(e33Var3, lValueOf, z2);
        long j8 = ((long) iD) + j4;
        if (!b91Var.J) {
            return new Pair(Long.valueOf(j8), -1);
        }
        if (iD >= 0) {
            if (e33Var3.isEmpty()) {
                e33Var = e33Var2;
            } else {
                xs2 xs2Var = (xs2) e33Var3.get(iD);
                if (j7 < ((ys2) xs2Var).B + ((ys2) xs2Var).z) {
                    e33Var = xs2Var.J;
                } else {
                    e33Var = e33Var2;
                }
            }
            for (int i3 = 0; i3 < e33Var.size(); i3++) {
                vs2 vs2Var = (vs2) e33Var.get(i3);
                if (j7 < ((ys2) vs2Var).B + ((ys2) vs2Var).z) {
                    if (!vs2Var.I) {
                        break;
                    }
                    j8 += (e33Var != e33Var2 || e33Var3.isEmpty()) ? 0L : 1L;
                    i = i3;
                    break;
                }
            }
        }
        return new Pair(Long.valueOf(j8), Integer.valueOf(i));
    }

    public final ks2 e(Uri uri, int i, boolean z) {
        if (uri == null) {
            return null;
        }
        k66 k66Var = this.j;
        byte[] bArr = (byte[]) ((hj2) k66Var.x).remove(uri);
        if (bArr != null) {
            return null;
        }
        f31 f31Var = new f31(uri, 0L, 1, null, Collections.EMPTY_MAP, 0L, -1L, null, 1);
        ue2 ue2Var = this.f[i];
        int iM = this.r.m();
        Object objP = this.r.p();
        byte[] bArr2 = this.m;
        ks2 ks2Var = new ks2(this.c, f31Var, 3, ue2Var, iM, objP, -9223372036854775807L, -9223372036854775807L);
        if (bArr2 == null) {
            bArr2 = sq7.b;
        }
        ks2Var.G = bArr2;
        return ks2Var;
    }
}
