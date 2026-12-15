package defpackage;

import expo.modules.image.records.ImageLoadOptions;
import expo.modules.kotlin.records.Field;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class g03 implements dz4 {
    public static final zy4 a;

    static {
        g03 g03Var = new g03();
        er1 er1Var = er1.x;
        s58[] s58VarArr = {new s58(by4.class, 24, er1Var)};
        s58[] s58VarArr2 = {new s58(Field.class, 24, er1Var)};
        fz4 fz4Var = kz4.a;
        mz4 mz4Var = mz4.x;
        a = new zy4(ImageLoadOptions.class, s58VarArr, new cz4[]{new cz4("maxWidth", mz4Var, s58VarArr2, fz4Var, 0, g03Var), new cz4("maxHeight", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, fz4Var, 1, g03Var), new cz4("tintColor", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.b, 2, g03Var)}, new ta4[]{new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2)});
    }

    public final Object __pika$PropertyGet(Object obj, int i) {
        if (i == 0) {
            obj.getClass();
            return Integer.valueOf(((ImageLoadOptions) obj).getMaxWidth());
        }
        if (i == 1) {
            obj.getClass();
            return Integer.valueOf(((ImageLoadOptions) obj).getMaxHeight());
        }
        if (i == 2) {
            obj.getClass();
            return ((ImageLoadOptions) obj).getTintColor();
        }
        jf4.k(String.valueOf(i));
        return null;
    }

    public final void __pika$PropertySet(Object obj, int i, Object obj2) {
        if (i == 0) {
            obj2.getClass();
            ((ImageLoadOptions) obj).maxWidth = ((Integer) obj2).intValue();
        } else if (i == 1) {
            obj2.getClass();
            ((ImageLoadOptions) obj).maxHeight = ((Integer) obj2).intValue();
        } else if (i != 2) {
            jf4.k(String.valueOf(i));
        } else {
            ((ImageLoadOptions) obj).tintColor = (Integer) obj2;
        }
    }
}
