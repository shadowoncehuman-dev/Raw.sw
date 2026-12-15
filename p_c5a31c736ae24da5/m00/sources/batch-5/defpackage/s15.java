package defpackage;

import expo.modules.filesystem.PathInfo;
import expo.modules.kotlin.records.Field;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class s15 implements dz4 {
    public static final zy4 a;

    static {
        s15 s15Var = new s15();
        er1 er1Var = er1.x;
        s58[] s58VarArr = {new s58(by4.class, 24, er1Var)};
        s58[] s58VarArr2 = {new s58(Field.class, 24, er1Var)};
        fz4 fz4Var = kz4.k;
        mz4 mz4Var = mz4.x;
        a = new zy4(PathInfo.class, s58VarArr, new cz4[]{new cz4("exists", mz4Var, s58VarArr2, fz4Var, 0, s15Var), new cz4("isDirectory", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.l, 1, s15Var)}, new ta4[]{new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2)});
    }

    public final Object __pika$PropertyGet(Object obj, int i) {
        if (i == 0) {
            obj.getClass();
            return Boolean.valueOf(((PathInfo) obj).getExists());
        }
        if (i == 1) {
            obj.getClass();
            return ((PathInfo) obj).isDirectory();
        }
        jf4.k(String.valueOf(i));
        return null;
    }

    public final void __pika$PropertySet(Object obj, int i, Object obj2) {
        if (i == 0) {
            obj2.getClass();
            ((PathInfo) obj).setExists(((Boolean) obj2).booleanValue());
        } else if (i == 1) {
            ((PathInfo) obj).setDirectory((Boolean) obj2);
        } else {
            jf4.k(String.valueOf(i));
        }
    }
}
