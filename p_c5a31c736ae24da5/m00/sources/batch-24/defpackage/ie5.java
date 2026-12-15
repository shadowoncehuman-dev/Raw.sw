package defpackage;

import io.github.expo.kolibri.binary.StringScratchKt;
import io.github.expo.modules.v2.types.CppType;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ie5 extends tl2 {
    public int A;
    public int B;
    public int C;
    public int D;
    public List E;
    public List F;
    public List G;
    public List H;
    public List I;
    public List J;
    public List K;
    public List L;
    public List M;
    public List N;
    public List O;
    public List P;
    public int Q;
    public sf5 R;
    public int S;
    public List T;
    public List U;
    public List V;
    public List W;
    public yf5 X;
    public List Y;
    public fg5 Z;
    public List a0;

    public static ie5 h() {
        ie5 ie5Var = new ie5();
        ie5Var.B = 6;
        List list = Collections.EMPTY_LIST;
        ie5Var.E = list;
        ie5Var.F = list;
        ie5Var.G = list;
        ie5Var.H = list;
        ie5Var.I = list;
        ie5Var.J = list;
        ie5Var.K = list;
        ie5Var.L = list;
        ie5Var.M = list;
        ie5Var.N = list;
        ie5Var.O = list;
        ie5Var.P = list;
        ie5Var.R = sf5.Q;
        ie5Var.T = list;
        ie5Var.U = list;
        ie5Var.V = list;
        ie5Var.W = list;
        ie5Var.X = yf5.D;
        ie5Var.Y = list;
        ie5Var.Z = fg5.B;
        ie5Var.a0 = list;
        return ie5Var;
    }

    @Override // defpackage.ql2
    public final s3 a() {
        ke5 ke5VarG = g();
        if (ke5VarG.b()) {
            return ke5VarG;
        }
        throw new pl7();
    }

    public final Object clone() {
        ie5 ie5VarH = h();
        ie5VarH.j(g());
        return ie5VarH;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001b */
    @Override // defpackage.ql2
    public final ql2 d(rk0 rk0Var, q02 q02Var) throws Throwable {
        Throwable th;
        ke5 ke5Var = null;
        try {
            try {
                ke5.j0.getClass();
                j(new ke5(rk0Var, q02Var));
                return this;
            } catch (l83 e) {
                ke5 ke5Var2 = (ke5) e.x;
                try {
                    throw e;
                } catch (Throwable th2) {
                    th = th2;
                    ke5Var = ke5Var2;
                    if (ke5Var != null) {
                        j(ke5Var);
                    }
                    throw th;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            if (ke5Var != null) {
                j(ke5Var);
            }
            throw th;
        }
    }

    @Override // defpackage.ql2
    public final /* bridge */ /* synthetic */ ql2 e(xl2 xl2Var) {
        j((ke5) xl2Var);
        return this;
    }

    public final ke5 g() {
        ke5 ke5Var = new ke5(this);
        int i = this.A;
        int i2 = (i & 1) != 1 ? 0 : 1;
        ke5Var.A = this.B;
        if ((i & 2) == 2) {
            i2 |= 2;
        }
        ke5Var.B = this.C;
        if ((i & 4) == 4) {
            i2 |= 4;
        }
        ke5Var.C = this.D;
        if ((i & 8) == 8) {
            this.E = Collections.unmodifiableList(this.E);
            this.A &= -9;
        }
        ke5Var.D = this.E;
        if ((this.A & 16) == 16) {
            this.F = Collections.unmodifiableList(this.F);
            this.A &= -17;
        }
        ke5Var.E = this.F;
        if ((this.A & 32) == 32) {
            this.G = Collections.unmodifiableList(this.G);
            this.A &= -33;
        }
        ke5Var.F = this.G;
        if ((this.A & 64) == 64) {
            this.H = Collections.unmodifiableList(this.H);
            this.A &= -65;
        }
        ke5Var.H = this.H;
        if ((this.A & StringScratchKt.STRING_SCRATCH_MIN_CAPACITY) == 128) {
            this.I = Collections.unmodifiableList(this.I);
            this.A &= -129;
        }
        ke5Var.J = this.I;
        if ((this.A & CppType.NULLABLE) == 256) {
            this.J = Collections.unmodifiableList(this.J);
            this.A &= -257;
        }
        ke5Var.K = this.J;
        if ((this.A & CppType.USES_BUFFER) == 512) {
            this.K = Collections.unmodifiableList(this.K);
            this.A &= -513;
        }
        ke5Var.M = this.K;
        if ((this.A & 1024) == 1024) {
            this.L = Collections.unmodifiableList(this.L);
            this.A &= -1025;
        }
        ke5Var.N = this.L;
        if ((this.A & 2048) == 2048) {
            this.M = Collections.unmodifiableList(this.M);
            this.A &= -2049;
        }
        ke5Var.O = this.M;
        if ((this.A & StringScratchKt.MAX_RETAINED_STRING_UNITS) == 4096) {
            this.N = Collections.unmodifiableList(this.N);
            this.A &= -4097;
        }
        ke5Var.P = this.N;
        if ((this.A & 8192) == 8192) {
            this.O = Collections.unmodifiableList(this.O);
            this.A &= -8193;
        }
        ke5Var.Q = this.O;
        if ((this.A & 16384) == 16384) {
            this.P = Collections.unmodifiableList(this.P);
            this.A &= -16385;
        }
        ke5Var.R = this.P;
        if ((i & 32768) == 32768) {
            i2 |= 8;
        }
        ke5Var.T = this.Q;
        if ((i & 65536) == 65536) {
            i2 |= 16;
        }
        ke5Var.U = this.R;
        if ((i & 131072) == 131072) {
            i2 |= 32;
        }
        ke5Var.V = this.S;
        if ((this.A & 262144) == 262144) {
            this.T = Collections.unmodifiableList(this.T);
            this.A &= -262145;
        }
        ke5Var.W = this.T;
        if ((this.A & 524288) == 524288) {
            this.U = Collections.unmodifiableList(this.U);
            this.A &= -524289;
        }
        ke5Var.Y = this.U;
        if ((this.A & 1048576) == 1048576) {
            this.V = Collections.unmodifiableList(this.V);
            this.A &= -1048577;
        }
        ke5Var.Z = this.V;
        if ((this.A & 2097152) == 2097152) {
            this.W = Collections.unmodifiableList(this.W);
            this.A &= -2097153;
        }
        ke5Var.b0 = this.W;
        if ((i & 4194304) == 4194304) {
            i2 |= 64;
        }
        ke5Var.c0 = this.X;
        if ((this.A & 8388608) == 8388608) {
            this.Y = Collections.unmodifiableList(this.Y);
            this.A &= -8388609;
        }
        ke5Var.d0 = this.Y;
        if ((i & 16777216) == 16777216) {
            i2 |= StringScratchKt.STRING_SCRATCH_MIN_CAPACITY;
        }
        ke5Var.e0 = this.Z;
        if ((this.A & 33554432) == 33554432) {
            this.a0 = Collections.unmodifiableList(this.a0);
            this.A &= -33554433;
        }
        ke5Var.f0 = this.a0;
        ke5Var.z = i2;
        return ke5Var;
    }

    public final void j(ke5 ke5Var) {
        fg5 fg5Var;
        yf5 yf5Var;
        sf5 sf5Var;
        if (ke5Var == ke5.i0) {
            return;
        }
        int i = ke5Var.z;
        if ((i & 1) == 1) {
            int i2 = ke5Var.A;
            this.A = 1 | this.A;
            this.B = i2;
        }
        if ((i & 2) == 2) {
            int i3 = ke5Var.B;
            this.A |= 2;
            this.C = i3;
        }
        if ((i & 4) == 4) {
            int i4 = ke5Var.C;
            this.A = 4 | this.A;
            this.D = i4;
        }
        if (!ke5Var.D.isEmpty()) {
            if (this.E.isEmpty()) {
                this.E = ke5Var.D;
                this.A &= -9;
            } else {
                if ((this.A & 8) != 8) {
                    this.E = new ArrayList(this.E);
                    this.A |= 8;
                }
                this.E.addAll(ke5Var.D);
            }
        }
        if (!ke5Var.E.isEmpty()) {
            if (this.F.isEmpty()) {
                this.F = ke5Var.E;
                this.A &= -17;
            } else {
                if ((this.A & 16) != 16) {
                    this.F = new ArrayList(this.F);
                    this.A |= 16;
                }
                this.F.addAll(ke5Var.E);
            }
        }
        if (!ke5Var.F.isEmpty()) {
            if (this.G.isEmpty()) {
                this.G = ke5Var.F;
                this.A &= -33;
            } else {
                if ((this.A & 32) != 32) {
                    this.G = new ArrayList(this.G);
                    this.A |= 32;
                }
                this.G.addAll(ke5Var.F);
            }
        }
        if (!ke5Var.H.isEmpty()) {
            if (this.H.isEmpty()) {
                this.H = ke5Var.H;
                this.A &= -65;
            } else {
                if ((this.A & 64) != 64) {
                    this.H = new ArrayList(this.H);
                    this.A |= 64;
                }
                this.H.addAll(ke5Var.H);
            }
        }
        if (!ke5Var.J.isEmpty()) {
            if (this.I.isEmpty()) {
                this.I = ke5Var.J;
                this.A &= -129;
            } else {
                if ((this.A & StringScratchKt.STRING_SCRATCH_MIN_CAPACITY) != 128) {
                    this.I = new ArrayList(this.I);
                    this.A |= StringScratchKt.STRING_SCRATCH_MIN_CAPACITY;
                }
                this.I.addAll(ke5Var.J);
            }
        }
        if (!ke5Var.K.isEmpty()) {
            if (this.J.isEmpty()) {
                this.J = ke5Var.K;
                this.A &= -257;
            } else {
                if ((this.A & CppType.NULLABLE) != 256) {
                    this.J = new ArrayList(this.J);
                    this.A |= CppType.NULLABLE;
                }
                this.J.addAll(ke5Var.K);
            }
        }
        if (!ke5Var.M.isEmpty()) {
            if (this.K.isEmpty()) {
                this.K = ke5Var.M;
                this.A &= -513;
            } else {
                if ((this.A & CppType.USES_BUFFER) != 512) {
                    this.K = new ArrayList(this.K);
                    this.A |= CppType.USES_BUFFER;
                }
                this.K.addAll(ke5Var.M);
            }
        }
        if (!ke5Var.N.isEmpty()) {
            if (this.L.isEmpty()) {
                this.L = ke5Var.N;
                this.A &= -1025;
            } else {
                if ((this.A & 1024) != 1024) {
                    this.L = new ArrayList(this.L);
                    this.A |= 1024;
                }
                this.L.addAll(ke5Var.N);
            }
        }
        if (!ke5Var.O.isEmpty()) {
            if (this.M.isEmpty()) {
                this.M = ke5Var.O;
                this.A &= -2049;
            } else {
                if ((this.A & 2048) != 2048) {
                    this.M = new ArrayList(this.M);
                    this.A |= 2048;
                }
                this.M.addAll(ke5Var.O);
            }
        }
        if (!ke5Var.P.isEmpty()) {
            if (this.N.isEmpty()) {
                this.N = ke5Var.P;
                this.A &= -4097;
            } else {
                if ((this.A & StringScratchKt.MAX_RETAINED_STRING_UNITS) != 4096) {
                    this.N = new ArrayList(this.N);
                    this.A |= StringScratchKt.MAX_RETAINED_STRING_UNITS;
                }
                this.N.addAll(ke5Var.P);
            }
        }
        if (!ke5Var.Q.isEmpty()) {
            if (this.O.isEmpty()) {
                this.O = ke5Var.Q;
                this.A &= -8193;
            } else {
                if ((this.A & 8192) != 8192) {
                    this.O = new ArrayList(this.O);
                    this.A |= 8192;
                }
                this.O.addAll(ke5Var.Q);
            }
        }
        if (!ke5Var.R.isEmpty()) {
            if (this.P.isEmpty()) {
                this.P = ke5Var.R;
                this.A &= -16385;
            } else {
                if ((this.A & 16384) != 16384) {
                    this.P = new ArrayList(this.P);
                    this.A |= 16384;
                }
                this.P.addAll(ke5Var.R);
            }
        }
        int i5 = ke5Var.z;
        if ((i5 & 8) == 8) {
            int i6 = ke5Var.T;
            this.A |= 32768;
            this.Q = i6;
        }
        if ((i5 & 16) == 16) {
            sf5 sf5Var2 = ke5Var.U;
            if ((this.A & 65536) != 65536 || (sf5Var = this.R) == sf5.Q) {
                this.R = sf5Var2;
            } else {
                rf5 rf5VarR = sf5.r(sf5Var);
                rf5VarR.j(sf5Var2);
                this.R = rf5VarR.g();
            }
            this.A |= 65536;
        }
        if ((ke5Var.z & 32) == 32) {
            int i7 = ke5Var.V;
            this.A |= 131072;
            this.S = i7;
        }
        if (!ke5Var.W.isEmpty()) {
            if (this.T.isEmpty()) {
                this.T = ke5Var.W;
                this.A &= -262145;
            } else {
                if ((this.A & 262144) != 262144) {
                    this.T = new ArrayList(this.T);
                    this.A |= 262144;
                }
                this.T.addAll(ke5Var.W);
            }
        }
        if (!ke5Var.Y.isEmpty()) {
            if (this.U.isEmpty()) {
                this.U = ke5Var.Y;
                this.A &= -524289;
            } else {
                if ((this.A & 524288) != 524288) {
                    this.U = new ArrayList(this.U);
                    this.A |= 524288;
                }
                this.U.addAll(ke5Var.Y);
            }
        }
        if (!ke5Var.Z.isEmpty()) {
            if (this.V.isEmpty()) {
                this.V = ke5Var.Z;
                this.A &= -1048577;
            } else {
                if ((this.A & 1048576) != 1048576) {
                    this.V = new ArrayList(this.V);
                    this.A |= 1048576;
                }
                this.V.addAll(ke5Var.Z);
            }
        }
        if (!ke5Var.b0.isEmpty()) {
            if (this.W.isEmpty()) {
                this.W = ke5Var.b0;
                this.A &= -2097153;
            } else {
                if ((this.A & 2097152) != 2097152) {
                    this.W = new ArrayList(this.W);
                    this.A |= 2097152;
                }
                this.W.addAll(ke5Var.b0);
            }
        }
        if ((ke5Var.z & 64) == 64) {
            yf5 yf5Var2 = ke5Var.c0;
            if ((this.A & 4194304) != 4194304 || (yf5Var = this.X) == yf5.D) {
                this.X = yf5Var2;
            } else {
                ge5 ge5VarI = yf5.i(yf5Var);
                ge5VarI.k(yf5Var2);
                this.X = ge5VarI.g();
            }
            this.A |= 4194304;
        }
        if (!ke5Var.d0.isEmpty()) {
            if (this.Y.isEmpty()) {
                this.Y = ke5Var.d0;
                this.A &= -8388609;
            } else {
                if ((this.A & 8388608) != 8388608) {
                    this.Y = new ArrayList(this.Y);
                    this.A |= 8388608;
                }
                this.Y.addAll(ke5Var.d0);
            }
        }
        if ((ke5Var.z & StringScratchKt.STRING_SCRATCH_MIN_CAPACITY) == 128) {
            fg5 fg5Var2 = ke5Var.e0;
            if ((this.A & 16777216) != 16777216 || (fg5Var = this.Z) == fg5.B) {
                this.Z = fg5Var2;
            } else {
                oe5 oe5Var = new oe5(2);
                oe5Var.A = Collections.EMPTY_LIST;
                oe5Var.n(fg5Var);
                oe5Var.n(fg5Var2);
                this.Z = oe5Var.j();
            }
            this.A |= 16777216;
        }
        if (!ke5Var.f0.isEmpty()) {
            if (this.a0.isEmpty()) {
                this.a0 = ke5Var.f0;
                this.A &= -33554433;
            } else {
                if ((this.A & 33554432) != 33554432) {
                    this.a0 = new ArrayList(this.a0);
                    this.A |= 33554432;
                }
                this.a0.addAll(ke5Var.f0);
            }
        }
        f(ke5Var);
        this.x = this.x.b(ke5Var.y);
    }
}
