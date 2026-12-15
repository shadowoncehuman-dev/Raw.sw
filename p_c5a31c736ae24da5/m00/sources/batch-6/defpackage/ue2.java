package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ue2 {
    public static final String A0;
    public static final ue2 Q = new ue2(new te2());
    public static final String R = Integer.toString(0, 36);
    public static final String S = Integer.toString(1, 36);
    public static final String T = Integer.toString(2, 36);
    public static final String U = Integer.toString(3, 36);
    public static final String V = Integer.toString(4, 36);
    public static final String W = Integer.toString(5, 36);
    public static final String X = Integer.toString(6, 36);
    public static final String Y = Integer.toString(7, 36);
    public static final String Z;
    public static final String a0;
    public static final String b0;
    public static final String c0;
    public static final String d0;
    public static final String e0;
    public static final String f0;
    public static final String g0;
    public static final String h0;
    public static final String i0;
    public static final String j0;
    public static final String k0;
    public static final String l0;
    public static final String m0;
    public static final String n0;
    public static final String o0;
    public static final String p0;
    public static final String q0;
    public static final String r0;
    public static final String s0;
    public static final String t0;
    public static final String u0;
    public static final String v0;
    public static final String w0;
    public static final String x0;
    public static final String y0;
    public static final String z0;
    public final float A;
    public final byte[] B;
    public final int C;
    public final sl0 D;
    public final int E;
    public final int F;
    public final int G;
    public final int H;
    public final int I;
    public final int J;
    public final int K;
    public final int L;
    public final int M;
    public final int N;
    public final int O;
    public int P;
    public final String a;
    public final String b;
    public final e33 c;
    public final String d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final int j;
    public final String k;
    public final jd4 l;
    public final String m;
    public final String n;
    public final int o;
    public final int p;
    public final List q;
    public final rm1 r;
    public final long s;
    public final boolean t;
    public final int u;
    public final int v;
    public final int w;
    public final int x;
    public final float y;
    public final int z;

    static {
        Integer.toString(8, 36);
        Z = Integer.toString(9, 36);
        a0 = Integer.toString(10, 36);
        b0 = Integer.toString(11, 36);
        c0 = Integer.toString(12, 36);
        d0 = Integer.toString(13, 36);
        e0 = Integer.toString(14, 36);
        f0 = Integer.toString(15, 36);
        g0 = Integer.toString(16, 36);
        h0 = Integer.toString(17, 36);
        i0 = Integer.toString(18, 36);
        j0 = Integer.toString(19, 36);
        k0 = Integer.toString(20, 36);
        l0 = Integer.toString(21, 36);
        m0 = Integer.toString(22, 36);
        n0 = Integer.toString(23, 36);
        o0 = Integer.toString(24, 36);
        p0 = Integer.toString(25, 36);
        q0 = Integer.toString(26, 36);
        r0 = Integer.toString(27, 36);
        s0 = Integer.toString(28, 36);
        t0 = Integer.toString(29, 36);
        u0 = Integer.toString(30, 36);
        v0 = Integer.toString(31, 36);
        w0 = Integer.toString(32, 36);
        x0 = Integer.toString(33, 36);
        y0 = Integer.toString(34, 36);
        z0 = Integer.toString(35, 36);
        A0 = Integer.toString(36, 36);
    }

    public ue2(te2 te2Var) {
        boolean z;
        String str;
        this.a = te2Var.a;
        String strP = sq7.P(te2Var.d);
        this.d = strP;
        if (te2Var.c.isEmpty() && te2Var.b != null) {
            this.c = e33.o(new fo3(strP, te2Var.b));
            this.b = te2Var.b;
        } else if (te2Var.c.isEmpty() || te2Var.b != null) {
            if (!te2Var.c.isEmpty() || te2Var.b != null) {
                int i = 0;
                while (true) {
                    if (i >= te2Var.c.size()) {
                        z = false;
                        break;
                    } else {
                        if (((fo3) te2Var.c.get(i)).b.equals(te2Var.b)) {
                            z = true;
                            break;
                        }
                        i++;
                    }
                }
            } else {
                z = true;
                break;
            }
            t78.s(z);
            this.c = te2Var.c;
            this.b = te2Var.b;
        } else {
            e33 e33Var = te2Var.c;
            this.c = e33Var;
            Iterator it = e33Var.iterator();
            while (true) {
                if (!it.hasNext()) {
                    str = ((fo3) e33Var.get(0)).b;
                    break;
                }
                fo3 fo3Var = (fo3) it.next();
                if (TextUtils.equals(fo3Var.a, strP)) {
                    str = fo3Var.b;
                    break;
                }
            }
            this.b = str;
        }
        this.e = te2Var.e;
        t78.r("Auxiliary track type must only be set to a value other than AUXILIARY_TRACK_TYPE_UNDEFINED only when ROLE_FLAG_AUXILIARY is set", te2Var.g == 0 || (te2Var.f & 32768) != 0);
        this.f = te2Var.f;
        this.g = te2Var.g;
        int i2 = te2Var.h;
        this.h = i2;
        int i3 = te2Var.i;
        this.i = i3;
        this.j = i3 != -1 ? i3 : i2;
        this.k = te2Var.j;
        this.l = te2Var.k;
        this.m = te2Var.l;
        this.n = te2Var.m;
        this.o = te2Var.n;
        this.p = te2Var.o;
        List list = te2Var.p;
        this.q = list == null ? Collections.EMPTY_LIST : list;
        rm1 rm1Var = te2Var.q;
        this.r = rm1Var;
        this.s = te2Var.r;
        this.t = te2Var.s;
        this.u = te2Var.t;
        this.v = te2Var.u;
        this.w = te2Var.v;
        this.x = te2Var.w;
        this.y = te2Var.x;
        int i4 = te2Var.y;
        this.z = i4 == -1 ? 0 : i4;
        float f = te2Var.z;
        this.A = f == -1.0f ? 1.0f : f;
        this.B = te2Var.A;
        this.C = te2Var.B;
        this.D = te2Var.C;
        this.E = te2Var.D;
        this.F = te2Var.E;
        this.G = te2Var.F;
        this.H = te2Var.G;
        int i5 = te2Var.H;
        this.I = i5 == -1 ? 0 : i5;
        int i6 = te2Var.I;
        this.J = i6 != -1 ? i6 : 0;
        this.K = te2Var.J;
        this.L = te2Var.K;
        this.M = te2Var.L;
        this.N = te2Var.M;
        int i7 = te2Var.N;
        if (i7 != 0 || rm1Var == null) {
            this.O = i7;
        } else {
            this.O = 1;
        }
    }

    public static String c(ue2 ue2Var) {
        int i;
        String str;
        String str2;
        if (ue2Var == null) {
            return "null";
        }
        int i2 = ue2Var.e;
        e33 e33Var = ue2Var.c;
        String str3 = ue2Var.d;
        int i3 = ue2Var.G;
        int i4 = ue2Var.F;
        int i5 = ue2Var.E;
        float f = ue2Var.y;
        sl0 sl0Var = ue2Var.D;
        float f2 = ue2Var.A;
        int i6 = ue2Var.x;
        int i7 = ue2Var.w;
        int i8 = ue2Var.v;
        int i9 = ue2Var.u;
        rm1 rm1Var = ue2Var.r;
        String str4 = ue2Var.k;
        int i10 = ue2Var.j;
        String str5 = ue2Var.m;
        int i11 = ue2Var.f;
        ic3 ic3Var = new ic3(String.valueOf(','), 0);
        StringBuilder sbM = bv0.m("id=");
        sbM.append(ue2Var.a);
        sbM.append(", mimeType=");
        sbM.append(ue2Var.n);
        if (str5 != null) {
            sbM.append(", container=");
            sbM.append(str5);
        }
        if (i10 != -1) {
            sbM.append(", bitrate=");
            sbM.append(i10);
        }
        if (str4 != null) {
            sbM.append(", codecs=");
            sbM.append(str4);
        }
        if (rm1Var != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            for (int i12 = 0; i12 < rm1Var.A; i12++) {
                UUID uuid = rm1Var.x[i12].y;
                if (uuid.equals(a90.b)) {
                    linkedHashSet.add("cenc");
                } else if (uuid.equals(a90.c)) {
                    linkedHashSet.add("clearkey");
                } else if (uuid.equals(a90.e)) {
                    linkedHashSet.add("playready");
                } else if (uuid.equals(a90.d)) {
                    linkedHashSet.add("widevine");
                } else {
                    if (uuid.equals(a90.a)) {
                        linkedHashSet.add("universal");
                    } else {
                        linkedHashSet.add("unknown (" + uuid + ")");
                    }
                }
            }
            sbM.append(", drm=[");
            ic3Var.a(sbM, linkedHashSet.iterator());
            sbM.append(']');
        }
        if (i9 != -1 && i8 != -1) {
            sbM.append(", res=");
            sbM.append(i9);
            sbM.append("x");
            sbM.append(i8);
        }
        if (i7 != -1 && i6 != -1) {
            sbM.append(", decRes=");
            sbM.append(i7);
            sbM.append("x");
            sbM.append(i6);
        }
        double d = f2;
        int i13 = cl1.a;
        if (Math.copySign(d - 1.0d, 1.0d) > 0.001d && d != 1.0d && (!Double.isNaN(d) || !Double.isNaN(1.0d))) {
            sbM.append(", par=");
            Object[] objArr = {Float.valueOf(f2)};
            String str6 = sq7.a;
            sbM.append(String.format(Locale.US, "%.3f", objArr));
        }
        if (sl0Var != null) {
            int i14 = sl0Var.f;
            int i15 = sl0Var.e;
            if ((i15 != -1 && i14 != -1) || sl0Var.d()) {
                sbM.append(", color=");
                if (sl0Var.d()) {
                    String strB = sl0.b(sl0Var.a);
                    String strA = sl0.a(sl0Var.b);
                    String strC = sl0.c(sl0Var.c);
                    String str7 = sq7.a;
                    Locale locale = Locale.US;
                    str2 = strB + "/" + strA + "/" + strC;
                } else {
                    str2 = "NA/NA/NA";
                }
                sbM.append(str2 + "/" + ((i15 == -1 || i14 == -1) ? "NA/NA" : i15 + "/" + i14));
            }
        }
        if (f != -1.0f) {
            sbM.append(", fps=");
            sbM.append(f);
        }
        if (i5 != -1) {
            sbM.append(", maxSubLayers=");
            sbM.append(i5);
        }
        if (i4 != -1) {
            sbM.append(", channels=");
            sbM.append(i4);
        }
        if (i3 != -1) {
            sbM.append(", sample_rate=");
            sbM.append(i3);
        }
        if (str3 != null) {
            sbM.append(", language=");
            sbM.append(str3);
        }
        if (!e33Var.isEmpty()) {
            sbM.append(", labels=[");
            ic3Var.a(sbM, e74.E(e33Var, new c82(9)).iterator());
            sbM.append("]");
        }
        if (i2 != 0) {
            sbM.append(", selectionFlags=[");
            String str8 = sq7.a;
            ArrayList arrayList = new ArrayList();
            if ((i2 & 4) != 0) {
                arrayList.add("auto");
            }
            if ((i2 & 1) != 0) {
                arrayList.add("default");
            }
            if ((i2 & 2) != 0) {
                arrayList.add("forced");
            }
            ic3Var.a(sbM, arrayList.iterator());
            sbM.append("]");
        }
        if (i11 != 0) {
            sbM.append(", roleFlags=[");
            String str9 = sq7.a;
            ArrayList arrayList2 = new ArrayList();
            if ((i11 & 1) != 0) {
                arrayList2.add("main");
            }
            if ((i11 & 2) != 0) {
                arrayList2.add("alt");
            }
            if ((i11 & 4) != 0) {
                arrayList2.add("supplementary");
            }
            if ((i11 & 8) != 0) {
                arrayList2.add("commentary");
            }
            if ((i11 & 16) != 0) {
                arrayList2.add("dub");
            }
            if ((i11 & 32) != 0) {
                arrayList2.add("emergency");
            }
            if ((i11 & 64) != 0) {
                arrayList2.add("caption");
            }
            i = i11;
            if ((i & 128) != 0) {
                arrayList2.add("subtitle");
            }
            if ((i & 256) != 0) {
                arrayList2.add("sign");
            }
            if ((i & 512) != 0) {
                arrayList2.add("describes-video");
            }
            if ((i & 1024) != 0) {
                arrayList2.add("describes-music");
            }
            if ((i & 2048) != 0) {
                arrayList2.add("enhanced-intelligibility");
            }
            if ((i & 4096) != 0) {
                arrayList2.add("transcribes-dialog");
            }
            if ((i & 8192) != 0) {
                arrayList2.add("easy-read");
            }
            if ((i & 16384) != 0) {
                arrayList2.add("trick-play");
            }
            if ((i & 32768) != 0) {
                arrayList2.add("auxiliary");
            }
            ic3Var.a(sbM, arrayList2.iterator());
            sbM.append("]");
        } else {
            i = i11;
        }
        if ((i & 32768) != 0) {
            sbM.append(", auxiliaryTrackType=");
            int i16 = ue2Var.g;
            String str10 = sq7.a;
            if (i16 == 0) {
                str = "undefined";
            } else if (i16 == 1) {
                str = "original";
            } else if (i16 == 2) {
                str = "depth-linear";
            } else if (i16 == 3) {
                str = "depth-inverse";
            } else {
                if (i16 != 4) {
                    a66.m("Unsupported auxiliary track type");
                    return null;
                }
                str = "depth metadata";
            }
            sbM.append(str);
        }
        return sbM.toString();
    }

    public final te2 a() {
        te2 te2Var = new te2();
        te2Var.a = this.a;
        te2Var.b = this.b;
        te2Var.c = this.c;
        te2Var.d = this.d;
        te2Var.e = this.e;
        te2Var.f = this.f;
        te2Var.h = this.h;
        te2Var.i = this.i;
        te2Var.j = this.k;
        te2Var.k = this.l;
        te2Var.l = this.m;
        te2Var.m = this.n;
        te2Var.n = this.o;
        te2Var.o = this.p;
        te2Var.p = this.q;
        te2Var.q = this.r;
        te2Var.r = this.s;
        te2Var.s = this.t;
        te2Var.t = this.u;
        te2Var.u = this.v;
        te2Var.v = this.w;
        te2Var.w = this.x;
        te2Var.x = this.y;
        te2Var.y = this.z;
        te2Var.z = this.A;
        te2Var.A = this.B;
        te2Var.B = this.C;
        te2Var.C = this.D;
        te2Var.D = this.E;
        te2Var.E = this.F;
        te2Var.F = this.G;
        te2Var.G = this.H;
        te2Var.H = this.I;
        te2Var.I = this.J;
        te2Var.J = this.K;
        te2Var.K = this.L;
        te2Var.L = this.M;
        te2Var.M = this.N;
        te2Var.N = this.O;
        return te2Var;
    }

    public final boolean b(ue2 ue2Var) {
        List list = this.q;
        if (list.size() != ue2Var.q.size()) {
            return false;
        }
        for (int i = 0; i < list.size(); i++) {
            if (!Arrays.equals((byte[]) list.get(i), (byte[]) ue2Var.q.get(i))) {
                return false;
            }
        }
        return true;
    }

    public final ue2 d(ue2 ue2Var) {
        String str;
        String str2;
        int i;
        int i2;
        if (this == ue2Var) {
            return this;
        }
        int i3 = je4.i(this.n);
        String str3 = ue2Var.a;
        e33 e33Var = ue2Var.c;
        int i4 = ue2Var.M;
        int i5 = ue2Var.N;
        String str4 = ue2Var.b;
        if (str4 == null) {
            str4 = this.b;
        }
        if (e33Var.isEmpty()) {
            e33Var = this.c;
        }
        if ((i3 != 3 && i3 != 1) || (str = ue2Var.d) == null) {
            str = this.d;
        }
        int i6 = this.h;
        if (i6 == -1) {
            i6 = ue2Var.h;
        }
        int i7 = this.i;
        if (i7 == -1) {
            i7 = ue2Var.i;
        }
        String str5 = this.k;
        if (str5 == null) {
            String strV = sq7.v(i3, ue2Var.k);
            if (sq7.Z(strV).length == 1) {
                str5 = strV;
            }
        }
        jd4 jd4VarB = ue2Var.l;
        jd4 jd4Var = this.l;
        if (jd4Var != null) {
            jd4VarB = jd4Var.b(jd4VarB);
        }
        float f = this.y;
        if (f == -1.0f && i3 == 2) {
            f = ue2Var.y;
        }
        int i8 = this.e | ue2Var.e;
        int i9 = this.f | ue2Var.f;
        rm1 rm1Var = ue2Var.r;
        ArrayList arrayList = new ArrayList();
        e33 e33Var2 = e33Var;
        if (rm1Var != null) {
            String str6 = rm1Var.z;
            qm1[] qm1VarArr = rm1Var.x;
            int length = qm1VarArr.length;
            int i10 = 0;
            while (i10 < length) {
                int i11 = i10;
                qm1 qm1Var = qm1VarArr[i11];
                int i12 = length;
                if (qm1Var.B != null) {
                    arrayList.add(qm1Var);
                }
                i10 = i11 + 1;
                length = i12;
            }
            str2 = str6;
        } else {
            str2 = null;
        }
        rm1 rm1Var2 = this.r;
        if (rm1Var2 != null) {
            if (str2 == null) {
                str2 = rm1Var2.z;
            }
            int size = arrayList.size();
            qm1[] qm1VarArr2 = rm1Var2.x;
            String str7 = str2;
            int length2 = qm1VarArr2.length;
            int i13 = 0;
            while (i13 < length2) {
                int i14 = i13;
                qm1 qm1Var2 = qm1VarArr2[i14];
                int i15 = length2;
                if (qm1Var2.B != null) {
                    UUID uuid = qm1Var2.y;
                    i2 = i5;
                    int i16 = 0;
                    while (true) {
                        if (i16 >= size) {
                            i = size;
                            arrayList.add(qm1Var2);
                            break;
                        }
                        i = size;
                        if (((qm1) arrayList.get(i16)).y.equals(uuid)) {
                            break;
                        }
                        i16++;
                        size = i;
                    }
                } else {
                    i = size;
                    i2 = i5;
                }
                i13 = i14 + 1;
                length2 = i15;
                i5 = i2;
                size = i;
            }
            str2 = str7;
        }
        int i17 = i5;
        rm1 rm1Var3 = arrayList.isEmpty() ? null : new rm1(str2, arrayList);
        te2 te2VarA = a();
        te2VarA.a = str3;
        te2VarA.b = str4;
        te2VarA.c = e33.k(e33Var2);
        te2VarA.d = str;
        te2VarA.e = i8;
        te2VarA.f = i9;
        te2VarA.h = i6;
        te2VarA.i = i7;
        te2VarA.j = str5;
        te2VarA.k = jd4VarB;
        te2VarA.q = rm1Var3;
        te2VarA.x = f;
        te2VarA.L = i4;
        te2VarA.M = i17;
        return new ue2(te2VarA);
    }

    public final boolean equals(Object obj) {
        int i;
        if (this == obj) {
            return true;
        }
        if (obj == null || ue2.class != obj.getClass()) {
            return false;
        }
        ue2 ue2Var = (ue2) obj;
        int i2 = this.P;
        return (i2 == 0 || (i = ue2Var.P) == 0 || i2 == i) && this.e == ue2Var.e && this.f == ue2Var.f && this.g == ue2Var.g && this.h == ue2Var.h && this.i == ue2Var.i && this.o == ue2Var.o && this.s == ue2Var.s && this.u == ue2Var.u && this.v == ue2Var.v && this.w == ue2Var.w && this.x == ue2Var.x && this.z == ue2Var.z && this.C == ue2Var.C && this.E == ue2Var.E && this.F == ue2Var.F && this.G == ue2Var.G && this.H == ue2Var.H && this.I == ue2Var.I && this.J == ue2Var.J && this.K == ue2Var.K && this.M == ue2Var.M && this.N == ue2Var.N && this.O == ue2Var.O && Float.compare(this.y, ue2Var.y) == 0 && Float.compare(this.A, ue2Var.A) == 0 && Objects.equals(this.a, ue2Var.a) && Objects.equals(this.b, ue2Var.b) && this.c.equals(ue2Var.c) && Objects.equals(this.k, ue2Var.k) && Objects.equals(this.m, ue2Var.m) && Objects.equals(this.n, ue2Var.n) && Objects.equals(this.d, ue2Var.d) && Arrays.equals(this.B, ue2Var.B) && Objects.equals(this.l, ue2Var.l) && Objects.equals(this.D, ue2Var.D) && Objects.equals(this.r, ue2Var.r) && b(ue2Var);
    }

    public final int hashCode() {
        if (this.P == 0) {
            String str = this.a;
            int iHashCode = (527 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.b;
            int iHashCode2 = (this.c.hashCode() + ((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31;
            String str3 = this.d;
            int iHashCode3 = (((((((((((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.e) * 31) + this.f) * 31) + this.g) * 31) + this.h) * 31) + this.i) * 31;
            String str4 = this.k;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            jd4 jd4Var = this.l;
            int iHashCode5 = (iHashCode4 + (jd4Var == null ? 0 : jd4Var.hashCode())) * 961;
            String str5 = this.m;
            int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.n;
            this.P = ((((((((((((((((((((((Float.floatToIntBits(this.A) + ((((Float.floatToIntBits(this.y) + ((((((((((((((iHashCode6 + (str6 != null ? str6.hashCode() : 0)) * 31) + this.o) * 31) + ((int) this.s)) * 31) + this.u) * 31) + this.v) * 31) + this.w) * 31) + this.x) * 31)) * 31) + this.z) * 31)) * 31) + this.C) * 31) + this.E) * 31) + this.F) * 31) + this.G) * 31) + this.H) * 31) + this.I) * 31) + this.J) * 31) + this.K) * 31) + this.M) * 31) + this.N) * 31) + this.O;
        }
        return this.P;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Format(");
        sb.append(this.a);
        sb.append(", ");
        sb.append(this.b);
        sb.append(", ");
        sb.append(this.m);
        sb.append(", ");
        sb.append(this.n);
        sb.append(", ");
        sb.append(this.k);
        sb.append(", ");
        sb.append(this.j);
        sb.append(", ");
        sb.append(this.d);
        sb.append(", [");
        sb.append(this.u);
        sb.append(", ");
        sb.append(this.v);
        sb.append(", ");
        sb.append(this.y);
        sb.append(", ");
        sb.append(this.D);
        sb.append("], [");
        sb.append(this.F);
        sb.append(", ");
        return dr0.l(sb, this.G, "])");
    }
}
