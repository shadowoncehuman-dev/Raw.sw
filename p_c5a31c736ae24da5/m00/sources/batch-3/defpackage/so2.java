package defpackage;

import android.accounts.Account;
import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.Scope;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class so2 extends ox implements ud {
    public final Set V;

    /* JADX WARN: Illegal instructions before constructor call */
    public so2(Context context, Looper looper, int i, sa6 sa6Var, xo2 xo2Var, yo2 yo2Var, int i2) {
        yp8 yp8VarA = yp8.a(context);
        vo2 vo2Var = vo2.e;
        lq7.l(xo2Var);
        lq7.l(yo2Var);
        super(context, looper, yp8VarA, vo2Var, i, new jv6(xo2Var), new g36(yo2Var), (String) sa6Var.B);
        Set set = (Set) sa6Var.z;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (!set.contains((Scope) it.next())) {
                a66.m("Expanding scopes is not permitted, use implied scopes instead");
                throw null;
            }
        }
        this.V = set;
    }

    @Override // defpackage.ud
    public final Set a() {
        return j() ? this.V : Collections.EMPTY_SET;
    }

    @Override // defpackage.ox
    public final Account o() {
        return null;
    }

    @Override // defpackage.ox
    public final Set r() {
        return this.V;
    }
}
