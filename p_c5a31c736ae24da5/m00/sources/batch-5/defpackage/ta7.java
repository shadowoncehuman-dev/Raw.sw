package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ta7 extends ad1 {
    public final ky c;
    public final int d;
    public final k36 e;
    public final /* synthetic */ p8 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ta7(p8 p8Var, ax axVar, ky kyVar, int i) {
        super(axVar);
        this.f = p8Var;
        this.c = kyVar;
        this.d = i;
        this.e = kyVar.a.h;
    }

    public final void d(Throwable th) {
        int i = this.d + 1;
        ky kyVar = this.c;
        p8 p8Var = this.f;
        ax axVar = ((ad1) this).b;
        if (p8Var.c(i, axVar, kyVar)) {
            return;
        }
        axVar.c(th);
    }

    public final void f(int i, Object obj) {
        or1 or1Var = (or1) obj;
        ax axVar = ((ad1) this).b;
        if (or1Var != null && ((i & 1) != 1 || qs5.w(or1Var, this.e))) {
            axVar.e(i, or1Var);
            return;
        }
        if ((i & 1) == 1) {
            or1.i(or1Var);
            if (this.f.c(this.d + 1, axVar, this.c)) {
                return;
            }
            axVar.e(1, null);
        }
    }
}
