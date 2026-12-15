package defpackage;

import expo.modules.imagemanipulator.CropRect;
import expo.modules.kotlin.records.Field;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class by0 implements dz4 {
    public static final zy4 a;

    static {
        by0 by0Var = new by0();
        er1 er1Var = er1.x;
        s58[] s58VarArr = {new s58(by4.class, 24, er1Var)};
        s58[] s58VarArr2 = {new s58(Field.class, 24, er1Var)};
        fz4 fz4Var = kz4.g;
        mz4 mz4Var = mz4.x;
        a = new zy4(CropRect.class, s58VarArr, new cz4[]{new cz4("originX", mz4Var, s58VarArr2, fz4Var, 0, by0Var), new cz4("originY", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, fz4Var, 1, by0Var), new cz4("width", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, fz4Var, 2, by0Var), new cz4("height", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, fz4Var, 3, by0Var)}, un2.c);
    }

    public final Object __pika$PropertyGet(Object obj, int i) {
        if (i == 0) {
            obj.getClass();
            return Double.valueOf(((CropRect) obj).getOriginX());
        }
        if (i == 1) {
            obj.getClass();
            return Double.valueOf(((CropRect) obj).getOriginY());
        }
        if (i == 2) {
            obj.getClass();
            return Double.valueOf(((CropRect) obj).getWidth());
        }
        if (i == 3) {
            obj.getClass();
            return Double.valueOf(((CropRect) obj).getHeight());
        }
        jf4.k(String.valueOf(i));
        return null;
    }

    public final void __pika$PropertySet(Object obj, int i, Object obj2) {
        if (i == 0) {
            obj2.getClass();
            ((CropRect) obj).originX = ((Double) obj2).doubleValue();
            return;
        }
        if (i == 1) {
            obj2.getClass();
            ((CropRect) obj).originY = ((Double) obj2).doubleValue();
        } else if (i == 2) {
            obj2.getClass();
            ((CropRect) obj).width = ((Double) obj2).doubleValue();
        } else {
            if (i != 3) {
                jf4.k(String.valueOf(i));
                return;
            }
            obj2.getClass();
            ((CropRect) obj).height = ((Double) obj2).doubleValue();
        }
    }
}
