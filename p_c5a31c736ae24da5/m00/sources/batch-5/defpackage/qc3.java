package defpackage;

import expo.modules.appmetrics.storage.JsMetric;
import expo.modules.kotlin.records.Field;
import java.util.Map;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class qc3 implements dz4 {
    public static final zy4 a;

    static {
        qc3 qc3Var = new qc3();
        er1 er1Var = er1.x;
        s58[] s58VarArr = {new s58(by4.class, 24, er1Var)};
        s58[] s58VarArr2 = {new s58(Field.class, 24, er1Var)};
        fz4 fz4Var = kz4.i;
        mz4 mz4Var = mz4.x;
        cz4 cz4Var = new cz4("sessionId", mz4Var, s58VarArr2, fz4Var, 0, qc3Var);
        cz4 cz4Var2 = new cz4("category", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, fz4Var, 1, qc3Var);
        cz4 cz4Var3 = new cz4("name", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, fz4Var, 2, qc3Var);
        cz4 cz4Var4 = new cz4("value", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.g, 3, qc3Var);
        cz4 cz4Var5 = new cz4("timestamp", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, fz4Var, 4, qc3Var);
        s58[] s58VarArr3 = {new s58(Field.class, 24, er1Var)};
        fz4 fz4Var2 = kz4.j;
        a = new zy4(JsMetric.class, s58VarArr, new cz4[]{cz4Var, cz4Var2, cz4Var3, cz4Var4, cz4Var5, new cz4("routeName", mz4Var, s58VarArr3, fz4Var2, 5, qc3Var), new cz4("updateId", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, fz4Var2, 6, qc3Var), new cz4("params", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.b(Map.class, true, hl0.T(new hz4[]{fz4Var, kz4.a(Object.class, true, null)})), 7, qc3Var)}, new ta4[]{new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2)});
    }

    public final Object __pika$PropertyGet(Object obj, int i) {
        switch (i) {
            case 0:
                obj.getClass();
                return ((JsMetric) obj).getSessionId();
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                obj.getClass();
                return ((JsMetric) obj).getCategory();
            case 2:
                obj.getClass();
                return ((JsMetric) obj).getName();
            case 3:
                obj.getClass();
                return Double.valueOf(((JsMetric) obj).getValue());
            case 4:
                obj.getClass();
                return ((JsMetric) obj).getTimestamp();
            case 5:
                obj.getClass();
                return ((JsMetric) obj).getRouteName();
            case 6:
                obj.getClass();
                return ((JsMetric) obj).getUpdateId();
            case 7:
                obj.getClass();
                return ((JsMetric) obj).getParams();
            default:
                jf4.k(String.valueOf(i));
                return null;
        }
    }

    public final void __pika$PropertySet(Object obj, int i, Object obj2) {
        switch (i) {
            case 0:
                obj2.getClass();
                ((JsMetric) obj).sessionId = (String) obj2;
                break;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                obj2.getClass();
                ((JsMetric) obj).category = (String) obj2;
                break;
            case 2:
                obj2.getClass();
                ((JsMetric) obj).name = (String) obj2;
                break;
            case 3:
                obj2.getClass();
                ((JsMetric) obj).value = ((Double) obj2).doubleValue();
                break;
            case 4:
                obj2.getClass();
                ((JsMetric) obj).timestamp = (String) obj2;
                break;
            case 5:
                ((JsMetric) obj).routeName = (String) obj2;
                break;
            case 6:
                ((JsMetric) obj).updateId = (String) obj2;
                break;
            case 7:
                ((JsMetric) obj).params = (Map) obj2;
                break;
            default:
                jf4.k(String.valueOf(i));
                break;
        }
    }
}
