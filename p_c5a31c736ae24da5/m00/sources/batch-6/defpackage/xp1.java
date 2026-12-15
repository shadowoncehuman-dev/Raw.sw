package defpackage;

import android.content.Context;
import expo.modules.updates.db.UpdatesDatabase;
import java.io.File;
import java.util.Date;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class xp1 extends ru3 {
    public final bo7 q;
    public final to4 r;

    public xp1(Context context, bo7 bo7Var, ax5 ax5Var, UpdatesDatabase updatesDatabase, File file, nt0 nt0Var) {
        context.getClass();
        bo7Var.getClass();
        ax5Var.getClass();
        updatesDatabase.getClass();
        file.getClass();
        to4 to4Var = new to4(28);
        super(context, bo7Var, ax5Var, updatesDatabase, file, to4Var, nt0Var);
        this.q = bo7Var;
        this.r = to4Var;
    }

    public final Object e(ql qlVar, File file, bo7 bo7Var, rn7 rn7Var, rn7 rn7Var2, t62 t62Var) {
        qlVar.h = new Date();
        qlVar.i = vj8.g(qlVar);
        return new a42(qlVar, true);
    }

    public final Object f(UpdatesDatabase updatesDatabase, bo7 bo7Var, qu3 qu3Var) throws Exception {
        this.r.getClass();
        Context context = ((ru3) this).a;
        context.getClass();
        bo7 bo7Var2 = this.q;
        bo7Var2.getClass();
        aq1 aq1VarU = pb6.u(context, bo7Var2);
        if (aq1VarU != null) {
            return new sn7(null, new un7(aq1VarU), null);
        }
        throw new Exception("Embedded manifest is null");
    }
}
