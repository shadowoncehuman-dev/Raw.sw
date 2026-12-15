package defpackage;

import io.github.expo.kolibri.binary.BinaryTag;
import io.github.expo.kolibri.binary.StringScratchKt;
import io.github.expo.modules.v2.types.CppType;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class if5 extends ul2 {
    public static final if5 Z;
    public static final pg3 a0 = new pg3(18);
    public int A;
    public int B;
    public int C;
    public sf5 D;
    public int E;
    public List F;
    public sf5 G;
    public int H;
    public List I;
    public List J;
    public int K;
    public List L;
    public ag5 M;
    public int N;
    public int O;
    public List P;
    public List Q;
    public List R;
    public List S;
    public List T;
    public List U;
    public List V;
    public List W;
    public byte X;
    public int Y;
    public final w80 y;
    public int z;

    static {
        if5 if5Var = new if5();
        Z = if5Var;
        if5Var.p();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:9:0x0046 */
    /* JADX WARN: Multi-variable type inference failed */
    public if5(rk0 rk0Var, q02 q02Var) throws Throwable {
        Throwable th;
        int i;
        int i2;
        IOException e;
        l83 e2;
        this.K = -1;
        this.X = (byte) -1;
        this.Y = -1;
        p();
        v80 v80VarI = w80.i();
        boolean z = true;
        z40 z40VarB = z40.B(v80VarI, 1);
        boolean z2 = false;
        int i3 = 0;
        while (true) {
            int i4 = 1048576;
            boolean z3 = z;
            try {
                if (z2) {
                    if ((i3 & 32) == 32) {
                        this.F = Collections.unmodifiableList(this.F);
                    }
                    if ((i3 & CppType.NULLABLE) == 256) {
                        this.I = Collections.unmodifiableList(this.I);
                    }
                    if ((i3 & CppType.USES_BUFFER) == 512) {
                        this.J = Collections.unmodifiableList(this.J);
                    }
                    if ((i3 & 65536) == 65536) {
                        this.R = Collections.unmodifiableList(this.R);
                    }
                    if ((i3 & 131072) == 131072) {
                        this.S = Collections.unmodifiableList(this.S);
                    }
                    if ((i3 & 262144) == 262144) {
                        this.T = Collections.unmodifiableList(this.T);
                    }
                    if ((i3 & 1024) == 1024) {
                        this.L = Collections.unmodifiableList(this.L);
                    }
                    if ((i3 & 16384) == 16384) {
                        this.P = Collections.unmodifiableList(this.P);
                    }
                    if ((i3 & 32768) == 32768) {
                        this.Q = Collections.unmodifiableList(this.Q);
                    }
                    if ((i3 & 524288) == 524288) {
                        this.U = Collections.unmodifiableList(this.U);
                    }
                    if ((i3 & 1048576) == 1048576) {
                        this.V = Collections.unmodifiableList(this.V);
                    }
                    if ((i3 & 2097152) == 2097152) {
                        this.W = Collections.unmodifiableList(this.W);
                    }
                    try {
                        z40VarB.z();
                    } catch (IOException unused) {
                    } finally {
                        this.y = v80VarI.p();
                    }
                    m();
                    return;
                }
                try {
                    int iN = rk0Var.n();
                    try {
                        try {
                            switch (iN) {
                                case BinaryTag.BOOLEAN /* 0 */:
                                    z2 = z3;
                                    z = z3;
                                    break;
                                case 8:
                                    i = 1048576;
                                    i2 = 2097152;
                                    this.z |= 2;
                                    this.B = rk0Var.f();
                                    z = z3;
                                    break;
                                case 16:
                                    i = 1048576;
                                    i2 = 2097152;
                                    this.z |= 4;
                                    this.C = rk0Var.f();
                                    z = z3;
                                    break;
                                case 26:
                                    i = 1048576;
                                    i2 = 2097152;
                                    rf5 rf5VarS = (this.z & 8) == 8 ? this.D.s() : null;
                                    sf5 sf5Var = (sf5) rk0Var.g(sf5.R, q02Var);
                                    this.D = sf5Var;
                                    if (rf5VarS != 0) {
                                        rf5VarS.j(sf5Var);
                                        this.D = rf5VarS.g();
                                    }
                                    this.z |= 8;
                                    z = z3;
                                    break;
                                case 34:
                                    i = 1048576;
                                    i2 = 2097152;
                                    if ((i3 & 32) != 32) {
                                        this.F = new ArrayList();
                                        i3 |= 32;
                                    }
                                    this.F.add(rk0Var.g(xf5.K, q02Var));
                                    z = z3;
                                    break;
                                case 42:
                                    i = 1048576;
                                    i2 = 2097152;
                                    rf5 rf5VarS2 = (this.z & 32) == 32 ? this.G.s() : null;
                                    sf5 sf5Var2 = (sf5) rk0Var.g(sf5.R, q02Var);
                                    this.G = sf5Var2;
                                    if (rf5VarS2 != 0) {
                                        rf5VarS2.j(sf5Var2);
                                        this.G = rf5VarS2.g();
                                    }
                                    this.z |= 32;
                                    z = z3;
                                    break;
                                case 50:
                                    i = 1048576;
                                    i2 = 2097152;
                                    zf5 zf5VarP = (this.z & StringScratchKt.STRING_SCRATCH_MIN_CAPACITY) == 128 ? this.M.p() : null;
                                    ag5 ag5Var = (ag5) rk0Var.g(ag5.L, q02Var);
                                    this.M = ag5Var;
                                    if (zf5VarP != 0) {
                                        zf5VarP.j(ag5Var);
                                        this.M = zf5VarP.g();
                                    }
                                    this.z |= StringScratchKt.STRING_SCRATCH_MIN_CAPACITY;
                                    z = z3;
                                    break;
                                case 56:
                                    i = 1048576;
                                    i2 = 2097152;
                                    this.z |= CppType.NULLABLE;
                                    this.N = rk0Var.f();
                                    z = z3;
                                    break;
                                case 64:
                                    i = 1048576;
                                    i2 = 2097152;
                                    this.z |= CppType.USES_BUFFER;
                                    this.O = rk0Var.f();
                                    z = z3;
                                    break;
                                case 72:
                                    i = 1048576;
                                    i2 = 2097152;
                                    this.z |= 16;
                                    this.E = rk0Var.f();
                                    z = z3;
                                    break;
                                case 80:
                                    i = 1048576;
                                    i2 = 2097152;
                                    this.z |= 64;
                                    this.H = rk0Var.f();
                                    z = z3;
                                    break;
                                case 88:
                                    i = 1048576;
                                    i2 = 2097152;
                                    this.z |= 1;
                                    this.A = rk0Var.f();
                                    z = z3;
                                    break;
                                case 98:
                                    i = 1048576;
                                    i2 = 2097152;
                                    if ((i3 & CppType.NULLABLE) != 256) {
                                        this.I = new ArrayList();
                                        i3 |= CppType.NULLABLE;
                                    }
                                    this.I.add(rk0Var.g(sf5.R, q02Var));
                                    z = z3;
                                    break;
                                case 104:
                                    i = 1048576;
                                    i2 = 2097152;
                                    if ((i3 & CppType.USES_BUFFER) != 512) {
                                        this.J = new ArrayList();
                                        i3 |= CppType.USES_BUFFER;
                                    }
                                    this.J.add(Integer.valueOf(rk0Var.f()));
                                    z = z3;
                                    break;
                                case 106:
                                    i = 1048576;
                                    i2 = 2097152;
                                    int iD = rk0Var.d(rk0Var.k());
                                    if ((i3 & CppType.USES_BUFFER) != 512 && rk0Var.b() > 0) {
                                        this.J = new ArrayList();
                                        i3 |= CppType.USES_BUFFER;
                                    }
                                    while (rk0Var.b() > 0) {
                                        this.J.add(Integer.valueOf(rk0Var.f()));
                                    }
                                    rk0Var.c(iD);
                                    z = z3;
                                    break;
                                case 114:
                                    i = 1048576;
                                    i2 = 2097152;
                                    if ((i3 & 65536) != 65536) {
                                        this.R = new ArrayList();
                                        i3 |= 65536;
                                    }
                                    this.R.add(rk0Var.g(he5.E, q02Var));
                                    z = z3;
                                    break;
                                case 122:
                                    i = 1048576;
                                    i2 = 2097152;
                                    if ((i3 & 131072) != 131072) {
                                        this.S = new ArrayList();
                                        i3 |= 131072;
                                    }
                                    this.S.add(rk0Var.g(he5.E, q02Var));
                                    z = z3;
                                    break;
                                case 130:
                                    i = 1048576;
                                    i2 = 2097152;
                                    if ((i3 & 262144) != 262144) {
                                        this.T = new ArrayList();
                                        i3 |= 262144;
                                    }
                                    this.T.add(rk0Var.g(he5.E, q02Var));
                                    z = z3;
                                    break;
                                case 138:
                                    i = 1048576;
                                    i2 = 2097152;
                                    if ((i3 & 1024) != 1024) {
                                        this.L = new ArrayList();
                                        i3 |= 1024;
                                    }
                                    this.L.add(rk0Var.g(ag5.L, q02Var));
                                    z = z3;
                                    break;
                                case 248:
                                    i = 1048576;
                                    i2 = 2097152;
                                    if ((i3 & 16384) != 16384) {
                                        this.P = new ArrayList();
                                        i3 |= 16384;
                                    }
                                    this.P.add(Integer.valueOf(rk0Var.f()));
                                    z = z3;
                                    break;
                                case 250:
                                    i2 = 2097152;
                                    int iD2 = rk0Var.d(rk0Var.k());
                                    if ((i3 & 16384) != 16384 && rk0Var.b() > 0) {
                                        this.P = new ArrayList();
                                        i3 |= 16384;
                                    }
                                    while (rk0Var.b() > 0) {
                                        int i5 = i4;
                                        this.P.add(Integer.valueOf(rk0Var.f()));
                                        i4 = i5;
                                    }
                                    i = i4;
                                    rk0Var.c(iD2);
                                    z = z3;
                                    break;
                                case 258:
                                    i2 = 2097152;
                                    if ((i3 & 32768) != 32768) {
                                        this.Q = new ArrayList();
                                        i3 |= 32768;
                                    }
                                    this.Q.add(rk0Var.g(le5.E, q02Var));
                                    z = z3;
                                    break;
                                case 266:
                                    i2 = 2097152;
                                    if ((i3 & 524288) != 524288) {
                                        this.U = new ArrayList();
                                        i3 |= 524288;
                                    }
                                    this.U.add(rk0Var.g(he5.E, q02Var));
                                    z = z3;
                                    break;
                                case 274:
                                    i2 = 2097152;
                                    if ((i3 & 1048576) != 1048576) {
                                        this.V = new ArrayList();
                                        i3 |= 1048576;
                                    }
                                    this.V.add(rk0Var.g(he5.E, q02Var));
                                    z = z3;
                                    break;
                                case 282:
                                    if ((i3 & 2097152) != 2097152) {
                                        this.W = new ArrayList();
                                        i3 |= 2097152;
                                    }
                                    try {
                                        i2 = 2097152;
                                        this.W.add(rk0Var.g(he5.E, q02Var));
                                        z = z3;
                                    } catch (l83 e3) {
                                        e2 = e3;
                                        e2.a(this);
                                        throw e2;
                                    } catch (IOException e4) {
                                        e = e4;
                                        l83 l83Var = new l83(e.getMessage());
                                        l83Var.a(this);
                                        throw l83Var;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        i2 = 2097152;
                                        i = 1048576;
                                        if ((i3 & 32) == 32) {
                                            this.F = Collections.unmodifiableList(this.F);
                                        }
                                        if ((i3 & CppType.NULLABLE) == 256) {
                                            this.I = Collections.unmodifiableList(this.I);
                                        }
                                        if ((i3 & CppType.USES_BUFFER) == 512) {
                                            this.J = Collections.unmodifiableList(this.J);
                                        }
                                        if ((i3 & 65536) == 65536) {
                                            this.R = Collections.unmodifiableList(this.R);
                                        }
                                        if ((i3 & 131072) == 131072) {
                                            this.S = Collections.unmodifiableList(this.S);
                                        }
                                        if ((i3 & 262144) == 262144) {
                                            this.T = Collections.unmodifiableList(this.T);
                                        }
                                        if ((i3 & 1024) == 1024) {
                                            this.L = Collections.unmodifiableList(this.L);
                                        }
                                        if ((i3 & 16384) == 16384) {
                                            this.P = Collections.unmodifiableList(this.P);
                                        }
                                        if ((i3 & 32768) == 32768) {
                                            this.Q = Collections.unmodifiableList(this.Q);
                                        }
                                        if ((i3 & 524288) == 524288) {
                                            this.U = Collections.unmodifiableList(this.U);
                                        }
                                        if ((i3 & i) == i) {
                                            this.V = Collections.unmodifiableList(this.V);
                                        }
                                        if ((i3 & i2) == i2) {
                                            this.W = Collections.unmodifiableList(this.W);
                                        }
                                        try {
                                            z40VarB.z();
                                            break;
                                        } catch (IOException unused2) {
                                        } finally {
                                            this.y = v80VarI.p();
                                        }
                                        m();
                                        throw th;
                                    }
                                    break;
                                default:
                                    if (!n(rk0Var, z40VarB, q02Var, iN)) {
                                        z2 = z3;
                                    }
                                    z = z3;
                                    break;
                            }
                        } catch (l83 e5) {
                            e2 = e5;
                            e2.a(this);
                            throw e2;
                        } catch (IOException e6) {
                            e = e6;
                            l83 l83Var2 = new l83(e.getMessage());
                            l83Var2.a(this);
                            throw l83Var2;
                        }
                    } catch (l83 e7) {
                        e2 = e7;
                    } catch (IOException e8) {
                        e = e8;
                    } catch (Throwable th3) {
                        th = th3;
                    }
                } catch (l83 e9) {
                    e2 = e9;
                } catch (IOException e10) {
                    e = e10;
                } catch (Throwable th4) {
                    th = th4;
                    i = 1048576;
                    i2 = 2097152;
                }
            } catch (Throwable th5) {
                th = th5;
            }
        }
    }

    @Override // defpackage.s3
    public final int a() {
        List list;
        List list2;
        int i = this.Y;
        if (i != -1) {
            return i;
        }
        int iM = (this.z & 2) == 2 ? z40.m(1, this.B) : 0;
        if ((this.z & 4) == 4) {
            iM += z40.m(2, this.C);
        }
        if ((this.z & 8) == 8) {
            iM += z40.o(3, this.D);
        }
        for (int i2 = 0; i2 < this.F.size(); i2++) {
            iM += z40.o(4, (s3) this.F.get(i2));
        }
        if ((this.z & 32) == 32) {
            iM += z40.o(5, this.G);
        }
        if ((this.z & StringScratchKt.STRING_SCRATCH_MIN_CAPACITY) == 128) {
            iM += z40.o(6, this.M);
        }
        if ((this.z & CppType.NULLABLE) == 256) {
            iM += z40.m(7, this.N);
        }
        if ((this.z & CppType.USES_BUFFER) == 512) {
            iM += z40.m(8, this.O);
        }
        if ((this.z & 16) == 16) {
            iM += z40.m(9, this.E);
        }
        if ((this.z & 64) == 64) {
            iM += z40.m(10, this.H);
        }
        if ((this.z & 1) == 1) {
            iM += z40.m(11, this.A);
        }
        for (int i3 = 0; i3 < this.I.size(); i3++) {
            iM += z40.o(12, (s3) this.I.get(i3));
        }
        int i4 = 0;
        int iN = 0;
        while (true) {
            int size = this.J.size();
            list = this.J;
            if (i4 >= size) {
                break;
            }
            iN += z40.n(((Integer) list.get(i4)).intValue());
            i4++;
        }
        int iO = iM + iN;
        if (!list.isEmpty()) {
            iO = iO + 1 + z40.n(iN);
        }
        this.K = iN;
        for (int i5 = 0; i5 < this.R.size(); i5++) {
            iO += z40.o(14, (s3) this.R.get(i5));
        }
        for (int i6 = 0; i6 < this.S.size(); i6++) {
            iO += z40.o(15, (s3) this.S.get(i6));
        }
        for (int i7 = 0; i7 < this.T.size(); i7++) {
            iO += z40.o(16, (s3) this.T.get(i7));
        }
        for (int i8 = 0; i8 < this.L.size(); i8++) {
            iO += z40.o(17, (s3) this.L.get(i8));
        }
        int i9 = 0;
        int iN2 = 0;
        while (true) {
            int size2 = this.P.size();
            list2 = this.P;
            if (i9 >= size2) {
                break;
            }
            iN2 += z40.n(((Integer) list2.get(i9)).intValue());
            i9++;
        }
        int size3 = (list2.size() * 2) + iO + iN2;
        for (int i10 = 0; i10 < this.Q.size(); i10++) {
            size3 += z40.o(32, (s3) this.Q.get(i10));
        }
        for (int i11 = 0; i11 < this.U.size(); i11++) {
            size3 += z40.o(33, (s3) this.U.get(i11));
        }
        for (int i12 = 0; i12 < this.V.size(); i12++) {
            size3 += z40.o(34, (s3) this.V.get(i12));
        }
        for (int i13 = 0; i13 < this.W.size(); i13++) {
            size3 += z40.o(35, (s3) this.W.get(i13));
        }
        int size4 = this.y.size() + j() + size3;
        this.Y = size4;
        return size4;
    }

    @Override // defpackage.rc4
    public final boolean b() {
        byte b = this.X;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        int i = this.z;
        if ((i & 4) != 4) {
            this.X = (byte) 0;
            return false;
        }
        if ((i & 8) == 8 && !this.D.b()) {
            this.X = (byte) 0;
            return false;
        }
        for (int i2 = 0; i2 < this.F.size(); i2++) {
            if (!((xf5) this.F.get(i2)).b()) {
                this.X = (byte) 0;
                return false;
            }
        }
        if ((this.z & 32) == 32 && !this.G.b()) {
            this.X = (byte) 0;
            return false;
        }
        for (int i3 = 0; i3 < this.I.size(); i3++) {
            if (!((sf5) this.I.get(i3)).b()) {
                this.X = (byte) 0;
                return false;
            }
        }
        for (int i4 = 0; i4 < this.L.size(); i4++) {
            if (!((ag5) this.L.get(i4)).b()) {
                this.X = (byte) 0;
                return false;
            }
        }
        if ((this.z & StringScratchKt.STRING_SCRATCH_MIN_CAPACITY) == 128 && !this.M.b()) {
            this.X = (byte) 0;
            return false;
        }
        for (int i5 = 0; i5 < this.Q.size(); i5++) {
            if (!((le5) this.Q.get(i5)).b()) {
                this.X = (byte) 0;
                return false;
            }
        }
        for (int i6 = 0; i6 < this.R.size(); i6++) {
            if (!((he5) this.R.get(i6)).b()) {
                this.X = (byte) 0;
                return false;
            }
        }
        for (int i7 = 0; i7 < this.S.size(); i7++) {
            if (!((he5) this.S.get(i7)).b()) {
                this.X = (byte) 0;
                return false;
            }
        }
        for (int i8 = 0; i8 < this.T.size(); i8++) {
            if (!((he5) this.T.get(i8)).b()) {
                this.X = (byte) 0;
                return false;
            }
        }
        for (int i9 = 0; i9 < this.U.size(); i9++) {
            if (!((he5) this.U.get(i9)).b()) {
                this.X = (byte) 0;
                return false;
            }
        }
        for (int i10 = 0; i10 < this.V.size(); i10++) {
            if (!((he5) this.V.get(i10)).b()) {
                this.X = (byte) 0;
                return false;
            }
        }
        for (int i11 = 0; i11 < this.W.size(); i11++) {
            if (!((he5) this.W.get(i11)).b()) {
                this.X = (byte) 0;
                return false;
            }
        }
        if (i()) {
            this.X = (byte) 1;
            return true;
        }
        this.X = (byte) 0;
        return false;
    }

    @Override // defpackage.rc4
    public final s3 c() {
        return Z;
    }

    @Override // defpackage.s3
    public final ql2 d() {
        return hf5.h();
    }

    @Override // defpackage.s3
    public final ql2 e() {
        hf5 hf5VarH = hf5.h();
        hf5VarH.j(this);
        return hf5VarH;
    }

    @Override // defpackage.s3
    public final void f(z40 z40Var) {
        a();
        d68 d68Var = new d68(this);
        if ((this.z & 2) == 2) {
            z40Var.T(1, this.B);
        }
        if ((this.z & 4) == 4) {
            z40Var.T(2, this.C);
        }
        if ((this.z & 8) == 8) {
            z40Var.V(3, this.D);
        }
        for (int i = 0; i < this.F.size(); i++) {
            z40Var.V(4, (s3) this.F.get(i));
        }
        if ((this.z & 32) == 32) {
            z40Var.V(5, this.G);
        }
        if ((this.z & StringScratchKt.STRING_SCRATCH_MIN_CAPACITY) == 128) {
            z40Var.V(6, this.M);
        }
        if ((this.z & CppType.NULLABLE) == 256) {
            z40Var.T(7, this.N);
        }
        if ((this.z & CppType.USES_BUFFER) == 512) {
            z40Var.T(8, this.O);
        }
        if ((this.z & 16) == 16) {
            z40Var.T(9, this.E);
        }
        if ((this.z & 64) == 64) {
            z40Var.T(10, this.H);
        }
        if ((this.z & 1) == 1) {
            z40Var.T(11, this.A);
        }
        for (int i2 = 0; i2 < this.I.size(); i2++) {
            z40Var.V(12, (s3) this.I.get(i2));
        }
        if (this.J.size() > 0) {
            z40Var.c0(106);
            z40Var.c0(this.K);
        }
        for (int i3 = 0; i3 < this.J.size(); i3++) {
            z40Var.U(((Integer) this.J.get(i3)).intValue());
        }
        for (int i4 = 0; i4 < this.R.size(); i4++) {
            z40Var.V(14, (s3) this.R.get(i4));
        }
        for (int i5 = 0; i5 < this.S.size(); i5++) {
            z40Var.V(15, (s3) this.S.get(i5));
        }
        for (int i6 = 0; i6 < this.T.size(); i6++) {
            z40Var.V(16, (s3) this.T.get(i6));
        }
        for (int i7 = 0; i7 < this.L.size(); i7++) {
            z40Var.V(17, (s3) this.L.get(i7));
        }
        for (int i8 = 0; i8 < this.P.size(); i8++) {
            z40Var.T(31, ((Integer) this.P.get(i8)).intValue());
        }
        for (int i9 = 0; i9 < this.Q.size(); i9++) {
            z40Var.V(32, (s3) this.Q.get(i9));
        }
        for (int i10 = 0; i10 < this.U.size(); i10++) {
            z40Var.V(33, (s3) this.U.get(i10));
        }
        for (int i11 = 0; i11 < this.V.size(); i11++) {
            z40Var.V(34, (s3) this.V.get(i11));
        }
        for (int i12 = 0; i12 < this.W.size(); i12++) {
            z40Var.V(35, (s3) this.W.get(i12));
        }
        d68Var.J(19000, z40Var);
        z40Var.Y(this.y);
    }

    public final void p() {
        this.A = 518;
        this.B = 2054;
        this.C = 0;
        sf5 sf5Var = sf5.Q;
        this.D = sf5Var;
        this.E = 0;
        List list = Collections.EMPTY_LIST;
        this.F = list;
        this.G = sf5Var;
        this.H = 0;
        this.I = list;
        this.J = list;
        this.L = list;
        this.M = ag5.K;
        this.N = 0;
        this.O = 0;
        this.P = list;
        this.Q = list;
        this.R = list;
        this.S = list;
        this.T = list;
        this.U = list;
        this.V = list;
        this.W = list;
    }

    public if5() {
        this.K = -1;
        this.X = (byte) -1;
        this.Y = -1;
        this.y = w80.x;
    }

    public if5(hf5 hf5Var) {
        super(hf5Var);
        this.K = -1;
        this.X = (byte) -1;
        this.Y = -1;
        this.y = hf5Var.x;
    }
}
