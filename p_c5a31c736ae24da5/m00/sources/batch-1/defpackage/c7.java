package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.StatFs;
import android.os.SystemClock;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.view.inputmethod.InputMethodManager;
import androidx.appcompat.widget.SearchView$SearchAutoComplete;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.facebook.common.time.RealtimeSinceBootClock;
import com.facebook.imageutils.JfifUtil;
import com.facebook.imageutils.TiffUtil;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.devsupport.e;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.testranker.android.R;
import java.io.File;
import java.lang.ref.ReferenceQueue;
import java.util.ArrayList;
import java.util.WeakHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.logging.Level;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class c7 implements Runnable {
    public final /* synthetic */ int x;
    public final Object y;

    public /* synthetic */ c7(int i, Object obj) {
        this.x = i;
        this.y = obj;
    }

    private final void a() {
        s71 s71Var;
        int i;
        boolean zN;
        h95 h95Var = (h95) this.y;
        synchronized (h95Var) {
            s71Var = h95Var.g;
            i = h95Var.h;
            h95Var.g = null;
            h95Var.i = false;
        }
        if (s71.Z(s71Var)) {
            try {
                ((h95) this.y).k(i, s71Var);
                s71Var.close();
            } catch (Throwable th) {
                s71.w(s71Var);
                throw th;
            }
        }
        h95 h95Var2 = (h95) this.y;
        synchronized (h95Var2) {
            h95Var2.j = false;
            zN = h95Var2.n();
        }
        if (zN) {
            ((Executor) h95Var2.k.d).execute(new c7(21, h95Var2));
        }
    }

    /* JADX INFO: Infinite loop detected, blocks: 8, insns: 0 */
    @Override // java.lang.Runnable
    public final void run() throws uv1 {
        boolean zIsEmpty;
        ArrayList arrayList;
        View viewD;
        int width;
        Object obj;
        r77 r77VarC;
        long jNanoTime;
        int i = 0;
        switch (this.x) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                fk6 fk6Var = (fk6) this.y;
                while (true) {
                    try {
                        fk6Var.t((d7) ((ReferenceQueue) fk6Var.z).remove());
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            case 1:
                u9 u9Var = (u9) this.y;
                if (u9Var.y) {
                    ((Context) u9Var.x).sendBroadcast(new Intent("com.amazon.tv.networkmonitor.CONNECTIVITY_CHECK"));
                    ((Handler) u9Var.C).postDelayed((c7) u9Var.B, 10000L);
                    return;
                }
                return;
            case 2:
                gb gbVar = (gb) this.y;
                gbVar.unscheduleSelf(this);
                gbVar.invalidateSelf();
                return;
            case TiffUtil.TIFF_TYPE_SHORT /* 3 */:
                synchronized (((wb) this.y)) {
                    wb wbVar = (wb) this.y;
                    wbVar.b = false;
                    boolean z = ((RealtimeSinceBootClock) wbVar.e).now() - wbVar.a > 2000;
                    wb wbVar2 = (wb) this.y;
                    if (z) {
                        a10 a10Var = (a10) wbVar2.d;
                        if (a10Var.e) {
                            k10 k10Var = a10Var.f;
                            if (k10Var != null) {
                                k10Var.b();
                            }
                        } else {
                            a10Var.a();
                        }
                    } else {
                        wbVar2.e();
                    }
                    break;
                }
                return;
            case 4:
                ((Activity) this.y).finishAndRemoveTask();
                new Handler(Looper.getMainLooper()).post(zh.y);
                return;
            case 5:
                dt3 dt3Var = (dt3) this.y;
                gn1 gn1Var = dt3Var.z;
                pt ptVar = dt3Var.x;
                if (dt3Var.L) {
                    if (dt3Var.J) {
                        dt3Var.J = false;
                        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                        ptVar.e = jCurrentAnimationTimeMillis;
                        ptVar.g = -1L;
                        ptVar.f = jCurrentAnimationTimeMillis;
                        ptVar.h = 0.5f;
                    }
                    if ((ptVar.g > 0 && AnimationUtils.currentAnimationTimeMillis() > ptVar.g + ((long) ptVar.i)) || !dt3Var.e()) {
                        dt3Var.L = false;
                        return;
                    }
                    if (dt3Var.K) {
                        dt3Var.K = false;
                        long jUptimeMillis = SystemClock.uptimeMillis();
                        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                        gn1Var.onTouchEvent(motionEventObtain);
                        motionEventObtain.recycle();
                    }
                    if (ptVar.f == 0) {
                        of7.n("Cannot compute scroll delta before calling start()");
                        return;
                    }
                    long jCurrentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
                    float fA = ptVar.a(jCurrentAnimationTimeMillis2);
                    long j = jCurrentAnimationTimeMillis2 - ptVar.f;
                    ptVar.f = jCurrentAnimationTimeMillis2;
                    dt3Var.N.scrollListBy((int) (j * ((fA * 4.0f) + ((-4.0f) * fA * fA)) * ptVar.d));
                    WeakHashMap weakHashMap = nw7.a;
                    gn1Var.postOnAnimation(this);
                    return;
                }
                return;
            case 6:
                x00 x00Var = ((p00) this.y).u0;
                if (x00Var.c == null) {
                    x00Var.c = new u00();
                }
                x00Var.c.getClass();
                return;
            case 7:
                f40 f40Var = (f40) this.y;
                f40Var.c = false;
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) f40Var.e;
                qw7 qw7Var = bottomSheetBehavior.P;
                if (qw7Var != null && qw7Var.g()) {
                    f40Var.b(f40Var.b);
                    return;
                } else {
                    if (bottomSheetBehavior.O == 2) {
                        bottomSheetBehavior.T(f40Var.b);
                        return;
                    }
                    return;
                }
            case 8:
                ta1 ta1Var = (ta1) this.y;
                AtomicInteger atomicInteger = ta1Var.C;
                String str = ta1Var.x;
                LinkedBlockingQueue linkedBlockingQueue = ta1Var.A;
                try {
                    Runnable runnable = (Runnable) linkedBlockingQueue.poll();
                    if (runnable != null) {
                        runnable.run();
                    } else {
                        int i2 = ta1.E;
                        g12.n("%s: Worker has nothing to run", str, ta1.class);
                    }
                    if (zIsEmpty) {
                        return;
                    } else {
                        return;
                    }
                } finally {
                    int iDecrementAndGet = atomicInteger.decrementAndGet();
                    if (linkedBlockingQueue.isEmpty()) {
                        int i3 = ta1.E;
                        g12.l(ta1.class, "%s: worker finished; %d workers left", str, Integer.valueOf(iDecrementAndGet));
                    } else {
                        ta1Var.i();
                    }
                }
            case 9:
                g12.a("e", "Attempting to drain the message queue after 100ms");
                ((e) this.y).e();
                return;
            case 10:
                synchronized (((nc1) this.y).y) {
                    nc1 nc1Var = (nc1) this.y;
                    ArrayList arrayList2 = (ArrayList) nc1Var.B;
                    arrayList = (ArrayList) nc1Var.A;
                    nc1Var.B = arrayList;
                    nc1Var.A = arrayList2;
                    break;
                }
                int size = arrayList.size();
                while (true) {
                    ArrayList arrayList3 = (ArrayList) ((nc1) this.y).B;
                    if (i >= size) {
                        arrayList3.clear();
                        return;
                    } else {
                        ((q1) arrayList3.get(i)).m();
                        i++;
                    }
                }
                break;
            case 11:
                jh1 jh1Var = (jh1) this.y;
                jh1Var.w0.onDismiss(jh1Var.E0);
                return;
            case 12:
                lm1 lm1Var = (lm1) this.y;
                mm1 mm1Var = lm1Var.k;
                int i4 = lm1Var.i.o;
                int i5 = lm1Var.h;
                boolean z2 = i5 == 3;
                if (z2) {
                    viewD = mm1Var.d(3);
                    width = (viewD != null ? -viewD.getWidth() : 0) + i4;
                } else {
                    viewD = mm1Var.d(5);
                    width = mm1Var.getWidth() - i4;
                }
                if (viewD != null) {
                    if (((!z2 || viewD.getLeft() >= width) && (z2 || viewD.getLeft() <= width)) || mm1Var.f(viewD) != 0) {
                        return;
                    }
                    jm1 jm1Var = (jm1) viewD.getLayoutParams();
                    lm1Var.i.r(viewD, width, viewD.getTop());
                    jm1Var.c = true;
                    mm1Var.invalidate();
                    View viewD2 = mm1Var.d(i5 == 3 ? 5 : 3);
                    if (viewD2 != null) {
                        mm1Var.b(viewD2);
                    }
                    if (mm1Var.N) {
                        return;
                    }
                    long jUptimeMillis2 = SystemClock.uptimeMillis();
                    MotionEvent motionEventObtain2 = MotionEvent.obtain(jUptimeMillis2, jUptimeMillis2, 3, 0.0f, 0.0f, 0);
                    int childCount = mm1Var.getChildCount();
                    while (i < childCount) {
                        mm1Var.getChildAt(i).dispatchTouchEvent(motionEventObtain2);
                        i++;
                    }
                    motionEventObtain2.recycle();
                    mm1Var.N = true;
                    return;
                }
                return;
            case 13:
                gn1 gn1Var2 = (gn1) this.y;
                gn1Var2.I = null;
                gn1Var2.drawableStateChanged();
                return;
            case 14:
                l22 l22Var = (l22) this.y;
                ValueAnimator valueAnimator = l22Var.z;
                int i6 = l22Var.A;
                if (i6 == 1) {
                    valueAnimator.cancel();
                } else if (i6 != 2) {
                    return;
                }
                l22Var.A = 3;
                valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 0.0f);
                valueAnimator.setDuration(500L);
                valueAnimator.start();
                return;
            case 15:
                f92 f92Var = (f92) this.y;
                Context contextQ = f92Var.q();
                if (contextQ == null) {
                    Log.w("FingerprintFragment", "Not resetting the dialog. Context is null.");
                    return;
                } else {
                    f92Var.L0.f(1);
                    f92Var.L0.e(contextQ.getString(R.string.fingerprint_dialog_touch_sensor));
                    return;
                }
            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                ib1 ib1Var = (ib1) this.y;
                if (ib1Var.b.isEmpty()) {
                    return;
                }
                ib1Var.e();
                return;
            case 17:
                ((kg2) this.y).z(true);
                return;
            case 18:
                ((ph2) this.y).invalidateSelf();
                return;
            case 19:
                synchronized (((gi4) this.y).a) {
                    obj = ((gi4) this.y).f;
                    ((gi4) this.y).f = gi4.k;
                    break;
                }
                ((gi4) this.y).i(obj);
                return;
            case 20:
                ((lu3) this.y).a();
                return;
            case 21:
                a();
                return;
            case 22:
                if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                    ((xc0) this.y).resumeWith(Unit.INSTANCE);
                    return;
                }
                String name = Thread.currentThread().getName();
                name.getClass();
                String name2 = Looper.getMainLooper().getThread().getName();
                name2.getClass();
                throw new uv1(name, name2);
            case 23:
                Callback callback = (Callback) this.y;
                ReactApplicationContext reactApplicationContext = yq5.b;
                StatFs statFs = new StatFs(reactApplicationContext.getFilesDir().getPath());
                WritableMap writableMapCreateMap = Arguments.createMap();
                writableMapCreateMap.putString("internal_free", String.valueOf(statFs.getFreeBytes()));
                writableMapCreateMap.putString("internal_total", String.valueOf(statFs.getTotalBytes()));
                File externalFilesDir = reactApplicationContext.getExternalFilesDir(null);
                if (externalFilesDir != null) {
                    StatFs statFs2 = new StatFs(externalFilesDir.getPath());
                    writableMapCreateMap.putString("external_free", String.valueOf(statFs2.getFreeBytes()));
                    writableMapCreateMap.putString("external_total", String.valueOf(statFs2.getTotalBytes()));
                } else {
                    writableMapCreateMap.putString("external_free", "-1");
                    writableMapCreateMap.putString("external_total", "-1");
                }
                callback.invoke(null, writableMapCreateMap);
                return;
            case 24:
                dr5 dr5Var = (dr5) this.y;
                Handler handler = dr5Var.T;
                Message messageObtainMessage = handler.obtainMessage();
                Bundle bundle = new Bundle();
                bundle.putLong("downloadManagerId", dr5Var.H);
                messageObtainMessage.setData(bundle);
                messageObtainMessage.what = 1314;
                handler.sendMessage(messageObtainMessage);
                return;
            case 25:
                z26 z26Var = (z26) this.y;
                z26Var.z.b(z26Var);
                return;
            case 26:
                SearchView$SearchAutoComplete searchView$SearchAutoComplete = (SearchView$SearchAutoComplete) this.y;
                if (searchView$SearchAutoComplete.D) {
                    ((InputMethodManager) searchView$SearchAutoComplete.getContext().getSystemService("input_method")).showSoftInput(searchView$SearchAutoComplete, 0);
                    searchView$SearchAutoComplete.D = false;
                    return;
                }
                return;
            case 27:
                ((StaggeredGridLayoutManager) this.y).C0();
                return;
            case 28:
                ((k67) this.y).f();
                return;
        }
        while (true) {
            e87 e87Var = (e87) this.y;
            synchronized (e87Var) {
                r77VarC = e87Var.c();
            }
            if (r77VarC == null) {
                return;
            }
            d87 d87Var = r77VarC.c;
            d87Var.getClass();
            e87 e87Var2 = (e87) this.y;
            boolean zIsLoggable = e87.i.isLoggable(Level.FINE);
            if (zIsLoggable) {
                jNanoTime = System.nanoTime();
                tn2.a(r77VarC, d87Var, "starting");
            } else {
                jNanoTime = -1;
            }
            try {
                e87.a(e87Var2, r77VarC);
                if (zIsLoggable) {
                    tn2.a(r77VarC, d87Var, "finished run in ".concat(tn2.l(System.nanoTime() - jNanoTime)));
                }
            } catch (Throwable th) {
                try {
                    ((ThreadPoolExecutor) e87Var2.a.x).execute(this);
                    throw th;
                } catch (Throwable th2) {
                    if (zIsLoggable) {
                        tn2.a(r77VarC, d87Var, "failed a run in ".concat(tn2.l(System.nanoTime() - jNanoTime)));
                    }
                    throw th2;
                }
            }
        }
    }
}
