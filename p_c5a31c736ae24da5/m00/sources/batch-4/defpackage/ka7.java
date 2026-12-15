package defpackage;

import android.util.Pair;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ka7 implements ub5 {
    public final i36 a;
    public long b;
    public final ConcurrentLinkedQueue c;
    public final Executor d;

    public ka7(Executor executor, i36 i36Var) {
        executor.getClass();
        this.d = executor;
        this.a = i36Var;
        this.c = new ConcurrentLinkedQueue();
        this.b = 0L;
    }

    public final void b(ax axVar, ky kyVar) {
        boolean z;
        kyVar.c.c(kyVar, "ThrottlingProducer");
        synchronized (this) {
            try {
                long j = this.b;
                if (j >= 5) {
                    this.c.add(Pair.create(axVar, kyVar));
                    z = true;
                } else {
                    this.b = j + 1;
                    z = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            return;
        }
        kyVar.c.g(kyVar, "ThrottlingProducer", null);
        this.a.b(new ja7(this, axVar), kyVar);
    }
}
