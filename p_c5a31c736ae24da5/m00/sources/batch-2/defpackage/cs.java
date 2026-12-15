package defpackage;

import android.app.Activity;
import android.content.Intent;
import android.media.AudioTrack;
import android.os.Bundle;
import android.os.Handler;
import android.util.Pair;
import android.view.AttachedSurfaceControl;
import android.view.KeyEvent;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.window.SurfaceSyncGroup;
import com.ajit.reactnativetruecaller.TruecallerModule;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.dialog.DialogModule;
import com.swmansion.reanimated.pseudoSelectors.PseudoSelectorManager;
import com.truecaller.android.sdk.oAuth.TcSdkOptions;
import io.sentry.android.core.internal.util.f;
import io.sentry.config.a;
import io.sentry.react.b;
import io.sentry.react.h;
import java.io.IOException;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class cs implements Runnable {
    public final /* synthetic */ Object A;
    public final /* synthetic */ int x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    public /* synthetic */ cs(sa1 sa1Var, pu puVar, a66 a66Var, xt xtVar) {
        this.x = 4;
        this.y = sa1Var;
        this.z = puVar;
        this.A = xtVar;
    }

    private final void a() {
        boolean zBooleanValue;
        sb5 sb5Var = (sb5) this.y;
        et3 et3Var = (et3) this.z;
        h68 h68Var = (h68) this.A;
        try {
            zBooleanValue = ((Boolean) et3Var.get()).booleanValue();
        } catch (InterruptedException | ExecutionException unused) {
            zBooleanValue = true;
        }
        synchronized (sb5Var.k) {
            try {
                m58 m58VarR = hm5.R(h68Var.z);
                String str = m58VarR.a;
                if (sb5Var.c(str) == h68Var) {
                    sb5Var.b(str);
                }
                fa2.m().a(sb5.l, sb5.class.getSimpleName() + " " + str + " executed; reschedule = " + zBooleanValue);
                Iterator it = sb5Var.j.iterator();
                while (it.hasNext()) {
                    ((lw1) it.next()).b(m58VarR, zBooleanValue);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        int iIncrementAndGet;
        Throwable e;
        switch (this.x) {
            case 0:
                AudioTrack audioTrack = (AudioTrack) this.y;
                Handler handler = (Handler) this.z;
                pt3 pt3Var = (pt3) this.A;
                try {
                    audioTrack.flush();
                    audioTrack.release();
                    if (handler.getLooper().getThread().isAlive()) {
                        handler.post(new ta(4, pt3Var));
                    }
                    synchronized (hs.r) {
                        try {
                            int i = hs.t - 1;
                            hs.t = i;
                            if (i == 0) {
                                ScheduledExecutorService scheduledExecutorService = hs.s;
                                scheduledExecutorService.getClass();
                                scheduledExecutorService.shutdown();
                                hs.s = null;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                    return;
                } catch (Throwable th2) {
                    if (handler.getLooper().getThread().isAlive()) {
                        handler.post(new ta(4, pt3Var));
                    }
                    synchronized (hs.r) {
                        try {
                            int i2 = hs.t - 1;
                            hs.t = i2;
                            if (i2 == 0) {
                                ScheduledExecutorService scheduledExecutorService2 = hs.s;
                                scheduledExecutorService2.getClass();
                                scheduledExecutorService2.shutdown();
                                hs.s = null;
                            }
                            throw th2;
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                }
            case 1:
                n60 n60Var = (n60) this.y;
                ja0 ja0Var = (ja0) this.z;
                or1 or1Var = (or1) this.A;
                ly6 ly6Var = n60Var.g;
                try {
                    n60Var.e(ja0Var, or1Var);
                    or1Var.getClass();
                    ly6Var.e(ja0Var, or1Var);
                    or1Var.close();
                    return;
                } catch (Throwable th4) {
                    try {
                        throw th4;
                    } catch (Throwable th5) {
                        or1Var.getClass();
                        ly6Var.e(ja0Var, or1Var);
                        or1Var.close();
                        throw th5;
                    }
                }
            case 2:
                ba5 ba5Var = (ba5) this.y;
                ib0 ib0Var = (ib0) this.z;
                l46 l46Var = (l46) this.A;
                p71 p71Var = (p71) ba5Var.y;
                if (p71Var.y.G()) {
                    ib0Var.P(p71Var, new IOException("Canceled"));
                    return;
                } else {
                    ib0Var.D(p71Var, l46Var);
                    return;
                }
            case 3:
                ((ib0) this.z).P((p71) ((ba5) this.y).y, (Throwable) this.A);
                return;
            case 4:
                sa1 sa1Var = (sa1) this.y;
                pu puVar = (pu) this.z;
                String str = puVar.a;
                xt xtVar = (xt) this.A;
                sa1Var.getClass();
                Logger logger = sa1.f;
                try {
                    kf7 kf7VarA = sa1Var.c.a(str);
                    if (kf7VarA == null) {
                        String str2 = "Transport backend '" + str + "' is not registered";
                        logger.warning(str2);
                        new IllegalArgumentException(str2);
                    } else {
                        sa1Var.e.B(new fm(sa1Var, puVar, ((vd0) kf7VarA).a(xtVar), 1));
                    }
                    return;
                } catch (Exception e2) {
                    logger.warning("Error scheduling event " + e2.getMessage());
                    return;
                }
            case 5:
                ViewGroup viewGroup = (ViewGroup) this.y;
                View view = (View) this.z;
                xa1 xa1Var = (xa1) this.A;
                viewGroup.getClass();
                viewGroup.endViewTransition(view);
                ((ut6) ((ko8) xa1Var.c).y).c(xa1Var);
                return;
            case 6:
                DialogModule.a((mh1) this.y, (Bundle) this.z, (Callback) this.A);
                return;
            case 7:
                wm1 wm1Var = (wm1) this.y;
                ((xm1) this.z).h(wm1Var.a, wm1Var.b, (Exception) this.A);
                return;
            case 8:
                wm1 wm1Var2 = (wm1) this.y;
                ((xm1) this.z).t(wm1Var2.a, wm1Var2.b, (s9) this.A);
                return;
            case 9:
                h10 h10Var = (h10) this.y;
                g07 g07Var = (g07) this.z;
                ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) this.A;
                try {
                    ad2 ad2VarK = oc8.k(h10Var.x);
                    if (ad2VarK == null) {
                        throw new RuntimeException("EmojiCompat font provider not available on this device.");
                    }
                    zc2 zc2Var = (zc2) ((eq1) ((kx) ad2VarK).b);
                    synchronized (zc2Var.A) {
                        zc2Var.C = threadPoolExecutor;
                        break;
                    }
                    ((eq1) ((kx) ad2VarK).b).a(new hq1(g07Var, threadPoolExecutor));
                    return;
                } catch (Throwable th6) {
                    g07Var.v(th6);
                    threadPoolExecutor.shutdown();
                    return;
                }
            case 10:
                os1 os1Var = (os1) this.y;
                Intent intent = (Intent) this.z;
                t77 t77Var = (t77) this.A;
                try {
                    os1Var.handleIntent(intent);
                    return;
                } finally {
                    t77Var.b(null);
                }
            case 11:
                kr2 kr2Var = (kr2) this.y;
                ir2 ir2Var = (ir2) this.z;
                nr2 nr2Var = (nr2) this.A;
                synchronized (kr2Var) {
                    iIncrementAndGet = kr2Var.c.incrementAndGet();
                    kr2Var.c(ir2Var, iIncrementAndGet);
                }
                nr2Var.x.add(Integer.valueOf(iIncrementAndGet));
                return;
            case 12:
                Runnable runnable = (Runnable) this.y;
                AtomicReference atomicReference = (AtomicReference) this.z;
                CountDownLatch countDownLatch = (CountDownLatch) this.A;
                try {
                    runnable.run();
                    break;
                } catch (Throwable th7) {
                    try {
                        atomicReference.set(th7);
                    } finally {
                        countDownLatch.countDown();
                    }
                    break;
                }
                return;
            case 13:
                n64 n64Var = (n64) this.y;
                b33 b33Var = (b33) this.z;
                z84 z84Var = (z84) this.A;
                y61 y61Var = n64Var.c;
                g06 g06VarG = b33Var.g();
                sa6 sa6Var = y61Var.A;
                q55 q55Var = y61Var.D;
                q55Var.getClass();
                sa6Var.getClass();
                sa6Var.z = e33.k(g06VarG);
                if (!g06VarG.isEmpty()) {
                    sa6Var.C = (z84) g06VarG.get(0);
                    z84Var.getClass();
                    sa6Var.D = z84Var;
                }
                if (((z84) sa6Var.B) == null) {
                    sa6Var.B = sa6.V(q55Var, (e33) sa6Var.z, (z84) sa6Var.C, (hb7) sa6Var.y);
                }
                sa6Var.O0(q55Var.y0());
                return;
            case 14:
                h74 h74Var = (h74) this.y;
                r64 r64Var = (r64) this.z;
                KeyEvent keyEvent = (KeyEvent) this.A;
                l74 l74Var = h74Var.b;
                if (l74Var.i(r64Var)) {
                    l74Var.b(keyEvent, false, false);
                } else {
                    x74 x74Var = l74Var.h;
                    y74 y74Var = r64Var.a;
                    y74Var.getClass();
                    x74Var.getClass();
                    x74Var.G(1, new o74(x74Var, 8), y74Var, true);
                }
                h74Var.a = null;
                return;
            case 15:
                l74 l74Var2 = (l74) this.y;
                s64 s64Var = (s64) this.A;
                if (l74Var2.j()) {
                    return;
                }
                ml6.N(l74Var2.t, s64Var);
                return;
            case 16:
                n94 n94Var = (n94) this.y;
                Pair pair = (Pair) this.z;
                ((y61) n94Var.y.i).t(((Integer) pair.first).intValue(), (z84) pair.second, (s9) this.A);
                return;
            case 17:
                n94 n94Var2 = (n94) this.y;
                Pair pair2 = (Pair) this.z;
                ((y61) n94Var2.y.i).h(((Integer) pair2.first).intValue(), (z84) pair2.second, (Exception) this.A);
                return;
            case TcSdkOptions.SDK_CONSENT_HEADING_MANAGE_YOUR_DETAILS_WITH /* 18 */:
                r21 r21Var = (r21) this.y;
                SurfaceView surfaceView = (SurfaceView) this.z;
                h35 h35Var = (h35) this.A;
                r21Var.getClass();
                AttachedSurfaceControl attachedSurfaceControlL = h64.l(surfaceView);
                if (attachedSurfaceControlL == null) {
                    return;
                }
                SurfaceSyncGroup surfaceSyncGroupE = a44.e();
                r21Var.x = surfaceSyncGroupE;
                t78.s(a44.o(surfaceSyncGroupE, attachedSurfaceControlL, new e9(8)));
                h35Var.run();
                h64.y(attachedSurfaceControlL, hh4.h());
                return;
            case TcSdkOptions.SDK_CONSENT_HEADING_LOGIN_TO_WITH_ONE_TAP /* 19 */:
                a();
                return;
            case TcSdkOptions.SDK_CONSENT_HEADING_SUBSCRIBE_TO /* 20 */:
                PseudoSelectorManager.attachHover$lambda$8((PseudoSelectorManager) this.y, (View) this.z, (View) this.A);
                return;
            case TcSdkOptions.SDK_CONSENT_HEADING_GET_UPDATES_FROM /* 21 */:
                TruecallerModule.b((TruecallerModule) this.y, (String) this.z, (WritableMap) this.A);
                return;
            case TcSdkOptions.SDK_CONSENT_HEADING_CONTINUE_READING_ON /* 22 */:
                nl6 nl6Var = (nl6) this.y;
                j03 j03Var = (j03) this.z;
                vk6 vk6Var = (vk6) this.A;
                try {
                    if (((s2) nl6Var).x instanceof v1) {
                        return;
                    }
                    j03Var.run();
                    nl6Var.k(vk6Var);
                    return;
                } catch (Throwable th8) {
                    nl6Var.l(th8);
                    return;
                }
            case TcSdkOptions.SDK_CONSENT_HEADING_GET_NEW_UPDATES_FROM /* 23 */:
                et3 et3Var = (et3) this.y;
                nl6 nl6Var2 = (nl6) this.z;
                try {
                    try {
                        nl6Var2.m(((dm) this.A).apply(vv.s(et3Var)));
                        return;
                    } catch (Throwable th9) {
                        nl6Var2.l(th9);
                        return;
                    }
                } catch (Error e3) {
                    e = e3;
                    nl6Var2.l(e);
                    return;
                } catch (CancellationException unused) {
                    nl6Var2.cancel(false);
                    return;
                } catch (RuntimeException e4) {
                    e = e4;
                    nl6Var2.l(e);
                    return;
                } catch (ExecutionException e5) {
                    Throwable e6 = e5;
                    Throwable cause = e6.getCause();
                    if (cause != null) {
                        e6 = cause;
                    }
                    nl6Var2.l(e6);
                    return;
                }
            case TcSdkOptions.SDK_CONSENT_HEADING_LOGIN_SIGNUP_WITH /* 24 */:
                hv7 hv7Var = (hv7) this.y;
                ue2 ue2Var = (ue2) this.z;
                k61 k61Var = (k61) this.A;
                rx1 rx1Var = (rx1) hv7Var.y;
                String str3 = sq7.a;
                y61 y61Var2 = rx1Var.x.t;
                y9 y9VarV = y61Var2.V();
                y61Var2.W(y9VarV, 1017, new m60(y9VarV, ue2Var, k61Var, 4));
                return;
            default:
                byte[][] bArr = (byte[][]) this.y;
                Activity activity = (Activity) this.z;
                CountDownLatch countDownLatch2 = (CountDownLatch) this.A;
                b bVar = h.r;
                bArr[0] = a.d(a.b(activity, f.a, bVar, h.s), bVar);
                countDownLatch2.countDown();
                return;
        }
    }

    public /* synthetic */ cs(Object obj, Object obj2, Object obj3, int i) {
        this.x = i;
        this.y = obj;
        this.z = obj2;
        this.A = obj3;
    }
}
