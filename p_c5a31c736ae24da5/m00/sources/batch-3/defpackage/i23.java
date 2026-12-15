package defpackage;

import expo.modules.image.records.ImageSource;
import expo.modules.kotlin.records.Field;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class i23 implements dz4 {
    public static final zy4 a;

    static {
        i23 i23Var = new i23();
        er1 er1Var = er1.x;
        s58[] s58VarArr = {new s58(by4.class, 24, er1Var)};
        s58[] s58VarArr2 = {new s58(Field.class, 24, er1Var)};
        fz4 fz4Var = kz4.i;
        mz4 mz4Var = mz4.x;
        cz4 cz4Var = new cz4("url", mz4Var, s58VarArr2, fz4Var, 0, i23Var);
        s58[] s58VarArr3 = {new s58(Field.class, 24, er1Var)};
        fz4 fz4Var2 = kz4.a;
        a = new zy4(ImageSource.class, s58VarArr, new cz4[]{cz4Var, new cz4("width", mz4Var, s58VarArr3, fz4Var2, 1, i23Var), new cz4("height", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, fz4Var2, 2, i23Var), new cz4("mediaType", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.j, 3, i23Var), new cz4("isAnimated", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.k, 4, i23Var)}, new ta4[]{new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2)});
    }

    public final Object __pika$PropertyGet(Object obj, int i) {
        if (i == 0) {
            obj.getClass();
            return ((ImageSource) obj).getUrl();
        }
        if (i == 1) {
            obj.getClass();
            return Integer.valueOf(((ImageSource) obj).getWidth());
        }
        if (i == 2) {
            obj.getClass();
            return Integer.valueOf(((ImageSource) obj).getHeight());
        }
        if (i == 3) {
            obj.getClass();
            return ((ImageSource) obj).getMediaType();
        }
        if (i == 4) {
            obj.getClass();
            return Boolean.valueOf(((ImageSource) obj).isAnimated());
        }
        jf4.k(String.valueOf(i));
        return null;
    }

    public final void __pika$PropertySet(Object obj, int i, Object obj2) {
        if (i == 0) {
            obj2.getClass();
            ((ImageSource) obj).url = (String) obj2;
            return;
        }
        if (i == 1) {
            obj2.getClass();
            ((ImageSource) obj).width = ((Integer) obj2).intValue();
            return;
        }
        if (i == 2) {
            obj2.getClass();
            ((ImageSource) obj).height = ((Integer) obj2).intValue();
        } else if (i == 3) {
            ((ImageSource) obj).mediaType = (String) obj2;
        } else {
            if (i != 4) {
                jf4.k(String.valueOf(i));
                return;
            }
            obj2.getClass();
            ((ImageSource) obj).isAnimated = ((Boolean) obj2).booleanValue();
        }
    }
}
