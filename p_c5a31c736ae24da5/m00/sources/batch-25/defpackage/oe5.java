package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class oe5 extends ql2 implements rc4 {
    public List A;
    public final /* synthetic */ int y;
    public int z;

    public /* synthetic */ oe5(int i) {
        this.y = i;
    }

    public final s3 a() {
        switch (this.y) {
            case 0:
                pe5 pe5VarF = f();
                if (pe5VarF.b()) {
                    return pe5VarF;
                }
                throw new pl7();
            case 1:
                mf5 mf5VarG = g();
                if (mf5VarG.b()) {
                    return mf5VarG;
                }
                throw new pl7();
            case 2:
                fg5 fg5VarJ = j();
                fg5VarJ.b();
                return fg5VarJ;
            default:
                nf5 nf5VarH = h();
                nf5VarH.b();
                return nf5VarH;
        }
    }

    public final Object clone() {
        switch (this.y) {
            case 0:
                oe5 oe5Var = new oe5(0);
                oe5Var.A = Collections.EMPTY_LIST;
                oe5Var.k(f());
                return oe5Var;
            case 1:
                oe5 oe5Var2 = new oe5(1);
                oe5Var2.A = Collections.EMPTY_LIST;
                oe5Var2.l(g());
                return oe5Var2;
            case 2:
                oe5 oe5Var3 = new oe5(2);
                oe5Var3.A = Collections.EMPTY_LIST;
                oe5Var3.n(j());
                return oe5Var3;
            default:
                oe5 oe5Var4 = new oe5(3);
                oe5Var4.A = cq3.y;
                oe5Var4.m(h());
                return oe5Var4;
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0020 */
    /* JADX WARN: Code duplicated, block: B:54:0x007a */
    public final ql2 d(rk0 rk0Var, q02 q02Var) throws Throwable {
        Throwable th;
        Throwable th2;
        Throwable th3;
        Throwable th4;
        pe5 pe5Var = null;
        mf5 mf5Var = null;
        fg5 fg5Var = null;
        nf5 nf5Var = null;
        try {
            try {
                try {
                    try {
                        switch (this.y) {
                            case 0:
                                try {
                                    pe5.C.getClass();
                                    k(new pe5(rk0Var, q02Var));
                                    return this;
                                } catch (l83 e) {
                                    pe5 pe5Var2 = (pe5) e.x;
                                    try {
                                        throw e;
                                    } catch (Throwable th5) {
                                        th = th5;
                                        pe5Var = pe5Var2;
                                        if (pe5Var != null) {
                                            k(pe5Var);
                                        }
                                        throw th;
                                    }
                                }
                            case 1:
                                try {
                                    mf5.C.getClass();
                                    l(new mf5(rk0Var, q02Var));
                                    return this;
                                } catch (l83 e2) {
                                    mf5 mf5Var2 = (mf5) e2.x;
                                    try {
                                        throw e2;
                                    } catch (Throwable th6) {
                                        th4 = th6;
                                        mf5Var = mf5Var2;
                                        if (mf5Var != null) {
                                            l(mf5Var);
                                        }
                                        throw th4;
                                    }
                                }
                            case 2:
                                try {
                                    fg5.C.getClass();
                                    n(new fg5(rk0Var, q02Var));
                                    return this;
                                } catch (l83 e3) {
                                    fg5 fg5Var2 = (fg5) e3.x;
                                    try {
                                        throw e3;
                                    } catch (Throwable th7) {
                                        th3 = th7;
                                        fg5Var = fg5Var2;
                                        if (fg5Var != null) {
                                            n(fg5Var);
                                        }
                                        throw th3;
                                    }
                                }
                            default:
                                try {
                                    nf5.C.getClass();
                                    m(new nf5(rk0Var));
                                    return this;
                                } catch (l83 e4) {
                                    nf5 nf5Var2 = (nf5) e4.x;
                                    try {
                                        throw e4;
                                    } catch (Throwable th8) {
                                        th2 = th8;
                                        nf5Var = nf5Var2;
                                        if (nf5Var != null) {
                                            m(nf5Var);
                                        }
                                        throw th2;
                                    }
                                }
                        }
                    } catch (Throwable th9) {
                        th4 = th9;
                    }
                } catch (Throwable th10) {
                    th3 = th10;
                }
            } catch (Throwable th11) {
                th2 = th11;
                if (nf5Var != null) {
                    m(nf5Var);
                }
                throw th2;
            }
        } catch (Throwable th12) {
            th = th12;
            if (pe5Var != null) {
                k(pe5Var);
            }
            throw th;
        }
    }

    public final /* bridge */ /* synthetic */ ql2 e(xl2 xl2Var) {
        switch (this.y) {
            case 0:
                k((pe5) xl2Var);
                break;
            case 1:
                l((mf5) xl2Var);
                break;
            case 2:
                n((fg5) xl2Var);
                break;
            default:
                m((nf5) xl2Var);
                break;
        }
        return this;
    }

    public pe5 f() {
        pe5 pe5Var = new pe5(this);
        if ((this.z & 1) == 1) {
            this.A = Collections.unmodifiableList(this.A);
            this.z &= -2;
        }
        pe5Var.y = this.A;
        return pe5Var;
    }

    public mf5 g() {
        mf5 mf5Var = new mf5(this);
        if ((this.z & 1) == 1) {
            this.A = Collections.unmodifiableList(this.A);
            this.z &= -2;
        }
        mf5Var.y = this.A;
        return mf5Var;
    }

    public nf5 h() {
        nf5 nf5Var = new nf5(this);
        if ((this.z & 1) == 1) {
            this.A = ((dq3) this.A).Z();
            this.z &= -2;
        }
        nf5Var.y = (dq3) this.A;
        return nf5Var;
    }

    public fg5 j() {
        fg5 fg5Var = new fg5(this);
        if ((this.z & 1) == 1) {
            this.A = Collections.unmodifiableList(this.A);
            this.z &= -2;
        }
        fg5Var.y = this.A;
        return fg5Var;
    }

    public void k(pe5 pe5Var) {
        if (pe5Var == pe5.B) {
            return;
        }
        if (!pe5Var.y.isEmpty()) {
            if (this.A.isEmpty()) {
                this.A = pe5Var.y;
                this.z &= -2;
            } else {
                if ((this.z & 1) != 1) {
                    this.A = new ArrayList(this.A);
                    this.z |= 1;
                }
                this.A.addAll(pe5Var.y);
            }
        }
        ((ql2) this).x = ((ql2) this).x.b(pe5Var.x);
    }

    public void l(mf5 mf5Var) {
        if (mf5Var == mf5.B) {
            return;
        }
        if (!mf5Var.y.isEmpty()) {
            if (this.A.isEmpty()) {
                this.A = mf5Var.y;
                this.z &= -2;
            } else {
                if ((this.z & 1) != 1) {
                    this.A = new ArrayList(this.A);
                    this.z |= 1;
                }
                this.A.addAll(mf5Var.y);
            }
        }
        ((ql2) this).x = ((ql2) this).x.b(mf5Var.x);
    }

    public void m(nf5 nf5Var) {
        if (nf5Var == nf5.B) {
            return;
        }
        if (!nf5Var.y.isEmpty()) {
            if (((dq3) this.A).isEmpty()) {
                this.A = nf5Var.y;
                this.z &= -2;
            } else {
                if ((this.z & 1) != 1) {
                    this.A = new cq3((dq3) this.A);
                    this.z |= 1;
                }
                ((dq3) this.A).addAll(nf5Var.y);
            }
        }
        ((ql2) this).x = ((ql2) this).x.b(nf5Var.x);
    }

    public void n(fg5 fg5Var) {
        if (fg5Var == fg5.B) {
            return;
        }
        if (!fg5Var.y.isEmpty()) {
            if (this.A.isEmpty()) {
                this.A = fg5Var.y;
                this.z &= -2;
            } else {
                if ((this.z & 1) != 1) {
                    this.A = new ArrayList(this.A);
                    this.z |= 1;
                }
                this.A.addAll(fg5Var.y);
            }
        }
        ((ql2) this).x = ((ql2) this).x.b(fg5Var.x);
    }
}
