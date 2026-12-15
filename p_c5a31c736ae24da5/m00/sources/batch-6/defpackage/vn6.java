package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class vn6 {
    public final li a;
    public final wp b;
    public final Context c;
    public final String d;
    public final z47 e;
    public final Set f;

    public vn6(Context context, String str, Set set, li liVar, wp wpVar) {
        context.getClass();
        set.getClass();
        uq0 uq0Var = new uq0(context, 2, str);
        this.a = liVar;
        this.b = wpVar;
        this.c = context;
        this.d = str;
        this.e = new z47(uq0Var);
        this.f = set == xn6.a ? null : gl0.e1(set);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0066 */
    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    public final Object a(Object obj, tt0 tt0Var) {
        un6 un6Var;
        if (tt0Var instanceof un6) {
            un6Var = (un6) tt0Var;
            int i = un6Var.A;
            if ((i & Integer.MIN_VALUE) != 0) {
                un6Var.A = i - Integer.MIN_VALUE;
            } else {
                un6Var = new un6(this, tt0Var);
            }
        } else {
            un6Var = new un6(this, tt0Var);
        }
        Object objInvoke = un6Var.y;
        int i2 = un6Var.A;
        boolean z = true;
        if (i2 == 0) {
            tn2.C(objInvoke);
            un6Var.x = this;
            un6Var.A = 1;
            objInvoke = this.a.invoke(obj, un6Var);
            ov0 ov0Var = ov0.x;
            if (objInvoke == ov0Var) {
                return ov0Var;
            }
        } else {
            if (i2 != 1) {
                a66.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            this = un6Var.x;
            tn2.C(objInvoke);
        }
        if (!((Boolean) objInvoke).booleanValue()) {
            return Boolean.FALSE;
        }
        Set set = this.f;
        z47 z47Var = this.e;
        if (set == null) {
            Map<String, ?> all = ((SharedPreferences) z47Var.getValue()).getAll();
            all.getClass();
            if (all.isEmpty()) {
                z = false;
            }
        } else {
            SharedPreferences sharedPreferences = (SharedPreferences) z47Var.getValue();
            if (set.isEmpty()) {
                z = false;
            } else {
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    if (sharedPreferences.contains((String) it.next())) {
                    }
                }
                z = false;
            }
        }
        return Boolean.valueOf(z);
    }
}
