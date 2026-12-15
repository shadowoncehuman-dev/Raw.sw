package defpackage;

import expo.modules.kotlin.records.Field;
import expo.modules.securestore.SecureStoreOptions;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class xh6 implements dz4 {
    public static final zy4 a;

    static {
        xh6 xh6Var = new xh6();
        er1 er1Var = er1.x;
        s58[] s58VarArr = {new s58(by4.class, 24, er1Var)};
        s58[] s58VarArr2 = {new s58(Field.class, 24, er1Var)};
        fz4 fz4Var = kz4.i;
        mz4 mz4Var = mz4.x;
        cz4 cz4Var = new cz4("authenticationPrompt", mz4Var, s58VarArr2, fz4Var, 0, xh6Var);
        cz4 cz4Var2 = new cz4("keychainService", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, fz4Var, 1, xh6Var);
        s58[] s58VarArr3 = {new s58(Field.class, 24, er1Var)};
        fz4 fz4Var2 = kz4.k;
        a = new zy4(SecureStoreOptions.class, s58VarArr, new cz4[]{cz4Var, cz4Var2, new cz4("requireAuthentication", mz4Var, s58VarArr3, fz4Var2, 2, xh6Var), new cz4("requireConfirmation", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, fz4Var2, 3, xh6Var)}, un2.c);
    }

    public final Object __pika$PropertyGet(Object obj, int i) {
        if (i == 0) {
            obj.getClass();
            return ((SecureStoreOptions) obj).getAuthenticationPrompt();
        }
        if (i == 1) {
            obj.getClass();
            return ((SecureStoreOptions) obj).getKeychainService();
        }
        if (i == 2) {
            obj.getClass();
            return Boolean.valueOf(((SecureStoreOptions) obj).getRequireAuthentication());
        }
        if (i == 3) {
            obj.getClass();
            return Boolean.valueOf(((SecureStoreOptions) obj).getRequireConfirmation());
        }
        jf4.k(String.valueOf(i));
        return null;
    }

    public final void __pika$PropertySet(Object obj, int i, Object obj2) {
        if (i == 0) {
            obj2.getClass();
            ((SecureStoreOptions) obj).setAuthenticationPrompt((String) obj2);
            return;
        }
        if (i == 1) {
            obj2.getClass();
            ((SecureStoreOptions) obj).setKeychainService((String) obj2);
        } else if (i == 2) {
            obj2.getClass();
            ((SecureStoreOptions) obj).setRequireAuthentication(((Boolean) obj2).booleanValue());
        } else if (i != 3) {
            jf4.k(String.valueOf(i));
        } else {
            obj2.getClass();
            ((SecureStoreOptions) obj).setRequireConfirmation(((Boolean) obj2).booleanValue());
        }
    }
}
