package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class pr1 extends ad1 {
    public final ma4 c;
    public final qp6 d;
    public final boolean e;
    public final boolean f;

    public pr1(ax axVar, ma4 ma4Var, qp6 qp6Var, boolean z) {
        super(axVar);
        this.c = ma4Var;
        this.d = qp6Var;
        this.e = z;
        this.f = true;
    }

    public final void f(int i, Object obj) {
        or1 or1Var = (or1) obj;
        try {
            ej2.z();
            int i2 = i & 1;
            ax axVar = ((ad1) this).b;
            if (i2 == 1 && or1Var != null && (i & 10) == 0) {
                or1Var.m0();
                if (or1Var.y != sz2.c) {
                    s71 s71VarQ = s71.q(or1Var.x);
                    if (s71VarQ != null) {
                        try {
                            s71 s71VarB = (this.f && this.e) ? this.c.b(this.d, s71VarQ) : null;
                            s71VarQ.close();
                            if (s71VarB != null) {
                                try {
                                    or1 or1Var2 = new or1(s71VarB);
                                    or1Var2.p(or1Var);
                                    s71VarB.close();
                                    try {
                                        axVar.g(1.0f);
                                        axVar.e(i, or1Var2);
                                        or1Var2.close();
                                        ej2.z();
                                        return;
                                    } catch (Throwable th) {
                                        or1Var2.close();
                                        throw th;
                                    }
                                } catch (Throwable th2) {
                                    s71VarB.close();
                                    throw th2;
                                }
                            }
                        } catch (Throwable th3) {
                            s71VarQ.close();
                            throw th3;
                        }
                    }
                    axVar.e(i, or1Var);
                    ej2.z();
                    return;
                }
            }
            axVar.e(i, or1Var);
            ej2.z();
        } catch (Throwable th4) {
            ej2.z();
            throw th4;
        }
    }
}
