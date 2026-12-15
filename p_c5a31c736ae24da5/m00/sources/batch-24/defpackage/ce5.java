package defpackage;

import io.github.expo.kolibri.binary.StringScratchKt;
import io.github.expo.modules.v2.types.CppType;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ce5 extends ql2 implements rc4 {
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
    public int y;
    public de5 z;

    public static ce5 g() {
        ce5 ce5Var = new ce5();
        ce5Var.z = de5.BYTE;
        ce5Var.G = he5.D;
        ce5Var.H = Collections.EMPTY_LIST;
        return ce5Var;
    }

    @Override // defpackage.ql2
    public final s3 a() {
        ee5 ee5VarF = f();
        if (ee5VarF.b()) {
            return ee5VarF;
        }
        throw new pl7();
    }

    public final Object clone() {
        ce5 ce5VarG = g();
        ce5VarG.h(f());
        return ce5VarG;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001b */
    @Override // defpackage.ql2
    public final ql2 d(rk0 rk0Var, q02 q02Var) throws Throwable {
        Throwable th;
        ee5 ee5Var = null;
        try {
            try {
                ee5.N.getClass();
                h(new ee5(rk0Var, q02Var));
                return this;
            } catch (l83 e) {
                ee5 ee5Var2 = (ee5) e.x;
                try {
                    throw e;
                } catch (Throwable th2) {
                    th = th2;
                    ee5Var = ee5Var2;
                    if (ee5Var != null) {
                        h(ee5Var);
                    }
                    throw th;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            if (ee5Var != null) {
                h(ee5Var);
            }
            throw th;
        }
    }

    @Override // defpackage.ql2
    public final /* bridge */ /* synthetic */ ql2 e(xl2 xl2Var) {
        h((ee5) xl2Var);
        return this;
    }

    public final ee5 f() {
        ee5 ee5Var = new ee5(this);
        int i = this.y;
        int i2 = (i & 1) != 1 ? 0 : 1;
        ee5Var.z = this.z;
        if ((i & 2) == 2) {
            i2 |= 2;
        }
        ee5Var.A = this.A;
        if ((i & 4) == 4) {
            i2 |= 4;
        }
        ee5Var.B = this.B;
        if ((i & 8) == 8) {
            i2 |= 8;
        }
        ee5Var.C = this.C;
        if ((i & 16) == 16) {
            i2 |= 16;
        }
        ee5Var.D = this.D;
        if ((i & 32) == 32) {
            i2 |= 32;
        }
        ee5Var.E = this.E;
        if ((i & 64) == 64) {
            i2 |= 64;
        }
        ee5Var.F = this.F;
        if ((i & StringScratchKt.STRING_SCRATCH_MIN_CAPACITY) == 128) {
            i2 |= StringScratchKt.STRING_SCRATCH_MIN_CAPACITY;
        }
        ee5Var.G = this.G;
        if ((i & CppType.NULLABLE) == 256) {
            this.H = Collections.unmodifiableList(this.H);
            this.y &= -257;
        }
        ee5Var.H = this.H;
        if ((i & CppType.USES_BUFFER) == 512) {
            i2 |= CppType.NULLABLE;
        }
        ee5Var.I = this.I;
        if ((i & 1024) == 1024) {
            i2 |= CppType.USES_BUFFER;
        }
        ee5Var.J = this.J;
        ee5Var.y = i2;
        return ee5Var;
    }

    public final void h(ee5 ee5Var) {
        he5 he5Var;
        if (ee5Var == ee5.M) {
            return;
        }
        if ((ee5Var.y & 1) == 1) {
            de5 de5Var = ee5Var.z;
            de5Var.getClass();
            this.y = 1 | this.y;
            this.z = de5Var;
        }
        int i = ee5Var.y;
        if ((i & 2) == 2) {
            long j = ee5Var.A;
            this.y |= 2;
            this.A = j;
        }
        if ((i & 4) == 4) {
            float f = ee5Var.B;
            this.y = 4 | this.y;
            this.B = f;
        }
        if ((i & 8) == 8) {
            double d = ee5Var.C;
            this.y |= 8;
            this.C = d;
        }
        if ((i & 16) == 16) {
            int i2 = ee5Var.D;
            this.y = 16 | this.y;
            this.D = i2;
        }
        if ((i & 32) == 32) {
            int i3 = ee5Var.E;
            this.y = 32 | this.y;
            this.E = i3;
        }
        if ((i & 64) == 64) {
            int i4 = ee5Var.F;
            this.y = 64 | this.y;
            this.F = i4;
        }
        if ((i & StringScratchKt.STRING_SCRATCH_MIN_CAPACITY) == 128) {
            he5 he5Var2 = ee5Var.G;
            if ((this.y & StringScratchKt.STRING_SCRATCH_MIN_CAPACITY) != 128 || (he5Var = this.G) == he5.D) {
                this.G = he5Var2;
            } else {
                ge5 ge5Var = new ge5(0);
                ge5Var.A = Collections.EMPTY_LIST;
                ge5Var.j(he5Var);
                ge5Var.j(he5Var2);
                this.G = ge5Var.f();
            }
            this.y |= StringScratchKt.STRING_SCRATCH_MIN_CAPACITY;
        }
        if (!ee5Var.H.isEmpty()) {
            if (this.H.isEmpty()) {
                this.H = ee5Var.H;
                this.y &= -257;
            } else {
                if ((this.y & CppType.NULLABLE) != 256) {
                    this.H = new ArrayList(this.H);
                    this.y |= CppType.NULLABLE;
                }
                this.H.addAll(ee5Var.H);
            }
        }
        int i5 = ee5Var.y;
        if ((i5 & CppType.NULLABLE) == 256) {
            int i6 = ee5Var.I;
            this.y |= CppType.USES_BUFFER;
            this.I = i6;
        }
        if ((i5 & CppType.USES_BUFFER) == 512) {
            int i7 = ee5Var.J;
            this.y |= 1024;
            this.J = i7;
        }
        this.x = this.x.b(ee5Var.x);
    }
}
