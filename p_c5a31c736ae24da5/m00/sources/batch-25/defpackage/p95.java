package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class p95 implements Function1 {
    public final /* synthetic */ int x;
    public final String y;

    public /* synthetic */ p95(String str, int i) {
        this.x = i;
        this.y = str;
    }

    public final Object invoke(Object obj) {
        int i = this.x;
        String str = this.y;
        hp6 hp6Var = (hp6) obj;
        switch (i) {
            case 0:
                hp6Var.getClass();
                hp6Var.c(str, new lb3[]{q95.b});
                break;
            case 1:
                hp6Var.getClass();
                lb3 lb3Var = q95.b;
                hp6Var.c(str, new lb3[]{lb3Var, lb3Var});
                break;
            case 2:
                hp6Var.getClass();
                lb3 lb3Var2 = q95.b;
                hp6Var.a(str, new lb3[]{lb3Var2, lb3Var2});
                break;
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                hp6Var.getClass();
                hp6Var.a(str, new lb3[]{q95.b});
                break;
            case 4:
                hp6Var.getClass();
                hp6Var.a(str, new lb3[]{q95.b});
                break;
            case 5:
                hp6Var.getClass();
                hp6Var.c(str, new lb3[]{q95.b});
                break;
            default:
                hp6Var.getClass();
                hp6Var.c(str, new lb3[]{q95.b});
                break;
        }
        return Unit.INSTANCE;
    }
}
