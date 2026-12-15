package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class v43 extends og0 {
    public final q70 G;
    public d68 H;
    public long I;
    public volatile boolean J;

    public v43(w21 w21Var, f31 f31Var, ue2 ue2Var, int i, Object obj, q70 q70Var) {
        super(w21Var, f31Var, 2, ue2Var, i, obj, -9223372036854775807L, -9223372036854775807L);
        this.G = q70Var;
    }

    public final void b() {
        if (this.I == 0) {
            this.G.b(this.H, -9223372036854775807L, -9223372036854775807L);
        }
        try {
            f31 f31VarC = ((og0) this).y.c(this.I);
            h07 h07Var = ((og0) this).F;
            q81 q81Var = new q81(h07Var, f31VarC.f, h07Var.e(f31VarC));
            while (!this.J) {
                try {
                    int iB = this.G.x.b(q81Var, q70.H);
                    boolean z = false;
                    t78.s(iB != 1);
                    if (iB == 0) {
                        z = true;
                    }
                    if (!z) {
                        break;
                    }
                } catch (Throwable th) {
                    this.I = q81Var.A - ((og0) this).y.f;
                    this.G.a();
                    throw th;
                }
            }
            this.I = q81Var.A - ((og0) this).y.f;
            this.G.a();
            q58.y(((og0) this).F);
        } catch (Throwable th2) {
            q58.y(((og0) this).F);
            throw th2;
        }
    }

    public final void c() {
        this.J = true;
    }
}
