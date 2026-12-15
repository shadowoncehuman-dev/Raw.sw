package defpackage;

import android.graphics.Bitmap;
import android.view.PixelCopy;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class hy7 implements PixelCopy.OnPixelCopyFinishedListener {
    public final /* synthetic */ AtomicInteger a;
    public final /* synthetic */ CountDownLatch b;
    public final /* synthetic */ AtomicBoolean c;
    public final /* synthetic */ AtomicReference d;

    public hy7(AtomicInteger atomicInteger, CountDownLatch countDownLatch, AtomicBoolean atomicBoolean, AtomicReference atomicReference) {
        this.a = atomicInteger;
        this.b = countDownLatch;
        this.c = atomicBoolean;
        this.d = atomicReference;
    }

    @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
    public final void onPixelCopyFinished(int i) {
        Bitmap bitmap;
        this.a.set(i);
        this.b.countDown();
        if (!this.c.get() || (bitmap = (Bitmap) this.d.getAndSet(null)) == null) {
            return;
        }
        ly7.l(bitmap);
    }
}
