package io.sentry.android.core;

import android.app.Activity;
import android.graphics.Bitmap;
import android.view.View;
import io.sentry.h5;
import io.sentry.r5;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ScreenshotEventProcessor implements io.sentry.g0 {
    public final SentryAndroidOptions a;
    public final o0 b;
    public final boolean d;
    public final AtomicBoolean e = new AtomicBoolean(false);
    public final io.sentry.android.core.internal.util.h c = new io.sentry.android.core.internal.util.h(2000L, 3);

    public ScreenshotEventProcessor(SentryAndroidOptions sentryAndroidOptions, o0 o0Var, boolean z) {
        this.a = sentryAndroidOptions;
        this.b = o0Var;
        this.d = z;
        if (sentryAndroidOptions.isAttachScreenshot()) {
            io.sentry.util.c.a("Screenshot");
        }
    }

    /* JADX WARN: Code duplicated, block: B:85:0x0147 */
    /* JADX WARN: Code duplicated, block: B:88:0x014e */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v10, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [android.graphics.Bitmap] */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    @Override // io.sentry.g0
    public final h5 b(h5 h5Var, io.sentry.l0 l0Var) {
        Bitmap bitmapB;
        io.sentry.android.replay.viewhierarchy.h hVarD;
        Throwable th;
        ?? IsMutable;
        Throwable th2;
        ?? r5;
        Bitmap bitmapCopy;
        if (h5Var.g()) {
            SentryAndroidOptions sentryAndroidOptions = this.a;
            boolean z = false;
            if (!sentryAndroidOptions.isAttachScreenshot()) {
                sentryAndroidOptions.getLogger().t(r5.DEBUG, "attachScreenshot is disabled.", new Object[0]);
                return h5Var;
            }
            boolean z2 = this.d;
            if (z2 || ((CopyOnWriteArraySet) ((vv6) sentryAndroidOptions.getScreenshot()).c).isEmpty()) {
                Activity activityA = t0.y.a();
                if (activityA != null && !io.sentry.util.c.l(l0Var)) {
                    boolean zA = this.c.a();
                    sentryAndroidOptions.getBeforeScreenshotCaptureCallback();
                    if (!zA && (bitmapB = io.sentry.config.a.b(activityA, sentryAndroidOptions.getThreadChecker(), sentryAndroidOptions.getLogger(), this.b)) != null) {
                        if (((CopyOnWriteArraySet) ((vv6) sentryAndroidOptions.getScreenshot()).c).isEmpty() || !z2) {
                            l0Var.d = new io.sentry.a(new k60(this, 16, bitmapB), "screenshot.png", "image/png");
                            l0Var.d(activityA, "android:activity");
                        } else {
                            if (sentryAndroidOptions.getThreadChecker().c()) {
                                hVarD = d(activityA);
                            } else {
                                AtomicReference atomicReference = new AtomicReference(null);
                                CountDownLatch countDownLatch = new CountDownLatch(1);
                                try {
                                    activityA.runOnUiThread(new np0(this, atomicReference, activityA, countDownLatch, 11));
                                    if (countDownLatch.await(2000L, TimeUnit.MILLISECONDS)) {
                                        hVarD = (io.sentry.android.replay.viewhierarchy.h) atomicReference.get();
                                    } else {
                                        sentryAndroidOptions.getLogger().t(r5.WARNING, "Timed out waiting for view hierarchy capture on main thread", new Object[0]);
                                        hVarD = null;
                                    }
                                } catch (Throwable th3) {
                                    sentryAndroidOptions.getLogger().m(r5.ERROR, "Failed to capture view hierarchy", th3);
                                }
                            }
                            if (hVarD == null) {
                                bitmapB.recycle();
                                return h5Var;
                            }
                            try {
                                io.sentry.android.replay.util.f fVar = new io.sentry.android.replay.util.f();
                                try {
                                    IsMutable = bitmapB.isMutable();
                                    try {
                                        try {
                                            if (IsMutable == 0) {
                                                bitmapCopy = bitmapB.copy(Bitmap.Config.RGB_565, true);
                                                if (bitmapCopy == null) {
                                                    bitmapB.recycle();
                                                    fVar.close();
                                                    bitmapB = null;
                                                } else {
                                                    z = true;
                                                    fVar.e(bitmapCopy, hVarD, null);
                                                    if (z && !bitmapB.isRecycled()) {
                                                        bitmapB.recycle();
                                                    }
                                                    fVar.close();
                                                    bitmapB = bitmapCopy;
                                                }
                                            } else {
                                                bitmapCopy = bitmapB;
                                                fVar.e(bitmapCopy, hVarD, null);
                                                if (z) {
                                                    bitmapB.recycle();
                                                }
                                                fVar.close();
                                                bitmapB = bitmapCopy;
                                            }
                                        } catch (Throwable th4) {
                                            th = th4;
                                            sentryAndroidOptions.getLogger().m(r5.ERROR, "Failed to mask screenshot", th);
                                            if (0 != 0) {
                                                IsMutable.recycle();
                                            }
                                            if (!bitmapB.isRecycled()) {
                                                bitmapB.recycle();
                                            }
                                        }
                                        if (bitmapB != null) {
                                            l0Var.d = new io.sentry.a(new k60(this, 16, bitmapB), "screenshot.png", "image/png");
                                            l0Var.d(activityA, "android:activity");
                                        }
                                    } catch (Throwable th5) {
                                        r5 = IsMutable;
                                        th2 = th5;
                                        try {
                                            try {
                                                fVar.close();
                                                throw th2;
                                            } catch (Throwable th6) {
                                                th2.addSuppressed(th6);
                                                throw th2;
                                            }
                                        } catch (Throwable th7) {
                                            th = th7;
                                            IsMutable = r5;
                                            sentryAndroidOptions.getLogger().m(r5.ERROR, "Failed to mask screenshot", th);
                                            if (0 != 0 && !IsMutable.isRecycled()) {
                                                IsMutable.recycle();
                                            }
                                            if (!bitmapB.isRecycled()) {
                                                bitmapB.recycle();
                                            }
                                            bitmapB = null;
                                            if (bitmapB != null) {
                                                l0Var.d = new io.sentry.a(new k60(this, 16, bitmapB), "screenshot.png", "image/png");
                                                l0Var.d(activityA, "android:activity");
                                            }
                                            return h5Var;
                                        }
                                    }
                                } catch (Throwable th8) {
                                    th2 = th8;
                                    r5 = bitmapB;
                                }
                            } catch (Throwable th9) {
                                th = th9;
                                IsMutable = bitmapB;
                            }
                        }
                    }
                }
            } else if (!this.e.getAndSet(true)) {
                sentryAndroidOptions.getLogger().t(r5.WARNING, "Screenshot masking requires sentry-android-replay module", new Object[0]);
                return h5Var;
            }
        }
        return h5Var;
    }

    public final io.sentry.android.replay.viewhierarchy.h d(Activity activity) {
        SentryAndroidOptions sentryAndroidOptions = this.a;
        try {
            View rootView = (activity.getWindow() == null || activity.getWindow().peekDecorView() == null || activity.getWindow().peekDecorView().getRootView() == null) ? null : activity.getWindow().peekDecorView().getRootView();
            if (rootView == null) {
                return null;
            }
            io.sentry.android.replay.viewhierarchy.h hVarM = io.sentry.config.a.m(rootView, null, sentryAndroidOptions.getScreenshot());
            io.sentry.config.a.E(rootView, hVarM, sentryAndroidOptions.getScreenshot(), sentryAndroidOptions.getLogger(), null);
            return hVarM;
        } catch (Throwable th) {
            sentryAndroidOptions.getLogger().m(r5.ERROR, "Failed to build view hierarchy", th);
            return null;
        }
    }

    @Override // io.sentry.g0
    public final io.sentry.protocol.f0 c(io.sentry.protocol.f0 f0Var, io.sentry.l0 l0Var) {
        return f0Var;
    }
}
