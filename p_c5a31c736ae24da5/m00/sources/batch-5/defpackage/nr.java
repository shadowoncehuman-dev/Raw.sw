package defpackage;

import expo.modules.audio.AudioSource;
import expo.modules.kotlin.records.Field;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class nr implements dz4 {
    public static final zy4 a;

    static {
        nr nrVar = new nr();
        er1 er1Var = er1.x;
        s58[] s58VarArr = {new s58(by4.class, 24, er1Var)};
        s58[] s58VarArr2 = {new s58(Field.class, 24, er1Var)};
        fz4 fz4Var = kz4.j;
        mz4 mz4Var = mz4.x;
        cz4 cz4Var = new cz4("uri", mz4Var, s58VarArr2, fz4Var, 0, nrVar);
        s58[] s58VarArr3 = {new s58(Field.class, 24, er1Var)};
        fz4 fz4Var2 = kz4.i;
        a = new zy4(AudioSource.class, s58VarArr, new cz4[]{cz4Var, new cz4("headers", mz4Var, s58VarArr3, kz4.b(Map.class, true, hl0.T(new hz4[]{fz4Var2, fz4Var2})), 1, nrVar), new cz4("name", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, fz4Var, 2, nrVar)}, un2.c);
    }

    public final Object __pika$PropertyGet(Object obj, int i) {
        if (i == 0) {
            obj.getClass();
            return ((AudioSource) obj).getUri();
        }
        if (i == 1) {
            obj.getClass();
            return ((AudioSource) obj).getHeaders();
        }
        if (i == 2) {
            obj.getClass();
            return ((AudioSource) obj).getName();
        }
        jf4.k(String.valueOf(i));
        return null;
    }

    public final void __pika$PropertySet(Object obj, int i, Object obj2) {
        if (i == 0) {
            ((AudioSource) obj).uri = (String) obj2;
        } else if (i == 1) {
            ((AudioSource) obj).headers = (Map) obj2;
        } else if (i != 2) {
            jf4.k(String.valueOf(i));
        } else {
            ((AudioSource) obj).name = (String) obj2;
        }
    }
}
