package defpackage;

import expo.modules.filesystem.legacy.EncodingType;
import expo.modules.filesystem.legacy.WritingOptions;
import expo.modules.kotlin.records.Field;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class x68 implements dz4 {
    public static final zy4 a;

    static {
        x68 x68Var = new x68();
        er1 er1Var = er1.x;
        s58[] s58VarArr = {new s58(by4.class, 24, er1Var)};
        s58[] s58VarArr2 = {new s58(Field.class, 24, er1Var)};
        fz4 fz4VarA = kz4.a(EncodingType.class, false, null);
        mz4 mz4Var = mz4.x;
        a = new zy4(WritingOptions.class, s58VarArr, new cz4[]{new cz4("encoding", mz4Var, s58VarArr2, fz4VarA, 0, x68Var), new cz4("append", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.k, 1, x68Var)}, new ta4[]{new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2)});
    }

    public final Object __pika$PropertyGet(Object obj, int i) {
        if (i == 0) {
            obj.getClass();
            return ((WritingOptions) obj).getEncoding();
        }
        if (i == 1) {
            obj.getClass();
            return Boolean.valueOf(((WritingOptions) obj).getAppend());
        }
        jf4.k(String.valueOf(i));
        return null;
    }

    public final void __pika$PropertySet(Object obj, int i, Object obj2) {
        if (i == 0) {
            obj2.getClass();
            ((WritingOptions) obj).encoding = (EncodingType) obj2;
        } else {
            if (i != 1) {
                jf4.k(String.valueOf(i));
                return;
            }
            obj2.getClass();
            ((WritingOptions) obj).append = ((Boolean) obj2).booleanValue();
        }
    }
}
