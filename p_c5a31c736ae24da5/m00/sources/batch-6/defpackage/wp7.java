package defpackage;

import expo.modules.filesystem.UploadTaskOptions;
import expo.modules.filesystem.UploadType;
import expo.modules.kotlin.records.Field;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class wp7 implements dz4 {
    public static final zy4 a;

    static {
        wp7 wp7Var = new wp7();
        er1 er1Var = er1.x;
        s58[] s58VarArr = {new s58(by4.class, 24, er1Var)};
        s58[] s58VarArr2 = {new s58(Field.class, 24, er1Var)};
        fz4 fz4Var = kz4.i;
        ez4 ez4VarB = kz4.b(Map.class, true, hl0.T(new hz4[]{fz4Var, fz4Var}));
        mz4 mz4Var = mz4.x;
        cz4 cz4Var = new cz4("headers", mz4Var, s58VarArr2, ez4VarB, 0, wp7Var);
        cz4 cz4Var2 = new cz4("httpMethod", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, fz4Var, 1, wp7Var);
        cz4 cz4Var3 = new cz4("uploadType", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.a(UploadType.class, false, null), 2, wp7Var);
        s58[] s58VarArr3 = {new s58(Field.class, 24, er1Var)};
        fz4 fz4Var2 = kz4.j;
        a = new zy4(UploadTaskOptions.class, s58VarArr, new cz4[]{cz4Var, cz4Var2, cz4Var3, new cz4("fieldName", mz4Var, s58VarArr3, fz4Var2, 3, wp7Var), new cz4("mimeType", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, fz4Var2, 4, wp7Var), new cz4("parameters", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.b(Map.class, true, hl0.T(new hz4[]{fz4Var, fz4Var})), 5, wp7Var)}, un2.c);
    }

    public final Object __pika$PropertyGet(Object obj, int i) {
        if (i == 0) {
            obj.getClass();
            return ((UploadTaskOptions) obj).getHeaders();
        }
        if (i == 1) {
            obj.getClass();
            return ((UploadTaskOptions) obj).getHttpMethod();
        }
        if (i == 2) {
            obj.getClass();
            return ((UploadTaskOptions) obj).getUploadType();
        }
        if (i == 3) {
            obj.getClass();
            return ((UploadTaskOptions) obj).getFieldName();
        }
        if (i == 4) {
            obj.getClass();
            return ((UploadTaskOptions) obj).getMimeType();
        }
        if (i == 5) {
            obj.getClass();
            return ((UploadTaskOptions) obj).getParameters();
        }
        jf4.k(String.valueOf(i));
        return null;
    }

    public final void __pika$PropertySet(Object obj, int i, Object obj2) {
        if (i == 0) {
            ((UploadTaskOptions) obj).setHeaders((Map) obj2);
            return;
        }
        if (i == 1) {
            obj2.getClass();
            ((UploadTaskOptions) obj).setHttpMethod((String) obj2);
            return;
        }
        if (i == 2) {
            obj2.getClass();
            ((UploadTaskOptions) obj).setUploadType((UploadType) obj2);
        } else {
            if (i == 3) {
                ((UploadTaskOptions) obj).setFieldName((String) obj2);
                return;
            }
            if (i == 4) {
                ((UploadTaskOptions) obj).setMimeType((String) obj2);
            } else if (i == 5) {
                ((UploadTaskOptions) obj).setParameters((Map) obj2);
            } else {
                jf4.k(String.valueOf(i));
            }
        }
    }
}
