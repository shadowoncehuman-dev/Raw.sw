package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Messenger;
import android.os.PowerManager;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseArray;
import com.facebook.imageutils.TiffUtil;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.WeakHashMap;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ca7 implements il2 {
    public final Object x;
    public Object y;

    public ca7(int i) {
        switch (i) {
            case TiffUtil.TIFF_TYPE_SHORT /* 3 */:
                this.x = new HashMap();
                this.y = new dc8(6);
                dc8 dc8Var = new dc8(0);
                vc8 vc8Var = vc8.C;
                ArrayList arrayList = dc8Var.a;
                arrayList.add(vc8Var);
                arrayList.add(vc8.D);
                arrayList.add(vc8.E);
                arrayList.add(vc8.F);
                arrayList.add(vc8.G);
                arrayList.add(vc8.H);
                arrayList.add(vc8.I);
                d(dc8Var);
                dc8 dc8Var2 = new dc8(1);
                vc8 vc8Var2 = vc8.T;
                ArrayList arrayList2 = dc8Var2.a;
                arrayList2.add(vc8Var2);
                arrayList2.add(vc8.g0);
                arrayList2.add(vc8.h0);
                arrayList2.add(vc8.i0);
                arrayList2.add(vc8.j0);
                arrayList2.add(vc8.l0);
                arrayList2.add(vc8.m0);
                arrayList2.add(vc8.r0);
                d(dc8Var2);
                dc8 dc8Var3 = new dc8(2);
                vc8 vc8Var3 = vc8.A;
                ArrayList arrayList3 = dc8Var3.a;
                arrayList3.add(vc8Var3);
                arrayList3.add(vc8.J);
                arrayList3.add(vc8.K);
                arrayList3.add(vc8.L);
                arrayList3.add(vc8.Q);
                arrayList3.add(vc8.N);
                arrayList3.add(vc8.R);
                arrayList3.add(vc8.V);
                arrayList3.add(vc8.k0);
                arrayList3.add(vc8.w0);
                arrayList3.add(vc8.z0);
                arrayList3.add(vc8.C0);
                arrayList3.add(vc8.D0);
                d(dc8Var3);
                dc8 dc8Var4 = new dc8(3);
                vc8 vc8Var4 = vc8.z;
                ArrayList arrayList4 = dc8Var4.a;
                arrayList4.add(vc8Var4);
                arrayList4.add(vc8.q0);
                arrayList4.add(vc8.t0);
                d(dc8Var4);
                dc8 dc8Var5 = new dc8(4);
                vc8 vc8Var5 = vc8.W;
                ArrayList arrayList5 = dc8Var5.a;
                arrayList5.add(vc8Var5);
                arrayList5.add(vc8.X);
                arrayList5.add(vc8.Y);
                arrayList5.add(vc8.Z);
                arrayList5.add(vc8.a0);
                arrayList5.add(vc8.b0);
                arrayList5.add(vc8.c0);
                arrayList5.add(vc8.H0);
                d(dc8Var5);
                dc8 dc8Var6 = new dc8(5);
                vc8 vc8Var6 = vc8.y;
                ArrayList arrayList6 = dc8Var6.a;
                arrayList6.add(vc8Var6);
                arrayList6.add(vc8.S);
                arrayList6.add(vc8.n0);
                arrayList6.add(vc8.o0);
                arrayList6.add(vc8.p0);
                arrayList6.add(vc8.u0);
                arrayList6.add(vc8.v0);
                arrayList6.add(vc8.x0);
                arrayList6.add(vc8.y0);
                arrayList6.add(vc8.B0);
                d(dc8Var6);
                dc8 dc8Var7 = new dc8(7);
                vc8 vc8Var7 = vc8.B;
                ArrayList arrayList7 = dc8Var7.a;
                arrayList7.add(vc8Var7);
                arrayList7.add(vc8.M);
                arrayList7.add(vc8.O);
                arrayList7.add(vc8.P);
                arrayList7.add(vc8.U);
                arrayList7.add(vc8.d0);
                arrayList7.add(vc8.e0);
                arrayList7.add(vc8.f0);
                arrayList7.add(vc8.s0);
                arrayList7.add(vc8.A0);
                arrayList7.add(vc8.E0);
                arrayList7.add(vc8.F0);
                arrayList7.add(vc8.G0);
                d(dc8Var7);
                break;
            default:
                this.x = Collections.synchronizedMap(new WeakHashMap());
                this.y = Collections.synchronizedMap(new WeakHashMap());
                break;
        }
    }

    public static void a(ca7 ca7Var, boolean z, boolean z2) {
        synchronized (ca7Var) {
            boolean z3 = false;
            if (z && ((PowerManager.WakeLock) ca7Var.y) == null) {
                if (((Context) ca7Var.x).checkSelfPermission("android.permission.WAKE_LOCK") != 0) {
                    q40.I("WakeLockManager", "WAKE_LOCK permission not granted, can't acquire wake lock for playback");
                    return;
                }
                PowerManager powerManager = (PowerManager) ((Context) ca7Var.x).getSystemService("power");
                if (powerManager == null) {
                    q40.I("WakeLockManager", "PowerManager is null, therefore not creating the WakeLock.");
                    return;
                } else {
                    PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(1, "ExoPlayer:WakeLockManager");
                    ca7Var.y = wakeLockNewWakeLock;
                    wakeLockNewWakeLock.setReferenceCounted(false);
                }
            }
            PowerManager.WakeLock wakeLock = (PowerManager.WakeLock) ca7Var.y;
            if (wakeLock == null) {
                return;
            }
            if (z && z2) {
                z3 = true;
            }
            if (z3) {
                wakeLock.acquire();
            } else {
                wakeLock.release();
            }
        }
    }

    public void b(boolean z, Status status) {
        HashMap map;
        HashMap map2;
        synchronized (((Map) this.x)) {
            map = new HashMap((Map) this.x);
        }
        synchronized (((Map) this.y)) {
            map2 = new HashMap((Map) this.y);
        }
        for (Map.Entry entry : map.entrySet()) {
            if (z || ((Boolean) entry.getValue()).booleanValue()) {
                ((BasePendingResult) entry.getKey()).c(status);
            }
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            if (z || ((Boolean) entry2.getValue()).booleanValue()) {
                ((t77) entry2.getKey()).c(new zd(status));
            }
        }
    }

    public void c() {
        ni8 ni8Var = (ni8) ((fl8) this.y).y;
        ph8 ph8Var = ni8Var.B;
        ni8.e(ph8Var);
        SparseArray sparseArrayM1 = ph8Var.m1();
        ao8 ao8Var = (ao8) this.x;
        sparseArrayM1.put(ao8Var.z, Long.valueOf(ao8Var.y));
        ph8 ph8Var2 = ni8Var.B;
        ni8.e(ph8Var2);
        int[] iArr = new int[sparseArrayM1.size()];
        long[] jArr = new long[sparseArrayM1.size()];
        for (int i = 0; i < sparseArrayM1.size(); i++) {
            iArr[i] = sparseArrayM1.keyAt(i);
            jArr[i] = ((Long) sparseArrayM1.valueAt(i)).longValue();
        }
        Bundle bundle = new Bundle();
        bundle.putIntArray("uriSources", iArr);
        bundle.putLongArray("uriTimestamps", jArr);
        ph8Var2.L.X(bundle);
    }

    public void d(dc8 dc8Var) {
        Iterator it = dc8Var.a.iterator();
        while (it.hasNext()) {
            ((HashMap) this.x).put(Integer.valueOf(((vc8) it.next()).x).toString(), dc8Var);
        }
    }

    public vb8 e(fk6 fk6Var, vb8 vb8Var) {
        oc8.Q(fk6Var);
        if (!(vb8Var instanceof wb8)) {
            return vb8Var;
        }
        wb8 wb8Var = (wb8) vb8Var;
        ArrayList arrayList = wb8Var.y;
        String str = wb8Var.x;
        HashMap map = (HashMap) this.x;
        return (map.containsKey(str) ? (dc8) map.get(str) : (dc8) this.y).a(str, fk6Var, arrayList);
    }

    @Override // defpackage.il2
    public void g(Throwable th) {
        ao8 ao8Var = (ao8) this.x;
        fl8 fl8Var = (fl8) this.y;
        fl8Var.f1();
        fl8Var.G = false;
        ni8 ni8Var = (ni8) fl8Var.y;
        qb8 qb8Var = ni8Var.A;
        yg8 yg8Var = ni8Var.C;
        int i = 2;
        if (qb8Var.q1(null, xf8.T0)) {
            String message = th.getMessage();
            fl8Var.L = false;
            if (message != null) {
                if ((th instanceof IllegalStateException) || message.contains("garbage collected") || th.getClass().getSimpleName().equals("ServiceUnavailableException")) {
                    if (message.contains("Background")) {
                        fl8Var.L = true;
                    }
                    i = 1;
                } else if ((th instanceof SecurityException) && !message.endsWith("READ_DEVICE_CONFIG")) {
                    i = 3;
                }
            }
        }
        int i2 = i - 1;
        if (i2 == 0) {
            ni8.g(yg8Var);
            yg8Var.G.d(yg8.o1(ni8Var.l().m1()), yg8.o1(th.toString()), "registerTriggerAsync failed with retriable error. Will try later. App ID, throwable");
            fl8Var.H = 1;
            fl8Var.E1().add(ao8Var);
            return;
        }
        if (i2 != 1) {
            ni8.g(yg8Var);
            yg8Var.D.d(yg8.o1(ni8Var.l().m1()), th, "registerTriggerAsync failed. Dropping URI. App ID, Throwable");
            c();
            fl8Var.H = 1;
            fl8Var.F1();
            return;
        }
        fl8Var.E1().add(ao8Var);
        if (fl8Var.H > ((Integer) xf8.w0.a(null)).intValue()) {
            fl8Var.H = 1;
            ni8.g(yg8Var);
            yg8Var.G.d(yg8.o1(ni8Var.l().m1()), yg8.o1(th.toString()), "registerTriggerAsync failed. May try later. App ID, throwable");
            return;
        }
        ni8.g(yg8Var);
        yg8Var.G.e(yg8.o1(ni8Var.l().m1()), yg8.o1(String.valueOf(fl8Var.H)), yg8.o1(th.toString()), "registerTriggerAsync failed. App ID, delay in seconds, throwable");
        int i3 = fl8Var.H;
        if (fl8Var.I == null) {
            fl8Var.I = new bk8(fl8Var, ni8Var, 1);
        }
        fl8Var.I.b(((long) i3) * 1000);
        int i4 = fl8Var.H;
        fl8Var.H = i4 + i4;
    }

    @Override // defpackage.il2
    public void onSuccess(Object obj) {
        fl8 fl8Var = (fl8) this.y;
        fl8Var.f1();
        c();
        fl8Var.G = false;
        fl8Var.H = 1;
        yg8 yg8Var = ((ni8) fl8Var.y).C;
        ni8.g(yg8Var);
        yg8Var.K.c(((ao8) this.x).x, "Successfully registered trigger URI");
        fl8Var.F1();
    }

    public ca7(IBinder iBinder) throws RemoteException {
        String interfaceDescriptor = iBinder.getInterfaceDescriptor();
        if (Objects.equals(interfaceDescriptor, "android.os.IMessenger")) {
            this.x = new Messenger(iBinder);
            this.y = null;
        } else if (Objects.equals(interfaceDescriptor, "com.google.android.gms.iid.IMessengerCompat")) {
            this.y = new he8(iBinder);
            this.x = null;
        } else {
            Log.w("MessengerIpcClient", "Invalid interface descriptor: ".concat(String.valueOf(interfaceDescriptor)));
            throw new RemoteException();
        }
    }

    public ca7(fl8 fl8Var, ao8 ao8Var) {
        this.x = ao8Var;
        this.y = fl8Var;
    }

    public ca7(Executor executor) {
        executor.getClass();
        this.x = executor;
        this.y = new ArrayDeque();
    }

    public ca7(Context context) {
        this.x = context;
    }
}
