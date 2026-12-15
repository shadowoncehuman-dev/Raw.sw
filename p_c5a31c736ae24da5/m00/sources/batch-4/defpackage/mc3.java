package defpackage;

import expo.modules.appmetrics.storage.JsDebugSession;
import expo.modules.appmetrics.storage.JsLogRecord;
import expo.modules.appmetrics.storage.JsMetric;
import expo.modules.kotlin.records.Field;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class mc3 implements dz4 {
    public static final zy4 a;

    static {
        mc3 mc3Var = new mc3();
        er1 er1Var = er1.x;
        s58[] s58VarArr = {new s58(by4.class, 24, er1Var)};
        s58[] s58VarArr2 = {new s58(Field.class, 24, er1Var)};
        fz4 fz4Var = kz4.i;
        mz4 mz4Var = mz4.x;
        a = new zy4(JsDebugSession.class, s58VarArr, new cz4[]{new cz4("id", mz4Var, s58VarArr2, fz4Var, 0, mc3Var), new cz4("type", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, fz4Var, 1, mc3Var), new cz4("startDate", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, fz4Var, 2, mc3Var), new cz4("endDate", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.j, 3, mc3Var), new cz4("metrics", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.b(List.class, false, hl0.T(new hz4[]{kz4.a(JsMetric.class, false, null)})), 4, mc3Var), new cz4("logs", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.b(List.class, false, hl0.T(new hz4[]{kz4.a(JsLogRecord.class, false, null)})), 5, mc3Var), new cz4("crashReport", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.b(Map.class, true, hl0.T(new hz4[]{fz4Var, kz4.a(Object.class, true, null)})), 6, mc3Var)}, new ta4[]{new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2)});
    }

    public final Object __pika$PropertyGet(Object obj, int i) {
        switch (i) {
            case 0:
                obj.getClass();
                return ((JsDebugSession) obj).getId();
            case 1:
                obj.getClass();
                return ((JsDebugSession) obj).getType();
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                obj.getClass();
                return ((JsDebugSession) obj).getStartDate();
            case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                obj.getClass();
                return ((JsDebugSession) obj).getEndDate();
            case ma5.LONG_FIELD_NUMBER /* 4 */:
                obj.getClass();
                return ((JsDebugSession) obj).getMetrics();
            case ma5.STRING_FIELD_NUMBER /* 5 */:
                obj.getClass();
                return ((JsDebugSession) obj).getLogs();
            case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                obj.getClass();
                return ((JsDebugSession) obj).getCrashReport();
            default:
                jf4.k(String.valueOf(i));
                return null;
        }
    }

    public final void __pika$PropertySet(Object obj, int i, Object obj2) {
        switch (i) {
            case 0:
                obj2.getClass();
                ((JsDebugSession) obj).id = (String) obj2;
                break;
            case 1:
                obj2.getClass();
                ((JsDebugSession) obj).type = (String) obj2;
                break;
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                obj2.getClass();
                ((JsDebugSession) obj).startDate = (String) obj2;
                break;
            case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                ((JsDebugSession) obj).endDate = (String) obj2;
                break;
            case ma5.LONG_FIELD_NUMBER /* 4 */:
                obj2.getClass();
                ((JsDebugSession) obj).metrics = (List) obj2;
                break;
            case ma5.STRING_FIELD_NUMBER /* 5 */:
                obj2.getClass();
                ((JsDebugSession) obj).logs = (List) obj2;
                break;
            case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                ((JsDebugSession) obj).crashReport = (Map) obj2;
                break;
            default:
                jf4.k(String.valueOf(i));
                break;
        }
    }
}
