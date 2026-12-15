package androidx.core.app;

import android.app.Activity;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.SparseIntArray;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class FrameMetricsAggregator {
    public final mr8 a;

    public FrameMetricsAggregator(int i) {
        mr8 mr8Var = new mr8();
        mr8Var.b = new SparseIntArray[9];
        mr8Var.c = new ArrayList();
        mr8Var.d = new xh2(mr8Var);
        mr8Var.a = i;
        this.a = mr8Var;
    }

    public final void a(Activity activity) {
        mr8 mr8Var = this.a;
        mr8Var.getClass();
        if (mr8.f == null) {
            HandlerThread handlerThread = new HandlerThread("FrameMetricsAggregator");
            mr8.f = handlerThread;
            handlerThread.start();
            mr8.g = new Handler(mr8.f.getLooper());
        }
        for (int i = 0; i <= 8; i++) {
            SparseIntArray[] sparseIntArrayArr = (SparseIntArray[]) mr8Var.b;
            if (sparseIntArrayArr[i] == null && (mr8Var.a & (1 << i)) != 0) {
                sparseIntArrayArr[i] = new SparseIntArray();
            }
        }
        activity.getWindow().addOnFrameMetricsAvailableListener((xh2) mr8Var.d, mr8.g);
        ((ArrayList) mr8Var.c).add(new WeakReference(activity));
    }

    public final void b() {
        mr8 mr8Var = this.a;
        ArrayList arrayList = (ArrayList) mr8Var.c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            WeakReference weakReference = (WeakReference) arrayList.get(size);
            Activity activity = (Activity) weakReference.get();
            if (weakReference.get() != null) {
                activity.getWindow().removeOnFrameMetricsAvailableListener((xh2) mr8Var.d);
                arrayList.remove(size);
            }
        }
    }

    public FrameMetricsAggregator() {
        this(1);
    }
}
