package io.sentry.react;

import android.view.Choreographer;
import com.facebook.react.bridge.Promise;
import io.sentry.ILogger;
import io.sentry.r5;
import io.sentry.z4;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class p implements Choreographer.FrameCallback {
    public final /* synthetic */ ILogger A;
    public final /* synthetic */ z4 x;
    public final /* synthetic */ Promise y;
    public final /* synthetic */ AtomicBoolean z;

    public /* synthetic */ p(z4 z4Var, Promise promise, AtomicBoolean atomicBoolean, ILogger iLogger) {
        this.x = z4Var;
        this.y = promise;
        this.z = atomicBoolean;
        this.A = iLogger;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        Promise promise = this.y;
        double d = this.x.now().d() / 1.0E9d;
        if (this.z.compareAndSet(false, true)) {
            try {
                promise.resolve(Double.valueOf(d));
            } catch (Throwable th) {
                this.A.m(r5.WARNING, "Failed to resolve time to display measurement.", th);
            }
        }
    }
}
