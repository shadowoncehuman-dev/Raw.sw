package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class mr8 {
    public static mr8 e;
    public static HandlerThread f;
    public static Handler g;
    public int a;
    public Object b;
    public Object c;
    public Object d;

    public mr8(int i, String str, int i2, ArrayList arrayList, byte[] bArr) {
        this.b = str;
        this.a = i2;
        this.c = arrayList == null ? Collections.EMPTY_LIST : Collections.unmodifiableList(arrayList);
        this.d = bArr;
    }

    public static void a(SparseIntArray sparseIntArray, long j) {
        if (sparseIntArray != null) {
            int i = (int) ((500000 + j) / 1000000);
            if (j >= 0) {
                sparseIntArray.put(i, sparseIntArray.get(i) + 1);
            }
        }
    }

    public static synchronized mr8 e(Context context) {
        try {
            if (e == null) {
                ScheduledExecutorService scheduledExecutorServiceUnconfigurableScheduledExecutorService = Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1, new zi4("MessengerIpcClient", 0)));
                mr8 mr8Var = new mr8();
                mr8Var.d = new yo8(mr8Var);
                mr8Var.a = 1;
                mr8Var.c = scheduledExecutorServiceUnconfigurableScheduledExecutorService;
                mr8Var.b = context.getApplicationContext();
                e = mr8Var;
            }
        } catch (Throwable th) {
            throw th;
        }
        return e;
    }

    public lq4 b() throws RemoteException {
        if (this.a != 2 || ((dw2) this.c) == null || ((s53) this.d) == null) {
            a66.m("Service not connected. Please start a connection before using the service.");
            return null;
        }
        Bundle bundle = new Bundle();
        bundle.putString("package_name", ((Context) this.b).getPackageName());
        try {
            return new lq4(1, ((bw2) ((dw2) this.c)).a(bundle));
        } catch (RemoteException e2) {
            a51.q("RemoteException getting install referrer information");
            this.a = 0;
            throw e2;
        }
    }

    public int c() {
        int i = this.a;
        if (i != 2) {
            return i != 3 ? 0 : 512;
        }
        return 2048;
    }

    public void d() {
        HandlerThread handlerThread;
        synchronized (this.b) {
            try {
                t78.s(this.a > 0);
                int i = this.a - 1;
                this.a = i;
                if (i == 0 && (handlerThread = (HandlerThread) this.d) != null) {
                    handlerThread.quit();
                    this.d = null;
                    this.c = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public synchronized or8 f(vq8 vq8Var) {
        try {
            if (Log.isLoggable("MessengerIpcClient", 3)) {
                Log.d("MessengerIpcClient", "Queueing ".concat(vq8Var.toString()));
            }
            if (!((yo8) this.d).d(vq8Var)) {
                yo8 yo8Var = new yo8(this);
                this.d = yo8Var;
                yo8Var.d(vq8Var);
            }
        } catch (Throwable th) {
            throw th;
        }
        return vq8Var.b.a;
    }
}
