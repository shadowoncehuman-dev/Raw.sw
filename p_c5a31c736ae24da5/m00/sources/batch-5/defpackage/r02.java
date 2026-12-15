package defpackage;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class r02 {
    public static volatile r02 a;
    public static final r02 b;

    static {
        r02 r02Var = new r02();
        Map map = Collections.EMPTY_MAP;
        b = r02Var;
    }

    public static r02 a() {
        r02 r02Var;
        rg5 rg5Var = rg5.c;
        r02 r02Var2 = a;
        if (r02Var2 != null) {
            return r02Var2;
        }
        synchronized (r02.class) {
            try {
                r02Var = a;
                if (r02Var == null) {
                    Class cls = o02.a;
                    r02 r02Var3 = null;
                    if (cls != null) {
                        try {
                            r02Var3 = (r02) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                        } catch (Exception unused) {
                        }
                    }
                    r02Var = r02Var3 != null ? r02Var3 : b;
                    a = r02Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return r02Var;
    }
}
