package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a8 implements iw4 {
    public final /* synthetic */ xc0 a;
    public final /* synthetic */ b8 b;
    public final /* synthetic */ b8 c;
    public final /* synthetic */ oh d;
    public final /* synthetic */ ph e;

    public a8(xc0 xc0Var, b8 b8Var, b8 b8Var2, oh ohVar, ph phVar) {
        this.a = xc0Var;
        this.b = b8Var;
        this.c = b8Var2;
        this.d = ohVar;
        this.e = phVar;
    }

    @Override // defpackage.iw4
    public final void a(re reVar) {
        Object z46Var;
        xc0 xc0Var = this.a;
        if (xc0Var.t() instanceof mp4) {
            this.b.b(this);
            try {
                b8 b8Var = this.c;
                z46Var = b8Var.x.g("AppContext_rq#" + b8Var.y.getAndIncrement(), reVar, this.d, this.e);
            } catch (Throwable th) {
                z46Var = new z46(th);
            }
            xc0Var.resumeWith(z46Var);
        }
    }
}
