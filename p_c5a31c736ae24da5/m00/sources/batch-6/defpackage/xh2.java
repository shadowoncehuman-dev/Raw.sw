package defpackage;

import android.util.SparseIntArray;
import android.view.FrameMetrics;
import android.view.Window;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class xh2 implements Window.OnFrameMetricsAvailableListener {
    public final /* synthetic */ mr8 a;

    public xh2(mr8 mr8Var) {
        this.a = mr8Var;
    }

    @Override // android.view.Window.OnFrameMetricsAvailableListener
    public final void onFrameMetricsAvailable(Window window, FrameMetrics frameMetrics, int i) {
        mr8 mr8Var = this.a;
        int i2 = mr8Var.a;
        if ((i2 & 1) != 0) {
            mr8.a(((SparseIntArray[]) mr8Var.b)[0], frameMetrics.getMetric(8));
        }
        if ((i2 & 2) != 0) {
            mr8.a(((SparseIntArray[]) mr8Var.b)[1], frameMetrics.getMetric(1));
        }
        if ((i2 & 4) != 0) {
            mr8.a(((SparseIntArray[]) mr8Var.b)[2], frameMetrics.getMetric(3));
        }
        if ((i2 & 8) != 0) {
            mr8.a(((SparseIntArray[]) mr8Var.b)[3], frameMetrics.getMetric(4));
        }
        if ((i2 & 16) != 0) {
            mr8.a(((SparseIntArray[]) mr8Var.b)[4], frameMetrics.getMetric(5));
        }
        if ((i2 & 64) != 0) {
            mr8.a(((SparseIntArray[]) mr8Var.b)[6], frameMetrics.getMetric(7));
        }
        if ((i2 & 32) != 0) {
            mr8.a(((SparseIntArray[]) mr8Var.b)[5], frameMetrics.getMetric(6));
        }
        if ((i2 & 128) != 0) {
            mr8.a(((SparseIntArray[]) mr8Var.b)[7], frameMetrics.getMetric(0));
        }
        if ((i2 & 256) != 0) {
            mr8.a(((SparseIntArray[]) mr8Var.b)[8], frameMetrics.getMetric(2));
        }
    }
}
