package defpackage;

import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Semaphore;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class lz3 implements Runnable {
    public final /* synthetic */ int x;
    public final /* synthetic */ oz3 y;

    public /* synthetic */ lz3(oz3 oz3Var, int i) {
        this.x = i;
        this.y = oz3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.x;
        oz3 oz3Var = this.y;
        switch (i) {
            case 0:
                Drawable.Callback callback = oz3Var.getCallback();
                if (callback != null) {
                    callback.invalidateDrawable(oz3Var);
                    return;
                }
                return;
            default:
                Semaphore semaphore = oz3Var.l0;
                qo0 qo0Var = oz3Var.N;
                if (qo0Var == null) {
                    return;
                }
                try {
                    semaphore.acquire();
                    qo0Var.r(oz3Var.y.a());
                    if (oz3.r0 && oz3Var.j0) {
                        if (oz3Var.m0 == null) {
                            oz3Var.m0 = new Handler(Looper.getMainLooper());
                            oz3Var.n0 = new lz3(oz3Var, 0);
                        }
                        oz3Var.m0.post(oz3Var.n0);
                    }
                    break;
                } catch (InterruptedException unused) {
                } finally {
                    semaphore.release();
                }
                return;
        }
    }
}
