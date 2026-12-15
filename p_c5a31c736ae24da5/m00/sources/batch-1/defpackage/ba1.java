package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ba1 implements f44 {
    public f44 A;
    public boolean B = true;
    public boolean C;
    public final py6 x;
    public final ey1 y;
    public py z;

    public ba1(ey1 ey1Var, j57 j57Var) {
        this.y = ey1Var;
        this.x = new py6(j57Var);
    }

    @Override // defpackage.f44
    public final void a(b55 b55Var) {
        f44 f44Var = this.A;
        if (f44Var != null) {
            f44Var.a(b55Var);
            b55Var = this.A.e();
        }
        this.x.a(b55Var);
    }

    public final void b(py pyVar) throws fx1 {
        f44 f44Var;
        f44 f44VarJ = pyVar.j();
        if (f44VarJ == null || f44VarJ == (f44Var = this.A)) {
            return;
        }
        if (f44Var != null) {
            throw new fx1(2, new IllegalStateException("Multiple renderer media clocks enabled."), 1000);
        }
        this.A = f44VarJ;
        this.z = pyVar;
        ((i44) f44VarJ).a((b55) this.x.B);
    }

    @Override // defpackage.f44
    public final b55 e() {
        f44 f44Var = this.A;
        return f44Var != null ? f44Var.e() : (b55) this.x.B;
    }

    @Override // defpackage.f44
    public final long f() {
        if (this.B) {
            return this.x.f();
        }
        f44 f44Var = this.A;
        f44Var.getClass();
        return f44Var.f();
    }

    @Override // defpackage.f44
    public final boolean g() {
        if (this.B) {
            this.x.getClass();
            return false;
        }
        f44 f44Var = this.A;
        f44Var.getClass();
        return f44Var.g();
    }
}
