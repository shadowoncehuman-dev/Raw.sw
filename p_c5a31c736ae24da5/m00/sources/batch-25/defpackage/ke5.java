package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ke5 extends ul2 {
    public static final ke5 i0;
    public static final pg3 j0 = new pg3(8);
    public int A;
    public int B;
    public int C;
    public List D;
    public List E;
    public List F;
    public int G;
    public List H;
    public int I;
    public List J;
    public List K;
    public int L;
    public List M;
    public List N;
    public List O;
    public List P;
    public List Q;
    public List R;
    public int S;
    public int T;
    public sf5 U;
    public int V;
    public List W;
    public int X;
    public List Y;
    public List Z;
    public int a0;
    public List b0;
    public yf5 c0;
    public List d0;
    public fg5 e0;
    public List f0;
    public byte g0;
    public int h0;
    public final w80 y;
    public int z;

    static {
        ke5 ke5Var = new ke5();
        i0 = ke5Var;
        ke5Var.p();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:9:0x0051 */
    /* JADX WARN: Multi-variable type inference failed */
    public ke5(rk0 rk0Var, q02 q02Var) throws Throwable {
        Throwable th;
        int i;
        IOException e;
        l83 e2;
        this.G = -1;
        this.I = -1;
        this.L = -1;
        this.S = -1;
        this.X = -1;
        this.a0 = -1;
        this.g0 = (byte) -1;
        this.h0 = -1;
        p();
        v80 v80VarI = w80.i();
        boolean z = true;
        z40 z40VarB = z40.B(v80VarI, 1);
        boolean z2 = false;
        int i2 = 0;
        while (true) {
            boolean z3 = z;
            try {
                if (z2) {
                    if ((i2 & 32) == 32) {
                        this.F = Collections.unmodifiableList(this.F);
                    }
                    if ((i2 & 8) == 8) {
                        this.D = Collections.unmodifiableList(this.D);
                    }
                    if ((i2 & 16) == 16) {
                        this.E = Collections.unmodifiableList(this.E);
                    }
                    if ((i2 & 64) == 64) {
                        this.H = Collections.unmodifiableList(this.H);
                    }
                    if ((i2 & 512) == 512) {
                        this.M = Collections.unmodifiableList(this.M);
                    }
                    if ((i2 & 1024) == 1024) {
                        this.N = Collections.unmodifiableList(this.N);
                    }
                    if ((i2 & 2048) == 2048) {
                        this.O = Collections.unmodifiableList(this.O);
                    }
                    if ((i2 & 4096) == 4096) {
                        this.P = Collections.unmodifiableList(this.P);
                    }
                    if ((i2 & 8192) == 8192) {
                        this.Q = Collections.unmodifiableList(this.Q);
                    }
                    if ((i2 & 16384) == 16384) {
                        this.R = Collections.unmodifiableList(this.R);
                    }
                    if ((i2 & 128) == 128) {
                        this.J = Collections.unmodifiableList(this.J);
                    }
                    if ((i2 & 256) == 256) {
                        this.K = Collections.unmodifiableList(this.K);
                    }
                    if ((i2 & 262144) == 262144) {
                        this.W = Collections.unmodifiableList(this.W);
                    }
                    if ((i2 & 524288) == 524288) {
                        this.Y = Collections.unmodifiableList(this.Y);
                    }
                    if ((i2 & 1048576) == 1048576) {
                        this.Z = Collections.unmodifiableList(this.Z);
                    }
                    if ((i2 & 2097152) == 2097152) {
                        this.b0 = Collections.unmodifiableList(this.b0);
                    }
                    if ((i2 & 8388608) == 8388608) {
                        this.d0 = Collections.unmodifiableList(this.d0);
                    }
                    if ((i2 & 33554432) == 33554432) {
                        this.f0 = Collections.unmodifiableList(this.f0);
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
                    Cloneable cloneableI = null;
                    try {
                        switch (iN) {
                            case 0:
                                z2 = z3;
                                z = z3;
                                break;
                            case 8:
                                i = 33554432;
                                this.z |= 1;
                                this.A = rk0Var.f();
                                z = z3;
                                break;
                            case 16:
                                i = 33554432;
                                if ((i2 & 32) != 32) {
                                    this.F = new ArrayList();
                                    i2 |= 32;
                                }
                                this.F.add(Integer.valueOf(rk0Var.f()));
                                z = z3;
                                break;
                            case 18:
                                i = 33554432;
                                int iD = rk0Var.d(rk0Var.k());
                                if ((i2 & 32) != 32 && rk0Var.b() > 0) {
                                    this.F = new ArrayList();
                                    i2 |= 32;
                                }
                                while (rk0Var.b() > 0) {
                                    this.F.add(Integer.valueOf(rk0Var.f()));
                                }
                                rk0Var.c(iD);
                                z = z3;
                                break;
                            case 24:
                                i = 33554432;
                                this.z |= 2;
                                this.B = rk0Var.f();
                                z = z3;
                                break;
                            case 32:
                                i = 33554432;
                                this.z |= 4;
                                this.C = rk0Var.f();
                                z = z3;
                                break;
                            case 42:
                                i = 33554432;
                                if ((i2 & 8) != 8) {
                                    this.D = new ArrayList();
                                    i2 |= 8;
                                }
                                this.D.add(rk0Var.g(xf5.K, q02Var));
                                z = z3;
                                break;
                            case 50:
                                i = 33554432;
                                if ((i2 & 16) != 16) {
                                    this.E = new ArrayList();
                                    i2 |= 16;
                                }
                                this.E.add(rk0Var.g(sf5.R, q02Var));
                                z = z3;
                                break;
                            case 56:
                                i = 33554432;
                                if ((i2 & 64) != 64) {
                                    this.H = new ArrayList();
                                    i2 |= 64;
                                }
                                this.H.add(Integer.valueOf(rk0Var.f()));
                                z = z3;
                                break;
                            case 58:
                                i = 33554432;
                                int iD2 = rk0Var.d(rk0Var.k());
                                if ((i2 & 64) != 64 && rk0Var.b() > 0) {
                                    this.H = new ArrayList();
                                    i2 |= 64;
                                }
                                while (rk0Var.b() > 0) {
                                    this.H.add(Integer.valueOf(rk0Var.f()));
                                }
                                rk0Var.c(iD2);
                                z = z3;
                                break;
                            case 66:
                                i = 33554432;
                                if ((i2 & 512) != 512) {
                                    this.M = new ArrayList();
                                    i2 |= 512;
                                }
                                this.M.add(rk0Var.g(ne5.I, q02Var));
                                z = z3;
                                break;
                            case 74:
                                i = 33554432;
                                if ((i2 & 1024) != 1024) {
                                    this.N = new ArrayList();
                                    i2 |= 1024;
                                }
                                this.N.add(rk0Var.g(af5.W, q02Var));
                                z = z3;
                                break;
                            case 82:
                                i = 33554432;
                                if ((i2 & 2048) != 2048) {
                                    this.O = new ArrayList();
                                    i2 |= 2048;
                                }
                                this.O.add(rk0Var.g(if5.a0, q02Var));
                                z = z3;
                                break;
                            case 90:
                                i = 33554432;
                                if ((i2 & 4096) != 4096) {
                                    this.P = new ArrayList();
                                    i2 |= 4096;
                                }
                                this.P.add(rk0Var.g(uf5.N, q02Var));
                                z = z3;
                                break;
                            case 106:
                                i = 33554432;
                                if ((i2 & 8192) != 8192) {
                                    this.Q = new ArrayList();
                                    i2 |= 8192;
                                }
                                this.Q.add(rk0Var.g(ve5.F, q02Var));
                                z = z3;
                                break;
                            case 128:
                                i = 33554432;
                                if ((i2 & 16384) != 16384) {
                                    this.R = new ArrayList();
                                    i2 |= 16384;
                                }
                                this.R.add(Integer.valueOf(rk0Var.f()));
                                z = z3;
                                break;
                            case 130:
                                i = 33554432;
                                int iD3 = rk0Var.d(rk0Var.k());
                                if ((i2 & 16384) != 16384 && rk0Var.b() > 0) {
                                    this.R = new ArrayList();
                                    i2 |= 16384;
                                }
                                while (rk0Var.b() > 0) {
                                    this.R.add(Integer.valueOf(rk0Var.f()));
                                }
                                rk0Var.c(iD3);
                                z = z3;
                                break;
                            case 136:
                                i = 33554432;
                                this.z |= 8;
                                this.T = rk0Var.f();
                                z = z3;
                                break;
                            case 146:
                                i = 33554432;
                                rf5 rf5VarE = (this.z & 16) == 16 ? this.U.e() : null;
                                sf5 sf5Var = (sf5) rk0Var.g(sf5.R, q02Var);
                                this.U = sf5Var;
                                if (rf5VarE != 0) {
                                    rf5VarE.j(sf5Var);
                                    this.U = rf5VarE.g();
                                }
                                this.z |= 16;
                                z = z3;
                                break;
                            case 152:
                                i = 33554432;
                                this.z |= 32;
                                this.V = rk0Var.f();
                                z = z3;
                                break;
                            case 162:
                                i = 33554432;
                                if ((i2 & 128) != 128) {
                                    this.J = new ArrayList();
                                    i2 |= 128;
                                }
                                this.J.add(rk0Var.g(sf5.R, q02Var));
                                z = z3;
                                break;
                            case 168:
                                i = 33554432;
                                if ((i2 & 256) != 256) {
                                    this.K = new ArrayList();
                                    i2 |= 256;
                                }
                                this.K.add(Integer.valueOf(rk0Var.f()));
                                z = z3;
                                break;
                            case 170:
                                i = 33554432;
                                int iD4 = rk0Var.d(rk0Var.k());
                                if ((i2 & 256) != 256 && rk0Var.b() > 0) {
                                    this.K = new ArrayList();
                                    i2 |= 256;
                                }
                                while (rk0Var.b() > 0) {
                                    this.K.add(Integer.valueOf(rk0Var.f()));
                                }
                                rk0Var.c(iD4);
                                z = z3;
                                break;
                            case 176:
                                i = 33554432;
                                if ((i2 & 262144) != 262144) {
                                    this.W = new ArrayList();
                                    i2 |= 262144;
                                }
                                this.W.add(Integer.valueOf(rk0Var.f()));
                                z = z3;
                                break;
                            case 178:
                                i = 33554432;
                                int iD5 = rk0Var.d(rk0Var.k());
                                if ((i2 & 262144) != 262144 && rk0Var.b() > 0) {
                                    this.W = new ArrayList();
                                    i2 |= 262144;
                                }
                                while (rk0Var.b() > 0) {
                                    this.W.add(Integer.valueOf(rk0Var.f()));
                                }
                                rk0Var.c(iD5);
                                z = z3;
                                break;
                            case 186:
                                i = 33554432;
                                if ((i2 & 524288) != 524288) {
                                    this.Y = new ArrayList();
                                    i2 |= 524288;
                                }
                                this.Y.add(rk0Var.g(sf5.R, q02Var));
                                z = z3;
                                break;
                            case 192:
                                i = 33554432;
                                if ((i2 & 1048576) != 1048576) {
                                    this.Z = new ArrayList();
                                    i2 |= 1048576;
                                }
                                this.Z.add(Integer.valueOf(rk0Var.f()));
                                z = z3;
                                break;
                            case 194:
                                i = 33554432;
                                int iD6 = rk0Var.d(rk0Var.k());
                                if ((i2 & 1048576) != 1048576 && rk0Var.b() > 0) {
                                    this.Z = new ArrayList();
                                    i2 |= 1048576;
                                }
                                while (rk0Var.b() > 0) {
                                    this.Z.add(Integer.valueOf(rk0Var.f()));
                                }
                                rk0Var.c(iD6);
                                z = z3;
                                break;
                            case 202:
                                i = 33554432;
                                if ((i2 & 2097152) != 2097152) {
                                    this.b0 = new ArrayList();
                                    i2 |= 2097152;
                                }
                                this.b0.add(rk0Var.g(he5.E, q02Var));
                                z = z3;
                                break;
                            case 242:
                                i = 33554432;
                                if ((this.z & 64) == 64) {
                                    yf5 yf5Var = this.c0;
                                    yf5Var.getClass();
                                    cloneableI = yf5.i(yf5Var);
                                }
                                ge5 ge5Var = cloneableI;
                                yf5 yf5Var2 = (yf5) rk0Var.g(yf5.E, q02Var);
                                this.c0 = yf5Var2;
                                if (ge5Var != 0) {
                                    ge5Var.k(yf5Var2);
                                    this.c0 = ge5Var.g();
                                }
                                this.z |= 64;
                                z = z3;
                                break;
                            case 248:
                                i = 33554432;
                                if ((i2 & 8388608) != 8388608) {
                                    this.d0 = new ArrayList();
                                    i2 |= 8388608;
                                }
                                this.d0.add(Integer.valueOf(rk0Var.f()));
                                z = z3;
                                break;
                            case 250:
                                i = 33554432;
                                int iD7 = rk0Var.d(rk0Var.k());
                                if ((i2 & 8388608) != 8388608 && rk0Var.b() > 0) {
                                    this.d0 = new ArrayList();
                                    i2 |= 8388608;
                                }
                                while (rk0Var.b() > 0) {
                                    this.d0.add(Integer.valueOf(rk0Var.f()));
                                }
                                rk0Var.c(iD7);
                                z = z3;
                                break;
                            case 258:
                                i = 33554432;
                                oe5 oe5VarI = (this.z & 128) == 128 ? this.e0.i() : null;
                                fg5 fg5Var = (fg5) rk0Var.g(fg5.C, q02Var);
                                this.e0 = fg5Var;
                                if (oe5VarI != 0) {
                                    oe5VarI.n(fg5Var);
                                    this.e0 = oe5VarI.j();
                                }
                                this.z |= 128;
                                z = z3;
                                break;
                            case 266:
                                if ((i2 & 33554432) != 33554432) {
                                    this.f0 = new ArrayList();
                                    i2 |= 33554432;
                                }
                                i = 33554432;
                                this.f0.add(rk0Var.g(le5.E, q02Var));
                                z = z3;
                                break;
                            default:
                                if (!n(rk0Var, z40VarB, q02Var, iN)) {
                                    z2 = z3;
                                }
                                z = z3;
                                break;
                        }
                    } catch (l83 e3) {
                        e2 = e3;
                        e2.a(this);
                        throw e2;
                    } catch (IOException e4) {
                        e = e4;
                        l83 l83Var = new l83(e.getMessage());
                        l83Var.a(this);
                        throw l83Var;
                    }
                } catch (l83 e5) {
                    e2 = e5;
                } catch (IOException e6) {
                    e = e6;
                } catch (Throwable th2) {
                    th = th2;
                    i = 33554432;
                    if ((i2 & 32) == 32) {
                        this.F = Collections.unmodifiableList(this.F);
                    }
                    if ((i2 & 8) == 8) {
                        this.D = Collections.unmodifiableList(this.D);
                    }
                    if ((i2 & 16) == 16) {
                        this.E = Collections.unmodifiableList(this.E);
                    }
                    if ((i2 & 64) == 64) {
                        this.H = Collections.unmodifiableList(this.H);
                    }
                    if ((i2 & 512) == 512) {
                        this.M = Collections.unmodifiableList(this.M);
                    }
                    if ((i2 & 1024) == 1024) {
                        this.N = Collections.unmodifiableList(this.N);
                    }
                    if ((i2 & 2048) == 2048) {
                        this.O = Collections.unmodifiableList(this.O);
                    }
                    if ((i2 & 4096) == 4096) {
                        this.P = Collections.unmodifiableList(this.P);
                    }
                    if ((i2 & 8192) == 8192) {
                        this.Q = Collections.unmodifiableList(this.Q);
                    }
                    if ((i2 & 16384) == 16384) {
                        this.R = Collections.unmodifiableList(this.R);
                    }
                    if ((i2 & 128) == 128) {
                        this.J = Collections.unmodifiableList(this.J);
                    }
                    if ((i2 & 256) == 256) {
                        this.K = Collections.unmodifiableList(this.K);
                    }
                    if ((i2 & 262144) == 262144) {
                        this.W = Collections.unmodifiableList(this.W);
                    }
                    if ((i2 & 524288) == 524288) {
                        this.Y = Collections.unmodifiableList(this.Y);
                    }
                    if ((i2 & 1048576) == 1048576) {
                        this.Z = Collections.unmodifiableList(this.Z);
                    }
                    if ((i2 & 2097152) == 2097152) {
                        this.b0 = Collections.unmodifiableList(this.b0);
                    }
                    if ((i2 & 8388608) == 8388608) {
                        this.d0 = Collections.unmodifiableList(this.d0);
                    }
                    if ((i2 & i) == i) {
                        this.f0 = Collections.unmodifiableList(this.f0);
                    }
                    try {
                        z40VarB.z();
                    } catch (IOException unused2) {
                    } finally {
                        this.y = v80VarI.p();
                    }
                    m();
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    public final int a() {
        List list;
        List list2;
        List list3;
        List list4;
        List list5;
        List list6;
        List list7;
        int i = this.h0;
        if (i != -1) {
            return i;
        }
        int iM = (this.z & 1) == 1 ? z40.m(1, this.A) : 0;
        int i2 = 0;
        int iN = 0;
        while (true) {
            int size = this.F.size();
            list = this.F;
            if (i2 >= size) {
                break;
            }
            iN += z40.n(((Integer) list.get(i2)).intValue());
            i2++;
        }
        int iO = iM + iN;
        if (!list.isEmpty()) {
            iO = iO + 1 + z40.n(iN);
        }
        this.G = iN;
        if ((this.z & 2) == 2) {
            iO += z40.m(3, this.B);
        }
        if ((this.z & 4) == 4) {
            iO += z40.m(4, this.C);
        }
        for (int i3 = 0; i3 < this.D.size(); i3++) {
            iO += z40.o(5, (s3) this.D.get(i3));
        }
        for (int i4 = 0; i4 < this.E.size(); i4++) {
            iO += z40.o(6, (s3) this.E.get(i4));
        }
        int i5 = 0;
        int iN2 = 0;
        while (true) {
            int size2 = this.H.size();
            list2 = this.H;
            if (i5 >= size2) {
                break;
            }
            iN2 += z40.n(((Integer) list2.get(i5)).intValue());
            i5++;
        }
        int iO2 = iO + iN2;
        if (!list2.isEmpty()) {
            iO2 = iO2 + 1 + z40.n(iN2);
        }
        this.I = iN2;
        for (int i6 = 0; i6 < this.M.size(); i6++) {
            iO2 += z40.o(8, (s3) this.M.get(i6));
        }
        for (int i7 = 0; i7 < this.N.size(); i7++) {
            iO2 += z40.o(9, (s3) this.N.get(i7));
        }
        for (int i8 = 0; i8 < this.O.size(); i8++) {
            iO2 += z40.o(10, (s3) this.O.get(i8));
        }
        for (int i9 = 0; i9 < this.P.size(); i9++) {
            iO2 += z40.o(11, (s3) this.P.get(i9));
        }
        for (int i10 = 0; i10 < this.Q.size(); i10++) {
            iO2 += z40.o(13, (s3) this.Q.get(i10));
        }
        int i11 = 0;
        int iN3 = 0;
        while (true) {
            int size3 = this.R.size();
            list3 = this.R;
            if (i11 >= size3) {
                break;
            }
            iN3 += z40.n(((Integer) list3.get(i11)).intValue());
            i11++;
        }
        int iO3 = iO2 + iN3;
        if (!list3.isEmpty()) {
            iO3 = iO3 + 2 + z40.n(iN3);
        }
        this.S = iN3;
        if ((this.z & 8) == 8) {
            iO3 += z40.m(17, this.T);
        }
        if ((this.z & 16) == 16) {
            iO3 += z40.o(18, this.U);
        }
        if ((this.z & 32) == 32) {
            iO3 += z40.m(19, this.V);
        }
        for (int i12 = 0; i12 < this.J.size(); i12++) {
            iO3 += z40.o(20, (s3) this.J.get(i12));
        }
        int i13 = 0;
        int iN4 = 0;
        while (true) {
            int size4 = this.K.size();
            list4 = this.K;
            if (i13 >= size4) {
                break;
            }
            iN4 += z40.n(((Integer) list4.get(i13)).intValue());
            i13++;
        }
        int iN5 = iO3 + iN4;
        if (!list4.isEmpty()) {
            iN5 = iN5 + 2 + z40.n(iN4);
        }
        this.L = iN4;
        int i14 = 0;
        int iN6 = 0;
        while (true) {
            int size5 = this.W.size();
            list5 = this.W;
            if (i14 >= size5) {
                break;
            }
            iN6 += z40.n(((Integer) list5.get(i14)).intValue());
            i14++;
        }
        int iO4 = iN5 + iN6;
        if (!list5.isEmpty()) {
            iO4 = iO4 + 2 + z40.n(iN6);
        }
        this.X = iN6;
        for (int i15 = 0; i15 < this.Y.size(); i15++) {
            iO4 += z40.o(23, (s3) this.Y.get(i15));
        }
        int i16 = 0;
        int iN7 = 0;
        while (true) {
            int size6 = this.Z.size();
            list6 = this.Z;
            if (i16 >= size6) {
                break;
            }
            iN7 += z40.n(((Integer) list6.get(i16)).intValue());
            i16++;
        }
        int iO5 = iO4 + iN7;
        if (!list6.isEmpty()) {
            iO5 = iO5 + 2 + z40.n(iN7);
        }
        this.a0 = iN7;
        for (int i17 = 0; i17 < this.b0.size(); i17++) {
            iO5 += z40.o(25, (s3) this.b0.get(i17));
        }
        if ((this.z & 64) == 64) {
            iO5 += z40.o(30, this.c0);
        }
        int i18 = 0;
        int iN8 = 0;
        while (true) {
            int size7 = this.d0.size();
            list7 = this.d0;
            if (i18 >= size7) {
                break;
            }
            iN8 += z40.n(((Integer) list7.get(i18)).intValue());
            i18++;
        }
        int size8 = (list7.size() * 2) + iO5 + iN8;
        if ((this.z & 128) == 128) {
            size8 += z40.o(32, this.e0);
        }
        for (int i19 = 0; i19 < this.f0.size(); i19++) {
            size8 += z40.o(33, (s3) this.f0.get(i19));
        }
        int size9 = this.y.size() + j() + size8;
        this.h0 = size9;
        return size9;
    }

    public final boolean b() {
        byte b = this.g0;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        if ((this.z & 2) != 2) {
            this.g0 = (byte) 0;
            return false;
        }
        for (int i = 0; i < this.D.size(); i++) {
            if (!((xf5) this.D.get(i)).b()) {
                this.g0 = (byte) 0;
                return false;
            }
        }
        for (int i2 = 0; i2 < this.E.size(); i2++) {
            if (!((sf5) this.E.get(i2)).b()) {
                this.g0 = (byte) 0;
                return false;
            }
        }
        for (int i3 = 0; i3 < this.J.size(); i3++) {
            if (!((sf5) this.J.get(i3)).b()) {
                this.g0 = (byte) 0;
                return false;
            }
        }
        for (int i4 = 0; i4 < this.M.size(); i4++) {
            if (!((ne5) this.M.get(i4)).b()) {
                this.g0 = (byte) 0;
                return false;
            }
        }
        for (int i5 = 0; i5 < this.N.size(); i5++) {
            if (!((af5) this.N.get(i5)).b()) {
                this.g0 = (byte) 0;
                return false;
            }
        }
        for (int i6 = 0; i6 < this.O.size(); i6++) {
            if (!((if5) this.O.get(i6)).b()) {
                this.g0 = (byte) 0;
                return false;
            }
        }
        for (int i7 = 0; i7 < this.P.size(); i7++) {
            if (!((uf5) this.P.get(i7)).b()) {
                this.g0 = (byte) 0;
                return false;
            }
        }
        for (int i8 = 0; i8 < this.Q.size(); i8++) {
            if (!((ve5) this.Q.get(i8)).b()) {
                this.g0 = (byte) 0;
                return false;
            }
        }
        if ((this.z & 16) == 16 && !this.U.b()) {
            this.g0 = (byte) 0;
            return false;
        }
        for (int i9 = 0; i9 < this.Y.size(); i9++) {
            if (!((sf5) this.Y.get(i9)).b()) {
                this.g0 = (byte) 0;
                return false;
            }
        }
        for (int i10 = 0; i10 < this.b0.size(); i10++) {
            if (!((he5) this.b0.get(i10)).b()) {
                this.g0 = (byte) 0;
                return false;
            }
        }
        if ((this.z & 64) == 64 && !this.c0.b()) {
            this.g0 = (byte) 0;
            return false;
        }
        for (int i11 = 0; i11 < this.f0.size(); i11++) {
            if (!((le5) this.f0.get(i11)).b()) {
                this.g0 = (byte) 0;
                return false;
            }
        }
        if (i()) {
            this.g0 = (byte) 1;
            return true;
        }
        this.g0 = (byte) 0;
        return false;
    }

    public final s3 c() {
        return i0;
    }

    public final ql2 d() {
        return ie5.h();
    }

    public final ql2 e() {
        ie5 ie5VarH = ie5.h();
        ie5VarH.j(this);
        return ie5VarH;
    }

    public final void f(z40 z40Var) {
        a();
        d68 d68Var = new d68(this);
        if ((this.z & 1) == 1) {
            z40Var.T(1, this.A);
        }
        if (this.F.size() > 0) {
            z40Var.c0(18);
            z40Var.c0(this.G);
        }
        for (int i = 0; i < this.F.size(); i++) {
            z40Var.U(((Integer) this.F.get(i)).intValue());
        }
        if ((this.z & 2) == 2) {
            z40Var.T(3, this.B);
        }
        if ((this.z & 4) == 4) {
            z40Var.T(4, this.C);
        }
        for (int i2 = 0; i2 < this.D.size(); i2++) {
            z40Var.V(5, (s3) this.D.get(i2));
        }
        for (int i3 = 0; i3 < this.E.size(); i3++) {
            z40Var.V(6, (s3) this.E.get(i3));
        }
        if (this.H.size() > 0) {
            z40Var.c0(58);
            z40Var.c0(this.I);
        }
        for (int i4 = 0; i4 < this.H.size(); i4++) {
            z40Var.U(((Integer) this.H.get(i4)).intValue());
        }
        for (int i5 = 0; i5 < this.M.size(); i5++) {
            z40Var.V(8, (s3) this.M.get(i5));
        }
        for (int i6 = 0; i6 < this.N.size(); i6++) {
            z40Var.V(9, (s3) this.N.get(i6));
        }
        for (int i7 = 0; i7 < this.O.size(); i7++) {
            z40Var.V(10, (s3) this.O.get(i7));
        }
        for (int i8 = 0; i8 < this.P.size(); i8++) {
            z40Var.V(11, (s3) this.P.get(i8));
        }
        for (int i9 = 0; i9 < this.Q.size(); i9++) {
            z40Var.V(13, (s3) this.Q.get(i9));
        }
        if (this.R.size() > 0) {
            z40Var.c0(130);
            z40Var.c0(this.S);
        }
        for (int i10 = 0; i10 < this.R.size(); i10++) {
            z40Var.U(((Integer) this.R.get(i10)).intValue());
        }
        if ((this.z & 8) == 8) {
            z40Var.T(17, this.T);
        }
        if ((this.z & 16) == 16) {
            z40Var.V(18, this.U);
        }
        if ((this.z & 32) == 32) {
            z40Var.T(19, this.V);
        }
        for (int i11 = 0; i11 < this.J.size(); i11++) {
            z40Var.V(20, (s3) this.J.get(i11));
        }
        if (this.K.size() > 0) {
            z40Var.c0(170);
            z40Var.c0(this.L);
        }
        for (int i12 = 0; i12 < this.K.size(); i12++) {
            z40Var.U(((Integer) this.K.get(i12)).intValue());
        }
        if (this.W.size() > 0) {
            z40Var.c0(178);
            z40Var.c0(this.X);
        }
        for (int i13 = 0; i13 < this.W.size(); i13++) {
            z40Var.U(((Integer) this.W.get(i13)).intValue());
        }
        for (int i14 = 0; i14 < this.Y.size(); i14++) {
            z40Var.V(23, (s3) this.Y.get(i14));
        }
        if (this.Z.size() > 0) {
            z40Var.c0(194);
            z40Var.c0(this.a0);
        }
        for (int i15 = 0; i15 < this.Z.size(); i15++) {
            z40Var.U(((Integer) this.Z.get(i15)).intValue());
        }
        for (int i16 = 0; i16 < this.b0.size(); i16++) {
            z40Var.V(25, (s3) this.b0.get(i16));
        }
        if ((this.z & 64) == 64) {
            z40Var.V(30, this.c0);
        }
        for (int i17 = 0; i17 < this.d0.size(); i17++) {
            z40Var.T(31, ((Integer) this.d0.get(i17)).intValue());
        }
        if ((this.z & 128) == 128) {
            z40Var.V(32, this.e0);
        }
        for (int i18 = 0; i18 < this.f0.size(); i18++) {
            z40Var.V(33, (s3) this.f0.get(i18));
        }
        d68Var.J(19000, z40Var);
        z40Var.Y(this.y);
    }

    public final void p() {
        this.A = 6;
        this.B = 0;
        this.C = 0;
        List list = Collections.EMPTY_LIST;
        this.D = list;
        this.E = list;
        this.F = list;
        this.H = list;
        this.J = list;
        this.K = list;
        this.M = list;
        this.N = list;
        this.O = list;
        this.P = list;
        this.Q = list;
        this.R = list;
        this.T = 0;
        this.U = sf5.Q;
        this.V = 0;
        this.W = list;
        this.Y = list;
        this.Z = list;
        this.b0 = list;
        this.c0 = yf5.D;
        this.d0 = list;
        this.e0 = fg5.B;
        this.f0 = list;
    }

    public ke5() {
        this.G = -1;
        this.I = -1;
        this.L = -1;
        this.S = -1;
        this.X = -1;
        this.a0 = -1;
        this.g0 = (byte) -1;
        this.h0 = -1;
        this.y = w80.x;
    }

    public ke5(ie5 ie5Var) {
        super(ie5Var);
        this.G = -1;
        this.I = -1;
        this.L = -1;
        this.S = -1;
        this.X = -1;
        this.a0 = -1;
        this.g0 = (byte) -1;
        this.h0 = -1;
        this.y = ((ql2) ie5Var).x;
    }
}
