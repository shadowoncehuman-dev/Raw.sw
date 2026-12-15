package defpackage;

import android.content.Context;
import expo.modules.updates.db.UpdatesDatabase;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class g16 extends ru3 {
    public static final de4 t = new de4(5);
    public final bo0 q;
    public final rn7 r;
    public final to4 s;

    public g16(Context context, bo7 bo7Var, ax5 ax5Var, UpdatesDatabase updatesDatabase, bo0 bo0Var, File file, rn7 rn7Var, nv0 nv0Var) {
        context.getClass();
        ax5Var.getClass();
        updatesDatabase.getClass();
        nv0Var.getClass();
        to4 to4Var = new to4(28);
        super(context, bo7Var, ax5Var, updatesDatabase, file, to4Var, nv0Var);
        this.q = bo0Var;
        this.r = rn7Var;
        this.s = to4Var;
    }

    @Override // defpackage.ru3
    public final Object e(ql qlVar, File file, bo7 bo7Var, rn7 rn7Var, rn7 rn7Var2, t62 t62Var) {
        return this.q.t(qlVar, file, ml6.s(this.r, rn7Var2, rn7Var), this.r, rn7Var, new sw0(this, 6, qlVar), new a02(this, 1, bo7Var), t62Var);
    }

    @Override // defpackage.ru3
    public final Object f(UpdatesDatabase updatesDatabase, bo7 bo7Var, qu3 qu3Var) {
        this.s.getClass();
        Context context = this.a;
        context.getClass();
        bo7Var.getClass();
        aq1 aq1VarU = pb6.u(context, bo7Var);
        return this.q.x(ml6.t(updatesDatabase, bo7Var, this.r, aq1VarU != null ? aq1VarU.d() : null), qu3Var);
    }
}
