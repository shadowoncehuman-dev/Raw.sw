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
public final class ee5 extends xl2 {
    public static final ee5 M;
    public static final pg3 N = new pg3(7);
    public long A;
    public float B;
    public double C;
    public int D;
    public int E;
    public int F;
    public he5 G;
    public List H;
    public int I;
    public int J;
    public byte K;
    public int L;
    public final w80 x;
    public int y;
    public de5 z;

    static {
        ee5 ee5Var = new ee5();
        M = ee5Var;
        ee5Var.i();
    }

    public ee5(rk0 rk0Var, q02 q02Var) {
        ge5 ge5Var;
        this.K = (byte) -1;
        this.L = -1;
        i();
        v80 v80Var = new v80();
        z40 z40VarB = z40.B(v80Var, 1);
        boolean z = false;
        char c = 0;
        while (!z) {
            try {
                try {
                    try {
                        int iN = rk0Var.n();
                        switch (iN) {
                            case BinaryTag.BOOLEAN /* 0 */:
                                break;
                            case 8:
                                int iK = rk0Var.k();
                                de5 de5VarB = de5.b(iK);
                                if (de5VarB == null) {
                                    z40VarB.c0(iN);
                                    z40VarB.c0(iK);
                                } else {
                                    this.y |= 1;
                                    this.z = de5VarB;
                                    continue;
                                }
                                break;
                            case 16:
                                this.y |= 2;
                                long jL = rk0Var.l();
                                this.A = (-(jL & 1)) ^ (jL >>> 1);
                                continue;
                            case 29:
                                this.y |= 4;
                                this.B = Float.intBitsToFloat(rk0Var.i());
                                continue;
                            case 33:
                                this.y |= 8;
                                this.C = Double.longBitsToDouble(rk0Var.j());
                                continue;
                            case 40:
                                this.y |= 16;
                                this.D = rk0Var.k();
                                continue;
                            case 48:
                                this.y |= 32;
                                this.E = rk0Var.k();
                                continue;
                            case 56:
                                this.y |= 64;
                                this.F = rk0Var.k();
                                continue;
                            case 66:
                                if ((this.y & StringScratchKt.STRING_SCRATCH_MIN_CAPACITY) == 128) {
                                    he5 he5Var = this.G;
                                    he5Var.getClass();
                                    ge5Var = new ge5(0);
                                    ge5Var.A = Collections.EMPTY_LIST;
                                    ge5Var.j(he5Var);
                                } else {
                                    ge5Var = null;
                                }
                                he5 he5Var2 = (he5) rk0Var.g(he5.E, q02Var);
                                this.G = he5Var2;
                                if (ge5Var != null) {
                                    ge5Var.j(he5Var2);
                                    this.G = ge5Var.f();
                                }
                                this.y |= StringScratchKt.STRING_SCRATCH_MIN_CAPACITY;
                                continue;
                            case 74:
                                if ((c & 256) != 256) {
                                    this.H = new ArrayList();
                                    c = 256;
                                }
                                this.H.add(rk0Var.g(N, q02Var));
                                continue;
                            case 80:
                                this.y |= CppType.USES_BUFFER;
                                this.J = rk0Var.k();
                                continue;
                            case 88:
                                this.y |= CppType.NULLABLE;
                                this.I = rk0Var.k();
                                continue;
                            default:
                                if (!rk0Var.q(iN, z40VarB)) {
                                    break;
                                }
                                break;
                        }
                        z = true;
                    } catch (l83 e) {
                        e.x = this;
                        throw e;
                    }
                } catch (IOException e2) {
                    l83 l83Var = new l83(e2.getMessage());
                    l83Var.x = this;
                    throw l83Var;
                }
            } catch (Throwable th) {
                if ((c & 256) == 256) {
                    this.H = Collections.unmodifiableList(this.H);
                }
                try {
                    z40VarB.O();
                } catch (IOException unused) {
                } finally {
                    this.x = v80Var.p();
                }
                throw th;
            }
        }
        if ((c & 256) == 256) {
            this.H = Collections.unmodifiableList(this.H);
        }
        try {
            z40VarB.O();
        } catch (IOException unused2) {
        } finally {
            this.x = v80Var.p();
        }
    }

    public static ce5 j(ee5 ee5Var) {
        ce5 ce5VarG = ce5.g();
        ce5VarG.h(ee5Var);
        return ce5VarG;
    }

