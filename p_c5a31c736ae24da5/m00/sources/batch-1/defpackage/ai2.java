package defpackage;

import android.view.FrameMetrics;
import android.view.Window;
import java.lang.ref.WeakReference;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class ai2 implements Window.OnFrameMetricsAvailableListener {
    @Override // android.view.Window.OnFrameMetricsAvailableListener
    public final void onFrameMetricsAvailable(Window window, FrameMetrics frameMetrics, int i) {
        long j;
        long j2;
        long metric = (long) (frameMetrics.getMetric(8) / 1000000.0d);
        bi2 bi2Var = bi2.a;
        bi2.a();
        Iterator it = bi2.d.iterator();
        it.getClass();
        while (it.hasNext()) {
            zh2 zh2Var = (zh2) ((WeakReference) it.next()).get();
            if (zh2Var != null) {
                double d = metric;
                if (d > 18.0d) {
                    j2 = metric / 17;
                    j = j2 - 1;
                } else {
                    j = 0;
                    j2 = 1;
                }
                long j3 = metric - 17;
                zh2Var.a.b++;
                zh2Var.a.a += metric;
                zh2Var.a.c += j2;
                zh2Var.a.d += j;
                if (d >= 700.0d) {
                    zh2Var.a.e++;
                }
                if (d >= 17.0d) {
                    zh2Var.a.f++;
                }
                zh2Var.a.g += j3;
            }
        }
    }
}
