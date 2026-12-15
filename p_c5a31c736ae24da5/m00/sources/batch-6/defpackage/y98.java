package defpackage;

import android.content.Context;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class y98 {
    public static final qi2 a = new qi2("GoogleSignInCommon", new String[0]);

    public static void a(Context context) {
        z98.s(context).t();
        Set set = f88.b;
        synchronized (set) {
        }
        Iterator it = set.iterator();
        if (it.hasNext()) {
            ((f88) it.next()).getClass();
            p70.b();
            return;
        }
        synchronized (zo2.O) {
            try {
                zo2 zo2Var = zo2.P;
                if (zo2Var != null) {
                    zo2Var.F.incrementAndGet();
                    nm5 nm5Var = zo2Var.K;
                    nm5Var.sendMessageAtFrontOfQueue(nm5Var.obtainMessage(10));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
