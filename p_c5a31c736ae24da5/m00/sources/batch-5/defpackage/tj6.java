package defpackage;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class tj6 implements Executor {
    public Runnable A;
    public final Object B;
    public final /* synthetic */ int x;
    public final Executor y;
    public final ArrayDeque z;

    public tj6(Executor executor, int i) {
        this.x = i;
        switch (i) {
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                executor.getClass();
                this.y = executor;
                this.z = new ArrayDeque();
                this.B = new Object();
                break;
            default:
                this.y = executor;
                this.z = new ArrayDeque();
                this.B = new Object();
                break;
        }
    }

    public final void a() {
        switch (this.x) {
            case 0:
                Runnable runnable = (Runnable) this.z.poll();
                this.A = runnable;
                if (runnable != null) {
                    this.y.execute(runnable);
                    return;
                }
                return;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                synchronized (this.B) {
                    Object objPoll = this.z.poll();
                    Runnable runnable2 = (Runnable) objPoll;
                    this.A = runnable2;
                    if (objPoll != null) {
                        this.y.execute(runnable2);
                    }
                    break;
                }
                return;
            default:
                synchronized (this.B) {
                    try {
                        Runnable runnable3 = (Runnable) this.z.poll();
                        this.A = runnable3;
                        if (runnable3 != null) {
                            ((af8) this.y).execute(runnable3);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return;
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.x) {
            case 0:
                synchronized (this.B) {
                    try {
                        this.z.add(new jl2(this, 19, runnable));
                        if (this.A == null) {
                            a();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                runnable.getClass();
                synchronized (this.B) {
                    this.z.offer(new wp5(runnable, 13, this));
                    if (this.A == null) {
                        a();
                    }
                    break;
                }
                return;
            default:
                synchronized (this.B) {
                    try {
                        this.z.add(new e(this, 3, runnable));
                        if (this.A == null) {
                            a();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return;
        }
    }

    public tj6(af8 af8Var) {
        this.x = 2;
        this.B = new Object();
        this.z = new ArrayDeque();
        this.y = af8Var;
    }
}
