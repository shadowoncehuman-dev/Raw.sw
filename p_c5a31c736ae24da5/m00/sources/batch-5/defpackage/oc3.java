package defpackage;

import expo.modules.appmetrics.storage.JsLogRecord;
import expo.modules.kotlin.records.Field;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class oc3 implements dz4 {
    public static final zy4 a;

    static {
        oc3 oc3Var = new oc3();
        er1 er1Var = er1.x;
        s58[] s58VarArr = {new s58(by4.class, 24, er1Var)};
        s58[] s58VarArr2 = {new s58(Field.class, 24, er1Var)};
        fz4 fz4Var = kz4.i;
        mz4 mz4Var = mz4.x;
        a = new zy4(JsLogRecord.class, s58VarArr, new cz4[]{new cz4("timestamp", mz4Var, s58VarArr2, fz4Var, 0, oc3Var), new cz4("name", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, fz4Var, 1, oc3Var), new cz4("body", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.j, 2, oc3Var), new cz4("severity", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, fz4Var, 3, oc3Var), new cz4("attributes", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.b(Map.class, true, hl0.T(new hz4[]{fz4Var, kz4.a(Object.class, true, null)})), 4, oc3Var)}, new ta4[]{new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2)});
    }

    public final Object __pika$PropertyGet(Object obj, int i) {
        if (i == 0) {
            obj.getClass();
            return ((JsLogRecord) obj).getTimestamp();
        }
        if (i == 1) {
            obj.getClass();
            return ((JsLogRecord) obj).getName();
        }
        if (i == 2) {
            obj.getClass();
            return ((JsLogRecord) obj).getBody();
        }
        if (i == 3) {
            obj.getClass();
            return ((JsLogRecord) obj).getSeverity();
        }
        if (i == 4) {
            obj.getClass();
            return ((JsLogRecord) obj).getAttributes();
        }
        jf4.k(String.valueOf(i));
        return null;
    }

    public final void __pika$PropertySet(Object obj, int i, Object obj2) {
        if (i == 0) {
            obj2.getClass();
            ((JsLogRecord) obj).timestamp = (String) obj2;
            return;
        }
        if (i == 1) {
            obj2.getClass();
            ((JsLogRecord) obj).name = (String) obj2;
        } else if (i == 2) {
            ((JsLogRecord) obj).body = (String) obj2;
        } else if (i == 3) {
            obj2.getClass();
            ((JsLogRecord) obj).severity = (String) obj2;
        } else if (i != 4) {
            jf4.k(String.valueOf(i));
        } else {
            ((JsLogRecord) obj).attributes = (Map) obj2;
        }
    }
}
