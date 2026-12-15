package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class na implements Executor {
    public final /* synthetic */ int x;
    public final Handler y;

    public na(int i) {
        this.x = i;
        switch (i) {
            case 1:
                this.y = new Handler(Looper.getMainLooper());
                break;
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                this.y = new Handler(Looper.getMainLooper());
                break;
            default:
                this.y = new Handler(Looper.getMainLooper());
                break;
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        int i = this.x;
        Handler handler = this.y;
        switch (i) {
            case 0:
                handler.post(runnable);
                return;
            case 1:
                handler.post(runnable);
                return;
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                handler.post(runnable);
                return;
            case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                runnable.getClass();
                if (handler.post(runnable)) {
                    return;
                }
                throw new RejectedExecutionException(handler + " is shutting down");
            case ma5.LONG_FIELD_NUMBER /* 4 */:
                runnable.getClass();
                if (handler.post(runnable)) {
                    return;
                }
                throw new RejectedExecutionException(handler + " is shutting down");
            default:
                handler.post(runnable);
                return;
        }
    }

    public /* synthetic */ na(Handler handler, int i) {
        this.x = i;
        this.y = handler;
    }
}
