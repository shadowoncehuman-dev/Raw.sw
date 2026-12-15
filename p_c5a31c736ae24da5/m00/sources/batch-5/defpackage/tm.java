package defpackage;

import android.os.Process;
import java.util.concurrent.locks.ReentrantLock;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class tm extends Thread {
    public final /* synthetic */ int x = 1;

    public /* synthetic */ tm(Runnable runnable) {
        super(runnable);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        switch (this.x) {
            case 0:
                break;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                Process.setThreadPriority(9);
                super.run();
                return;
            case 2:
            default:
                super.run();
                return;
            case 3:
                Process.setThreadPriority(19);
                synchronized (this) {
                    while (true) {
                        try {
                            wait();
                        } catch (InterruptedException unused) {
                            return;
                        }
                    }
                }
                break;
        }
        while (true) {
            try {
                sw swVar = wm.h;
                ReentrantLock reentrantLock = wm.j;
                reentrantLock.lock();
                try {
                    wm wmVarC0 = so4.C0();
                    if (wmVarC0 == wm.i) {
                        wm.i = null;
                        reentrantLock.unlock();
                        return;
                    } else {
                        reentrantLock.unlock();
                        if (wmVarC0 != null) {
                            wmVarC0.k();
                        }
                    }
                } catch (Throwable th) {
                    reentrantLock.unlock();
                    throw th;
                }
            } catch (InterruptedException unused2) {
            }
        }
    }

    public /* synthetic */ tm(Runnable runnable, String str) {
        super(runnable, str);
    }

    public /* synthetic */ tm(String str) {
        super(str);
    }

    public /* synthetic */ tm(ThreadGroup threadGroup, String str) {
        super(threadGroup, str);
    }
}
