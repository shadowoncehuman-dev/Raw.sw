package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class z78 {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ BasePendingResult b;
    public final /* synthetic */ Object c;

    public z78(ca7 ca7Var, BasePendingResult basePendingResult) {
        this.c = ca7Var;
        this.b = basePendingResult;
    }

    public final void a(Status status) {
        b56 b56Var;
        switch (this.a) {
            case 0:
                ((Map) ((ca7) this.c).x).remove(this.b);
                return;
            default:
                if (status.x > 0) {
                    ((t77) this.c).a(status.z != null ? new l36(status) : new zd(status));
                    return;
                }
                BasePendingResult basePendingResult = this.b;
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                lq7.o("Result has already been consumed.", !basePendingResult.g);
                try {
                    if (!basePendingResult.b.await(0L, timeUnit)) {
                        basePendingResult.c(Status.E);
                    }
                } catch (InterruptedException unused) {
                    basePendingResult.c(Status.C);
                }
                lq7.o("Result is not ready.", basePendingResult.d());
                synchronized (basePendingResult.a) {
                    lq7.o("Result has already been consumed.", !basePendingResult.g);
                    lq7.o("Result is not ready.", basePendingResult.d());
                    b56Var = basePendingResult.e;
                    basePendingResult.e = null;
                    basePendingResult.g = true;
                    break;
                }
                if (basePendingResult.d.getAndSet(null) != null) {
                    q80.b();
                    return;
                } else {
                    lq7.l(b56Var);
                    ((t77) this.c).b(null);
                    return;
                }
        }
    }

    public z78(BasePendingResult basePendingResult, t77 t77Var, de4 de4Var) {
        this.b = basePendingResult;
        this.c = t77Var;
    }
}
