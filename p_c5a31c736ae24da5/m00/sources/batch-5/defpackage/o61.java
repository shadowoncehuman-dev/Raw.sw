package defpackage;

import expo.modules.crypto.aes.enums.DataFormat;
import expo.modules.crypto.aes.records.DecryptOptions;
import expo.modules.kotlin.records.Field;
import expo.modules.kotlin.types.Either;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class o61 implements dz4 {
    public static final zy4 a;

    static {
        o61 o61Var = new o61();
        er1 er1Var = er1.x;
        s58[] s58VarArr = {new s58(by4.class, 24, er1Var)};
        s58[] s58VarArr2 = {new s58(Field.class, 24, er1Var)};
        fz4 fz4VarA = kz4.a(DataFormat.class, false, null);
        mz4 mz4Var = mz4.x;
        a = new zy4(DecryptOptions.class, s58VarArr, new cz4[]{new cz4("output", mz4Var, s58VarArr2, fz4VarA, 0, o61Var), new cz4("additionalData", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.b(Either.class, true, hl0.T(new hz4[]{kz4.a(byte[].class, false, null), kz4.i})), 1, o61Var)}, un2.c);
    }

    public final Object __pika$PropertyGet(Object obj, int i) {
        if (i == 0) {
            obj.getClass();
            return ((DecryptOptions) obj).getOutput();
        }
        if (i == 1) {
            obj.getClass();
            return ((DecryptOptions) obj).getAdditionalData();
        }
        jf4.k(String.valueOf(i));
        return null;
    }

    public final void __pika$PropertySet(Object obj, int i, Object obj2) {
        if (i == 0) {
            obj2.getClass();
            ((DecryptOptions) obj).output = (DataFormat) obj2;
        } else if (i != 1) {
            jf4.k(String.valueOf(i));
        } else {
            ((DecryptOptions) obj).additionalData = (Either) obj2;
        }
    }
}
