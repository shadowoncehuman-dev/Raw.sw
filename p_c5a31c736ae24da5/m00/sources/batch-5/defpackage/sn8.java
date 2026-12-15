package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.IBinder;
import android.os.StrictMode;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class sn8 implements ServiceConnection {
    public IBinder A;
    public final qm8 B;
    public ComponentName C;
    public final /* synthetic */ yp8 D;
    public final HashMap x = new HashMap();
    public int y = 2;
    public boolean z;

    public sn8(yp8 yp8Var, qm8 qm8Var) {
        this.D = yp8Var;
        this.B = qm8Var;
    }

    public final xp0 a(String str, Executor executor) {
        try {
            Intent intentA = ib8.a(this.D.b, this.B);
            this.y = 3;
            StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
            if (Build.VERSION.SDK_INT >= 31) {
                StrictMode.setVmPolicy(id8.a(new StrictMode.VmPolicy.Builder(vmPolicy)).build());
            }
            try {
                yp8 yp8Var = this.D;
                k66 k66Var = yp8Var.d;
                Context context = yp8Var.b;
                qm8 qm8Var = this.B;
                boolean z = k66Var.z(context, str, intentA, this, 4225, executor);
                this.z = z;
                if (z) {
                    yp8Var.c.sendMessageDelayed(yp8Var.c.obtainMessage(1, qm8Var), yp8Var.f);
                    return xp0.C;
                }
                this.y = 2;
                try {
                    yp8Var.d.x(yp8Var.b, this);
                } catch (IllegalArgumentException unused) {
                }
                return new xp0(16, null, null);
            } finally {
                StrictMode.setVmPolicy(vmPolicy);
            }
        } catch (cb8 e) {
            return e.x;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        onServiceDisconnected(componentName);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        yp8 yp8Var = this.D;
        synchronized (yp8Var.a) {
            try {
                yp8Var.c.removeMessages(1, this.B);
                this.A = iBinder;
                this.C = componentName;
                Iterator it = this.x.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceConnected(componentName, iBinder);
                }
                this.y = 1;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        yp8 yp8Var = this.D;
        synchronized (yp8Var.a) {
            try {
                yp8Var.c.removeMessages(1, this.B);
                this.A = null;
                this.C = componentName;
                Iterator it = this.x.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceDisconnected(componentName);
                }
                this.y = 2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
