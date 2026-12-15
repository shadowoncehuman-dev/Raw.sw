package defpackage;

import expo.modules.filesystem.DownloadOptions;
import expo.modules.kotlin.records.Field;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class fl1 implements dz4 {
    public static final zy4 a;

    static {
        fl1 fl1Var = new fl1();
        er1 er1Var = er1.x;
        s58[] s58VarArr = {new s58(by4.class, 24, er1Var)};
        s58[] s58VarArr2 = {new s58(Field.class, 24, er1Var)};
        fz4 fz4Var = kz4.i;
        ez4 ez4VarB = kz4.b(Map.class, false, hl0.T(fz4Var, fz4Var));
        mz4 mz4Var = mz4.x;
        a = new zy4(DownloadOptions.class, s58VarArr, new cz4[]{new cz4("headers", mz4Var, s58VarArr2, ez4VarB, 0, fl1Var), new cz4("idempotent", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.k, 1, fl1Var)}, new ta4[]{new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2)});
    }

    public final Object __pika$PropertyGet(Object obj, int i) {
        if (i == 0) {
            obj.getClass();
            return ((DownloadOptions) obj).getHeaders();
        }
        if (i == 1) {
            obj.getClass();
            return Boolean.valueOf(((DownloadOptions) obj).getIdempotent());
        }
        jf4.k(String.valueOf(i));
        return null;
    }

    public final void __pika$PropertySet(Object obj, int i, Object obj2) {
        if (i == 0) {
            obj2.getClass();
            ((DownloadOptions) obj).headers = (Map) obj2;
        } else {
            if (i != 1) {
                jf4.k(String.valueOf(i));
                return;
            }
            obj2.getClass();
            ((DownloadOptions) obj).idempotent = ((Boolean) obj2).booleanValue();
        }
    }
}
