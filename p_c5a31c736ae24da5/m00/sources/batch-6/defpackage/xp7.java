package defpackage;

import expo.modules.filesystem.UploadTaskResult;
import expo.modules.kotlin.records.Field;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class xp7 implements dz4 {
    public static final zy4 a;

    static {
        xp7 xp7Var = new xp7();
        er1 er1Var = er1.x;
        s58[] s58VarArr = {new s58(by4.class, 24, er1Var)};
        s58[] s58VarArr2 = {new s58(Field.class, 24, er1Var)};
        fz4 fz4Var = kz4.i;
        mz4 mz4Var = mz4.x;
        a = new zy4(UploadTaskResult.class, s58VarArr, new cz4[]{new cz4("body", mz4Var, s58VarArr2, fz4Var, 0, xp7Var), new cz4("status", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.a, 1, xp7Var), new cz4("headers", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.b(Map.class, false, hl0.T(new hz4[]{fz4Var, fz4Var})), 2, xp7Var)}, un2.c);
    }

    public final Object __pika$PropertyGet(Object obj, int i) {
        if (i == 0) {
            obj.getClass();
            return ((UploadTaskResult) obj).getBody();
        }
        if (i == 1) {
            obj.getClass();
            return Integer.valueOf(((UploadTaskResult) obj).getStatus());
        }
        if (i == 2) {
            obj.getClass();
            return ((UploadTaskResult) obj).getHeaders();
        }
        jf4.k(String.valueOf(i));
        return null;
    }

    public final void __pika$PropertySet(Object obj, int i, Object obj2) {
        if (i == 0) {
            obj2.getClass();
            ((UploadTaskResult) obj).setBody((String) obj2);
        } else if (i == 1) {
            obj2.getClass();
            ((UploadTaskResult) obj).setStatus(((Integer) obj2).intValue());
        } else if (i != 2) {
            jf4.k(String.valueOf(i));
        } else {
            obj2.getClass();
            ((UploadTaskResult) obj).setHeaders((Map) obj2);
        }
    }
}
