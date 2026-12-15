package defpackage;

import expo.modules.appmetrics.storage.SessionMetricInput;
import expo.modules.kotlin.records.Field;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class tk6 implements dz4 {
    public static final zy4 a;

    static {
        tk6 tk6Var = new tk6();
        er1 er1Var = er1.x;
        s58[] s58VarArr = {new s58(by4.class, 24, er1Var)};
        s58[] s58VarArr2 = {new s58(Field.class, 24, er1Var)};
        fz4 fz4Var = kz4.i;
        mz4 mz4Var = mz4.x;
        a = new zy4(SessionMetricInput.class, s58VarArr, new cz4[]{new cz4("category", mz4Var, s58VarArr2, fz4Var, 0, tk6Var), new cz4("name", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, fz4Var, 1, tk6Var), new cz4("value", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.g, 2, tk6Var), new cz4("timestamp", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, fz4Var, 3, tk6Var), new cz4("routeName", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.j, 4, tk6Var), new cz4("params", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.b(Map.class, true, hl0.T(new hz4[]{fz4Var, kz4.a(Object.class, true, null)})), 5, tk6Var)}, new ta4[]{new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2)});
    }

    public final Object __pika$PropertyGet(Object obj, int i) {
        if (i == 0) {
            obj.getClass();
            return ((SessionMetricInput) obj).getCategory();
        }
        if (i == 1) {
            obj.getClass();
            return ((SessionMetricInput) obj).getName();
        }
        if (i == 2) {
            obj.getClass();
            return Double.valueOf(((SessionMetricInput) obj).getValue());
        }
        if (i == 3) {
            obj.getClass();
            return ((SessionMetricInput) obj).getTimestamp();
        }
        if (i == 4) {
            obj.getClass();
            return ((SessionMetricInput) obj).getRouteName();
        }
        if (i == 5) {
            obj.getClass();
            return ((SessionMetricInput) obj).getParams();
        }
        jf4.k(String.valueOf(i));
        return null;
    }

    public final void __pika$PropertySet(Object obj, int i, Object obj2) {
        if (i == 0) {
            obj2.getClass();
            ((SessionMetricInput) obj).category = (String) obj2;
            return;
        }
        if (i == 1) {
            obj2.getClass();
            ((SessionMetricInput) obj).name = (String) obj2;
            return;
        }
        if (i == 2) {
            obj2.getClass();
            ((SessionMetricInput) obj).value = ((Double) obj2).doubleValue();
        } else if (i == 3) {
            obj2.getClass();
            ((SessionMetricInput) obj).timestamp = (String) obj2;
        } else if (i == 4) {
            ((SessionMetricInput) obj).routeName = (String) obj2;
        } else if (i != 5) {
            jf4.k(String.valueOf(i));
        } else {
            ((SessionMetricInput) obj).params = (Map) obj2;
        }
    }
}
