package defpackage;

import expo.modules.filesystem.legacy.EncodingType;
import expo.modules.filesystem.legacy.ReadingOptions;
import expo.modules.kotlin.records.Field;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class jv5 implements dz4 {
    public static final zy4 a;

    static {
        jv5 jv5Var = new jv5();
        er1 er1Var = er1.x;
        s58[] s58VarArr = {new s58(by4.class, 24, er1Var)};
        s58[] s58VarArr2 = {new s58(Field.class, 24, er1Var)};
        fz4 fz4VarA = kz4.a(EncodingType.class, false, null);
        mz4 mz4Var = mz4.x;
        cz4 cz4Var = new cz4("encoding", mz4Var, s58VarArr2, fz4VarA, 0, jv5Var);
        s58[] s58VarArr3 = {new s58(Field.class, 24, er1Var)};
        fz4 fz4Var = kz4.b;
        a = new zy4(ReadingOptions.class, s58VarArr, new cz4[]{cz4Var, new cz4("position", mz4Var, s58VarArr3, fz4Var, 1, jv5Var), new cz4("length", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, fz4Var, 2, jv5Var)}, new ta4[]{new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2)});
    }

    public final Object __pika$PropertyGet(Object obj, int i) {
        if (i == 0) {
            obj.getClass();
            return ((ReadingOptions) obj).getEncoding();
        }
        if (i == 1) {
            obj.getClass();
            return ((ReadingOptions) obj).getPosition();
        }
        if (i == 2) {
            obj.getClass();
            return ((ReadingOptions) obj).getLength();
        }
        jf4.k(String.valueOf(i));
        return null;
    }

    public final void __pika$PropertySet(Object obj, int i, Object obj2) {
        if (i == 0) {
            obj2.getClass();
            ((ReadingOptions) obj).encoding = (EncodingType) obj2;
        } else if (i == 1) {
            ((ReadingOptions) obj).position = (Integer) obj2;
        } else if (i != 2) {
            jf4.k(String.valueOf(i));
        } else {
            ((ReadingOptions) obj).length = (Integer) obj2;
        }
    }
}
