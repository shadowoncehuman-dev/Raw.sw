package io.sentry.android.core;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import io.sentry.ILogger;
import io.sentry.h5;
import io.sentry.r5;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ViewHierarchyEventProcessor implements io.sentry.g0 {
    public final SentryAndroidOptions a;
    public final io.sentry.android.core.internal.util.h b = new io.sentry.android.core.internal.util.h(2000L, 3);

    public ViewHierarchyEventProcessor(SentryAndroidOptions sentryAndroidOptions) {
        this.a = sentryAndroidOptions;
        if (sentryAndroidOptions.isAttachViewHierarchy()) {
            io.sentry.util.c.a("ViewHierarchy");
        }
    }

    public static void d(View view, io.sentry.protocol.k0 k0Var, List list) {
        if (view instanceof ViewGroup) {
            Iterator it = list.iterator();
            if (it.hasNext()) {
                throw pa3.f(it);
            }
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            if (childCount == 0) {
                return;
            }
            ArrayList arrayList = new ArrayList(childCount);
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                if (childAt != null) {
                    io.sentry.protocol.k0 k0VarF = f(childAt);
                    arrayList.add(k0VarF);
                    d(childAt, k0VarF, list);
                }
            }
            k0Var.H = arrayList;
        }
    }

    public static io.sentry.protocol.j0 e(Activity activity, List list, io.sentry.util.thread.a aVar, ILogger iLogger) {
        Throwable th;
        ILogger iLogger2;
        Throwable th2;
        if (activity == null) {
            iLogger.t(r5.INFO, "Missing activity for view hierarchy snapshot.", new Object[0]);
            return null;
        }
        Window window = activity.getWindow();
        if (window == null) {
            iLogger.t(r5.INFO, "Missing window for view hierarchy snapshot.", new Object[0]);
            return null;
        }
        View viewPeekDecorView = window.peekDecorView();
        if (viewPeekDecorView == null) {
            iLogger.t(r5.INFO, "Missing decor view for view hierarchy snapshot.", new Object[0]);
            return null;
        }
        try {
            if (aVar.c()) {
                try {
                    ArrayList arrayList = new ArrayList(1);
                    io.sentry.protocol.j0 j0Var = new io.sentry.protocol.j0("android_view_system", arrayList);
                    io.sentry.protocol.k0 k0VarF = f(viewPeekDecorView);
                    arrayList.add(k0VarF);
                    d(viewPeekDecorView, k0VarF, list);
                    return j0Var;
                } catch (Throwable th3) {
                    th2 = th3;
                    iLogger2 = iLogger;
                }
            } else {
                CountDownLatch countDownLatch = new CountDownLatch(1);
                AtomicReference atomicReference = new AtomicReference(null);
                iLogger2 = iLogger;
                try {
                    activity.runOnUiThread(new mp0(atomicReference, viewPeekDecorView, list, countDownLatch, iLogger2, 3));
                    if (countDownLatch.await(1000L, TimeUnit.MILLISECONDS)) {
                        return (io.sentry.protocol.j0) atomicReference.get();
                    }
                    return null;
                } catch (Throwable th4) {
                    th = th4;
                }
            }
        } catch (Throwable th5) {
            th = th5;
            iLogger2 = iLogger;
        }
        th2 = th;
        iLogger2.m(r5.ERROR, "Failed to process view hierarchy.", th2);
        return null;
    }

    public static io.sentry.protocol.k0 f(View view) {
        io.sentry.protocol.k0 k0Var = new io.sentry.protocol.k0();
        k0Var.y = io.sentry.config.a.o(view);
        try {
            String strS = io.sentry.config.a.s(view);
            if (strS != null) {
                k0Var.z = strS;
            }
        } catch (Throwable unused) {
        }
        k0Var.D = Double.valueOf(view.getX());
        k0Var.E = Double.valueOf(view.getY());
        k0Var.B = Double.valueOf(view.getWidth());
        k0Var.C = Double.valueOf(view.getHeight());
        k0Var.G = Double.valueOf(view.getAlpha());
        int visibility = view.getVisibility();
        if (visibility == 0) {
            k0Var.F = "visible";
        } else if (visibility == 4) {
            k0Var.F = "invisible";
        } else if (visibility == 8) {
            k0Var.F = "gone";
        }
        return k0Var;
    }

    @Override // io.sentry.g0
    public final h5 b(h5 h5Var, io.sentry.l0 l0Var) {
        io.sentry.protocol.j0 j0VarE;
        if (h5Var.g()) {
            SentryAndroidOptions sentryAndroidOptions = this.a;
            if (!sentryAndroidOptions.isAttachViewHierarchy()) {
                sentryAndroidOptions.getLogger().t(r5.DEBUG, "attachViewHierarchy is disabled.", new Object[0]);
                return h5Var;
            }
            if (!io.sentry.util.c.l(l0Var)) {
                boolean zA = this.b.a();
                sentryAndroidOptions.getBeforeViewHierarchyCaptureCallback();
                if (!zA && (j0VarE = e(t0.y.a(), sentryAndroidOptions.getViewHierarchyExporters(), sentryAndroidOptions.getThreadChecker(), sentryAndroidOptions.getLogger())) != null) {
                    l0Var.e = new io.sentry.a(j0VarE);
                }
            }
        }
        return h5Var;
    }

    @Override // io.sentry.g0
    public final io.sentry.protocol.f0 c(io.sentry.protocol.f0 f0Var, io.sentry.l0 l0Var) {
        return f0Var;
    }
}
