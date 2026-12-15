package defpackage;

import expo.modules.appmetrics.jserrors.ErrorReport;
import expo.modules.appmetrics.jserrors.ErrorSource;
import expo.modules.kotlin.records.Field;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class rt1 implements dz4 {
    public static final zy4 a;

    static {
        rt1 rt1Var = new rt1();
        er1 er1Var = er1.x;
        s58[] s58VarArr = {new s58(by4.class, 24, er1Var)};
        s58[] s58VarArr2 = {new s58(Field.class, 24, er1Var)};
        fz4 fz4VarA = kz4.a(ErrorSource.class, false, null);
        mz4 mz4Var = mz4.x;
        cz4 cz4Var = new cz4("source", mz4Var, s58VarArr2, fz4VarA, 0, rt1Var);
        s58[] s58VarArr3 = {new s58(Field.class, 24, er1Var)};
        fz4 fz4Var = kz4.j;
        a = new zy4(ErrorReport.class, s58VarArr, new cz4[]{cz4Var, new cz4("type", mz4Var, s58VarArr3, fz4Var, 1, rt1Var), new cz4("message", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.i, 2, rt1Var), new cz4("stacktrace", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, fz4Var, 3, rt1Var), new cz4("componentStack", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, fz4Var, 4, rt1Var), new cz4("isFatal", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.k, 5, rt1Var)}, new ta4[]{new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2)});
    }

    public final Object __pika$PropertyGet(Object obj, int i) {
        if (i == 0) {
            obj.getClass();
            return ((ErrorReport) obj).getSource();
        }
        if (i == 1) {
            obj.getClass();
            return ((ErrorReport) obj).getType();
        }
        if (i == 2) {
            obj.getClass();
            return ((ErrorReport) obj).getMessage();
        }
        if (i == 3) {
            obj.getClass();
            return ((ErrorReport) obj).getStacktrace();
        }
        if (i == 4) {
            obj.getClass();
            return ((ErrorReport) obj).getComponentStack();
        }
        if (i == 5) {
            obj.getClass();
            return Boolean.valueOf(((ErrorReport) obj).isFatal());
        }
        jf4.k(String.valueOf(i));
        return null;
    }

    public final void __pika$PropertySet(Object obj, int i, Object obj2) {
        if (i == 0) {
            obj2.getClass();
            ((ErrorReport) obj).source = (ErrorSource) obj2;
            return;
        }
        if (i == 1) {
            ((ErrorReport) obj).type = (String) obj2;
            return;
        }
        if (i == 2) {
            obj2.getClass();
            ((ErrorReport) obj).message = (String) obj2;
        } else if (i == 3) {
            ((ErrorReport) obj).stacktrace = (String) obj2;
        } else if (i == 4) {
            ((ErrorReport) obj).componentStack = (String) obj2;
        } else {
            if (i != 5) {
                jf4.k(String.valueOf(i));
                return;
            }
            obj2.getClass();
            ((ErrorReport) obj).isFatal = ((Boolean) obj2).booleanValue();
        }
    }
}
