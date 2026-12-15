package defpackage;

import expo.modules.filesystem.legacy.InfoOptionsLegacy;
import expo.modules.kotlin.records.Field;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class t43 implements dz4 {
    public static final zy4 a;

    static {
        t43 t43Var = new t43();
        er1 er1Var = er1.x;
        a = new zy4(InfoOptionsLegacy.class, new s58[]{new s58(by4.class, 24, er1Var)}, new cz4[]{new cz4("md5", mz4.x, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.l, 0, t43Var)}, new ta4[]{new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2)});
    }

    public final Object __pika$PropertyGet(Object obj, int i) {
        if (i == 0) {
            obj.getClass();
            return ((InfoOptionsLegacy) obj).getMd5();
        }
        jf4.k(String.valueOf(i));
        return null;
    }

    public final void __pika$PropertySet(Object obj, int i, Object obj2) {
        if (i != 0) {
            jf4.k(String.valueOf(i));
        } else {
            ((InfoOptionsLegacy) obj).md5 = (Boolean) obj2;
        }
    }
}
