package defpackage;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.HandlerThread;
import android.os.Looper;
import java.util.HashMap;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class yp8 {
    public static final Object g = new Object();
    public static yp8 h;
    public static HandlerThread i;
    public final HashMap a = new HashMap();
    public final Context b;
    public volatile nm5 c;
    public final k66 d;
    public final long e;
    public final long f;

    public yp8(Context context, Looper looper) {
        gn2 gn2Var = new gn2(3, this);
        this.b = context.getApplicationContext();
        nm5 nm5Var = new nm5(looper, gn2Var, 5);
        Looper.getMainLooper();
        this.c = nm5Var;
        this.d = k66.s();
        this.e = 5000L;
        this.f = 300000L;
    }

    public static yp8 a(Context context) {
        synchronized (g) {
            try {
                if (h == null) {
                    h = new yp8(context.getApplicationContext(), context.getMainLooper());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return h;
    }

    public final xp0 b(qm8 qm8Var, xe8 xe8Var, String str, Executor executor) {
        xp0 xp0VarA;
        HashMap map = this.a;
        synchronized (map) {
            try {
                sn8 sn8Var = (sn8) map.get(qm8Var);
                if (executor == null) {
                    executor = null;
                }
                if (sn8Var == null) {
                    sn8Var = new sn8(this, qm8Var);
                    sn8Var.x.put(xe8Var, xe8Var);
                    xp0VarA = sn8Var.a(str, executor);
                    map.put(qm8Var, sn8Var);
                } else {
                    this.c.removeMessages(0, qm8Var);
                    if (sn8Var.x.containsKey(xe8Var)) {
                        String string = qm8Var.toString();
                        StringBuilder sb = new StringBuilder(string.length() + 81);
                        sb.append("Trying to bind a GmsServiceConnection that was already connected before.  config=");
                        sb.append(string);
                        throw new IllegalStateException(sb.toString());
                    }
                    sn8Var.x.put(xe8Var, xe8Var);
                    int i2 = sn8Var.y;
                    if (i2 == 1) {
                        xe8Var.onServiceConnected(sn8Var.C, sn8Var.A);
                        xp0VarA = null;
                    } else if (i2 != 2) {
                        xp0VarA = null;
                    } else {
                        xp0VarA = sn8Var.a(str, executor);
                    }
                }
                if (sn8Var.z) {
                    return xp0.C;
                }
                if (xp0VarA == null) {
                    xp0VarA = new xp0(-1, null, null);
                }
                return xp0VarA;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c(String str, ServiceConnection serviceConnection, boolean z) {
        qm8 qm8Var = new qm8(str, z);
        lq7.m(serviceConnection, "ServiceConnection must not be null");
        HashMap map = this.a;
        synchronized (map) {
            try {
                sn8 sn8Var = (sn8) map.get(qm8Var);
                if (sn8Var == null) {
                    String string = qm8Var.toString();
                    StringBuilder sb = new StringBuilder(string.length() + 50);
                    sb.append("Nonexistent connection status for service config: ");
                    sb.append(string);
                    throw new IllegalStateException(sb.toString());
                }
                if (!sn8Var.x.containsKey(serviceConnection)) {
                    String string2 = qm8Var.toString();
                    StringBuilder sb2 = new StringBuilder(string2.length() + 76);
                    sb2.append("Trying to unbind a GmsServiceConnection  that was not bound before.  config=");
                    sb2.append(string2);
                    throw new IllegalStateException(sb2.toString());
                }
                sn8Var.x.remove(serviceConnection);
                if (sn8Var.x.isEmpty()) {
                    this.c.sendMessageDelayed(this.c.obtainMessage(0, qm8Var), this.e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
