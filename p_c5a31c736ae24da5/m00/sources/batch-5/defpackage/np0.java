package defpackage;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import android.view.Choreographer;
import android.view.View;
import android.view.Window;
import androidx.work.impl.WorkDatabase;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.Promise;
import com.facebook.react.modules.camera.ImageStoreManager;
import com.razorpay.RazorpayInitializer$O$$;
import com.swmansion.reanimated.pseudoSelectors.PseudoSelectorManager;
import io.sentry.ILogger;
import io.sentry.android.core.ScreenshotEventProcessor;
import io.sentry.android.core.e2;
import io.sentry.android.core.internal.util.k;
import io.sentry.android.core.o0;
import io.sentry.android.core.t1;
import io.sentry.g1;
import io.sentry.r3;
import io.sentry.r5;
import io.sentry.r6;
import io.sentry.react.p;
import io.sentry.react.q;
import io.sentry.s3;
import io.sentry.z4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class np0 implements Runnable {
    public final /* synthetic */ Object A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ int x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    public /* synthetic */ np0(e2 e2Var, Promise promise, AtomicBoolean atomicBoolean, ILogger iLogger) {
        this.x = 14;
        this.y = e2Var;
        this.A = promise;
        this.z = atomicBoolean;
        this.B = iLogger;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:172:0x0376 */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v2, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r15v16, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v31 */
    /* JADX WARN: Type inference failed for: r2v33, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v36 */
    /* JADX WARN: Type inference failed for: r2v69 */
    /* JADX WARN: Type inference failed for: r2v70 */
    /* JADX WARN: Type inference failed for: r2v71 */
    /* JADX WARN: Type inference failed for: r2v72 */
    /* JADX WARN: Type inference failed for: r2v73 */
    /* JADX WARN: Type inference failed for: r2v74 */
    /* JADX WARN: Type inference failed for: r2v75 */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.lang.CharSequence[]] */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        Bitmap bitmap;
        Bundle bundle;
        Bundle bundle2;
        ?? r2;
        ?? r14;
        ?? r13;
        ?? r3;
        Throwable th;
        boolean z;
        Bitmap bitmap2 = null;
        switch (this.x) {
            case 0:
                r57 r57Var = (r57) this.y;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.z;
                pp0 pp0Var = (pp0) this.B;
                AtomicBoolean atomicBoolean2 = (AtomicBoolean) this.A;
                synchronized (r57Var.y) {
                    try {
                        if (atomicBoolean.get()) {
                            atomicBoolean2.set(true);
                        } else {
                            r57Var.o(pp0Var);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                throw null;
            case 2:
                ImageStoreManager.a((ImageStoreManager) this.y, (String) this.z, (Callback) this.A, (Callback) this.B);
                return;
            case 3:
                gj1 gj1Var = (gj1) this.y;
                AtomicInteger atomicInteger = (AtomicInteger) this.z;
                ArrayList arrayList = (ArrayList) this.A;
                ArrayList arrayList2 = (ArrayList) this.B;
                if (atomicInteger.incrementAndGet() == arrayList.size()) {
                    ArrayList arrayList3 = new ArrayList();
                    int i = 0;
                    while (i < arrayList2.size()) {
                        et3 et3Var = (et3) arrayList2.get(i);
                        if (et3Var != null) {
                            try {
                                bitmap = (Bitmap) vv.s(et3Var);
                            } catch (CancellationException | ExecutionException e) {
                                synchronized (q40.c) {
                                    Log.d("MediaSessionLegacyStub", q40.b("Failed to get bitmap", e));
                                    break;
                                }
                                bitmap = bitmap2;
                            }
                        } else {
                            bitmap = bitmap2;
                        }
                        y54 y54Var = (y54) arrayList.get(i);
                        int i2 = kq3.a;
                        ?? r12 = y54Var.a.equals("") ? bitmap2 : y54Var.a;
                        d64 d64Var = y54Var.d;
                        Bitmap bitmap3 = bitmap != null ? bitmap : bitmap2;
                        Bundle bundle3 = d64Var.I;
                        CharSequence charSequence = d64Var.a;
                        CharSequence charSequence2 = d64Var.g;
                        CharSequence charSequence3 = d64Var.f;
                        e33 e33Var = d64Var.J;
                        Integer num = d64Var.H;
                        Bitmap bitmap4 = bitmap2;
                        Integer num2 = d64Var.p;
                        if (bundle3 != null) {
                            bundle3 = new Bundle(bundle3);
                        }
                        Bundle bundle4 = bundle3;
                        boolean z2 = (num2 == null || num2.intValue() == -1) ? false : true;
                        boolean z3 = num != null;
                        if (z2 || z3) {
                            Bundle bundle5 = bundle4 == null ? new Bundle() : bundle4;
                            if (z2) {
                                num2.getClass();
                                bundle5.putLong("android.media.extra.BT_FOLDER_TYPE", kq3.a(num2.intValue()));
                            }
                            if (z3) {
                                num.getClass();
                                bundle5.putLong("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT", num.intValue());
                            }
                            bundle = bundle5;
                        } else {
                            bundle = bundle4;
                        }
                        if (!e33Var.isEmpty()) {
                            if (bundle == null) {
                                bundle = new Bundle();
                            }
                            bundle.putStringArrayList("androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ID_LIST", new ArrayList<>(e33Var));
                        }
                        CharSequence charSequence4 = d64Var.e;
                        if (charSequence4 != null) {
                            if (bundle == null) {
                                bundle = new Bundle();
                            }
                            bundle.putCharSequence("androidx.media3.mediadescriptioncompat.title", charSequence);
                            bundle2 = bundle;
                            r3 = charSequence4;
                            r13 = charSequence2;
                            r14 = charSequence3;
                        } else {
                            int i3 = 3;
                            ?? r4 = new CharSequence[3];
                            int i4 = 0;
                            int i5 = 0;
                            while (true) {
                                byte b = 2;
                                if (i4 < i3) {
                                    String[] strArr = e64.A;
                                    bundle2 = bundle;
                                    if (i5 < strArr.length) {
                                        int i6 = i5 + 1;
                                        String str = strArr[i5];
                                        str.getClass();
                                        switch (str.hashCode()) {
                                            case -1853648227:
                                                if (!str.equals("android.media.metadata.ARTIST")) {
                                                    b = -1;
                                                } else {
                                                    b = 0;
                                                }
                                                break;
                                            case -1850878751:
                                                if (!str.equals("android.media.metadata.AUTHOR")) {
                                                    b = -1;
                                                } else {
                                                    b = 1;
                                                }
                                                break;
                                            case -1224124471:
                                                if (!str.equals("android.media.metadata.WRITER")) {
                                                    b = -1;
                                                }
                                                break;
                                            case 194702059:
                                                if (!str.equals("android.media.metadata.DISPLAY_SUBTITLE")) {
                                                    b = -1;
                                                } else {
                                                    b = 3;
                                                }
                                                break;
                                            case 1058837545:
                                                if (!str.equals("android.media.metadata.DISPLAY_DESCRIPTION")) {
                                                    b = -1;
                                                } else {
                                                    b = 4;
                                                }
                                                break;
                                            case 1684534006:
                                                if (!str.equals("android.media.metadata.COMPOSER")) {
                                                    b = -1;
                                                } else {
                                                    b = 5;
                                                }
                                                break;
                                            case 1879671865:
                                                if (!str.equals("android.media.metadata.ALBUM")) {
                                                    b = -1;
                                                } else {
                                                    b = 6;
                                                }
                                                break;
                                            case 1897146402:
                                                if (!str.equals("android.media.metadata.TITLE")) {
                                                    b = -1;
                                                } else {
                                                    b = 7;
                                                }
                                                break;
                                            case 1965214221:
                                                if (!str.equals("android.media.metadata.ALBUM_ARTIST")) {
                                                    b = -1;
                                                } else {
                                                    b = 8;
                                                }
                                                break;
                                            default:
                                                b = -1;
                                                break;
                                        }
                                        switch (b) {
                                            case 0:
                                                r2 = d64Var.b;
                                                break;
                                            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                                            default:
                                                r2 = bitmap4;
                                                break;
                                            case 2:
                                                r2 = d64Var.z;
                                                break;
                                            case 3:
                                                r2 = charSequence3;
                                                break;
                                            case 4:
                                                r2 = charSequence2;
                                                break;
                                            case 5:
                                                r2 = d64Var.A;
                                                break;
                                            case 6:
                                                r2 = d64Var.c;
                                                break;
                                            case 7:
                                                r2 = charSequence;
                                                break;
                                            case 8:
                                                r2 = d64Var.d;
                                                break;
                                        }
                                        if (!TextUtils.isEmpty(r2)) {
                                            r4[i4] = r2;
                                            i4++;
                                        }
                                        i5 = i6;
                                        bundle = bundle2;
                                        i3 = 3;
                                    }
                                } else {
                                    bundle2 = bundle;
                                }
                            }
                            ?? r5 = r4[0];
                            ?? r15 = r4[1];
                            r3 = r5;
                            r13 = r4[2];
                            r14 = r15;
                        }
                        arrayList3.add(new b74(new g54(r12, r3, r14, r13, bitmap3, d64Var.m, bundle2, y54Var.f.a), i == -1 ? -1L : i));
                        i++;
                        bitmap2 = bitmap4;
                        break;
                    }
                    x74.C(((x74) gj1Var.B).k, arrayList3);
                    return;
                }
                return;
            case 4:
                x84 x84Var = (x84) this.y;
                r64 r64Var = (r64) this.z;
                l74 l74Var = (l74) this.A;
                gw2 gw2Var = (gw2) this.B;
                r57 r57Var2 = x84Var.h;
                try {
                    x84Var.i.remove(r64Var);
                    if (!l74Var.j()) {
                        s84 s84Var = (s84) r64Var.d;
                        s84Var.getClass();
                        IBinder iBinderAsBinder = ((fw2) s84Var.x).asBinder();
                        p64 p64VarM = l74Var.m(r64Var);
                        if (r57Var2.J(r64Var)) {
                            q40.I("MediaSessionStub", "Controller " + r64Var + " has sent connection request multiple times");
                        }
                        r57Var2.d(iBinderAsBinder, r64Var, p64VarM.a, p64VarM.b);
                        f40 f40VarD = r57Var2.D(r64Var);
                        if (f40VarD == null) {
                            q40.I("MediaSessionStub", "Ignoring connection request from unknown controller info");
                        } else {
                            p75 p75Var = l74Var.t;
                            i75 i75Var = l74Var.s;
                            m55 m55Var = p64VarM.b;
                            i75 i75VarF = x84Var.f(i75Var);
                            MediaSession.Token token = ((y64) l74Var.h.k.y).c.y;
                            e33 e33Var2 = p64VarM.c;
                            if (e33Var2 == null) {
                                e33Var2 = l74Var.y;
                            }
                            e33 e33Var3 = p64VarM.d;
                            if (e33Var3 == null) {
                                e33Var3 = l74Var.z;
                            }
                            e33 e33Var4 = l74Var.r;
                            kk6 kk6Var = p64VarM.a;
                            m55 m55VarK = p75Var.k();
                            cl6 cl6Var = l74Var.j.a;
                            cl6Var.getClass();
                            bq0 bq0Var = new bq0(x84Var, e33Var2, e33Var3, e33Var4, kk6Var, m55Var, m55VarK, new Bundle(cl6Var.d), l74Var.A, i75VarF, token);
                            if (!l74Var.j()) {
                                try {
                                    ((fw2) gw2Var).a(f40VarD.d(), bq0Var.a(r64Var.c));
                                    z = true;
                                } catch (RemoteException unused) {
                                    z = false;
                                }
                                if (z) {
                                    try {
                                        if (!l74Var.x || !l74.k(r64Var)) {
                                            l74Var.e.getClass();
                                            break;
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        if (!z) {
                                            bj2.h(gw2Var);
                                        }
                                        throw th;
                                    }
                                }
                                if (z) {
                                    return;
                                }
                            }
                        }
                    }
                    bj2.h(gw2Var);
                    return;
                } catch (Throwable th4) {
                    th = th4;
                    z = false;
                }
                break;
            case 5:
                l74 l74Var2 = (l74) this.y;
                nl6 nl6Var = (nl6) this.z;
                bs0 bs0Var = (bs0) this.A;
                et3 et3Var2 = (et3) this.B;
                if (l74Var2.j()) {
                    nl6Var.k(null);
                    return;
                }
                try {
                    bs0Var.accept(et3Var2);
                    nl6Var.k(null);
                    return;
                } catch (Throwable th5) {
                    nl6Var.l(th5);
                    return;
                }
            case 6:
                l74 l74Var3 = (l74) this.y;
                u84 u84Var = (u84) this.z;
                r64 r64Var2 = (r64) this.A;
                List list = (List) this.B;
                if (l74Var3.j()) {
                    return;
                }
                u84Var.a(l74Var3.t, r64Var2, list);
                return;
            case 7:
                PseudoSelectorManager.g((Map) this.y, (View) this.z, (PseudoSelectorManager) this.A, (View) this.B);
                return;
            case 8:
                RazorpayInitializer$O$$.__o0Oo.a((Context) this.y, (Application) this.z, (RazorpayInitializer$O$$.__o0Oo) this.A, (Handler) this.B);
                return;
            case 9:
                List list2 = (List) this.y;
                m58 m58Var = (m58) this.z;
                hp0 hp0Var = (hp0) this.A;
                WorkDatabase workDatabase = (WorkDatabase) this.B;
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    ((qd6) it.next()).d(m58Var.a);
                }
                td6.b(hp0Var, workDatabase, list2);
                return;
            case 10:
                t1 t1Var = (t1) this.y;
                g1 g1Var = (g1) this.z;
                r3 r3Var = (r3) this.A;
                r6 r6Var = (r6) this.B;
                if (t1Var.I.get()) {
                    return;
                }
                s3 s3Var = new s3(r3Var.a, r3Var.b, r3Var.d, r3Var.c, Double.valueOf(r3Var.e), r3Var.f, r6Var);
                s3Var.H = r3Var.g;
                g1Var.h(s3Var);
                return;
            case 11:
                ScreenshotEventProcessor screenshotEventProcessor = (ScreenshotEventProcessor) this.y;
                AtomicReference atomicReference = (AtomicReference) this.z;
                Activity activity = (Activity) this.A;
                CountDownLatch countDownLatch = (CountDownLatch) this.B;
                try {
                    atomicReference.set(screenshotEventProcessor.d(activity));
                    return;
                } finally {
                    countDownLatch.countDown();
                }
            case 12:
                Window window = (Window) this.y;
                Window.Callback callback = (Window.Callback) this.z;
                Runnable runnable = (Runnable) this.A;
                o0 o0Var = (o0) this.B;
                View viewPeekDecorView = window.peekDecorView();
                if (viewPeekDecorView != null) {
                    window.setCallback(callback);
                    k.b(viewPeekDecorView, runnable, o0Var);
                    return;
                }
                return;
            case 13:
                View view = (View) this.y;
                Canvas canvas = (Canvas) this.z;
                ILogger iLogger = (ILogger) this.A;
                CountDownLatch countDownLatch2 = (CountDownLatch) this.B;
                try {
                    view.draw(canvas);
                    break;
                } catch (Throwable th6) {
                    try {
                        iLogger.m(r5.ERROR, "Taking screenshot failed (view.draw).", th6);
                    } finally {
                        countDownLatch2.countDown();
                    }
                    break;
                }
                return;
            default:
                z4 z4Var = (z4) this.y;
                Promise promise = (Promise) this.A;
                AtomicBoolean atomicBoolean3 = (AtomicBoolean) this.z;
                ILogger iLogger2 = (ILogger) this.B;
                try {
                    Choreographer.getInstance().postFrameCallback(new p(z4Var, promise, atomicBoolean3, iLogger2));
                    return;
                } catch (Throwable th7) {
                    q.a(promise, atomicBoolean3, "Failed to receive the instance of Choreographer", th7, iLogger2);
                    return;
                }
        }
    }

    public /* synthetic */ np0(r57 r57Var, AtomicBoolean atomicBoolean, pp0 pp0Var, AtomicBoolean atomicBoolean2) {
        this.x = 0;
        this.y = r57Var;
        this.z = atomicBoolean;
        this.B = pp0Var;
        this.A = atomicBoolean2;
    }

    public /* synthetic */ np0(nf nfVar, String str, Double d, Double d2, Boolean bool) {
        this.x = 1;
        this.y = str;
        this.z = d;
        this.A = d2;
        this.B = bool;
    }

    public /* synthetic */ np0(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.x = i;
        this.y = obj;
        this.z = obj2;
        this.A = obj3;
        this.B = obj4;
    }
}
