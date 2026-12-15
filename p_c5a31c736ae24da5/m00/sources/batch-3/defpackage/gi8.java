package defpackage;

import android.os.Process;
import java.util.concurrent.BlockingQueue;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class gi8 extends Thread {
    public final /* synthetic */ ii8 A;
    public final Object x;
    public final BlockingQueue y;
    public boolean z = false;

    public gi8(ii8 ii8Var, String str, BlockingQueue blockingQueue) {
        this.A = ii8Var;
        lq7.l(blockingQueue);
        this.x = new Object();
        this.y = blockingQueue;
        setName(str);
    }

    public final void a() {
        ii8 ii8Var = this.A;
        synchronized (ii8Var.G) {
            try {
                if (!this.z) {
                    ii8Var.H.release();
                    ii8Var.G.notifyAll();
                    if (this == ii8Var.A) {
                        ii8Var.A = null;
                    } else if (this == ii8Var.B) {
                        ii8Var.B = null;
                    } else {
                        yg8 yg8Var = ((ni8) ((ko8) ii8Var).y).C;
                        ni8.g(yg8Var);
                        yg8Var.D.b("Current scheduler thread is neither worker nor network");
                    }
                    this.z = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        boolean z = false;
        while (!z) {
            try {
                this.A.H.acquire();
                z = true;
            } catch (InterruptedException e) {
                yg8 yg8Var = ((ni8) ((ko8) this.A).y).C;
                ni8.g(yg8Var);
                yg8Var.G.c(e, String.valueOf(getName()).concat(" was interrupted"));
            }
        }
        try {
            int threadPriority = Process.getThreadPriority(Process.myTid());
            while (true) {
                BlockingQueue blockingQueue = this.y;
                fi8 fi8Var = (fi8) blockingQueue.poll();
                if (fi8Var != null) {
                    Process.setThreadPriority(true != fi8Var.y ? 10 : threadPriority);
                    fi8Var.run();
                } else {
                    Object obj = this.x;
                    synchronized (obj) {
                        if (blockingQueue.peek() == null) {
                            this.A.getClass();
                            try {
                                obj.wait(30000L);
                            } catch (InterruptedException e2) {
                                yg8 yg8Var2 = ((ni8) ((ko8) this.A).y).C;
                                ni8.g(yg8Var2);
                                yg8Var2.G.c(e2, String.valueOf(getName()).concat(" was interrupted"));
                            }
                        }
                    }
                    synchronized (this.A.G) {
                        if (this.y.peek() == null) {
                            a();
                            a();
                            return;
                        }
                    }
                }
            }
        } catch (Throwable th) {
            a();
            throw th;
        }
    }
}
