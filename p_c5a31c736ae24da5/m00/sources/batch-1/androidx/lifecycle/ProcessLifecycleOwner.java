package androidx.lifecycle;

import android.os.Handler;
import com.facebook.imageutils.JfifUtil;
import defpackage.gr3;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Landroidx/lifecycle/ProcessLifecycleOwner;", "Lgr3;", "<init>", "()V", "yi", "lifecycle-process_release"}, k = 1, mv = {2, JfifUtil.MARKER_ESCAPE_BYTE, JfifUtil.MARKER_ESCAPE_BYTE}, xi = 48)
public final class ProcessLifecycleOwner implements gr3 {
    public static final ProcessLifecycleOwner F = new ProcessLifecycleOwner();
    public Handler B;
    public int x;
    public int y;
    public boolean z = true;
    public boolean A = true;
    public final ir3 C = new ir3(this);
    public final h35 D = new h35(5, this);
    public final rr5 E = new rr5(24, this);

    private ProcessLifecycleOwner() {
    }

    public final void b() {
        int i = this.y + 1;
        this.y = i;
        if (i == 1) {
            if (this.z) {
                this.C.d(uq3.ON_RESUME);
                this.z = false;
            } else {
                Handler handler = this.B;
                handler.getClass();
                handler.removeCallbacks(this.D);
            }
        }
    }

    @Override // defpackage.gr3
    public final ir3 j() {
        return this.C;
    }
}
