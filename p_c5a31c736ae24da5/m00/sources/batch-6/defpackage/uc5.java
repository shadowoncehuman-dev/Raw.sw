package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class uc5 implements y84 {
    public final t21 a;
    public final k84 b;
    public final t58 c;
    public wo4 d;
    public final int e;

    public uc5(t21 t21Var, r81 r81Var) {
        k84 k84Var = new k84(7, r81Var);
        t58 t58Var = new t58();
        wo4 wo4Var = new wo4(20);
        this.a = t21Var;
        this.b = k84Var;
        this.c = t58Var;
        this.d = wo4Var;
        this.e = 1048576;
    }

    public final b94 d(y54 y54Var) {
        y54Var.b.getClass();
        return new vc5(y54Var, this.a, this.b, this.c.A(y54Var), this.d, this.e, null);
    }

    public final y84 e(wo4 wo4Var) {
        t78.o(wo4Var, "MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior.");
        this.d = wo4Var;
        return this;
    }
}
