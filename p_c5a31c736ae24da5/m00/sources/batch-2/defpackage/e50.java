package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class e50 extends ad1 {
    public final ky c;
    public final /* synthetic */ ba7 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e50(ba7 ba7Var, ax axVar, ky kyVar) {
        super(axVar);
        this.d = ba7Var;
        this.c = kyVar;
    }

    public final void d(Throwable th) {
        ((ka7) this.d.c).b(((ad1) this).b, this.c);
    }

    public final void f(int i, Object obj) {
        or1 or1Var = (or1) obj;
        ky kyVar = this.c;
        d23 d23Var = kyVar.a;
        boolean z = (i & 1) == 1;
        boolean zW = qs5.w(or1Var, d23Var.h);
        ax axVar = ((ad1) this).b;
        if (or1Var != null && zW) {
            if (z && zW) {
                axVar.e(i, or1Var);
            } else {
                axVar.e(i & (-2), or1Var);
            }
        }
        if (!z || zW || d23Var.a()) {
            return;
        }
        or1.i(or1Var);
        ((ka7) this.d.c).b(axVar, kyVar);
    }
}
