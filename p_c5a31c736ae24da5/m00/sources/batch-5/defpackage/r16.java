package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class r16 {
    public boolean a;
    public boolean b;
    public int c;
    public int d;
    public Object e;
    public Object f;

    public static void b(py pyVar) {
        int i = pyVar.E;
        if (i == 2) {
            t78.s(i == 2);
            pyVar.E = 1;
            pyVar.v();
        }
    }

    public static boolean h(py pyVar) {
        return pyVar.E != 0;
    }

    public static void l(py pyVar, long j) {
        pyVar.K = true;
        if (pyVar instanceof s97) {
            s97 s97Var = (s97) pyVar;
            t78.s(((py) s97Var).K);
            s97Var.h0 = j;
        }
    }

    public void a(py pyVar, ba1 ba1Var) {
        t78.s(((py) this.e) == pyVar || ((py) this.f) == pyVar);
        if (h(pyVar)) {
            if (pyVar == ba1Var.z) {
                ba1Var.A = null;
                ba1Var.z = null;
                ba1Var.B = true;
            }
            b(pyVar);
            t78.s(pyVar.E == 1);
            pyVar.z.l();
            pyVar.E = 0;
            pyVar.F = null;
            pyVar.G = null;
            pyVar.K = false;
            pyVar.p();
            pyVar.N = null;
        }
    }

    public int c() {
        boolean zH = h((py) this.e);
        py pyVar = (py) this.f;
        return (zH ? 1 : 0) + ((pyVar == null || !h(pyVar)) ? 0 : 1);
    }

    public py d(l64 l64Var) {
        tc6 tc6Var;
        if (l64Var != null && (tc6Var = l64Var.c[this.c]) != null) {
            py pyVar = (py) this.e;
            if (pyVar.F == tc6Var) {
                return pyVar;
            }
            py pyVar2 = (py) this.f;
            if (pyVar2 != null && pyVar2.F == tc6Var) {
                return pyVar2;
            }
        }
        return null;
    }

    public boolean e(l64 l64Var, py pyVar) {
        int i = this.c;
        if (pyVar == null) {
            return true;
        }
        tc6 tc6Var = l64Var.c[i];
        tc6 tc6Var2 = pyVar.F;
        if (tc6Var2 == null) {
            return true;
        }
        if (tc6Var2 == tc6Var) {
            if (tc6Var == null || pyVar.l()) {
                return true;
            }
            l64 l64Var2 = l64Var.m;
            if (l64Var.g.g && l64Var2 != null && l64Var2.e && ((pyVar instanceof s97) || (pyVar instanceof rd4) || pyVar.J >= l64Var2.e())) {
                return true;
            }
        }
        l64 l64Var3 = l64Var.m;
        return l64Var3 != null && l64Var3.c[i] == pyVar.F;
    }

    public boolean f() {
        int i = this.d;
        return i == 2 || i == 4 || i == 3;
    }

    public boolean g() {
        int i = this.d;
        if (i == 0 || i == 2 || i == 4) {
            return h((py) this.e);
        }
        py pyVar = (py) this.f;
        pyVar.getClass();
        return pyVar.E != 0;
    }

    public void i(boolean z) {
        if (z) {
            if (this.a) {
                py pyVar = (py) this.e;
                t78.s(pyVar.E == 0);
                pyVar.z.l();
                pyVar.t();
                this.a = false;
                return;
            }
            return;
        }
        if (this.b) {
            py pyVar2 = (py) this.f;
            pyVar2.getClass();
            t78.s(pyVar2.E == 0);
            pyVar2.z.l();
            pyVar2.t();
            this.b = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int j(py pyVar, l64 l64Var, wd7 wd7Var, ba1 ba1Var) {
        int i;
        py pyVar2 = (py) this.e;
        int i2 = this.c;
        if (pyVar == null || pyVar.E == 0 || (pyVar == pyVar2 && ((i = this.d) == 2 || i == 4))) {
            return 1;
        }
        if (pyVar == ((py) this.f) && this.d == 3) {
            return 1;
        }
        Object[] objArr = pyVar.F != l64Var.c[i2];
        boolean zU = wd7Var.u(i2);
        if (!zU || objArr != false) {
            if (!pyVar.K) {
                jy1 jy1Var = ((jy1[]) wd7Var.A)[i2];
                int length = jy1Var != null ? jy1Var.length() : 0;
                ue2[] ue2VarArr = new ue2[length];
                for (int i3 = 0; i3 < length; i3++) {
                    jy1Var.getClass();
                    ue2VarArr[i3] = jy1Var.h(i3);
                }
                tc6 tc6Var = l64Var.c[i2];
                tc6Var.getClass();
                pyVar.A(ue2VarArr, tc6Var, l64Var.e(), l64Var.p, l64Var.g.a);
                return 3;
            }
            if (!pyVar.m()) {
                return 0;
            }
            a(pyVar, ba1Var);
            if (!zU || f()) {
                i(pyVar == pyVar2);
                return 1;
            }
        }
        return 1;
    }

    public void k() {
        if (!h((py) this.e)) {
            i(true);
        }
        py pyVar = (py) this.f;
        if (pyVar == null || pyVar.E != 0) {
            return;
        }
        i(false);
    }

    public void m() {
        int i;
        py pyVar = (py) this.e;
        int i2 = pyVar.E;
        if (i2 == 1 && this.d != 4) {
            t78.s(i2 == 1);
            pyVar.E = 2;
            pyVar.u();
            return;
        }
        py pyVar2 = (py) this.f;
        if (pyVar2 == null || (i = pyVar2.E) != 1 || this.d == 3) {
            return;
        }
        t78.s(i == 1);
        pyVar2.E = 2;
        pyVar2.u();
    }
}
