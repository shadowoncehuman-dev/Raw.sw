package expo.modules.updates;

import android.net.Uri;
import defpackage.hl0;
import defpackage.s58;
import expo.modules.kotlin.records.Field;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a implements dz4 {
    public static final zy4 a;

    static {
        a aVar = new a();
        er1 er1Var = er1.x;
        s58[] s58VarArr = {new s58(by4.class, 24, er1Var)};
        s58[] s58VarArr2 = {new s58(Field.class, 24, er1Var)};
        fz4 fz4VarA = kz4.a(Uri.class, false, null);
        mz4 mz4Var = mz4.x;
        cz4 cz4Var = new cz4("updateUrl", mz4Var, s58VarArr2, fz4VarA, 0, aVar);
        s58[] s58VarArr3 = {new s58(Field.class, 24, er1Var)};
        fz4 fz4Var = kz4.i;
        a = new zy4(UpdatesModule.UpdatesConfigurationOverrideParam.class, s58VarArr, new cz4[]{cz4Var, new cz4("requestHeaders", mz4Var, s58VarArr3, kz4.b(Map.class, false, hl0.T(fz4Var, fz4Var)), 1, aVar)}, new ta4[]{new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2)});
    }

    public final Object __pika$PropertyGet(Object obj, int i) {
        if (i == 0) {
            obj.getClass();
            return ((UpdatesModule.UpdatesConfigurationOverrideParam) obj).getUpdateUrl();
        }
        if (i == 1) {
            obj.getClass();
            return ((UpdatesModule.UpdatesConfigurationOverrideParam) obj).getRequestHeaders();
        }
        jf4.k(String.valueOf(i));
        return null;
    }

    public final void __pika$PropertySet(Object obj, int i, Object obj2) {
        if (i == 0) {
            obj2.getClass();
            ((UpdatesModule.UpdatesConfigurationOverrideParam) obj).updateUrl = (Uri) obj2;
        } else {
            if (i != 1) {
                jf4.k(String.valueOf(i));
                return;
            }
            obj2.getClass();
            ((UpdatesModule.UpdatesConfigurationOverrideParam) obj).requestHeaders = (Map) obj2;
        }
    }
}
