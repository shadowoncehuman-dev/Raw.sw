package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ze5 extends tl2 {
    public int A;
    public int B;
    public int C;
    public int D;
    public sf5 E;
    public int F;
    public List G;
    public sf5 H;
    public int I;
    public List J;
    public List K;
    public List L;
    public List M;
    public yf5 N;
    public List O;
    public pe5 P;
    public List Q;
    public List R;
    public List S;

    public static ze5 h() {
        ze5 ze5Var = new ze5();
        ze5Var.B = 6;
        ze5Var.C = 6;
        sf5 sf5Var = sf5.Q;
        ze5Var.E = sf5Var;
        List list = Collections.EMPTY_LIST;
        ze5Var.G = list;
        ze5Var.H = sf5Var;
        ze5Var.J = list;
        ze5Var.K = list;
        ze5Var.L = list;
        ze5Var.M = list;
        ze5Var.N = yf5.D;
        ze5Var.O = list;
        ze5Var.P = pe5.B;
        ze5Var.Q = list;
        ze5Var.R = list;
        ze5Var.S = list;
        return ze5Var;
    }

    public final s3 a() {
        af5 af5VarG = g();
        if (af5VarG.b()) {
            return af5VarG;
        }
        throw new pl7();
    }

    public final Object clone() {
        ze5 ze5VarH = h();
        ze5VarH.j(g());
        return ze5VarH;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001b */
    public final ql2 d(rk0 rk0Var, q02 q02Var) throws Throwable {
        Throwable th;
        af5 af5Var = null;
        try {
            try {
                af5.W.getClass();
                j(new af5(rk0Var, q02Var));
                return this;
            } catch (l83 e) {
                af5 af5Var2 = (af5) e.x;
                try {
                    throw e;
                } catch (Throwable th2) {
                    th = th2;
                    af5Var = af5Var2;
                    if (af5Var != null) {
                        j(af5Var);
                    }
                    throw th;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            if (af5Var != null) {
                j(af5Var);
            }
            throw th;
        }
    }

    public final /* bridge */ /* synthetic */ ql2 e(xl2 xl2Var) {
        j((af5) xl2Var);
        return this;
    }

    public final af5 g() {
        af5 af5Var = new af5(this);
        int i = this.A;
        int i2 = (i & 1) != 1 ? 0 : 1;
        af5Var.A = this.B;
        if ((i & 2) == 2) {
            i2 |= 2;
        }
        af5Var.B = this.C;
        if ((i & 4) == 4) {
            i2 |= 4;
        }
        af5Var.C = this.D;
        if ((i & 8) == 8) {
            i2 |= 8;
        }
        af5Var.D = this.E;
        if ((i & 16) == 16) {
            i2 |= 16;
        }
        af5Var.E = this.F;
        if ((i & 32) == 32) {
            this.G = Collections.unmodifiableList(this.G);
            this.A &= -33;
        }
        af5Var.F = this.G;
        if ((i & 64) == 64) {
            i2 |= 32;
        }
        af5Var.G = this.H;
        if ((i & 128) == 128) {
            i2 |= 64;
        }
        af5Var.H = this.I;
        if ((this.A & 256) == 256) {
            this.J = Collections.unmodifiableList(this.J);
            this.A &= -257;
        }
        af5Var.I = this.J;
        if ((this.A & 512) == 512) {
            this.K = Collections.unmodifiableList(this.K);
            this.A &= -513;
        }
        af5Var.J = this.K;
        if ((this.A & 1024) == 1024) {
            this.L = Collections.unmodifiableList(this.L);
            this.A &= -1025;
        }
        af5Var.L = this.L;
        if ((this.A & 2048) == 2048) {
            this.M = Collections.unmodifiableList(this.M);
            this.A &= -2049;
        }
        af5Var.M = this.M;
        if ((i & 4096) == 4096) {
            i2 |= 128;
        }
        af5Var.N = this.N;
        if ((this.A & 8192) == 8192) {
            this.O = Collections.unmodifiableList(this.O);
            this.A &= -8193;
        }
        af5Var.O = this.O;
        if ((i & 16384) == 16384) {
            i2 |= 256;
        }
        af5Var.P = this.P;
        if ((this.A & 32768) == 32768) {
            this.Q = Collections.unmodifiableList(this.Q);
            this.A &= -32769;
        }
        af5Var.Q = this.Q;
        if ((this.A & 65536) == 65536) {
            this.R = Collections.unmodifiableList(this.R);
            this.A &= -65537;
        }
        af5Var.R = this.R;
        if ((this.A & 131072) == 131072) {
            this.S = Collections.unmodifiableList(this.S);
            this.A &= -131073;
        }
        af5Var.S = this.S;
        af5Var.z = i2;
        return af5Var;
    }

    public final void j(af5 af5Var) {
        pe5 pe5Var;
        yf5 yf5Var;
        sf5 sf5Var;
        sf5 sf5Var2;
        if (af5Var == af5.V) {
            return;
        }
        int i = af5Var.z;
        if ((i & 1) == 1) {
            int i2 = af5Var.A;
            this.A = 1 | this.A;
            this.B = i2;
        }
        if ((i & 2) == 2) {
            int i3 = af5Var.B;
            this.A = 2 | this.A;
            this.C = i3;
        }
        if ((i & 4) == 4) {
            int i4 = af5Var.C;
            this.A = 4 | this.A;
            this.D = i4;
        }
        if ((i & 8) == 8) {
            sf5 sf5Var3 = af5Var.D;
            if ((this.A & 8) != 8 || (sf5Var2 = this.E) == sf5.Q) {
                this.E = sf5Var3;
            } else {
                rf5 rf5VarR = sf5.r(sf5Var2);
                rf5VarR.j(sf5Var3);
                this.E = rf5VarR.g();
            }
            this.A |= 8;
        }
        if ((af5Var.z & 16) == 16) {
            int i5 = af5Var.E;
            this.A = 16 | this.A;
            this.F = i5;
        }
        if (!af5Var.F.isEmpty()) {
            if (this.G.isEmpty()) {
                this.G = af5Var.F;
                this.A &= -33;
            } else {
                if ((this.A & 32) != 32) {
                    this.G = new ArrayList(this.G);
                    this.A |= 32;
                }
                this.G.addAll(af5Var.F);
            }
        }
        if ((af5Var.z & 32) == 32) {
            sf5 sf5Var4 = af5Var.G;
            if ((this.A & 64) != 64 || (sf5Var = this.H) == sf5.Q) {
                this.H = sf5Var4;
            } else {
                rf5 rf5VarR2 = sf5.r(sf5Var);
                rf5VarR2.j(sf5Var4);
                this.H = rf5VarR2.g();
            }
            this.A |= 64;
        }
        if ((af5Var.z & 64) == 64) {
            int i6 = af5Var.H;
            this.A |= 128;
            this.I = i6;
        }
        if (!af5Var.I.isEmpty()) {
            if (this.J.isEmpty()) {
                this.J = af5Var.I;
                this.A &= -257;
            } else {
                if ((this.A & 256) != 256) {
                    this.J = new ArrayList(this.J);
                    this.A |= 256;
                }
                this.J.addAll(af5Var.I);
            }
        }
        if (!af5Var.J.isEmpty()) {
            if (this.K.isEmpty()) {
                this.K = af5Var.J;
                this.A &= -513;
            } else {
                if ((this.A & 512) != 512) {
                    this.K = new ArrayList(this.K);
                    this.A |= 512;
                }
                this.K.addAll(af5Var.J);
            }
        }
        if (!af5Var.L.isEmpty()) {
            if (this.L.isEmpty()) {
                this.L = af5Var.L;
                this.A &= -1025;
            } else {
                if ((this.A & 1024) != 1024) {
                    this.L = new ArrayList(this.L);
                    this.A |= 1024;
                }
                this.L.addAll(af5Var.L);
            }
        }
        if (!af5Var.M.isEmpty()) {
            if (this.M.isEmpty()) {
                this.M = af5Var.M;
                this.A &= -2049;
            } else {
                if ((this.A & 2048) != 2048) {
                    this.M = new ArrayList(this.M);
                    this.A |= 2048;
                }
                this.M.addAll(af5Var.M);
            }
        }
        if ((af5Var.z & 128) == 128) {
            yf5 yf5Var2 = af5Var.N;
            if ((this.A & 4096) != 4096 || (yf5Var = this.N) == yf5.D) {
                this.N = yf5Var2;
            } else {
                ge5 ge5VarI = yf5.i(yf5Var);
                ge5VarI.k(yf5Var2);
                this.N = ge5VarI.g();
            }
            this.A |= 4096;
        }
        if (!af5Var.O.isEmpty()) {
            if (this.O.isEmpty()) {
                this.O = af5Var.O;
                this.A &= -8193;
            } else {
                if ((this.A & 8192) != 8192) {
                    this.O = new ArrayList(this.O);
                    this.A |= 8192;
                }
                this.O.addAll(af5Var.O);
            }
        }
        if ((af5Var.z & 256) == 256) {
            pe5 pe5Var2 = af5Var.P;
            if ((this.A & 16384) != 16384 || (pe5Var = this.P) == pe5.B) {
                this.P = pe5Var2;
            } else {
                oe5 oe5Var = new oe5(0);
                oe5Var.A = Collections.EMPTY_LIST;
                oe5Var.k(pe5Var);
                oe5Var.k(pe5Var2);
                this.P = oe5Var.f();
            }
            this.A |= 16384;
        }
        if (!af5Var.Q.isEmpty()) {
            if (this.Q.isEmpty()) {
                this.Q = af5Var.Q;
                this.A &= -32769;
            } else {
                if ((this.A & 32768) != 32768) {
                    this.Q = new ArrayList(this.Q);
                    this.A |= 32768;
                }
                this.Q.addAll(af5Var.Q);
            }
        }
        if (!af5Var.R.isEmpty()) {
            if (this.R.isEmpty()) {
                this.R = af5Var.R;
                this.A &= -65537;
            } else {
                if ((this.A & 65536) != 65536) {
                    this.R = new ArrayList(this.R);
                    this.A |= 65536;
                }
                this.R.addAll(af5Var.R);
            }
        }
        if (!af5Var.S.isEmpty()) {
            if (this.S.isEmpty()) {
                this.S = af5Var.S;
                this.A &= -131073;
            } else {
                if ((this.A & 131072) != 131072) {
                    this.S = new ArrayList(this.S);
                    this.A |= 131072;
                }
                this.S.addAll(af5Var.S);
            }
        }
        f(af5Var);
        ((ql2) this).x = ((ql2) this).x.b(af5Var.y);
    }
}
