package defpackage;

import expo.modules.appmetrics.memory.MemoryUsageSnapshot;
import expo.modules.kotlin.records.Field;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class fb4 implements dz4 {
    public static final zy4 a;

    static {
        fb4 fb4Var = new fb4();
        er1 er1Var = er1.x;
        s58[] s58VarArr = {new s58(xj6.class, 24, er1Var), new s58(by4.class, 24, er1Var)};
        s58[] s58VarArr2 = {new s58(Field.class, 24, er1Var)};
        fz4 fz4Var = kz4.c;
        mz4 mz4Var = mz4.x;
        a = new zy4(MemoryUsageSnapshot.class, s58VarArr, new cz4[]{new cz4("physical", mz4Var, s58VarArr2, fz4Var, 0, fb4Var), new cz4("available", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, fz4Var, 1, fb4Var), new cz4("javaHeap", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, fz4Var, 2, fb4Var)}, new ta4[]{new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2)});
    }

    public final Object __pika$PropertyGet(Object obj, int i) {
        if (i == 0) {
            obj.getClass();
            return Long.valueOf(((MemoryUsageSnapshot) obj).getPhysical());
        }
        if (i == 1) {
            obj.getClass();
            return Long.valueOf(((MemoryUsageSnapshot) obj).getAvailable());
        }
        if (i == 2) {
            obj.getClass();
            return Long.valueOf(((MemoryUsageSnapshot) obj).getJavaHeap());
        }
        jf4.k(String.valueOf(i));
        return null;
    }

    public final void __pika$PropertySet(Object obj, int i, Object obj2) {
        if (i == 0) {
            obj2.getClass();
            ((MemoryUsageSnapshot) obj).physical = ((Long) obj2).longValue();
        } else if (i == 1) {
            obj2.getClass();
            ((MemoryUsageSnapshot) obj).available = ((Long) obj2).longValue();
        } else {
            if (i != 2) {
                jf4.k(String.valueOf(i));
                return;
            }
            obj2.getClass();
            ((MemoryUsageSnapshot) obj).javaHeap = ((Long) obj2).longValue();
        }
    }
}
