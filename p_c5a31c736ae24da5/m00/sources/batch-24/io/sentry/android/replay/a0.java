package io.sentry.android.replay;

import android.view.View;
import android.view.ViewTreeObserver;
import defpackage.df1;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.r5;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class a0 implements ViewTreeObserver.OnDrawListener {
    public final AtomicBoolean A;
    public final io.sentry.android.replay.screenshot.i B;
    public final SentryAndroidOptions x;
    public WeakReference y;
    public final AtomicBoolean z;

    public a0(SentryAndroidOptions sentryAndroidOptions, ReplayIntegration replayIntegration, b0 b0Var, i0 i0Var) {
        io.sentry.android.replay.screenshot.i cVar;
        i0Var.getClass();
        this.x = sentryAndroidOptions;
        this.z = new AtomicBoolean(true);
        io.sentry.android.replay.util.c cVar2 = new io.sentry.android.replay.util.c();
        this.A = new AtomicBoolean(false);
        int i = z.a[sentryAndroidOptions.getSessionReplay().p.ordinal()];
        if (i == 1) {
            cVar = new io.sentry.android.replay.screenshot.c(sentryAndroidOptions, replayIntegration, b0Var, i0Var);
        } else {
            if (i != 2) {
                c82.b();
                throw null;
            }
            cVar = new df1(i0Var, replayIntegration, sentryAndroidOptions, b0Var, cVar2, new h52(4, this));
        }
        this.B = cVar;
    }

    public final void a(View view) {
        view.getClass();
        WeakReference weakReference = this.y;
        c(weakReference != null ? (View) weakReference.get() : null);
        WeakReference weakReference2 = this.y;
        if (weakReference2 != null) {
            weakReference2.clear();
        }
        this.y = new WeakReference(view);
        if (view.getViewTreeObserver() != null && view.getViewTreeObserver().isAlive()) {
            try {
                view.getViewTreeObserver().addOnDrawListener(this);
            } catch (IllegalStateException unused) {
            }
        }
        this.A.set(true);
        this.B.onContentChanged();
    }

    public final void b() {
        SentryAndroidOptions sentryAndroidOptions = this.x;
        boolean z = sentryAndroidOptions.getSessionReplay().o;
        AtomicBoolean atomicBoolean = this.z;
        if (z) {
            sentryAndroidOptions.getLogger().t(r5.DEBUG, "Capturing screenshot, isCapturing: %s", Boolean.valueOf(atomicBoolean.get()));
        }
        if (!atomicBoolean.get()) {
            if (sentryAndroidOptions.getSessionReplay().o) {
                sentryAndroidOptions.getLogger().t(r5.DEBUG, "ScreenshotRecorder is paused, not capturing screenshot", new Object[0]);
                return;
            }
            return;
        }
        boolean z2 = sentryAndroidOptions.getSessionReplay().o;
        io.sentry.android.replay.screenshot.i iVar = this.B;
        AtomicBoolean atomicBoolean2 = this.A;
        if (z2) {
            sentryAndroidOptions.getLogger().t(r5.DEBUG, "Capturing screenshot, contentChanged: %s, lastCaptureSuccessful: %s", Boolean.valueOf(atomicBoolean2.get()), Boolean.valueOf(iVar.a()));
        }
        if (!atomicBoolean2.get()) {
            iVar.c();
            return;
        }
        WeakReference weakReference = this.y;
        View view = weakReference != null ? (View) weakReference.get() : null;
        if (view == null || view.getWidth() <= 0 || view.getHeight() <= 0 || !view.isShown()) {
            sentryAndroidOptions.getLogger().t(r5.DEBUG, "Root view is invalid, not capturing screenshot", new Object[0]);
            return;
        }
        if (io.sentry.config.a.r(view) == null) {
            sentryAndroidOptions.getLogger().t(r5.DEBUG, "Window is invalid, not capturing screenshot", new Object[0]);
            return;
        }
        try {
            atomicBoolean2.set(false);
            iVar.b(view);
        } catch (Throwable th) {
            sentryAndroidOptions.getLogger().m(r5.WARNING, "Failed to capture replay recording", th);
        }
    }

    public final void c(View view) {
        this.x.getReplayController().getClass();
        if (view == null || view.getViewTreeObserver() == null || !view.getViewTreeObserver().isAlive()) {
            return;
        }
        try {
            view.getViewTreeObserver().removeOnDrawListener(this);
        } catch (IllegalStateException unused) {
        }
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        if (this.z.get()) {
            WeakReference weakReference = this.y;
            View view = weakReference != null ? (View) weakReference.get() : null;
            if (view == null || view.getWidth() <= 0 || view.getHeight() <= 0 || !view.isShown()) {
                this.x.getLogger().t(r5.DEBUG, "Root view is invalid, not capturing screenshot", new Object[0]);
            } else {
                this.A.set(true);
                this.B.onContentChanged();
            }
        }
    }
}
