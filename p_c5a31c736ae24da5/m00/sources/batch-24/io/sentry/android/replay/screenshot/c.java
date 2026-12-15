package io.sentry.android.replay.screenshot;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Picture;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.view.Surface;
import android.view.View;
import defpackage.fq3;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.android.replay.ReplayIntegration;
import io.sentry.android.replay.b0;
import io.sentry.android.replay.i0;
import io.sentry.r5;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class c implements i {
    public final i0 a;
    public final ReplayIntegration b;
    public final SentryAndroidOptions c;
    public final b0 d;
    public volatile Bitmap e;
    public final AtomicReference f;
    public final io.sentry.util.a g;
    public final Lazy h;
    public final AtomicBoolean i;
    public final j j;
    public final AtomicBoolean k;
    public final SurfaceTexture l;
    public final Surface m;
    public final a n;

    public c(SentryAndroidOptions sentryAndroidOptions, ReplayIntegration replayIntegration, b0 b0Var, i0 i0Var) {
        i0Var.getClass();
        this.a = i0Var;
        this.b = replayIntegration;
        this.c = sentryAndroidOptions;
        this.d = b0Var;
        this.f = new AtomicReference(null);
        this.g = new io.sentry.util.a();
        this.h = ej2.A(fq3.z, new h52(5, this));
        this.i = new AtomicBoolean(false);
        this.j = new j();
        this.k = new AtomicBoolean(false);
        SurfaceTexture surfaceTexture = new SurfaceTexture(false);
        surfaceTexture.setDefaultBufferSize(b0Var.a, b0Var.b);
        this.l = surfaceTexture;
        this.m = new Surface(surfaceTexture);
        io.sentry.util.c.a("ReplayCanvasStrategy");
        this.n = new a(this, 0);
    }

    @Override // io.sentry.android.replay.screenshot.i
    public final boolean a() {
        return this.i.get();
    }

    @Override // io.sentry.android.replay.screenshot.i
    public final void b(View view) {
        AtomicBoolean atomicBoolean = this.k;
        if (atomicBoolean.get()) {
            return;
        }
        Picture picture = new Picture();
        b0 b0Var = this.d;
        Canvas canvasBeginRecording = picture.beginRecording(b0Var.a, b0Var.b);
        canvasBeginRecording.getClass();
        j jVar = this.j;
        jVar.getClass();
        jVar.a = canvasBeginRecording;
        jVar.setMatrix((Matrix) this.h.getValue());
        view.draw(jVar);
        picture.endRecording();
        if (atomicBoolean.get()) {
            return;
        }
        this.f.set(picture);
        d(this.a.p(), new io.sentry.android.replay.util.i(this.n, "screenshot_recorder.canvas"));
    }

    @Override // io.sentry.android.replay.screenshot.i
    public final void c() {
        Bitmap bitmap;
        if (!this.i.get() || (bitmap = this.e) == null || bitmap.isRecycled()) {
            return;
        }
        this.b.I0(bitmap);
    }

    @Override // io.sentry.android.replay.screenshot.i
    public final void close() {
        this.k.set(true);
        d(this.a.p(), new io.sentry.android.replay.util.i(new a(this, 1), "CanvasStrategy.close"));
        this.f.getAndSet(null);
    }

    public final void d(Handler handler, io.sentry.android.replay.util.i iVar) {
        try {
            handler.post(iVar);
        } catch (Throwable th) {
            this.c.getLogger().m(r5.ERROR, "Canvas Strategy: failed to post runnable ".concat(iVar.x), th);
        }
    }

    @Override // io.sentry.android.replay.screenshot.i
    public final void onContentChanged() {
    }
}
