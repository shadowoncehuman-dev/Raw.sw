package defpackage;

import io.github.expo.kolibri.binary.BinaryTag;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class bj3 implements pj2 {
    public final /* synthetic */ int x = 0;
    public final dj3 y;
    public final cj3 z;

    public bj3(cj3 cj3Var, dj3 dj3Var) {
        this.z = cj3Var;
        this.y = dj3Var;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x003f */
    @Override // defpackage.pj2
    public final Object invoke() {
        String str;
        int i = this.x;
        cj3 cj3Var = this.z;
        dj3 dj3Var = this.y;
        switch (i) {
            case BinaryTag.BOOLEAN /* 0 */:
                gz5 gz5Var = cj3Var.c;
                wj3 wj3Var = cj3.g[0];
                dz5 dz5Var = (dz5) gz5Var.invoke();
                if (dz5Var != null) {
                    fu2 fu2Var = dz5Var.b;
                    str = (String) fu2Var.h;
                    if (((hn3) fu2Var.c) != hn3.MULTIFILE_CLASS_PART) {
                        str = null;
                    }
                } else {
                    str = null;
                }
                if (str == null || str.length() <= 0) {
                    return null;
                }
                ClassLoader classLoader = dj3Var.y.getClassLoader();
                String strReplace = str.replace('/', '.');
                strReplace.getClass();
                return classLoader.loadClass(strReplace);
            default:
                gz5 gz5Var2 = cj3Var.d;
                wj3 wj3Var2 = cj3.g[1];
                Object objInvoke = gz5Var2.invoke();
                objInvoke.getClass();
                return dj3Var.s((ja4) objInvoke, fi3.x);
        }
    }

    public bj3(dj3 dj3Var, cj3 cj3Var) {
        this.y = dj3Var;
        this.z = cj3Var;
    }
}
