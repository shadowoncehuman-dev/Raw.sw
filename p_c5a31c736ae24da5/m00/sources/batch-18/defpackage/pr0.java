package defpackage;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class pr0 extends or0 {
    public int A0;
    public ie0[] B0;
    public ie0[] C0;
    public int D0;
    public boolean E0;
    public boolean F0;
    public WeakReference G0;
    public WeakReference H0;
    public WeakReference I0;
    public WeakReference J0;
    public final HashSet K0;
    public final gz L0;
    public ArrayList q0 = new ArrayList();
    public final n21 r0;
    public final de1 s0;
    public int t0;
    public yc5 u0;
    public boolean v0;
    public final as3 w0;
    public int x0;
    public int y0;
    public int z0;

    public pr0() {
        n21 n21Var = new n21();
        n21Var.x = new ArrayList();
        n21Var.y = new gz();
        n21Var.z = this;
        this.r0 = n21Var;
        de1 de1Var = new de1();
        de1Var.a = true;
        de1Var.b = true;
        de1Var.e = new ArrayList();
        new ArrayList();
        de1Var.g = null;
        de1Var.h = new gz();
        de1Var.f = new ArrayList();
        de1Var.c = this;
        de1Var.d = this;
        this.s0 = de1Var;
        this.u0 = null;
        this.v0 = false;
        this.w0 = new as3();
        this.z0 = 0;
        this.A0 = 0;
        this.B0 = new ie0[4];
        this.C0 = new ie0[4];
        this.D0 = 257;
        this.E0 = false;
        this.F0 = false;
        this.G0 = null;
        this.H0 = null;
        this.I0 = null;
        this.J0 = null;
        this.K0 = new HashSet();
        this.L0 = new gz();
    }

    public static void V(or0 or0Var, yc5 yc5Var, gz gzVar) {
        int i;
        int i2;
        if (yc5Var == null) {
            return;
        }
        int i3 = or0Var.g0;
        int[] iArr = or0Var.t;
        if (i3 == 8 || (or0Var instanceof zp2) || (or0Var instanceof pw)) {
            gzVar.e = 0;
            gzVar.f = 0;
            return;
        }
        int[] iArr2 = or0Var.p0;
        gzVar.a = iArr2[0];
        gzVar.b = iArr2[1];
        gzVar.c = or0Var.q();
        gzVar.d = or0Var.k();
        gzVar.i = false;
        gzVar.j = 0;
        boolean z = gzVar.a == 3;
        boolean z2 = gzVar.b == 3;
        boolean z3 = z && or0Var.W > 0.0f;
        boolean z4 = z2 && or0Var.W > 0.0f;
        if (z && or0Var.t(0) && or0Var.r == 0 && !z3) {
            gzVar.a = 2;
            if (z2 && or0Var.s == 0) {
                gzVar.a = 1;
            }
            z = false;
        }
        if (z2 && or0Var.t(1) && or0Var.s == 0 && !z4) {
            gzVar.b = 2;
            if (z && or0Var.r == 0) {
                gzVar.b = 1;
            }
            z2 = false;
        }
        if (or0Var.A()) {
            gzVar.a = 1;
            z = false;
        }
        if (or0Var.B()) {
            gzVar.b = 1;
            z2 = false;
        }
        if (z3) {
            if (iArr[0] == 4) {
                gzVar.a = 1;
            } else if (!z2) {
                if (gzVar.b == 1) {
                    i2 = gzVar.d;
                } else {
                    gzVar.a = 2;
                    yc5Var.d(or0Var, gzVar);
                    i2 = gzVar.f;
                }
                gzVar.a = 1;
                gzVar.c = (int) (or0Var.W * i2);
            }
        }
        if (z4) {
            if (iArr[1] == 4) {
                gzVar.b = 1;
            } else if (!z) {
                if (gzVar.a == 1) {
                    i = gzVar.c;
                } else {
                    gzVar.b = 2;
                    yc5Var.d(or0Var, gzVar);
                    i = gzVar.e;
                }
                gzVar.b = 1;
                int i4 = or0Var.X;
                float f = or0Var.W;
                if (i4 == -1) {
                    gzVar.d = (int) (i / f);
                } else {
                    gzVar.d = (int) (f * i);
                }
            }
        }
        yc5Var.d(or0Var, gzVar);
        or0Var.O(gzVar.e);
        or0Var.L(gzVar.f);
        or0Var.E = gzVar.h;
        or0Var.I(gzVar.g);
        gzVar.j = 0;
    }

    public final void C() {
        this.w0.t();
        this.x0 = 0;
        this.y0 = 0;
        this.q0.clear();
        super.C();
    }

    public final void F(n21 n21Var) {
        super.F(n21Var);
        int size = this.q0.size();
        for (int i = 0; i < size; i++) {
            ((or0) this.q0.get(i)).F(n21Var);
        }
    }

    public final void P(boolean z, boolean z2) {
        super.P(z, z2);
        int size = this.q0.size();
        for (int i = 0; i < size; i++) {
            ((or0) this.q0.get(i)).P(z, z2);
        }
    }

    public final void R(or0 or0Var, int i) {
        if (i == 0) {
            int i2 = this.z0 + 1;
            ie0[] ie0VarArr = this.C0;
            if (i2 >= ie0VarArr.length) {
                this.C0 = (ie0[]) Arrays.copyOf(ie0VarArr, ie0VarArr.length * 2);
            }
            ie0[] ie0VarArr2 = this.C0;
            int i3 = this.z0;
            ie0VarArr2[i3] = new ie0(or0Var, 0, this.v0);
            this.z0 = i3 + 1;
            return;
        }
        if (i == 1) {
            int i4 = this.A0 + 1;
            ie0[] ie0VarArr3 = this.B0;
            if (i4 >= ie0VarArr3.length) {
                this.B0 = (ie0[]) Arrays.copyOf(ie0VarArr3, ie0VarArr3.length * 2);
            }
            ie0[] ie0VarArr4 = this.B0;
            int i5 = this.A0;
            ie0VarArr4[i5] = new ie0(or0Var, 1, this.v0);
            this.A0 = i5 + 1;
        }
    }

    public final void S(as3 as3Var) {
        pr0 pr0Var;
        as3 as3Var2;
        boolean zW = W(64);
        b(as3Var, zW);
        int size = this.q0.size();
        boolean z = false;
        for (int i = 0; i < size; i++) {
            or0 or0Var = (or0) this.q0.get(i);
            boolean[] zArr = or0Var.S;
            zArr[0] = false;
            zArr[1] = false;
            if (or0Var instanceof pw) {
                z = true;
            }
        }
        if (z) {
            for (int i2 = 0; i2 < size; i2++) {
                or0 or0Var2 = (or0) this.q0.get(i2);
                if (or0Var2 instanceof pw) {
                    pw pwVar = (pw) or0Var2;
                    for (int i3 = 0; i3 < ((zr2) pwVar).r0; i3++) {
                        or0 or0Var3 = ((zr2) pwVar).q0[i3];
                        if (pwVar.t0 || or0Var3.c()) {
                            int i4 = pwVar.s0;
                            if (i4 == 0 || i4 == 1) {
                                or0Var3.S[0] = true;
                            } else if (i4 == 2 || i4 == 3) {
                                or0Var3.S[1] = true;
                            }
                        }
                    }
                }
            }
        }
        HashSet hashSet = this.K0;
        hashSet.clear();
        for (int i5 = 0; i5 < size; i5++) {
            or0 or0Var4 = (or0) this.q0.get(i5);
            or0Var4.getClass();
            boolean z2 = or0Var4 instanceof tb2;
            if (z2 || (or0Var4 instanceof zp2)) {
                if (z2) {
                    hashSet.add(or0Var4);
                } else {
                    or0Var4.b(as3Var, zW);
                }
            }
        }
        while (hashSet.size() > 0) {
            int size2 = hashSet.size();
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                tb2 tb2Var = (tb2) ((or0) it.next());
                for (int i6 = 0; i6 < ((zr2) tb2Var).r0; i6++) {
                    if (hashSet.contains(((zr2) tb2Var).q0[i6])) {
                        tb2Var.b(as3Var, zW);
                        hashSet.remove(tb2Var);
                        break;
                    }
                }
            }
            if (size2 == hashSet.size()) {
                Iterator it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    ((or0) it2.next()).b(as3Var, zW);
                }
                hashSet.clear();
            }
        }
        if (as3.q) {
            HashSet<or0> hashSet2 = new HashSet();
            for (int i7 = 0; i7 < size; i7++) {
                or0 or0Var5 = (or0) this.q0.get(i7);
                or0Var5.getClass();
                if (!(or0Var5 instanceof tb2) && !(or0Var5 instanceof zp2)) {
                    hashSet2.add(or0Var5);
                }
            }
            pr0Var = this;
            as3Var2 = as3Var;
            pr0Var.a(this, as3Var2, hashSet2, ((or0) this).p0[0] == 2 ? 0 : 1, false);
            for (or0 or0Var6 : hashSet2) {
                tn2.d(pr0Var, as3Var2, or0Var6);
                or0Var6.b(as3Var2, zW);
            }
        } else {
            pr0Var = this;
            as3Var2 = as3Var;
            for (int i8 = 0; i8 < size; i8++) {
                or0 or0Var7 = (or0) pr0Var.q0.get(i8);
                if (or0Var7 instanceof pr0) {
                    int[] iArr = or0Var7.p0;
                    int i9 = iArr[0];
                    int i10 = iArr[1];
                    if (i9 == 2) {
                        or0Var7.M(1);
                    }
                    if (i10 == 2) {
                        or0Var7.N(1);
                    }
                    or0Var7.b(as3Var2, zW);
                    if (i9 == 2) {
                        or0Var7.M(i9);
                    }
                    if (i10 == 2) {
                        or0Var7.N(i10);
                    }
                } else {
                    tn2.d(pr0Var, as3Var2, or0Var7);
                    if (!(or0Var7 instanceof tb2) && !(or0Var7 instanceof zp2)) {
                        or0Var7.b(as3Var2, zW);
                    }
                }
            }
        }
        if (pr0Var.z0 > 0) {
            qx4.b(pr0Var, as3Var2, null, 0);
        }
        if (pr0Var.A0 > 0) {
            qx4.b(pr0Var, as3Var2, null, 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x009b */
    public final boolean T(int i, boolean z) {
        boolean z2;
        de1 de1Var = this.s0;
        ArrayList<w28> arrayList = (ArrayList) de1Var.e;
        pr0 pr0Var = (pr0) de1Var.c;
        boolean z3 = false;
        int iJ = pr0Var.j(0);
        int iJ2 = pr0Var.j(1);
        int iR = pr0Var.r();
        int iS = pr0Var.s();
        if (z && (iJ == 2 || iJ2 == 2)) {
            for (w28 w28Var : arrayList) {
                if (w28Var.f == i && !w28Var.k()) {
                    z = false;
                    break;
                }
            }
            if (i == 0) {
                if (z && iJ == 2) {
                    pr0Var.M(1);
                    pr0Var.O(de1Var.e(pr0Var, 0));
                    ((w28) ((or0) pr0Var).d).e.d(pr0Var.q());
                }
            } else if (z && iJ2 == 2) {
                pr0Var.N(1);
                pr0Var.L(de1Var.e(pr0Var, 1));
                ((w28) ((or0) pr0Var).e).e.d(pr0Var.k());
            }
        }
        int[] iArr = ((or0) pr0Var).p0;
        if (i == 0) {
            int i2 = iArr[0];
            if (i2 == 1 || i2 == 4) {
                int iQ = pr0Var.q() + iR;
                ((w28) ((or0) pr0Var).d).i.d(iQ);
                ((w28) ((or0) pr0Var).d).e.d(iQ - iR);
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            int i3 = iArr[1];
            if (i3 == 1 || i3 == 4) {
                int iK = pr0Var.k() + iS;
                ((w28) ((or0) pr0Var).e).i.d(iK);
                ((w28) ((or0) pr0Var).e).e.d(iK - iS);
                z2 = true;
            } else {
                z2 = false;
            }
        }
        de1Var.i();
        for (w28 w28Var2 : arrayList) {
            if (w28Var2.f == i && (w28Var2.b != pr0Var || w28Var2.g)) {
                w28Var2.e();
            }
        }
        for (w28 w28Var3 : arrayList) {
            if (w28Var3.f == i && (z2 || w28Var3.b != pr0Var)) {
                if (!w28Var3.h.j || !w28Var3.i.j || (!(w28Var3 instanceof je0) && !((ee1) w28Var3.e).j)) {
                    pr0Var.M(iJ);
                    pr0Var.N(iJ2);
                    return z3;
                }
            }
        }
        z3 = true;
        pr0Var.M(iJ);
        pr0Var.N(iJ2);
        return z3;
    }

    /* JADX WARN: Code duplicated, block: B:361:0x061f */
    /* JADX WARN: Code duplicated, block: B:375:0x064e */
    /* JADX WARN: Code duplicated, block: B:400:0x0697 */
    /* JADX WARN: Code duplicated, block: B:405:0x06a8 */
    /* JADX WARN: Code duplicated, block: B:412:0x06b7 */
    /* JADX WARN: Code duplicated, block: B:415:0x06bf */
    /* JADX WARN: Code duplicated, block: B:417:0x06cb */
    /* JADX WARN: Code duplicated, block: B:421:0x06dc */
    /* JADX WARN: Code duplicated, block: B:424:0x06ee */
    /* JADX WARN: Code duplicated, block: B:440:0x0735 */
    /* JADX WARN: Code duplicated, block: B:473:0x07b4 */
    /* JADX WARN: Code duplicated, block: B:478:0x07d7 */
    /* JADX WARN: Code duplicated, block: B:480:0x07f0 */
    /* JADX WARN: Code duplicated, block: B:482:0x0804 */
    /* JADX WARN: Code duplicated, block: B:484:0x0808 */
    /* JADX WARN: Code duplicated, block: B:487:0x0814 */
    /* JADX WARN: Code duplicated, block: B:489:0x081b */
    /* JADX WARN: Code duplicated, block: B:493:0x082e */
    /* JADX WARN: Code duplicated, block: B:498:0x083b */
    /* JADX WARN: Code duplicated, block: B:501:0x0870 */
    /* JADX WARN: Code duplicated, block: B:503:0x0876 */
    /* JADX WARN: Code duplicated, block: B:505:0x0881 */
    /* JADX WARN: Code duplicated, block: B:510:0x08a0 */
    /* JADX WARN: Code duplicated, block: B:511:0x08ac */
    /* JADX WARN: Code duplicated, block: B:514:0x08bf */
    /* JADX WARN: Code duplicated, block: B:515:0x08c7 */
    /* JADX WARN: Code duplicated, block: B:517:0x08cb */
    /* JADX WARN: Code duplicated, block: B:519:0x08d2 */
    /* JADX WARN: Code duplicated, block: B:522:0x08da */
    /* JADX WARN: Code duplicated, block: B:525:0x08e8 */
    /* JADX WARN: Code duplicated, block: B:529:0x08fc */
    /* JADX WARN: Code duplicated, block: B:530:0x0900 */
    /* JADX WARN: Code duplicated, block: B:532:0x0904 */
    /* JADX WARN: Code duplicated, block: B:536:0x0912 */
    /* JADX WARN: Code duplicated, block: B:597:0x06d0 */
    /* JADX WARN: Code duplicated, block: B:600:0x0905 */
    /* JADX WARN: Code duplicated, block: B:62:0x012c */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r0v84 */
    /* JADX WARN: Type inference failed for: r0v85 */
    /* JADX WARN: Type inference failed for: r0v86 */
    /* JADX WARN: Type inference failed for: r0v87 */
    /* JADX WARN: Type inference failed for: r0v88 */
    /* JADX WARN: Type inference failed for: r0v89 */
    /* JADX WARN: Type inference failed for: r0v90 */
    /* JADX WARN: Type inference failed for: r0v91 */
    /* JADX WARN: Type inference failed for: r0v92 */
    /* JADX WARN: Type inference failed for: r10v10, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v47 */
    /* JADX WARN: Type inference failed for: r13v48 */
    /* JADX WARN: Type inference failed for: r13v49 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX WARN: Type inference failed for: r17v4 */
    /* JADX WARN: Type inference failed for: r21v0 */
    /* JADX WARN: Type inference failed for: r21v1 */
    /* JADX WARN: Type inference failed for: r21v2 */
    /* JADX WARN: Type inference failed for: r23v1 */
    /* JADX WARN: Type inference failed for: r23v10 */
    /* JADX WARN: Type inference failed for: r23v11 */
    /* JADX WARN: Type inference failed for: r23v12 */
    /* JADX WARN: Type inference failed for: r23v13 */
    /* JADX WARN: Type inference failed for: r23v16 */
    /* JADX WARN: Type inference failed for: r23v2 */
    /* JADX WARN: Type inference failed for: r23v27 */
    /* JADX WARN: Type inference failed for: r23v28 */
    /* JADX WARN: Type inference failed for: r23v3 */
    /* JADX WARN: Type inference failed for: r23v35 */
    /* JADX WARN: Type inference failed for: r23v36 */
    /* JADX WARN: Type inference failed for: r23v37 */
    /* JADX WARN: Type inference failed for: r23v38 */
    /* JADX WARN: Type inference failed for: r23v39 */
    /* JADX WARN: Type inference failed for: r23v4 */
    /* JADX WARN: Type inference failed for: r23v40 */
    /* JADX WARN: Type inference failed for: r23v41 */
    /* JADX WARN: Type inference failed for: r23v42 */
    /* JADX WARN: Type inference failed for: r23v43 */
    /* JADX WARN: Type inference failed for: r23v44 */
    /* JADX WARN: Type inference failed for: r23v45 */
    /* JADX WARN: Type inference failed for: r23v5 */
    /* JADX WARN: Type inference failed for: r23v53 */
    /* JADX WARN: Type inference failed for: r23v54 */
    /* JADX WARN: Type inference failed for: r23v6 */
    /* JADX WARN: Type inference failed for: r23v7 */
    /* JADX WARN: Type inference failed for: r23v8 */
    /* JADX WARN: Type inference failed for: r23v9 */
    /* JADX WARN: Type inference failed for: r33v0, types: [or0, pr0] */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v126, types: [int] */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v68 */
    /* JADX WARN: Type inference failed for: r3v94, types: [int] */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v66, types: [int] */
    /* JADX WARN: Type inference failed for: r6v80, types: [int] */
    public final void U() {
        ?? r21;
        sq0 sq0Var;
        ?? r23;
        int i;
        boolean z;
        boolean z2;
        char c;
        boolean z3;
        int i2;
        boolean zW;
        ?? r13;
        int i3;
        boolean z4;
        ?? r24;
        boolean z5;
        int i4;
        Exception e;
        ?? r25;
        ?? r26;
        boolean z6;
        int i5;
        boolean z7;
        int iMax;
        ?? r10;
        ?? r17;
        boolean z8;
        int iMax2;
        ?? r0;
        boolean z9;
        boolean z10;
        ?? r1;
        ?? r14;
        int i6;
        boolean z11;
        boolean z12;
        ?? r2;
        int i7;
        int iMax3;
        int iMax4;
        int iMax5;
        int iMax6;
        boolean zW2;
        int size;
        int i8;
        boolean z13;
        or0 or0Var;
        boolean z14;
        int i9;
        ?? r27;
        WeakReference weakReference;
        WeakReference weakReference2;
        WeakReference weakReference3;
        WeakReference weakReference4;
        sq0 sq0Var2;
        or0 or0Var2;
        ?? r28;
        v28 v28Var;
        v28 v28Var2;
        int iB;
        int i10;
        ArrayList arrayList;
        v28 v28Var3;
        v28 v28Var4;
        boolean z15;
        ArrayList arrayList2;
        ArrayList arrayList3;
        int i11;
        boolean z16;
        boolean[] zArr = tn2.b;
        ((or0) this).Y = 0;
        ((or0) this).Z = 0;
        this.E0 = false;
        this.F0 = false;
        int size2 = this.q0.size();
        int iMax7 = Math.max(0, q());
        int iMax8 = Math.max(0, k());
        int[] iArr = ((or0) this).p0;
        int i12 = iArr[1];
        int i13 = iArr[0];
        int i14 = this.t0;
        sq0 sq0Var3 = ((or0) this).J;
        sq0 sq0Var4 = ((or0) this).I;
        if (i14 == 0 && tn2.h(this.D0, 1)) {
            yc5 yc5Var = this.u0;
            int i15 = iArr[0];
            int i16 = iArr[1];
            E();
            ArrayList arrayList4 = this.q0;
            int size3 = arrayList4.size();
            for (int i17 = 0; i17 < size3; i17++) {
                ((or0) arrayList4.get(i17)).E();
            }
            boolean z17 = this.v0;
            if (i15 == 1) {
                J(0, q());
            } else {
                sq0Var4.l(0);
                ((or0) this).Y = 0;
            }
            int i18 = 0;
            boolean z18 = false;
            boolean z19 = false;
            while (i18 < size3) {
                int i19 = i18;
                or0 or0Var3 = (or0) arrayList4.get(i18);
                int[] iArr2 = iArr;
                if (or0Var3 instanceof zp2) {
                    zp2 zp2Var = (zp2) or0Var3;
                    z16 = z18;
                    if (zp2Var.u0 == 1) {
                        int i20 = zp2Var.r0;
                        if (i20 != -1) {
                            zp2Var.R(i20);
                        } else if (zp2Var.s0 != -1 && A()) {
                            zp2Var.R(q() - zp2Var.s0);
                        } else if (A()) {
                            zp2Var.R((int) ((zp2Var.q0 * q()) + 0.5f));
                        }
                        z16 = true;
                    }
                    z18 = z16;
                } else {
                    z16 = z18;
                    if ((or0Var3 instanceof pw) && ((pw) or0Var3).U() == 0) {
                        z18 = z16;
                        z19 = true;
                    } else {
                        z18 = z16;
                    }
                }
                i18 = i19 + 1;
                iArr = iArr2;
            }
            r21 = iArr;
            r28 = z18;
            if (r28 != 0) {
                for (int i21 = 0; i21 < size3; i21 = i11 + 1) {
                    or0 or0Var4 = (or0) arrayList4.get(i21);
                    if (or0Var4 instanceof zp2) {
                        zp2 zp2Var2 = (zp2) or0Var4;
                        i11 = i21;
                        if (zp2Var2.u0 == 1) {
                            hm5.X(0, zp2Var2, yc5Var, z17);
                        }
                    } else {
                        i11 = i21;
                    }
                }
            }
            hm5.X(0, this, yc5Var, z17);
            if (z19) {
                for (int i22 = 0; i22 < size3; i22++) {
                    or0 or0Var5 = (or0) arrayList4.get(i22);
                    if (or0Var5 instanceof pw) {
                        pw pwVar = (pw) or0Var5;
                        if (pwVar.U() == 0 && pwVar.T()) {
                            hm5.X(1, pwVar, yc5Var, z17);
                        }
                    }
                }
            }
            if (i16 == 1) {
                K(0, k());
            } else {
                sq0Var3.l(0);
                ((or0) this).Z = 0;
            }
            int i23 = 0;
            boolean z20 = false;
            boolean z21 = false;
            while (i23 < size3) {
                or0 or0Var6 = (or0) arrayList4.get(i23);
                int i24 = i23;
                if (or0Var6 instanceof zp2) {
                    zp2 zp2Var3 = (zp2) or0Var6;
                    if (zp2Var3.u0 == 0) {
                        int i25 = zp2Var3.r0;
                        if (i25 != -1) {
                            zp2Var3.R(i25);
                        } else if (zp2Var3.s0 != -1 && B()) {
                            zp2Var3.R(k() - zp2Var3.s0);
                        } else if (B()) {
                            zp2Var3.R((int) ((zp2Var3.q0 * k()) + 0.5f));
                        }
                        z20 = true;
                    }
                } else if ((or0Var6 instanceof pw) && ((pw) or0Var6).U() == 1) {
                    z21 = true;
                }
                i23 = i24 + 1;
            }
            if (z20) {
                for (int i26 = 0; i26 < size3; i26++) {
                    or0 or0Var7 = (or0) arrayList4.get(i26);
                    if (or0Var7 instanceof zp2) {
                        zp2 zp2Var4 = (zp2) or0Var7;
                        if (zp2Var4.u0 == 0) {
                            hm5.l0(1, zp2Var4, yc5Var);
                        }
                    }
                }
            }
            hm5.l0(0, this, yc5Var);
            if (z21) {
                for (int i27 = 0; i27 < size3; i27++) {
                    or0 or0Var8 = (or0) arrayList4.get(i27);
                    if (or0Var8 instanceof pw) {
                        pw pwVar2 = (pw) or0Var8;
                        if (pwVar2.U() == 1 && pwVar2.T()) {
                            hm5.l0(1, pwVar2, yc5Var);
                        }
                    }
                }
            }
            for (int i28 = 0; i28 < size3; i28++) {
                or0 or0Var9 = (or0) arrayList4.get(i28);
                if (or0Var9.z() && hm5.G(or0Var9)) {
                    V(or0Var9, yc5Var, hm5.a);
                    if (!(or0Var9 instanceof zp2)) {
                        hm5.X(0, or0Var9, yc5Var, z17);
                        hm5.l0(0, or0Var9, yc5Var);
                    } else if (((zp2) or0Var9).u0 == 0) {
                        hm5.l0(0, or0Var9, yc5Var);
                    } else {
                        hm5.X(0, or0Var9, yc5Var, z17);
                    }
                }
            }
            for (int i29 = 0; i29 < size2; i29++) {
                or0 or0Var10 = (or0) this.q0.get(i29);
                if (or0Var10.z() && !(or0Var10 instanceof zp2) && !(or0Var10 instanceof pw) && !(or0Var10 instanceof tb2) && !or0Var10.F) {
                    int iJ = or0Var10.j(0);
                    int iJ2 = or0Var10.j(1);
                    if (iJ != 3 || or0Var10.r == 1 || iJ2 != 3 || or0Var10.s == 1) {
                        V(or0Var10, this.u0, new gz());
                    }
                }
            }
        } else {
            r21 = iArr;
        }
        as3 as3Var = this.w0;
        if (size2 > 2 && ((i13 == 2 || i12 == 2) && tn2.h(this.D0, 1024))) {
            yc5 yc5Var2 = this.u0;
            ArrayList arrayList5 = this.q0;
            int size4 = arrayList5.size();
            int i30 = 0;
            while (true) {
                if (i30 >= size4) {
                    sq0Var = sq0Var4;
                    int i31 = 0;
                    ArrayList arrayList6 = null;
                    ArrayList arrayList7 = null;
                    ArrayList arrayList8 = null;
                    ArrayList arrayList9 = null;
                    ArrayList arrayList10 = null;
                    ArrayList arrayList11 = null;
                    while (i31 < size4) {
                        int i32 = i31;
                        or0 or0Var11 = (or0) arrayList5.get(i31);
                        ArrayList arrayList12 = arrayList6;
                        ?? r3 = r21[0];
                        ArrayList arrayList13 = arrayList7;
                        ?? r6 = r21[1];
                        ArrayList arrayList14 = arrayList8;
                        int[] iArr3 = or0Var11.p0;
                        ArrayList arrayList15 = arrayList9;
                        if (!ej2.O(r3, r6, iArr3[0], iArr3[1])) {
                            V(or0Var11, yc5Var2, this.L0);
                        }
                        boolean z22 = or0Var11 instanceof zp2;
                        if (z22) {
                            zp2 zp2Var5 = (zp2) or0Var11;
                            if (zp2Var5.u0 == 0) {
                                arrayList8 = arrayList14 == null ? new ArrayList() : arrayList14;
                                arrayList8.add(zp2Var5);
                            } else {
                                arrayList8 = arrayList14;
                            }
                            z15 = z22;
                            if (zp2Var5.u0 == 1) {
                                arrayList2 = arrayList12 == null ? new ArrayList() : arrayList12;
                                arrayList2.add(zp2Var5);
                            } else {
                                arrayList2 = arrayList12;
                            }
                        } else {
                            z15 = z22;
                            arrayList2 = arrayList12;
                            arrayList8 = arrayList14;
                        }
                        if (!(or0Var11 instanceof zr2)) {
                            arrayList7 = arrayList13;
                            arrayList9 = arrayList15;
                        } else if (or0Var11 instanceof pw) {
                            pw pwVar3 = (pw) or0Var11;
                            if (pwVar3.U() == 0) {
                                arrayList3 = arrayList13 == null ? new ArrayList() : arrayList13;
                                arrayList3.add(pwVar3);
                            } else {
                                arrayList3 = arrayList13;
                            }
                            if (pwVar3.U() == 1) {
                                ArrayList arrayList16 = arrayList15 == null ? new ArrayList() : arrayList15;
                                arrayList16.add(pwVar3);
                                arrayList15 = arrayList16;
                            }
                            arrayList7 = arrayList3;
                            arrayList9 = arrayList15;
                        } else {
                            arrayList2 = arrayList2;
                            yc5Var2 = yc5Var2;
                            zr2 zr2Var = (zr2) or0Var11;
                            arrayList7 = arrayList13 == null ? new ArrayList() : arrayList13;
                            arrayList7.add(zr2Var);
                            arrayList9 = arrayList15 == null ? new ArrayList() : arrayList15;
                            arrayList9.add(zr2Var);
                        }
                        ArrayList arrayList17 = arrayList10;
                        if (or0Var11.I.f == null) {
                            arrayList17 = arrayList10;
                            arrayList17 = arrayList10;
                            if (or0Var11.K.f == null && !z15) {
                                ArrayList arrayList18 = arrayList10;
                                arrayList17 = arrayList10;
                                if (!(or0Var11 instanceof pw)) {
                                    if (arrayList10 == null) {
                                        arrayList18 = new ArrayList();
                                    }
                                    ArrayList arrayList19 = arrayList18;
                                    arrayList19.add(or0Var11);
                                    arrayList17 = arrayList19;
                                }
                            }
                        }
                        if (or0Var11.J.f == null && or0Var11.L.f == null && or0Var11.M.f == null && !z15 && !(or0Var11 instanceof pw)) {
                            if (arrayList11 == null) {
                                arrayList11 = new ArrayList();
                            }
                            ArrayList arrayList20 = arrayList11;
                            arrayList20.add(or0Var11);
                            arrayList11 = arrayList20;
                        }
                        i31 = i32 + 1;
                        arrayList6 = arrayList2;
                        yc5Var2 = yc5Var2;
                        arrayList10 = arrayList17;
                    }
                    ArrayList arrayList21 = arrayList6;
                    ArrayList<zr2> arrayList22 = arrayList7;
                    ArrayList arrayList23 = arrayList8;
                    ArrayList<zr2> arrayList24 = arrayList9;
                    ArrayList<v28> arrayList25 = new ArrayList();
                    if (arrayList21 != null) {
                        Iterator it = arrayList21.iterator();
                        while (it.hasNext()) {
                            ej2.k((zp2) it.next(), 0, arrayList25, null);
                        }
                    }
                    v28 v28Var5 = null;
                    int i33 = 0;
                    if (arrayList22 != null) {
                        for (zr2 zr2Var2 : arrayList22) {
                            v28 v28VarK = ej2.k(zr2Var2, i33, arrayList25, v28Var5);
                            zr2Var2.R(i33, v28VarK, arrayList25);
                            v28VarK.a(arrayList25);
                            v28Var5 = null;
                            i33 = 0;
                        }
                    }
                    HashSet hashSet = i(2).a;
                    if (hashSet != null) {
                        Iterator it2 = hashSet.iterator();
                        while (it2.hasNext()) {
                            ej2.k(((sq0) it2.next()).d, 0, arrayList25, null);
                        }
                    }
                    HashSet hashSet2 = i(4).a;
                    if (hashSet2 != null) {
                        Iterator it3 = hashSet2.iterator();
                        while (it3.hasNext()) {
                            ej2.k(((sq0) it3.next()).d, 0, arrayList25, null);
                        }
                    }
                    HashSet hashSet3 = i(7).a;
                    if (hashSet3 != null) {
                        Iterator it4 = hashSet3.iterator();
                        while (it4.hasNext()) {
                            ej2.k(((sq0) it4.next()).d, 0, arrayList25, null);
                        }
                    }
                    v28 v28Var6 = null;
                    if (arrayList10 != null) {
                        Iterator it5 = arrayList10.iterator();
                        while (it5.hasNext()) {
                            ej2.k((or0) it5.next(), 0, arrayList25, null);
                        }
                    }
                    if (arrayList23 != null) {
                        Iterator it6 = arrayList23.iterator();
                        while (it6.hasNext()) {
                            ej2.k((zp2) it6.next(), 1, arrayList25, null);
                        }
                    }
                    int i34 = 1;
                    if (arrayList24 != null) {
                        for (zr2 zr2Var3 : arrayList24) {
                            v28 v28VarK2 = ej2.k(zr2Var3, i34, arrayList25, v28Var6);
                            zr2Var3.R(i34, v28VarK2, arrayList25);
                            v28VarK2.a(arrayList25);
                            v28Var6 = null;
                            i34 = 1;
                        }
                    }
                    HashSet hashSet4 = i(3).a;
                    if (hashSet4 != null) {
                        Iterator it7 = hashSet4.iterator();
                        while (it7.hasNext()) {
                            ej2.k(((sq0) it7.next()).d, 1, arrayList25, null);
                        }
                    }
                    HashSet hashSet5 = i(6).a;
                    if (hashSet5 != null) {
                        Iterator it8 = hashSet5.iterator();
                        while (it8.hasNext()) {
                            ej2.k(((sq0) it8.next()).d, 1, arrayList25, null);
                        }
                    }
                    HashSet hashSet6 = i(5).a;
                    if (hashSet6 != null) {
                        Iterator it9 = hashSet6.iterator();
                        while (it9.hasNext()) {
                            ej2.k(((sq0) it9.next()).d, 1, arrayList25, null);
                        }
                    }
                    HashSet hashSet7 = i(7).a;
                    if (hashSet7 != null) {
                        Iterator it10 = hashSet7.iterator();
                        while (it10.hasNext()) {
                            ej2.k(((sq0) it10.next()).d, 1, arrayList25, null);
                        }
                    }
                    boolean z23 = true;
                    if (arrayList11 != null) {
                        Iterator it11 = arrayList11.iterator();
                        while (it11.hasNext()) {
                            ej2.k((or0) it11.next(), 1, arrayList25, null);
                        }
                    }
                    int i35 = 0;
                    ArrayList arrayList26 = arrayList5;
                    r28 = arrayList10;
                    while (i35 < size4) {
                        or0 or0Var12 = (or0) arrayList26.get(i35);
                        int[] iArr4 = or0Var12.p0;
                        boolean z24 = z23;
                        if (iArr4[0] == 3 && iArr4[z24 ? 1 : 0] == 3) {
                            int i36 = or0Var12.n0;
                            int size5 = arrayList25.size();
                            int i37 = 0;
                            ArrayList arrayList27 = arrayList26;
                            while (true) {
                                if (i37 >= size5) {
                                    i10 = i35;
                                    arrayList = arrayList27;
                                    v28Var3 = null;
                                    break;
                                }
                                i10 = i35;
                                v28Var3 = (v28) arrayList25.get(i37);
                                arrayList = arrayList27;
                                if (i36 == v28Var3.b) {
                                    break;
                                }
                                i37++;
                                arrayList27 = arrayList;
                                i35 = i10;
                            }
                            int i38 = or0Var12.o0;
                            int size6 = arrayList25.size();
                            int i39 = 0;
                            while (true) {
                                if (i39 >= size6) {
                                    v28Var4 = null;
                                    break;
                                }
                                v28Var4 = (v28) arrayList25.get(i39);
                                if (i38 == v28Var4.b) {
                                    break;
                                } else {
                                    i39++;
                                }
                            }
                            if (v28Var3 != null && v28Var4 != null) {
                                v28Var3.c(0, v28Var4);
                                v28Var4.c = 2;
                                arrayList25.remove(v28Var3);
                            }
                        } else {
                            i10 = i35;
                            arrayList = arrayList26;
                        }
                        i35 = i10 + 1;
                        arrayList26 = arrayList;
                        z23 = true;
                        r28 = arrayList;
                    }
                    if (arrayList25.size() <= 1) {
                        break;
                    }
                    int i40 = 0;
                    if (r21[0] == 2) {
                        int i41 = 0;
                        v28Var = null;
                        for (v28 v28Var7 : arrayList25) {
                            if (v28Var7.c != 1) {
                                int iB2 = v28Var7.b(as3Var, i40);
                                if (iB2 > i41) {
                                    v28Var = v28Var7;
                                    i41 = iB2;
                                }
                                i40 = 0;
                            }
                        }
                        if (v28Var != null) {
                            M(1);
                            O(i41);
                        } else {
                            v28Var = null;
                        }
                    } else {
                        v28Var = null;
                    }
                    if (r21[1] == 2) {
                        int i42 = 0;
                        v28Var2 = null;
                        for (v28 v28Var8 : arrayList25) {
                            if (v28Var8.c != 0 && (iB = v28Var8.b(as3Var, 1)) > i42) {
                                v28Var2 = v28Var8;
                                i42 = iB;
                            }
                        }
                        if (v28Var2 != null) {
                            N(1);
                            L(i42);
                        } else {
                            v28Var2 = null;
                        }
                    } else {
                        v28Var2 = null;
                    }
                    if (v28Var != null || v28Var2 != null) {
                        if (i13 == 2) {
                            if (iMax7 >= q() || iMax7 <= 0) {
                                iMax7 = q();
                            } else {
                                O(iMax7);
                                this.E0 = true;
                            }
                        }
                        if (i12 == 2) {
                            if (iMax8 >= k() || iMax8 <= 0) {
                                iMax8 = k();
                            } else {
                                L(iMax8);
                                this.F0 = true;
                            }
                        }
                        i = iMax7;
                        z = true;
                        r23 = r28;
                        break;
                    }
                } else {
                    or0 or0Var13 = (or0) arrayList5.get(i30);
                    ?? r4 = r21[0];
                    ?? r7 = r21[1];
                    r28 = i30;
                    int[] iArr5 = or0Var13.p0;
                    sq0Var = sq0Var4;
                    if (ej2.O(r4, r7, iArr5[0], iArr5[1]) && !(or0Var13 instanceof tb2)) {
                        i30 = (r28 == true ? 1 : 0) + 1;
                        sq0Var4 = sq0Var;
                    }
                }
            }
            if (!W(64) || W(128)) {
                z2 = true;
            } else {
                z2 = false;
            }
            as3Var.getClass();
            as3Var.h = false;
            if (this.D0 == 0 && z2) {
                c = 1;
                as3Var.h = true;
            } else {
                c = 1;
            }
            ArrayList arrayList28 = this.q0;
            if (r21[0] != 2 || r21[c] == 2) {
                z3 = true;
            } else {
                z3 = false;
            }
            this.z0 = 0;
            this.A0 = 0;
            for (i2 = 0; i2 < size2; i2++) {
                or0Var2 = (or0) this.q0.get(i2);
                if (or0Var2 instanceof pr0) {
                    ((pr0) or0Var2).U();
                }
            }
            zW = W(64);
            r13 = z;
            i3 = 0;
            z4 = true;
            z5 = z3;
            r24 = r23;
            while (z4) {
                i4 = i3 + 1;
                try {
                    as3Var.t();
                    this.z0 = 0;
                    this.A0 = 0;
                    g(as3Var);
                    for (i9 = 0; i9 < size2; i9++) {
                        ((or0) this.q0.get(i9)).g(as3Var);
                    }
                    S(as3Var);
                    try {
                        weakReference = this.G0;
                        try {
                            if (weakReference != null || weakReference.get() == null) {
                                r24 = z5;
                            } else {
                                r24 = z5;
                                as3Var.f(as3Var.k((sq0) this.G0.get()), as3Var.k(sq0Var3), 0, 5);
                                this.G0 = null;
                                r24 = r24;
                            }
                            weakReference2 = this.I0;
                            if (weakReference2 != null && weakReference2.get() != null) {
                                as3Var.f(as3Var.k(((or0) this).L), as3Var.k((sq0) this.I0.get()), 0, 5);
                                this.I0 = null;
                            }
                            weakReference3 = this.H0;
                            if (weakReference3 != null && weakReference3.get() != null) {
                                sq0Var2 = sq0Var;
                                try {
                                    sq0Var = sq0Var2;
                                    as3Var.f(as3Var.k((sq0) this.H0.get()), as3Var.k(sq0Var2), 0, 5);
                                    this.H0 = null;
                                } catch (Exception e2) {
                                    e = e2;
                                    sq0Var = sq0Var2;
                                    r27 = r24;
                                    z14 = true;
                                    r25 = r27;
                                    e.printStackTrace();
                                    System.out.println("EXCEPTION : " + e);
                                    z6 = z14;
                                    r26 = r25;
                                    if (z6) {
                                        zArr[2] = false;
                                        zW2 = W(64);
                                        Q(as3Var, zW2);
                                        size = this.q0.size();
                                        i8 = 0;
                                        z13 = false;
                                        while (i8 < size) {
                                            or0Var = (or0) this.q0.get(i8);
                                            or0Var.Q(as3Var, zW2);
                                            boolean z25 = zW2;
                                            int i43 = size;
                                            if (or0Var.h == -1) {
                                                z13 = true;
                                            } else {
                                                z13 = true;
                                            }
                                            i8++;
                                            zW2 = z25;
                                            size = i43;
                                            z13 = z13;
                                        }
                                        z7 = z13;
                                    } else {
                                        Q(as3Var, zW);
                                        for (i5 = 0; i5 < size2; i5++) {
                                            ((or0) this.q0.get(i5)).Q(as3Var, zW);
                                        }
                                        z7 = false;
                                    }
                                    if (r26 != 0) {
                                        iMax3 = 0;
                                        iMax4 = 0;
                                        for (i7 = 0; i7 < size2; i7++) {
                                            or0 or0Var14 = (or0) this.q0.get(i7);
                                            iMax4 = Math.max(iMax4, or0Var14.q() + or0Var14.Y);
                                            iMax3 = Math.max(iMax3, or0Var14.k() + or0Var14.Z);
                                        }
                                        iMax5 = Math.max(((or0) this).b0, iMax4);
                                        iMax6 = Math.max(((or0) this).c0, iMax3);
                                        r13 = r13;
                                        z7 = z7;
                                        if (i13 == 2) {
                                            r13 = r13;
                                            z7 = z7;
                                            if (q() < iMax5) {
                                                O(iMax5);
                                                r21[0] = 2;
                                                r13 = 1;
                                                z7 = true;
                                            }
                                        }
                                        if (i12 == 2) {
                                            L(iMax6);
                                            r21[1] = 2;
                                            r13 = 1;
                                            z7 = true;
                                        }
                                    }
                                    iMax = Math.max(((or0) this).b0, q());
                                    if (iMax > q()) {
                                        O(iMax);
                                        r10 = 1;
                                        r21[0] = 1;
                                        z8 = true;
                                        r17 = 1;
                                    } else {
                                        r10 = 1;
                                        r17 = r13;
                                        z8 = z7;
                                    }
                                    iMax2 = Math.max(((or0) this).c0, k());
                                    if (iMax2 > k()) {
                                        L(iMax2);
                                        r21[r10] = r10;
                                        ?? r5 = r10;
                                        z9 = r5 == true ? 1 : 0;
                                        r0 = r5;
                                    } else {
                                        r0 = r17;
                                        z9 = z8;
                                    }
                                    if (r0 == 0) {
                                        r2 = r0;
                                        r2 = r0;
                                        z12 = z9;
                                        z12 = z9;
                                        if (r21[0] == 2) {
                                            r2 = r0;
                                            z12 = z9;
                                            if (q() > i) {
                                                this.E0 = r10;
                                                r21[0] = r10;
                                                O(i);
                                                ?? r8 = r10;
                                                z12 = r8 == true ? 1 : 0;
                                                r2 = r8;
                                            }
                                        }
                                        r1 = r2;
                                        r1 = r2;
                                        z10 = z12;
                                        z10 = z12;
                                        if (r21[r10] == 2) {
                                            r14 = r1;
                                            i6 = 8;
                                            z11 = z10;
                                        } else {
                                            r14 = r1;
                                            i6 = 8;
                                            z11 = z10;
                                        }
                                    } else {
                                        r1 = r0;
                                        z10 = z9;
                                        r14 = r1;
                                        i6 = 8;
                                        z11 = z10;
                                    }
                                    if (i4 > i6) {
                                        z11 = false;
                                    }
                                    i3 = i4;
                                    z5 = r26 == true ? 1 : 0;
                                    sq0Var3 = sq0Var3;
                                    r13 = r14;
                                    z4 = z11;
                                    r24 = r26;
                                }
                            }
                            weakReference4 = this.J0;
                            try {
                                if (weakReference4 == null && weakReference4.get() != null) {
                                    try {
                                        try {
                                            as3Var.f(as3Var.k(((or0) this).K), as3Var.k((sq0) this.J0.get()), 0, 5);
                                            this.J0 = null;
                                        } catch (Exception e3) {
                                            e = e3;
                                            r27 = r24;
                                            z14 = true;
                                            r25 = r27;
                                            e.printStackTrace();
                                            System.out.println("EXCEPTION : " + e);
                                            z6 = z14;
                                            r26 = r25;
                                        }
                                    } catch (Exception e4) {
                                        e = e4;
                                    }
                                }
                                as3Var.p();
                                z6 = true;
                                r26 = r24;
                            } catch (Exception e5) {
                                e = e5;
                                r27 = r24;
                            }
                        } catch (Exception e6) {
                            e = e6;
                        }
                    } catch (Exception e7) {
                        e = e7;
                        r24 = z5;
                    }
                } catch (Exception e8) {
                    e = e8;
                    r25 = z5;
                    z14 = z4;
                }
                if (z6) {
                    zArr[2] = false;
                    zW2 = W(64);
                    Q(as3Var, zW2);
                    size = this.q0.size();
                    i8 = 0;
                    z13 = false;
                    while (i8 < size) {
                        or0Var = (or0) this.q0.get(i8);
                        or0Var.Q(as3Var, zW2);
                        boolean z26 = zW2;
                        int i44 = size;
                        if (or0Var.h == -1 || or0Var.i != -1) {
                            z13 = true;
                        }
                        i8++;
                        zW2 = z26;
                        size = i44;
                        z13 = z13;
                    }
                    z7 = z13;
                } else {
                    Q(as3Var, zW);
                    while (i5 < size2) {
                        ((or0) this.q0.get(i5)).Q(as3Var, zW);
                    }
                    z7 = false;
                }
                if (r26 != 0 && i4 < 8 && zArr[2]) {
                    iMax3 = 0;
                    iMax4 = 0;
                    while (i7 < size2) {
                        or0 or0Var15 = (or0) this.q0.get(i7);
                        iMax4 = Math.max(iMax4, or0Var15.q() + or0Var15.Y);
                        iMax3 = Math.max(iMax3, or0Var15.k() + or0Var15.Z);
                    }
                    iMax5 = Math.max(((or0) this).b0, iMax4);
                    iMax6 = Math.max(((or0) this).c0, iMax3);
                    r13 = r13;
                    z7 = z7;
                    if (i13 == 2) {
                        r13 = r13;
                        z7 = z7;
                        if (q() < iMax5) {
                            O(iMax5);
                            r21[0] = 2;
                            r13 = 1;
                            z7 = true;
                        }
                    }
                    if (i12 == 2 && k() < iMax6) {
                        L(iMax6);
                        r21[1] = 2;
                        r13 = 1;
                        z7 = true;
                    }
                }
                iMax = Math.max(((or0) this).b0, q());
                if (iMax > q()) {
                    O(iMax);
                    r10 = 1;
                    r21[0] = 1;
                    z8 = true;
                    r17 = 1;
                } else {
                    r10 = 1;
                    r17 = r13;
                    z8 = z7;
                }
                iMax2 = Math.max(((or0) this).c0, k());
                if (iMax2 > k()) {
                    L(iMax2);
                    r21[r10] = r10;
                    ?? r9 = r10;
                    z9 = r9 == true ? 1 : 0;
                    r0 = r9;
                } else {
                    r0 = r17;
                    z9 = z8;
                }
                if (r0 == 0) {
                    r2 = r0;
                    r2 = r0;
                    z12 = z9;
                    z12 = z9;
                    if (r21[0] == 2 && i > 0) {
                        r2 = r0;
                        z12 = z9;
                        if (q() > i) {
                            this.E0 = r10;
                            r21[0] = r10;
                            O(i);
                            ?? r11 = r10;
                            z12 = r11 == true ? 1 : 0;
                            r2 = r11;
                        }
                    }
                    r1 = r2;
                    r1 = r2;
                    z10 = z12;
                    z10 = z12;
                    if (r21[r10] == 2 || iMax8 <= 0) {
                        r14 = r1;
                        i6 = 8;
                        z11 = z10;
                    } else {
                        r1 = r2;
                        z10 = z12;
                        if (k() > iMax8) {
                            this.F0 = r10;
                            r21[r10] = r10;
                            L(iMax8);
                            i6 = 8;
                            r14 = 1;
                            z11 = true;
                        } else {
                            r14 = r1;
                            i6 = 8;
                            z11 = z10;
                        }
                    }
                } else {
                    r1 = r0;
                    z10 = z9;
                    r14 = r1;
                    i6 = 8;
                    z11 = z10;
                }
                if (i4 > i6) {
                    z11 = false;
                }
                i3 = i4;
                z5 = r26 == true ? 1 : 0;
                sq0Var3 = sq0Var3;
                r13 = r14;
                z4 = z11;
                r24 = r26;
            }
            this.q0 = arrayList28;
            if (r13 != 0) {
                r21[0] = i13;
                r21[1] = i12;
            }
            F(as3Var.m);
        }
        sq0Var = sq0Var4;
        i = iMax7;
        z = false;
        r23 = r28;
        if (W(64)) {
            z2 = true;
        } else {
            z2 = true;
        }
        as3Var.getClass();
        as3Var.h = false;
        if (this.D0 == 0) {
            c = 1;
        } else {
            c = 1;
        }
        ArrayList arrayList29 = this.q0;
        if (r21[0] != 2) {
            z3 = true;
        } else {
            z3 = true;
        }
        this.z0 = 0;
        this.A0 = 0;
        while (i2 < size2) {
            or0Var2 = (or0) this.q0.get(i2);
            if (or0Var2 instanceof pr0) {
                ((pr0) or0Var2).U();
            }
        }
        zW = W(64);
        r13 = z;
        i3 = 0;
        z4 = true;
        z5 = z3;
        r24 = r23;
        while (z4) {
            i4 = i3 + 1;
            try {
                as3Var.t();
                this.z0 = 0;
                this.A0 = 0;
                g(as3Var);
                while (i9 < size2) {
                    ((or0) this.q0.get(i9)).g(as3Var);
                }
                S(as3Var);
                try {
                    weakReference = this.G0;
                    try {
                        if (weakReference != null) {
                            r24 = z5;
                        } else {
                            r24 = z5;
                        }
                        weakReference2 = this.I0;
                        if (weakReference2 != null) {
                            as3Var.f(as3Var.k(((or0) this).L), as3Var.k((sq0) this.I0.get()), 0, 5);
                            this.I0 = null;
                        }
                        weakReference3 = this.H0;
                        if (weakReference3 != null) {
                            sq0Var2 = sq0Var;
                            try {
                                sq0Var = sq0Var2;
                                as3Var.f(as3Var.k((sq0) this.H0.get()), as3Var.k(sq0Var2), 0, 5);
                                this.H0 = null;
                            } catch (Exception e9) {
                                e = e9;
                                sq0Var = sq0Var2;
                                r27 = r24;
                                z14 = true;
                                r25 = r27;
                                e.printStackTrace();
                                System.out.println("EXCEPTION : " + e);
                                z6 = z14;
                                r26 = r25;
                                if (z6) {
                                    zArr[2] = false;
                                    zW2 = W(64);
                                    Q(as3Var, zW2);
                                    size = this.q0.size();
                                    i8 = 0;
                                    z13 = false;
                                    while (i8 < size) {
                                        or0Var = (or0) this.q0.get(i8);
                                        or0Var.Q(as3Var, zW2);
                                        boolean z27 = zW2;
                                        int i45 = size;
                                        if (or0Var.h == -1) {
                                            z13 = true;
                                        } else {
                                            z13 = true;
                                        }
                                        i8++;
                                        zW2 = z27;
                                        size = i45;
                                        z13 = z13;
                                    }
                                    z7 = z13;
                                } else {
                                    Q(as3Var, zW);
                                    for (i5 = 0; i5 < size2; i5++) {
                                        ((or0) this.q0.get(i5)).Q(as3Var, zW);
                                    }
                                    z7 = false;
                                }
                                if (r26 != 0) {
                                    iMax3 = 0;
                                    iMax4 = 0;
                                    for (i7 = 0; i7 < size2; i7++) {
                                        or0 or0Var16 = (or0) this.q0.get(i7);
                                        iMax4 = Math.max(iMax4, or0Var16.q() + or0Var16.Y);
                                        iMax3 = Math.max(iMax3, or0Var16.k() + or0Var16.Z);
                                    }
                                    iMax5 = Math.max(((or0) this).b0, iMax4);
                                    iMax6 = Math.max(((or0) this).c0, iMax3);
                                    r13 = r13;
                                    z7 = z7;
                                    if (i13 == 2) {
                                        r13 = r13;
                                        z7 = z7;
                                        if (q() < iMax5) {
                                            O(iMax5);
                                            r21[0] = 2;
                                            r13 = 1;
                                            z7 = true;
                                        }
                                    }
                                    if (i12 == 2) {
                                        L(iMax6);
                                        r21[1] = 2;
                                        r13 = 1;
                                        z7 = true;
                                    }
                                }
                                iMax = Math.max(((or0) this).b0, q());
                                if (iMax > q()) {
                                    O(iMax);
                                    r10 = 1;
                                    r21[0] = 1;
                                    z8 = true;
                                    r17 = 1;
                                } else {
                                    r10 = 1;
                                    r17 = r13;
                                    z8 = z7;
                                }
                                iMax2 = Math.max(((or0) this).c0, k());
                                if (iMax2 > k()) {
                                    L(iMax2);
                                    r21[r10] = r10;
                                    ?? r12 = r10;
                                    z9 = r12 == true ? 1 : 0;
                                    r0 = r12;
                                } else {
                                    r0 = r17;
                                    z9 = z8;
                                }
                                if (r0 == 0) {
                                    r2 = r0;
                                    r2 = r0;
                                    z12 = z9;
                                    z12 = z9;
                                    if (r21[0] == 2) {
                                        r2 = r0;
                                        z12 = z9;
                                        if (q() > i) {
                                            this.E0 = r10;
                                            r21[0] = r10;
                                            O(i);
                                            ?? r15 = r10;
                                            z12 = r15 == true ? 1 : 0;
                                            r2 = r15;
                                        }
                                    }
                                    r1 = r2;
                                    r1 = r2;
                                    z10 = z12;
                                    z10 = z12;
                                    if (r21[r10] == 2) {
                                        r14 = r1;
                                        i6 = 8;
                                        z11 = z10;
                                    } else {
                                        r14 = r1;
                                        i6 = 8;
                                        z11 = z10;
                                    }
                                } else {
                                    r1 = r0;
                                    z10 = z9;
                                    r14 = r1;
                                    i6 = 8;
                                    z11 = z10;
                                }
                                if (i4 > i6) {
                                    z11 = false;
                                }
                                i3 = i4;
                                z5 = r26 == true ? 1 : 0;
                                sq0Var3 = sq0Var3;
                                r13 = r14;
                                z4 = z11;
                                r24 = r26;
                            }
                        }
                        weakReference4 = this.J0;
                        try {
                            if (weakReference4 == null) {
                            }
                            as3Var.p();
                            z6 = true;
                            r26 = r24;
                        } catch (Exception e10) {
                            e = e10;
                            r27 = r24;
                        }
                    } catch (Exception e11) {
                        e = e11;
                    }
                } catch (Exception e12) {
                    e = e12;
                    r24 = z5;
                }
            } catch (Exception e13) {
                e = e13;
                r25 = z5;
                z14 = z4;
            }
            if (z6) {
                zArr[2] = false;
                zW2 = W(64);
                Q(as3Var, zW2);
                size = this.q0.size();
                i8 = 0;
                z13 = false;
                while (i8 < size) {
                    or0Var = (or0) this.q0.get(i8);
                    or0Var.Q(as3Var, zW2);
                    boolean z28 = zW2;
                    int i46 = size;
                    if (or0Var.h == -1) {
                        z13 = true;
                    } else {
                        z13 = true;
                    }
                    i8++;
                    zW2 = z28;
                    size = i46;
                    z13 = z13;
                }
                z7 = z13;
            } else {
                Q(as3Var, zW);
                while (i5 < size2) {
                    ((or0) this.q0.get(i5)).Q(as3Var, zW);
                }
                z7 = false;
            }
            if (r26 != 0) {
                iMax3 = 0;
                iMax4 = 0;
                while (i7 < size2) {
                    or0 or0Var17 = (or0) this.q0.get(i7);
                    iMax4 = Math.max(iMax4, or0Var17.q() + or0Var17.Y);
                    iMax3 = Math.max(iMax3, or0Var17.k() + or0Var17.Z);
                }
                iMax5 = Math.max(((or0) this).b0, iMax4);
                iMax6 = Math.max(((or0) this).c0, iMax3);
                r13 = r13;
                z7 = z7;
                if (i13 == 2) {
                    r13 = r13;
                    z7 = z7;
                    if (q() < iMax5) {
                        O(iMax5);
                        r21[0] = 2;
                        r13 = 1;
                        z7 = true;
                    }
                }
                if (i12 == 2) {
                    L(iMax6);
                    r21[1] = 2;
                    r13 = 1;
                    z7 = true;
                }
            }
            iMax = Math.max(((or0) this).b0, q());
            if (iMax > q()) {
                O(iMax);
                r10 = 1;
                r21[0] = 1;
                z8 = true;
                r17 = 1;
            } else {
                r10 = 1;
                r17 = r13;
                z8 = z7;
            }
            iMax2 = Math.max(((or0) this).c0, k());
            if (iMax2 > k()) {
                L(iMax2);
                r21[r10] = r10;
                ?? r16 = r10;
                z9 = r16 == true ? 1 : 0;
                r0 = r16;
            } else {
                r0 = r17;
                z9 = z8;
            }
            if (r0 == 0) {
                r2 = r0;
                r2 = r0;
                z12 = z9;
                z12 = z9;
                if (r21[0] == 2) {
                    r2 = r0;
                    z12 = z9;
                    if (q() > i) {
                        this.E0 = r10;
                        r21[0] = r10;
                        O(i);
                        ?? r18 = r10;
                        z12 = r18 == true ? 1 : 0;
                        r2 = r18;
                    }
                }
                r1 = r2;
                r1 = r2;
                z10 = z12;
                z10 = z12;
                if (r21[r10] == 2) {
                    r14 = r1;
                    i6 = 8;
                    z11 = z10;
                } else {
                    r14 = r1;
                    i6 = 8;
                    z11 = z10;
                }
            } else {
                r1 = r0;
                z10 = z9;
                r14 = r1;
                i6 = 8;
                z11 = z10;
            }
            if (i4 > i6) {
                z11 = false;
            }
            i3 = i4;
            z5 = r26 == true ? 1 : 0;
            sq0Var3 = sq0Var3;
            r13 = r14;
            z4 = z11;
            r24 = r26;
        }
        this.q0 = arrayList29;
        if (r13 != 0) {
            r21[0] = i13;
            r21[1] = i12;
        }
        F(as3Var.m);
    }

    public final boolean W(int i) {
        return (this.D0 & i) == i;
    }

    public final void n(StringBuilder sb) {
        sb.append(((or0) this).j + ":{\n");
        StringBuilder sb2 = new StringBuilder("  actualWidth:");
        sb2.append(((or0) this).U);
        sb.append(sb2.toString());
        sb.append("\n");
        sb.append("  actualHeight:" + ((or0) this).V);
        sb.append("\n");
        Iterator it = this.q0.iterator();
        while (it.hasNext()) {
            ((or0) it.next()).n(sb);
            sb.append(",\n");
        }
        sb.append("}");
    }
}
