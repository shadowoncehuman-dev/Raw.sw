package defpackage;

import expo.modules.imagemanipulator.ImageFormat;
import expo.modules.imagemanipulator.ManipulateOptions;
import expo.modules.kotlin.records.Field;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class y04 implements dz4 {
    public static final zy4 a;

    static {
        y04 y04Var = new y04();
        er1 er1Var = er1.x;
        s58[] s58VarArr = {new s58(by4.class, 24, er1Var)};
        s58[] s58VarArr2 = {new s58(Field.class, 24, er1Var)};
        fz4 fz4Var = kz4.k;
        mz4 mz4Var = mz4.x;
        a = new zy4(ManipulateOptions.class, s58VarArr, new cz4[]{new cz4("base64", mz4Var, s58VarArr2, fz4Var, 0, y04Var), new cz4("compress", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.g, 1, y04Var), new cz4("format", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.a(ImageFormat.class, false, null), 2, y04Var)}, un2.c);
    }

    public final Object __pika$PropertyGet(Object obj, int i) {
        if (i == 0) {
            obj.getClass();
            return Boolean.valueOf(((ManipulateOptions) obj).getBase64());
        }
        if (i == 1) {
            obj.getClass();
            return Double.valueOf(((ManipulateOptions) obj).getCompress());
        }
        if (i == 2) {
            obj.getClass();
            return ((ManipulateOptions) obj).getFormat();
        }
        jf4.k(String.valueOf(i));
        return null;
    }

    public final void __pika$PropertySet(Object obj, int i, Object obj2) {
        if (i == 0) {
            obj2.getClass();
            ((ManipulateOptions) obj).base64 = ((Boolean) obj2).booleanValue();
        } else if (i == 1) {
            obj2.getClass();
            ((ManipulateOptions) obj).compress = ((Double) obj2).doubleValue();
        } else {
            if (i != 2) {
                jf4.k(String.valueOf(i));
                return;
            }
            obj2.getClass();
            ((ManipulateOptions) obj).format = (ImageFormat) obj2;
        }
    }
}
