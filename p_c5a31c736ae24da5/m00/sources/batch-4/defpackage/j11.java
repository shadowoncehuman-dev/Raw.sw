package defpackage;

import expo.modules.kotlin.records.Field;
import expo.modules.video.enums.DRMType;
import expo.modules.video.records.DRMOptions;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class j11 implements dz4 {
    public static final zy4 a;

    static {
        j11 j11Var = new j11();
        er1 er1Var = er1.x;
        s58[] s58VarArr = {new s58(by4.class, 24, er1Var)};
        s58[] s58VarArr2 = {new s58(Field.class, 24, er1Var)};
        fz4 fz4VarA = kz4.a(DRMType.class, false, null);
        mz4 mz4Var = mz4.x;
        cz4 cz4Var = new cz4("type", mz4Var, s58VarArr2, fz4VarA, 0, j11Var);
        cz4 cz4Var2 = new cz4("licenseServer", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.j, 1, j11Var);
        s58[] s58VarArr3 = {new s58(Field.class, 24, er1Var)};
        fz4 fz4Var = kz4.i;
        a = new zy4(DRMOptions.class, s58VarArr, new cz4[]{cz4Var, cz4Var2, new cz4("headers", mz4Var, s58VarArr3, kz4.b(Map.class, true, hl0.T(new hz4[]{fz4Var, fz4Var})), 2, j11Var), new cz4("multiKey", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.k, 3, j11Var)}, new ta4[]{new ta4(2)});
    }

    public final Object __pika$PropertyGet(Object obj, int i) {
        if (i == 0) {
            obj.getClass();
            return ((DRMOptions) obj).getType();
        }
        if (i == 1) {
            obj.getClass();
            return ((DRMOptions) obj).getLicenseServer();
        }
        if (i == 2) {
            obj.getClass();
            return ((DRMOptions) obj).getHeaders();
        }
        if (i == 3) {
            obj.getClass();
            return Boolean.valueOf(((DRMOptions) obj).getMultiKey());
        }
        jf4.k(String.valueOf(i));
        return null;
    }

    public final void __pika$PropertySet(Object obj, int i, Object obj2) {
        if (i == 0) {
            obj2.getClass();
            ((DRMOptions) obj).setType((DRMType) obj2);
            return;
        }
        if (i == 1) {
            ((DRMOptions) obj).setLicenseServer((String) obj2);
            return;
        }
        if (i == 2) {
            ((DRMOptions) obj).setHeaders((Map) obj2);
        } else if (i != 3) {
            jf4.k(String.valueOf(i));
        } else {
            obj2.getClass();
            ((DRMOptions) obj).setMultiKey(((Boolean) obj2).booleanValue());
        }
    }
}
