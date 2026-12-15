package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class e81 extends Handler {
    public boolean a;
    public final /* synthetic */ h81 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e81(h81 h81Var, Looper looper) {
        super(looper);
        this.b = h81Var;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        long jMin;
        Object objJ;
        au3 au3Var;
        f81 f81Var = (f81) message.obj;
        try {
            int i = message.what;
            if (i == 1) {
                objJ = this.b.k.j((dx1) f81Var.d);
            } else {
                if (i != 2) {
                    throw new RuntimeException();
                }
                h81 h81Var = this.b;
                h54 h54VarF = h81Var.k.f(h81Var.l, (cx1) f81Var.d);
                synchronized (this.b.o) {
                    try {
                        k66 k66Var = this.b.y;
                        if (k66Var != null && (au3Var = h54VarF.b) != null) {
                            ((b33) k66Var.x).c(new au3(au3Var.a, au3Var.b, au3Var.c, au3Var.d, SystemClock.elapsedRealtime() - f81Var.c, au3Var.f));
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                objJ = h54VarF;
            }
        } catch (i54 e) {
            f81 f81Var2 = (f81) message.obj;
            objJ = e;
            if (f81Var2.b) {
                int i2 = f81Var2.e + 1;
                f81Var2.e = i2;
                this.b.i.getClass();
                objJ = e;
                if (i2 <= 3) {
                    au3 au3Var2 = new au3(e.x, e.y, e.z, SystemClock.elapsedRealtime(), SystemClock.elapsedRealtime() - f81Var2.c, e.A);
                    Throwable g81Var = e.getCause() instanceof IOException ? (IOException) e.getCause() : new g81(e.getCause());
                    wo4 wo4Var = this.b.i;
                    int i3 = f81Var2.e;
                    wo4Var.getClass();
                    while (true) {
                        if (g81Var == null) {
                            jMin = Math.min((i3 - 1) * 1000, 5000);
                            break;
                        }
                        if ((g81Var instanceof b15) || (g81Var instanceof FileNotFoundException) || (g81Var instanceof xu2) || (g81Var instanceof mu3) || ((g81Var instanceof z21) && ((z21) g81Var).x == 2008)) {
                            jMin = -9223372036854775807L;
                            break;
                        }
                        g81Var = g81Var.getCause();
                    }
                    objJ = e;
                    if (jMin != -9223372036854775807L) {
                        synchronized (this.b.o) {
                            k66 k66Var2 = this.b.y;
                            if (k66Var2 != null) {
                                ((b33) k66Var2.x).c(au3Var2);
                            }
                            synchronized (this) {
                                try {
                                    if (!this.a) {
                                        sendMessageDelayed(Message.obtain(message), jMin);
                                        return;
                                    }
                                    objJ = e;
                                } catch (Throwable th2) {
                                    throw th2;
                                }
                            }
                        }
                    }
                }
            }
        } catch (Exception e2) {
            q40.J("DefaultDrmSession", "Key/provisioning request produced an unexpected exception. Not retrying.", e2);
            objJ = e2;
        }
        wo4 wo4Var2 = this.b.i;
        long j = f81Var.a;
        wo4Var2.getClass();
        synchronized (this) {
            try {
                if (!this.a) {
                    this.b.n.obtainMessage(message.what, Pair.create(f81Var.d, objJ)).sendToTarget();
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }
}
