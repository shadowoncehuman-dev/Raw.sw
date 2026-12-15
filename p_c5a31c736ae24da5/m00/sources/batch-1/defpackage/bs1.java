package defpackage;

import expo.modules.crypto.aes.records.EncryptOptions;
import expo.modules.kotlin.records.Field;
import expo.modules.kotlin.types.Either;
import expo.modules.kotlin.types.EitherOfThree;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class bs1 implements dz4 {
    public static final zy4 a;

    static {
        bs1 bs1Var = new bs1();
        er1 er1Var = er1.x;
        s58[] s58VarArr = {new s58(by4.class, 24, er1Var)};
        s58[] s58VarArr2 = {new s58(Field.class, 24, er1Var)};
        fz4 fz4Var = kz4.i;
        ez4 ez4VarB = kz4.b(EitherOfThree.class, true, hl0.T(new hz4[]{fz4Var, kz4.a(byte[].class, false, null), kz4.a}));
        mz4 mz4Var = mz4.x;
        a = new zy4(EncryptOptions.class, s58VarArr, new cz4[]{new cz4("nonce", mz4Var, s58VarArr2, ez4VarB, 0, bs1Var), new cz4("tagLength", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.b, 1, bs1Var), new cz4("additionalData", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.b(Either.class, true, hl0.T(new hz4[]{kz4.a(byte[].class, false, null), fz4Var})), 2, bs1Var)}, new ta4[]{new ta4(2)});
    }

    public final Object __pika$PropertyGet(Object obj, int i) {
        if (i == 0) {
            obj.getClass();
            return ((EncryptOptions) obj).getNonce();
        }
        if (i == 1) {
            obj.getClass();
            return ((EncryptOptions) obj).getTagLength();
        }
        if (i == 2) {
            obj.getClass();
            return ((EncryptOptions) obj).getAdditionalData();
        }
        jf4.k(String.valueOf(i));
        return null;
    }

    public final void __pika$PropertySet(Object obj, int i, Object obj2) {
        if (i == 0) {
            ((EncryptOptions) obj).nonce = (EitherOfThree) obj2;
        } else if (i == 1) {
            ((EncryptOptions) obj).tagLength = (Integer) obj2;
        } else if (i != 2) {
            jf4.k(String.valueOf(i));
        } else {
            ((EncryptOptions) obj).additionalData = (Either) obj2;
        }
    }
}
