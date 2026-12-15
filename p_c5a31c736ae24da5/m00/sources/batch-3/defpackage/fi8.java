package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class fi8 extends FutureTask implements Comparable {
    public final /* synthetic */ ii8 A;
    public final long x;
    public final boolean y;
    public final String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fi8(ii8 ii8Var, Callable callable, boolean z) {
        super(callable);
        this.A = ii8Var;
        long andIncrement = ii8.I.getAndIncrement();
        this.x = andIncrement;
        this.z = "Task exception on worker thread";
        this.y = z;
        if (andIncrement == Long.MAX_VALUE) {
            yg8 yg8Var = ((ni8) ((ko8) ii8Var).y).C;
            ni8.g(yg8Var);
            yg8Var.D.b("Tasks index overflow");
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        fi8 fi8Var = (fi8) obj;
        boolean z = fi8Var.y;
        boolean z2 = this.y;
        if (z2 != z) {
            return !z2 ? 1 : -1;
        }
        long j = fi8Var.x;
        long j2 = this.x;
        if (j2 < j) {
            return -1;
        }
        if (j2 > j) {
            return 1;
        }
        yg8 yg8Var = ((ni8) ((ko8) this.A).y).C;
        ni8.g(yg8Var);
        yg8Var.E.c(Long.valueOf(j2), "Two tasks share the same index. index");
        return 0;
    }

    @Override // java.util.concurrent.FutureTask
    public final void setException(Throwable th) {
        yg8 yg8Var = ((ni8) ((ko8) this.A).y).C;
        ni8.g(yg8Var);
        yg8Var.D.c(th, this.z);
        super.setException(th);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fi8(ii8 ii8Var, Runnable runnable, boolean z, String str) {
        super(runnable, null);
        this.A = ii8Var;
        long andIncrement = ii8.I.getAndIncrement();
        this.x = andIncrement;
        this.z = str;
        this.y = z;
        if (andIncrement == Long.MAX_VALUE) {
            yg8 yg8Var = ((ni8) ((ko8) ii8Var).y).C;
            ni8.g(yg8Var);
            yg8Var.D.b("Tasks index overflow");
        }
    }
}
