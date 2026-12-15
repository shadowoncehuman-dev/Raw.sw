package defpackage;

import android.view.FrameMetrics;
import android.view.Window;
import com.facebook.react.devsupport.inspector.FrameTimingsObserver;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class ii2 implements Window.OnFrameMetricsAvailableListener {
    public final /* synthetic */ FrameTimingsObserver a;

    public /* synthetic */ ii2(FrameTimingsObserver frameTimingsObserver) {
        this.a = frameTimingsObserver;
    }

    @Override // android.view.Window.OnFrameMetricsAvailableListener
    public final void onFrameMetricsAvailable(Window window, FrameMetrics frameMetrics, int i) {
        FrameTimingsObserver.c(this.a, window, frameMetrics, i);
    }
}
