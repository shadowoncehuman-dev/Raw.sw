package defpackage;

import expo.modules.kotlin.records.Field;
import expo.modules.observe.Config;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class gp0 implements dz4 {
    public static final zy4 a;

    static {
        gp0 gp0Var = new gp0();
        int i = 24;
        er1 er1Var = er1.x;
        s58[] s58VarArr = {new s58(by4.class, i, er1Var)};
        Class<Field> cls = Field.class;
        s58[] s58VarArr2 = {new s58(cls, i, er1Var)};
        fz4 fz4Var = kz4.j;
        mz4 mz4Var = mz4.x;
        cz4 cz4Var = new cz4("environment", mz4Var, s58VarArr2, fz4Var, 0, gp0Var);
        s58[] s58VarArr3 = {new s58(cls, i, er1Var)};
        fz4 fz4Var2 = kz4.l;
        a = new zy4(Config.class, s58VarArr, new cz4[]{cz4Var, new cz4("dispatchingEnabled", mz4Var, s58VarArr3, fz4Var2, 1, gp0Var), new cz4("dispatchInDebug", mz4Var, new s58[]{new s58(cls, i, er1Var)}, fz4Var2, 2, gp0Var), new cz4("sampleRate", mz4Var, new s58[]{new s58(cls, i, er1Var)}, kz4.h, 3, gp0Var), new cz4("integrations", mz4Var, new s58[]{new s58(cls, i, er1Var)}, kz4.b(Map.class, true, hl0.T(kz4.i, kz4.a(Object.class, true, null))), 4, gp0Var)}, un2.c);
    }

    public final Object __pika$PropertyGet(Object obj, int i) {
        if (i == 0) {
            obj.getClass();
            return ((Config) obj).getEnvironment();
        }
        if (i == 1) {
            obj.getClass();
            return ((Config) obj).getDispatchingEnabled();
        }
        if (i == 2) {
            obj.getClass();
            return ((Config) obj).getDispatchInDebug();
        }
        if (i == 3) {
            obj.getClass();
            return ((Config) obj).getSampleRate();
        }
        if (i == 4) {
            obj.getClass();
            return ((Config) obj).getIntegrations();
        }
        jf4.k(String.valueOf(i));
        return null;
    }

    public final void __pika$PropertySet(Object obj, int i, Object obj2) {
        if (i == 0) {
            ((Config) obj).environment = (String) obj2;
            return;
        }
        if (i == 1) {
            ((Config) obj).dispatchingEnabled = (Boolean) obj2;
            return;
        }
        if (i == 2) {
            ((Config) obj).dispatchInDebug = (Boolean) obj2;
        } else if (i == 3) {
            ((Config) obj).sampleRate = (Double) obj2;
        } else if (i != 4) {
            jf4.k(String.valueOf(i));
        } else {
            ((Config) obj).integrations = (Map) obj2;
        }
    }
}
