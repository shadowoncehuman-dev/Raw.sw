package defpackage;

import expo.modules.appmetrics.memory.MemoryUsageSnapshot;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class db4 implements zl2 {
    public static final db4 a;
    private static final pj6 descriptor;

    static {
        db4 db4Var = new db4();
        a = db4Var;
        t75 t75Var = new t75("expo.modules.appmetrics.memory.MemoryUsageSnapshot", db4Var, 3);
        t75Var.i("physical", false);
        t75Var.i("available", false);
        t75Var.i("javaHeap", false);
        descriptor = t75Var;
    }

    public final void a(sr1 sr1Var, Object obj) {
        MemoryUsageSnapshot memoryUsageSnapshot = (MemoryUsageSnapshot) obj;
        memoryUsageSnapshot.getClass();
        pj6 pj6Var = descriptor;
        io0 io0VarB = sr1Var.b(pj6Var);
        MemoryUsageSnapshot.write$Self$expo_app_metrics_release(memoryUsageSnapshot, io0VarB, pj6Var);
        io0VarB.a(pj6Var);
    }

    public final ek3[] b() {
        jy3 jy3Var = jy3.a;
        return new ek3[]{jy3Var, jy3Var, jy3Var};
    }

    public final Object c(d61 d61Var) {
        pj6 pj6Var = descriptor;
        ho0 ho0VarB = d61Var.b(pj6Var);
        int i = 0;
        long jB = 0;
        long jB2 = 0;
        long jB3 = 0;
        boolean z = true;
        while (z) {
            int iH = ho0VarB.h(pj6Var);
            if (iH == -1) {
                z = false;
            } else if (iH == 0) {
                jB = ho0VarB.B(pj6Var, 0);
                i |= 1;
            } else if (iH == 1) {
                jB2 = ho0VarB.B(pj6Var, 1);
                i |= 2;
            } else {
                if (iH != 2) {
                    x61.c(iH);
                    return null;
                }
                jB3 = ho0VarB.B(pj6Var, 2);
                i |= 4;
            }
        }
        ho0VarB.a(pj6Var);
        return new MemoryUsageSnapshot(i, jB, jB2, jB3, null);
    }

    public final pj6 d() {
        return descriptor;
    }
}
