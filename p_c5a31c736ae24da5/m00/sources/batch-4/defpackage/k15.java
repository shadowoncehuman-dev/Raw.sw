package defpackage;

import android.database.SQLException;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class k15 implements ce7, ul5 {
    public final Function2 a;
    public final w76 b;
    public final AtomicInteger c;
    public be7 d;

    public k15(Function2 function2, w76 w76Var) {
        w76Var.getClass();
        this.a = function2;
        this.b = w76Var;
        this.c = new AtomicInteger(0);
    }

    public final Object a(be7 be7Var, Function2 function2, i47 i47Var) {
        return this.a.invoke(new wj4(this, be7Var, function2, null, 2), i47Var);
    }

    public final Boolean b(rt0 rt0Var) {
        return Boolean.valueOf(this.d != null || this.b.j0());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    public final Object c(String str, Function1 function1, tt0 tt0Var) throws Exception {
        i15 i15Var;
        if (tt0Var instanceof i15) {
            i15Var = (i15) tt0Var;
            int i = i15Var.B;
            if ((i & Integer.MIN_VALUE) != 0) {
                i15Var.B = i - Integer.MIN_VALUE;
            } else {
                i15Var = new i15(this, tt0Var);
            }
        } else {
            i15Var = new i15(this, tt0Var);
        }
        Object objB = i15Var.z;
        int i2 = i15Var.B;
        Object obj = ov0.x;
        if (i2 == 0) {
            tn2.C(objB);
            i15Var.x = str;
            i15Var.y = function1;
            i15Var.B = 1;
            objB = b(i15Var);
            if (objB != obj) {
            }
            return obj;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                tn2.C(objB);
                return objB;
            }
            a66.m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        function1 = i15Var.y;
        str = i15Var.x;
        tn2.C(objB);
        if (((Boolean) objB).booleanValue()) {
            j15 j15Var = new j15(this, str, function1, null);
            i15Var.x = null;
            i15Var.y = null;
            i15Var.B = 2;
            Object objInvoke = this.a.invoke(j15Var, i15Var);
            if (objInvoke == obj) {
                return obj;
            }
            return objInvoke;
        }
        j86 j86VarB0 = this.b.B0(str);
        try {
            Object objInvoke2 = function1.invoke(j86VarB0);
            j93.e(j86VarB0, null);
            return objInvoke2;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                j93.e(j86VarB0, th);
                throw th2;
            }
        }
    }

    public final w76 d() {
        return this.b;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    public final Object e(be7 be7Var, Function2 function2, tt0 tt0Var) throws Throwable {
        h15 h15Var;
        if (tt0Var instanceof h15) {
            h15Var = (h15) tt0Var;
            int i = h15Var.A;
            if ((i & Integer.MIN_VALUE) != 0) {
                h15Var.A = i - Integer.MIN_VALUE;
            } else {
                h15Var = new h15(this, tt0Var);
            }
        } else {
            h15Var = new h15(this, tt0Var);
        }
        Object objInvoke = h15Var.y;
        int i2 = h15Var.A;
        AtomicInteger atomicInteger = this.c;
        int i3 = 1;
        w76 w76Var = this.b;
        try {
            if (i2 == 0) {
                tn2.C(objInvoke);
                int iOrdinal = be7Var.ordinal();
                if (iOrdinal == 0) {
                    v05.K(w76Var, "BEGIN DEFERRED TRANSACTION");
                } else if (iOrdinal == 1) {
                    v05.K(w76Var, "BEGIN IMMEDIATE TRANSACTION");
                } else {
                    if (iOrdinal != 2) {
                        c82.b();
                        return null;
                    }
                    v05.K(w76Var, "BEGIN EXCLUSIVE TRANSACTION");
                }
                if (atomicInteger.incrementAndGet() > 0) {
                    this.d = be7Var;
                }
                Object g15Var = new g15(0, this);
                h15Var.x = 1;
                h15Var.A = 1;
                objInvoke = function2.invoke(g15Var, h15Var);
                Object obj = ov0.x;
                if (objInvoke == obj) {
                    return obj;
                }
            } else {
                if (i2 != 1) {
                    a66.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i3 = h15Var.x;
                tn2.C(objInvoke);
            }
            if (atomicInteger.decrementAndGet() == 0) {
                this.d = null;
            }
            if (i3 != 0) {
                v05.K(w76Var, "END TRANSACTION");
                return objInvoke;
            }
            v05.K(w76Var, "ROLLBACK TRANSACTION");
            return objInvoke;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                try {
                    if (atomicInteger.decrementAndGet() == 0) {
                        this.d = null;
                    }
                    v05.K(w76Var, "ROLLBACK TRANSACTION");
                } catch (SQLException e) {
                    hl0.d(th, e);
                }
                throw th2;
            }
        }
    }
}
