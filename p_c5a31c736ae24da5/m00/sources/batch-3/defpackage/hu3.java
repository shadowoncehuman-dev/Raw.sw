package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.os.Trace;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class hu3 extends Handler implements Runnable {
    public gu3 A;
    public IOException B;
    public int C;
    public Thread D;
    public boolean E;
    public volatile boolean F;
    public final /* synthetic */ t58 G;
    public final int x;
    public final iu3 y;
    public final long z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hu3(t58 t58Var, Looper looper, iu3 iu3Var, gu3 gu3Var, int i, long j) {
        super(looper);
        this.G = t58Var;
        this.y = iu3Var;
        this.A = gu3Var;
        this.x = i;
        this.z = j;
    }

    public final void a(boolean z) {
        this.F = z;
        this.B = null;
        if (hasMessages(1)) {
            this.E = true;
            removeMessages(1);
            if (!z) {
                sendEmptyMessage(2);
            }
        } else {
            synchronized (this) {
                try {
                    this.E = true;
                    this.y.c();
                    Thread thread = this.D;
                    if (thread != null) {
                        thread.interrupt();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (z) {
            this.G.z = null;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            gu3 gu3Var = this.A;
            gu3Var.getClass();
            gu3Var.e(this.y, jElapsedRealtime, jElapsedRealtime - this.z, true);
            this.A = null;
        }
    }

    public final void b() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j = jElapsedRealtime - this.z;
        gu3 gu3Var = this.A;
        gu3Var.getClass();
        gu3Var.m(this.y, jElapsedRealtime, j, this.C);
        this.B = null;
        t58 t58Var = this.G;
        r06 r06Var = (r06) t58Var.y;
        hu3 hu3Var = (hu3) t58Var.z;
        hu3Var.getClass();
        r06Var.execute(hu3Var);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        if (this.F) {
            return;
        }
        int i = message.what;
        if (i == 1) {
            b();
            return;
        }
        if (i == 4) {
            throw ((Error) message.obj);
        }
        this.G.z = null;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j = jElapsedRealtime - this.z;
        gu3 gu3Var = this.A;
        gu3Var.getClass();
        if (this.E) {
            gu3Var.e(this.y, jElapsedRealtime, j, false);
            return;
        }
        int i2 = message.what;
        if (i2 == 2) {
            try {
                gu3Var.j(this.y, jElapsedRealtime, j);
                return;
            } catch (RuntimeException e) {
                q40.m("LoadTask", "Unexpected exception handling load completed", e);
                this.G.A = new mu3(e);
                return;
            }
        }
        if (i2 != 3) {
            return;
        }
        IOException iOException = (IOException) message.obj;
        this.B = iOException;
        int i3 = this.C + 1;
        this.C = i3;
        x53 x53VarW = gu3Var.w(this.y, jElapsedRealtime, j, iOException, i3);
        int i4 = x53VarW.x;
        if (i4 == 3) {
            this.G.A = this.B;
            return;
        }
        if (i4 != 2) {
            if (i4 == 1) {
                this.C = 1;
            }
            long jMin = x53VarW.y;
            if (jMin == -9223372036854775807L) {
                jMin = Math.min((this.C - 1) * 1000, 5000);
            }
            t58 t58Var = this.G;
            t78.s(((hu3) t58Var.z) == null);
            t58Var.z = this;
            if (jMin > 0) {
                sendEmptyMessageDelayed(1, jMin);
            } else {
                b();
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        try {
            synchronized (this) {
                z = this.E;
                this.D = Thread.currentThread();
            }
            if (!z) {
                Trace.beginSection("load:".concat(this.y.getClass().getSimpleName()));
                try {
                    this.y.b();
                    Trace.endSection();
                } catch (Throwable th) {
                    Trace.endSection();
                    throw th;
                }
            }
            synchronized (this) {
                this.D = null;
                Thread.interrupted();
            }
            if (this.F) {
                return;
            }
            sendEmptyMessage(2);
        } catch (IOException e) {
            if (this.F) {
                return;
            }
            obtainMessage(3, e).sendToTarget();
        } catch (Exception e2) {
            if (this.F) {
                return;
            }
            q40.m("LoadTask", "Unexpected exception loading stream", e2);
            obtainMessage(3, new mu3(e2)).sendToTarget();
        } catch (OutOfMemoryError e3) {
            if (this.F) {
                return;
            }
            q40.m("LoadTask", "OutOfMemory error loading stream", e3);
            obtainMessage(3, new mu3(e3)).sendToTarget();
        } catch (Error e4) {
            if (!this.F) {
                q40.m("LoadTask", "Unexpected error loading stream", e4);
                obtainMessage(4, e4).sendToTarget();
            }
            throw e4;
        }
    }
}
