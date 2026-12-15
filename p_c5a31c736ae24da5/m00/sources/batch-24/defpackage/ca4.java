package defpackage;

import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ca4 implements pj2 {
    public final ea4 x;
    public final boolean y;
    public final if5 z;

    public ca4(ea4 ea4Var, boolean z, if5 if5Var) {
        this.x = ea4Var;
        this.y = z;
        this.z = if5Var;
    }

    @Override // defpackage.pj2
    public final Object invoke() {
        List listB1;
        ea4 ea4Var = this.x;
        yh yhVar = ea4Var.a;
        jg5 jg5VarA = ea4Var.a((f51) yhVar.c);
        if (jg5VarA != null) {
            df1 df1Var = (df1) yhVar.a;
            boolean z = this.y;
            if5 if5Var = this.z;
            listB1 = z ? gl0.b1(((kc) df1Var.e).f(jg5VarA, if5Var)) : gl0.b1(((kc) df1Var.e).k(jg5VarA, if5Var));
        } else {
            listB1 = null;
        }
        return listB1 == null ? dr1.x : listB1;
    }
}
