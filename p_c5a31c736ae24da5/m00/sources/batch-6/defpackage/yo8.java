package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.Looper;
import android.os.Messenger;
import android.util.Log;
import android.util.SparseArray;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class yo8 implements ServiceConnection {
    public final ArrayDeque A;
    public final SparseArray B;
    public final /* synthetic */ mr8 C;
    public int x = 0;
    public final Messenger y;
    public ca7 z;

    public yo8(mr8 mr8Var) {
        this.C = mr8Var;
        nm5 nm5Var = new nm5(Looper.getMainLooper(), new gn2(2, this), 4);
        Looper.getMainLooper();
        this.y = new Messenger(nm5Var);
        this.A = new ArrayDeque();
        this.B = new SparseArray();
    }

    public final synchronized void a(String str) {
        b(str, null);
    }

    public final synchronized void b(String str, SecurityException securityException) {
        try {
            if (Log.isLoggable("MessengerIpcClient", 3)) {
                Log.d("MessengerIpcClient", "Disconnected: ".concat(String.valueOf(str)));
            }
            int i = this.x;
            if (i == 0) {
                throw new IllegalStateException();
            }
            if (i != 1 && i != 2) {
                if (i != 3) {
                    return;
                }
                this.x = 4;
                return;
            }
            if (Log.isLoggable("MessengerIpcClient", 2)) {
                Log.v("MessengerIpcClient", "Unbinding service");
            }
            this.x = 4;
            k66.s().x((Context) this.C.b, this);
            lr8 lr8Var = new lr8(str, securityException);
            Iterator it = this.A.iterator();
            while (it.hasNext()) {
                ((vq8) it.next()).b(lr8Var);
            }
            this.A.clear();
            int i2 = 0;
            while (true) {
                int size = this.B.size();
                SparseArray sparseArray = this.B;
                if (i2 >= size) {
                    sparseArray.clear();
                    return;
                } else {
                    ((vq8) sparseArray.valueAt(i2)).b(lr8Var);
                    i2++;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void c() {
        try {
            if (this.x == 2 && this.A.isEmpty() && this.B.size() == 0) {
                if (Log.isLoggable("MessengerIpcClient", 2)) {
                    Log.v("MessengerIpcClient", "Finished handling requests, unbinding");
                }
                this.x = 3;
                k66.s().x((Context) this.C.b, this);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized boolean d(vq8 vq8Var) {
        int i = this.x;
        if (i != 0) {
            if (i == 1) {
                this.A.add(vq8Var);
                return true;
            }
            if (i != 2) {
                return false;
            }
            this.A.add(vq8Var);
            ((ScheduledExecutorService) this.C.c).execute(new hj8(this, 0));
            return true;
        }
        this.A.add(vq8Var);
        if (this.x != 0) {
            throw new IllegalStateException();
        }
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Starting bind to GmsCore");
        }
        this.x = 1;
        Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
        intent.setPackage("com.google.android.gms");
        try {
            if (k66.s().l((Context) this.C.b, intent, this, 1)) {
                ((ScheduledExecutorService) this.C.c).schedule(new hj8(this, 1), 30L, TimeUnit.SECONDS);
            } else {
                a("Unable to bind to service");
            }
        } catch (SecurityException e) {
            b("Unable to bind to service", e);
        }
        return true;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Service connected");
        }
        ((ScheduledExecutorService) this.C.c).execute(new e98(this, iBinder, 6, false));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Service disconnected");
        }
        ((ScheduledExecutorService) this.C.c).execute(new hj8(this, 2));
    }
}
