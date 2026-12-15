package io.sentry.android.replay.screenshot;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Picture;
import android.graphics.PorterDuff;
import android.view.PixelCopy;
import android.view.Surface;
import io.github.expo.kolibri.binary.BinaryTag;
import io.sentry.android.replay.b0;
import io.sentry.r5;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class a implements Runnable {
    public final /* synthetic */ int x;
    public final /* synthetic */ c y;

    public /* synthetic */ a(c cVar, int i) {
        this.x = i;
        this.y = cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.x;
        final c cVar = this.y;
        switch (i) {
            case BinaryTag.BOOLEAN /* 0 */:
                if (cVar.k.get()) {
                    cVar.c.getLogger().t(r5.DEBUG, "Canvas Strategy already closed, skipping picture render", new Object[0]);
                    return;
                }
                Picture picture = (Picture) cVar.f.getAndSet(null);
                if (picture == null) {
                    return;
                }
                try {
                    Canvas canvasLockHardwareCanvas = cVar.m.lockHardwareCanvas();
                    try {
                        canvasLockHardwareCanvas.drawColor(-16777216, PorterDuff.Mode.CLEAR);
                        picture.draw(canvasLockHardwareCanvas);
                        cVar.m.unlockCanvasAndPost(canvasLockHardwareCanvas);
                        if (cVar.e == null) {
                            io.sentry.util.a aVar = cVar.g;
                            aVar.e();
                            try {
                                if (cVar.e == null) {
                                    b0 b0Var = cVar.d;
                                    cVar.e = Bitmap.createBitmap(b0Var.a, b0Var.b, Bitmap.Config.RGB_565);
                                }
                                j93.e(aVar, null);
                                break;
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    j93.e(aVar, th);
                                    throw th2;
                                }
                            }
                        }
                        if (cVar.k.get()) {
                            cVar.c.getLogger().t(r5.DEBUG, "Canvas Strategy already closed, skipping pixel copy request", new Object[0]);
                            return;
                        }
                        Surface surface = cVar.m;
                        Bitmap bitmap = cVar.e;
                        bitmap.getClass();
                        PixelCopy.request(surface, bitmap, new PixelCopy.OnPixelCopyFinishedListener() { // from class: io.sentry.android.replay.screenshot.b
                            @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                            public final void onPixelCopyFinished(int i2) {
                                c cVar2 = cVar;
                                if (cVar2.k.get()) {
                                    cVar2.c.getLogger().t(r5.DEBUG, "CanvasStrategy is closed, ignoring capture result", new Object[0]);
                                    return;
                                }
                                if (i2 != 0) {
                                    cVar2.c.getLogger().t(r5.ERROR, pa3.g(i2, "Canvas Strategy: PixelCopy failed with code "), new Object[0]);
                                    cVar2.i.set(false);
                                    return;
                                }
                                cVar2.i.set(true);
                                Bitmap bitmap2 = cVar2.e;
                                if (bitmap2 == null || bitmap2.isRecycled()) {
                                    return;
                                }
                                cVar2.b.I0(bitmap2);
                            }
                        }, cVar.a.p());
                        return;
                    } catch (Throwable th3) {
                        cVar.m.unlockCanvasAndPost(canvasLockHardwareCanvas);
                        throw th3;
                    }
                } catch (Throwable th4) {
                    cVar.c.getLogger().m(r5.ERROR, "Canvas Strategy: picture render failed", th4);
                    cVar.i.set(false);
                    return;
                }
            default:
                Bitmap bitmap2 = cVar.e;
                if (bitmap2 != null) {
                    synchronized (bitmap2) {
                        if (!bitmap2.isRecycled()) {
                            bitmap2.recycle();
                        }
                        break;
                    }
                }
                cVar.m.release();
                cVar.l.release();
                return;
        }
    }
}
