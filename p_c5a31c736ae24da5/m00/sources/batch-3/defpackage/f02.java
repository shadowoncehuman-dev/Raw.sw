package defpackage;

import expo.modules.notifications.R;
import expo.modules.notifications.service.NotificationsService;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class f02 implements Function1 {
    public final /* synthetic */ int x;
    public final /* synthetic */ g02 y;

    public /* synthetic */ f02(g02 g02Var, int i) {
        this.x = i;
        this.y = g02Var;
    }

    public final Object invoke(Object obj) {
        int i = this.x;
        g02 g02Var = this.y;
        switch (i) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                Object[] objArr = (Object[]) obj;
                objArr.getClass();
                Object obj2 = objArr[0];
                String strB = (String) objArr[1];
                String str = (String) obj2;
                Map map = g02.a;
                if (!t73.d(strB, "dark") && !t73.d(strB, "light")) {
                    strB = g02Var.b();
                }
                return g02Var.a(t73.d(strB, "dark") ? R.style.Theme_Material3_Dark : R.style.Theme_Material3_Light, str);
            default:
                Object[] objArr2 = (Object[]) obj;
                objArr2.getClass();
                Object obj3 = objArr2[0];
                String strB2 = (String) objArr2[1];
                String str2 = (String) obj3;
                Map map2 = g02.a;
                if (!t73.d(strB2, "dark") && !t73.d(strB2, "light")) {
                    strB2 = g02Var.b();
                }
                return g02Var.a(t73.d(strB2, "dark") ? R.style.Theme_Material3_DynamicColors_Dark : R.style.Theme_Material3_DynamicColors_Light, str2);
        }
    }
}
