package defpackage;

import android.app.ActivityManager;
import android.app.Application;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.util.Log;
import android.util.SparseIntArray;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class zo2 implements Handler.Callback {
    public static final Status M = new Status(4, "Sign-out occurred while this API call was in progress.", null, null);
    public static final Status N = new Status(4, "The user must be signed in to make this API call.", null, null);
    public static final Object O = new Object();
    public static zo2 P;
    public d98 A;
    public final Context B;
    public final vo2 C;
    public final hv7 D;
    public final AtomicInteger E;
    public final AtomicInteger F;
    public final ConcurrentHashMap G;
    public a88 H;
    public final tk I;
    public final tk J;
    public final nm5 K;
    public volatile boolean L;
    public long x;
    public boolean y;
    public j87 z;

    public zo2(Context context, Looper looper) {
        vo2 vo2Var = vo2.e;
        this.x = 10000L;
        this.y = false;
        this.E = new AtomicInteger(1);
        this.F = new AtomicInteger(0);
        this.G = new ConcurrentHashMap(5, 0.75f, 1);
        this.H = null;
        this.I = new tk(0);
        this.J = new tk(0);
        this.L = true;
        this.B = context;
        nm5 nm5Var = new nm5(looper, this, 1);
        Looper.getMainLooper();
        this.K = nm5Var;
        this.C = vo2Var;
        this.D = new hv7(2);
        PackageManager packageManager = context.getPackageManager();
        if (a51.q == null) {
            a51.q = Boolean.valueOf(v05.S() && packageManager.hasSystemFeature("android.hardware.type.automotive"));
        }
        if (a51.q.booleanValue()) {
            this.L = false;
        }
        nm5Var.sendMessage(nm5Var.obtainMessage(6));
    }

    public static Status d(de deVar, xp0 xp0Var) {
        return new Status(17, pa3.l("API: ", (String) deVar.b.z, " is not available on this device. Connection failed with: ", String.valueOf(xp0Var)), xp0Var.z, xp0Var);
    }

    public static zo2 f(Context context) {
        zo2 zo2Var;
        HandlerThread handlerThread;
        synchronized (O) {
            if (P == null) {
                synchronized (yp8.g) {
                    try {
                        handlerThread = yp8.i;
                        if (handlerThread == null) {
                            HandlerThread handlerThread2 = new HandlerThread("GoogleApiHandler", 9);
                            yp8.i = handlerThread2;
                            handlerThread2.start();
                            handlerThread = yp8.i;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                Looper looper = handlerThread.getLooper();
                Context applicationContext = context.getApplicationContext();
                int i = vo2.c;
                P = new zo2(applicationContext, looper);
            }
            zo2Var = P;
        }
        return zo2Var;
    }

    public final void a(a88 a88Var) {
        synchronized (O) {
            try {
                if (this.H != a88Var) {
                    this.H = a88Var;
                    this.I.clear();
                }
                this.I.addAll(a88Var.C);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean b() {
        if (this.y) {
            return false;
        }
        l66 l66Var = (l66) k66.r().x;
        if (l66Var != null && !l66Var.y) {
            return false;
        }
        int i = ((SparseIntArray) this.D.x).get(203400000, -1);
        return i == -1 || i == 0;
    }

    public final boolean c(xp0 xp0Var, int i) {
        vo2 vo2Var = this.C;
        vo2Var.getClass();
        Context context = this.B;
        if (!u53.t(context)) {
            int i2 = xp0Var.y;
            PendingIntent activity = xp0Var.z;
            if (!((i2 == 0 || activity == null) ? false : true)) {
                activity = null;
                Intent intentA = vo2Var.a(i2, context, null);
                if (intentA != null) {
                    activity = PendingIntent.getActivity(context, 0, intentA, 201326592);
                }
            }
            if (activity != null) {
                int i3 = GoogleApiActivity.y;
                Intent intent = new Intent(context, (Class<?>) GoogleApiActivity.class);
                intent.putExtra("pending_intent", activity);
                intent.putExtra("failing_client_id", i);
                intent.putExtra("notify_manager", true);
                vo2Var.h(context, i2, PendingIntent.getActivity(context, 0, intent, g98.a | 134217728));
                return true;
            }
        }
        return false;
    }

    public final d88 e(uo2 uo2Var) {
        de deVar = uo2Var.e;
        ConcurrentHashMap concurrentHashMap = this.G;
        d88 d88Var = (d88) concurrentHashMap.get(deVar);
        if (d88Var == null) {
            d88Var = new d88(this, uo2Var);
            concurrentHashMap.put(deVar, d88Var);
        }
        if (d88Var.h.j()) {
            this.J.add(deVar);
        }
        d88Var.m();
        return d88Var;
    }

    public final void g(xp0 xp0Var, int i) {
        if (c(xp0Var, i)) {
            return;
        }
        nm5 nm5Var = this.K;
        nm5Var.sendMessage(nm5Var.obtainMessage(5, i, 0, xp0Var));
    }

    /* JADX WARN: Code duplicated, block: B:176:0x0362 */
    /* JADX WARN: Code duplicated, block: B:178:0x0368 */
    /* JADX WARN: Code duplicated, block: B:180:0x0386 */
    /* JADX WARN: Code duplicated, block: B:182:0x0390 */
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        d88 d88Var;
        int i;
        boolean z;
        v22[] v22VarArrG;
        Context context = this.B;
        tk tkVar = this.J;
        nm5 nm5Var = this.K;
        ConcurrentHashMap concurrentHashMap = this.G;
        int i2 = message.what;
        switch (i2) {
            case 1:
                this.x = true == ((Boolean) message.obj).booleanValue() ? 10000L : 300000L;
                nm5Var.removeMessages(12);
                Iterator it = concurrentHashMap.keySet().iterator();
                while (it.hasNext()) {
                    nm5Var.sendMessageDelayed(nm5Var.obtainMessage(12, (de) it.next()), this.x);
                }
                return true;
            case 2:
                message.obj.getClass();
                q80.b();
                return false;
            case 3:
                for (d88 d88Var2 : concurrentHashMap.values()) {
                    lq7.h(d88Var2.s.K);
                    d88Var2.q = null;
                    d88Var2.m();
                }
                return true;
            case 4:
            case 8:
            case 13:
                m88 m88Var = (m88) message.obj;
                uo2 uo2Var = m88Var.c;
                a98 a98Var = m88Var.a;
                d88 d88VarE = (d88) concurrentHashMap.get(uo2Var.e);
                if (d88VarE == null) {
                    d88VarE = e(m88Var.c);
                }
                if (!d88VarE.h.j() || this.F.get() == m88Var.b) {
                    d88VarE.n(a98Var);
                    return true;
                }
                a98Var.a(M);
                d88VarE.q();
                return true;
            case 5:
                int i3 = message.arg1;
                xp0 xp0Var = (xp0) message.obj;
                Iterator it2 = concurrentHashMap.values().iterator();
                do {
                    if (it2.hasNext()) {
                        d88Var = (d88) it2.next();
                    } else {
                        d88Var = null;
                    }
                    if (d88Var != null) {
                        Log.wtf("GoogleApiManager", bv0.g("Could not find API instance ", i3, " while trying to fail enqueued calls."), new Exception());
                        return true;
                    }
                    i = xp0Var.y;
                    if (i == 13) {
                        d88Var.c(d(d88Var.i, xp0Var));
                        return true;
                    }
                    this.C.getClass();
                    int i4 = bp2.e;
                    d88Var.c(new Status(17, pa3.l("Error resolution was canceled by the user, original error message: ", xp0.b(i), ": ", xp0Var.A), null, null));
                    return true;
                } while (d88Var.m != i3);
                if (d88Var != null) {
                    Log.wtf("GoogleApiManager", bv0.g("Could not find API instance ", i3, " while trying to fail enqueued calls."), new Exception());
                    return true;
                }
                i = xp0Var.y;
                if (i == 13) {
                    d88Var.c(d(d88Var.i, xp0Var));
                    return true;
                }
                this.C.getClass();
                int i5 = bp2.e;
                d88Var.c(new Status(17, pa3.l("Error resolution was canceled by the user, original error message: ", xp0.b(i), ": ", xp0Var.A), null, null));
                return true;
            case 6:
                if (context.getApplicationContext() instanceof Application) {
                    tv.a((Application) context.getApplicationContext());
                    tv tvVar = tv.B;
                    c88 c88Var = new c88(this);
                    tvVar.getClass();
                    synchronized (tvVar) {
                        tvVar.z.add(c88Var);
                        break;
                    }
                    AtomicBoolean atomicBoolean = tvVar.x;
                    AtomicBoolean atomicBoolean2 = tvVar.y;
                    if (atomicBoolean2.get()) {
                        z = atomicBoolean.get();
                    } else {
                        Boolean boolValueOf = vj8.g;
                        if (boolValueOf == null) {
                            if (Build.VERSION.SDK_INT >= 28) {
                                boolValueOf = Boolean.valueOf(vv3.v());
                            } else {
                                try {
                                    Object objInvoke = Process.class.getDeclaredMethod("isIsolated", null).invoke(null, null);
                                    Object[] objArr = new Object[0];
                                    if (objInvoke == null) {
                                        throw new qr8(l70.S("expected a non-null reference", objArr));
                                    }
                                    boolValueOf = (Boolean) objInvoke;
                                } catch (ReflectiveOperationException unused) {
                                    boolValueOf = Boolean.FALSE;
                                }
                            }
                            vj8.g = boolValueOf;
                        }
                        if (boolValueOf.booleanValue()) {
                            z = true;
                        } else {
                            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
                            ActivityManager.getMyMemoryState(runningAppProcessInfo);
                            if (!atomicBoolean2.getAndSet(true) && runningAppProcessInfo.importance > 100) {
                                atomicBoolean.set(true);
                            }
                            z = atomicBoolean.get();
                        }
                    }
                    if (!z) {
                        this.x = 300000L;
                    }
                }
                return true;
            case 7:
                e((uo2) message.obj);
                return true;
            case 9:
                if (concurrentHashMap.containsKey(message.obj)) {
                    d88 d88Var3 = (d88) concurrentHashMap.get(message.obj);
                    lq7.h(d88Var3.s.K);
                    if (d88Var3.o) {
                        d88Var3.m();
                        return true;
                    }
                }
                return true;
            case 10:
                tkVar.getClass();
                jk jkVar = new jk(tkVar);
                while (jkVar.hasNext()) {
                    d88 d88Var4 = (d88) concurrentHashMap.remove((de) jkVar.next());
                    if (d88Var4 != null) {
                        d88Var4.q();
                    }
                }
                tkVar.clear();
                return true;
            case 11:
                if (concurrentHashMap.containsKey(message.obj)) {
                    d88 d88Var5 = (d88) concurrentHashMap.get(message.obj);
                    zo2 zo2Var = d88Var5.s;
                    lq7.h(zo2Var.K);
                    boolean z2 = d88Var5.o;
                    if (z2) {
                        de deVar = d88Var5.i;
                        nm5 nm5Var2 = d88Var5.s.K;
                        if (z2) {
                            nm5Var2.removeMessages(11, deVar);
                            nm5Var2.removeMessages(9, deVar);
                            d88Var5.o = false;
                        }
                        d88Var5.c(zo2Var.C.b(zo2Var.B, wo2.a) == 18 ? new Status(21, "Connection timed out waiting for Google Play services update to complete.", null, null) : new Status(22, "API failed to connect while resuming due to an unknown error.", null, null));
                        d88Var5.h.b("Timing out connection while resuming.");
                        return true;
                    }
                }
                return true;
            case 12:
                if (concurrentHashMap.containsKey(message.obj)) {
                    d88 d88Var6 = (d88) concurrentHashMap.get(message.obj);
                    lq7.h(d88Var6.s.K);
                    ud udVar = d88Var6.h;
                    if (udVar.isConnected() && d88Var6.l.isEmpty()) {
                        ca7 ca7Var = d88Var6.j;
                        if (((Map) ca7Var.x).isEmpty() && ((Map) ca7Var.y).isEmpty()) {
                            udVar.b("Timing out service connection.");
                            return true;
                        }
                        d88Var6.j();
                    }
                    return true;
                }
                return true;
            case 14:
                message.obj.getClass();
                q80.b();
                return false;
            case 15:
                e88 e88Var = (e88) message.obj;
                if (concurrentHashMap.containsKey(e88Var.a)) {
                    d88 d88Var7 = (d88) concurrentHashMap.get(e88Var.a);
                    if (d88Var7.p.contains(e88Var) && !d88Var7.o) {
                        if (d88Var7.h.isConnected()) {
                            d88Var7.g();
                            return true;
                        }
                        d88Var7.m();
                        return true;
                    }
                }
                return true;
            case 16:
                e88 e88Var2 = (e88) message.obj;
                if (concurrentHashMap.containsKey(e88Var2.a)) {
                    d88 d88Var8 = (d88) concurrentHashMap.get(e88Var2.a);
                    ArrayList arrayList = d88Var8.p;
                    zo2 zo2Var2 = d88Var8.s;
                    LinkedList<a98> linkedList = d88Var8.g;
                    if (arrayList.remove(e88Var2)) {
                        zo2Var2.K.removeMessages(15, e88Var2);
                        zo2Var2.K.removeMessages(16, e88Var2);
                        v22 v22Var = e88Var2.b;
                        ArrayList arrayList2 = new ArrayList(linkedList.size());
                        for (a98 a98Var2 : linkedList) {
                            if ((a98Var2 instanceof g88) && (v22VarArrG = ((g88) a98Var2).g(d88Var8)) != null) {
                                int length = v22VarArrG.length;
                                for (int i6 = 0; i6 < length; i6++) {
                                    if (ek8.n(v22VarArrG[i6], v22Var)) {
                                        if (i6 < 0) {
                                        }
                                        arrayList2.add(a98Var2);
                                    }
                                    break;
                                }
                            }
                        }
                        int size = arrayList2.size();
                        for (int i7 = 0; i7 < size; i7++) {
                            a98 a98Var3 = (a98) arrayList2.get(i7);
                            linkedList.remove(a98Var3);
                            a98Var3.b(new en7(v22Var));
                        }
                    }
                }
                return true;
            case 17:
                j87 j87Var = this.z;
                if (j87Var != null) {
                    if (j87Var.x > 0 || b()) {
                        if (this.A == null) {
                            this.A = new d98(this.B, null, d98.k, k87.y, to2.c);
                        }
                        this.A.c(j87Var);
                    }
                    this.z = null;
                    return true;
                }
                return true;
            case 18:
                l88 l88Var = (l88) message.obj;
                long j = l88Var.c;
                ud4 ud4Var = l88Var.a;
                int i8 = l88Var.b;
                if (j == 0) {
                    j87 j87Var2 = new j87(i8, Arrays.asList(ud4Var));
                    if (this.A == null) {
                        this.A = new d98(this.B, null, d98.k, k87.y, to2.c);
                    }
                    this.A.c(j87Var2);
                    return true;
                }
                j87 j87Var3 = this.z;
                if (j87Var3 != null) {
                    List list = j87Var3.y;
                    if (j87Var3.x != i8 || (list != null && list.size() >= l88Var.d)) {
                        nm5Var.removeMessages(17);
                        j87 j87Var4 = this.z;
                        if (j87Var4 != null) {
                            if (j87Var4.x > 0 || b()) {
                                if (this.A == null) {
                                    this.A = new d98(this.B, null, d98.k, k87.y, to2.c);
                                }
                                this.A.c(j87Var4);
                            }
                            this.z = null;
                        }
                    } else {
                        j87 j87Var5 = this.z;
                        if (j87Var5.y == null) {
                            j87Var5.y = new ArrayList();
                        }
                        j87Var5.y.add(ud4Var);
                    }
                }
                if (this.z == null) {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(ud4Var);
                    this.z = new j87(i8, arrayList3);
                    nm5Var.sendMessageDelayed(nm5Var.obtainMessage(17), l88Var.c);
                    return true;
                }
                return true;
            case 19:
                this.y = false;
                return true;
            default:
                Log.w("GoogleApiManager", "Unknown message id: " + i2);
                return false;
        }
    }
}
