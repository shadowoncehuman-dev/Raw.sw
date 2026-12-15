package defpackage;

import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class f88 {
    public static final Set b = Collections.newSetFromMap(new WeakHashMap());
    public final uo2 a;

    public f88(uo2 uo2Var) {
        this.a = uo2Var;
    }

    public final x98 a(x98 x98Var) {
        boolean z = true;
        if (!((BasePendingResult) x98Var).i && !((Boolean) BasePendingResult.j.get()).booleanValue()) {
            z = false;
        }
        ((BasePendingResult) x98Var).i = z;
        uo2 uo2Var = this.a;
        zo2 zo2Var = uo2Var.j;
        zo2Var.getClass();
        m88 m88Var = new m88(new r88(x98Var), zo2Var.F.get(), uo2Var);
        nm5 nm5Var = zo2Var.K;
        nm5Var.sendMessage(nm5Var.obtainMessage(4, m88Var));
        return x98Var;
    }
}
