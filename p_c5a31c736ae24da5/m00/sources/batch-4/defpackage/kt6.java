package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class kt6 {
    public final e66 a;
    public final uw0 b = new uw0(4);

    public kt6(e66 e66Var) {
        this.a = e66Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    public static Object a(kt6 kt6Var, ht6 ht6Var, tt0 tt0Var) throws Throwable {
        jt6 jt6Var;
        long j;
        if (tt0Var instanceof jt6) {
            jt6Var = (jt6) tt0Var;
            int i = jt6Var.B;
            if ((i & Integer.MIN_VALUE) != 0) {
                jt6Var.B = i - Integer.MIN_VALUE;
            } else {
                jt6Var = new jt6(kt6Var, tt0Var);
            }
        } else {
            jt6Var = new jt6(kt6Var, tt0Var);
        }
        Object objY = jt6Var.z;
        int i2 = jt6Var.B;
        ov0 ov0Var = ov0.x;
        if (i2 == 0) {
            tn2.C(objY);
            jt6Var.x = kt6Var;
            jt6Var.B = 1;
            objY = g07.y(jt6Var, kt6Var.a, new sw0(kt6Var, 11, ht6Var), false, true);
            if (objY != ov0Var) {
            }
            return ov0Var;
        }
        if (i2 == 1) {
            kt6Var = jt6Var.x;
            tn2.C(objY);
        } else {
            if (i2 != 2) {
                a66.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = jt6Var.y;
            tn2.C(objY);
        }
        return new Long(j);
        long jLongValue = ((Number) objY).longValue();
        jt6Var.x = null;
        jt6Var.y = jLongValue;
        jt6Var.B = 2;
        Object objY2 = g07.y(jt6Var, kt6Var.a, new tr2(jLongValue - 2000, 2), false, true);
        if (objY2 != ov0Var) {
            objY2 = Unit.INSTANCE;
        }
        if (objY2 != ov0Var) {
            j = jLongValue;
            return new Long(j);
        }
        return ov0Var;
    }
}
