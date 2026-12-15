package defpackage;

import io.github.expo.kolibri.binary.StringScratchKt;
import io.github.expo.modules.v2.types.CppType;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class hf5 extends tl2 {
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

    public static hf5 h() {
        hf5 hf5Var = new hf5();
        hf5Var.B = 518;
        hf5Var.C = 2054;
        sf5 sf5Var = sf5.Q;
        hf5Var.E = sf5Var;
        List list = Collections.EMPTY_LIST;
        hf5Var.G = list;
        hf5Var.H = sf5Var;
        hf5Var.J = list;
        hf5Var.K = list;
        hf5Var.L = list;
        hf5Var.M = ag5.K;
        hf5Var.P = list;
        hf5Var.Q = list;
        hf5Var.R = list;
        hf5Var.S = list;
        hf5Var.T = list;
        hf5Var.U = list;
        hf5Var.V = list;
        hf5Var.W = list;
        return hf5Var;
    }

    @Override // defpackage.ql2
    public final s3 a() {
        if5 if5VarG = g();
        if (if5VarG.b()) {
            return if5VarG;
        }
        throw new pl7();
    }

    public final Object clone() {
        hf5 hf5VarH = h();
        hf5VarH.j(g());
        return hf5VarH;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001b */
    @Override // defpackage.ql2
    public final ql2 d(rk0 rk0Var, q02 q02Var) throws Throwable {
        Throwable th;
        if5 if5Var = null;
        try {
            try {
                if5.a0.getClass();
                j(new if5(rk0Var, q02Var));
                return this;
            } catch (l83 e) {
                if5 if5Var2 = (if5) e.x;
                try {
                    throw e;
                } catch (Throwable th2) {
                    th = th2;
                    if5Var = if5Var2;
                    if (if5Var != null) {
                        j(if5Var);
                    }
                    throw th;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            if (if5Var != null) {
                j(if5Var);
            }
            throw th;
        }
    }

    @Override // defpackage.ql2
    public final /* bridge */ /* synthetic */ ql2 e(xl2 xl2Var) {
        j((if5) xl2Var);
        return this;
    }

    public final if5 g() {
        if5 if5Var = new if5(this);
        int i = this.A;
        int i2 = (i & 1) != 1 ? 0 : 1;
        if5Var.A = this.B;
        if ((i & 2) == 2) {
            i2 |= 2;
        }
        if5Var.B = this.C;
        if ((i & 4) == 4) {
            i2 |= 4;
        }
        if5Var.C = this.D;
        if ((i & 8) == 8) {
            i2 |= 8;
        }
        if5Var.D = this.E;
        if ((i & 16) == 16) {
            i2 |= 16;
        }
        if5Var.E = this.F;
        if ((i & 32) == 32) {
            this.G = Collections.unmodifiableList(this.G);
            this.A &= -33;
        }
        if5Var.F = this.G;
        if ((i & 64) == 64) {
            i2 |= 32;
        }
        if5Var.G = this.H;
        if ((i & StringScratchKt.STRING_SCRATCH_MIN_CAPACITY) == 128) {
            i2 |= 64;
        }
        if5Var.H = this.I;
        if ((this.A & CppType.NULLABLE) == 256) {
            this.J = Collections.unmodifiableList(this.J);
            this.A &= -257;
        }
        if5Var.I = this.J;
        if ((this.A & CppType.USES_BUFFER) == 512) {
            this.K = Collections.unmodifiableList(this.K);
            this.A &= -513;
        }
        if5Var.J = this.K;
        if ((this.A & 1024) == 1024) {
            this.L = Collections.unmodifiableList(this.L);
            this.A &= -1025;
        }
        if5Var.L = this.L;
        if ((i & 2048) == 2048) {
            i2 |= StringScratchKt.STRING_SCRATCH_MIN_CAPACITY;
        }
        if5Var.M = this.M;
        if ((i & StringScratchKt.MAX_RETAINED_STRING_UNITS) == 4096) {
            i2 |= CppType.NULLABLE;
        }
        if5Var.N = this.N;
        if ((i & 8192) == 8192) {
            i2 |= CppType.USES_BUFFER;
        }
        if5Var.O = this.O;
        if ((this.A & 16384) == 16384) {
            this.P = Collections.unmodifiableList(this.P);
            this.A &= -16385;
        }
        if5Var.P = this.P;
        if ((this.A & 32768) == 32768) {
            this.Q = Collections.unmodifiableList(this.Q);
            this.A &= -32769;
        }
        if5Var.Q = this.Q;
        if ((this.A & 65536) == 65536) {
            this.R = Collections.unmodifiableList(this.R);
            this.A &= -65537;
        }
        if5Var.R = this.R;
        if ((this.A & 131072) == 131072) {
            this.S = Collections.unmodifiableList(this.S);
            this.A &= -131073;
        }
        if5Var.S = this.S;
        if ((this.A & 262144) == 262144) {
            this.T = Collections.unmodifiableList(this.T);
            this.A &= -262145;
        }
        if5Var.T = this.T;
        if ((this.A & 524288) == 524288) {
            this.U = Collections.unmodifiableList(this.U);
            this.A &= -524289;
        }
        if5Var.U = this.U;
        if ((this.A & 1048576) == 1048576) {
            this.V = Collections.unmodifiableList(this.V);
            this.A &= -1048577;
        }
        if5Var.V = this.V;
        if ((this.A & 2097152) == 2097152) {
            this.W = Collections.unmodifiableList(this.W);
            this.A &= -2097153;
        }
        if5Var.W = this.W;
        if5Var.z = i2;
        return if5Var;
    }

    public final void j(if5 if5Var) {
        ag5 ag5Var;
        sf5 sf5Var;
        sf5 sf5Var2;
        if (if5Var == if5.Z) {
            return;
        }
        int i = if5Var.z;
        if ((i & 1) == 1) {
            int i2 = if5Var.A;
            this.A = 1 | this.A;
            this.B = i2;
        }
        if ((i & 2) == 2) {
            int i3 = if5Var.B;
            this.A = 2 | this.A;
            this.C = i3;
        }
        if ((i & 4) == 4) {
            int i4 = if5Var.C;
            this.A = 4 | this.A;
            this.D = i4;
        }
        if ((i & 8) == 8) {
            sf5 sf5Var3 = if5Var.D;
            if ((this.A & 8) != 8 || (sf5Var2 = this.E) == sf5.Q) {
                this.E = sf5Var3;
            } else {
                rf5 rf5VarR = sf5.r(sf5Var2);
                rf5VarR.j(sf5Var3);
                this.E = rf5VarR.g();
            }
            this.A |= 8;
        }
        if ((if5Var.z & 16) == 16) {
            int i5 = if5Var.E;
            this.A = 16 | this.A;
            this.F = i5;
        }
        if (!if5Var.F.isEmpty()) {
            if (this.G.isEmpty()) {
                this.G = if5Var.F;
                this.A &= -33;
            } else {
                if ((this.A & 32) != 32) {
                    this.G = new ArrayList(this.G);
                    this.A |= 32;
                }
                this.G.addAll(if5Var.F);
            }
        }
        if ((if5Var.z & 32) == 32) {
            sf5 sf5Var4 = if5Var.G;
            if ((this.A & 64) != 64 || (sf5Var = this.H) == sf5.Q) {
                this.H = sf5Var4;
            } else {
                rf5 rf5VarR2 = sf5.r(sf5Var);
                rf5VarR2.j(sf5Var4);
                this.H = rf5VarR2.g();
            }
            this.A |= 64;
        }
        if ((if5Var.z & 64) == 64) {
            int i6 = if5Var.H;
            this.A |= StringScratchKt.STRING_SCRATCH_MIN_CAPACITY;
            this.I = i6;
        }
        if (!if5Var.I.isEmpty()) {
            if (this.J.isEmpty()) {
                this.J = if5Var.I;
                this.A &= -257;
            } else {
                if ((this.A & CppType.NULLABLE) != 256) {
                    this.J = new ArrayList(this.J);
                    this.A |= CppType.NULLABLE;
                }
                this.J.addAll(if5Var.I);
            }
        }
        if (!if5Var.J.isEmpty()) {
            if (this.K.isEmpty()) {
                this.K = if5Var.J;
                this.A &= -513;
            } else {
                if ((this.A & CppType.USES_BUFFER) != 512) {
                    this.K = new ArrayList(this.K);
                    this.A |= CppType.USES_BUFFER;
                }
                this.K.addAll(if5Var.J);
            }
        }
        if (!if5Var.L.isEmpty()) {
            if (this.L.isEmpty()) {
                this.L = if5Var.L;
                this.A &= -1025;
            } else {
                if ((this.A & 1024) != 1024) {
                    this.L = new ArrayList(this.L);
                    this.A |= 1024;
                }
                this.L.addAll(if5Var.L);
            }
        }
        if ((if5Var.z & StringScratchKt.STRING_SCRATCH_MIN_CAPACITY) == 128) {
            ag5 ag5Var2 = if5Var.M;
            if ((this.A & 2048) != 2048 || (ag5Var = this.M) == ag5.K) {
                this.M = ag5Var2;
            } else {
                zf5 zf5VarH = zf5.h();
                zf5VarH.j(ag5Var);
                zf5VarH.j(ag5Var2);
                this.M = zf5VarH.g();
            }
            this.A |= 2048;
        }
        int i7 = if5Var.z;
        if ((i7 & CppType.NULLABLE) == 256) {
            int i8 = if5Var.N;
            this.A |= StringScratchKt.MAX_RETAINED_STRING_UNITS;
            this.N = i8;
        }
        if ((i7 & CppType.USES_BUFFER) == 512) {
            int i9 = if5Var.O;
            this.A |= 8192;
            this.O = i9;
        }
        if (!if5Var.P.isEmpty()) {
            if (this.P.isEmpty()) {
                this.P = if5Var.P;
                this.A &= -16385;
            } else {
                if ((this.A & 16384) != 16384) {
                    this.P = new ArrayList(this.P);
                    this.A |= 16384;
                }
                this.P.addAll(if5Var.P);
            }
        }
        if (!if5Var.Q.isEmpty()) {
            if (this.Q.isEmpty()) {
                this.Q = if5Var.Q;
                this.A &= -32769;
            } else {
                if ((this.A & 32768) != 32768) {
                    this.Q = new ArrayList(this.Q);
                    this.A |= 32768;
                }
                this.Q.addAll(if5Var.Q);
            }
        }
        if (!if5Var.R.isEmpty()) {
            if (this.R.isEmpty()) {
                this.R = if5Var.R;
                this.A &= -65537;
            } else {
                if ((this.A & 65536) != 65536) {
                    this.R = new ArrayList(this.R);
                    this.A |= 65536;
                }
                this.R.addAll(if5Var.R);
            }
        }
        if (!if5Var.S.isEmpty()) {
            if (this.S.isEmpty()) {
                this.S = if5Var.S;
                this.A &= -131073;
            } else {
                if ((this.A & 131072) != 131072) {
                    this.S = new ArrayList(this.S);
                    this.A |= 131072;
                }
                this.S.addAll(if5Var.S);
            }
        }
        if (!if5Var.T.isEmpty()) {
            if (this.T.isEmpty()) {
                this.T = if5Var.T;
                this.A &= -262145;
            } else {
                if ((this.A & 262144) != 262144) {
                    this.T = new ArrayList(this.T);
                    this.A |= 262144;
                }
                this.T.addAll(if5Var.T);
            }
        }
        if (!if5Var.U.isEmpty()) {
            if (this.U.isEmpty()) {
                this.U = if5Var.U;
                this.A &= -524289;
            } else {
                if ((this.A & 524288) != 524288) {
                    this.U = new ArrayList(this.U);
                    this.A |= 524288;
                }
                this.U.addAll(if5Var.U);
            }
        }
        if (!if5Var.V.isEmpty()) {
            if (this.V.isEmpty()) {
                this.V = if5Var.V;
                this.A &= -1048577;
            } else {
                if ((this.A & 1048576) != 1048576) {
                    this.V = new ArrayList(this.V);
                    this.A |= 1048576;
                }
                this.V.addAll(if5Var.V);
            }
        }
        if (!if5Var.W.isEmpty()) {
            if (this.W.isEmpty()) {
                this.W = if5Var.W;
                this.A &= -2097153;
            } else {
                if ((this.A & 2097152) != 2097152) {
                    this.W = new ArrayList(this.W);
                    this.A |= 2097152;
                }
                this.W.addAll(if5Var.W);
            }
        }
        f(if5Var);
        this.x = this.x.b(if5Var.y);
    }
}
