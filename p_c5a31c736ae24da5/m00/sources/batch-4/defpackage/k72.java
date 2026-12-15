package defpackage;

import expo.modules.filesystem.legacy.FileSystemUploadOptions;
import expo.modules.filesystem.legacy.FileSystemUploadType;
import expo.modules.filesystem.legacy.HttpMethod;
import expo.modules.filesystem.legacy.SessionType;
import expo.modules.kotlin.records.Field;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class k72 implements dz4 {
    public static final zy4 a;

    static {
        k72 k72Var = new k72();
        er1 er1Var = er1.x;
        s58[] s58VarArr = {new s58(by4.class, 24, er1Var)};
        s58[] s58VarArr2 = {new s58(Field.class, 24, er1Var)};
        fz4 fz4Var = kz4.i;
        ez4 ez4VarB = kz4.b(Map.class, true, hl0.T(new hz4[]{fz4Var, fz4Var}));
        mz4 mz4Var = mz4.x;
        cz4 cz4Var = new cz4("headers", mz4Var, s58VarArr2, ez4VarB, 0, k72Var);
        cz4 cz4Var2 = new cz4("httpMethod", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.a(HttpMethod.class, false, null), 1, k72Var);
        cz4 cz4Var3 = new cz4("sessionType", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.a(SessionType.class, false, null), 2, k72Var);
        cz4 cz4Var4 = new cz4("uploadType", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.a(FileSystemUploadType.class, false, null), 3, k72Var);
        s58[] s58VarArr3 = {new s58(Field.class, 24, er1Var)};
        fz4 fz4Var2 = kz4.j;
        a = new zy4(FileSystemUploadOptions.class, s58VarArr, new cz4[]{cz4Var, cz4Var2, cz4Var3, cz4Var4, new cz4("fieldName", mz4Var, s58VarArr3, fz4Var2, 4, k72Var), new cz4("mimeType", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, fz4Var2, 5, k72Var), new cz4("parameters", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.b(Map.class, true, hl0.T(new hz4[]{fz4Var, fz4Var})), 6, k72Var)}, new ta4[]{new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2)});
    }

    public final Object __pika$PropertyGet(Object obj, int i) {
        switch (i) {
            case 0:
                obj.getClass();
                return ((FileSystemUploadOptions) obj).getHeaders();
            case 1:
                obj.getClass();
                return ((FileSystemUploadOptions) obj).getHttpMethod();
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                obj.getClass();
                return ((FileSystemUploadOptions) obj).getSessionType();
            case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                obj.getClass();
                return ((FileSystemUploadOptions) obj).getUploadType();
            case ma5.LONG_FIELD_NUMBER /* 4 */:
                obj.getClass();
                return ((FileSystemUploadOptions) obj).getFieldName();
            case ma5.STRING_FIELD_NUMBER /* 5 */:
                obj.getClass();
                return ((FileSystemUploadOptions) obj).getMimeType();
            case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                obj.getClass();
                return ((FileSystemUploadOptions) obj).getParameters();
            default:
                jf4.k(String.valueOf(i));
                return null;
        }
    }

    public final void __pika$PropertySet(Object obj, int i, Object obj2) {
        switch (i) {
            case 0:
                ((FileSystemUploadOptions) obj).headers = (Map) obj2;
                break;
            case 1:
                obj2.getClass();
                ((FileSystemUploadOptions) obj).httpMethod = (HttpMethod) obj2;
                break;
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                obj2.getClass();
                ((FileSystemUploadOptions) obj).sessionType = (SessionType) obj2;
                break;
            case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                obj2.getClass();
                ((FileSystemUploadOptions) obj).uploadType = (FileSystemUploadType) obj2;
                break;
            case ma5.LONG_FIELD_NUMBER /* 4 */:
                ((FileSystemUploadOptions) obj).fieldName = (String) obj2;
                break;
            case ma5.STRING_FIELD_NUMBER /* 5 */:
                ((FileSystemUploadOptions) obj).mimeType = (String) obj2;
                break;
            case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                ((FileSystemUploadOptions) obj).parameters = (Map) obj2;
                break;
            default:
                jf4.k(String.valueOf(i));
                break;
        }
    }
}
