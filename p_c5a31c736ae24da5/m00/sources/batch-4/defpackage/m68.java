package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class m68 {
    public static final m68 b;
    public l11 a;

    static {
        m68 m68Var = new m68();
        m68Var.a = null;
        b = m68Var;
    }

    public static l11 a(Context context) {
        l11 l11Var;
        m68 m68Var = b;
        synchronized (m68Var) {
            try {
                if (m68Var.a == null) {
                    if (context.getApplicationContext() != null) {
                        context = context.getApplicationContext();
                    }
                    l11 l11Var2 = new l11();
                    l11Var2.a = context;
                    m68Var.a = l11Var2;
                }
                l11Var = m68Var.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return l11Var;
    }
}
