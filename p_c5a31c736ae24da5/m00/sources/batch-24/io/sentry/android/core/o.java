package io.sentry.android.core;

import android.os.Debug;
import io.sentry.p3;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class o implements io.sentry.c1 {
    @Override // io.sentry.c1
    public final void a(p3 p3Var) {
        long jFreeMemory = Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory();
        long nativeHeapSize = Debug.getNativeHeapSize() - Debug.getNativeHeapFreeSize();
        p3Var.c = jFreeMemory;
        p3Var.d = true;
        p3Var.e = nativeHeapSize;
        p3Var.f = true;
    }

    @Override // io.sentry.c1
    public final void c() {
    }
}
