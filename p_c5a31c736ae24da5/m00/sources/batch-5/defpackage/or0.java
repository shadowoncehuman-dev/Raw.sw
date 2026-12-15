package defpackage;

import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class or0 {
    public int A;
    public float B;
    public final int[] C;
    public float D;
    public boolean E;
    public boolean F;
    public int G;
    public int H;
    public final sq0 I;
    public final sq0 J;
    public final sq0 K;
    public final sq0 L;
    public final sq0 M;
    public final sq0 N;
    public final sq0 O;
    public final sq0 P;
    public final sq0[] Q;
    public final ArrayList R;
    public final boolean[] S;
    public or0 T;
    public int U;
    public int V;
    public float W;
    public int X;
    public int Y;
    public int Z;
    public int a0;
    public je0 b;
    public int b0;
    public je0 c;
    public int c0;
    public float d0;
    public float e0;
    public View f0;
    public int g0;
    public String h0;
    public int i0;
    public String j;
    public int j0;
    public boolean k;
    public final float[] k0;
    public boolean l;
    public final or0[] l0;
    public boolean m;
    public final or0[] m0;
    public boolean n;
    public int n0;
    public int o;
    public int o0;
    public int p;
    public final int[] p0;
    public int q;
    public int r;
    public int s;
    public final int[] t;
    public int u;
    public int v;
    public float w;
    public int x;
    public int y;
    public float z;
    public boolean a = false;
    public ut2 d = null;
    public jt7 e = null;
    public final boolean[] f = {true, true};
    public boolean g = true;
    public int h = -1;
    public int i = -1;

    public or0() {
        new HashMap();
        this.k = false;
        this.l = false;
        this.m = false;
        this.n = false;
        this.o = -1;
        this.p = -1;
        this.q = 0;
        this.r = 0;
        this.s = 0;
        this.t = new int[2];
        this.u = 0;
        this.v = 0;
        this.w = 1.0f;
        this.x = 0;
        this.y = 0;
        this.z = 1.0f;
        this.A = -1;
        this.B = 1.0f;
        this.C = new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE};
        this.D = Float.NaN;
        this.E = false;
        this.F = false;
        this.G = 0;
        this.H = 0;
        sq0 sq0Var = new sq0(this, 2);
        this.I = sq0Var;
        sq0 sq0Var2 = new sq0(this, 3);
        this.J = sq0Var2;
        sq0 sq0Var3 = new sq0(this, 4);
        this.K = sq0Var3;
        sq0 sq0Var4 = new sq0(this, 5);
        this.L = sq0Var4;
        sq0 sq0Var5 = new sq0(this, 6);
        this.M = sq0Var5;
        sq0 sq0Var6 = new sq0(this, 8);
        this.N = sq0Var6;
        sq0 sq0Var7 = new sq0(this, 9);
        this.O = sq0Var7;
        sq0 sq0Var8 = new sq0(this, 7);
        this.P = sq0Var8;
        this.Q = new sq0[]{sq0Var, sq0Var3, sq0Var2, sq0Var4, sq0Var5, sq0Var8};
        ArrayList arrayList = new ArrayList();
        this.R = arrayList;
        this.S = new boolean[2];
        this.p0 = new int[]{1, 1};
        this.T = null;
        this.U = 0;
        this.V = 0;
        this.W = 0.0f;
        this.X = -1;
        this.Y = 0;
        this.Z = 0;
        this.a0 = 0;
        this.d0 = 0.5f;
        this.e0 = 0.5f;
        this.g0 = 0;
        this.h0 = null;
        this.i0 = 0;
        this.j0 = 0;
        this.k0 = new float[]{-1.0f, -1.0f};
        this.l0 = new or0[]{null, null};
        this.m0 = new or0[]{null, null};
        this.n0 = -1;
        this.o0 = -1;
        arrayList.add(sq0Var);
        arrayList.add(sq0Var2);
        arrayList.add(sq0Var3);
        arrayList.add(sq0Var4);
        arrayList.add(sq0Var6);
        arrayList.add(sq0Var7);
        arrayList.add(sq0Var8);
        arrayList.add(sq0Var5);
    }

    public static void G(int i, int i2, String str, StringBuilder sb) {
        if (i == i2) {
            return;
        }
        sb.append(str);
        sb.append(" :   ");
        sb.append(i);
        sb.append(",\n");
    }

    public static void H(StringBuilder sb, String str, float f, float f2) {
        if (f == f2) {
            return;
        }
        sb.append(str);
        sb.append(" :   ");
        sb.append(f);
        sb.append(",\n");
    }

    public static void o(StringBuilder sb, String str, int i, int i2, int i3, int i4, int i5, float f, int i6) {
        String str2;
        sb.append(str);
        sb.append(" :  {\n");
        if (i6 == 1) {
            str2 = "FIXED";
        } else if (i6 == 2) {
            str2 = "WRAP_CONTENT";
        } else if (i6 == 3) {
            str2 = "MATCH_CONSTRAINT";
        } else {
            if (i6 != 4) {
                throw null;
            }
            str2 = "MATCH_PARENT";
        }
        if (!"FIXED".equals(str2)) {
            dr0.s(sb, "      behavior", " :   ", str2, ",\n");
        }
        G(i, 0, "      size", sb);
        G(i2, 0, "      min", sb);
        G(i3, Integer.MAX_VALUE, "      max", sb);
        G(i4, 0, "      matchMin", sb);
        G(i5, 0, "      matchDef", sb);
        H(sb, "      matchPercent", f, 1.0f);
        sb.append("    },\n");
    }

    public static void p(StringBuilder sb, String str, sq0 sq0Var) {
        if (sq0Var.f == null) {
            return;
        }
        sb.append("    ");
        sb.append(str);
        sb.append(" : [ '");
        sb.append(sq0Var.f);
        sb.append("'");
        if (sq0Var.h != Integer.MIN_VALUE || sq0Var.g != 0) {
            sb.append(",");
            sb.append(sq0Var.g);
            if (sq0Var.h != Integer.MIN_VALUE) {
                sb.append(",");
                sb.append(sq0Var.h);
                sb.append(",");
            }
        }
        sb.append(" ] ,\n");
    }

    public boolean A() {
        if (this.k) {
            return true;
        }
        return this.I.c && this.K.c;
    }

    public boolean B() {
        if (this.l) {
            return true;
        }
        return this.J.c && this.L.c;
    }

    public void C() {
        this.I.j();
        this.J.j();
        this.K.j();
        this.L.j();
        this.M.j();
        this.N.j();
        this.O.j();
        this.P.j();
        this.T = null;
        this.D = Float.NaN;
        this.U = 0;
        this.V = 0;
        this.W = 0.0f;
        this.X = -1;
        this.Y = 0;
        this.Z = 0;
        this.a0 = 0;
        this.b0 = 0;
        this.c0 = 0;
        this.d0 = 0.5f;
        this.e0 = 0.5f;
        int[] iArr = this.p0;
        iArr[0] = 1;
        iArr[1] = 1;
        this.f0 = null;
        this.g0 = 0;
        this.i0 = 0;
        this.j0 = 0;
        float[] fArr = this.k0;
        fArr[0] = -1.0f;
        fArr[1] = -1.0f;
        this.o = -1;
        this.p = -1;
        int[] iArr2 = this.C;
        iArr2[0] = Integer.MAX_VALUE;
        iArr2[1] = Integer.MAX_VALUE;
        this.r = 0;
        this.s = 0;
        this.w = 1.0f;
        this.z = 1.0f;
        this.v = Integer.MAX_VALUE;
        this.y = Integer.MAX_VALUE;
        this.u = 0;
        this.x = 0;
        this.A = -1;
        this.B = 1.0f;
        boolean[] zArr = this.f;
        zArr[0] = true;
        zArr[1] = true;
        this.F = false;
        boolean[] zArr2 = this.S;
        zArr2[0] = false;
        zArr2[1] = false;
        this.g = true;
        int[] iArr3 = this.t;
        iArr3[0] = 0;
        iArr3[1] = 0;
        this.h = -1;
        this.i = -1;
    }

    public final void D() {
        or0 or0Var = this.T;
        if (or0Var != null && (or0Var instanceof pr0)) {
            ((pr0) or0Var).getClass();
        }
        ArrayList arrayList = this.R;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((sq0) arrayList.get(i)).j();
        }
    }

    public final void E() {
        this.k = false;
        this.l = false;
        this.m = false;
        this.n = false;
        ArrayList arrayList = this.R;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            sq0 sq0Var = (sq0) arrayList.get(i);
            sq0Var.c = false;
            sq0Var.b = 0;
        }
    }

    public void F(n21 n21Var) {
        this.I.k();
        this.J.k();
        this.K.k();
        this.L.k();
        this.M.k();
        this.P.k();
        this.N.k();
        this.O.k();
    }

    public final void I(int i) {
        this.a0 = i;
        this.E = i > 0;
    }

    public final void J(int i, int i2) {
        if (this.k) {
            return;
        }
        this.I.l(i);
        this.K.l(i2);
        this.Y = i;
        this.U = i2 - i;
        this.k = true;
    }

    public final void K(int i, int i2) {
        if (this.l) {
            return;
        }
        this.J.l(i);
        this.L.l(i2);
        this.Z = i;
        this.V = i2 - i;
        if (this.E) {
            this.M.l(i + this.a0);
        }
        this.l = true;
    }

    public final void L(int i) {
        this.V = i;
        int i2 = this.c0;
        if (i < i2) {
            this.V = i2;
        }
    }

    public final void M(int i) {
        this.p0[0] = i;
    }

    public final void N(int i) {
        this.p0[1] = i;
    }

    public final void O(int i) {
        this.U = i;
        int i2 = this.b0;
        if (i < i2) {
            this.U = i2;
        }
    }

    public void P(boolean z, boolean z2) {
        int i;
        int i2;
        ut2 ut2Var = this.d;
        boolean z3 = z & ((w28) ut2Var).g;
        jt7 jt7Var = this.e;
        boolean z4 = z2 & ((w28) jt7Var).g;
        int i3 = ((w28) ut2Var).h.g;
        int i4 = ((w28) jt7Var).h.g;
        int i5 = ((w28) ut2Var).i.g;
        int i6 = ((w28) jt7Var).i.g;
        int i7 = i6 - i4;
        if (i5 - i3 < 0 || i7 < 0 || i3 == Integer.MIN_VALUE || i3 == Integer.MAX_VALUE || i4 == Integer.MIN_VALUE || i4 == Integer.MAX_VALUE || i5 == Integer.MIN_VALUE || i5 == Integer.MAX_VALUE || i6 == Integer.MIN_VALUE || i6 == Integer.MAX_VALUE) {
            i5 = 0;
            i6 = 0;
            i3 = 0;
            i4 = 0;
        }
        int i8 = i5 - i3;
        int i9 = i6 - i4;
        if (z3) {
            this.Y = i3;
        }
        if (z4) {
            this.Z = i4;
        }
        if (this.g0 == 8) {
            this.U = 0;
            this.V = 0;
            return;
        }
        int[] iArr = this.p0;
        if (z3) {
            if (iArr[0] == 1 && i8 < (i2 = this.U)) {
                i8 = i2;
            }
            this.U = i8;
            int i10 = this.b0;
            if (i8 < i10) {
                this.U = i10;
            }
        }
        if (z4) {
            if (iArr[1] == 1 && i9 < (i = this.V)) {
                i9 = i;
            }
            this.V = i9;
            int i11 = this.c0;
            if (i9 < i11) {
                this.V = i11;
            }
        }
    }

    public void Q(as3 as3Var, boolean z) {
        int i;
        int i2;
        jt7 jt7Var;
        ut2 ut2Var;
        as3Var.getClass();
        int iN = as3.n(this.I);
        int iN2 = as3.n(this.J);
        int iN3 = as3.n(this.K);
        int iN4 = as3.n(this.L);
        if (z && (ut2Var = this.d) != null) {
            ee1 ee1Var = ((w28) ut2Var).h;
            if (ee1Var.j) {
                ee1 ee1Var2 = ((w28) ut2Var).i;
                if (ee1Var2.j) {
                    iN = ee1Var.g;
                    iN3 = ee1Var2.g;
                }
            }
        }
        if (z && (jt7Var = this.e) != null) {
            ee1 ee1Var3 = ((w28) jt7Var).h;
            if (ee1Var3.j) {
                ee1 ee1Var4 = ((w28) jt7Var).i;
                if (ee1Var4.j) {
                    iN2 = ee1Var3.g;
                    iN4 = ee1Var4.g;
                }
            }
        }
        int i3 = iN4 - iN2;
        if (iN3 - iN < 0 || i3 < 0 || iN == Integer.MIN_VALUE || iN == Integer.MAX_VALUE || iN2 == Integer.MIN_VALUE || iN2 == Integer.MAX_VALUE || iN3 == Integer.MIN_VALUE || iN3 == Integer.MAX_VALUE || iN4 == Integer.MIN_VALUE || iN4 == Integer.MAX_VALUE) {
            iN = 0;
            iN2 = 0;
            iN3 = 0;
            iN4 = 0;
        }
        int i4 = iN3 - iN;
        int i5 = iN4 - iN2;
        this.Y = iN;
        this.Z = iN2;
        if (this.g0 == 8) {
            this.U = 0;
            this.V = 0;
            return;
        }
        int[] iArr = this.p0;
        int i6 = iArr[0];
        if (i6 == 1 && i4 < (i2 = this.U)) {
            i4 = i2;
        }
        if (iArr[1] == 1 && i5 < (i = this.V)) {
            i5 = i;
        }
        this.U = i4;
        this.V = i5;
        int i7 = this.c0;
        if (i5 < i7) {
            this.V = i7;
        }
        int i8 = this.b0;
        if (i4 < i8) {
            this.U = i8;
        }
        int i9 = this.v;
        if (i9 > 0 && i6 == 3) {
            this.U = Math.min(this.U, i9);
        }
        int i10 = this.y;
        if (i10 > 0 && iArr[1] == 3) {
            this.V = Math.min(this.V, i10);
        }
        int i11 = this.U;
        if (i4 != i11) {
            this.h = i11;
        }
        int i12 = this.V;
        if (i5 != i12) {
            this.i = i12;
        }
    }

    public final void a(pr0 pr0Var, as3 as3Var, HashSet hashSet, int i, boolean z) {
        if (z) {
            if (!hashSet.contains(this)) {
                return;
            }
            tn2.d(pr0Var, as3Var, this);
            hashSet.remove(this);
            b(as3Var, pr0Var.W(64));
        }
        if (i == 0) {
            HashSet hashSet2 = this.I.a;
            if (hashSet2 != null) {
                Iterator it = hashSet2.iterator();
                while (it.hasNext()) {
                    ((sq0) it.next()).d.a(pr0Var, as3Var, hashSet, i, true);
                }
            }
            HashSet hashSet3 = this.K.a;
            if (hashSet3 != null) {
                Iterator it2 = hashSet3.iterator();
                while (it2.hasNext()) {
                    ((sq0) it2.next()).d.a(pr0Var, as3Var, hashSet, i, true);
                }
                return;
            }
            return;
        }
        HashSet hashSet4 = this.J.a;
        if (hashSet4 != null) {
            Iterator it3 = hashSet4.iterator();
            while (it3.hasNext()) {
                ((sq0) it3.next()).d.a(pr0Var, as3Var, hashSet, i, true);
            }
        }
        HashSet hashSet5 = this.L.a;
        if (hashSet5 != null) {
            Iterator it4 = hashSet5.iterator();
            while (it4.hasNext()) {
                ((sq0) it4.next()).d.a(pr0Var, as3Var, hashSet, i, true);
            }
        }
        HashSet hashSet6 = this.M.a;
        if (hashSet6 != null) {
            Iterator it5 = hashSet6.iterator();
            while (it5.hasNext()) {
                ((sq0) it5.next()).d.a(pr0Var, as3Var, hashSet, i, true);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:121:0x0204 */
    /* JADX WARN: Code duplicated, block: B:125:0x020c */
    /* JADX WARN: Code duplicated, block: B:128:0x0215 */
    /* JADX WARN: Code duplicated, block: B:130:0x021b */
    /* JADX WARN: Code duplicated, block: B:131:0x0226 */
    /* JADX WARN: Code duplicated, block: B:134:0x0232 */
    /* JADX WARN: Code duplicated, block: B:135:0x023b */
    /* JADX WARN: Code duplicated, block: B:145:0x0261 */
    /* JADX WARN: Code duplicated, block: B:157:0x028b */
    /* JADX WARN: Code duplicated, block: B:161:0x029a */
    /* JADX WARN: Code duplicated, block: B:164:0x02a3 */
    /* JADX WARN: Code duplicated, block: B:165:0x02a6 */
    /* JADX WARN: Code duplicated, block: B:168:0x02b5 */
    /* JADX WARN: Code duplicated, block: B:170:0x02bc */
    /* JADX WARN: Code duplicated, block: B:173:0x02c3 */
    /* JADX WARN: Code duplicated, block: B:174:0x02c6 */
    /* JADX WARN: Code duplicated, block: B:177:0x02e4 */
    /* JADX WARN: Code duplicated, block: B:179:0x02ec */
    /* JADX WARN: Code duplicated, block: B:183:0x02f3 */
    /* JADX WARN: Code duplicated, block: B:187:0x02fd */
    /* JADX WARN: Code duplicated, block: B:249:0x03ae */
    /* JADX WARN: Code duplicated, block: B:24:0x0062 */
    /* JADX WARN: Code duplicated, block: B:250:0x03b0 */
    /* JADX WARN: Code duplicated, block: B:255:0x03c7 */
    /* JADX WARN: Code duplicated, block: B:257:0x03cf */
    /* JADX WARN: Code duplicated, block: B:258:0x03d1 */
    /* JADX WARN: Code duplicated, block: B:268:0x03f5 */
    /* JADX WARN: Code duplicated, block: B:26:0x006e */
    /* JADX WARN: Code duplicated, block: B:272:0x040d */
    /* JADX WARN: Code duplicated, block: B:274:0x0412 */
    /* JADX WARN: Code duplicated, block: B:276:0x0416 */
    /* JADX WARN: Code duplicated, block: B:279:0x041a */
    /* JADX WARN: Code duplicated, block: B:284:0x0426 */
    /* JADX WARN: Code duplicated, block: B:287:0x042e */
    /* JADX WARN: Code duplicated, block: B:290:0x0434 */
    /* JADX WARN: Code duplicated, block: B:292:0x0437 */
    /* JADX WARN: Code duplicated, block: B:295:0x0453 */
    /* JADX WARN: Code duplicated, block: B:314:0x049a */
    /* JADX WARN: Code duplicated, block: B:330:0x0537 */
    /* JADX WARN: Code duplicated, block: B:346:0x058a */
    /* JADX WARN: Code duplicated, block: B:349:0x059c */
    /* JADX WARN: Code duplicated, block: B:352:0x05a0 */
    /* JADX WARN: Code duplicated, block: B:374:0x05d5 */
    /* JADX WARN: Code duplicated, block: B:376:0x05db */
    /* JADX WARN: Code duplicated, block: B:378:0x05ed */
    /* JADX WARN: Code duplicated, block: B:380:0x05f9 */
    /* JADX WARN: Code duplicated, block: B:382:0x05fd */
    /* JADX WARN: Code duplicated, block: B:383:0x0605 */
    /* JADX WARN: Code duplicated, block: B:389:0x0661 */
    /* JADX WARN: Code duplicated, block: B:38:0x0092 */
    /* JADX WARN: Code duplicated, block: B:391:0x0667 */
    /* JADX WARN: Code duplicated, block: B:393:0x0670 */
    /* JADX WARN: Code duplicated, block: B:394:0x0697 */
    /* JADX WARN: Code duplicated, block: B:397:0x06c3 */
    /* JADX WARN: Code duplicated, block: B:400:0x0089 */
    /* JADX WARN: Code duplicated, block: B:43:0x009c */
    /* JADX WARN: Code duplicated, block: B:44:0x009e */
    /* JADX WARN: Code duplicated, block: B:46:0x00ad */
    /* JADX WARN: Code duplicated, block: B:50:0x00b7 */
    /* JADX WARN: Code duplicated, block: B:54:0x00cf */
    /* JADX WARN: Code duplicated, block: B:57:0x00da */
    /* JADX WARN: Code duplicated, block: B:61:0x00f2 */
    /* JADX WARN: Code duplicated, block: B:64:0x00fd */
    /* JADX WARN: Code duplicated, block: B:67:0x010f */
    /* JADX WARN: Code duplicated, block: B:71:0x011f */
    /* JADX WARN: Code duplicated, block: B:75:0x0129 */
    /* JADX WARN: Code duplicated, block: B:79:0x0141 */
    /* JADX WARN: Code duplicated, block: B:82:0x014c */
    /* JADX WARN: Code duplicated, block: B:86:0x0164 */
    /* JADX WARN: Code duplicated, block: B:89:0x016f */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v8, types: [boolean] */
    /* JADX WARN: Type inference failed for: r17v10, types: [boolean] */
    /* JADX WARN: Type inference failed for: r17v9, types: [boolean] */
    /* JADX WARN: Type inference failed for: r18v25 */
    /* JADX WARN: Type inference failed for: r18v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r18v7 */
    /* JADX WARN: Type inference failed for: r27v3 */
    /* JADX WARN: Type inference failed for: r27v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r27v6 */
    /* JADX WARN: Type inference failed for: r27v7 */
    /* JADX WARN: Type inference failed for: r27v8 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v15, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r4v24, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v25, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v44 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r58v0, types: [or0] */
    public void b(as3 as3Var, boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        boolean[] zArr;
        int i5;
        int i6;
        boolean z2;
        HashSet hashSet;
        or0 or0Var;
        pr0 pr0Var;
        WeakReference weakReference;
        WeakReference weakReference2;
        or0 or0Var2;
        pr0 pr0Var2;
        WeakReference weakReference3;
        WeakReference weakReference4;
        boolean[] zArr2;
        sq0 sq0Var;
        boolean[] zArr3;
        boolean z3;
        boolean z4;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int[] iArr;
        int i12;
        int i13;
        boolean z5;
        int i14;
        boolean z6;
        float f;
        int i15;
        int i16;
        sq0 sq0Var2;
        int i17;
        int i18;
        int i19;
        boolean z7;
        int i20;
        boolean z8;
        boolean z9;
        sq0 sq0Var3;
        int i21;
        boolean z10;
        ?? r3;
        ?? r4;
        int i22;
        ts6 ts6Var;
        ts6 ts6Var2;
        ts6 ts6Var3;
        int i23;
        int i24;
        boolean z11;
        int i25;
        int i26;
        float f2;
        sq0 sq0Var4;
        ?? r27;
        jt7 jt7Var;
        boolean z12;
        ut2 ut2Var;
        int i27;
        int i28;
        boolean zX;
        boolean zY;
        ut2 ut2Var2;
        jt7 jt7Var2;
        boolean z13;
        ArrayList arrayList;
        int size;
        int i29;
        HashSet hashSet2;
        as3 as3Var2 = as3Var;
        sq0 sq0Var5 = this.I;
        ts6 ts6VarK = as3Var2.k(sq0Var5);
        sq0 sq0Var6 = this.K;
        ts6 ts6VarK2 = as3Var2.k(sq0Var6);
        sq0 sq0Var7 = this.J;
        ts6 ts6VarK3 = as3Var2.k(sq0Var7);
        sq0 sq0Var8 = this.L;
        ts6 ts6VarK4 = as3Var2.k(sq0Var8);
        sq0 sq0Var9 = this.M;
        ts6 ts6VarK5 = as3Var2.k(sq0Var9);
        or0 or0Var3 = this.T;
        if (or0Var3 != null) {
            int[] iArr2 = or0Var3.p0;
            i = 0;
            i3 = iArr2[0] == 2 ? 1 : 0;
            int i30 = iArr2[1] == 2 ? 1 : 0;
            int i31 = this.q;
            if (i31 != 1) {
                if (i31 == 2) {
                    i3 = 0;
                } else if (i31 != 3) {
                }
                i2 = i30;
            } else {
                i2 = 0;
            }
            i4 = this.g0;
            zArr = this.S;
            i5 = i2;
            if (i4 == 8) {
                arrayList = this.R;
                size = arrayList.size();
                i6 = i3;
                i29 = i;
                while (true) {
                    if (i29 < size) {
                        if (!zArr[i] || zArr[1]) {
                            break;
                            break;
                        }
                        return;
                    }
                    int i32 = size;
                    hashSet2 = ((sq0) arrayList.get(i29)).a;
                    if (hashSet2 != null && hashSet2.size() > 0) {
                        break;
                    }
                    i29++;
                    size = i32;
                }
            } else {
                i6 = i3;
            }
            z2 = this.k;
            if (z2 || this.l) {
                if (z2) {
                    as3Var2.d(ts6VarK, this.Y);
                    as3Var2.d(ts6VarK2, this.Y + this.U);
                    if (i6 != 0 && (or0Var2 = this.T) != null) {
                        pr0Var2 = (pr0) or0Var2;
                        weakReference3 = pr0Var2.H0;
                        if (weakReference3 != null || weakReference3.get() == null || sq0Var5.d() > ((sq0) pr0Var2.H0.get()).d()) {
                            pr0Var2.H0 = new WeakReference(sq0Var5);
                        }
                        weakReference4 = pr0Var2.J0;
                        if (weakReference4 != null || weakReference4.get() == null || sq0Var6.d() > ((sq0) pr0Var2.J0.get()).d()) {
                            pr0Var2.J0 = new WeakReference(sq0Var6);
                        }
                    }
                }
                if (this.l) {
                    as3Var2.d(ts6VarK3, this.Z);
                    as3Var2.d(ts6VarK4, this.Z + this.V);
                    hashSet = sq0Var9.a;
                    if (hashSet != null && hashSet.size() > 0) {
                        as3Var2.d(ts6VarK5, this.Z + this.a0);
                    }
                    if (i5 != 0 && (or0Var = this.T) != null) {
                        pr0Var = (pr0) or0Var;
                        weakReference = pr0Var.G0;
                        if (weakReference != null || weakReference.get() == null || sq0Var7.d() > ((sq0) pr0Var.G0.get()).d()) {
                            pr0Var.G0 = new WeakReference(sq0Var7);
                        }
                        weakReference2 = pr0Var.I0;
                        if (weakReference2 != null || weakReference2.get() == null || sq0Var8.d() > ((sq0) pr0Var.I0.get()).d()) {
                            pr0Var.I0 = new WeakReference(sq0Var8);
                        }
                    }
                }
                if (this.k && this.l) {
                    ?? r12 = i;
                    this.k = r12;
                    this.l = r12;
                    return;
                }
            }
            zArr2 = this.f;
            if (z || (ut2Var2 = this.d) == null || (jt7Var2 = this.e) == null) {
                sq0Var = sq0Var9;
                zArr3 = zArr2;
            } else {
                sq0Var = sq0Var9;
                ee1 ee1Var = ((w28) ut2Var2).h;
                zArr3 = zArr2;
                if (ee1Var.j && ((w28) ut2Var2).i.j && ((w28) jt7Var2).h.j && ((w28) jt7Var2).i.j) {
                    as3Var2.d(ts6VarK, ee1Var.g);
                    as3Var2.d(ts6VarK2, ((w28) this.d).i.g);
                    as3Var2.d(ts6VarK3, ((w28) this.e).h.g);
                    as3Var2.d(ts6VarK4, ((w28) this.e).i.g);
                    as3Var2.d(ts6VarK5, this.e.k.g);
                    if (this.T == null) {
                        z13 = false;
                    } else {
                        if (i6 != 0 && zArr3[0] && !x()) {
                            as3Var2.f(as3Var2.k(this.T.K), ts6VarK2, 0, 8);
                        }
                        if (i5 == 0 || !zArr3[1] || y()) {
                            z13 = false;
                        } else {
                            z13 = false;
                            as3Var2.f(as3Var2.k(this.T.L), ts6VarK4, 0, 8);
                        }
                    }
                    this.k = z13;
                    this.l = z13;
                    return;
                }
            }
            if (this.T != null) {
                if (w(0)) {
                    ((pr0) this.T).R(this, 0);
                    zX = true;
                } else {
                    zX = x();
                }
                if (w(1)) {
                    ((pr0) this.T).R(this, 1);
                    zY = true;
                } else {
                    zY = y();
                }
                if (zX && i6 != 0 && this.g0 != 8 && sq0Var5.f == null && sq0Var6.f == null) {
                    as3Var2.f(as3Var2.k(this.T.K), ts6VarK2, 0, 1);
                }
                if (!zY && i5 != 0 && this.g0 != 8 && sq0Var7.f == null && sq0Var8.f == null && sq0Var == null) {
                    as3Var2.f(as3Var2.k(this.T.L), ts6VarK4, 0, 1);
                }
                z4 = zY;
                z3 = zX;
            } else {
                sq0Var5 = sq0Var5;
                z3 = false;
                z4 = false;
            }
            i7 = this.U;
            i8 = this.b0;
            if (i7 >= i8) {
                i8 = i7;
            }
            i9 = this.V;
            i10 = this.c0;
            if (i9 < i10) {
                i11 = i10;
            } else {
                i11 = i9;
            }
            iArr = this.p0;
            i12 = iArr[0];
            i13 = i2;
            if (i12 != 3) {
                z5 = true;
            } else {
                z5 = false;
            }
            i14 = iArr[1];
            if (i14 != 3) {
                z6 = true;
            } else {
                z6 = false;
            }
            int i33 = this.X;
            this.A = i33;
            f = this.W;
            this.B = f;
            i15 = this.r;
            i16 = this.s;
            if (f > 0.0f) {
                sq0Var2 = sq0Var8;
                if (this.g0 != 8) {
                    if (i12 == 3 || i15 != 0) {
                        i18 = i15;
                    } else {
                        i18 = 3;
                    }
                    if (i14 == 3 || i16 != 0) {
                        i28 = i16;
                    } else {
                        i28 = 3;
                    }
                    if (i12 == 3 || i14 != 3 || i18 != 3 || i28 != 3) {
                        if (i12 != 3 && i18 == 3) {
                            this.A = 0;
                            i8 = (int) (f * i9);
                            if (i14 != 3) {
                                sq0Var = sq0Var;
                                i17 = i11;
                                i18 = 4;
                                z7 = false;
                            }
                            i19 = i28;
                            int[] iArr3 = this.t;
                            iArr3[0] = i18;
                            iArr3[1] = i19;
                            if (z7) {
                                int i34 = this.A;
                                i20 = -1;
                                if (i34 != 0) {
                                }
                                if (z7) {
                                    z8 = false;
                                } else {
                                    z8 = false;
                                }
                                if (iArr[0] == 2) {
                                    z9 = false;
                                } else {
                                    z9 = false;
                                }
                                if (z9) {
                                    i8 = 0;
                                }
                                sq0Var3 = this.P;
                                boolean z14 = !sq0Var3.h();
                                char c = '\b';
                                boolean z15 = zArr[0];
                                boolean z16 = zArr[1];
                                i21 = this.o;
                                int[] iArr4 = this.C;
                                if (i21 != 2) {
                                    z10 = z3;
                                    r3 = i6;
                                    r4 = i13;
                                    i22 = i18;
                                } else {
                                    z10 = z3;
                                    r3 = i6;
                                    r4 = i13;
                                    i22 = i18;
                                }
                                if (z) {
                                    ts6Var = ts6VarK3;
                                    ts6Var2 = ts6VarK4;
                                    ts6Var3 = ts6VarK5;
                                    i23 = 0;
                                    i24 = 8;
                                    z11 = true;
                                    i25 = 1;
                                } else {
                                    ts6Var = ts6VarK3;
                                    ts6Var2 = ts6VarK4;
                                    ts6Var3 = ts6VarK5;
                                    i23 = 0;
                                    i24 = 8;
                                    z11 = true;
                                    i25 = 1;
                                }
                                if (this.p == 2) {
                                    i25 = i23;
                                }
                                if (i25 == 0) {
                                }
                                if (z7) {
                                    i26 = this.A;
                                    f2 = this.B;
                                    if (i26 == 1) {
                                        sk skVarL = as3Var2.l();
                                        skVarL.d.g(ts6Var2, -1.0f);
                                        skVarL.d.g(ts6Var, 1.0f);
                                        skVarL.d.g(ts6VarK2, f2);
                                        skVarL.d.g(ts6VarK, -f2);
                                        as3Var2.c(skVarL);
                                    } else {
                                        sk skVarL2 = as3Var2.l();
                                        skVarL2.d.g(ts6VarK2, -1.0f);
                                        skVarL2.d.g(ts6VarK, 1.0f);
                                        skVarL2.d.g(ts6Var2, f2);
                                        skVarL2.d.g(ts6Var, -f2);
                                        as3Var2.c(skVarL2);
                                    }
                                }
                                if (sq0Var3.h()) {
                                    or0 or0Var4 = sq0Var3.f.d;
                                    float radians = (float) Math.toRadians(this.D + 90.0f);
                                    int iE = sq0Var3.e();
                                    ts6 ts6VarK6 = as3Var2.k(i(2));
                                    ts6 ts6VarK7 = as3Var2.k(i(3));
                                    ts6 ts6VarK8 = as3Var2.k(i(4));
                                    ts6 ts6VarK9 = as3Var2.k(i(5));
                                    ts6 ts6VarK10 = as3Var2.k(or0Var4.i(2));
                                    ts6 ts6VarK11 = as3Var2.k(or0Var4.i(3));
                                    ts6 ts6VarK12 = as3Var2.k(or0Var4.i(4));
                                    ts6 ts6VarK13 = as3Var2.k(or0Var4.i(5));
                                    sk skVarL3 = as3Var2.l();
                                    double d = radians;
                                    double dSin = Math.sin(d);
                                    double d2 = iE;
                                    skVarL3.d.g(ts6VarK11, 0.5f);
                                    skVarL3.d.g(ts6VarK13, 0.5f);
                                    skVarL3.d.g(ts6VarK7, -0.5f);
                                    skVarL3.d.g(ts6VarK9, -0.5f);
                                    skVarL3.b = -((float) (dSin * d2));
                                    as3Var2.c(skVarL3);
                                    sk skVarL4 = as3Var2.l();
                                    float fCos = (float) (Math.cos(d) * d2);
                                    skVarL4.d.g(ts6VarK10, 0.5f);
                                    skVarL4.d.g(ts6VarK12, 0.5f);
                                    skVarL4.d.g(ts6VarK6, -0.5f);
                                    skVarL4.d.g(ts6VarK8, -0.5f);
                                    skVarL4.b = -fCos;
                                    as3Var2.c(skVarL4);
                                }
                                this.k = false;
                                this.l = false;
                            }
                            i20 = -1;
                            if (z7) {
                                z8 = false;
                            } else {
                                z8 = false;
                            }
                            if (iArr[0] == 2) {
                                z9 = false;
                            } else {
                                z9 = false;
                            }
                            if (z9) {
                                i8 = 0;
                            }
                            sq0Var3 = this.P;
                            boolean z17 = !sq0Var3.h();
                            char c2 = '\b';
                            boolean z18 = zArr[0];
                            boolean z19 = zArr[1];
                            i21 = this.o;
                            int[] iArr5 = this.C;
                            if (i21 != 2) {
                                z10 = z3;
                                r3 = i6;
                                r4 = i13;
                                i22 = i18;
                            } else {
                                z10 = z3;
                                r3 = i6;
                                r4 = i13;
                                i22 = i18;
                            }
                            if (z) {
                                ts6Var = ts6VarK3;
                                ts6Var2 = ts6VarK4;
                                ts6Var3 = ts6VarK5;
                                i23 = 0;
                                i24 = 8;
                                z11 = true;
                                i25 = 1;
                            } else {
                                ts6Var = ts6VarK3;
                                ts6Var2 = ts6VarK4;
                                ts6Var3 = ts6VarK5;
                                i23 = 0;
                                i24 = 8;
                                z11 = true;
                                i25 = 1;
                            }
                            if (this.p == 2) {
                                i25 = i23;
                            }
                            if (i25 == 0) {
                            }
                            if (z7) {
                                i26 = this.A;
                                f2 = this.B;
                                if (i26 == 1) {
                                    sk skVarL5 = as3Var2.l();
                                    skVarL5.d.g(ts6Var2, -1.0f);
                                    skVarL5.d.g(ts6Var, 1.0f);
                                    skVarL5.d.g(ts6VarK2, f2);
                                    skVarL5.d.g(ts6VarK, -f2);
                                    as3Var2.c(skVarL5);
                                } else {
                                    sk skVarL6 = as3Var2.l();
                                    skVarL6.d.g(ts6VarK2, -1.0f);
                                    skVarL6.d.g(ts6VarK, 1.0f);
                                    skVarL6.d.g(ts6Var2, f2);
                                    skVarL6.d.g(ts6Var, -f2);
                                    as3Var2.c(skVarL6);
                                }
                            }
                            if (sq0Var3.h()) {
                                or0 or0Var5 = sq0Var3.f.d;
                                float radians2 = (float) Math.toRadians(this.D + 90.0f);
                                int iE2 = sq0Var3.e();
                                ts6 ts6VarK14 = as3Var2.k(i(2));
                                ts6 ts6VarK15 = as3Var2.k(i(3));
                                ts6 ts6VarK16 = as3Var2.k(i(4));
                                ts6 ts6VarK17 = as3Var2.k(i(5));
                                ts6 ts6VarK18 = as3Var2.k(or0Var5.i(2));
                                ts6 ts6VarK19 = as3Var2.k(or0Var5.i(3));
                                ts6 ts6VarK110 = as3Var2.k(or0Var5.i(4));
                                ts6 ts6VarK111 = as3Var2.k(or0Var5.i(5));
                                sk skVarL7 = as3Var2.l();
                                double d3 = radians2;
                                double dSin2 = Math.sin(d3);
                                double d4 = iE2;
                                skVarL7.d.g(ts6VarK19, 0.5f);
                                skVarL7.d.g(ts6VarK111, 0.5f);
                                skVarL7.d.g(ts6VarK15, -0.5f);
                                skVarL7.d.g(ts6VarK17, -0.5f);
                                skVarL7.b = -((float) (dSin2 * d4));
                                as3Var2.c(skVarL7);
                                sk skVarL8 = as3Var2.l();
                                float fCos2 = (float) (Math.cos(d3) * d4);
                                skVarL8.d.g(ts6VarK18, 0.5f);
                                skVarL8.d.g(ts6VarK110, 0.5f);
                                skVarL8.d.g(ts6VarK14, -0.5f);
                                skVarL8.d.g(ts6VarK16, -0.5f);
                                skVarL8.b = -fCos2;
                                as3Var2.c(skVarL8);
                            }
                            this.k = false;
                            this.l = false;
                        }
                        if (i14 != 3 && i28 == 3) {
                            this.A = 1;
                            if (i33 == -1) {
                                this.B = 1.0f / f;
                            }
                            i17 = (int) (this.B * i7);
                            if (i12 != 3) {
                                i18 = i18;
                                i19 = 4;
                            }
                        }
                        z7 = true;
                        i19 = i28;
                        int[] iArr6 = this.t;
                        iArr6[0] = i18;
                        iArr6[1] = i19;
                        if (z7) {
                            int i35 = this.A;
                            i20 = -1;
                            boolean z20 = i35 != 0 || i35 == -1;
                            if (z7 || !((i27 = this.A) == 1 || i27 == i20)) {
                                z8 = false;
                            } else {
                                z8 = true;
                            }
                            if (iArr[0] == 2 || !(this instanceof pr0)) {
                                z9 = false;
                            } else {
                                z9 = true;
                            }
                            if (z9) {
                                i8 = 0;
                            }
                            sq0Var3 = this.P;
                            boolean z110 = !sq0Var3.h();
                            char c3 = '\b';
                            boolean z111 = zArr[0];
                            boolean z112 = zArr[1];
                            i21 = this.o;
                            int[] iArr7 = this.C;
                            if (i21 != 2 || this.k) {
                                z10 = z3;
                                r3 = i6;
                                r4 = i13;
                                i22 = i18;
                            } else {
                                if (z && (ut2Var = this.d) != null) {
                                    ee1 ee1Var2 = ((w28) ut2Var).h;
                                    if (ee1Var2.j && ((w28) ut2Var).i.j) {
                                        if (z) {
                                            as3Var2.d(ts6VarK, ee1Var2.g);
                                            as3Var2.d(ts6VarK2, ((w28) this.d).i.g);
                                            if (this.T != null && i6 != 0 && zArr3[0] && !x()) {
                                                as3Var2.f(as3Var2.k(this.T.K), ts6VarK2, 0, 8);
                                            }
                                        }
                                        z10 = z3;
                                        r3 = i6;
                                        r4 = i13;
                                        i22 = i18;
                                    } else {
                                        c3 = '\b';
                                    }
                                }
                                or0 or0Var6 = this.T;
                                ts6 ts6VarK20 = or0Var6 != null ? as3Var2.k(or0Var6.K) : null;
                                or0 or0Var7 = this.T;
                                ts6 ts6VarK21 = or0Var7 != null ? as3Var2.k(or0Var7.I) : null;
                                ?? r5 = i6;
                                i22 = i18;
                                z10 = z3;
                                boolean z21 = z20;
                                ?? r6 = i13;
                                as3Var2 = as3Var;
                                d(as3Var2, true, r5, r6, zArr3[0], ts6VarK21, ts6VarK20, iArr[0], z9, this.I, this.K, this.Y, i8, this.b0, iArr7[0], this.d0, z21, iArr[1] == 3, z10, z4, z111, i22, i19, this.u, this.v, this.w, z110);
                                r3 = r5;
                                r4 = r6;
                            }
                            if (z || (jt7Var = this.e) == null) {
                                ts6Var = ts6VarK3;
                                ts6Var2 = ts6VarK4;
                                ts6Var3 = ts6VarK5;
                                i23 = 0;
                                i24 = 8;
                                z11 = true;
                                i25 = 1;
                            } else {
                                ee1 ee1Var3 = ((w28) jt7Var).h;
                                if (ee1Var3.j && ((w28) jt7Var).i.j) {
                                    int i36 = ee1Var3.g;
                                    ts6Var = ts6VarK3;
                                    as3Var2.d(ts6Var, i36);
                                    ts6Var2 = ts6VarK4;
                                    as3Var2.d(ts6Var2, ((w28) this.e).i.g);
                                    ts6Var3 = ts6VarK5;
                                    as3Var2.d(ts6Var3, this.e.k.g);
                                    or0 or0Var8 = this.T;
                                    if (or0Var8 == null || z4 || r4 == 0) {
                                        i23 = 0;
                                        i24 = 8;
                                        z12 = true;
                                    } else {
                                        z12 = true;
                                        z12 = true;
                                        if (zArr3[1]) {
                                            i23 = 0;
                                            i24 = 8;
                                            as3Var2.f(as3Var2.k(or0Var8.L), ts6Var2, 0, 8);
                                        } else {
                                            i23 = 0;
                                            i24 = 8;
                                        }
                                    }
                                    i25 = i23;
                                    z11 = z12;
                                } else {
                                    ts6Var = ts6VarK3;
                                    ts6Var2 = ts6VarK4;
                                    ts6Var3 = ts6VarK5;
                                    i23 = 0;
                                    i24 = 8;
                                    z11 = true;
                                    i25 = 1;
                                }
                            }
                            if (this.p == 2) {
                                i25 = i23;
                            }
                            if (i25 == 0 && !this.l) {
                                int i37 = (iArr[z11 ? 1 : 0] == 2 && (this instanceof pr0)) ? z11 ? 1 : 0 : i23;
                                int i38 = i37 != 0 ? i23 : i17;
                                or0 or0Var9 = this.T;
                                ts6 ts6VarK22 = or0Var9 != null ? as3Var2.k(or0Var9.L) : null;
                                or0 or0Var10 = this.T;
                                ts6 ts6VarK23 = or0Var10 != null ? as3Var2.k(or0Var10.J) : null;
                                int i39 = this.a0;
                                if (i39 <= 0) {
                                    r27 = z110;
                                    if (this.g0 == i24) {
                                        sq0Var4 = sq0Var;
                                        if (sq0Var4.f != null) {
                                            as3Var2.e(ts6Var3, ts6Var, i39, i24);
                                            as3Var2.e(ts6Var3, as3Var2.k(sq0Var4.f), sq0Var4.e(), i24);
                                            if (r4 != 0) {
                                                as3Var2.f(ts6VarK22, as3Var2.k(sq0Var2), i23, 5);
                                            }
                                            r27 = i23;
                                        } else if (this.g0 == i24) {
                                            as3Var2.e(ts6Var3, ts6Var, sq0Var4.e(), i24);
                                            r27 = z110;
                                        } else {
                                            as3Var2.e(ts6Var3, ts6Var, i39, i24);
                                            r27 = z110;
                                        }
                                    }
                                } else {
                                    sq0Var4 = sq0Var;
                                    if (sq0Var4.f != null) {
                                        as3Var2.e(ts6Var3, ts6Var, i39, i24);
                                        as3Var2.e(ts6Var3, as3Var2.k(sq0Var4.f), sq0Var4.e(), i24);
                                        if (r4 != 0) {
                                            as3Var2.f(ts6VarK22, as3Var2.k(sq0Var2), i23, 5);
                                        }
                                        r27 = i23;
                                    } else if (this.g0 == i24) {
                                        as3Var2.e(ts6Var3, ts6Var, sq0Var4.e(), i24);
                                        r27 = z110;
                                    } else {
                                        as3Var2.e(ts6Var3, ts6Var, i39, i24);
                                        r27 = z110;
                                    }
                                }
                                boolean z22 = zArr3[z11 ? 1 : 0];
                                int i40 = i23;
                                int i41 = iArr[z11 ? 1 : 0];
                                int i42 = this.Z;
                                int i43 = this.c0;
                                int i44 = iArr7[z11 ? 1 : 0];
                                float f3 = this.e0;
                                int i45 = iArr[i40];
                                boolean z23 = z11 ? 1 : 0;
                                ?? r18 = z11;
                                if (i45 != 3) {
                                    r18 = i40;
                                }
                                as3Var2 = as3Var;
                                d(as3Var2, false, r4, r3, z22, ts6VarK23, ts6VarK22, i41, i37, this.J, this.L, i42, i38, i43, i44, f3, z8, r18, z4, z10, z112, i19, i22, this.x, this.y, this.z, r27);
                            }
                            if (z7) {
                                i26 = this.A;
                                f2 = this.B;
                                if (i26 == 1) {
                                    sk skVarL9 = as3Var2.l();
                                    skVarL9.d.g(ts6Var2, -1.0f);
                                    skVarL9.d.g(ts6Var, 1.0f);
                                    skVarL9.d.g(ts6VarK2, f2);
                                    skVarL9.d.g(ts6VarK, -f2);
                                    as3Var2.c(skVarL9);
                                } else {
                                    sk skVarL10 = as3Var2.l();
                                    skVarL10.d.g(ts6VarK2, -1.0f);
                                    skVarL10.d.g(ts6VarK, 1.0f);
                                    skVarL10.d.g(ts6Var2, f2);
                                    skVarL10.d.g(ts6Var, -f2);
                                    as3Var2.c(skVarL10);
                                }
                            }
                            if (sq0Var3.h()) {
                                or0 or0Var11 = sq0Var3.f.d;
                                float radians3 = (float) Math.toRadians(this.D + 90.0f);
                                int iE3 = sq0Var3.e();
                                ts6 ts6VarK112 = as3Var2.k(i(2));
                                ts6 ts6VarK113 = as3Var2.k(i(3));
                                ts6 ts6VarK114 = as3Var2.k(i(4));
                                ts6 ts6VarK115 = as3Var2.k(i(5));
                                ts6 ts6VarK116 = as3Var2.k(or0Var11.i(2));
                                ts6 ts6VarK117 = as3Var2.k(or0Var11.i(3));
                                ts6 ts6VarK118 = as3Var2.k(or0Var11.i(4));
                                ts6 ts6VarK119 = as3Var2.k(or0Var11.i(5));
                                sk skVarL11 = as3Var2.l();
                                double d5 = radians3;
                                double dSin3 = Math.sin(d5);
                                double d6 = iE3;
                                skVarL11.d.g(ts6VarK117, 0.5f);
                                skVarL11.d.g(ts6VarK119, 0.5f);
                                skVarL11.d.g(ts6VarK113, -0.5f);
                                skVarL11.d.g(ts6VarK115, -0.5f);
                                skVarL11.b = -((float) (dSin3 * d6));
                                as3Var2.c(skVarL11);
                                sk skVarL12 = as3Var2.l();
                                float fCos3 = (float) (Math.cos(d5) * d6);
                                skVarL12.d.g(ts6VarK116, 0.5f);
                                skVarL12.d.g(ts6VarK118, 0.5f);
                                skVarL12.d.g(ts6VarK112, -0.5f);
                                skVarL12.d.g(ts6VarK114, -0.5f);
                                skVarL12.b = -fCos3;
                                as3Var2.c(skVarL12);
                            }
                            this.k = false;
                            this.l = false;
                        }
                        i20 = -1;
                        if (z7) {
                            z8 = false;
                        } else {
                            z8 = false;
                        }
                        if (iArr[0] == 2) {
                            z9 = false;
                        } else {
                            z9 = false;
                        }
                        if (z9) {
                            i8 = 0;
                        }
                        sq0Var3 = this.P;
                        boolean z113 = !sq0Var3.h();
                        char c4 = '\b';
                        boolean z114 = zArr[0];
                        boolean z115 = zArr[1];
                        i21 = this.o;
                        int[] iArr8 = this.C;
                        if (i21 != 2) {
                            z10 = z3;
                            r3 = i6;
                            r4 = i13;
                            i22 = i18;
                        } else {
                            z10 = z3;
                            r3 = i6;
                            r4 = i13;
                            i22 = i18;
                        }
                        if (z) {
                            ts6Var = ts6VarK3;
                            ts6Var2 = ts6VarK4;
                            ts6Var3 = ts6VarK5;
                            i23 = 0;
                            i24 = 8;
                            z11 = true;
                            i25 = 1;
                        } else {
                            ts6Var = ts6VarK3;
                            ts6Var2 = ts6VarK4;
                            ts6Var3 = ts6VarK5;
                            i23 = 0;
                            i24 = 8;
                            z11 = true;
                            i25 = 1;
                        }
                        if (this.p == 2) {
                            i25 = i23;
                        }
                        if (i25 == 0) {
                        }
                        if (z7) {
                            i26 = this.A;
                            f2 = this.B;
                            if (i26 == 1) {
                                sk skVarL13 = as3Var2.l();
                                skVarL13.d.g(ts6Var2, -1.0f);
                                skVarL13.d.g(ts6Var, 1.0f);
                                skVarL13.d.g(ts6VarK2, f2);
                                skVarL13.d.g(ts6VarK, -f2);
                                as3Var2.c(skVarL13);
                            } else {
                                sk skVarL14 = as3Var2.l();
                                skVarL14.d.g(ts6VarK2, -1.0f);
                                skVarL14.d.g(ts6VarK, 1.0f);
                                skVarL14.d.g(ts6Var2, f2);
                                skVarL14.d.g(ts6Var, -f2);
                                as3Var2.c(skVarL14);
                            }
                        }
                        if (sq0Var3.h()) {
                            or0 or0Var12 = sq0Var3.f.d;
                            float radians4 = (float) Math.toRadians(this.D + 90.0f);
                            int iE4 = sq0Var3.e();
                            ts6 ts6VarK1110 = as3Var2.k(i(2));
                            ts6 ts6VarK1111 = as3Var2.k(i(3));
                            ts6 ts6VarK1112 = as3Var2.k(i(4));
                            ts6 ts6VarK1113 = as3Var2.k(i(5));
                            ts6 ts6VarK1114 = as3Var2.k(or0Var12.i(2));
                            ts6 ts6VarK1115 = as3Var2.k(or0Var12.i(3));
                            ts6 ts6VarK1116 = as3Var2.k(or0Var12.i(4));
                            ts6 ts6VarK1117 = as3Var2.k(or0Var12.i(5));
                            sk skVarL15 = as3Var2.l();
                            double d7 = radians4;
                            double dSin4 = Math.sin(d7);
                            double d8 = iE4;
                            skVarL15.d.g(ts6VarK1115, 0.5f);
                            skVarL15.d.g(ts6VarK1117, 0.5f);
                            skVarL15.d.g(ts6VarK1111, -0.5f);
                            skVarL15.d.g(ts6VarK1113, -0.5f);
                            skVarL15.b = -((float) (dSin4 * d8));
                            as3Var2.c(skVarL15);
                            sk skVarL16 = as3Var2.l();
                            float fCos4 = (float) (Math.cos(d7) * d8);
                            skVarL16.d.g(ts6VarK1114, 0.5f);
                            skVarL16.d.g(ts6VarK1116, 0.5f);
                            skVarL16.d.g(ts6VarK1110, -0.5f);
                            skVarL16.d.g(ts6VarK1112, -0.5f);
                            skVarL16.b = -fCos4;
                            as3Var2.c(skVarL16);
                        }
                        this.k = false;
                        this.l = false;
                    }
                    if (i33 == -1) {
                        if (z5 && !z6) {
                            this.A = 0;
                        } else if (!z5 && z6) {
                            this.A = 1;
                            if (i33 == -1) {
                                this.B = 1.0f / f;
                            }
                        }
                    }
                    if (this.A == 0 && (!sq0Var7.h() || !sq0Var2.h())) {
                        this.A = 1;
                    } else if (this.A == 1 && (!sq0Var5.h() || !sq0Var6.h())) {
                        this.A = 0;
                    }
                    if (this.A == -1 && (!sq0Var7.h() || !sq0Var2.h() || !sq0Var5.h() || !sq0Var6.h())) {
                        if (sq0Var7.h() && sq0Var2.h()) {
                            this.A = 0;
                        } else if (sq0Var5.h() && sq0Var6.h()) {
                            this.B = 1.0f / this.B;
                            this.A = 1;
                        }
                    }
                    if (this.A == -1) {
                        int i46 = this.u;
                        if (i46 > 0 && this.x == 0) {
                            this.A = 0;
                        } else if (i46 == 0 && this.x > 0) {
                            this.B = 1.0f / this.B;
                            this.A = 1;
                        }
                    }
                    i17 = i11;
                    z7 = true;
                    i19 = i28;
                    int[] iArr9 = this.t;
                    iArr9[0] = i18;
                    iArr9[1] = i19;
                    if (z7) {
                        int i310 = this.A;
                        i20 = -1;
                        if (i310 != 0) {
                        }
                        if (z7) {
                            z8 = false;
                        } else {
                            z8 = false;
                        }
                        if (iArr[0] == 2) {
                            z9 = false;
                        } else {
                            z9 = false;
                        }
                        if (z9) {
                            i8 = 0;
                        }
                        sq0Var3 = this.P;
                        boolean z116 = !sq0Var3.h();
                        char c5 = '\b';
                        boolean z117 = zArr[0];
                        boolean z118 = zArr[1];
                        i21 = this.o;
                        int[] iArr10 = this.C;
                        if (i21 != 2) {
                            z10 = z3;
                            r3 = i6;
                            r4 = i13;
                            i22 = i18;
                        } else {
                            z10 = z3;
                            r3 = i6;
                            r4 = i13;
                            i22 = i18;
                        }
                        if (z) {
                            ts6Var = ts6VarK3;
                            ts6Var2 = ts6VarK4;
                            ts6Var3 = ts6VarK5;
                            i23 = 0;
                            i24 = 8;
                            z11 = true;
                            i25 = 1;
                        } else {
                            ts6Var = ts6VarK3;
                            ts6Var2 = ts6VarK4;
                            ts6Var3 = ts6VarK5;
                            i23 = 0;
                            i24 = 8;
                            z11 = true;
                            i25 = 1;
                        }
                        if (this.p == 2) {
                            i25 = i23;
                        }
                        if (i25 == 0) {
                        }
                        if (z7) {
                            i26 = this.A;
                            f2 = this.B;
                            if (i26 == 1) {
                                sk skVarL17 = as3Var2.l();
                                skVarL17.d.g(ts6Var2, -1.0f);
                                skVarL17.d.g(ts6Var, 1.0f);
                                skVarL17.d.g(ts6VarK2, f2);
                                skVarL17.d.g(ts6VarK, -f2);
                                as3Var2.c(skVarL17);
                            } else {
                                sk skVarL18 = as3Var2.l();
                                skVarL18.d.g(ts6VarK2, -1.0f);
                                skVarL18.d.g(ts6VarK, 1.0f);
                                skVarL18.d.g(ts6Var2, f2);
                                skVarL18.d.g(ts6Var, -f2);
                                as3Var2.c(skVarL18);
                            }
                        }
                        if (sq0Var3.h()) {
                            or0 or0Var13 = sq0Var3.f.d;
                            float radians5 = (float) Math.toRadians(this.D + 90.0f);
                            int iE5 = sq0Var3.e();
                            ts6 ts6VarK1118 = as3Var2.k(i(2));
                            ts6 ts6VarK1119 = as3Var2.k(i(3));
                            ts6 ts6VarK11110 = as3Var2.k(i(4));
                            ts6 ts6VarK11111 = as3Var2.k(i(5));
                            ts6 ts6VarK11112 = as3Var2.k(or0Var13.i(2));
                            ts6 ts6VarK11113 = as3Var2.k(or0Var13.i(3));
                            ts6 ts6VarK11114 = as3Var2.k(or0Var13.i(4));
                            ts6 ts6VarK11115 = as3Var2.k(or0Var13.i(5));
                            sk skVarL19 = as3Var2.l();
                            double d9 = radians5;
                            double dSin5 = Math.sin(d9);
                            double d10 = iE5;
                            skVarL19.d.g(ts6VarK11113, 0.5f);
                            skVarL19.d.g(ts6VarK11115, 0.5f);
                            skVarL19.d.g(ts6VarK1119, -0.5f);
                            skVarL19.d.g(ts6VarK11111, -0.5f);
                            skVarL19.b = -((float) (dSin5 * d10));
                            as3Var2.c(skVarL19);
                            sk skVarL110 = as3Var2.l();
                            float fCos5 = (float) (Math.cos(d9) * d10);
                            skVarL110.d.g(ts6VarK11112, 0.5f);
                            skVarL110.d.g(ts6VarK11114, 0.5f);
                            skVarL110.d.g(ts6VarK1118, -0.5f);
                            skVarL110.d.g(ts6VarK11110, -0.5f);
                            skVarL110.b = -fCos5;
                            as3Var2.c(skVarL110);
                        }
                        this.k = false;
                        this.l = false;
                    }
                    i20 = -1;
                    if (z7) {
                        z8 = false;
                    } else {
                        z8 = false;
                    }
                    if (iArr[0] == 2) {
                        z9 = false;
                    } else {
                        z9 = false;
                    }
                    if (z9) {
                        i8 = 0;
                    }
                    sq0Var3 = this.P;
                    boolean z119 = !sq0Var3.h();
                    char c6 = '\b';
                    boolean z1110 = zArr[0];
                    boolean z1111 = zArr[1];
                    i21 = this.o;
                    int[] iArr11 = this.C;
                    if (i21 != 2) {
                        z10 = z3;
                        r3 = i6;
                        r4 = i13;
                        i22 = i18;
                    } else {
                        z10 = z3;
                        r3 = i6;
                        r4 = i13;
                        i22 = i18;
                    }
                    if (z) {
                        ts6Var = ts6VarK3;
                        ts6Var2 = ts6VarK4;
                        ts6Var3 = ts6VarK5;
                        i23 = 0;
                        i24 = 8;
                        z11 = true;
                        i25 = 1;
                    } else {
                        ts6Var = ts6VarK3;
                        ts6Var2 = ts6VarK4;
                        ts6Var3 = ts6VarK5;
                        i23 = 0;
                        i24 = 8;
                        z11 = true;
                        i25 = 1;
                    }
                    if (this.p == 2) {
                        i25 = i23;
                    }
                    if (i25 == 0) {
                    }
                    if (z7) {
                        i26 = this.A;
                        f2 = this.B;
                        if (i26 == 1) {
                            sk skVarL111 = as3Var2.l();
                            skVarL111.d.g(ts6Var2, -1.0f);
                            skVarL111.d.g(ts6Var, 1.0f);
                            skVarL111.d.g(ts6VarK2, f2);
                            skVarL111.d.g(ts6VarK, -f2);
                            as3Var2.c(skVarL111);
                        } else {
                            sk skVarL112 = as3Var2.l();
                            skVarL112.d.g(ts6VarK2, -1.0f);
                            skVarL112.d.g(ts6VarK, 1.0f);
                            skVarL112.d.g(ts6Var2, f2);
                            skVarL112.d.g(ts6Var, -f2);
                            as3Var2.c(skVarL112);
                        }
                    }
                    if (sq0Var3.h()) {
                        or0 or0Var14 = sq0Var3.f.d;
                        float radians6 = (float) Math.toRadians(this.D + 90.0f);
                        int iE6 = sq0Var3.e();
                        ts6 ts6VarK11116 = as3Var2.k(i(2));
                        ts6 ts6VarK11117 = as3Var2.k(i(3));
                        ts6 ts6VarK11118 = as3Var2.k(i(4));
                        ts6 ts6VarK11119 = as3Var2.k(i(5));
                        ts6 ts6VarK111110 = as3Var2.k(or0Var14.i(2));
                        ts6 ts6VarK111111 = as3Var2.k(or0Var14.i(3));
                        ts6 ts6VarK111112 = as3Var2.k(or0Var14.i(4));
                        ts6 ts6VarK111113 = as3Var2.k(or0Var14.i(5));
                        sk skVarL113 = as3Var2.l();
                        double d11 = radians6;
                        double dSin6 = Math.sin(d11);
                        double d12 = iE6;
                        skVarL113.d.g(ts6VarK111111, 0.5f);
                        skVarL113.d.g(ts6VarK111113, 0.5f);
                        skVarL113.d.g(ts6VarK11117, -0.5f);
                        skVarL113.d.g(ts6VarK11119, -0.5f);
                        skVarL113.b = -((float) (dSin6 * d12));
                        as3Var2.c(skVarL113);
                        sk skVarL114 = as3Var2.l();
                        float fCos6 = (float) (Math.cos(d11) * d12);
                        skVarL114.d.g(ts6VarK111110, 0.5f);
                        skVarL114.d.g(ts6VarK111112, 0.5f);
                        skVarL114.d.g(ts6VarK11116, -0.5f);
                        skVarL114.d.g(ts6VarK11118, -0.5f);
                        skVarL114.b = -fCos6;
                        as3Var2.c(skVarL114);
                    }
                    this.k = false;
                    this.l = false;
                }
                z7 = false;
                int[] iArr12 = this.t;
                iArr12[0] = i18;
                iArr12[1] = i19;
                if (z7) {
                    int i311 = this.A;
                    i20 = -1;
                    if (i311 != 0) {
                    }
                    if (z7) {
                        z8 = false;
                    } else {
                        z8 = false;
                    }
                    if (iArr[0] == 2) {
                        z9 = false;
                    } else {
                        z9 = false;
                    }
                    if (z9) {
                        i8 = 0;
                    }
                    sq0Var3 = this.P;
                    boolean z1112 = !sq0Var3.h();
                    char c7 = '\b';
                    boolean z1113 = zArr[0];
                    boolean z1114 = zArr[1];
                    i21 = this.o;
                    int[] iArr13 = this.C;
                    if (i21 != 2) {
                        z10 = z3;
                        r3 = i6;
                        r4 = i13;
                        i22 = i18;
                    } else {
                        z10 = z3;
                        r3 = i6;
                        r4 = i13;
                        i22 = i18;
                    }
                    if (z) {
                        ts6Var = ts6VarK3;
                        ts6Var2 = ts6VarK4;
                        ts6Var3 = ts6VarK5;
                        i23 = 0;
                        i24 = 8;
                        z11 = true;
                        i25 = 1;
                    } else {
                        ts6Var = ts6VarK3;
                        ts6Var2 = ts6VarK4;
                        ts6Var3 = ts6VarK5;
                        i23 = 0;
                        i24 = 8;
                        z11 = true;
                        i25 = 1;
                    }
                    if (this.p == 2) {
                        i25 = i23;
                    }
                    if (i25 == 0) {
                    }
                    if (z7) {
                        i26 = this.A;
                        f2 = this.B;
                        if (i26 == 1) {
                            sk skVarL115 = as3Var2.l();
                            skVarL115.d.g(ts6Var2, -1.0f);
                            skVarL115.d.g(ts6Var, 1.0f);
                            skVarL115.d.g(ts6VarK2, f2);
                            skVarL115.d.g(ts6VarK, -f2);
                            as3Var2.c(skVarL115);
                        } else {
                            sk skVarL116 = as3Var2.l();
                            skVarL116.d.g(ts6VarK2, -1.0f);
                            skVarL116.d.g(ts6VarK, 1.0f);
                            skVarL116.d.g(ts6Var2, f2);
                            skVarL116.d.g(ts6Var, -f2);
                            as3Var2.c(skVarL116);
                        }
                    }
                    if (sq0Var3.h()) {
                        or0 or0Var15 = sq0Var3.f.d;
                        float radians7 = (float) Math.toRadians(this.D + 90.0f);
                        int iE7 = sq0Var3.e();
                        ts6 ts6VarK111114 = as3Var2.k(i(2));
                        ts6 ts6VarK111115 = as3Var2.k(i(3));
                        ts6 ts6VarK111116 = as3Var2.k(i(4));
                        ts6 ts6VarK111117 = as3Var2.k(i(5));
                        ts6 ts6VarK111118 = as3Var2.k(or0Var15.i(2));
                        ts6 ts6VarK111119 = as3Var2.k(or0Var15.i(3));
                        ts6 ts6VarK1111110 = as3Var2.k(or0Var15.i(4));
                        ts6 ts6VarK1111111 = as3Var2.k(or0Var15.i(5));
                        sk skVarL117 = as3Var2.l();
                        double d13 = radians7;
                        double dSin7 = Math.sin(d13);
                        double d14 = iE7;
                        skVarL117.d.g(ts6VarK111119, 0.5f);
                        skVarL117.d.g(ts6VarK1111111, 0.5f);
                        skVarL117.d.g(ts6VarK111115, -0.5f);
                        skVarL117.d.g(ts6VarK111117, -0.5f);
                        skVarL117.b = -((float) (dSin7 * d14));
                        as3Var2.c(skVarL117);
                        sk skVarL118 = as3Var2.l();
                        float fCos7 = (float) (Math.cos(d13) * d14);
                        skVarL118.d.g(ts6VarK111118, 0.5f);
                        skVarL118.d.g(ts6VarK1111110, 0.5f);
                        skVarL118.d.g(ts6VarK111114, -0.5f);
                        skVarL118.d.g(ts6VarK111116, -0.5f);
                        skVarL118.b = -fCos7;
                        as3Var2.c(skVarL118);
                    }
                    this.k = false;
                    this.l = false;
                }
                i20 = -1;
                if (z7) {
                    z8 = false;
                } else {
                    z8 = false;
                }
                if (iArr[0] == 2) {
                    z9 = false;
                } else {
                    z9 = false;
                }
                if (z9) {
                    i8 = 0;
                }
                sq0Var3 = this.P;
                boolean z1115 = !sq0Var3.h();
                char c8 = '\b';
                boolean z1116 = zArr[0];
                boolean z1117 = zArr[1];
                i21 = this.o;
                int[] iArr14 = this.C;
                if (i21 != 2) {
                    z10 = z3;
                    r3 = i6;
                    r4 = i13;
                    i22 = i18;
                } else {
                    z10 = z3;
                    r3 = i6;
                    r4 = i13;
                    i22 = i18;
                }
                if (z) {
                    ts6Var = ts6VarK3;
                    ts6Var2 = ts6VarK4;
                    ts6Var3 = ts6VarK5;
                    i23 = 0;
                    i24 = 8;
                    z11 = true;
                    i25 = 1;
                } else {
                    ts6Var = ts6VarK3;
                    ts6Var2 = ts6VarK4;
                    ts6Var3 = ts6VarK5;
                    i23 = 0;
                    i24 = 8;
                    z11 = true;
                    i25 = 1;
                }
                if (this.p == 2) {
                    i25 = i23;
                }
                if (i25 == 0) {
                }
                if (z7) {
                    i26 = this.A;
                    f2 = this.B;
                    if (i26 == 1) {
                        sk skVarL119 = as3Var2.l();
                        skVarL119.d.g(ts6Var2, -1.0f);
                        skVarL119.d.g(ts6Var, 1.0f);
                        skVarL119.d.g(ts6VarK2, f2);
                        skVarL119.d.g(ts6VarK, -f2);
                        as3Var2.c(skVarL119);
                    } else {
                        sk skVarL1110 = as3Var2.l();
                        skVarL1110.d.g(ts6VarK2, -1.0f);
                        skVarL1110.d.g(ts6VarK, 1.0f);
                        skVarL1110.d.g(ts6Var2, f2);
                        skVarL1110.d.g(ts6Var, -f2);
                        as3Var2.c(skVarL1110);
                    }
                }
                if (sq0Var3.h()) {
                    or0 or0Var16 = sq0Var3.f.d;
                    float radians8 = (float) Math.toRadians(this.D + 90.0f);
                    int iE8 = sq0Var3.e();
                    ts6 ts6VarK1111112 = as3Var2.k(i(2));
                    ts6 ts6VarK1111113 = as3Var2.k(i(3));
                    ts6 ts6VarK1111114 = as3Var2.k(i(4));
                    ts6 ts6VarK1111115 = as3Var2.k(i(5));
                    ts6 ts6VarK1111116 = as3Var2.k(or0Var16.i(2));
                    ts6 ts6VarK1111117 = as3Var2.k(or0Var16.i(3));
                    ts6 ts6VarK1111118 = as3Var2.k(or0Var16.i(4));
                    ts6 ts6VarK1111119 = as3Var2.k(or0Var16.i(5));
                    sk skVarL1111 = as3Var2.l();
                    double d15 = radians8;
                    double dSin8 = Math.sin(d15);
                    double d16 = iE8;
                    skVarL1111.d.g(ts6VarK1111117, 0.5f);
                    skVarL1111.d.g(ts6VarK1111119, 0.5f);
                    skVarL1111.d.g(ts6VarK1111113, -0.5f);
                    skVarL1111.d.g(ts6VarK1111115, -0.5f);
                    skVarL1111.b = -((float) (dSin8 * d16));
                    as3Var2.c(skVarL1111);
                    sk skVarL1112 = as3Var2.l();
                    float fCos8 = (float) (Math.cos(d15) * d16);
                    skVarL1112.d.g(ts6VarK1111116, 0.5f);
                    skVarL1112.d.g(ts6VarK1111118, 0.5f);
                    skVarL1112.d.g(ts6VarK1111112, -0.5f);
                    skVarL1112.d.g(ts6VarK1111114, -0.5f);
                    skVarL1112.b = -fCos8;
                    as3Var2.c(skVarL1112);
                }
                this.k = false;
                this.l = false;
            }
            sq0Var2 = sq0Var8;
            ts6VarK4 = ts6VarK4;
            i17 = i11;
            i18 = i15;
            i19 = i16;
            z7 = false;
            int[] iArr15 = this.t;
            iArr15[0] = i18;
            iArr15[1] = i19;
            if (z7) {
                int i312 = this.A;
                i20 = -1;
                if (i312 != 0) {
                }
                if (z7) {
                    z8 = false;
                } else {
                    z8 = false;
                }
                if (iArr[0] == 2) {
                    z9 = false;
                } else {
                    z9 = false;
                }
                if (z9) {
                    i8 = 0;
                }
                sq0Var3 = this.P;
                boolean z1118 = !sq0Var3.h();
                char c9 = '\b';
                boolean z1119 = zArr[0];
                boolean z11110 = zArr[1];
                i21 = this.o;
                int[] iArr16 = this.C;
                if (i21 != 2) {
                    z10 = z3;
                    r3 = i6;
                    r4 = i13;
                    i22 = i18;
                } else {
                    z10 = z3;
                    r3 = i6;
                    r4 = i13;
                    i22 = i18;
                }
                if (z) {
                    ts6Var = ts6VarK3;
                    ts6Var2 = ts6VarK4;
                    ts6Var3 = ts6VarK5;
                    i23 = 0;
                    i24 = 8;
                    z11 = true;
                    i25 = 1;
                } else {
                    ts6Var = ts6VarK3;
                    ts6Var2 = ts6VarK4;
                    ts6Var3 = ts6VarK5;
                    i23 = 0;
                    i24 = 8;
                    z11 = true;
                    i25 = 1;
                }
                if (this.p == 2) {
                    i25 = i23;
                }
                if (i25 == 0) {
                }
                if (z7) {
                    i26 = this.A;
                    f2 = this.B;
                    if (i26 == 1) {
                        sk skVarL1113 = as3Var2.l();
                        skVarL1113.d.g(ts6Var2, -1.0f);
                        skVarL1113.d.g(ts6Var, 1.0f);
                        skVarL1113.d.g(ts6VarK2, f2);
                        skVarL1113.d.g(ts6VarK, -f2);
                        as3Var2.c(skVarL1113);
                    } else {
                        sk skVarL1114 = as3Var2.l();
                        skVarL1114.d.g(ts6VarK2, -1.0f);
                        skVarL1114.d.g(ts6VarK, 1.0f);
                        skVarL1114.d.g(ts6Var2, f2);
                        skVarL1114.d.g(ts6Var, -f2);
                        as3Var2.c(skVarL1114);
                    }
                }
                if (sq0Var3.h()) {
                    or0 or0Var17 = sq0Var3.f.d;
                    float radians9 = (float) Math.toRadians(this.D + 90.0f);
                    int iE9 = sq0Var3.e();
                    ts6 ts6VarK11111110 = as3Var2.k(i(2));
                    ts6 ts6VarK11111111 = as3Var2.k(i(3));
                    ts6 ts6VarK11111112 = as3Var2.k(i(4));
                    ts6 ts6VarK11111113 = as3Var2.k(i(5));
                    ts6 ts6VarK11111114 = as3Var2.k(or0Var17.i(2));
                    ts6 ts6VarK11111115 = as3Var2.k(or0Var17.i(3));
                    ts6 ts6VarK11111116 = as3Var2.k(or0Var17.i(4));
                    ts6 ts6VarK11111117 = as3Var2.k(or0Var17.i(5));
                    sk skVarL1115 = as3Var2.l();
                    double d17 = radians9;
                    double dSin9 = Math.sin(d17);
                    double d18 = iE9;
                    skVarL1115.d.g(ts6VarK11111115, 0.5f);
                    skVarL1115.d.g(ts6VarK11111117, 0.5f);
                    skVarL1115.d.g(ts6VarK11111111, -0.5f);
                    skVarL1115.d.g(ts6VarK11111113, -0.5f);
                    skVarL1115.b = -((float) (dSin9 * d18));
                    as3Var2.c(skVarL1115);
                    sk skVarL1116 = as3Var2.l();
                    float fCos9 = (float) (Math.cos(d17) * d18);
                    skVarL1116.d.g(ts6VarK11111114, 0.5f);
                    skVarL1116.d.g(ts6VarK11111116, 0.5f);
                    skVarL1116.d.g(ts6VarK11111110, -0.5f);
                    skVarL1116.d.g(ts6VarK11111112, -0.5f);
                    skVarL1116.b = -fCos9;
                    as3Var2.c(skVarL1116);
                }
                this.k = false;
                this.l = false;
            }
            i20 = -1;
            if (z7) {
                z8 = false;
            } else {
                z8 = false;
            }
            if (iArr[0] == 2) {
                z9 = false;
            } else {
                z9 = false;
            }
            if (z9) {
                i8 = 0;
            }
            sq0Var3 = this.P;
            boolean z11111 = !sq0Var3.h();
            char c10 = '\b';
            boolean z11112 = zArr[0];
            boolean z11113 = zArr[1];
            i21 = this.o;
            int[] iArr17 = this.C;
            if (i21 != 2) {
                z10 = z3;
                r3 = i6;
                r4 = i13;
                i22 = i18;
            } else {
                z10 = z3;
                r3 = i6;
                r4 = i13;
                i22 = i18;
            }
            if (z) {
                ts6Var = ts6VarK3;
                ts6Var2 = ts6VarK4;
                ts6Var3 = ts6VarK5;
                i23 = 0;
                i24 = 8;
                z11 = true;
                i25 = 1;
            } else {
                ts6Var = ts6VarK3;
                ts6Var2 = ts6VarK4;
                ts6Var3 = ts6VarK5;
                i23 = 0;
                i24 = 8;
                z11 = true;
                i25 = 1;
            }
            if (this.p == 2) {
                i25 = i23;
            }
            if (i25 == 0) {
            }
            if (z7) {
                i26 = this.A;
                f2 = this.B;
                if (i26 == 1) {
                    sk skVarL1117 = as3Var2.l();
                    skVarL1117.d.g(ts6Var2, -1.0f);
                    skVarL1117.d.g(ts6Var, 1.0f);
                    skVarL1117.d.g(ts6VarK2, f2);
                    skVarL1117.d.g(ts6VarK, -f2);
                    as3Var2.c(skVarL1117);
                } else {
                    sk skVarL1118 = as3Var2.l();
                    skVarL1118.d.g(ts6VarK2, -1.0f);
                    skVarL1118.d.g(ts6VarK, 1.0f);
                    skVarL1118.d.g(ts6Var2, f2);
                    skVarL1118.d.g(ts6Var, -f2);
                    as3Var2.c(skVarL1118);
                }
            }
            if (sq0Var3.h()) {
                or0 or0Var18 = sq0Var3.f.d;
                float radians10 = (float) Math.toRadians(this.D + 90.0f);
                int iE10 = sq0Var3.e();
                ts6 ts6VarK11111118 = as3Var2.k(i(2));
                ts6 ts6VarK11111119 = as3Var2.k(i(3));
                ts6 ts6VarK111111110 = as3Var2.k(i(4));
                ts6 ts6VarK111111111 = as3Var2.k(i(5));
                ts6 ts6VarK111111112 = as3Var2.k(or0Var18.i(2));
                ts6 ts6VarK111111113 = as3Var2.k(or0Var18.i(3));
                ts6 ts6VarK111111114 = as3Var2.k(or0Var18.i(4));
                ts6 ts6VarK111111115 = as3Var2.k(or0Var18.i(5));
                sk skVarL1119 = as3Var2.l();
                double d19 = radians10;
                double dSin10 = Math.sin(d19);
                double d110 = iE10;
                skVarL1119.d.g(ts6VarK111111113, 0.5f);
                skVarL1119.d.g(ts6VarK111111115, 0.5f);
                skVarL1119.d.g(ts6VarK11111119, -0.5f);
                skVarL1119.d.g(ts6VarK111111111, -0.5f);
                skVarL1119.b = -((float) (dSin10 * d110));
                as3Var2.c(skVarL1119);
                sk skVarL11110 = as3Var2.l();
                float fCos10 = (float) (Math.cos(d19) * d110);
                skVarL11110.d.g(ts6VarK111111112, 0.5f);
                skVarL11110.d.g(ts6VarK111111114, 0.5f);
                skVarL11110.d.g(ts6VarK11111118, -0.5f);
                skVarL11110.d.g(ts6VarK111111110, -0.5f);
                skVarL11110.b = -fCos10;
                as3Var2.c(skVarL11110);
            }
            this.k = false;
            this.l = false;
        }
        i = 0;
        i2 = i;
        i3 = i2;
        i4 = this.g0;
        zArr = this.S;
        i5 = i2;
        if (i4 == 8) {
            arrayList = this.R;
            size = arrayList.size();
            i6 = i3;
            i29 = i;
            while (true) {
                if (i29 < size) {
                    if (!zArr[i]) {
                        break;
                    } else {
                        return;
                    }
                }
                int i313 = size;
                hashSet2 = ((sq0) arrayList.get(i29)).a;
                if (hashSet2 != null) {
                    break;
                    break;
                }
                i29++;
                size = i313;
            }
        } else {
            i6 = i3;
        }
        z2 = this.k;
        if (z2) {
            if (z2) {
                as3Var2.d(ts6VarK, this.Y);
                as3Var2.d(ts6VarK2, this.Y + this.U);
                if (i6 != 0) {
                    pr0Var2 = (pr0) or0Var2;
                    weakReference3 = pr0Var2.H0;
                    if (weakReference3 != null) {
                        pr0Var2.H0 = new WeakReference(sq0Var5);
                    } else {
                        pr0Var2.H0 = new WeakReference(sq0Var5);
                    }
                    weakReference4 = pr0Var2.J0;
                    if (weakReference4 != null) {
                        pr0Var2.J0 = new WeakReference(sq0Var6);
                    } else {
                        pr0Var2.J0 = new WeakReference(sq0Var6);
                    }
                }
            }
            if (this.l) {
                as3Var2.d(ts6VarK3, this.Z);
                as3Var2.d(ts6VarK4, this.Z + this.V);
                hashSet = sq0Var9.a;
                if (hashSet != null) {
                    as3Var2.d(ts6VarK5, this.Z + this.a0);
                }
                if (i5 != 0) {
                    pr0Var = (pr0) or0Var;
                    weakReference = pr0Var.G0;
                    if (weakReference != null) {
                        pr0Var.G0 = new WeakReference(sq0Var7);
                    } else {
                        pr0Var.G0 = new WeakReference(sq0Var7);
                    }
                    weakReference2 = pr0Var.I0;
                    if (weakReference2 != null) {
                        pr0Var.I0 = new WeakReference(sq0Var8);
                    } else {
                        pr0Var.I0 = new WeakReference(sq0Var8);
                    }
                }
            }
            if (this.k) {
                ?? r13 = i;
                this.k = r13;
                this.l = r13;
                return;
            }
        } else {
            if (z2) {
                as3Var2.d(ts6VarK, this.Y);
                as3Var2.d(ts6VarK2, this.Y + this.U);
                if (i6 != 0) {
                    pr0Var2 = (pr0) or0Var2;
                    weakReference3 = pr0Var2.H0;
                    if (weakReference3 != null) {
                        pr0Var2.H0 = new WeakReference(sq0Var5);
                    } else {
                        pr0Var2.H0 = new WeakReference(sq0Var5);
                    }
                    weakReference4 = pr0Var2.J0;
                    if (weakReference4 != null) {
                        pr0Var2.J0 = new WeakReference(sq0Var6);
                    } else {
                        pr0Var2.J0 = new WeakReference(sq0Var6);
                    }
                }
            }
            if (this.l) {
                as3Var2.d(ts6VarK3, this.Z);
                as3Var2.d(ts6VarK4, this.Z + this.V);
                hashSet = sq0Var9.a;
                if (hashSet != null) {
                    as3Var2.d(ts6VarK5, this.Z + this.a0);
                }
                if (i5 != 0) {
                    pr0Var = (pr0) or0Var;
                    weakReference = pr0Var.G0;
                    if (weakReference != null) {
                        pr0Var.G0 = new WeakReference(sq0Var7);
                    } else {
                        pr0Var.G0 = new WeakReference(sq0Var7);
                    }
                    weakReference2 = pr0Var.I0;
                    if (weakReference2 != null) {
                        pr0Var.I0 = new WeakReference(sq0Var8);
                    } else {
                        pr0Var.I0 = new WeakReference(sq0Var8);
                    }
                }
            }
            if (this.k) {
                ?? r14 = i;
                this.k = r14;
                this.l = r14;
                return;
            }
        }
        zArr2 = this.f;
        if (z) {
            sq0Var = sq0Var9;
            zArr3 = zArr2;
        } else {
            sq0Var = sq0Var9;
            zArr3 = zArr2;
        }
        if (this.T != null) {
            if (w(0)) {
                ((pr0) this.T).R(this, 0);
                zX = true;
            } else {
                zX = x();
            }
            if (w(1)) {
                ((pr0) this.T).R(this, 1);
                zY = true;
            } else {
                zY = y();
            }
            if (zX) {
            }
            if (!zY) {
                as3Var2.f(as3Var2.k(this.T.L), ts6VarK4, 0, 1);
            }
            z4 = zY;
            z3 = zX;
        } else {
            sq0Var5 = sq0Var5;
            z3 = false;
            z4 = false;
        }
        i7 = this.U;
        i8 = this.b0;
        if (i7 >= i8) {
            i8 = i7;
        }
        i9 = this.V;
        i10 = this.c0;
        if (i9 < i10) {
            i11 = i10;
        } else {
            i11 = i9;
        }
        iArr = this.p0;
        i12 = iArr[0];
        i13 = i2;
        if (i12 != 3) {
            z5 = true;
        } else {
            z5 = false;
        }
        i14 = iArr[1];
        if (i14 != 3) {
            z6 = true;
        } else {
            z6 = false;
        }
        int i314 = this.X;
        this.A = i314;
        f = this.W;
        this.B = f;
        i15 = this.r;
        i16 = this.s;
        if (f > 0.0f) {
            sq0Var2 = sq0Var8;
            if (this.g0 != 8) {
                if (i12 == 3) {
                    i18 = i15;
                } else {
                    i18 = i15;
                }
                if (i14 == 3) {
                    i28 = i16;
                } else {
                    i28 = i16;
                }
                if (i12 == 3) {
                    if (i12 != 3) {
                        if (i14 != 3) {
                            i17 = i11;
                        } else {
                            i17 = i11;
                        }
                        z7 = true;
                    } else {
                        if (i14 != 3) {
                            i17 = i11;
                        } else {
                            i17 = i11;
                        }
                        z7 = true;
                    }
                } else if (i12 != 3) {
                    if (i14 != 3) {
                        i17 = i11;
                    } else {
                        i17 = i11;
                    }
                    z7 = true;
                } else {
                    if (i14 != 3) {
                        i17 = i11;
                    } else {
                        i17 = i11;
                    }
                    z7 = true;
                }
                i19 = i28;
                int[] iArr18 = this.t;
                iArr18[0] = i18;
                iArr18[1] = i19;
                if (z7) {
                    int i315 = this.A;
                    i20 = -1;
                    if (i315 != 0) {
                    }
                    if (z7) {
                        z8 = false;
                    } else {
                        z8 = false;
                    }
                    if (iArr[0] == 2) {
                        z9 = false;
                    } else {
                        z9 = false;
                    }
                    if (z9) {
                        i8 = 0;
                    }
                    sq0Var3 = this.P;
                    boolean z11114 = !sq0Var3.h();
                    char c11 = '\b';
                    boolean z11115 = zArr[0];
                    boolean z11116 = zArr[1];
                    i21 = this.o;
                    int[] iArr19 = this.C;
                    if (i21 != 2) {
                        z10 = z3;
                        r3 = i6;
                        r4 = i13;
                        i22 = i18;
                    } else {
                        z10 = z3;
                        r3 = i6;
                        r4 = i13;
                        i22 = i18;
                    }
                    if (z) {
                        ts6Var = ts6VarK3;
                        ts6Var2 = ts6VarK4;
                        ts6Var3 = ts6VarK5;
                        i23 = 0;
                        i24 = 8;
                        z11 = true;
                        i25 = 1;
                    } else {
                        ts6Var = ts6VarK3;
                        ts6Var2 = ts6VarK4;
                        ts6Var3 = ts6VarK5;
                        i23 = 0;
                        i24 = 8;
                        z11 = true;
                        i25 = 1;
                    }
                    if (this.p == 2) {
                        i25 = i23;
                    }
                    if (i25 == 0) {
                    }
                    if (z7) {
                        i26 = this.A;
                        f2 = this.B;
                        if (i26 == 1) {
                            sk skVarL11111 = as3Var2.l();
                            skVarL11111.d.g(ts6Var2, -1.0f);
                            skVarL11111.d.g(ts6Var, 1.0f);
                            skVarL11111.d.g(ts6VarK2, f2);
                            skVarL11111.d.g(ts6VarK, -f2);
                            as3Var2.c(skVarL11111);
                        } else {
                            sk skVarL11112 = as3Var2.l();
                            skVarL11112.d.g(ts6VarK2, -1.0f);
                            skVarL11112.d.g(ts6VarK, 1.0f);
                            skVarL11112.d.g(ts6Var2, f2);
                            skVarL11112.d.g(ts6Var, -f2);
                            as3Var2.c(skVarL11112);
                        }
                    }
                    if (sq0Var3.h()) {
                        or0 or0Var19 = sq0Var3.f.d;
                        float radians11 = (float) Math.toRadians(this.D + 90.0f);
                        int iE11 = sq0Var3.e();
                        ts6 ts6VarK111111116 = as3Var2.k(i(2));
                        ts6 ts6VarK111111117 = as3Var2.k(i(3));
                        ts6 ts6VarK111111118 = as3Var2.k(i(4));
                        ts6 ts6VarK111111119 = as3Var2.k(i(5));
                        ts6 ts6VarK1111111110 = as3Var2.k(or0Var19.i(2));
                        ts6 ts6VarK1111111111 = as3Var2.k(or0Var19.i(3));
                        ts6 ts6VarK1111111112 = as3Var2.k(or0Var19.i(4));
                        ts6 ts6VarK1111111113 = as3Var2.k(or0Var19.i(5));
                        sk skVarL11113 = as3Var2.l();
                        double d111 = radians11;
                        double dSin11 = Math.sin(d111);
                        double d112 = iE11;
                        skVarL11113.d.g(ts6VarK1111111111, 0.5f);
                        skVarL11113.d.g(ts6VarK1111111113, 0.5f);
                        skVarL11113.d.g(ts6VarK111111117, -0.5f);
                        skVarL11113.d.g(ts6VarK111111119, -0.5f);
                        skVarL11113.b = -((float) (dSin11 * d112));
                        as3Var2.c(skVarL11113);
                        sk skVarL11114 = as3Var2.l();
                        float fCos11 = (float) (Math.cos(d111) * d112);
                        skVarL11114.d.g(ts6VarK1111111110, 0.5f);
                        skVarL11114.d.g(ts6VarK1111111112, 0.5f);
                        skVarL11114.d.g(ts6VarK111111116, -0.5f);
                        skVarL11114.d.g(ts6VarK111111118, -0.5f);
                        skVarL11114.b = -fCos11;
                        as3Var2.c(skVarL11114);
                    }
                    this.k = false;
                    this.l = false;
                }
                i20 = -1;
                if (z7) {
                    z8 = false;
                } else {
                    z8 = false;
                }
                if (iArr[0] == 2) {
                    z9 = false;
                } else {
                    z9 = false;
                }
                if (z9) {
                    i8 = 0;
                }
                sq0Var3 = this.P;
                boolean z11117 = !sq0Var3.h();
                char c12 = '\b';
                boolean z11118 = zArr[0];
                boolean z11119 = zArr[1];
                i21 = this.o;
                int[] iArr110 = this.C;
                if (i21 != 2) {
                    z10 = z3;
                    r3 = i6;
                    r4 = i13;
                    i22 = i18;
                } else {
                    z10 = z3;
                    r3 = i6;
                    r4 = i13;
                    i22 = i18;
                }
                if (z) {
                    ts6Var = ts6VarK3;
                    ts6Var2 = ts6VarK4;
                    ts6Var3 = ts6VarK5;
                    i23 = 0;
                    i24 = 8;
                    z11 = true;
                    i25 = 1;
                } else {
                    ts6Var = ts6VarK3;
                    ts6Var2 = ts6VarK4;
                    ts6Var3 = ts6VarK5;
                    i23 = 0;
                    i24 = 8;
                    z11 = true;
                    i25 = 1;
                }
                if (this.p == 2) {
                    i25 = i23;
                }
                if (i25 == 0) {
                }
                if (z7) {
                    i26 = this.A;
                    f2 = this.B;
                    if (i26 == 1) {
                        sk skVarL11115 = as3Var2.l();
                        skVarL11115.d.g(ts6Var2, -1.0f);
                        skVarL11115.d.g(ts6Var, 1.0f);
                        skVarL11115.d.g(ts6VarK2, f2);
                        skVarL11115.d.g(ts6VarK, -f2);
                        as3Var2.c(skVarL11115);
                    } else {
                        sk skVarL11116 = as3Var2.l();
                        skVarL11116.d.g(ts6VarK2, -1.0f);
                        skVarL11116.d.g(ts6VarK, 1.0f);
                        skVarL11116.d.g(ts6Var2, f2);
                        skVarL11116.d.g(ts6Var, -f2);
                        as3Var2.c(skVarL11116);
                    }
                }
                if (sq0Var3.h()) {
                    or0 or0Var110 = sq0Var3.f.d;
                    float radians12 = (float) Math.toRadians(this.D + 90.0f);
                    int iE12 = sq0Var3.e();
                    ts6 ts6VarK1111111114 = as3Var2.k(i(2));
                    ts6 ts6VarK1111111115 = as3Var2.k(i(3));
                    ts6 ts6VarK1111111116 = as3Var2.k(i(4));
                    ts6 ts6VarK1111111117 = as3Var2.k(i(5));
                    ts6 ts6VarK1111111118 = as3Var2.k(or0Var110.i(2));
                    ts6 ts6VarK1111111119 = as3Var2.k(or0Var110.i(3));
                    ts6 ts6VarK11111111110 = as3Var2.k(or0Var110.i(4));
                    ts6 ts6VarK11111111111 = as3Var2.k(or0Var110.i(5));
                    sk skVarL11117 = as3Var2.l();
                    double d113 = radians12;
                    double dSin12 = Math.sin(d113);
                    double d114 = iE12;
                    skVarL11117.d.g(ts6VarK1111111119, 0.5f);
                    skVarL11117.d.g(ts6VarK11111111111, 0.5f);
                    skVarL11117.d.g(ts6VarK1111111115, -0.5f);
                    skVarL11117.d.g(ts6VarK1111111117, -0.5f);
                    skVarL11117.b = -((float) (dSin12 * d114));
                    as3Var2.c(skVarL11117);
                    sk skVarL11118 = as3Var2.l();
                    float fCos12 = (float) (Math.cos(d113) * d114);
                    skVarL11118.d.g(ts6VarK1111111118, 0.5f);
                    skVarL11118.d.g(ts6VarK11111111110, 0.5f);
                    skVarL11118.d.g(ts6VarK1111111114, -0.5f);
                    skVarL11118.d.g(ts6VarK1111111116, -0.5f);
                    skVarL11118.b = -fCos12;
                    as3Var2.c(skVarL11118);
                }
                this.k = false;
                this.l = false;
            }
            z7 = false;
            int[] iArr111 = this.t;
            iArr111[0] = i18;
            iArr111[1] = i19;
            if (z7) {
                int i316 = this.A;
                i20 = -1;
                if (i316 != 0) {
                }
                if (z7) {
                    z8 = false;
                } else {
                    z8 = false;
                }
                if (iArr[0] == 2) {
                    z9 = false;
                } else {
                    z9 = false;
                }
                if (z9) {
                    i8 = 0;
                }
                sq0Var3 = this.P;
                boolean z111110 = !sq0Var3.h();
                char c13 = '\b';
                boolean z111111 = zArr[0];
                boolean z111112 = zArr[1];
                i21 = this.o;
                int[] iArr112 = this.C;
                if (i21 != 2) {
                    z10 = z3;
                    r3 = i6;
                    r4 = i13;
                    i22 = i18;
                } else {
                    z10 = z3;
                    r3 = i6;
                    r4 = i13;
                    i22 = i18;
                }
                if (z) {
                    ts6Var = ts6VarK3;
                    ts6Var2 = ts6VarK4;
                    ts6Var3 = ts6VarK5;
                    i23 = 0;
                    i24 = 8;
                    z11 = true;
                    i25 = 1;
                } else {
                    ts6Var = ts6VarK3;
                    ts6Var2 = ts6VarK4;
                    ts6Var3 = ts6VarK5;
                    i23 = 0;
                    i24 = 8;
                    z11 = true;
                    i25 = 1;
                }
                if (this.p == 2) {
                    i25 = i23;
                }
                if (i25 == 0) {
                }
                if (z7) {
                    i26 = this.A;
                    f2 = this.B;
                    if (i26 == 1) {
                        sk skVarL11119 = as3Var2.l();
                        skVarL11119.d.g(ts6Var2, -1.0f);
                        skVarL11119.d.g(ts6Var, 1.0f);
                        skVarL11119.d.g(ts6VarK2, f2);
                        skVarL11119.d.g(ts6VarK, -f2);
                        as3Var2.c(skVarL11119);
                    } else {
                        sk skVarL111110 = as3Var2.l();
                        skVarL111110.d.g(ts6VarK2, -1.0f);
                        skVarL111110.d.g(ts6VarK, 1.0f);
                        skVarL111110.d.g(ts6Var2, f2);
                        skVarL111110.d.g(ts6Var, -f2);
                        as3Var2.c(skVarL111110);
                    }
                }
                if (sq0Var3.h()) {
                    or0 or0Var111 = sq0Var3.f.d;
                    float radians13 = (float) Math.toRadians(this.D + 90.0f);
                    int iE13 = sq0Var3.e();
                    ts6 ts6VarK11111111112 = as3Var2.k(i(2));
                    ts6 ts6VarK11111111113 = as3Var2.k(i(3));
                    ts6 ts6VarK11111111114 = as3Var2.k(i(4));
                    ts6 ts6VarK11111111115 = as3Var2.k(i(5));
                    ts6 ts6VarK11111111116 = as3Var2.k(or0Var111.i(2));
                    ts6 ts6VarK11111111117 = as3Var2.k(or0Var111.i(3));
                    ts6 ts6VarK11111111118 = as3Var2.k(or0Var111.i(4));
                    ts6 ts6VarK11111111119 = as3Var2.k(or0Var111.i(5));
                    sk skVarL111111 = as3Var2.l();
                    double d115 = radians13;
                    double dSin13 = Math.sin(d115);
                    double d116 = iE13;
                    skVarL111111.d.g(ts6VarK11111111117, 0.5f);
                    skVarL111111.d.g(ts6VarK11111111119, 0.5f);
                    skVarL111111.d.g(ts6VarK11111111113, -0.5f);
                    skVarL111111.d.g(ts6VarK11111111115, -0.5f);
                    skVarL111111.b = -((float) (dSin13 * d116));
                    as3Var2.c(skVarL111111);
                    sk skVarL111112 = as3Var2.l();
                    float fCos13 = (float) (Math.cos(d115) * d116);
                    skVarL111112.d.g(ts6VarK11111111116, 0.5f);
                    skVarL111112.d.g(ts6VarK11111111118, 0.5f);
                    skVarL111112.d.g(ts6VarK11111111112, -0.5f);
                    skVarL111112.d.g(ts6VarK11111111114, -0.5f);
                    skVarL111112.b = -fCos13;
                    as3Var2.c(skVarL111112);
                }
                this.k = false;
                this.l = false;
            }
            i20 = -1;
            if (z7) {
                z8 = false;
            } else {
                z8 = false;
            }
            if (iArr[0] == 2) {
                z9 = false;
            } else {
                z9 = false;
            }
            if (z9) {
                i8 = 0;
            }
            sq0Var3 = this.P;
            boolean z111113 = !sq0Var3.h();
            char c14 = '\b';
            boolean z111114 = zArr[0];
            boolean z111115 = zArr[1];
            i21 = this.o;
            int[] iArr113 = this.C;
            if (i21 != 2) {
                z10 = z3;
                r3 = i6;
                r4 = i13;
                i22 = i18;
            } else {
                z10 = z3;
                r3 = i6;
                r4 = i13;
                i22 = i18;
            }
            if (z) {
                ts6Var = ts6VarK3;
                ts6Var2 = ts6VarK4;
                ts6Var3 = ts6VarK5;
                i23 = 0;
                i24 = 8;
                z11 = true;
                i25 = 1;
            } else {
                ts6Var = ts6VarK3;
                ts6Var2 = ts6VarK4;
                ts6Var3 = ts6VarK5;
                i23 = 0;
                i24 = 8;
                z11 = true;
                i25 = 1;
            }
            if (this.p == 2) {
                i25 = i23;
            }
            if (i25 == 0) {
            }
            if (z7) {
                i26 = this.A;
                f2 = this.B;
                if (i26 == 1) {
                    sk skVarL111113 = as3Var2.l();
                    skVarL111113.d.g(ts6Var2, -1.0f);
                    skVarL111113.d.g(ts6Var, 1.0f);
                    skVarL111113.d.g(ts6VarK2, f2);
                    skVarL111113.d.g(ts6VarK, -f2);
                    as3Var2.c(skVarL111113);
                } else {
                    sk skVarL111114 = as3Var2.l();
                    skVarL111114.d.g(ts6VarK2, -1.0f);
                    skVarL111114.d.g(ts6VarK, 1.0f);
                    skVarL111114.d.g(ts6Var2, f2);
                    skVarL111114.d.g(ts6Var, -f2);
                    as3Var2.c(skVarL111114);
                }
            }
            if (sq0Var3.h()) {
                or0 or0Var112 = sq0Var3.f.d;
                float radians14 = (float) Math.toRadians(this.D + 90.0f);
                int iE14 = sq0Var3.e();
                ts6 ts6VarK111111111110 = as3Var2.k(i(2));
                ts6 ts6VarK111111111111 = as3Var2.k(i(3));
                ts6 ts6VarK111111111112 = as3Var2.k(i(4));
                ts6 ts6VarK111111111113 = as3Var2.k(i(5));
                ts6 ts6VarK111111111114 = as3Var2.k(or0Var112.i(2));
                ts6 ts6VarK111111111115 = as3Var2.k(or0Var112.i(3));
                ts6 ts6VarK111111111116 = as3Var2.k(or0Var112.i(4));
                ts6 ts6VarK111111111117 = as3Var2.k(or0Var112.i(5));
                sk skVarL111115 = as3Var2.l();
                double d117 = radians14;
                double dSin14 = Math.sin(d117);
                double d118 = iE14;
                skVarL111115.d.g(ts6VarK111111111115, 0.5f);
                skVarL111115.d.g(ts6VarK111111111117, 0.5f);
                skVarL111115.d.g(ts6VarK111111111111, -0.5f);
                skVarL111115.d.g(ts6VarK111111111113, -0.5f);
                skVarL111115.b = -((float) (dSin14 * d118));
                as3Var2.c(skVarL111115);
                sk skVarL111116 = as3Var2.l();
                float fCos14 = (float) (Math.cos(d117) * d118);
                skVarL111116.d.g(ts6VarK111111111114, 0.5f);
                skVarL111116.d.g(ts6VarK111111111116, 0.5f);
                skVarL111116.d.g(ts6VarK111111111110, -0.5f);
                skVarL111116.d.g(ts6VarK111111111112, -0.5f);
                skVarL111116.b = -fCos14;
                as3Var2.c(skVarL111116);
            }
            this.k = false;
            this.l = false;
        }
        sq0Var2 = sq0Var8;
        ts6VarK4 = ts6VarK4;
        i17 = i11;
        i18 = i15;
        i19 = i16;
        z7 = false;
        int[] iArr114 = this.t;
        iArr114[0] = i18;
        iArr114[1] = i19;
        if (z7) {
            int i317 = this.A;
            i20 = -1;
            if (i317 != 0) {
            }
            if (z7) {
                z8 = false;
            } else {
                z8 = false;
            }
            if (iArr[0] == 2) {
                z9 = false;
            } else {
                z9 = false;
            }
            if (z9) {
                i8 = 0;
            }
            sq0Var3 = this.P;
            boolean z111116 = !sq0Var3.h();
            char c15 = '\b';
            boolean z111117 = zArr[0];
            boolean z111118 = zArr[1];
            i21 = this.o;
            int[] iArr115 = this.C;
            if (i21 != 2) {
                z10 = z3;
                r3 = i6;
                r4 = i13;
                i22 = i18;
            } else {
                z10 = z3;
                r3 = i6;
                r4 = i13;
                i22 = i18;
            }
            if (z) {
                ts6Var = ts6VarK3;
                ts6Var2 = ts6VarK4;
                ts6Var3 = ts6VarK5;
                i23 = 0;
                i24 = 8;
                z11 = true;
                i25 = 1;
            } else {
                ts6Var = ts6VarK3;
                ts6Var2 = ts6VarK4;
                ts6Var3 = ts6VarK5;
                i23 = 0;
                i24 = 8;
                z11 = true;
                i25 = 1;
            }
            if (this.p == 2) {
                i25 = i23;
            }
            if (i25 == 0) {
            }
            if (z7) {
                i26 = this.A;
                f2 = this.B;
                if (i26 == 1) {
                    sk skVarL111117 = as3Var2.l();
                    skVarL111117.d.g(ts6Var2, -1.0f);
                    skVarL111117.d.g(ts6Var, 1.0f);
                    skVarL111117.d.g(ts6VarK2, f2);
                    skVarL111117.d.g(ts6VarK, -f2);
                    as3Var2.c(skVarL111117);
                } else {
                    sk skVarL111118 = as3Var2.l();
                    skVarL111118.d.g(ts6VarK2, -1.0f);
                    skVarL111118.d.g(ts6VarK, 1.0f);
                    skVarL111118.d.g(ts6Var2, f2);
                    skVarL111118.d.g(ts6Var, -f2);
                    as3Var2.c(skVarL111118);
                }
            }
            if (sq0Var3.h()) {
                or0 or0Var113 = sq0Var3.f.d;
                float radians15 = (float) Math.toRadians(this.D + 90.0f);
                int iE15 = sq0Var3.e();
                ts6 ts6VarK111111111118 = as3Var2.k(i(2));
                ts6 ts6VarK111111111119 = as3Var2.k(i(3));
                ts6 ts6VarK1111111111110 = as3Var2.k(i(4));
                ts6 ts6VarK1111111111111 = as3Var2.k(i(5));
                ts6 ts6VarK1111111111112 = as3Var2.k(or0Var113.i(2));
                ts6 ts6VarK1111111111113 = as3Var2.k(or0Var113.i(3));
                ts6 ts6VarK1111111111114 = as3Var2.k(or0Var113.i(4));
                ts6 ts6VarK1111111111115 = as3Var2.k(or0Var113.i(5));
                sk skVarL111119 = as3Var2.l();
                double d119 = radians15;
                double dSin15 = Math.sin(d119);
                double d1110 = iE15;
                skVarL111119.d.g(ts6VarK1111111111113, 0.5f);
                skVarL111119.d.g(ts6VarK1111111111115, 0.5f);
                skVarL111119.d.g(ts6VarK111111111119, -0.5f);
                skVarL111119.d.g(ts6VarK1111111111111, -0.5f);
                skVarL111119.b = -((float) (dSin15 * d1110));
                as3Var2.c(skVarL111119);
                sk skVarL1111110 = as3Var2.l();
                float fCos15 = (float) (Math.cos(d119) * d1110);
                skVarL1111110.d.g(ts6VarK1111111111112, 0.5f);
                skVarL1111110.d.g(ts6VarK1111111111114, 0.5f);
                skVarL1111110.d.g(ts6VarK111111111118, -0.5f);
                skVarL1111110.d.g(ts6VarK1111111111110, -0.5f);
                skVarL1111110.b = -fCos15;
                as3Var2.c(skVarL1111110);
            }
            this.k = false;
            this.l = false;
        }
        i20 = -1;
        if (z7) {
            z8 = false;
        } else {
            z8 = false;
        }
        if (iArr[0] == 2) {
            z9 = false;
        } else {
            z9 = false;
        }
        if (z9) {
            i8 = 0;
        }
        sq0Var3 = this.P;
        boolean z111119 = !sq0Var3.h();
        char c16 = '\b';
        boolean z1111110 = zArr[0];
        boolean z1111111 = zArr[1];
        i21 = this.o;
        int[] iArr116 = this.C;
        if (i21 != 2) {
            z10 = z3;
            r3 = i6;
            r4 = i13;
            i22 = i18;
        } else {
            z10 = z3;
            r3 = i6;
            r4 = i13;
            i22 = i18;
        }
        if (z) {
            ts6Var = ts6VarK3;
            ts6Var2 = ts6VarK4;
            ts6Var3 = ts6VarK5;
            i23 = 0;
            i24 = 8;
            z11 = true;
            i25 = 1;
        } else {
            ts6Var = ts6VarK3;
            ts6Var2 = ts6VarK4;
            ts6Var3 = ts6VarK5;
            i23 = 0;
            i24 = 8;
            z11 = true;
            i25 = 1;
        }
        if (this.p == 2) {
            i25 = i23;
        }
        if (i25 == 0) {
        }
        if (z7) {
            i26 = this.A;
            f2 = this.B;
            if (i26 == 1) {
                sk skVarL1111111 = as3Var2.l();
                skVarL1111111.d.g(ts6Var2, -1.0f);
                skVarL1111111.d.g(ts6Var, 1.0f);
                skVarL1111111.d.g(ts6VarK2, f2);
                skVarL1111111.d.g(ts6VarK, -f2);
                as3Var2.c(skVarL1111111);
            } else {
                sk skVarL1111112 = as3Var2.l();
                skVarL1111112.d.g(ts6VarK2, -1.0f);
                skVarL1111112.d.g(ts6VarK, 1.0f);
                skVarL1111112.d.g(ts6Var2, f2);
                skVarL1111112.d.g(ts6Var, -f2);
                as3Var2.c(skVarL1111112);
            }
        }
        if (sq0Var3.h()) {
            or0 or0Var114 = sq0Var3.f.d;
            float radians16 = (float) Math.toRadians(this.D + 90.0f);
            int iE16 = sq0Var3.e();
            ts6 ts6VarK1111111111116 = as3Var2.k(i(2));
            ts6 ts6VarK1111111111117 = as3Var2.k(i(3));
            ts6 ts6VarK1111111111118 = as3Var2.k(i(4));
            ts6 ts6VarK1111111111119 = as3Var2.k(i(5));
            ts6 ts6VarK11111111111110 = as3Var2.k(or0Var114.i(2));
            ts6 ts6VarK11111111111111 = as3Var2.k(or0Var114.i(3));
            ts6 ts6VarK11111111111112 = as3Var2.k(or0Var114.i(4));
            ts6 ts6VarK11111111111113 = as3Var2.k(or0Var114.i(5));
            sk skVarL1111113 = as3Var2.l();
            double d1111 = radians16;
            double dSin16 = Math.sin(d1111);
            double d1112 = iE16;
            skVarL1111113.d.g(ts6VarK11111111111111, 0.5f);
            skVarL1111113.d.g(ts6VarK11111111111113, 0.5f);
            skVarL1111113.d.g(ts6VarK1111111111117, -0.5f);
            skVarL1111113.d.g(ts6VarK1111111111119, -0.5f);
            skVarL1111113.b = -((float) (dSin16 * d1112));
            as3Var2.c(skVarL1111113);
            sk skVarL1111114 = as3Var2.l();
            float fCos16 = (float) (Math.cos(d1111) * d1112);
            skVarL1111114.d.g(ts6VarK11111111111110, 0.5f);
            skVarL1111114.d.g(ts6VarK11111111111112, 0.5f);
            skVarL1111114.d.g(ts6VarK1111111111116, -0.5f);
            skVarL1111114.d.g(ts6VarK1111111111118, -0.5f);
            skVarL1111114.b = -fCos16;
            as3Var2.c(skVarL1111114);
        }
        this.k = false;
        this.l = false;
    }

    public boolean c() {
        return this.g0 != 8;
    }

    /* JADX WARN: Code duplicated, block: B:220:0x03c5 */
    /* JADX WARN: Code duplicated, block: B:222:0x03c9 */
    /* JADX WARN: Code duplicated, block: B:229:0x03dd */
    /* JADX WARN: Code duplicated, block: B:231:0x0402 */
    /* JADX WARN: Code duplicated, block: B:240:0x041f */
    /* JADX WARN: Code duplicated, block: B:257:0x0452 */
    /* JADX WARN: Code duplicated, block: B:259:0x0458 */
    /* JADX WARN: Code duplicated, block: B:270:0x046d */
    /* JADX WARN: Code duplicated, block: B:275:0x0477 */
    /* JADX WARN: Code duplicated, block: B:277:0x047b */
    /* JADX WARN: Code duplicated, block: B:278:0x047d */
    /* JADX WARN: Code duplicated, block: B:281:0x0485 */
    /* JADX WARN: Code duplicated, block: B:287:0x0493 */
    /* JADX WARN: Code duplicated, block: B:290:0x04a5 */
    /* JADX WARN: Code duplicated, block: B:291:0x04a7 */
    /* JADX WARN: Code duplicated, block: B:292:0x04ac */
    /* JADX WARN: Code duplicated, block: B:294:0x04af */
    /* JADX WARN: Code duplicated, block: B:303:0x04c6 */
    /* JADX WARN: Code duplicated, block: B:337:0x0521 */
    public final void d(as3 as3Var, boolean z, boolean z2, boolean z3, boolean z4, ts6 ts6Var, ts6 ts6Var2, int i, boolean z5, sq0 sq0Var, sq0 sq0Var2, int i2, int i3, int i4, int i5, float f, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, int i6, int i7, int i8, int i9, float f2, boolean z11) {
        boolean z12;
        boolean z13;
        int iMin;
        boolean z14;
        int i10;
        int i11;
        boolean z15;
        ts6 ts6VarK;
        ts6 ts6VarK2;
        sq0 sq0Var3;
        ts6 ts6Var3;
        int i12;
        int i13;
        boolean z16;
        boolean z17;
        boolean z18;
        boolean z19;
        boolean z20;
        int iMin2;
        boolean z21;
        int i14;
        int iE;
        int i15;
        int i16;
        HashSet hashSet;
        boolean z22;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        boolean z23;
        boolean z24;
        int i22;
        as3Var = as3Var;
        int i23 = i8;
        int i24 = i9;
        ts6 ts6VarK3 = as3Var.k(sq0Var);
        ts6 ts6VarK4 = as3Var.k(sq0Var2);
        ts6 ts6VarK5 = as3Var.k(sq0Var.f);
        ts6 ts6VarK6 = as3Var.k(sq0Var2.f);
        boolean zH = sq0Var.h();
        boolean zH2 = sq0Var2.h();
        boolean zH3 = this.P.h();
        int i25 = zH2 ? (zH ? 1 : 0) + 1 : zH ? 1 : 0;
        if (zH3) {
            i25++;
        }
        int i26 = i25;
        int i27 = z6 ? 3 : i6;
        int iY = bv0.y(i);
        boolean z25 = (iY == 0 || iY == 1 || iY != 2 || i27 == 4) ? false : true;
        int i28 = this.h;
        if (i28 == -1 || !z) {
            i28 = i3;
            z12 = z25;
        } else {
            this.h = -1;
            z12 = false;
        }
        int i29 = this.i;
        if (i29 == -1 || z) {
            z13 = z12;
        } else {
            this.i = -1;
            i28 = i29;
            z13 = false;
        }
        boolean z26 = z13;
        if (this.g0 == 8) {
            z14 = false;
            iMin = 0;
        } else {
            iMin = i28;
            z14 = z26;
        }
        if (z11) {
            if (!zH && !zH2 && !zH3) {
                as3Var.d(ts6VarK3, i2);
            } else if (zH && !zH2) {
                i10 = 8;
                as3Var.e(ts6VarK3, ts6VarK5, sq0Var.e(), 8);
            }
            i10 = 8;
        } else {
            i10 = 8;
        }
        if (z14) {
            if (i26 == 2 || z6 || !(i27 == 1 || i27 == 0)) {
                if (i23 == -2) {
                    i23 = iMin;
                }
                if (i24 == -2) {
                    i24 = iMin;
                }
                if (iMin > 0 && i27 != 1) {
                    iMin = 0;
                }
                if (i23 > 0) {
                    as3Var.f(ts6VarK4, ts6VarK3, i23, 8);
                    iMin = Math.max(iMin, i23);
                }
                if (i24 > 0) {
                    if (!z2 || i27 != 1) {
                        as3Var.g(ts6VarK4, ts6VarK3, i24, 8);
                    }
                    iMin = Math.min(iMin, i24);
                }
                if (i27 == 1) {
                    if (z2) {
                        as3Var.e(ts6VarK4, ts6VarK3, iMin, 8);
                    } else if (z8) {
                        as3Var.e(ts6VarK4, ts6VarK3, iMin, 5);
                        as3Var.g(ts6VarK4, ts6VarK3, iMin, 8);
                    } else {
                        as3Var.e(ts6VarK4, ts6VarK3, iMin, 5);
                        as3Var.g(ts6VarK4, ts6VarK3, iMin, 8);
                    }
                } else if (i27 == 2) {
                    int i30 = sq0Var.e;
                    if (i30 == 3 || i30 == 5) {
                        ts6VarK = as3Var.k(this.T.i(3));
                        ts6VarK2 = as3Var.k(this.T.i(5));
                    } else {
                        ts6VarK = as3Var.k(this.T.i(2));
                        ts6VarK2 = as3Var.k(this.T.i(4));
                    }
                    sk skVarL = as3Var.l();
                    int i31 = i23;
                    skVarL.d.g(ts6VarK4, -1.0f);
                    skVarL.d.g(ts6VarK3, 1.0f);
                    skVarL.d.g(ts6VarK2, f2);
                    skVarL.d.g(ts6VarK, -f2);
                    as3Var.c(skVarL);
                    if (z2) {
                        z14 = false;
                    }
                    z15 = z4;
                    i11 = i31;
                } else {
                    i11 = i23;
                    z15 = true;
                }
            } else {
                int iMax = Math.max(i23, iMin);
                if (i24 > 0) {
                    iMax = Math.min(i24, iMax);
                }
                as3Var.e(ts6VarK4, ts6VarK3, iMax, 8);
                z15 = z4;
                i11 = i23;
                z14 = false;
            }
            if (z11 || z8) {
                boolean z27 = z15;
                if (i26 >= 2 && z2 && z27) {
                    as3Var.f(ts6VarK3, ts6Var, 0, 8);
                    sq0 sq0Var4 = this.M;
                    boolean z28 = z || sq0Var4.f == null;
                    if (!z && (sq0Var3 = sq0Var4.f) != null) {
                        or0 or0Var = sq0Var3.d;
                        if (or0Var.W != 0.0f) {
                            int[] iArr = or0Var.p0;
                            if (iArr[0] == 3 && iArr[1] == 3) {
                                z28 = true;
                            } else {
                                z28 = false;
                            }
                        } else {
                            z28 = false;
                        }
                    }
                    if (z28) {
                        as3Var.f(ts6Var2, ts6VarK4, 0, 8);
                        return;
                    }
                    return;
                }
                return;
            }
            if (zH || zH2 || zH3) {
                if (zH && !zH2) {
                    sq0Var2 = sq0Var2;
                    ts6VarK4 = ts6VarK4;
                    z15 = z15;
                    ts6Var3 = ts6VarK6;
                    z20 = z2;
                    i22 = (z2 && (sq0Var.f.d instanceof pw)) ? 8 : 5;
                } else if (zH || !zH2) {
                    ts6Var3 = ts6VarK6;
                    if (zH && zH2) {
                        or0 or0Var2 = sq0Var.f.d;
                        or0 or0Var3 = sq0Var2.f.d;
                        z15 = z15;
                        or0 or0Var4 = this.T;
                        int i32 = 6;
                        if (z14) {
                            if (i27 == 0) {
                                if (i24 != 0 || i11 != 0) {
                                    i20 = 5;
                                    i21 = 5;
                                    z23 = true;
                                    z24 = false;
                                    z17 = true;
                                } else if (ts6VarK5.C && ts6Var3.C) {
                                    as3Var.e(ts6VarK3, ts6VarK5, sq0Var.e(), 8);
                                    as3Var.e(ts6VarK4, ts6Var3, -sq0Var2.e(), 8);
                                    return;
                                } else {
                                    i20 = 8;
                                    i21 = 8;
                                    z23 = false;
                                    z24 = true;
                                    z17 = false;
                                }
                                if ((or0Var2 instanceof pw) || (or0Var3 instanceof pw)) {
                                    as3Var = as3Var;
                                    i27 = i27;
                                    ts6VarK3 = ts6VarK3;
                                    ts6VarK4 = ts6VarK4;
                                    z18 = z24;
                                    ts6Var2 = ts6Var2;
                                    i12 = i20;
                                    ts6VarK5 = ts6VarK5;
                                    i32 = 6;
                                    z16 = z23;
                                    i13 = 4;
                                } else {
                                    as3Var = as3Var;
                                    ts6VarK3 = ts6VarK3;
                                    ts6VarK4 = ts6VarK4;
                                    z18 = z24;
                                    i12 = i20;
                                    ts6VarK5 = ts6VarK5;
                                    i32 = 6;
                                    z16 = z23;
                                    i13 = i21;
                                    i27 = i27;
                                    ts6Var2 = ts6Var2;
                                }
                            } else {
                                if (i27 == 2) {
                                    if ((or0Var2 instanceof pw) || (or0Var3 instanceof pw)) {
                                        i12 = 5;
                                    } else {
                                        as3Var = as3Var;
                                        i27 = i27;
                                        ts6VarK3 = ts6VarK3;
                                        ts6VarK4 = ts6VarK4;
                                        ts6VarK5 = ts6VarK5;
                                        i32 = 6;
                                        i12 = 5;
                                        i13 = 5;
                                    }
                                    z16 = true;
                                    z17 = true;
                                    z18 = false;
                                    ts6Var2 = ts6Var2;
                                } else if (i27 == 1) {
                                    i12 = 8;
                                } else if (i27 == 3) {
                                    i27 = i27;
                                    if (this.A != -1) {
                                        if (z6) {
                                            if (i7 == 2 || i7 == 1) {
                                                i18 = 5;
                                                i19 = 4;
                                            } else {
                                                i18 = 8;
                                                i19 = 5;
                                            }
                                            i13 = i19;
                                            z16 = true;
                                            z17 = true;
                                            z18 = true;
                                        } else {
                                            if (i24 > 0) {
                                                as3Var = as3Var;
                                                ts6Var2 = ts6Var2;
                                                ts6VarK3 = ts6VarK3;
                                                ts6VarK4 = ts6VarK4;
                                                ts6VarK5 = ts6VarK5;
                                                i32 = 6;
                                                i12 = 5;
                                            } else if (i24 != 0 || i11 != 0) {
                                                as3Var = as3Var;
                                                ts6Var2 = ts6Var2;
                                                ts6VarK3 = ts6VarK3;
                                                ts6VarK4 = ts6VarK4;
                                                ts6VarK5 = ts6VarK5;
                                                i32 = 6;
                                                i12 = 5;
                                                i13 = 4;
                                            } else if (z9) {
                                                i18 = (or0Var2 == or0Var4 || or0Var3 == or0Var4) ? 5 : 4;
                                                i13 = 4;
                                                z16 = true;
                                                z17 = true;
                                                z18 = true;
                                            } else {
                                                as3Var = as3Var;
                                                ts6Var2 = ts6Var2;
                                                ts6VarK3 = ts6VarK3;
                                                ts6VarK4 = ts6VarK4;
                                                ts6VarK5 = ts6VarK5;
                                                i32 = 6;
                                                i12 = 5;
                                                i13 = 8;
                                            }
                                            z16 = true;
                                            z17 = true;
                                            z18 = true;
                                        }
                                        i12 = i18;
                                        as3Var = as3Var;
                                    } else if (z9) {
                                        as3Var = as3Var;
                                        ts6Var2 = ts6Var2;
                                        ts6VarK3 = ts6VarK3;
                                        ts6VarK4 = ts6VarK4;
                                        ts6VarK5 = ts6VarK5;
                                        i12 = 8;
                                        i32 = z2 ? 5 : 4;
                                    } else {
                                        as3Var = as3Var;
                                        ts6Var2 = ts6Var2;
                                        ts6VarK3 = ts6VarK3;
                                        ts6VarK4 = ts6VarK4;
                                        ts6VarK5 = ts6VarK5;
                                        i12 = 8;
                                        i32 = 8;
                                    }
                                    i13 = 5;
                                    z16 = true;
                                    z17 = true;
                                    z18 = true;
                                } else {
                                    i12 = 5;
                                    i13 = 4;
                                    z16 = false;
                                    z17 = false;
                                }
                                i13 = 4;
                                z16 = true;
                                z17 = true;
                                z18 = false;
                                ts6Var2 = ts6Var2;
                            }
                            if (z17 || ts6VarK5 != ts6Var3 || or0Var2 == or0Var4) {
                                z19 = true;
                            } else {
                                z17 = false;
                                z19 = false;
                            }
                            if (z16) {
                                if (z14 && !z7 && !z9 && ts6VarK5 == ts6Var && ts6Var3 == ts6Var2) {
                                    i32 = 8;
                                    z20 = false;
                                    i17 = 8;
                                    z22 = false;
                                } else {
                                    z20 = z2;
                                    z22 = z19;
                                    i17 = i12;
                                }
                                ts6 ts6Var4 = ts6VarK5;
                                as3Var.b(ts6VarK3, ts6Var4, sq0Var.e(), f, ts6Var3, ts6VarK4, sq0Var2.e(), i32);
                                ts6VarK5 = ts6Var4;
                                i12 = i17;
                                z19 = z22;
                            } else {
                                z20 = z2;
                            }
                            if (this.g0 != 8 && ((hashSet = sq0Var2.a) == null || hashSet.size() <= 0)) {
                                return;
                            }
                            if (z17) {
                                if (z20 && ts6VarK5 != ts6Var3 && !z14 && ((or0Var2 instanceof pw) || (or0Var3 instanceof pw))) {
                                    i12 = 6;
                                }
                                as3Var.f(ts6VarK3, ts6VarK5, sq0Var.e(), i12);
                                as3Var.g(ts6VarK4, ts6Var3, -sq0Var2.e(), i12);
                            }
                            if (z20 || !z10 || (or0Var2 instanceof pw) || (or0Var3 instanceof pw) || or0Var3 == or0Var4) {
                                iMin2 = i13;
                                z21 = z19;
                            } else {
                                iMin2 = 6;
                                i12 = 6;
                                z21 = true;
                            }
                            if (z21) {
                                if (z18 && (!z9 || z3)) {
                                    if (or0Var2 != or0Var4 && or0Var3 != or0Var4) {
                                        i32 = iMin2;
                                    }
                                    if ((or0Var2 instanceof zp2) || (or0Var3 instanceof zp2)) {
                                        i32 = 5;
                                    }
                                    if ((or0Var2 instanceof pw) || (or0Var3 instanceof pw)) {
                                        i32 = 5;
                                    }
                                    if (z9) {
                                        i16 = 5;
                                    } else {
                                        i16 = i32;
                                    }
                                    iMin2 = Math.max(i16, iMin2);
                                }
                                if (z20) {
                                    iMin2 = Math.min(i12, iMin2);
                                    if (z6 || z9 || !(or0Var2 == or0Var4 || or0Var3 == or0Var4)) {
                                        i15 = iMin2;
                                    } else {
                                        i15 = 4;
                                    }
                                } else {
                                    i15 = iMin2;
                                }
                                as3Var.e(ts6VarK3, ts6VarK5, sq0Var.e(), i15);
                                as3Var.e(ts6VarK4, ts6Var3, -sq0Var2.e(), i15);
                            }
                            if (z20) {
                                if (ts6Var == ts6VarK5) {
                                    iE = sq0Var.e();
                                } else {
                                    iE = 0;
                                }
                                if (ts6VarK5 != ts6Var) {
                                    as3Var.f(ts6VarK3, ts6Var, iE, 5);
                                }
                            }
                            if (z20 || !z14 || i4 != 0 || i11 != 0) {
                                i14 = 5;
                            } else if (z14 && i27 == 3) {
                                as3Var.f(ts6VarK4, ts6VarK3, 0, 8);
                                i14 = 5;
                            } else {
                                i14 = 5;
                                as3Var.f(ts6VarK4, ts6VarK3, 0, 5);
                            }
                        } else {
                            if (ts6VarK5.C && ts6Var3.C) {
                                as3Var.b(ts6VarK3, ts6VarK5, sq0Var.e(), f, ts6Var3, ts6VarK4, sq0Var2.e(), 8);
                                if (z2 && z15) {
                                    int iE2 = sq0Var2.f != null ? sq0Var2.e() : 0;
                                    if (ts6Var3 != ts6Var2) {
                                        as3Var.f(ts6Var2, ts6VarK4, iE2, 5);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            i12 = 5;
                            i13 = 4;
                            z16 = true;
                            z17 = true;
                        }
                        z18 = false;
                        if (z17) {
                            z19 = true;
                        } else {
                            z19 = true;
                        }
                        if (z16) {
                            if (z14) {
                                z20 = z2;
                                z22 = z19;
                                i17 = i12;
                            } else {
                                z20 = z2;
                                z22 = z19;
                                i17 = i12;
                            }
                            ts6 ts6Var5 = ts6VarK5;
                            as3Var.b(ts6VarK3, ts6Var5, sq0Var.e(), f, ts6Var3, ts6VarK4, sq0Var2.e(), i32);
                            ts6VarK5 = ts6Var5;
                            i12 = i17;
                            z19 = z22;
                        } else {
                            z20 = z2;
                        }
                        if (this.g0 != 8) {
                        }
                        if (z17) {
                            if (z20) {
                                i12 = 6;
                            }
                            as3Var.f(ts6VarK3, ts6VarK5, sq0Var.e(), i12);
                            as3Var.g(ts6VarK4, ts6Var3, -sq0Var2.e(), i12);
                        }
                        if (z20) {
                            iMin2 = i13;
                            z21 = z19;
                        } else {
                            iMin2 = i13;
                            z21 = z19;
                        }
                        if (z21) {
                            if (z18) {
                                if (or0Var2 != or0Var4) {
                                    i32 = iMin2;
                                }
                                if (or0Var2 instanceof zp2) {
                                    i32 = 5;
                                } else {
                                    i32 = 5;
                                }
                                if (or0Var2 instanceof pw) {
                                    i32 = 5;
                                } else {
                                    i32 = 5;
                                }
                                if (z9) {
                                    i16 = 5;
                                } else {
                                    i16 = i32;
                                }
                                iMin2 = Math.max(i16, iMin2);
                            }
                            if (z20) {
                                iMin2 = Math.min(i12, iMin2);
                                if (z6) {
                                    i15 = iMin2;
                                } else {
                                    i15 = iMin2;
                                }
                            } else {
                                i15 = iMin2;
                            }
                            as3Var.e(ts6VarK3, ts6VarK5, sq0Var.e(), i15);
                            as3Var.e(ts6VarK4, ts6Var3, -sq0Var2.e(), i15);
                        }
                        if (z20) {
                            if (ts6Var == ts6VarK5) {
                                iE = sq0Var.e();
                            } else {
                                iE = 0;
                            }
                            if (ts6VarK5 != ts6Var) {
                                as3Var.f(ts6VarK3, ts6Var, iE, 5);
                            }
                        }
                        if (z20) {
                            i14 = 5;
                        } else {
                            i14 = 5;
                        }
                    }
                    i22 = i14;
                } else {
                    ts6Var3 = ts6VarK6;
                    as3Var.e(ts6VarK4, ts6Var3, -sq0Var2.e(), 8);
                    if (z2) {
                        as3Var.f(ts6VarK3, ts6Var, 0, 5);
                        sq0Var2 = sq0Var2;
                        i14 = 5;
                        ts6VarK4 = ts6VarK4;
                        z15 = z15;
                    }
                    z20 = z2;
                    i22 = i14;
                }
                if (z20 || !z15) {
                    return;
                }
                int iE3 = sq0Var2.f != null ? sq0Var2.e() : 0;
                if (ts6Var3 != ts6Var2) {
                    as3Var.f(ts6Var2, ts6VarK4, iE3, i22);
                    return;
                }
                return;
            }
            ts6Var3 = ts6VarK6;
            i14 = 5;
            z20 = z2;
            i22 = i14;
            if (z20) {
                return;
            } else {
                return;
            }
        }
        if (z5) {
            as3Var.e(ts6VarK4, ts6VarK3, 0, 3);
            if (i4 > 0) {
                as3Var.f(ts6VarK4, ts6VarK3, i4, i10);
            }
            if (i5 < Integer.MAX_VALUE) {
                as3Var.g(ts6VarK4, ts6VarK3, i5, i10);
            }
        } else {
            as3Var.e(ts6VarK4, ts6VarK3, iMin, i10);
        }
        z15 = z4;
        i11 = i23;
        if (z11) {
        }
        boolean z29 = z15;
        if (i26 >= 2) {
        }
    }

    public final void e(int i, or0 or0Var, int i2, int i3) {
        boolean z;
        if (i == 7) {
            if (i2 != 7) {
                if (i2 == 2 || i2 == 4) {
                    e(2, or0Var, i2, 0);
                    e(4, or0Var, i2, 0);
                    i(7).a(or0Var.i(i2), 0);
                    return;
                } else {
                    if (i2 == 3 || i2 == 5) {
                        e(3, or0Var, i2, 0);
                        e(5, or0Var, i2, 0);
                        i(7).a(or0Var.i(i2), 0);
                        return;
                    }
                    return;
                }
            }
            sq0 sq0VarI = i(2);
            sq0 sq0VarI2 = i(4);
            sq0 sq0VarI3 = i(3);
            sq0 sq0VarI4 = i(5);
            boolean z2 = true;
            if ((sq0VarI == null || !sq0VarI.h()) && (sq0VarI2 == null || !sq0VarI2.h())) {
                e(2, or0Var, 2, 0);
                e(4, or0Var, 4, 0);
                z = true;
            } else {
                z = false;
            }
            if ((sq0VarI3 == null || !sq0VarI3.h()) && (sq0VarI4 == null || !sq0VarI4.h())) {
                e(3, or0Var, 3, 0);
                e(5, or0Var, 5, 0);
            } else {
                z2 = false;
            }
            if (z && z2) {
                i(7).a(or0Var.i(7), 0);
                return;
            } else if (z) {
                i(8).a(or0Var.i(8), 0);
                return;
            } else {
                if (z2) {
                    i(9).a(or0Var.i(9), 0);
                    return;
                }
                return;
            }
        }
        if (i == 8 && (i2 == 2 || i2 == 4)) {
            sq0 sq0VarI5 = i(2);
            sq0 sq0VarI6 = or0Var.i(i2);
            sq0 sq0VarI7 = i(4);
            sq0VarI5.a(sq0VarI6, 0);
            sq0VarI7.a(sq0VarI6, 0);
            i(8).a(sq0VarI6, 0);
            return;
        }
        if (i == 9 && (i2 == 3 || i2 == 5)) {
            sq0 sq0VarI8 = or0Var.i(i2);
            i(3).a(sq0VarI8, 0);
            i(5).a(sq0VarI8, 0);
            i(9).a(sq0VarI8, 0);
            return;
        }
        if (i == 8 && i2 == 8) {
            i(2).a(or0Var.i(2), 0);
            i(4).a(or0Var.i(4), 0);
            i(8).a(or0Var.i(i2), 0);
            return;
        }
        if (i == 9 && i2 == 9) {
            i(3).a(or0Var.i(3), 0);
            i(5).a(or0Var.i(5), 0);
            i(9).a(or0Var.i(i2), 0);
            return;
        }
        sq0 sq0VarI9 = i(i);
        sq0 sq0VarI10 = or0Var.i(i2);
        if (sq0VarI9.i(sq0VarI10)) {
            if (i == 6) {
                sq0 sq0VarI11 = i(3);
                sq0 sq0VarI12 = i(5);
                if (sq0VarI11 != null) {
                    sq0VarI11.j();
                }
                if (sq0VarI12 != null) {
                    sq0VarI12.j();
                }
            } else if (i == 3 || i == 5) {
                sq0 sq0VarI13 = i(6);
                if (sq0VarI13 != null) {
                    sq0VarI13.j();
                }
                sq0 sq0VarI14 = i(7);
                if (sq0VarI14.f != sq0VarI10) {
                    sq0VarI14.j();
                }
                sq0 sq0VarF = i(i).f();
                sq0 sq0VarI15 = i(9);
                if (sq0VarI15.h()) {
                    sq0VarF.j();
                    sq0VarI15.j();
                }
            } else if (i == 2 || i == 4) {
                sq0 sq0VarI16 = i(7);
                if (sq0VarI16.f != sq0VarI10) {
                    sq0VarI16.j();
                }
                sq0 sq0VarF2 = i(i).f();
                sq0 sq0VarI17 = i(8);
                if (sq0VarI17.h()) {
                    sq0VarF2.j();
                    sq0VarI17.j();
                }
            }
            sq0VarI9.a(sq0VarI10, i3);
        }
    }

    public final void f(sq0 sq0Var, sq0 sq0Var2, int i) {
        if (sq0Var.d == this) {
            e(sq0Var.e, sq0Var2.d, sq0Var2.e, i);
        }
    }

    public final void g(as3 as3Var) {
        as3Var.k(this.I);
        as3Var.k(this.J);
        as3Var.k(this.K);
        as3Var.k(this.L);
        if (this.a0 > 0) {
            as3Var.k(this.M);
        }
    }

    public final void h() {
        if (this.d == null) {
            ut2 ut2Var = new ut2(this);
            ((w28) ut2Var).h.e = 4;
            ((w28) ut2Var).i.e = 5;
            ((w28) ut2Var).f = 0;
            this.d = ut2Var;
        }
        if (this.e == null) {
            jt7 jt7Var = new jt7(this);
            ee1 ee1Var = new ee1(jt7Var);
            jt7Var.k = ee1Var;
            jt7Var.l = null;
            ((w28) jt7Var).h.e = 6;
            ((w28) jt7Var).i.e = 7;
            ee1Var.e = 8;
            ((w28) jt7Var).f = 1;
            this.e = jt7Var;
        }
    }

    public sq0 i(int i) {
        switch (bv0.y(i)) {
            case 0:
                return null;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                return this.I;
            case 2:
                return this.J;
            case 3:
                return this.K;
            case 4:
                return this.L;
            case 5:
                return this.M;
            case 6:
                return this.P;
            case 7:
                return this.N;
            case 8:
                return this.O;
            default:
                p70.g(bv0.x(i));
                return null;
        }
    }

    public final int j(int i) {
        int[] iArr = this.p0;
        if (i == 0) {
            return iArr[0];
        }
        if (i == 1) {
            return iArr[1];
        }
        return 0;
    }

    public final int k() {
        if (this.g0 == 8) {
            return 0;
        }
        return this.V;
    }

    public final or0 l(int i) {
        sq0 sq0Var;
        sq0 sq0Var2;
        if (i != 0) {
            if (i == 1 && (sq0Var2 = (sq0Var = this.L).f) != null && sq0Var2.f == sq0Var) {
                return sq0Var2.d;
            }
            return null;
        }
        sq0 sq0Var3 = this.K;
        sq0 sq0Var4 = sq0Var3.f;
        if (sq0Var4 == null || sq0Var4.f != sq0Var3) {
            return null;
        }
        return sq0Var4.d;
    }

    public final or0 m(int i) {
        sq0 sq0Var;
        sq0 sq0Var2;
        if (i != 0) {
            if (i == 1 && (sq0Var2 = (sq0Var = this.J).f) != null && sq0Var2.f == sq0Var) {
                return sq0Var2.d;
            }
            return null;
        }
        sq0 sq0Var3 = this.I;
        sq0 sq0Var4 = sq0Var3.f;
        if (sq0Var4 == null || sq0Var4.f != sq0Var3) {
            return null;
        }
        return sq0Var4.d;
    }

    public void n(StringBuilder sb) {
        sb.append("  " + this.j + ":{\n");
        StringBuilder sb2 = new StringBuilder("    actualWidth:");
        sb2.append(this.U);
        sb.append(sb2.toString());
        sb.append("\n");
        sb.append("    actualHeight:" + this.V);
        sb.append("\n");
        sb.append("    actualLeft:" + this.Y);
        sb.append("\n");
        sb.append("    actualTop:" + this.Z);
        sb.append("\n");
        p(sb, "left", this.I);
        p(sb, "top", this.J);
        p(sb, "right", this.K);
        p(sb, "bottom", this.L);
        p(sb, "baseline", this.M);
        p(sb, "centerX", this.N);
        p(sb, "centerY", this.O);
        int i = this.U;
        int i2 = this.b0;
        int[] iArr = this.C;
        int i3 = iArr[0];
        int i4 = this.u;
        int i5 = this.r;
        float f = this.w;
        int[] iArr2 = this.p0;
        int i6 = iArr2[0];
        float[] fArr = this.k0;
        float f2 = fArr[0];
        o(sb, "    width", i, i2, i3, i4, i5, f, i6);
        int i7 = this.V;
        int i8 = this.c0;
        int i9 = iArr[1];
        int i10 = this.x;
        int i11 = this.s;
        float f3 = this.z;
        int i12 = iArr2[1];
        float f4 = fArr[1];
        o(sb, "    height", i7, i8, i9, i10, i11, f3, i12);
        float f5 = this.W;
        int i13 = this.X;
        if (f5 != 0.0f) {
            sb.append("    dimensionRatio");
            sb.append(" :  [");
            sb.append(f5);
            sb.append(",");
            sb.append(i13);
            sb.append("");
            sb.append("],\n");
        }
        H(sb, "    horizontalBias", this.d0, 0.5f);
        H(sb, "    verticalBias", this.e0, 0.5f);
        G(this.i0, 0, "    horizontalChainStyle", sb);
        G(this.j0, 0, "    verticalChainStyle", sb);
        sb.append("  }");
    }

    public final int q() {
        if (this.g0 == 8) {
            return 0;
        }
        return this.U;
    }

    public final int r() {
        or0 or0Var = this.T;
        return (or0Var == null || !(or0Var instanceof pr0)) ? this.Y : ((pr0) or0Var).x0 + this.Y;
    }

    public final int s() {
        or0 or0Var = this.T;
        return (or0Var == null || !(or0Var instanceof pr0)) ? this.Z : ((pr0) or0Var).y0 + this.Z;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x003a */
    /* JADX WARN: Code duplicated, block: B:30:0x003b */
    public final boolean t(int i) {
        if (i == 0) {
            if ((this.I.f != null ? 1 : 0) + (this.K.f != null ? 1 : 0) < 2) {
                return true;
            }
            return false;
        }
        if ((this.J.f != null ? 1 : 0) + (this.L.f != null ? 1 : 0) + (this.M.f != null ? 1 : 0) < 2) {
            return true;
        }
        return false;
    }

    public String toString() {
        StringBuilder sbM = bv0.m("");
        sbM.append(this.h0 != null ? bv0.j(new StringBuilder("id: "), this.h0, " ") : "");
        sbM.append("(");
        sbM.append(this.Y);
        sbM.append(", ");
        sbM.append(this.Z);
        sbM.append(") - (");
        sbM.append(this.U);
        sbM.append(" x ");
        return dr0.l(sbM, this.V, ")");
    }

    public final boolean u(int i, int i2) {
        sq0 sq0Var;
        sq0 sq0Var2;
        sq0 sq0Var3;
        sq0 sq0Var4;
        if (i == 0) {
            sq0 sq0Var5 = this.I;
            sq0 sq0Var6 = sq0Var5.f;
            if (sq0Var6 == null || !sq0Var6.c || (sq0Var4 = (sq0Var3 = this.K).f) == null || !sq0Var4.c) {
                return false;
            }
            return (sq0Var4.d() - sq0Var3.e()) - (sq0Var5.e() + sq0Var5.f.d()) >= i2;
        }
        sq0 sq0Var7 = this.J;
        sq0 sq0Var8 = sq0Var7.f;
        if (sq0Var8 == null || !sq0Var8.c || (sq0Var2 = (sq0Var = this.L).f) == null || !sq0Var2.c) {
            return false;
        }
        return (sq0Var2.d() - sq0Var.e()) - (sq0Var7.e() + sq0Var7.f.d()) >= i2;
    }

    public final void v(int i, int i2, int i3, int i4, or0 or0Var) {
        i(i).b(or0Var.i(i2), i3, i4, true);
    }

    public final boolean w(int i) {
        sq0 sq0Var;
        sq0 sq0Var2;
        int i2 = i * 2;
        sq0[] sq0VarArr = this.Q;
        sq0 sq0Var3 = sq0VarArr[i2];
        sq0 sq0Var4 = sq0Var3.f;
        return (sq0Var4 == null || sq0Var4.f == sq0Var3 || (sq0Var2 = (sq0Var = sq0VarArr[i2 + 1]).f) == null || sq0Var2.f != sq0Var) ? false : true;
    }

    public final boolean x() {
        sq0 sq0Var = this.I;
        sq0 sq0Var2 = sq0Var.f;
        if (sq0Var2 != null && sq0Var2.f == sq0Var) {
            return true;
        }
        sq0 sq0Var3 = this.K;
        sq0 sq0Var4 = sq0Var3.f;
        return sq0Var4 != null && sq0Var4.f == sq0Var3;
    }

    public final boolean y() {
        sq0 sq0Var = this.J;
        sq0 sq0Var2 = sq0Var.f;
        if (sq0Var2 != null && sq0Var2.f == sq0Var) {
            return true;
        }
        sq0 sq0Var3 = this.L;
        sq0 sq0Var4 = sq0Var3.f;
        return sq0Var4 != null && sq0Var4.f == sq0Var3;
    }

    public final boolean z() {
        return this.g && this.g0 != 8;
    }
}
