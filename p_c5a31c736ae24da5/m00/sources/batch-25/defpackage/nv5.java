package defpackage;

import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class nv5 implements Runnable {
    public final jb0 x;
    public volatile AtomicInteger y;
    public final /* synthetic */ qv5 z;

    public nv5(qv5 qv5Var, jb0 jb0Var) {
        jb0Var.getClass();
        this.z = qv5Var;
        this.x = jb0Var;
        this.y = new AtomicInteger(0);
    }

    @Override // java.lang.Runnable
    public final void run() {
        Throwable th;
        IOException e;
        yv4 yv4Var;
        String strConcat = "OkHttp ".concat(((jv2) this.z.y.y).g());
        qv5 qv5Var = this.z;
        Thread threadCurrentThread = Thread.currentThread();
        String name = threadCurrentThread.getName();
        threadCurrentThread.setName(strConcat);
        try {
            qv5Var.C.i();
            boolean z = false;
            try {
                try {
                    try {
                        this.x.onResponse(qv5Var, qv5Var.g());
                        yv4Var = qv5Var.x;
                    } catch (IOException e2) {
                        e = e2;
                        z = true;
                        if (z) {
                            j45 j45Var = j45.a;
                            j45 j45Var2 = j45.a;
                            String strConcat2 = "Callback failure for ".concat(qv5.a(qv5Var));
                            j45Var2.getClass();
                            j45.i(strConcat2, 4, e);
                        } else {
                            this.x.onFailure(qv5Var, e);
                        }
                        yv4Var = qv5Var.x;
                    } catch (Throwable th2) {
                        th = th2;
                        z = true;
                        qv5Var.cancel();
                        if (!z) {
                            IOException iOException = new IOException("canceled due to " + th);
                            hl0.d(iOException, th);
                            this.x.onFailure(qv5Var, iOException);
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    qv5Var.x.x.g(this);
                    throw th3;
                }
            } catch (IOException e3) {
                e = e3;
            } catch (Throwable th4) {
                th = th4;
            }
            yv4Var.x.g(this);
            threadCurrentThread.setName(name);
        } catch (Throwable th5) {
            threadCurrentThread.setName(name);
            throw th5;
        }
    }
}
