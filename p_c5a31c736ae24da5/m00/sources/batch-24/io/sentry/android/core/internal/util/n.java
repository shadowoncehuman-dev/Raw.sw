package io.sentry.android.core.internal.util;

import android.os.Handler;
import android.view.Window;
import io.github.expo.kolibri.binary.BinaryTag;
import io.sentry.r5;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class n implements Runnable {
    public final /* synthetic */ int x;
    public final /* synthetic */ s y;
    public final /* synthetic */ Window z;

    public /* synthetic */ n(s sVar, Window window, int i) {
        this.x = i;
        this.y = sVar;
        this.z = window;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.x) {
            case BinaryTag.BOOLEAN /* 0 */:
                s sVar = this.y;
                Window window = this.z;
                if (sVar.y.add(window)) {
                    try {
                        c cVar = sVar.F;
                        o oVar = sVar.G;
                        Handler handler = sVar.A;
                        cVar.getClass();
                        if (oVar != null) {
                            window.addOnFrameMetricsAvailableListener(oVar, handler);
                        }
                    } catch (Throwable th) {
                        sVar.z.m(r5.ERROR, "Failed to add frameMetricsAvailableListener", th);
                        return;
                    }
                }
                break;
            default:
                s sVar2 = this.y;
                Window window2 = this.z;
                try {
                    if (sVar2.y.remove(window2)) {
                        c cVar2 = sVar2.F;
                        o oVar2 = sVar2.G;
                        cVar2.getClass();
                        if (oVar2 != null) {
                            window2.removeOnFrameMetricsAvailableListener(oVar2);
                        }
                    }
                } catch (Throwable th2) {
                    sVar2.z.m(r5.ERROR, "Failed to remove frameMetricsAvailableListener", th2);
                }
                break;
        }
    }
}
