package defpackage;

import android.content.Context;
import android.content.Intent;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.media.AudioRouting;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.os.StrictMode;
import android.view.View;
import android.view.ViewGroup;
import androidx.work.impl.workers.ConstraintTrackingWorker;
import com.razorpay.C$O0Oo$oo0o;
import com.truecaller.android.sdk.oAuth.TcSdkOptions;
import expo.modules.webview.DomWebView;
import expo.modules.webview.ScrollToParam;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class e implements Runnable {
    public final /* synthetic */ int x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    public /* synthetic */ e(Context context, fp0 fp0Var) {
        this.x = 5;
        this.z = context;
        this.y = fp0Var;
    }

    private final void a() {
        ConstraintTrackingWorker constraintTrackingWorker = (ConstraintTrackingWorker) this.y;
        et3 et3Var = (et3) this.z;
        synchronized (constraintTrackingWorker.C) {
            try {
                boolean z = constraintTrackingWorker.D;
                ol6 ol6Var = constraintTrackingWorker.E;
                if (z) {
                    ol6Var.getClass();
                    String str = nr0.a;
                    ol6Var.i(new gt3());
                } else {
                    ol6Var.k(et3Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        xf7 xf7Var;
        jf4 jf4Var;
        int i;
        long j;
        boolean z;
        final int i2 = 1;
        switch (this.x) {
            case 0:
                ((C$O0Oo$oo0o) this.y).lambda$startPrefetch$1((Context) this.z);
                return;
            case 1:
                ((iw4) this.y).a((re) this.z);
                return;
            case 2:
                be1 be1Var = (be1) this.y;
                re reVar = (re) this.z;
                Iterator it = ((CopyOnWriteArrayList) be1Var.y).iterator();
                it.getClass();
                while (it.hasNext()) {
                    ((iw4) it.next()).a(reVar);
                }
                return;
            case 3:
                tj6 tj6Var = (tj6) this.y;
                try {
                    ((Runnable) this.z).run();
                    return;
                } finally {
                    tj6Var.a();
                }
            case 4:
                bn bnVar = (bn) this.y;
                j03 j03Var = (j03) this.z;
                ((j44) bnVar.B).a();
                en enVar = (en) bnVar.A;
                synchronized (enVar.a) {
                    enVar.b();
                    j03Var.run();
                    break;
                }
                return;
            case 5:
                Context context = (Context) this.z;
                fp0 fp0Var = (fp0) this.y;
                to.a = (AudioManager) context.getSystemService("audio");
                fp0Var.c();
                return;
            case 6:
                d74 d74Var = (d74) this.y;
                synchronized (((f61) this.z)) {
                }
                rx1 rx1Var = (rx1) d74Var.z;
                String str = sq7.a;
                y61 y61Var = rx1Var.x.t;
                y61Var.W(y61Var.S((z84) y61Var.A.C), 1013, new u61(13));
                return;
            case 7:
                d74 d74Var2 = (d74) this.y;
                lk0 lk0Var = (lk0) this.z;
                rx1 rx1Var2 = (rx1) d74Var2.z;
                String str2 = sq7.a;
                d74.b(rx1Var2.x.G, lk0Var);
                return;
            case 8:
                fk6 fk6Var = (fk6) this.y;
                AudioDeviceInfo routedDevice = ((AudioRouting) this.z).getRoutedDevice();
                if (routedDevice != null) {
                    ((Handler) fk6Var.z).post(new e(fk6Var, 9, routedDevice));
                    return;
                }
                return;
            case 9:
                fk6 fk6Var2 = (fk6) this.y;
                AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) this.z;
                if (((ds) fk6Var2.A) == null || (xf7Var = ((ks) ((jm4) fk6Var2.y).y).h) == null || audioDeviceInfo.equals((AudioDeviceInfo) xf7Var.i)) {
                    return;
                }
                xf7Var.i = audioDeviceInfo;
                xf7Var.e(co.b((Context) xf7Var.b, (yn) xf7Var.j, audioDeviceInfo));
                return;
            case 10:
                final k8 k8Var = (k8) this.y;
                final Object objApply = ((t61) this.z).apply(k8Var.f);
                k8Var.f = objApply;
                Runnable runnable = new Runnable() { // from class: ew
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i3 = i2;
                        Object obj = objApply;
                        k8 k8Var2 = k8Var;
                        switch (i3) {
                            case 0:
                                if (k8Var2.a == 0) {
                                    k8Var2.z(obj);
                                }
                                break;
                            default:
                                int i4 = k8Var2.a - 1;
                                k8Var2.a = i4;
                                if (i4 == 0) {
                                    k8Var2.z(obj);
                                }
                                break;
                        }
                    }
                };
                p57 p57Var = (p57) k8Var.c;
                if (p57Var.a.getLooper().getThread().isAlive()) {
                    p57Var.c(runnable);
                    return;
                }
                return;
            case 11:
                xf2 xf2Var = (xf2) this.y;
                ((tn0) xf2Var).x.a(new rh((tw4) this.z, 1, xf2Var));
                return;
            case 12:
                fy4 fy4Var = (fy4) this.y;
                wg5 wg5Var = (wg5) this.z;
                if (fy4Var.b != fy4.d) {
                    a66.m("provide() can be called only once.");
                    return;
                }
                synchronized (fy4Var) {
                    jf4Var = fy4Var.a;
                    fy4Var.a = null;
                    fy4Var.b = wg5Var;
                    break;
                }
                jf4Var.getClass();
                return;
            case 13:
                aq3 aq3Var = (aq3) this.y;
                wg5 wg5Var2 = (wg5) this.z;
                synchronized (aq3Var) {
                    try {
                        if (aq3Var.b == null) {
                            aq3Var.a.add(wg5Var2);
                        } else {
                            aq3Var.b.add(wg5Var2.get());
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            case 14:
                List<vq0> list = (List) this.y;
                lr0 lr0Var = (lr0) this.z;
                for (vq0 vq0Var : list) {
                    Object obj = lr0Var.e;
                    wq0 wq0Var = vq0Var.a;
                    Object vr0Var = wq0Var.c(obj) ? new vr0(wq0Var.a()) : ur0.a;
                    vb5 vb5Var = vq0Var.b;
                    vb5Var.getClass();
                    vb5Var.b(vr0Var);
                }
                return;
            case 15:
                a();
                return;
            case 16:
                rz0 rz0Var = (rz0) this.y;
                Runnable runnable2 = (Runnable) this.z;
                Process.setThreadPriority(rz0Var.c);
                StrictMode.ThreadPolicy threadPolicy = rz0Var.d;
                if (threadPolicy != null) {
                    StrictMode.setThreadPolicy(threadPolicy);
                }
                runnable2.run();
                return;
            case 17:
                j81 j81Var = (j81) this.y;
                ue2 ue2Var = (ue2) this.z;
                k81 k81Var = j81Var.A;
                if (k81Var.p == 0 || j81Var.z) {
                    return;
                }
                Looper looper = k81Var.t;
                looper.getClass();
                j81Var.y = k81Var.g(looper, j81Var.x, ue2Var, false);
                k81Var.n.add(j81Var);
                return;
            case TcSdkOptions.SDK_CONSENT_HEADING_MANAGE_YOUR_DETAILS_WITH /* 18 */:
                a91 a91Var = (a91) this.y;
                Uri uri = (Uri) this.z;
                a91Var.F = false;
                a91Var.d(uri);
                return;
            case TcSdkOptions.SDK_CONSENT_HEADING_LOGIN_TO_WITH_ONE_TAP /* 19 */:
                gb1 gb1Var = (gb1) this.y;
                ViewGroup viewGroup = (ViewGroup) this.z;
                viewGroup.getClass();
                Iterator it2 = gb1Var.c.iterator();
                while (it2.hasNext()) {
                    ut6 ut6Var = (ut6) ((ko8) ((hb1) it2.next())).y;
                    View view = ut6Var.c.e0;
                    if (view != null) {
                        pa3.a(ut6Var.a, view, viewGroup);
                    }
                }
                return;
            case TcSdkOptions.SDK_CONSENT_HEADING_SUBSCRIBE_TO /* 20 */:
                ((kc1) ((s58) this.y).z).h.a((nv7) this.z);
                return;
            case TcSdkOptions.SDK_CONSENT_HEADING_GET_UPDATES_FROM /* 21 */:
                Callable callable = (Callable) this.y;
                id1 id1Var = (id1) ((r21) this.z).x;
                try {
                    id1Var.j(callable.call());
                    return;
                } catch (Exception e) {
                    id1Var.k(e);
                    return;
                }
            case TcSdkOptions.SDK_CONSENT_HEADING_CONTINUE_READING_ON /* 22 */:
                DomWebView.b((ScrollToParam) this.y, (DomWebView) this.z);
                return;
            case TcSdkOptions.SDK_CONSENT_HEADING_GET_NEW_UPDATES_FROM /* 23 */:
                qt1 qt1Var = (qt1) this.y;
                qt1Var.g.add((Exception) this.z);
                qt1Var.c.removeAll(zk.z0(new pt1[]{pt1.y, pt1.z}));
                qt1Var.a();
                return;
            case TcSdkOptions.SDK_CONSENT_HEADING_LOGIN_SIGNUP_WITH /* 24 */:
                ((ru1) ((Map.Entry) this.y).getKey()).a((iu1) this.z);
                return;
            case 25:
                wx1 wx1Var = (wx1) this.y;
                by1 by1Var = (by1) this.z;
                int i3 = wx1Var.K - by1Var.b;
                wx1Var.K = i3;
                if (by1Var.e) {
                    wx1Var.L = by1Var.c;
                    wx1Var.M = true;
                }
                if (i3 == 0) {
                    kb7 kb7Var = ((v45) by1Var.f).a;
                    int iL0 = -1;
                    if (!wx1Var.t0.a.p() && kb7Var.p()) {
                        wx1Var.u0 = -1;
                        wx1Var.v0 = 0L;
                    }
                    if (!kb7Var.p()) {
                        List listAsList = Arrays.asList(((r75) kb7Var).k);
                        t78.s(listAsList.size() == wx1Var.q.size());
                        for (int i4 = 0; i4 < listAsList.size(); i4++) {
                            ((tx1) wx1Var.q.get(i4)).c = (kb7) listAsList.get(i4);
                        }
                    }
                    long j2 = -9223372036854775807L;
                    if (wx1Var.M) {
                        boolean z2 = ((v45) by1Var.f).a.p() && wx1Var.t0.a.p();
                        boolean zEquals = ((v45) by1Var.f).b.equals(wx1Var.t0.b);
                        boolean z3 = ((v45) by1Var.f).d == wx1Var.t0.s;
                        if (z2 || (zEquals && z3)) {
                            i2 = 0;
                        }
                        if (i2 != 0) {
                            iL0 = wx1Var.l0();
                            if (kb7Var.p() || ((v45) by1Var.f).b.b()) {
                                j2 = ((v45) by1Var.f).d;
                            } else {
                                v45 v45Var = (v45) by1Var.f;
                                z84 z84Var = v45Var.b;
                                long j3 = v45Var.d;
                                Object obj2 = z84Var.a;
                                hb7 hb7Var = wx1Var.p;
                                kb7Var.g(obj2, hb7Var);
                                j2 = j3 + hb7Var.e;
                            }
                        }
                        i = iL0;
                        j = j2;
                        z = i2;
                    } else {
                        i = -1;
                        j = -9223372036854775807L;
                        z = 0;
                    }
                    wx1Var.M = false;
                    wx1Var.x1((v45) by1Var.f, 1, z, wx1Var.L, j, i, false);
                    return;
                }
                return;
            case 26:
                ((o22) this.y).a((Intent) this.z);
                return;
            case 27:
                ((xc0) this.y).E((pq2) this.z, Unit.INSTANCE);
                return;
            case 28:
                ((a91) ((rs2) ((qt2) this.y).z.y).y.A.get(((qs2) this.z).J)).c(true);
                return;
            default:
                lz2 lz2Var = (lz2) this.y;
                t77 t77Var = (t77) this.z;
                try {
                    t77Var.b(lz2Var.e());
                    return;
                } catch (Exception e2) {
                    t77Var.a(e2);
                    return;
                }
        }
    }

    public /* synthetic */ e(Object obj, int i, Object obj2) {
        this.x = i;
        this.y = obj;
        this.z = obj2;
    }
}
