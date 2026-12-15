package defpackage;

import android.app.Activity;
import android.app.Application;
import android.graphics.SurfaceTexture;
import android.graphics.Typeface;
import android.os.Build;
import android.os.PowerManager;
import android.os.Process;
import android.view.Surface;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.facebook.react.bridge.JavaScriptExecutorFactory;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactMarker;
import com.facebook.react.bridge.ReactMarkerConstants;
import expo.modules.sqlite.SQLiteModule;
import expo.modules.sqlite.a;
import io.github.expo.modules.v2.react.ReactJSScheduler;
import io.sentry.ILogger;
import io.sentry.ShutdownHookIntegration;
import io.sentry.android.core.ActivityLifecycleIntegration;
import io.sentry.android.core.AnrIntegration;
import io.sentry.android.core.FeedbackShakeIntegration;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.android.core.h0;
import io.sentry.android.core.k2;
import io.sentry.android.core.p2;
import io.sentry.k1;
import io.sentry.k4;
import io.sentry.o1;
import io.sentry.r5;
import io.sentry.util.c;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class wp5 implements Runnable {
    public final /* synthetic */ int x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    public /* synthetic */ wp5(ActivityLifecycleIntegration activityLifecycleIntegration, o1 o1Var, o1 o1Var2) {
        this.x = 24;
        this.y = o1Var;
        this.z = o1Var2;
    }

    private final void a() {
        hv7 hv7Var = (hv7) this.y;
        f61 f61Var = (f61) this.z;
        synchronized (f61Var) {
        }
        rx1 rx1Var = (rx1) hv7Var.y;
        String str = sq7.a;
        y61 y61Var = rx1Var.x.t;
        y9 y9VarS = y61Var.S((z84) y61Var.A.C);
        y61Var.W(y9VarS, 1020, new js(y9VarS, f61Var, 9));
    }

    private final void b() {
        PowerManager.WakeLock wakeLock;
        ca7 ca7Var = (ca7) this.y;
        AtomicBoolean atomicBoolean = (AtomicBoolean) this.z;
        synchronized (ca7Var) {
            if (atomicBoolean.get() && (wakeLock = (PowerManager.WakeLock) ca7Var.y) != null) {
                wakeLock.release();
            }
        }
    }

    private final void c() {
        FeedbackShakeIntegration feedbackShakeIntegration = (FeedbackShakeIntegration) this.y;
        SentryAndroidOptions sentryAndroidOptions = (SentryAndroidOptions) this.z;
        k2 k2Var = feedbackShakeIntegration.y;
        Application application = feedbackShakeIntegration.x;
        ILogger logger = sentryAndroidOptions.getLogger();
        synchronized (k2Var) {
            k2Var.f = logger;
            k2Var.b(application);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        Throwable th;
        p2 p2Var = null;
        switch (this.x) {
            case 0:
                xp5 xp5Var = (xp5) this.y;
                rr5 rr5Var = (rr5) this.z;
                ReactMarker.logMarker(ReactMarkerConstants.REACT_CONTEXT_THREAD_END);
                synchronized (xp5Var.o) {
                    while (xp5Var.n.booleanValue()) {
                        try {
                            xp5Var.o.wait();
                        } catch (InterruptedException unused) {
                        }
                        break;
                    }
                    break;
                }
                xp5Var.m = true;
                try {
                    Process.setThreadPriority(-4);
                    ReactMarker.logMarker(ReactMarkerConstants.VM_INIT);
                    ((JavaScriptExecutorFactory) rr5Var.y).create();
                    throw new UnsupportedOperationException("ReactInstanceManager.createReactContext is unsupported. CatalystInstanceImpl has been removed.");
                } catch (Exception e) {
                    xp5Var.m = false;
                    xp5Var.c = null;
                    xp5Var.f.handleException(e);
                    return;
                }
            case 1:
                ReactJSScheduler.a((Runnable) this.y, (ReactJSScheduler) this.z);
                return;
            case 2:
                lr5 lr5Var = (lr5) this.y;
                lr5Var.e = (Boolean) this.z;
                lr5Var.c();
                return;
            case 3:
                lr5 lr5Var2 = (lr5) this.y;
                lr5Var2.d = (ReactContext) this.z;
                lr5Var2.c();
                return;
            case 4:
                lr5 lr5Var3 = (lr5) this.y;
                kr5 kr5Var = (kr5) this.z;
                synchronized (lr5Var3.c) {
                    try {
                        if (!lr5Var3.c.containsKey(kr5Var.a) || !lr5Var3.a(kr5Var)) {
                            lr5Var3.a.add(kr5Var);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return;
            case 5:
                w06 w06Var = (w06) this.y;
                z06 z06Var = (z06) this.z;
                ViewParent parent = z06Var.getParent();
                ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup != null) {
                    viewGroup.removeView(z06Var);
                }
                w06Var.b = null;
                ReactMarker.removeListener(w06Var.e);
                return;
            case 6:
                ((ve2) this.y).s((Typeface) this.z);
                return;
            case 7:
                ((SQLiteModule) this.y).d.invoke((a) this.z);
                return;
            case 8:
                ou6 ou6Var = (ou6) this.y;
                SurfaceTexture surfaceTexture = (SurfaceTexture) this.z;
                SurfaceTexture surfaceTexture2 = ou6Var.D;
                Surface surface = ou6Var.E;
                Surface surface2 = new Surface(surfaceTexture);
                ou6Var.D = surfaceTexture;
                ou6Var.E = surface2;
                Iterator it = ou6Var.x.iterator();
                while (it.hasNext()) {
                    ((rx1) it.next()).x.t1(surface2);
                }
                if (surfaceTexture2 != null) {
                    surfaceTexture2.release();
                }
                if (surface != null) {
                    surface.release();
                    return;
                }
                return;
            case 9:
                hq6 hq6Var = (hq6) this.y;
                a66 a66Var = (a66) this.z;
                ((ba5) hq6Var.x).I0().bringToFront();
                a66Var.getClass();
                a66.o(hq6Var);
                return;
            case 10:
                hq6 hq6Var2 = (hq6) this.y;
                ViewGroup viewGroup2 = (ViewGroup) this.z;
                if (Build.VERSION.SDK_INT < 31) {
                    ((ba5) hq6Var2.x).Y0();
                    return;
                } else {
                    y66.n(viewGroup2).remove();
                    return;
                }
            case 11:
                Callable callable = (Callable) this.y;
                ax5 ax5Var = (ax5) this.z;
                m77 m77Var = new m77(ax5Var, 0);
                try {
                    o77 o77Var = (o77) callable.call();
                    synchronized (o77Var.a) {
                        try {
                            synchronized (o77Var.a) {
                                z = o77Var.b;
                            }
                            if (z) {
                                m77Var.a(o77Var);
                            } else {
                                o77Var.f.add(m77Var);
                            }
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                    return;
                } catch (CancellationException unused2) {
                    ax5Var.r();
                    return;
                } catch (Exception e2) {
                    ax5Var.s(e2);
                    return;
                }
            case 12:
                ((b57) ((fk6) this.y).y).A((cz6) this.z, 3);
                return;
            case 13:
                Runnable runnable = (Runnable) this.y;
                tj6 tj6Var = (tj6) this.z;
                try {
                    runnable.run();
                    return;
                } finally {
                    tj6Var.a();
                }
            case 14:
                nl6 nl6Var = (nl6) this.y;
                et3 et3Var = (et3) this.z;
                if (((s2) nl6Var).x instanceof v1) {
                    et3Var.cancel(false);
                    return;
                }
                return;
            case 15:
                hv7 hv7Var = (hv7) this.y;
                lk0 lk0Var = (lk0) this.z;
                rx1 rx1Var = (rx1) hv7Var.y;
                String str = sq7.a;
                d74.b(rx1Var.x.H, lk0Var);
                return;
            case 16:
                hv7 hv7Var2 = (hv7) this.y;
                nv7 nv7Var = (nv7) this.z;
                rx1 rx1Var2 = (rx1) hv7Var2.y;
                String str2 = sq7.a;
                wx1 wx1Var = rx1Var2.x;
                wx1Var.o0 = nv7Var;
                wx1Var.n.f(25, new v61(nv7Var));
                return;
            case 17:
                a();
                return;
            case 18:
                ip6 ip6Var = (ip6) this.y;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.z;
                ca7 ca7Var = (ca7) ip6Var.c;
                ca7Var.getClass();
                if (atomicBoolean.get()) {
                    new Thread(new wp5(ca7Var, 19, atomicBoolean), "ExoPlayer:WakeLockManager").start();
                    return;
                }
                return;
            case 19:
                b();
                return;
            case 20:
                k58 k58Var = (k58) this.y;
                ol6 ol6Var = (ol6) this.z;
                if (((t2) k58Var.x).x instanceof w1) {
                    ol6Var.cancel(true);
                    return;
                } else {
                    ol6Var.k(k58Var.A.b());
                    return;
                }
            case 21:
                h68 h68Var = (h68) this.y;
                et3 et3Var2 = (et3) this.z;
                if (((t2) h68Var.M).x instanceof w1) {
                    et3Var2.cancel(true);
                    return;
                }
                return;
            case 22:
                ((k1) this.z).a(((k4) this.y).l().getShutdownTimeoutMillis());
                return;
            case 23:
                ShutdownHookIntegration shutdownHookIntegration = (ShutdownHookIntegration) this.y;
                SentryAndroidOptions sentryAndroidOptions = (SentryAndroidOptions) this.z;
                shutdownHookIntegration.x.addShutdownHook(shutdownHookIntegration.y);
                sentryAndroidOptions.getLogger().t(r5.DEBUG, "ShutdownHookIntegration installed.", new Object[0]);
                c.a("ShutdownHook");
                return;
            case 24:
                ActivityLifecycleIntegration.i((o1) this.y, (o1) this.z);
                return;
            case 25:
                AnrIntegration anrIntegration = (AnrIntegration) this.y;
                SentryAndroidOptions sentryAndroidOptions2 = (SentryAndroidOptions) this.z;
                io.sentry.util.a aVar = anrIntegration.z;
                aVar.e();
                try {
                    if (!anrIntegration.y) {
                        anrIntegration.e(sentryAndroidOptions2);
                        break;
                    }
                    aVar.close();
                    return;
                } catch (Throwable th4) {
                    try {
                        aVar.close();
                        break;
                    } catch (Throwable th5) {
                        th4.addSuppressed(th5);
                    }
                    throw th4;
                }
            case 26:
                ((h0) this.y).i((ILogger) this.z);
                return;
            case 27:
                c();
                return;
            case 28:
                FeedbackShakeIntegration feedbackShakeIntegration = (FeedbackShakeIntegration) this.y;
                Activity activity = (Activity) this.z;
                if (!feedbackShakeIntegration.A || feedbackShakeIntegration.e(activity) || activity.isFinishing() || activity.isDestroyed()) {
                    return;
                }
                try {
                    feedbackShakeIntegration.D.getClass();
                    p2 p2Var2 = new p2(activity);
                    try {
                        p2Var2.show();
                        return;
                    } catch (Throwable th6) {
                        th = th6;
                        p2Var = p2Var2;
                        if (p2Var != null) {
                            feedbackShakeIntegration.i(p2Var);
                        }
                        feedbackShakeIntegration.z.getLogger().m(r5.ERROR, "Failed to show feedback dialog on shake.", th);
                        return;
                    }
                } catch (Throwable th7) {
                    th = th7;
                }
                break;
            default:
                p2 p2Var3 = (p2) this.y;
                Activity activity2 = (Activity) this.z;
                if (activity2.isFinishing() || activity2.isDestroyed()) {
                    return;
                }
                p2Var3.show();
                return;
        }
    }

    public /* synthetic */ wp5(Object obj, int i, Object obj2) {
        this.x = i;
        this.y = obj;
        this.z = obj2;
    }
}
