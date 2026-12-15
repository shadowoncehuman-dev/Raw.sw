package defpackage;

import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class mj8 {
    public static final oc7 a;

    static {
        oc7 oc7Var;
        Uri uri = oj8.a;
        synchronized (qj8.class) {
            try {
                if (qj8.a == null) {
                    oc7 oc7Var2 = new oc7();
                    synchronized (qj8.class) {
                        if (qj8.a != null) {
                            throw new IllegalStateException("init() already called");
                        }
                        qj8.a = oc7Var2;
                    }
                }
                oc7Var = qj8.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        a = oc7Var;
    }
}
