package defpackage;

import io.github.expo.kolibri.binary.BinaryTag;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ge5 extends ql2 implements rc4 {
    public List A;
    public int B;
    public final /* synthetic */ int y;
    public int z;

    public /* synthetic */ ge5(int i) {
        this.y = i;
    }

    public static ge5 h() {
        ge5 ge5Var = new ge5(1);
        ge5Var.A = Collections.EMPTY_LIST;
        ge5Var.B = -1;
        return ge5Var;
    }

    @Override // defpackage.ql2
    public final s3 a() {
        switch (this.y) {
            case BinaryTag.BOOLEAN /* 0 */:
                he5 he5VarF = f();
                if (he5VarF.b()) {
                    return he5VarF;
                }
                throw new pl7();
            default:
                yf5 yf5VarG = g();
                if (yf5VarG.b()) {
                    return yf5VarG;
                }
                throw new pl7();
        }
    }

    public final Object clone() {
        switch (this.y) {
            case BinaryTag.BOOLEAN /* 0 */:
                ge5 ge5Var = new ge5(0);
                ge5Var.A = Collections.EMPTY_LIST;
                ge5Var.j(f());
                return ge5Var;
            default:
                ge5 ge5VarH = h();
                ge5VarH.k(g());
                return ge5VarH;
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0020 */
    @Override // defpackage.ql2
    public final ql2 d(rk0 rk0Var, q02 q02Var) throws Throwable {
        Throwable th;
        Throwable th2;
        yf5 yf5Var = null;
        he5 he5Var = null;
        try {
            try {
                switch (this.y) {
                    case BinaryTag.BOOLEAN /* 0 */:
                        try {
                            j((he5) he5.E.b(rk0Var, q02Var));
                            return this;
                        } catch (l83 e) {
                            he5 he5Var2 = (he5) e.x;
                            try {
                                throw e;
                            } catch (Throwable th3) {
                                th2 = th3;
                                he5Var = he5Var2;
                                if (he5Var != null) {
                                    j(he5Var);
                                }
                                throw th2;
                            }
                        }
                    default:
                        try {
                            yf5.E.getClass();
                            k(new yf5(rk0Var, q02Var));
                            return this;
                        } catch (l83 e2) {
                            yf5 yf5Var2 = (yf5) e2.x;
                            try {
                                throw e2;
                            } catch (Throwable th4) {
                                th = th4;
                                yf5Var = yf5Var2;
                                if (yf5Var != null) {
                                    k(yf5Var);
                                }
                                throw th;
                            }
                        }
                }
            } catch (Throwable th5) {
                th2 = th5;
            }
        } catch (Throwable th6) {
            th = th6;
            if (yf5Var != null) {
                k(yf5Var);
            }
            throw th;
        }
    }

    @Override // defpackage.ql2
    public final /* bridge */ /* synthetic */ ql2 e(xl2 xl2Var) {
        switch (this.y) {
            case BinaryTag.BOOLEAN /* 0 */:
                j((he5) xl2Var);
                break;
            default:
                k((yf5) xl2Var);
                break;
        }
        return this;
    }

    public he5 f() {
        he5 he5Var = new he5(this);
        int i = this.z;
        int i2 = (i & 1) != 1 ? 0 : 1;
        he5Var.z = this.B;
        if ((i & 2) == 2) {
            this.A = Collections.unmodifiableList(this.A);
            this.z &= -3;
        }
        he5Var.A = this.A;
        he5Var.y = i2;
        return he5Var;
    }

    public yf5 g() {
        yf5 yf5Var = new yf5(this);
        int i = this.z;
        if ((i & 1) == 1) {
            this.A = Collections.unmodifiableList(this.A);
            this.z &= -2;
        }
        yf5Var.z = this.A;
        int i2 = (i & 2) != 2 ? 0 : 1;
        yf5Var.A = this.B;
        yf5Var.y = i2;
        return yf5Var;
    }

    public void j(he5 he5Var) {
        if (he5Var == he5.D) {
            return;
        }
        if ((he5Var.y & 1) == 1) {
            int i = he5Var.z;
            this.z = 1 | this.z;
            this.B = i;
        }
        if (!he5Var.A.isEmpty()) {
            if (this.A.isEmpty()) {
                this.A = he5Var.A;
                this.z &= -3;
            } else {
                if ((this.z & 2) != 2) {
                    this.A = new ArrayList(this.A);
                    this.z |= 2;
                }
                this.A.addAll(he5Var.A);
            }
        }
        this.x = this.x.b(he5Var.x);
    }

    public void k(yf5 yf5Var) {
        if (yf5Var == yf5.D) {
            return;
        }
        if (!yf5Var.z.isEmpty()) {
            if (this.A.isEmpty()) {
                this.A = yf5Var.z;
                this.z &= -2;
            } else {
                if ((this.z & 1) != 1) {
                    this.A = new ArrayList(this.A);
                    this.z |= 1;
                }
                this.A.addAll(yf5Var.z);
            }
        }
        if ((yf5Var.y & 1) == 1) {
            int i = yf5Var.A;
            this.z |= 2;
            this.B = i;
        }
        this.x = this.x.b(yf5Var.x);
    }
}
