package defpackage;

import android.database.SQLException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a95 implements ce7, ul5 {
    public final wo4 a;
    public final dq0 b;
    public final boolean c;
    public final dk d;
    public final AtomicBoolean e;

    public a95(wo4 wo4Var, dq0 dq0Var, boolean z) {
        wo4Var.getClass();
        this.a = wo4Var;
        this.b = dq0Var;
        this.c = z;
        this.d = new dk();
        this.e = new AtomicBoolean(false);
    }

    @Override // defpackage.ce7
    public final Object a(be7 be7Var, Function2 function2, i47 i47Var) {
        if (this.e.get()) {
            v05.b0(21, "Connection is recycled");
            throw null;
        }
        qp0 qp0Var = (qp0) i47Var.getContext().get(this.a);
        if (qp0Var != null && qp0Var.y == this) {
            return g(be7Var, function2, i47Var);
        }
        v05.b0(21, "Attempted to use connection on a different coroutine");
        throw null;
    }

    @Override // defpackage.ce7
    public final Boolean b(rt0 rt0Var) {
        if (this.e.get()) {
            v05.b0(21, "Connection is recycled");
            throw null;
        }
        qp0 qp0Var = (qp0) rt0Var.getContext().get(this.a);
        if (qp0Var != null && qp0Var.y == this) {
            return Boolean.valueOf(!this.d.isEmpty() || this.b.x.j0());
        }
        v05.b0(21, "Attempted to use connection on a different coroutine");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    @Override // defpackage.t85
    public final Object c(String str, Function1 function1, tt0 tt0Var) {
        z85 z85Var;
        Function1 function2;
        dq0 dq0Var;
        if (tt0Var instanceof z85) {
            z85Var = (z85) tt0Var;
            int i = z85Var.C;
            if ((i & Integer.MIN_VALUE) != 0) {
                z85Var.C = i - Integer.MIN_VALUE;
            } else {
                z85Var = new z85(this, tt0Var);
            }
        } else {
            z85Var = new z85(this, tt0Var);
        }
        Object obj = z85Var.A;
        int i2 = z85Var.C;
        dq0 dq0Var2 = this.b;
        if (i2 == 0) {
            tn2.C(obj);
            if (this.e.get()) {
                v05.b0(21, "Connection is recycled");
                throw null;
            }
            qp0 qp0Var = (qp0) z85Var.getContext().get(this.a);
            if (qp0Var == null || qp0Var.y != this) {
                v05.b0(21, "Attempted to use connection on a different coroutine");
                throw null;
            }
            z85Var.x = str;
            z85Var.y = function1;
            z85Var.z = dq0Var2;
            z85Var.C = 1;
            Object objE = dq0Var2.y.e(z85Var);
            ov0 ov0Var = ov0.x;
            if (objE == ov0Var) {
                return ov0Var;
            }
            function2 = function1;
            dq0Var = dq0Var2;
        } else {
            if (i2 != 1) {
                a66.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            dq0 dq0Var3 = z85Var.z;
            Function1 function3 = z85Var.y;
            String str2 = z85Var.x;
            tn2.C(obj);
            function2 = function3;
            dq0Var = dq0Var3;
            str = str2;
        }
        try {
            u85 u85Var = new u85(this, dq0Var2.B0(str));
            try {
                Object objInvoke = function2.invoke(u85Var);
                j93.e(u85Var, null);
                dq0Var.i(null);
                return objInvoke;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    j93.e(u85Var, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            dq0Var.i(null);
            throw th3;
        }
    }

    @Override // defpackage.ul5
    public final w76 d() {
        return this.b;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017 */
    public final Object e(be7 be7Var, tt0 tt0Var) {
        w85 w85Var;
        dq0 dq0Var;
        dk dkVar = this.d;
        if (tt0Var instanceof w85) {
            w85Var = (w85) tt0Var;
            int i = w85Var.B;
            if ((i & Integer.MIN_VALUE) != 0) {
                w85Var.B = i - Integer.MIN_VALUE;
            } else {
                w85Var = new w85(this, tt0Var);
            }
        } else {
            w85Var = new w85(this, tt0Var);
        }
        Object obj = w85Var.z;
        int i2 = w85Var.B;
        dq0 dq0Var2 = this.b;
        if (i2 == 0) {
            tn2.C(obj);
            w85Var.x = be7Var;
            w85Var.y = dq0Var2;
            w85Var.B = 1;
            Object objE = dq0Var2.y.e(w85Var);
            ov0 ov0Var = ov0.x;
            if (objE == ov0Var) {
                return ov0Var;
            }
            dq0Var = dq0Var2;
        } else {
            if (i2 != 1) {
                a66.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            dq0 dq0Var3 = w85Var.y;
            be7 be7Var2 = w85Var.x;
            tn2.C(obj);
            dq0Var = dq0Var3;
            be7Var = be7Var2;
        }
        try {
            int i3 = dkVar.z;
            if (dkVar.isEmpty()) {
                int iOrdinal = be7Var.ordinal();
                if (iOrdinal == 0) {
                    v05.K(dq0Var2, "BEGIN DEFERRED TRANSACTION");
                } else if (iOrdinal == 1) {
                    v05.K(dq0Var2, "BEGIN IMMEDIATE TRANSACTION");
                } else {
                    if (iOrdinal != 2) {
                        throw new dp4();
                    }
                    v05.K(dq0Var2, "BEGIN EXCLUSIVE TRANSACTION");
                }
            } else {
                v05.K(dq0Var2, "SAVEPOINT '" + i3 + '\'');
            }
            dkVar.addLast(new v85(i3));
            Unit unit = Unit.INSTANCE;
            dq0Var.i(null);
            return unit;
        } catch (Throwable th) {
            dq0Var.i(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019 */
    public final Object f(boolean z, tt0 tt0Var) {
        x85 x85Var;
        dq0 dq0Var;
        dk dkVar = this.d;
        if (tt0Var instanceof x85) {
            x85Var = (x85) tt0Var;
            int i = x85Var.B;
            if ((i & Integer.MIN_VALUE) != 0) {
                x85Var.B = i - Integer.MIN_VALUE;
            } else {
                x85Var = new x85(this, tt0Var);
            }
        } else {
            x85Var = new x85(this, tt0Var);
        }
        Object obj = x85Var.z;
        int i2 = x85Var.B;
        dq0 dq0Var2 = this.b;
        if (i2 == 0) {
            tn2.C(obj);
            x85Var.y = dq0Var2;
            x85Var.x = z;
            x85Var.B = 1;
            Object objE = dq0Var2.y.e(x85Var);
            ov0 ov0Var = ov0.x;
            if (objE == ov0Var) {
                return ov0Var;
            }
            dq0Var = dq0Var2;
        } else {
            if (i2 != 1) {
                a66.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z = x85Var.x;
            dq0Var = x85Var.y;
            tn2.C(obj);
        }
        try {
            if (dkVar.isEmpty()) {
                throw new IllegalStateException("Not in a transaction");
            }
            v85 v85Var = (v85) ml0.q0(dkVar);
            if (z) {
                v85Var.getClass();
                if (dkVar.isEmpty()) {
                    v05.K(dq0Var2, "END TRANSACTION");
                } else {
                    v05.K(dq0Var2, "RELEASE SAVEPOINT '" + v85Var.a + '\'');
                }
            } else if (dkVar.isEmpty()) {
                v05.K(dq0Var2, "ROLLBACK TRANSACTION");
            } else {
                v05.K(dq0Var2, "ROLLBACK TRANSACTION TO SAVEPOINT '" + v85Var.a + '\'');
            }
            Unit unit = Unit.INSTANCE;
            dq0Var.i(null);
            return unit;
        } catch (Throwable th) {
            dq0Var.i(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0083 */
    /* JADX WARN: Code duplicated, block: B:46:0x008f */
    /* JADX WARN: Code duplicated, block: B:56:0x00a7 */
    /* JADX WARN: Code duplicated, block: B:58:0x00ab */
    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    public final Object g(be7 be7Var, Function2 function2, tt0 tt0Var) throws Throwable {
        y85 y85Var;
        Throwable th;
        SQLException e;
        Throwable th2;
        int i;
        boolean z;
        if (tt0Var instanceof y85) {
            y85Var = (y85) tt0Var;
            int i2 = y85Var.C;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                y85Var.C = i2 - Integer.MIN_VALUE;
            } else {
                y85Var = new y85(this, tt0Var);
            }
        } else {
            y85Var = new y85(this, tt0Var);
        }
        Object objInvoke = y85Var.A;
        int i3 = y85Var.C;
        Object obj = ov0.x;
        try {
            if (i3 == 0) {
                tn2.C(objInvoke);
                if (be7Var == null) {
                    be7Var = be7.x;
                }
                y85Var.x = function2;
                y85Var.C = 1;
                if (e(be7Var, y85Var) != obj) {
                }
                return obj;
            }
            if (i3 == 1) {
                function2 = (Function2) y85Var.x;
                tn2.C(objInvoke);
            } else {
                if (i3 != 2) {
                    if (i3 == 3 || i3 == 4) {
                        Object obj2 = y85Var.x;
                        tn2.C(objInvoke);
                        return obj2;
                    }
                    if (i3 != 5) {
                        a66.m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    th2 = y85Var.y;
                    th = (Throwable) y85Var.x;
                    try {
                        tn2.C(objInvoke);
                        throw th2;
                    } catch (SQLException e2) {
                        e = e2;
                        if (th != null) {
                            throw e;
                        }
                        hl0.d(th, e);
                        throw th2;
                    }
                }
                i = y85Var.z;
                tn2.C(objInvoke);
            }
            z = i != 0;
            y85Var.x = objInvoke;
            y85Var.C = 3;
            if (f(z, y85Var) != obj) {
                return obj;
            }
            return objInvoke;
            g15 g15Var = new g15(1, this);
            y85Var.x = null;
            y85Var.z = 1;
            y85Var.C = 2;
            objInvoke = function2.invoke(g15Var, y85Var);
            if (objInvoke != obj) {
                i = 1;
                if (i != 0) {
                }
                y85Var.x = objInvoke;
                y85Var.C = 3;
                if (f(z, y85Var) != obj) {
                    return objInvoke;
                }
            }
            return obj;
        } catch (Throwable th3) {
            th = th3;
            try {
                throw th;
            } catch (Throwable th4) {
                try {
                    y85Var.x = th;
                    y85Var.y = th4;
                    y85Var.C = 5;
                    if (f(false, y85Var) != obj) {
                        throw th4;
                    }
                } catch (SQLException e3) {
                    e = e3;
                    th2 = th4;
                    if (th != null) {
                        throw e;
                    }
                    hl0.d(th, e);
                    throw th2;
                }
            }
        }
    }
}
