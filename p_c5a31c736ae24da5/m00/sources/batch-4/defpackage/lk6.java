package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class lk6 implements Function1 {
    public final /* synthetic */ int x;
    public final /* synthetic */ mk6 y;
    public final /* synthetic */ w76 z;

    public /* synthetic */ lk6(mk6 mk6Var, w76 w76Var, int i) {
        this.x = i;
        this.y = mk6Var;
        this.z = w76Var;
    }

    public final Object invoke(Object obj) {
        int i = this.x;
        w76 w76Var = this.z;
        mk6 mk6Var = this.y;
        ok okVar = (ok) obj;
        switch (i) {
            case 0:
                okVar.getClass();
                mk6Var.c(w76Var, okVar);
                break;
            case 1:
                okVar.getClass();
                mk6Var.a(w76Var, okVar);
                break;
            default:
                okVar.getClass();
                mk6Var.b(w76Var, okVar);
                break;
        }
        return Unit.INSTANCE;
    }
}
