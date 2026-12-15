package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class o95 implements Function1 {
    public final /* synthetic */ int x;
    public final String y;
    public final String z;

    public /* synthetic */ o95(String str, int i, String str2) {
        this.x = i;
        this.y = str;
        this.z = str2;
    }

    public final Object invoke(Object obj) {
        int i = this.x;
        String str = this.z;
        String str2 = this.y;
        hp6 hp6Var = (hp6) obj;
        switch (i) {
            case 0:
                hp6Var.getClass();
                lb3 lb3Var = q95.b;
                hp6Var.a(str2, new lb3[]{lb3Var});
                lb3 lb3Var2 = q95.a;
                hp6Var.a(str, new lb3[]{lb3Var, lb3Var, lb3Var2, lb3Var2});
                hp6Var.c(str2, new lb3[]{lb3Var2});
                break;
            case 1:
                hp6Var.getClass();
                lb3 lb3Var3 = q95.b;
                hp6Var.a(str2, new lb3[]{lb3Var3});
                hp6Var.a(str, new lb3[]{lb3Var3, lb3Var3, lb3Var3});
                hp6Var.c(str2, new lb3[]{lb3Var3});
                break;
            case 2:
                hp6Var.getClass();
                lb3 lb3Var4 = q95.b;
                hp6Var.a(str2, new lb3[]{lb3Var4});
                lb3 lb3Var5 = q95.c;
                lb3 lb3Var6 = q95.a;
                hp6Var.a(str, new lb3[]{lb3Var4, lb3Var4, lb3Var5, lb3Var6});
                hp6Var.c(str2, new lb3[]{lb3Var6});
                break;
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                hp6Var.getClass();
                lb3 lb3Var7 = q95.b;
                hp6Var.a(str2, new lb3[]{lb3Var7});
                lb3 lb3Var8 = q95.c;
                hp6Var.a(str2, new lb3[]{lb3Var8});
                lb3 lb3Var9 = q95.a;
                hp6Var.a(str, new lb3[]{lb3Var7, lb3Var8, lb3Var8, lb3Var9});
                hp6Var.c(str2, new lb3[]{lb3Var9});
                break;
            case 4:
                hp6Var.getClass();
                lb3 lb3Var10 = q95.c;
                hp6Var.a(str2, new lb3[]{lb3Var10});
                hp6Var.c(str, new lb3[]{q95.b, lb3Var10});
                break;
            default:
                hp6Var.getClass();
                hp6Var.a(str2, new lb3[]{q95.a});
                hp6Var.c(str, new lb3[]{q95.b, q95.c});
                break;
        }
        return Unit.INSTANCE;
    }
}
