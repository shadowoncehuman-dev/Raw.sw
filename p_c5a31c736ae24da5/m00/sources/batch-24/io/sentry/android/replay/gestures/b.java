package io.sentry.android.replay.gestures;

import android.view.View;
import android.view.Window;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.android.replay.ReplayIntegration;
import io.sentry.android.replay.e;
import io.sentry.android.replay.h0;
import io.sentry.r5;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class b implements e {
    public final SentryAndroidOptions x;
    public final ReplayIntegration y;
    public final ArrayList z = new ArrayList();
    public final io.sentry.util.a A = new io.sentry.util.a();
    public final WeakHashMap B = new WeakHashMap();
    public final io.sentry.util.a C = new io.sentry.util.a();

    public b(SentryAndroidOptions sentryAndroidOptions, ReplayIntegration replayIntegration) {
        this.x = sentryAndroidOptions;
        this.y = replayIntegration;
    }

    public final void a(View view) {
        WeakHashMap weakHashMap = this.B;
        Window windowR = io.sentry.config.a.r(view);
        SentryAndroidOptions sentryAndroidOptions = this.x;
        if (windowR == null) {
            sentryAndroidOptions.getLogger().t(r5.DEBUG, "Window is invalid, not tracking gestures", new Object[0]);
            return;
        }
        io.sentry.util.a aVar = this.C;
        aVar.e();
        try {
            WeakReference weakReference = (WeakReference) weakHashMap.get(windowR);
            if ((weakReference != null ? (a) weakReference.get() : null) != null) {
                j93.e(aVar, null);
                return;
            }
            j93.e(aVar, null);
            a aVar2 = new a(sentryAndroidOptions, this.y, windowR.getCallback());
            windowR.setCallback(aVar2);
            aVar.e();
            try {
                weakHashMap.put(windowR, new WeakReference(aVar2));
                j93.e(aVar, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    j93.e(aVar, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                j93.e(aVar, th3);
                throw th4;
            }
        }
    }

    public final void b(View view) {
        Window windowR = io.sentry.config.a.r(view);
        if (windowR == null) {
            this.x.getLogger().t(r5.DEBUG, "Window was null in stopGestureTracking", new Object[0]);
            return;
        }
        Window.Callback callback = windowR.getCallback();
        if (callback instanceof a) {
            windowR.setCallback(((a) callback).x);
            io.sentry.util.a aVar = this.C;
            aVar.e();
            try {
                j93.e(aVar, null);
                return;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    j93.e(aVar, th);
                    throw th2;
                }
            }
        }
        io.sentry.util.a aVar2 = this.C;
        aVar2.e();
        try {
            WeakReference weakReference = (WeakReference) this.B.get(windowR);
            a aVar3 = weakReference != null ? (a) weakReference.get() : null;
            j93.e(aVar2, null);
            if (aVar3 != null) {
                aVar3.z = null;
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                j93.e(aVar2, th3);
                throw th4;
            }
        }
    }

    @Override // io.sentry.android.replay.e
    public final void e(View view, boolean z) {
        view.getClass();
        io.sentry.util.a aVar = this.A;
        aVar.e();
        ArrayList arrayList = this.z;
        try {
            if (z) {
                arrayList.add(new WeakReference(view));
                a(view);
            } else {
                b(view);
                ml0.p0(arrayList, new h0(view, 1));
            }
            j93.e(aVar, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                j93.e(aVar, th);
                throw th2;
            }
        }
    }
}
