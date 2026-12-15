package defpackage;

import expo.modules.fetch.NativeRequestCredentials;
import expo.modules.fetch.NativeRequestInit;
import expo.modules.fetch.NativeRequestRedirect;
import expo.modules.kotlin.records.Field;
import java.util.List;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class hk4 implements dz4 {
    public static final zy4 a;

    static {
        hk4 hk4Var = new hk4();
        er1 er1Var = er1.x;
        s58[] s58VarArr = {new s58(by4.class, 24, er1Var)};
        s58[] s58VarArr2 = {new s58(Field.class, 24, er1Var)};
        fz4 fz4VarA = kz4.a(NativeRequestCredentials.class, false, null);
        mz4 mz4Var = mz4.x;
        cz4 cz4Var = new cz4("credentials", mz4Var, s58VarArr2, fz4VarA, 0, hk4Var);
        s58[] s58VarArr3 = {new s58(Field.class, 24, er1Var)};
        fz4 fz4Var = kz4.i;
        a = new zy4(NativeRequestInit.class, s58VarArr, new cz4[]{cz4Var, new cz4("headers", mz4Var, s58VarArr3, kz4.b(List.class, false, hl0.T(kz4.b(Pair.class, false, hl0.T(fz4Var, fz4Var)))), 1, hk4Var), new cz4("method", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, fz4Var, 2, hk4Var), new cz4("redirect", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.a(NativeRequestRedirect.class, false, null), 3, hk4Var)}, new ta4[]{new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2)});
    }

    public final Object __pika$PropertyGet(Object obj, int i) {
        if (i == 0) {
            obj.getClass();
            return ((NativeRequestInit) obj).getCredentials();
        }
        if (i == 1) {
            obj.getClass();
            return ((NativeRequestInit) obj).getHeaders();
        }
        if (i == 2) {
            obj.getClass();
            return ((NativeRequestInit) obj).getMethod();
        }
        if (i == 3) {
            obj.getClass();
            return ((NativeRequestInit) obj).getRedirect();
        }
        jf4.k(String.valueOf(i));
        return null;
    }

    public final void __pika$PropertySet(Object obj, int i, Object obj2) {
        if (i == 0) {
            obj2.getClass();
            ((NativeRequestInit) obj).credentials = (NativeRequestCredentials) obj2;
            return;
        }
        if (i == 1) {
            obj2.getClass();
            ((NativeRequestInit) obj).headers = (List) obj2;
        } else if (i == 2) {
            obj2.getClass();
            ((NativeRequestInit) obj).method = (String) obj2;
        } else {
            if (i != 3) {
                jf4.k(String.valueOf(i));
                return;
            }
            obj2.getClass();
            ((NativeRequestInit) obj).redirect = (NativeRequestRedirect) obj2;
        }
    }
}
