package defpackage;

import expo.modules.appmetrics.logevents.LogEventOptions;
import expo.modules.appmetrics.logevents.Severity;
import expo.modules.kotlin.records.Field;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class bx3 implements dz4 {
    public static final zy4 a;

    static {
        bx3 bx3Var = new bx3();
        er1 er1Var = er1.x;
        s58[] s58VarArr = {new s58(by4.class, 24, er1Var)};
        s58[] s58VarArr2 = {new s58(Field.class, 24, er1Var)};
        fz4 fz4Var = kz4.j;
        mz4 mz4Var = mz4.x;
        a = new zy4(LogEventOptions.class, s58VarArr, new cz4[]{new cz4("displayName", mz4Var, s58VarArr2, fz4Var, 0, bx3Var), new cz4("body", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, fz4Var, 1, bx3Var), new cz4("attributes", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.b(Map.class, true, hl0.T(new hz4[]{kz4.i, kz4.a(Object.class, true, null)})), 2, bx3Var), new cz4("severity", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.a(Severity.class, true, null), 3, bx3Var)}, new ta4[]{new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2)});
    }

    public final Object __pika$PropertyGet(Object obj, int i) {
        if (i == 0) {
            obj.getClass();
            return ((LogEventOptions) obj).getDisplayName();
        }
        if (i == 1) {
            obj.getClass();
            return ((LogEventOptions) obj).getBody();
        }
        if (i == 2) {
            obj.getClass();
            return ((LogEventOptions) obj).getAttributes();
        }
        if (i == 3) {
            obj.getClass();
            return ((LogEventOptions) obj).getSeverity();
        }
        jf4.k(String.valueOf(i));
        return null;
    }

    public final void __pika$PropertySet(Object obj, int i, Object obj2) {
        if (i == 0) {
            ((LogEventOptions) obj).displayName = (String) obj2;
            return;
        }
        if (i == 1) {
            ((LogEventOptions) obj).body = (String) obj2;
        } else if (i == 2) {
            ((LogEventOptions) obj).attributes = (Map) obj2;
        } else if (i != 3) {
            jf4.k(String.valueOf(i));
        } else {
            ((LogEventOptions) obj).severity = (Severity) obj2;
        }
    }
}
