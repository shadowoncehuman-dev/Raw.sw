package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class sm implements Runnable {
    public static Handler C;
    public final /* synthetic */ q98 B;
    public volatile int y = 1;
    public final AtomicBoolean z = new AtomicBoolean();
    public final AtomicBoolean A = new AtomicBoolean();
    public final wz3 x = new wz3(this, new xi1(1, this));

    public sm(q98 q98Var) {
        this.B = q98Var;
    }

    public final void a(Object obj) {
        Handler handler;
        synchronized (sm.class) {
            try {
                if (C == null) {
                    C = new Handler(Looper.getMainLooper());
                }
                handler = C;
            } catch (Throwable th) {
                throw th;
            }
        }
        handler.post(new jl2(this, obj, 14, false));
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.B.b();
    }
}
