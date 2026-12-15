package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class re1 implements Function1 {
    public final /* synthetic */ int x;
    public final se1 y;

    public /* synthetic */ re1(se1 se1Var, int i) {
        this.x = i;
        this.y = se1Var;
    }

    public final Object invoke(Object obj) {
        int i = this.x;
        se1 se1Var = this.y;
        switch (i) {
            case 0:
                ei7 ei7Var = (ei7) obj;
                ei7Var.getClass();
                if (ei7Var.c()) {
                    return "*";
                }
                vn3 vn3VarB = ei7Var.b();
                vn3VarB.getClass();
                String strW = se1Var.W(vn3VarB);
                if (ei7Var.a() == fs7.z) {
                    return strW;
                }
                return ei7Var.a() + ' ' + strW;
            default:
                vn3 vn3Var = (vn3) obj;
                vn3Var.getClass();
                return se1Var.W(vn3Var);
        }
    }
}
