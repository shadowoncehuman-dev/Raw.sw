package defpackage;

import android.app.job.JobParameters;
import android.content.Context;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.media.metrics.NetworkEvent;
import android.media.metrics.PlaybackErrorEvent;
import android.media.metrics.PlaybackMetrics;
import android.media.metrics.PlaybackStateEvent;
import android.media.metrics.TrackChangeEvent;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.telephony.TelephonyManager;
import android.util.Log;
import android.view.View;
import android.widget.LinearLayout;
import androidx.media3.ui.PlayerView;
import com.facebook.react.bridge.queue.MessageQueueThreadImpl;
import com.facebook.react.common.futures.SimpleSettableFuture;
import com.facebook.react.runtime.ReactHostImpl;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import com.google.android.material.button.MaterialButton;
import com.razorpay.RazorpayInitializer;
import com.swmansion.reanimated.pseudoSelectors.PseudoSelectorManager;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class j03 implements Runnable {
    public final /* synthetic */ int x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    public /* synthetic */ j03(l74 l74Var, r64 r64Var, Runnable runnable) {
        this.x = 12;
        this.y = l74Var;
        this.z = runnable;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00b7 */
    /* JADX WARN: Code duplicated, block: B:50:0x00df */
    /* JADX WARN: Code duplicated, block: B:51:0x00e1 */
    /* JADX WARN: Code duplicated, block: B:52:0x00e3 */
    /* JADX WARN: Code duplicated, block: B:54:0x00ea */
    /* JADX WARN: Code duplicated, block: B:55:0x00ec */
    /* JADX WARN: Code duplicated, block: B:57:0x00f2 */
    /* JADX WARN: Code duplicated, block: B:58:0x00f4 */
    @Override // java.lang.Runnable
    public final void run() {
        Throwable e;
        vk6 vk6Var;
        int i = 4;
        switch (this.x) {
            case 0:
                ((Function1) this.y).invoke((Drawable) this.z);
                return;
            case 1:
                JobInfoSchedulerService jobInfoSchedulerService = (JobInfoSchedulerService) this.y;
                JobParameters jobParameters = (JobParameters) this.z;
                int i2 = JobInfoSchedulerService.x;
                jobInfoSchedulerService.jobFinished(jobParameters, false);
                return;
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                AtomicReference atomicReference = (AtomicReference) this.y;
                CountDownLatch countDownLatch = (CountDownLatch) this.z;
                IllegalStateException illegalStateException = new IllegalStateException("JavaScript heap work was cancelled before it could run.");
                while (!atomicReference.compareAndSet(null, illegalStateException) && atomicReference.get() == null) {
                }
                countDownLatch.countDown();
                return;
            case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                MaterialButton materialButton = (MaterialButton) this.y;
                Runnable runnable = (Runnable) this.z;
                int[] iArr = MaterialButton.n0;
                runnable.run();
                LinearLayout.LayoutParams layoutParams = materialButton.c0;
                if (layoutParams != null) {
                    materialButton.setLayoutParams(layoutParams);
                    materialButton.c0 = null;
                    materialButton.W = -2.1474836E9f;
                }
                materialButton.requestLayout();
                return;
            case ma5.LONG_FIELD_NUMBER /* 4 */:
                o44 o44Var = (o44) this.y;
                o44Var.b0.set(o44Var.y((d68) this.z, o44Var.V, 0));
                return;
            case ma5.STRING_FIELD_NUMBER /* 5 */:
                h64.s(((i64) this.y).d, (TrackChangeEvent) this.z);
                return;
            case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                g64.s(((i64) this.y).d, (NetworkEvent) this.z);
                return;
            case ma5.DOUBLE_FIELD_NUMBER /* 7 */:
                g64.t(((i64) this.y).d, (PlaybackErrorEvent) this.z);
                return;
            case ma5.BYTES_FIELD_NUMBER /* 8 */:
                g64.u(((i64) this.y).d, (PlaybackMetrics) this.z);
                return;
            case 9:
                g64.v(((i64) this.y).d, (PlaybackStateEvent) this.z);
                return;
            case 10:
                ((nl6) this.z).k(Boolean.valueOf(((l74) this.y).o()));
                return;
            case 11:
                l74 l74Var = (l74) this.y;
                p75 p75Var = (p75) this.z;
                x74 x74Var = l74Var.h;
                l74Var.t = p75Var;
                j74 j74Var = new j74(l74Var, p75Var);
                p75Var.s(j74Var);
                l74Var.u = j74Var;
                try {
                    x74Var.i.n(0, p75Var);
                    break;
                } catch (RemoteException e2) {
                    q40.m("MediaSessionImpl", "Exception in using media1 API", e2);
                }
                ((y64) x74Var.k.y).a.setActive(true);
                l74Var.s = new i75(p75Var.R(), 0, p75Var.U0(), p75Var.T0(), p75Var.T0(), 0, p75Var.e(), p75Var.x0(), p75Var.F0(), p75Var.w(), p75Var.W0(), 0, p75Var.m0(18) ? p75Var.e0() : d64.K, p75Var.m0(22) ? p75Var.y() : 1.0f, 1.0f, p75Var.m0(21) ? p75Var.A() : yn.i, 0, p75Var.m0(28) ? p75Var.g0() : my0.d, p75Var.C(), p75Var.m0(23) ? p75Var.f() : 0, p75Var.m0(23) && p75Var.z0(), p75Var.m(), 1, p75Var.v0(), p75Var.b0(), p75Var.f0(), p75Var.d(), p75Var.X0(), p75Var.R0(), p75Var.U(), p75Var.r(), p75Var.m0(30) ? p75Var.d0() : zd7.b, p75Var.G0());
                l74Var.f(p75Var.k());
                return;
            case 12:
                l74 l74Var2 = (l74) this.y;
                Runnable runnable2 = (Runnable) this.z;
                l74Var2.getClass();
                runnable2.run();
                return;
            case 13:
                u23 u23Var = (u23) this.y;
                ResultReceiver resultReceiver = (ResultReceiver) this.z;
                try {
                    vk6Var = (vk6) u23Var.x;
                    t78.o(vk6Var, "SessionResult must not be null");
                    break;
                } catch (InterruptedException e3) {
                    e = e3;
                    q40.J("MediaSessionLegacyStub", "Custom command failed", e);
                    vk6Var = new vk6(-1);
                } catch (CancellationException e4) {
                    q40.J("MediaSessionLegacyStub", "Custom command cancelled", e4);
                    vk6Var = new vk6(1);
                } catch (ExecutionException e5) {
                    e = e5;
                    q40.J("MediaSessionLegacyStub", "Custom command failed", e);
                    vk6Var = new vk6(-1);
                }
                resultReceiver.send(vk6Var.a, vk6Var.b);
                return;
            case 14:
                x84 x84Var = (x84) this.y;
                gw2 gw2Var = (gw2) this.z;
                r57 r57Var = x84Var.h;
                r64 r64VarU = r57Var.u(((fw2) gw2Var).g);
                if (r64VarU != null) {
                    r57Var.Q(r64VarU);
                    return;
                }
                return;
            case 15:
                ((x84) this.y).h.p((r64) this.z);
                return;
            case 16:
                ((bs0) this.y).accept((g94) this.z);
                return;
            case 17:
                MessageQueueThreadImpl.a((SimpleSettableFuture) this.y, (Callable) this.z);
                return;
            case 18:
                ((pj4) this.y).k((ku1) this.z);
                return;
            case 19:
                um4 um4Var = (um4) this.y;
                Network network = (Network) this.z;
                try {
                    Network activeNetwork = um4Var.c().getActiveNetwork();
                    if (activeNetwork == null || activeNetwork.equals(network)) {
                        Bundle bundle = new Bundle();
                        bundle.putString("type", "NONE");
                        bundle.putBoolean("isInternetReachable", false);
                        bundle.putBoolean("isConnected", false);
                        um4Var.sendEvent("onNetworkStateChanged", bundle);
                    } else {
                        um4Var.a();
                    }
                    return;
                } catch (SecurityException e6) {
                    Log.w(vm4.a, "expo-network could not read network state in onLost: missing ACCESS_NETWORK_STATE permission", e6);
                    return;
                } catch (Exception e7) {
                    Log.w(vm4.a, "expo-network dropped a network state update during teardown (the module or React context is no longer available)", e7);
                    return;
                }
            case 20:
                wn4 wn4Var = (wn4) this.y;
                Context context = (Context) this.z;
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
                context.registerReceiver(new mf(i, wn4Var), intentFilter);
                return;
            case 21:
                mf mfVar = (mf) this.y;
                Context context2 = (Context) this.z;
                wn4 wn4Var2 = (wn4) mfVar.b;
                ConnectivityManager connectivityManager = (ConnectivityManager) context2.getSystemService("connectivity");
                if (connectivityManager == null) {
                    i = 0;
                } else {
                    try {
                        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                            i = 1;
                        } else {
                            int type = activeNetworkInfo.getType();
                            if (type == 0) {
                                switch (activeNetworkInfo.getSubtype()) {
                                    case 1:
                                    case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                                        i = 3;
                                        break;
                                    case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                                    case ma5.LONG_FIELD_NUMBER /* 4 */:
                                    case ma5.STRING_FIELD_NUMBER /* 5 */:
                                    case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                                    case ma5.DOUBLE_FIELD_NUMBER /* 7 */:
                                    case ma5.BYTES_FIELD_NUMBER /* 8 */:
                                    case 9:
                                    case 10:
                                    case 11:
                                    case 12:
                                    case 14:
                                    case 15:
                                    case 17:
                                        break;
                                    case 13:
                                        i = 5;
                                        break;
                                    case 16:
                                    case 19:
                                    default:
                                        i = 6;
                                        break;
                                    case 18:
                                        i = 2;
                                        break;
                                    case 20:
                                        if (Build.VERSION.SDK_INT >= 29) {
                                            i = 0;
                                        } else {
                                            i = 9;
                                        }
                                        break;
                                }
                            } else if (type == 1) {
                                i = 2;
                            } else if (type == 4 || type == 5) {
                                switch (activeNetworkInfo.getSubtype()) {
                                    case 1:
                                    case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                                        i = 3;
                                        break;
                                    case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                                    case ma5.LONG_FIELD_NUMBER /* 4 */:
                                    case ma5.STRING_FIELD_NUMBER /* 5 */:
                                    case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                                    case ma5.DOUBLE_FIELD_NUMBER /* 7 */:
                                    case ma5.BYTES_FIELD_NUMBER /* 8 */:
                                    case 9:
                                    case 10:
                                    case 11:
                                    case 12:
                                    case 14:
                                    case 15:
                                    case 17:
                                        break;
                                    case 13:
                                        i = 5;
                                        break;
                                    case 16:
                                    case 19:
                                    default:
                                        i = 6;
                                        break;
                                    case 18:
                                        i = 2;
                                        break;
                                    case 20:
                                        if (Build.VERSION.SDK_INT >= 29) {
                                            i = 0;
                                        } else {
                                            i = 9;
                                        }
                                        break;
                                }
                            } else if (type != 6) {
                                i = type != 9 ? 8 : 7;
                            } else {
                                i = 5;
                            }
                        }
                    } catch (SecurityException unused) {
                    }
                }
                if (Build.VERSION.SDK_INT < 31 || i != 5) {
                    wn4Var2.d(i);
                    return;
                }
                try {
                    TelephonyManager telephonyManager = (TelephonyManager) context2.getSystemService("phone");
                    telephonyManager.getClass();
                    un4 un4Var = new un4(wn4Var2);
                    h64.x(telephonyManager, (Executor) wn4Var2.c, un4Var);
                    h64.w(telephonyManager, un4Var);
                    return;
                } catch (RuntimeException unused2) {
                    wn4Var2.d(5);
                    return;
                }
            case 22:
                PlayerView.a((PlayerView) this.y, (Bitmap) this.z);
                return;
            case 23:
                sb5 sb5Var = (sb5) this.y;
                m58 m58Var = (m58) this.z;
                synchronized (sb5Var.k) {
                    try {
                        Iterator it = sb5Var.j.iterator();
                        while (it.hasNext()) {
                            ((lw1) it.next()).b(m58Var, false);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return;
            case 24:
                ((sc5) this.y).E((zh6) this.z);
                return;
            case 25:
                PseudoSelectorManager.k((View) this.y, (fh5) this.z);
                return;
            case 26:
                ni5 ni5Var = (ni5) this.y;
                String str = (String) this.z;
                oi5 oi5Var = ni5Var.a;
                oi5Var.c(str, oi5Var.getUrl());
                return;
            case 27:
                hj5 hj5Var = (hj5) this.y;
                fl4 fl4Var = (fl4) this.z;
                hj5Var.n0 = null;
                hj5Var.y0 = true;
                hj5Var.u(fj5.A, fl4Var);
                return;
            case 28:
                RazorpayInitializer.a((RazorpayInitializer) this.y, (Context) this.z);
                return;
            default:
                ReactHostImpl reactHostImpl = (ReactHostImpl) this.y;
                o77 o77Var = (o77) this.z;
                AtomicInteger atomicInteger = ReactHostImpl.y;
                Exception excC = o77Var.c();
                if (excC != null) {
                    reactHostImpl.g(excC);
                    return;
                } else {
                    a66.m("Required value was null.");
                    return;
                }
        }
    }

    public /* synthetic */ j03(Object obj, int i, Object obj2) {
        this.x = i;
        this.y = obj;
        this.z = obj2;
    }
}
