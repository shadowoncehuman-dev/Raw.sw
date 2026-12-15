package defpackage;

import android.util.Log;
import androidx.recyclerview.widget.RecyclerView;
import androidx.work.impl.foreground.SystemForegroundService;
import java.util.ArrayList;
import java.util.List;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class rb0 implements Runnable {
    public final /* synthetic */ int x;
    public final int y;
    public final Object z;

    public rb0(List list, int i, Throwable th) {
        this.x = 1;
        qj8.e(list, "initCallbacks cannot be null");
        this.z = new ArrayList(list);
        this.y = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.x;
        int i2 = this.y;
        Object obj = this.z;
        switch (i) {
            case 0:
                ve2 ve2Var = (ve2) ((fv6) obj).x;
                if (ve2Var != null) {
                    ve2Var.r(i2);
                }
                break;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                ArrayList arrayList = (ArrayList) obj;
                int size = arrayList.size();
                int i3 = 0;
                if (i2 == 1) {
                    while (i3 < size) {
                        ((dq1) arrayList.get(i3)).b();
                        i3++;
                    }
                } else {
                    while (i3 < size) {
                        ((dq1) arrayList.get(i3)).a();
                        i3++;
                    }
                }
                break;
            case 2:
                RecyclerView recyclerView = ((c34) obj).A0;
                if (!recyclerView.U) {
                    cx5 cx5Var = recyclerView.K;
                    if (cx5Var != null) {
                        cx5Var.z0(recyclerView, i2);
                    } else {
                        Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
                    }
                    break;
                }
                break;
            case 3:
                ((ml4) obj).k(i2);
                break;
            case 4:
                ((SystemForegroundService) obj).B.cancel(i2);
                break;
            default:
                ((d88) obj).i(i2);
                break;
        }
    }

    public /* synthetic */ rb0(int i, int i2, Object obj) {
        this.x = i2;
        this.z = obj;
        this.y = i;
    }
}
