package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class y7 implements iw4 {
    public final /* synthetic */ xc0 a;
    public final /* synthetic */ se b;
    public final /* synthetic */ b8 c;

    public y7(xc0 xc0Var, se seVar, b8 b8Var) {
        this.a = xc0Var;
        this.b = seVar;
        this.c = b8Var;
    }

    public final void a(re reVar) {
        Object z46Var;
        xc0 xc0Var = this.a;
        if (xc0Var.t() instanceof mp4) {
            this.b.b(this);
            try {
                this.c.x.h(reVar);
                z46Var = Unit.INSTANCE;
            } catch (Throwable th) {
                z46Var = new z46(th);
            }
            xc0Var.resumeWith(z46Var);
        }
    }
}
