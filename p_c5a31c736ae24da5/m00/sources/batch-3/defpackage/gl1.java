package defpackage;

import expo.modules.filesystem.legacy.DownloadOptionsLegacy;
import expo.modules.filesystem.legacy.SessionType;
import expo.modules.kotlin.records.Field;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class gl1 implements dz4 {
    public static final zy4 a;

    static {
        gl1 gl1Var = new gl1();
        er1 er1Var = er1.x;
        s58[] s58VarArr = {new s58(by4.class, 24, er1Var)};
        s58[] s58VarArr2 = {new s58(Field.class, 24, er1Var)};
        fz4 fz4Var = kz4.k;
        mz4 mz4Var = mz4.x;
        cz4 cz4Var = new cz4("md5", mz4Var, s58VarArr2, fz4Var, 0, gl1Var);
        cz4 cz4Var2 = new cz4("cache", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.l, 1, gl1Var);
        s58[] s58VarArr3 = {new s58(Field.class, 24, er1Var)};
        fz4 fz4Var2 = kz4.i;
        a = new zy4(DownloadOptionsLegacy.class, s58VarArr, new cz4[]{cz4Var, cz4Var2, new cz4("headers", mz4Var, s58VarArr3, kz4.b(Map.class, true, hl0.T(fz4Var2, fz4Var2)), 2, gl1Var), new cz4("sessionType", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.a(SessionType.class, false, null), 3, gl1Var)}, new ta4[]{new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2)});
    }

    public final Object __pika$PropertyGet(Object obj, int i) {
        if (i == 0) {
            obj.getClass();
            return Boolean.valueOf(((DownloadOptionsLegacy) obj).getMd5());
        }
        if (i == 1) {
            obj.getClass();
            return ((DownloadOptionsLegacy) obj).getCache();
        }
        if (i == 2) {
            obj.getClass();
            return ((DownloadOptionsLegacy) obj).getHeaders();
        }
        if (i == 3) {
            obj.getClass();
            return ((DownloadOptionsLegacy) obj).getSessionType();
        }
        jf4.k(String.valueOf(i));
        return null;
    }

    public final void __pika$PropertySet(Object obj, int i, Object obj2) {
        if (i == 0) {
            obj2.getClass();
            ((DownloadOptionsLegacy) obj).md5 = ((Boolean) obj2).booleanValue();
        } else if (i == 1) {
            ((DownloadOptionsLegacy) obj).cache = (Boolean) obj2;
        } else if (i == 2) {
            ((DownloadOptionsLegacy) obj).headers = (Map) obj2;
        } else {
            if (i != 3) {
                jf4.k(String.valueOf(i));
                return;
            }
            obj2.getClass();
            ((DownloadOptionsLegacy) obj).sessionType = (SessionType) obj2;
        }
    }
}
