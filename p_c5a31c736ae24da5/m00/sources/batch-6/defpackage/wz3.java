package defpackage;

import android.util.Log;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class wz3 extends FutureTask {
    public final /* synthetic */ int x = 0;
    public Object y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wz3(sm smVar, xi1 xi1Var) {
        super(xi1Var);
        this.y = smVar;
    }

    @Override // java.util.concurrent.FutureTask
    public final void done() {
        switch (this.x) {
            case 0:
                try {
                    if (!isCancelled()) {
                        try {
                            ((xz3) this.y).d((vz3) get());
                        } catch (InterruptedException | ExecutionException e) {
                            ((xz3) this.y).d(new vz3(e));
                        }
                        break;
                    }
                    return;
                } finally {
                    this.y = null;
                }
            default:
                sm smVar = (sm) this.y;
                AtomicBoolean atomicBoolean = smVar.A;
                try {
                    Object obj = get();
                    if (atomicBoolean.get()) {
                        return;
                    }
                    smVar.a(obj);
                    return;
                } catch (InterruptedException e2) {
                    Log.w("AsyncTask", e2);
                    return;
                } catch (CancellationException unused) {
                    if (atomicBoolean.get()) {
                        return;
                    }
                    smVar.a(null);
                    return;
                } catch (ExecutionException e3) {
                    a66.h("An error occurred while executing doInBackground()", e3.getCause());
                    return;
                } catch (Throwable th) {
                    a66.h("An error occurred while executing doInBackground()", th);
                    return;
                }
        }
    }

    public /* synthetic */ wz3(Callable callable) {
        super(callable);
    }
}
