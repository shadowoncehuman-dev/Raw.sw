package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class d60 implements g08 {
    public Object x = i60.p;
    public xc0 y;
    public final /* synthetic */ g60 z;

    public d60(g60 g60Var) {
        this.z = g60Var;
    }

    @Override // defpackage.g08
    public final void a(ii6 ii6Var, int i) {
        xc0 xc0Var = this.y;
        if (xc0Var != null) {
            xc0Var.a(ii6Var, i);
        }
    }

    public final Object b(tt0 tt0Var) throws Throwable {
        ye0 ye0VarO;
        Object obj = this.x;
        boolean z = true;
        if (obj == i60.p || obj == i60.l) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = g60.D;
            g60 g60Var = this.z;
            ye0 ye0Var = (ye0) atomicReferenceFieldUpdater.get(g60Var);
            while (!g60Var.z()) {
                long andIncrement = g60.z.getAndIncrement(g60Var);
                long j = i60.b;
                long j2 = andIncrement / j;
                int i = (int) (andIncrement % j);
                if (ye0Var.e != j2) {
                    ye0VarO = g60Var.o(j2, ye0Var);
                    if (ye0VarO == null) {
                        continue;
                    }
                } else {
                    ye0VarO = ye0Var;
                }
                Object objN = g60Var.N(ye0VarO, i, andIncrement, null);
                ic3 ic3Var = i60.m;
                if (objN == ic3Var) {
                    a66.m("unreachable");
                    return null;
                }
                ic3 ic3Var2 = i60.o;
                if (objN == ic3Var2) {
                    if (andIncrement < g60Var.t()) {
                        ye0VarO.a();
                    }
                    ye0Var = ye0VarO;
                } else {
                    if (objN == i60.n) {
                        g60 g60Var2 = this.z;
                        xc0 xc0VarZ = un2.z(ej2.u(tt0Var));
                        try {
                            this.y = xc0VarZ;
                            Object objN2 = g60Var2.N(ye0VarO, i, andIncrement, this);
                            if (objN2 != ic3Var) {
                                if (objN2 == ic3Var2) {
                                    if (andIncrement < g60Var2.t()) {
                                        ye0VarO.a();
                                    }
                                    ye0 ye0Var2 = (ye0) g60.D.get(g60Var2);
                                    while (true) {
                                        if (g60Var2.z()) {
                                            xc0 xc0Var = this.y;
                                            xc0Var.getClass();
                                            this.y = null;
                                            this.x = i60.l;
                                            Throwable thQ = g60Var.q();
                                            if (thQ != null) {
                                                xc0Var.resumeWith(new z46(thQ));
                                                break;
                                            }
                                            xc0Var.resumeWith(Boolean.FALSE);
                                            break;
                                        }
                                        long andIncrement2 = g60.z.getAndIncrement(g60Var2);
                                        long j3 = i60.b;
                                        long j4 = andIncrement2 / j3;
                                        int i2 = (int) (andIncrement2 % j3);
                                        if (ye0Var2.e != j4) {
                                            ye0 ye0VarO2 = g60Var2.o(j4, ye0Var2);
                                            if (ye0VarO2 != null) {
                                                ye0Var2 = ye0VarO2;
                                            }
                                        }
                                        Object objN3 = g60Var2.N(ye0Var2, i2, andIncrement2, this);
                                        if (objN3 == i60.m) {
                                            a(ye0Var2, i2);
                                            break;
                                        }
                                        if (objN3 == i60.o) {
                                            if (andIncrement2 < g60Var2.t()) {
                                                ye0Var2.a();
                                            }
                                        } else {
                                            if (objN3 == i60.n) {
                                                throw new IllegalStateException("unexpected");
                                            }
                                            ye0Var2.a();
                                            this.x = objN3;
                                            this.y = null;
                                        }
                                    }
                                } else {
                                    ye0VarO.a();
                                    this.x = objN2;
                                    this.y = null;
                                }
                                xc0VarZ.h(Boolean.TRUE, null);
                                break;
                            }
                            a(ye0VarO, i);
                            return xc0VarZ.s();
                        } catch (Throwable th) {
                            xc0VarZ.B();
                            throw th;
                        }
                    }
                    ye0VarO.a();
                    this.x = objN;
                }
            }
            this.x = i60.l;
            Throwable thQ2 = g60Var.q();
            if (thQ2 != null) {
                int i3 = gy6.a;
                throw thQ2;
            }
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public final Object c() throws Throwable {
        Object obj = this.x;
        ic3 ic3Var = i60.p;
        if (obj == ic3Var) {
            a66.m("`hasNext()` has not been invoked");
            return null;
        }
        this.x = ic3Var;
        if (obj != i60.l) {
            return obj;
        }
        Throwable thR = this.z.r();
        int i = gy6.a;
        throw thR;
    }
}
