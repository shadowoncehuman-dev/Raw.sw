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
public final class af5 extends ul2 {
    public static final af5 V;
    public static final pg3 W = new pg3(15);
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
    public List M;
    public yf5 N;
    public List O;
    public pe5 P;
    public List Q;
    public List R;
    public List S;
    public byte T;
    public int U;
    public final w80 y;
    public int z;

    static {
        af5 af5Var = new af5();
        V = af5Var;
        af5Var.p();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:10:0x0045 */
    /* JADX WARN: Multi-variable type inference failed */
    public af5(rk0 rk0Var, q02 q02Var) throws Throwable {
        Throwable th;
        int i;
        int i2;
        IOException e;
        l83 e2;
        this.K = -1;
        this.T = (byte) -1;
        this.U = -1;
        p();
        v80 v80Var = new v80();
        boolean z = true;
        z40 z40VarB = z40.B(v80Var, 1);
        boolean z2 = false;
        int i3 = 0;
        while (true) {
            int i4 = 32768;
            boolean z3 = z;
            if (z2) {
                if ((i3 & 32) == 32) {
                    this.F = Collections.unmodifiableList(this.F);
                }
                if ((i3 & 2048) == 2048) {
                    this.M = Collections.unmodifiableList(this.M);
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
                if ((i3 & 1024) == 1024) {
                    this.L = Collections.unmodifiableList(this.L);
                }
                if ((i3 & 8192) == 8192) {
                    this.O = Collections.unmodifiableList(this.O);
                }
                if ((i3 & 32768) == 32768) {
                    this.Q = Collections.unmodifiableList(this.Q);
                }
                if ((i3 & 131072) == 131072) {
                    this.S = Collections.unmodifiableList(this.S);
                }
                try {
                    z40VarB.O();
                } catch (IOException unused) {
                } finally {
                    this.y = v80Var.p();
                }
                m();
                return;
            }
            try {
                try {
                    int iN = rk0Var.n();
                    Cloneable cloneableR = null;
                    try {
                        try {
                            switch (iN) {
                                case BinaryTag.BOOLEAN /* 0 */:
                                    z2 = z3;
                                    z = z3;
                                    break;
                                case 8:
                                    i = 32768;
                                    i2 = 131072;
                                    this.z |= 2;
                                    this.B = rk0Var.k();
                                    z = z3;
                                    break;
                                case 16:
                                    i = 32768;
                                    i2 = 131072;
                                    this.z |= 4;
                                    this.C = rk0Var.k();
                                    z = z3;
                                    break;
                                case 26:
                                    i = 32768;
                                    i2 = 131072;
                                    if ((this.z & 8) == 8) {
                                        sf5 sf5Var = this.D;
                                        sf5Var.getClass();
                                        cloneableR = sf5.r(sf5Var);
                                    }
                                    rf5 rf5Var = cloneableR;
                                    sf5 sf5Var2 = (sf5) rk0Var.g(sf5.R, q02Var);
                                    this.D = sf5Var2;
                                    if (rf5Var != 0) {
                                        rf5Var.j(sf5Var2);
                                        this.D = rf5Var.g();
                                    }
                                    this.z |= 8;
                                    z = z3;
                                    break;
                                case 34:
                                    i = 32768;
                                    i2 = 131072;
                                    if ((i3 & 32) != 32) {
                                        this.F = new ArrayList();
                                        i3 |= 32;
                                    }
                                    this.F.add(rk0Var.g(xf5.K, q02Var));
                                    z = z3;
                                    break;
                                case 42:
                                    i = 32768;
                                    i2 = 131072;
                                    if ((this.z & 32) == 32) {
                                        sf5 sf5Var3 = this.G;
                                        sf5Var3.getClass();
                                        cloneableR = sf5.r(sf5Var3);
                                    }
                                    rf5 rf5Var2 = cloneableR;
                                    sf5 sf5Var4 = (sf5) rk0Var.g(sf5.R, q02Var);
                                    this.G = sf5Var4;
                                    if (rf5Var2 != 0) {
                                        rf5Var2.j(sf5Var4);
                                        this.G = rf5Var2.g();
                                    }
                                    this.z |= 32;
                                    z = z3;
                                    break;
                                case 50:
                                    i = 32768;
                                    i2 = 131072;
                                    if ((i3 & 2048) != 2048) {
                                        this.M = new ArrayList();
                                        i3 |= 2048;
                                    }
                                    this.M.add(rk0Var.g(ag5.L, q02Var));
                                    z = z3;
                                    break;
                                case 56:
                                    i = 32768;
                                    i2 = 131072;
                                    this.z |= 16;
                                    this.E = rk0Var.k();
                                    z = z3;
                                    break;
                                case 64:
                                    i = 32768;
                                    i2 = 131072;
                                    this.z |= 64;
                                    this.H = rk0Var.k();
                                    z = z3;
                                    break;
                                case 72:
                                    i = 32768;
                                    i2 = 131072;
                                    this.z |= 1;
                                    this.A = rk0Var.k();
                                    z = z3;
                                    break;
                                case 82:
                                    i = 32768;
                                    i2 = 131072;
                                    if ((i3 & CppType.NULLABLE) != 256) {
                                        this.I = new ArrayList();
                                        i3 |= CppType.NULLABLE;
                                    }
                                    this.I.add(rk0Var.g(sf5.R, q02Var));
                                    z = z3;
                                    break;
                                case 88:
                                    i = 32768;
                                    i2 = 131072;
                                    if ((i3 & CppType.USES_BUFFER) != 512) {
                                        this.J = new ArrayList();
                                        i3 |= CppType.USES_BUFFER;
                                    }
                                    this.J.add(Integer.valueOf(rk0Var.k()));
                                    z = z3;
                                    break;
                                case 90:
                                    i = 32768;
                                    i2 = 131072;
                                    int iD = rk0Var.d(rk0Var.k());
                                    if ((i3 & CppType.USES_BUFFER) != 512 && rk0Var.b() > 0) {
                                        this.J = new ArrayList();
                                        i3 |= CppType.USES_BUFFER;
                                    }
                                    while (rk0Var.b() > 0) {
                                        this.J.add(Integer.valueOf(rk0Var.k()));
                                    }
                                    rk0Var.c(iD);
                                    z = z3;
                                    break;
                                case 98:
                                    i = 32768;
                                    i2 = 131072;
                                    if ((i3 & 65536) != 65536) {
                                        this.R = new ArrayList();
                                        i3 |= 65536;
                                    }
                                    this.R.add(rk0Var.g(he5.E, q02Var));
                                    z = z3;
                                    break;
                                case 106:
                                    i = 32768;
                                    i2 = 131072;
                                    if ((i3 & 1024) != 1024) {
                                        this.L = new ArrayList();
                                        i3 |= 1024;
                                    }
                                    this.L.add(rk0Var.g(ag5.L, q02Var));
                                    z = z3;
                                    break;
                                case 242:
                                    i = 32768;
                                    i2 = 131072;
                                    if ((this.z & StringScratchKt.STRING_SCRATCH_MIN_CAPACITY) == 128) {
                                        yf5 yf5Var = this.N;
                                        yf5Var.getClass();
                                        cloneableR = yf5.i(yf5Var);
                                    }
                                    ge5 ge5Var = cloneableR;
                                    yf5 yf5Var2 = (yf5) rk0Var.g(yf5.E, q02Var);
                                    this.N = yf5Var2;
                                    if (ge5Var != 0) {
                                        ge5Var.k(yf5Var2);
                                        this.N = ge5Var.g();
                                    }
                                    this.z |= StringScratchKt.STRING_SCRATCH_MIN_CAPACITY;
                                    z = z3;
                                    break;
                                case 248:
                                    i = 32768;
                                    i2 = 131072;
                                    if ((i3 & 8192) != 8192) {
                                        this.O = new ArrayList();
                                        i3 |= 8192;
                                    }
                                    this.O.add(Integer.valueOf(rk0Var.k()));
                                    z = z3;
                                    break;
                                case 250:
                                    i2 = 131072;
                                    int iD2 = rk0Var.d(rk0Var.k());
                                    if ((i3 & 8192) != 8192 && rk0Var.b() > 0) {
                                        this.O = new ArrayList();
                                        i3 |= 8192;
                                    }
                                    while (rk0Var.b() > 0) {
                                        int i5 = i4;
                                        this.O.add(Integer.valueOf(rk0Var.k()));
                                        i4 = i5;
                                    }
                                    i = i4;
                                    rk0Var.c(iD2);
                                    z = z3;
                                    break;
                                case 258:
                                    i2 = 131072;
                                    oe5 oe5VarI = (this.z & CppType.NULLABLE) == 256 ? this.P.i() : null;
                                    pe5 pe5Var = (pe5) rk0Var.g(pe5.C, q02Var);
                                    this.P = pe5Var;
                                    if (oe5VarI != 0) {
                                        oe5VarI.k(pe5Var);
                                        this.P = oe5VarI.f();
                                    }
                                    this.z |= CppType.NULLABLE;
                                    z = z3;
                                    break;
                                case 266:
                                    i2 = 131072;
                                    if ((i3 & 32768) != 32768) {
                                        this.Q = new ArrayList();
                                        i3 |= 32768;
                                    }
                                    this.Q.add(rk0Var.g(le5.E, q02Var));
                                    z = z3;
                                    break;
                                case 274:
                                    if ((i3 & 131072) != 131072) {
                                        this.S = new ArrayList();
                                        i3 |= 131072;
                                    }
                                    try {
                                        i2 = 131072;
                                        this.S.add(rk0Var.g(he5.E, q02Var));
                                        z = z3;
                                    } catch (l83 e3) {
                                        e2 = e3;
                                        e2.x = this;
                                        throw e2;
                                    } catch (IOException e4) {
                                        e = e4;
                                        l83 l83Var = new l83(e.getMessage());
                                        l83Var.x = this;
                                        throw l83Var;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        i2 = 131072;
                                        i = 32768;
                                        if ((i3 & 32) == 32) {
                                            this.F = Collections.unmodifiableList(this.F);
                                        }
                                        if ((i3 & 2048) == 2048) {
                                            this.M = Collections.unmodifiableList(this.M);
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
                                        if ((i3 & 1024) == 1024) {
                                            this.L = Collections.unmodifiableList(this.L);
                                        }
                                        if ((i3 & 8192) == 8192) {
                                            this.O = Collections.unmodifiableList(this.O);
                                        }
                                        if ((i3 & i) == i) {
                                            this.Q = Collections.unmodifiableList(this.Q);
                                        }
                                        if ((i3 & i2) == i2) {
                                            this.S = Collections.unmodifiableList(this.S);
                                        }
                                        try {
                                            z40VarB.O();
                                            break;
                                        } catch (IOException unused2) {
                                        } finally {
                                            this.y = v80Var.p();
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
                            e2.x = this;
                            throw e2;
                        } catch (IOException e6) {
                            e = e6;
                            l83 l83Var2 = new l83(e.getMessage());
                            l83Var2.x = this;
                            throw l83Var2;
                        }
                    } catch (l83 e7) {
                        e2 = e7;
                    } catch (IOException e8) {
                        e = e8;
                    } catch (Throwable th3) {
                        th = th3;
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            } catch (l83 e9) {
                e2 = e9;
            } catch (IOException e10) {
                e = e10;
            } catch (Throwable th5) {
                th = th5;
                i = 32768;
                i2 = 131072;
            }
        }
    }

    @Override // defpackage.s3
    public final int a() {
        List list;
        List list2;
        int i = this.U;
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
        for (int i3 = 0; i3 < this.M.size(); i3++) {
            iM += z40.o(6, (s3) this.M.get(i3));
        }
        if ((this.z & 16) == 16) {
            iM += z40.m(7, this.E);
        }
        if ((this.z & 64) == 64) {
            iM += z40.m(8, this.H);
        }
        if ((this.z & 1) == 1) {
            iM += z40.m(9, this.A);
        }
        for (int i4 = 0; i4 < this.I.size(); i4++) {
            iM += z40.o(10, (s3) this.I.get(i4));
        }
        int i5 = 0;
        int iN = 0;
        while (true) {
            int size = this.J.size();
            list = this.J;
            if (i5 >= size) {
                break;
            }
            iN += z40.n(((Integer) list.get(i5)).intValue());
            i5++;
        }
        int iO = iM + iN;
        if (!list.isEmpty()) {
            iO = iO + 1 + z40.n(iN);
        }
        this.K = iN;
        for (int i6 = 0; i6 < this.R.size(); i6++) {
            iO += z40.o(12, (s3) this.R.get(i6));
        }
        for (int i7 = 0; i7 < this.L.size(); i7++) {
            iO += z40.o(13, (s3) this.L.get(i7));
        }
        if ((this.z & StringScratchKt.STRING_SCRATCH_MIN_CAPACITY) == 128) {
            iO += z40.o(30, this.N);
        }
        int i8 = 0;
        int iN2 = 0;
        while (true) {
            int size2 = this.O.size();
            list2 = this.O;
            if (i8 >= size2) {
                break;
            }
            iN2 += z40.n(((Integer) list2.get(i8)).intValue());
            i8++;
        }
        int size3 = (list2.size() * 2) + iO + iN2;
        if ((this.z & CppType.NULLABLE) == 256) {
            size3 += z40.o(32, this.P);
        }
        for (int i9 = 0; i9 < this.Q.size(); i9++) {
            size3 += z40.o(33, (s3) this.Q.get(i9));
        }
        for (int i10 = 0; i10 < this.S.size(); i10++) {
            size3 += z40.o(34, (s3) this.S.get(i10));
        }
        int size4 = this.y.size() + j() + size3;
        this.U = size4;
        return size4;
    }

    @Override // defpackage.rc4
    public final boolean b() {
        byte b = this.T;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        int i = this.z;
        if ((i & 4) != 4) {
            this.T = (byte) 0;
            return false;
        }
        if ((i & 8) == 8 && !this.D.b()) {
            this.T = (byte) 0;
            return false;
        }
        for (int i2 = 0; i2 < this.F.size(); i2++) {
            if (!((xf5) this.F.get(i2)).b()) {
                this.T = (byte) 0;
                return false;
            }
        }
        if ((this.z & 32) == 32 && !this.G.b()) {
            this.T = (byte) 0;
            return false;
        }
        for (int i3 = 0; i3 < this.I.size(); i3++) {
            if (!((sf5) this.I.get(i3)).b()) {
                this.T = (byte) 0;
                return false;
            }
        }
        for (int i4 = 0; i4 < this.L.size(); i4++) {
            if (!((ag5) this.L.get(i4)).b()) {
                this.T = (byte) 0;
                return false;
            }
        }
        for (int i5 = 0; i5 < this.M.size(); i5++) {
            if (!((ag5) this.M.get(i5)).b()) {
                this.T = (byte) 0;
                return false;
            }
        }
        if ((this.z & StringScratchKt.STRING_SCRATCH_MIN_CAPACITY) == 128 && !this.N.b()) {
            this.T = (byte) 0;
            return false;
        }
        if ((this.z & CppType.NULLABLE) == 256 && !this.P.b()) {
            this.T = (byte) 0;
            return false;
        }
        for (int i6 = 0; i6 < this.Q.size(); i6++) {
            if (!((le5) this.Q.get(i6)).b()) {
                this.T = (byte) 0;
                return false;
            }
        }
        for (int i7 = 0; i7 < this.R.size(); i7++) {
            if (!((he5) this.R.get(i7)).b()) {
                this.T = (byte) 0;
                return false;
            }
        }
        for (int i8 = 0; i8 < this.S.size(); i8++) {
            if (!((he5) this.S.get(i8)).b()) {
                this.T = (byte) 0;
                return false;
            }
        }
        if (i()) {
            this.T = (byte) 1;
            return true;
        }
        this.T = (byte) 0;
        return false;
    }

    @Override // defpackage.rc4
    public final s3 c() {
        return V;
    }

    @Override // defpackage.s3
    public final ql2 d() {
        return ze5.h();
    }

    @Override // defpackage.s3
    public final ql2 e() {
        ze5 ze5VarH = ze5.h();
        ze5VarH.j(this);
        return ze5VarH;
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
        for (int i2 = 0; i2 < this.M.size(); i2++) {
            z40Var.V(6, (s3) this.M.get(i2));
        }
        if ((this.z & 16) == 16) {
            z40Var.T(7, this.E);
        }
        if ((this.z & 64) == 64) {
            z40Var.T(8, this.H);
        }
        if ((this.z & 1) == 1) {
            z40Var.T(9, this.A);
        }
        for (int i3 = 0; i3 < this.I.size(); i3++) {
            z40Var.V(10, (s3) this.I.get(i3));
        }
        if (this.J.size() > 0) {
            z40Var.c0(90);
            z40Var.c0(this.K);
        }
        for (int i4 = 0; i4 < this.J.size(); i4++) {
            z40Var.U(((Integer) this.J.get(i4)).intValue());
        }
        for (int i5 = 0; i5 < this.R.size(); i5++) {
            z40Var.V(12, (s3) this.R.get(i5));
        }
        for (int i6 = 0; i6 < this.L.size(); i6++) {
            z40Var.V(13, (s3) this.L.get(i6));
        }
        if ((this.z & StringScratchKt.STRING_SCRATCH_MIN_CAPACITY) == 128) {
            z40Var.V(30, this.N);
        }
        for (int i7 = 0; i7 < this.O.size(); i7++) {
            z40Var.T(31, ((Integer) this.O.get(i7)).intValue());
        }
        if ((this.z & CppType.NULLABLE) == 256) {
            z40Var.V(32, this.P);
        }
        for (int i8 = 0; i8 < this.Q.size(); i8++) {
            z40Var.V(33, (s3) this.Q.get(i8));
        }
        for (int i9 = 0; i9 < this.S.size(); i9++) {
            z40Var.V(34, (s3) this.S.get(i9));
        }
        d68Var.J(19000, z40Var);
        z40Var.Y(this.y);
    }

    public final void p() {
        this.A = 6;
        this.B = 6;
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
        this.M = list;
        this.N = yf5.D;
        this.O = list;
        this.P = pe5.B;
        this.Q = list;
        this.R = list;
        this.S = list;
    }

    public af5() {
        this.K = -1;
        this.T = (byte) -1;
        this.U = -1;
        this.y = w80.x;
    }

    public af5(ze5 ze5Var) {
        super(ze5Var);
        this.K = -1;
        this.T = (byte) -1;
        this.U = -1;
        this.y = ze5Var.x;
    }
}
