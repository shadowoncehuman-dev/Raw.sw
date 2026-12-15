package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class vp0 implements rp0 {
    public final ThreadLocal A;
    public final AtomicBoolean B;
    public final long C;
    public final int D;
    public final i85 x;
    public final i85 y;
    public final wo4 z;

    public vp0(be1 be1Var, String str, int i) {
        str.getClass();
        this.z = new wo4(17);
        this.A = new ThreadLocal();
        this.B = new AtomicBoolean(false);
        int i2 = yn1.A;
        this.C = ak4.C(30, bo1.B);
        this.D = 2;
        if (i <= 0) {
            p70.s("Maximum number of readers must be greater than 0");
            throw null;
        }
        this.x = new i85(i, new sp0(be1Var, str, 0));
        this.y = new i85(1, new sp0(be1Var, str, 1));
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        if (this.B.compareAndSet(false, true)) {
            this.x.c();
            this.y.c();
        }
    }

    /* JADX WARN: Code duplicated, block: B:70:0x0143 */
    /* JADX WARN: Code duplicated, block: B:73:0x014f */
    /* JADX WARN: Code duplicated, block: B:76:0x0180 */
    /* JADX WARN: Code duplicated, block: B:79:0x0188 */
    /* JADX WARN: Code duplicated, block: B:7:0x001b */
    /* JADX WARN: Code duplicated, block: B:89:0x01b0 */
    public final Object o(boolean z, Function2 function2, tt0 tt0Var) {
        up0 up0Var;
        yx5 yx5Var;
        Throwable th;
        Throwable th2;
        i85 i85Var;
        yx5 yx5Var2;
        fv0 context;
        i85 i85Var2;
        boolean z2;
        wo4 wo4Var;
        Throwable th3;
        boolean z3;
        Object obj;
        yx5 yx5Var3;
        a95 a95Var;
        dq0 dq0Var;
        Function2 function3 = function2;
        if (tt0Var instanceof up0) {
            up0Var = (up0) tt0Var;
            int i = up0Var.G;
            if ((i & Integer.MIN_VALUE) != 0) {
                up0Var.G = i - Integer.MIN_VALUE;
            } else {
                up0Var = new up0(this, tt0Var);
            }
        } else {
            up0Var = new up0(this, tt0Var);
        }
        Object objF = up0Var.E;
        int i2 = up0Var.G;
        String str = "ROLLBACK TRANSACTION";
        ThreadLocal threadLocal = this.A;
        i85 i85Var3 = this.y;
        i85 i85Var4 = this.x;
        wo4 wo4Var2 = this.z;
        ov0 ov0Var = ov0.x;
        if (i2 != 0) {
            if (i2 == 1) {
                tn2.C(objF);
                return objF;
            }
            if (i2 == 2) {
                tn2.C(objF);
                return objF;
            }
            if (i2 == 3) {
                z2 = up0Var.x;
                wo4Var = up0Var.D;
                yx5 yx5Var4 = up0Var.C;
                fv0 fv0Var = up0Var.B;
                yx5Var2 = up0Var.A;
                i85Var2 = (i85) up0Var.z;
                Function2 function4 = (Function2) up0Var.y;
                try {
                    tn2.C(objF);
                    yx5Var = yx5Var4;
                    function3 = function4;
                    context = fv0Var;
                    try {
                        dq0 dq0Var2 = (dq0) objF;
                        dq0Var2.getClass();
                        context.getClass();
                        dq0Var2.z = context;
                        dq0Var2.A = new Throwable();
                        if (i85Var4 == i85Var3 && z2) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        yx5Var.x = new a95(wo4Var, dq0Var2, z3);
                        obj = yx5Var2.x;
                        if (obj != null) {
                            a95 a95Var2 = (a95) obj;
                            qp0 qp0Var = new qp0(wo4Var2, a95Var2);
                            threadLocal.getClass();
                            fv0 fv0VarD = u53.D(qp0Var, new da7(a95Var2, threadLocal));
                            ii iiVar = new ii(function3, yx5Var2, null, 9);
                            up0Var.y = i85Var2;
                            up0Var.z = yx5Var2;
                            up0Var.A = null;
                            up0Var.B = null;
                            up0Var.C = null;
                            up0Var.D = null;
                            up0Var.G = 4;
                            objF = qj8.F(fv0VarD, iiVar, up0Var);
                            if (objF != ov0Var) {
                                yx5Var3 = yx5Var2;
                                i85Var = i85Var2;
                            }
                            return ov0Var;
                        }
                        try {
                            throw new IllegalArgumentException("Required value was null.");
                        } catch (Throwable th4) {
                            th3 = th4;
                        }
                    } catch (Throwable th5) {
                        th3 = th5;
                    }
                    th2 = th3;
                } catch (Throwable th6) {
                    th2 = th6;
                    str = "ROLLBACK TRANSACTION";
                }
                i85Var = i85Var2;
            } else {
                if (i2 != 4) {
                    a66.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yx5Var3 = (yx5) up0Var.z;
                i85Var = (i85) up0Var.y;
                try {
                    tn2.C(objF);
                    str = "ROLLBACK TRANSACTION";
                } catch (Throwable th7) {
                    yx5Var2 = yx5Var3;
                    str = "ROLLBACK TRANSACTION";
                    th2 = th7;
                }
            }
            a95Var = (a95) yx5Var3.x;
            if (a95Var != null) {
                dq0Var = a95Var.b;
                if (a95Var.e.compareAndSet(false, true) && dq0Var.x.j0()) {
                    v05.K(dq0Var, str);
                }
                dq0Var.z = null;
                dq0Var.A = null;
                i85Var.e(dq0Var);
            }
            return objF;
        }
        tn2.C(objF);
        if (this.B.get()) {
            v05.b0(21, "Connection pool is closed");
            throw null;
        }
        a95 a95Var3 = (a95) threadLocal.get();
        if (a95Var3 == null) {
            qp0 qp0Var2 = (qp0) up0Var.getContext().get(wo4Var2);
            a95Var3 = qp0Var2 != null ? qp0Var2.y : null;
        }
        if (a95Var3 == null) {
            i85 i85Var5 = z ? i85Var4 : i85Var3;
            yx5Var = new yx5();
            try {
                context = up0Var.getContext();
                long j = this.C;
                try {
                    tp0 tp0Var = new tp0(this, z, 0);
                    up0Var.y = function3;
                    up0Var.z = i85Var5;
                    up0Var.A = yx5Var;
                    up0Var.B = context;
                    up0Var.C = yx5Var;
                    up0Var.D = wo4Var2;
                    up0Var.x = z;
                    up0Var.G = 3;
                    Object objB = i85Var5.b(j, tp0Var, up0Var);
                    if (objB != ov0Var) {
                        i85Var2 = i85Var5;
                        yx5Var2 = yx5Var;
                        objF = objB;
                        z2 = z;
                        wo4Var = wo4Var2;
                        try {
                            dq0 dq0Var3 = (dq0) objF;
                            dq0Var3.getClass();
                            context.getClass();
                            dq0Var3.z = context;
                            dq0Var3.A = new Throwable();
                            if (i85Var4 == i85Var3) {
                                z3 = false;
                            } else {
                                z3 = false;
                            }
                            yx5Var.x = new a95(wo4Var, dq0Var3, z3);
                            obj = yx5Var2.x;
                            if (obj != null) {
                                a95 a95Var4 = (a95) obj;
                                qp0 qp0Var3 = new qp0(wo4Var2, a95Var4);
                                threadLocal.getClass();
                                fv0 fv0VarD2 = u53.D(qp0Var3, new da7(a95Var4, threadLocal));
                                ii iiVar2 = new ii(function3, yx5Var2, null, 9);
                                up0Var.y = i85Var2;
                                up0Var.z = yx5Var2;
                                up0Var.A = null;
                                up0Var.B = null;
                                up0Var.C = null;
                                up0Var.D = null;
                                up0Var.G = 4;
                                objF = qj8.F(fv0VarD2, iiVar2, up0Var);
                                if (objF != ov0Var) {
                                    yx5Var3 = yx5Var2;
                                    i85Var = i85Var2;
                                    a95Var = (a95) yx5Var3.x;
                                    if (a95Var != null) {
                                        dq0Var = a95Var.b;
                                        if (a95Var.e.compareAndSet(false, true)) {
                                            v05.K(dq0Var, str);
                                        }
                                        dq0Var.z = null;
                                        dq0Var.A = null;
                                        i85Var.e(dq0Var);
                                    }
                                    return objF;
                                }
                            } else {
                                try {
                                    throw new IllegalArgumentException("Required value was null.");
                                } catch (Throwable th8) {
                                    th3 = th8;
                                }
                            }
                        } catch (Throwable th9) {
                            th3 = th9;
                        }
                        th2 = th3;
                        i85Var = i85Var2;
                    }
                } catch (Throwable th10) {
                    th = th10;
                    th2 = th;
                    i85Var = i85Var5;
                    yx5Var2 = yx5Var;
                    try {
                        throw th2;
                    } catch (Throwable th11) {
                        try {
                            a95 a95Var5 = (a95) yx5Var2.x;
                            if (a95Var5 == null) {
                                throw th11;
                            }
                            dq0 dq0Var4 = a95Var5.b;
                            if (a95Var5.e.compareAndSet(false, true) && dq0Var4.x.j0()) {
                                v05.K(dq0Var4, str);
                            }
                            dq0 dq0Var5 = a95Var5.b;
                            dq0Var5.z = null;
                            dq0Var5.A = null;
                            i85Var.e(dq0Var5);
                            throw th11;
                        } catch (Throwable th12) {
                            hl0.d(th2, th12);
                            throw th11;
                        }
                    }
                }
            } catch (Throwable th13) {
                th = th13;
            }
        } else {
            if (!z && a95Var3.c) {
                v05.b0(1, "Cannot upgrade connection from reader to writer");
                throw null;
            }
            if (up0Var.getContext().get(wo4Var2) == null) {
                qp0 qp0Var4 = new qp0(wo4Var2, a95Var3);
                threadLocal.getClass();
                fv0 fv0VarD3 = u53.D(qp0Var4, new da7(a95Var3, threadLocal));
                ii iiVar3 = new ii(function3, a95Var3, null, 8);
                up0Var.G = 1;
                Object objF2 = qj8.F(fv0VarD3, iiVar3, up0Var);
                if (objF2 != ov0Var) {
                    return objF2;
                }
            } else {
                up0Var.G = 2;
                Object objInvoke = function3.invoke(a95Var3, up0Var);
                if (objInvoke != ov0Var) {
                    return objInvoke;
                }
            }
        }
        return ov0Var;
        try {
            throw th2;
        } catch (Throwable th14) {
            try {
                a95 a95Var6 = (a95) yx5Var2.x;
                if (a95Var6 == null) {
                    throw th14;
                }
                dq0 dq0Var6 = a95Var6.b;
                if (a95Var6.e.compareAndSet(false, true) && dq0Var6.x.j0()) {
                    v05.K(dq0Var6, str);
                }
                dq0 dq0Var7 = a95Var6.b;
                dq0Var7.z = null;
                dq0Var7.A = null;
                i85Var.e(dq0Var7);
                throw th14;
            } catch (Throwable th15) {
                hl0.d(th2, th15);
                throw th14;
            }
        }
    }

    public vp0(be1 be1Var) {
        this.z = new wo4(17);
        this.A = new ThreadLocal();
        this.B = new AtomicBoolean(false);
        int i = yn1.A;
        this.C = ak4.C(30, bo1.B);
        this.D = 2;
        i85 i85Var = new i85(1, new jd(12, be1Var));
        this.x = i85Var;
        this.y = i85Var;
    }
}
