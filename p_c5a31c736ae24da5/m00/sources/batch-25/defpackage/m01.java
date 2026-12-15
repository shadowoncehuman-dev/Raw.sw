package defpackage;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class m01 extends l0 {
    public int A;
    public l0 B;
    public final /* synthetic */ int C = 0;
    public h0 x;
    public e0 y;
    public l0 z;

    public m01(n0 n0Var) {
        int i;
        l0 l0VarB;
        l0 l0VarR = r(n0Var, 0);
        if (l0VarR instanceof h0) {
            this.x = (h0) l0VarR;
            l0VarR = r(n0Var, 1);
            i = 1;
        } else {
            i = 0;
        }
        if (l0VarR instanceof e0) {
            this.y = (e0) l0VarR;
            i++;
            l0VarR = r(n0Var, i);
        }
        if (!(l0VarR instanceof lv)) {
            this.z = l0VarR;
            i++;
            l0VarR = r(n0Var, i);
        }
        if (n0Var.size() != i + 1) {
            p70.s("input sequence too large");
            throw null;
        }
        if (!(l0VarR instanceof lv)) {
            p70.s("No tagged object found in sequence. Structure doesn't seem to be of type External");
            throw null;
        }
        lv lvVar = (lv) l0VarR;
        int i2 = lvVar.z;
        if (i2 < 0 || i2 > 2) {
            p70.s(pa3.g(i2, "invalid encoding value: "));
            throw null;
        }
        this.A = i2;
        e74.c(lvVar);
        if (i2 != 0) {
            if (i2 == 1) {
                l0VarB = (i0) i0.y.K0(lvVar, false);
            } else {
                if (i2 != 2) {
                    p70.s("invalid tag: ".concat(e74.p(lvVar.y, i2)));
                    throw null;
                }
                l0VarB = (v) v.y.K0(lvVar, false);
            }
        } else {
            if (!lvVar.o()) {
                a66.m("object implicit - explicit expected.");
                throw null;
            }
            y yVar = lvVar.A;
            l0VarB = (yVar instanceof l0 ? (l0) yVar : yVar.b()).b();
        }
        this.B = l0VarB;
    }

    public static l0 r(n0 n0Var, int i) {
        if (n0Var.size() > i) {
            return n0Var.s(i).b();
        }
        p70.s("too few objects in input sequence");
        return null;
    }

    public final boolean g(l0 l0Var) {
        m01 m01Var;
        h0 h0Var;
        h0 h0Var2;
        boolean z;
        if (this != l0Var) {
            if (!(l0Var instanceof m01) || ((h0Var = this.x) != (h0Var2 = (m01Var = (m01) l0Var).x) && (h0Var == null || h0Var2 == null || !h0Var.equals(h0Var2)))) {
                return false;
            }
            e0 e0Var = this.y;
            e0 e0Var2 = m01Var.y;
            if (e0Var != e0Var2 && (e0Var == null || e0Var2 == null || !e0Var.equals(e0Var2))) {
                return false;
            }
            l0 l0Var2 = this.z;
            l0 l0Var3 = m01Var.z;
            if ((l0Var2 == l0Var3 || (l0Var2 != null && l0Var3 != null && l0Var2.equals(l0Var3))) && this.A == m01Var.A) {
                l0 l0Var4 = this.B;
                l0 l0Var5 = m01Var.B;
                if (l0Var4 != l0Var5) {
                    if (!l0Var4.g(l0Var5)) {
                        z = false;
                    }
                    if (z) {
                    }
                } else {
                    l0Var4.getClass();
                }
                z = true;
                if (z) {
                }
            }
            return false;
        }
        return true;
    }

    public final void h(no2 no2Var, boolean z) {
        no2Var.m0(40, z);
        o().h(no2Var, false);
    }

    public final int hashCode() {
        h0 h0Var = this.x;
        int iHashCode = h0Var == null ? 0 : h0Var.hashCode();
        e0 e0Var = this.y;
        int iHashCode2 = iHashCode ^ (e0Var == null ? 0 : e0Var.hashCode());
        l0 l0Var = this.z;
        return this.B.hashCode() ^ ((iHashCode2 ^ (l0Var != null ? l0Var.hashCode() : 0)) ^ this.A);
    }

    public final boolean i() {
        return true;
    }

    public final int j(boolean z) {
        return o().j(z);
    }

    public l0 m() {
        switch (this.C) {
            case 0:
                return this;
            default:
                h0 h0Var = this.x;
                e0 e0Var = this.y;
                l0 l0Var = this.z;
                int i = this.A;
                l0 l0Var2 = this.B;
                m01 m01Var = new m01();
                m01Var.x = h0Var;
                m01Var.y = e0Var;
                m01Var.z = l0Var;
                if (i < 0 || i > 2) {
                    p70.s(pa3.g(i, "invalid encoding value: "));
                } else {
                    m01Var.A = i;
                    if (i == 1 ? i0.class.isInstance(l0Var2) : !(i == 2 && !v.class.isInstance(l0Var2))) {
                        m01Var.B = l0Var2;
                        return m01Var;
                    }
                    a66.m("unexpected object: ".concat(l0Var2.getClass().getName()));
                }
                return null;
        }
    }

    public final l0 n() {
        int i = this.C;
        return this;
    }

    public final n0 o() {
        switch (this.C) {
            case 0:
                z zVar = new z(4);
                h0 h0Var = this.x;
                if (h0Var != null) {
                    zVar.d(h0Var);
                }
                e0 e0Var = this.y;
                if (e0Var != null) {
                    zVar.d(e0Var);
                }
                l0 l0Var = this.z;
                if (l0Var != null) {
                    zVar.d(l0Var.m());
                }
                int i = this.A;
                zVar.d(new lv(i == 0, i, this.B, 1));
                w01 w01Var = new w01(zVar, 0);
                w01Var.z = -1;
                return w01Var;
            default:
                z zVar2 = new z(4);
                h0 h0Var2 = this.x;
                if (h0Var2 != null) {
                    zVar2.d(h0Var2);
                }
                e0 e0Var2 = this.y;
                if (e0Var2 != null) {
                    zVar2.d(e0Var2);
                }
                l0 l0Var2 = this.z;
                if (l0Var2 != null) {
                    zVar2.d(l0Var2.n());
                }
                int i2 = this.A;
                zVar2.d(new lv(i2 == 0, i2, this.B, 2));
                w01 w01Var2 = new w01(zVar2, 1);
                w01Var2.z = -1;
                return w01Var2;
        }
    }

    public /* synthetic */ m01() {
    }
}
