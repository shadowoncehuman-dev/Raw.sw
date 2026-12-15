package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class hg5 extends jg5 {
    public final ke5 e;
    public final hg5 f;
    public final uh0 g;
    public final je5 h;
    public final boolean i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hg5(ke5 ke5Var, wi4 wi4Var, ki7 ki7Var, dt6 dt6Var, hg5 hg5Var) {
        super(wi4Var, ki7Var, dt6Var);
        ke5Var.getClass();
        wi4Var.getClass();
        this.e = ke5Var;
        this.f = hg5Var;
        this.g = yh7.n(wi4Var, ke5Var.B);
        je5 je5Var = (je5) ya2.f.c(ke5Var.A);
        this.h = je5Var == null ? je5.y : je5Var;
        this.i = ya2.g.d(ke5Var.A).booleanValue();
        ya2.h.getClass();
    }

    @Override // defpackage.jg5
    public final nf2 c() {
        return this.g.a();
    }
}
