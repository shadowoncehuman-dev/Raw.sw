package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class l77 implements st0 {
    public final /* synthetic */ u77 a;
    public final /* synthetic */ st0 b;
    public final /* synthetic */ Executor c;

    public l77(u77 u77Var, st0 st0Var, Executor executor) {
        this.a = u77Var;
        this.b = st0Var;
        this.c = executor;
    }

    @Override // defpackage.st0
    public final void a(s77 s77Var) {
        u77 u77Var = this.a;
        st0 st0Var = this.b;
        try {
            this.c.execute(new cr0(u77Var, st0Var, s77Var, 10));
        } catch (Exception e) {
            u77Var.b(new pw1(e));
        }
    }
}
