package defpackage;

import expo.modules.appmetrics.networkrequests.NetworkRequestFilter;
import expo.modules.kotlin.records.Field;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class en4 implements dz4 {
    public static final zy4 a;

    static {
        en4 en4Var = new en4();
        er1 er1Var = er1.x;
        s58[] s58VarArr = {new s58(by4.class, 24, er1Var)};
        s58[] s58VarArr2 = {new s58(Field.class, 24, er1Var)};
        fz4 fz4Var = kz4.i;
        ez4 ez4VarB = kz4.b(List.class, true, hl0.T(new hz4[]{fz4Var}));
        mz4 mz4Var = mz4.x;
        a = new zy4(NetworkRequestFilter.class, s58VarArr, new cz4[]{new cz4("hosts", mz4Var, s58VarArr2, ez4VarB, 0, en4Var), new cz4("methods", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.b(List.class, true, hl0.T(new hz4[]{fz4Var})), 1, en4Var)}, new ta4[]{new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2)});
    }

    public final Object __pika$PropertyGet(Object obj, int i) {
        if (i == 0) {
            obj.getClass();
            return ((NetworkRequestFilter) obj).getHosts();
        }
        if (i == 1) {
            obj.getClass();
            return ((NetworkRequestFilter) obj).getMethods();
        }
        jf4.k(String.valueOf(i));
        return null;
    }

    public final void __pika$PropertySet(Object obj, int i, Object obj2) {
        if (i == 0) {
            ((NetworkRequestFilter) obj).hosts = (List) obj2;
        } else if (i != 1) {
            jf4.k(String.valueOf(i));
        } else {
            ((NetworkRequestFilter) obj).methods = (List) obj2;
        }
    }
}
