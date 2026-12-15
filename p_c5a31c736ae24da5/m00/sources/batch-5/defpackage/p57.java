package defpackage;

import android.os.Handler;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class p57 {
    public static final ArrayList b = new ArrayList(50);
    public final Handler a;

    public p57(Handler handler) {
        this.a = handler;
    }

    public static o57 b() {
        o57 o57Var;
        ArrayList arrayList = b;
        synchronized (arrayList) {
            try {
                o57Var = arrayList.isEmpty() ? new o57() : (o57) arrayList.remove(arrayList.size() - 1);
            } catch (Throwable th) {
                throw th;
            }
        }
        return o57Var;
    }

    public final o57 a(int i, Object obj) {
        o57 o57VarB = b();
        o57VarB.a = this.a.obtainMessage(i, obj);
        return o57VarB;
    }

    public final void c(Runnable runnable) {
        this.a.post(runnable);
    }

    public final void d(int i) {
        t78.g(i != 0);
        this.a.removeMessages(i);
    }

    public final void e(int i) {
        this.a.sendEmptyMessage(i);
    }
}
