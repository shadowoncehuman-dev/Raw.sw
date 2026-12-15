package defpackage;

import expo.modules.splashscreen.SplashScreenOptions;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class xu6 implements Function1 {
    public final /* synthetic */ int x;
    public final /* synthetic */ yu6 y;

    public /* synthetic */ xu6(yu6 yu6Var, int i) {
        this.x = i;
        this.y = yu6Var;
    }

    public final Object invoke(Object obj) {
        int i = this.x;
        yu6 yu6Var = this.y;
        switch (i) {
            case 0:
                ((Object[]) obj).getClass();
                yu6Var.a = true;
                wu6.b = true;
                return Boolean.TRUE;
            case 1:
                ((Object[]) obj).getClass();
                if (!yu6Var.a) {
                    wu6.a = false;
                }
                return Unit.INSTANCE;
            default:
                Object[] objArr = (Object[]) obj;
                objArr.getClass();
                return qj8.q(yu6Var.getAppContext().h, null, null, new aq(9, null, (SplashScreenOptions) objArr[0]), 3);
        }
    }
}
