package defpackage;

import expo.modules.imagemanipulator.ImageLoadOptions;
import expo.modules.kotlin.records.Field;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class f03 implements dz4 {
    public static final zy4 a;

    static {
        f03 f03Var = new f03();
        int i = 24;
        er1 er1Var = er1.x;
        s58[] s58VarArr = {new s58(by4.class, i, er1Var)};
        Class<Field> cls = Field.class;
        s58[] s58VarArr2 = {new s58(cls, i, er1Var)};
        fz4 fz4Var = kz4.b;
        mz4 mz4Var = mz4.x;
        a = new zy4(ImageLoadOptions.class, s58VarArr, new cz4[]{new cz4("maxWidth", mz4Var, s58VarArr2, fz4Var, 0, f03Var), new cz4("maxHeight", mz4Var, new s58[]{new s58(cls, i, er1Var)}, fz4Var, 1, f03Var)}, un2.c);
    }

    public final Object __pika$PropertyGet(Object obj, int i) {
        if (i == 0) {
            obj.getClass();
            return ((ImageLoadOptions) obj).getMaxWidth();
        }
        if (i == 1) {
            obj.getClass();
            return ((ImageLoadOptions) obj).getMaxHeight();
        }
        jf4.k(String.valueOf(i));
        return null;
    }

    public final void __pika$PropertySet(Object obj, int i, Object obj2) {
        if (i == 0) {
            ((ImageLoadOptions) obj).maxWidth = (Integer) obj2;
        } else if (i != 1) {
            jf4.k(String.valueOf(i));
        } else {
            ((ImageLoadOptions) obj).maxHeight = (Integer) obj2;
        }
    }
}
