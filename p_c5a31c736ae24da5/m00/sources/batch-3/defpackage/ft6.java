package defpackage;

import android.net.Uri;
import expo.modules.image.records.SourceMap;
import expo.modules.kotlin.records.Field;
import expo.modules.notifications.service.NotificationsService;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ft6 implements dz4 {
    public static final zy4 a;

    static {
        ft6 ft6Var = new ft6();
        er1 er1Var = er1.x;
        s58[] s58VarArr = {new s58(by4.class, 24, er1Var)};
        s58[] s58VarArr2 = {new s58(Field.class, 24, er1Var)};
        fz4 fz4Var = kz4.j;
        mz4 mz4Var = mz4.x;
        cz4 cz4Var = new cz4("uri", mz4Var, s58VarArr2, fz4Var, 0, ft6Var);
        s58[] s58VarArr3 = {new s58(Field.class, 24, er1Var)};
        fz4 fz4Var2 = kz4.a;
        cz4 cz4Var2 = new cz4("width", mz4Var, s58VarArr3, fz4Var2, 1, ft6Var);
        cz4 cz4Var3 = new cz4("height", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, fz4Var2, 2, ft6Var);
        cz4 cz4Var4 = new cz4("scale", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.g, 3, ft6Var);
        s58[] s58VarArr4 = {new s58(Field.class, 24, er1Var)};
        fz4 fz4Var3 = kz4.i;
        a = new zy4(SourceMap.class, s58VarArr, new cz4[]{cz4Var, cz4Var2, cz4Var3, cz4Var4, new cz4("headers", mz4Var, s58VarArr4, kz4.b(Map.class, true, hl0.T(fz4Var3, fz4Var3)), 4, ft6Var), new cz4("cacheKey", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, fz4Var, 5, ft6Var), new cz4("parsedUri", mz4.y, un2.b, kz4.a(Uri.class, true, null), 6, ft6Var)}, new ta4[]{new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2)});
    }

    public final Object __pika$PropertyGet(Object obj, int i) {
        switch (i) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                obj.getClass();
                return ((SourceMap) obj).getUri();
            case NotificationsService.ERROR_CODE /* 1 */:
                obj.getClass();
                return Integer.valueOf(((SourceMap) obj).getWidth());
            case 2:
                obj.getClass();
                return Integer.valueOf(((SourceMap) obj).getHeight());
            case 3:
                obj.getClass();
                return Double.valueOf(((SourceMap) obj).getScale());
            case 4:
                obj.getClass();
                return ((SourceMap) obj).getHeaders();
            case 5:
                obj.getClass();
                return ((SourceMap) obj).getCacheKey();
            case 6:
                obj.getClass();
                return ((SourceMap) obj).parsedUri;
            default:
                jf4.k(String.valueOf(i));
                return null;
        }
    }

    public final void __pika$PropertySet(Object obj, int i, Object obj2) {
        switch (i) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                ((SourceMap) obj).uri = (String) obj2;
                break;
            case NotificationsService.ERROR_CODE /* 1 */:
                obj2.getClass();
                ((SourceMap) obj).width = ((Integer) obj2).intValue();
                break;
            case 2:
                obj2.getClass();
                ((SourceMap) obj).height = ((Integer) obj2).intValue();
                break;
            case 3:
                obj2.getClass();
                ((SourceMap) obj).scale = ((Double) obj2).doubleValue();
                break;
            case 4:
                ((SourceMap) obj).headers = (Map) obj2;
                break;
            case 5:
                ((SourceMap) obj).cacheKey = (String) obj2;
                break;
            case 6:
                ((SourceMap) obj).parsedUri = (Uri) obj2;
                break;
            default:
                jf4.k(String.valueOf(i));
                break;
        }
    }
}
