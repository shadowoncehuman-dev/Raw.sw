package defpackage;

import android.app.Activity;
import android.os.Build;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class me6 implements Function1 {
    public final /* synthetic */ int x;
    public final /* synthetic */ ne6 y;

    public /* synthetic */ me6(ne6 ne6Var, int i) {
        this.x = i;
        this.y = ne6Var;
    }

    public final Object invoke(Object obj) throws vv1 {
        int i = this.x;
        ne6 ne6Var = this.y;
        switch (i) {
            case 0:
                Object[] objArr = (Object[]) obj;
                objArr.getClass();
                cd5 cd5Var = (cd5) objArr[0];
                int i2 = Build.VERSION.SDK_INT;
                if (i2 >= 34) {
                    cd5Var.h(oe6.a);
                } else if (i2 >= 33) {
                    p25.b(ne6Var.getAppContext().g(), cd5Var, new String[]{"android.permission.READ_MEDIA_IMAGES"});
                } else {
                    p25.b(ne6Var.getAppContext().g(), cd5Var, new String[]{"android.permission.READ_EXTERNAL_STORAGE"});
                }
                return Unit.INSTANCE;
            case 1:
                Object[] objArr2 = (Object[]) obj;
                objArr2.getClass();
                cd5 cd5Var2 = (cd5) objArr2[0];
                int i3 = Build.VERSION.SDK_INT;
                if (i3 >= 34) {
                    cd5Var2.h(oe6.a);
                } else if (i3 >= 33) {
                    p25.e(ne6Var.getAppContext().g(), cd5Var2, new String[]{"android.permission.READ_MEDIA_IMAGES"});
                } else {
                    p25.e(ne6Var.getAppContext().g(), cd5Var2, new String[]{"android.permission.READ_EXTERNAL_STORAGE"});
                }
                return Unit.INSTANCE;
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                ((Object[]) obj).getClass();
                Activity activityD = ne6Var.getAppContext().d();
                if (activityD == null) {
                    throw new vv1();
                }
                activityD.getWindow().addFlags(8192);
                return Unit.INSTANCE;
            default:
                ((Object[]) obj).getClass();
                Activity activityD2 = ne6Var.getAppContext().d();
                if (activityD2 == null) {
                    throw new vv1();
                }
                activityD2.getWindow().clearFlags(8192);
                return Unit.INSTANCE;
        }
    }
}
