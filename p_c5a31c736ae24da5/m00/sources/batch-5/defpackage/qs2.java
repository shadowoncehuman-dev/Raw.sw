package defpackage;

import android.net.Uri;
import android.text.TextUtils;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class qs2 extends d44 {
    public static final AtomicInteger j0 = new AtomicInteger();
    public final int H;
    public final int I;
    public final Uri J;
    public final boolean K;
    public final int L;
    public final w21 M;
    public final f31 N;
    public final hb O;
    public final boolean P;
    public final boolean Q;
    public final qb7 R;
    public final y81 S;
    public final List T;
    public final rm1 U;
    public final sy2 V;
    public final y05 W;
    public final boolean X;
    public final boolean Y;
    public hb Z;
    public qt2 a0;
    public int b0;
    public boolean c0;
    public volatile boolean d0;
    public boolean e0;
    public e33 f0;
    public boolean g0;
    public long h0;
    public boolean i0;

    public qs2(y81 y81Var, w21 w21Var, f31 f31Var, ue2 ue2Var, boolean z, w21 w21Var2, f31 f31Var2, boolean z2, Uri uri, List list, int i, Object obj, long j, long j2, long j3, int i2, boolean z3, int i3, boolean z4, boolean z5, qb7 qb7Var, rm1 rm1Var, hb hbVar, sy2 sy2Var, y05 y05Var, boolean z6, boolean z7, g75 g75Var) {
        super(w21Var, f31Var, ue2Var, i, obj, j, j2, j3);
        this.X = z;
        this.L = i2;
        this.h0 = z3 ? j2 - j : -9223372036854775807L;
        this.I = i3;
        this.N = f31Var2;
        this.M = w21Var2;
        this.c0 = f31Var2 != null;
        this.Y = z2;
        this.J = uri;
        this.P = z5;
        this.R = qb7Var;
        this.Q = z4;
        this.S = y81Var;
        this.T = list;
        this.U = rm1Var;
        this.O = hbVar;
        this.V = sy2Var;
        this.W = y05Var;
        this.i0 = z6;
        this.K = z7;
        c33 c33Var = e33.y;
        this.f0 = g06.B;
        this.H = j0.getAndIncrement();
    }

    public static byte[] f(String str) {
        if (ml6.Q(str).startsWith("0x")) {
            str = str.substring(2);
        }
        byte[] byteArray = new BigInteger(str, 16).toByteArray();
        byte[] bArr = new byte[16];
        int length = byteArray.length > 16 ? byteArray.length - 16 : 0;
        System.arraycopy(byteArray, length, bArr, (16 - byteArray.length) + length, byteArray.length - length);
        return bArr;
    }

    public final void b() {
        hb hbVar;
        this.a0.getClass();
        if (this.Z == null && (hbVar = this.O) != null) {
            a12 a12Var = (a12) hbVar.y;
            if ((a12Var instanceof hg7) || (a12Var instanceof nh2)) {
                this.Z = hbVar;
                this.c0 = false;
            }
        }
        f31 f31Var = this.N;
        w21 w21Var = this.M;
        if (this.c0) {
            w21Var.getClass();
            f31Var.getClass();
            e(w21Var, f31Var, this.Y, false);
            this.b0 = 0;
            this.c0 = false;
        }
        if (this.d0) {
            return;
        }
        if (!this.Q) {
            e(((og0) this).F, ((og0) this).y, this.X, true);
        }
        this.e0 = !this.d0;
    }

    public final void c() {
        this.d0 = true;
    }

    public final boolean d() {
        throw null;
    }

    public final void e(w21 w21Var, f31 f31Var, boolean z, boolean z2) {
        f31 f31VarC;
        boolean z3;
        long j;
        int i = this.b0;
        if (z) {
            z3 = i != 0;
            f31VarC = f31Var;
        } else {
            f31VarC = f31Var.c(i);
            z3 = false;
        }
        try {
            q81 q81VarI = i(w21Var, f31VarC, z2);
            if (z3) {
                q81VarI.f(this.b0, false);
            }
            while (!this.d0 && ((a12) this.Z.y).b(q81VarI, hb.C) == 0) {
                try {
                    try {
                    } catch (EOFException e) {
                        if ((((og0) this).A.f & 16384) == 0) {
                            throw e;
                        }
                        ((a12) this.Z.y).d(0L, 0L);
                        j = q81VarI.A;
                    }
                } catch (Throwable th) {
                    this.b0 = (int) (q81VarI.A - f31Var.f);
                    throw th;
                }
            }
            j = q81VarI.A;
            this.b0 = (int) (j - f31Var.f);
            q58.y(w21Var);
        } catch (Throwable th2) {
            q58.y(w21Var);
            throw th2;
        }
    }

    public final int g(int i) {
        t78.s(!this.i0);
        if (i >= this.f0.size()) {
            return 0;
        }
        return ((Integer) this.f0.get(i)).intValue();
    }

    public final boolean h() {
        return this.h0 != -9223372036854775807L;
    }

    /* JADX WARN: Code duplicated, block: B:129:0x02ba */
    /* JADX WARN: Code duplicated, block: B:138:0x02d5 */
    /* JADX WARN: Code duplicated, block: B:140:0x02dc */
    /* JADX WARN: Code duplicated, block: B:143:0x02e3 */
    /* JADX WARN: Code duplicated, block: B:144:0x02e6 */
    /* JADX WARN: Code duplicated, block: B:23:0x0084 */
    /* JADX WARN: Code duplicated, block: B:31:0x00af */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r19v0 */
    /* JADX WARN: Type inference failed for: r19v1, types: [a12, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r19v2, types: [a12] */
    /* JADX WARN: Type inference failed for: r19v3 */
    /* JADX WARN: Type inference failed for: r19v4 */
    /* JADX WARN: Type inference failed for: r19v7 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r4v10, types: [a12, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v36 */
    /* JADX WARN: Type inference failed for: r4v44 */
    /* JADX WARN: Type inference failed for: r4v49 */
    /* JADX WARN: Type inference failed for: r4v50 */
    /* JADX WARN: Type inference failed for: r4v51 */
    /* JADX WARN: Type inference failed for: r4v52 */
    /* JADX WARN: Type inference failed for: r4v53 */
    public final q81 i(w21 w21Var, f31 f31Var, boolean z) throws IOException {
        int i;
        q81 q81Var;
        long j;
        long jU;
        hb hbVar;
        qb7 qb7Var;
        ?? w4Var;
        boolean zC;
        v60 v60Var;
        boolean z2;
        Object obj;
        int i2;
        t27 t27Var;
        List list;
        Object nh2Var;
        List listSingletonList;
        int i3;
        a12 qg4Var;
        fd4 fd4Var;
        long jE = w21Var.e(f31Var);
        long j2 = ((og0) this).D;
        qb7 qb7Var2 = this.R;
        if (z) {
            try {
                qb7Var2.g(j2, this.P);
            } catch (InterruptedException unused) {
                throw new InterruptedIOException();
            } catch (TimeoutException e) {
                throw new IOException(e);
            }
        }
        q81 q81Var2 = new q81(w21Var, f31Var.f, jE);
        if (this.Z == null) {
            y05 y05Var = this.W;
            q81Var2.C = 0;
            try {
                y05Var.K(10);
                q81Var2.h(y05Var.a, 0, 10, false);
                if (y05Var.D() != 4801587) {
                    q81Var = null;
                    jU = -9223372036854775807L;
                    j = -9223372036854775807L;
                } else {
                    y05Var.O(3);
                    int iZ = y05Var.z();
                    int i4 = iZ + 10;
                    q81Var = null;
                    byte[] bArr = y05Var.a;
                    j = -9223372036854775807L;
                    if (i4 > bArr.length) {
                        y05Var.K(i4);
                        System.arraycopy(bArr, 0, y05Var.a, 0, 10);
                    }
                    q81Var2.h(y05Var.a, 10, iZ, false);
                    jd4 jd4VarJ = this.V.J(y05Var.a, iZ);
                    if (jd4VarJ == null) {
                        jU = j;
                    } else {
                        fd4[] fd4VarArr = jd4VarJ.a;
                        int length = fd4VarArr.length;
                        int i5 = 0;
                        while (true) {
                            if (i5 >= length) {
                                fd4Var = null;
                                break;
                            }
                            fd4 fd4Var2 = fd4VarArr[i5];
                            if (lb5.class.isAssignableFrom(fd4Var2.getClass())) {
                                fd4Var = (fd4) lb5.class.cast(fd4Var2);
                                if (!((lb5) fd4Var).b.equals("com.apple.streaming.transportStreamTimestamp")) {
                                    fd4Var = null;
                                }
                            } else {
                                fd4Var = null;
                            }
                            if (fd4Var != null) {
                                break;
                            }
                            i5++;
                        }
                        lb5 lb5Var = (lb5) fd4Var;
                        if (lb5Var == null) {
                            jU = j;
                        } else {
                            System.arraycopy(lb5Var.c, 0, y05Var.a, 0, 8);
                            y05Var.N(0);
                            y05Var.M(8);
                            jU = y05Var.u() & 8589934591L;
                        }
                    }
                }
            } catch (EOFException unused2) {
                q81Var = null;
                j = -9223372036854775807L;
            }
            q81Var2.C = 0;
            hb hbVar2 = this.O;
            if (hbVar2 == null) {
                Uri uri = f31Var.a;
                Map mapQ = w21Var.q();
                y81 y81Var = this.S;
                y81Var.getClass();
                ue2 ue2Var = ((og0) this).A;
                int iU = j93.u(ue2Var.n);
                List list2 = (List) mapQ.get("Content-Type");
                int iU2 = j93.u((list2 == null || list2.isEmpty()) ? q81Var : (String) list2.get(0));
                int iV = j93.v(uri);
                ArrayList arrayList = new ArrayList(7);
                y81.a(iU, arrayList);
                y81.a(iU2, arrayList);
                y81.a(iV, arrayList);
                int i6 = 0;
                for (int i7 = 7; i6 < i7; i7 = 7) {
                    y81.a(y81.c[i6], arrayList);
                    i6++;
                }
                q81Var2.C = 0;
                ?? r19 = q81Var;
                int i8 = 0;
                while (true) {
                    int size = arrayList.size();
                    qb7 qb7Var3 = this.R;
                    if (i8 >= size) {
                        j2 = j2;
                        i = 0;
                        r19.getClass();
                        hbVar = new hb(r19, ue2Var, qb7Var3, y81Var.a, y81Var.b);
                        break;
                    }
                    int iIntValue = ((Integer) arrayList.get(i8)).intValue();
                    int i9 = i8;
                    if (iIntValue == 0) {
                        qb7Var = qb7Var3;
                        j2 = j2;
                        arrayList = arrayList;
                        w4Var = new w4();
                    } else if (iIntValue == 1) {
                        qb7Var = qb7Var3;
                        j2 = j2;
                        arrayList = arrayList;
                        w4Var = new y4();
                    } else if (iIntValue == 2) {
                        qb7Var = qb7Var3;
                        j2 = j2;
                        arrayList = arrayList;
                        w4Var = new w8(0);
                    } else if (iIntValue != 7) {
                        List list3 = this.T;
                        de4 de4Var = t27.n;
                        if (iIntValue == 8) {
                            v60 v60Var2 = y81Var.a;
                            boolean z3 = y81Var.b;
                            jd4 jd4Var = ue2Var.l;
                            if (jd4Var == null) {
                                v60Var = v60Var2;
                                z2 = z3;
                            } else {
                                fd4[] fd4VarArr2 = jd4Var.a;
                                int length2 = fd4VarArr2.length;
                                int i10 = 0;
                                while (true) {
                                    if (i10 >= length2) {
                                        v60Var = v60Var2;
                                        z2 = z3;
                                        obj = q81Var;
                                        break;
                                    }
                                    v60Var = v60Var2;
                                    fd4 fd4Var3 = fd4VarArr2[i10];
                                    z2 = z3;
                                    fd4[] fd4VarArr3 = fd4VarArr2;
                                    if (st2.class.isAssignableFrom(fd4Var3.getClass())) {
                                        fd4 fd4Var4 = (fd4) st2.class.cast(fd4Var3);
                                        boolean zIsEmpty = ((st2) fd4Var4).c.isEmpty();
                                        obj = fd4Var4;
                                        if (zIsEmpty) {
                                            obj = q81Var;
                                        }
                                    } else {
                                        obj = q81Var;
                                    }
                                    if (obj != null) {
                                        break;
                                    }
                                    i10++;
                                    v60Var2 = v60Var;
                                    z3 = z2;
                                    fd4VarArr2 = fd4VarArr3;
                                }
                                i2 = obj != null ? 4 : 0;
                                if (z2) {
                                    t27Var = v60Var;
                                } else {
                                    i2 |= 32;
                                    t27Var = de4Var;
                                }
                                int i11 = i2;
                                if (list3 != null) {
                                    list = list3;
                                } else {
                                    list = g06.B;
                                }
                                qb7Var = qb7Var3;
                                nh2Var = new nh2(t27Var, i11, qb7Var3, null, list, null);
                            }
                            if (z2) {
                                i2 |= 32;
                                t27Var = de4Var;
                            } else {
                                t27Var = v60Var;
                            }
                            int i12 = i2;
                            if (list3 != null) {
                                list = list3;
                            } else {
                                list = g06.B;
                            }
                            qb7Var = qb7Var3;
                            nh2Var = new nh2(t27Var, i12, qb7Var3, null, list, null);
                        } else if (iIntValue == 11) {
                            v60 v60Var3 = y81Var.a;
                            boolean z4 = y81Var.b;
                            if (list3 != null) {
                                i3 = 48;
                                listSingletonList = list3;
                            } else {
                                te2 te2Var = new te2();
                                te2Var.m = je4.p("application/cea-608");
                                listSingletonList = Collections.singletonList(new ue2(te2Var));
                                i3 = 16;
                            }
                            String str = ue2Var.k;
                            qb7Var = qb7Var3;
                            if (!TextUtils.isEmpty(str)) {
                                if (je4.c(str, "audio/mp4a-latm") == null) {
                                    i3 |= 2;
                                }
                                if (je4.c(str, "video/avc") == null) {
                                    i3 |= 4;
                                }
                            }
                            nh2Var = new hg7(2, !z4 ? 1 : 0, !z4 ? de4Var : v60Var3, qb7Var, new dc1(i3, listSingletonList));
                        } else if (iIntValue != 13) {
                            w4Var = q81Var;
                            qb7Var = qb7Var3;
                            j2 = j2;
                            arrayList = arrayList;
                        } else {
                            j2 = j2;
                            arrayList = arrayList;
                            qb7Var = qb7Var3;
                            w4Var = new t28(ue2Var.d, qb7Var3, y81Var.a, y81Var.b);
                        }
                        w4Var = nh2Var;
                    } else {
                        qb7Var = qb7Var3;
                        j2 = j2;
                        arrayList = arrayList;
                        w4Var = new qg4(0L);
                    }
                    w4Var.getClass();
                    try {
                        zC = w4Var.c(q81Var2);
                        i = 0;
                        q81Var2.C = 0;
                    } catch (EOFException unused3) {
                        i = 0;
                        q81Var2.C = 0;
                        zC = false;
                    } catch (Throwable th) {
                        q81Var2.C = 0;
                        throw th;
                    }
                    if (zC) {
                        hbVar = new hb(w4Var, ue2Var, qb7Var, y81Var.a, y81Var.b);
                        break;
                    }
                    ue2 ue2Var2 = ue2Var;
                    if (r19 == 0 && (iIntValue == iU || iIntValue == iU2 || iIntValue == iV || iIntValue == 11)) {
                        r19 = w4Var;
                    }
                    i8 = i9 + 1;
                    ue2Var = ue2Var2;
                    arrayList = arrayList;
                    j2 = j2;
                    r19 = r19;
                }
            } else {
                a12 a12Var = (a12) hbVar2.y;
                t78.s(!((a12Var instanceof hg7) || (a12Var instanceof nh2)));
                if (a12Var instanceof t28) {
                    qg4Var = new t28(((ue2) hbVar2.z).d, (qb7) hbVar2.A, (t27) hbVar2.B, hbVar2.x);
                } else if (a12Var instanceof w8) {
                    qg4Var = new w8(0);
                } else if (a12Var instanceof w4) {
                    qg4Var = new w4();
                } else if (a12Var instanceof y4) {
                    qg4Var = new y4();
                } else {
                    if (!(a12Var instanceof qg4)) {
                        a66.m("Unexpected extractor type for recreation: ".concat(a12Var.getClass().getSimpleName()));
                        return q81Var;
                    }
                    qg4Var = new qg4(0);
                }
                hbVar = new hb(qg4Var, (ue2) hbVar2.z, (qb7) hbVar2.A, (t27) hbVar2.B, hbVar2.x);
                j2 = j2;
                i = 0;
            }
            hb hbVar3 = hbVar;
            this.Z = hbVar3;
            a12 a12Var2 = (a12) hbVar3.y;
            if ((a12Var2 instanceof w8) || (a12Var2 instanceof w4) || (a12Var2 instanceof y4) || (a12Var2 instanceof qg4)) {
                qt2 qt2Var = this.a0;
                long jB = jU != j ? qb7Var2.b(jU) : j2;
                if (qt2Var.s0 != jB) {
                    qt2Var.s0 = jB;
                    pt2[] pt2VarArr = qt2Var.S;
                    int length3 = pt2VarArr.length;
                    for (int i13 = i; i13 < length3; i13++) {
                        pt2 pt2Var = pt2VarArr[i13];
                        if (pt2Var.F != jB) {
                            pt2Var.F = jB;
                            pt2Var.z = true;
                        }
                    }
                }
            } else {
                qt2 qt2Var2 = this.a0;
                if (qt2Var2.s0 != 0) {
                    qt2Var2.s0 = 0L;
                    pt2[] pt2VarArr2 = qt2Var2.S;
                    int length4 = pt2VarArr2.length;
                    for (int i14 = i; i14 < length4; i14++) {
                        pt2 pt2Var2 = pt2VarArr2[i14];
                        if (pt2Var2.F != 0) {
                            pt2Var2.F = 0L;
                            pt2Var2.z = true;
                        }
                    }
                }
            }
            this.a0.U.clear();
            ((a12) this.Z.y).f(this.a0);
        } else {
            i = 0;
        }
        qt2 qt2Var3 = this.a0;
        rm1 rm1Var = qt2Var3.t0;
        rm1 rm1Var2 = this.U;
        if (!Objects.equals(rm1Var, rm1Var2)) {
            qt2Var3.t0 = rm1Var2;
            int i15 = i;
            while (true) {
                pt2[] pt2VarArr3 = qt2Var3.S;
                if (i15 >= pt2VarArr3.length) {
                    break;
                }
                if (qt2Var3.l0[i15]) {
                    pt2 pt2Var3 = pt2VarArr3[i15];
                    pt2Var3.I = rm1Var2;
                    pt2Var3.z = true;
                }
                i15++;
            }
        }
        return q81Var2;
    }
}
