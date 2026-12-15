package defpackage;

import android.content.Context;
import androidx.work.WorkerParameters;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class jt3 {
    public boolean A;
    public final Context x;
    public final WorkerParameters y;
    public volatile int z = -256;

    public jt3(Context context, WorkerParameters workerParameters) {
        if (context == null) {
            p70.s("Application Context is null");
            throw null;
        }
        if (workerParameters == null) {
            p70.s("WorkerParameters is null");
            throw null;
        }
        this.x = context;
        this.y = workerParameters;
    }

    public et3 b() {
        ol6 ol6Var = new ol6();
        ol6Var.j(new IllegalStateException("Expedited WorkRequests require a ListenableWorker to provide an implementation for `getForegroundInfoAsync()`"));
        return ol6Var;
    }

    public abstract ol6 d();

    public final void e(int i) {
        this.z = i;
        c();
    }

    public void c() {
    }
}
