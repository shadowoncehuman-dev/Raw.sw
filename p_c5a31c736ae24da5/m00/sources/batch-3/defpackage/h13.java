package defpackage;

import expo.modules.notifications.service.NotificationsService;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class h13 implements Function2 {
    public final /* synthetic */ int x;
    public final /* synthetic */ n13 y;

    public /* synthetic */ h13(n13 n13Var, int i) {
        this.x = i;
        this.y = n13Var;
    }

    public final Object invoke(Object obj, Object obj2) throws xv1 {
        int i = this.x;
        n13 n13Var = this.y;
        switch (i) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                cd5 cd5Var = (cd5) obj2;
                ((Object[]) obj).getClass();
                cd5Var.getClass();
                p25.e(n13Var.getAppContext().g(), cd5Var, new String[]{"android.permission.CAMERA"});
                return Unit.INSTANCE;
            case NotificationsService.ERROR_CODE /* 1 */:
                cd5 cd5Var2 = (cd5) obj2;
                ((Object[]) obj).getClass();
                cd5Var2.getClass();
                p25.b(n13Var.getAppContext().g(), cd5Var2, new String[]{"android.permission.CAMERA"});
                return Unit.INSTANCE;
            case 2:
                Object[] objArr = (Object[]) obj;
                cd5 cd5Var3 = (cd5) obj2;
                objArr.getClass();
                cd5Var3.getClass();
                boolean zBooleanValue = ((Boolean) objArr[0]).booleanValue();
                p25 p25VarG = n13Var.getAppContext().g();
                if (p25VarG == null) {
                    throw new xv1();
                }
                String[] strArrA = n13.a(n13Var, zBooleanValue);
                ((y25) p25VarG).h(new mq4(cd5Var3, new WeakReference(n13Var.getAppContext().b.f()), n13Var), (String[]) Arrays.copyOf(strArrA, strArrA.length));
                return Unit.INSTANCE;
            default:
                Object[] objArr2 = (Object[]) obj;
                cd5 cd5Var4 = (cd5) obj2;
                objArr2.getClass();
                cd5Var4.getClass();
                boolean zBooleanValue2 = ((Boolean) objArr2[0]).booleanValue();
                p25 p25VarG2 = n13Var.getAppContext().g();
                if (p25VarG2 == null) {
                    throw new xv1();
                }
                String[] strArrA2 = n13.a(n13Var, zBooleanValue2);
                ((y25) p25VarG2).j(new mq4(cd5Var4, new WeakReference(n13Var.getAppContext().b.f()), n13Var), (String[]) Arrays.copyOf(strArrA2, strArrA2.length));
                return Unit.INSTANCE;
        }
    }
}
