package io.sentry.android.core;

import android.app.Activity;
import android.os.Handler;
import android.util.SparseIntArray;
import androidx.core.app.FrameMetricsAggregator;
import io.github.expo.kolibri.binary.BinaryTag;
import io.sentry.r5;
import io.sentry.z6;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class d {
    public final io.sentry.util.g a;
    public final SentryAndroidOptions b;
    public final ConcurrentHashMap c;
    public final WeakHashMap d;
    public final t0 e;
    public final io.sentry.util.a f;
    public final io.sentry.util.g g;

    public d(io.sentry.util.h hVar, SentryAndroidOptions sentryAndroidOptions) {
        t0 t0Var = new t0(2);
        this.c = new ConcurrentHashMap();
        this.d = new WeakHashMap();
        this.f = new io.sentry.util.a();
        this.g = new io.sentry.util.g(new z6(hVar, 17, sentryAndroidOptions.getLogger()));
        this.a = new io.sentry.util.g(new io.sentry.a2(10));
        this.b = sentryAndroidOptions;
        this.e = t0Var;
    }

    public final void a(final Activity activity) {
        io.sentry.util.a aVar = this.f;
        aVar.e();
        try {
            if (!c()) {
                aVar.close();
                return;
            }
            final int i = 0;
            d(new Runnable(this) { // from class: io.sentry.android.core.b
                public final /* synthetic */ d y;

                {
                    this.y = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    int i2 = i;
                    Activity activity2 = activity;
                    d dVar = this.y;
                    switch (i2) {
                        case BinaryTag.BOOLEAN /* 0 */:
                            ((FrameMetricsAggregator) dVar.a.a()).a(activity2);
                            break;
                        default:
                            mr8 mr8Var = ((FrameMetricsAggregator) dVar.a.a()).a;
                            ArrayList<WeakReference> arrayList = (ArrayList) mr8Var.c;
                            for (WeakReference weakReference : arrayList) {
                                if (weakReference.get() == activity2) {
                                    arrayList.remove(weakReference);
                                    activity2.getWindow().removeOnFrameMetricsAvailableListener((xh2) mr8Var.d);
                                    break;
                                }
                            }
                            activity2.getWindow().removeOnFrameMetricsAvailableListener((xh2) mr8Var.d);
                            break;
                    }
                }
            }, "FrameMetricsAggregator.add");
            c cVarB = b();
            if (cVarB != null) {
                this.d.put(activity, cVarB);
            }
            aVar.close();
        } catch (Throwable th) {
            try {
                aVar.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final c b() {
        int i;
        int i2;
        SparseIntArray sparseIntArray;
        if (!c() || !((Boolean) this.g.a()).booleanValue()) {
            return null;
        }
        SparseIntArray[] sparseIntArrayArr = (SparseIntArray[]) ((FrameMetricsAggregator) this.a.a()).a.b;
        int i3 = 0;
        if (sparseIntArrayArr.length <= 0 || (sparseIntArray = sparseIntArrayArr[0]) == null) {
            i = 0;
            i2 = 0;
        } else {
            int i4 = 0;
            i = 0;
            i2 = 0;
            while (i3 < sparseIntArray.size()) {
                int iKeyAt = sparseIntArray.keyAt(i3);
                int iValueAt = sparseIntArray.valueAt(i3);
                i4 += iValueAt;
                if (iKeyAt > 700) {
                    i2 += iValueAt;
                } else if (iKeyAt > 16) {
                    i += iValueAt;
                }
                i3++;
            }
            i3 = i4;
        }
        return new c(i3, i, i2);
    }

    public final boolean c() {
        if (!((Boolean) this.g.a()).booleanValue()) {
            return false;
        }
        SentryAndroidOptions sentryAndroidOptions = this.b;
        return sentryAndroidOptions.isEnableFramesTracking() && !sentryAndroidOptions.isEnablePerformanceV2();
    }

    public final void d(Runnable runnable, String str) {
        try {
            if (io.sentry.android.core.internal.util.f.a.c()) {
                runnable.run();
                return;
            }
            t0 t0Var = this.e;
            ((Handler) t0Var.x).post(new a2(this, runnable, str, 1));
        } catch (Throwable unused) {
            if (str != null) {
                this.b.getLogger().t(r5.WARNING, "Failed to execute ".concat(str), new Object[0]);
            }
        }
    }
}