    @Override // defpackage.s3
    public final int a() {
        int i = this.L;
        if (i != -1) {
            return i;
        }
        int iL = (this.y & 1) == 1 ? z40.l(1, this.z.x) : 0;
        if ((this.y & 2) == 2) {
            long j = this.A;
            iL += z40.r((j >> 63) ^ (j << 1)) + z40.s(2);
        }
        if ((this.y & 4) == 4) {
            iL += z40.s(3) + 4;
        }
        if ((this.y & 8) == 8) {
            iL += z40.s(4) + 8;
        }
        if ((this.y & 16) == 16) {
            iL += z40.m(5, this.D);
        }
        if ((this.y & 32) == 32) {
            iL += z40.m(6, this.E);
        }
        if ((this.y & 64) == 64) {
            iL += z40.m(7, this.F);
        }
        if ((this.y & StringScratchKt.STRING_SCRATCH_MIN_CAPACITY) == 128) {
            iL += z40.o(8, this.G);
        }
        for (int i2 = 0; i2 < this.H.size(); i2++) {
            iL += z40.o(9, (s3) this.H.get(i2));
        }
        if ((this.y & CppType.USES_BUFFER) == 512) {
            iL += z40.m(10, this.J);
        }
        if ((this.y & CppType.NULLABLE) == 256) {
            iL += z40.m(11, this.I);
        }
        int size = this.x.size() + iL;
        this.L = size;
        return size;
    }

    @Override // defpackage.rc4
    public final boolean b() {
        byte b = this.K;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        if ((this.y & StringScratchKt.STRING_SCRATCH_MIN_CAPACITY) == 128 && !this.G.b()) {
            this.K = (byte) 0;
            return false;
        }
        for (int i = 0; i < this.H.size(); i++) {
            if (!((ee5) this.H.get(i)).b()) {
                this.K = (byte) 0;
                return false;
            }
        }
        this.K = (byte) 1;
        return true;
    }

    @Override // defpackage.s3
    public final ql2 d() {
        return ce5.g();
    }

    @Override // defpackage.s3
    public final ql2 e() {
        return j(this);
    }

    @Override // defpackage.s3
    public final void f(z40 z40Var) {
        a();
        if ((this.y & 1) == 1) {
            z40Var.S(1, this.z.x);
        }
        if ((this.y & 2) == 2) {
            long j = this.A;
            z40Var.e0(2, 0);
            z40Var.d0((j >> 63) ^ (j << 1));
        }
        if ((this.y & 4) == 4) {
            float f = this.B;
            z40Var.e0(3, 5);
            z40Var.a0(Float.floatToRawIntBits(f));
        }
        if ((this.y & 8) == 8) {
            double d = this.C;
            z40Var.e0(4, 1);
            z40Var.b0(Double.doubleToRawLongBits(d));
        }
        if ((this.y & 16) == 16) {
            z40Var.T(5, this.D);
        }
        if ((this.y & 32) == 32) {
            z40Var.T(6, this.E);
        }
        if ((this.y & 64) == 64) {
            z40Var.T(7, this.F);
        }
        if ((this.y & StringScratchKt.STRING_SCRATCH_MIN_CAPACITY) == 128) {
            z40Var.V(8, this.G);
        }
        for (int i = 0; i < this.H.size(); i++) {
            z40Var.V(9, (s3) this.H.get(i));
        }
        if ((this.y & CppType.USES_BUFFER) == 512) {
            z40Var.T(10, this.J);
        }
        if ((this.y & CppType.NULLABLE) == 256) {
            z40Var.T(11, this.I);
        }
        z40Var.Y(this.x);
    }

    public final void i() {
        this.z = de5.BYTE;
        this.A = 0L;
        this.B = 0.0f;
        this.C = 0.0d;
        this.D = 0;
        this.E = 0;
        this.F = 0;
        this.G = he5.D;
        this.H = Collections.EMPTY_LIST;
        this.I = 0;
        this.J = 0;
    }

    public ee5() {
        this.K = (byte) -1;
        this.L = -1;
        this.x = w80.x;
    }

    public ee5(ce5 ce5Var) {
        this.K = (byte) -1;
        this.L = -1;
        this.x = ce5Var.x;
    }
}
