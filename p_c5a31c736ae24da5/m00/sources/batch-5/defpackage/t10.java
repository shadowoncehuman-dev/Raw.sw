package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class t10 extends ad1 {
    public final /* synthetic */ int c = 1;
    public final r10 d;
    public final boolean e;
    public final Object f;

    public t10(ax axVar, r10 r10Var, ma4 ma4Var, boolean z) {
        super(axVar);
        this.d = r10Var;
        this.f = ma4Var;
        this.e = z;
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00a4 */
    /* JADX WARN: Code duplicated, block: B:55:0x00aa */
    /* JADX WARN: Code duplicated, block: B:59:0x00b2 */
    public final void f(int i, Object obj) {
        s71 s71VarB;
        s71 s71Var;
        int i2 = this.c;
        r10 r10Var = this.d;
        Object obj2 = this.f;
        boolean z = this.e;
        boolean z2 = true;
        ax axVar = ((ad1) this).b;
        switch (i2) {
            case 0:
                s71 s71Var2 = (s71) obj;
                ma4 ma4Var = ((u10) obj2).b;
                try {
                    ej2.z();
                    if ((i & 1) != 1) {
                        z2 = false;
                    }
                    if (s71Var2 == null) {
                        if (z2) {
                            axVar.e(i, null);
                        }
                    } else if (((bk0) s71Var2.J()).m() || (i & 8) == 8) {
                        axVar.e(i, s71Var2);
                    } else if (z2 || (s71Var = ma4Var.get(r10Var)) == null) {
                        s71VarB = z ? ma4Var.b(r10Var, s71Var2) : null;
                        try {
                            if (z2) {
                                axVar.g(1.0f);
                            }
                            if (s71VarB != null) {
                                s71Var2 = s71VarB;
                            }
                            axVar.e(i, s71Var2);
                            s71.w(s71VarB);
                        } catch (Throwable th) {
                            s71.w(s71VarB);
                            throw th;
                        }
                    } else {
                        try {
                            q33 q33VarA0 = ((bk0) s71Var2.J()).a0();
                            q33 q33VarA1 = ((bk0) s71Var.J()).a0();
                            if (q33VarA1.c || q33VarA1.a >= q33VarA0.a) {
                                axVar.e(i, s71Var);
                                s71Var.close();
                            } else {
                                s71Var.close();
                                if (z) {
                                }
                                try {
                                    if (z2) {
                                        axVar.g(1.0f);
                                    }
                                    if (s71VarB != null) {
                                        s71Var2 = s71VarB;
                                    }
                                    axVar.e(i, s71Var2);
                                    s71.w(s71VarB);
                                } catch (Throwable th2) {
                                    s71.w(s71VarB);
                                    throw th2;
                                }
                            }
                        } catch (Throwable th3) {
                            s71Var.close();
                            throw th3;
                        }
                    }
                    ej2.z();
                    return;
                } catch (Throwable th4) {
                    ej2.z();
                    throw th4;
                }
            default:
                s71 s71Var3 = (s71) obj;
                if (s71Var3 == null) {
                    if ((i & 1) == 1) {
                        axVar.e(i, null);
                        return;
                    }
                    return;
                } else {
                    if ((i & 1) == 1) {
                        s71VarB = z ? ((ma4) obj2).b(r10Var, s71Var3) : null;
                        try {
                            axVar.g(1.0f);
                            if (s71VarB != null) {
                                s71Var3 = s71VarB;
                            }
                            axVar.e(i, s71Var3);
                            return;
                        } finally {
                            s71.w(s71VarB);
                        }
                    }
                    return;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t10(u10 u10Var, ax axVar, r10 r10Var, boolean z) {
        super(axVar);
        this.f = u10Var;
        this.d = r10Var;
        this.e = z;
    }
}
