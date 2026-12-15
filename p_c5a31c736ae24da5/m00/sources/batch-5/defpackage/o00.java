package defpackage;

import java.lang.ref.WeakReference;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class o00 implements Runnable {
    public final /* synthetic */ int x;
    public final WeakReference y;

    public o00(x00 x00Var, int i) {
        this.x = i;
        switch (i) {
            case 2:
                this.y = new WeakReference(x00Var);
                break;
            default:
                this.y = new WeakReference(x00Var);
                break;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.x;
        WeakReference weakReference = this.y;
        switch (i) {
            case 0:
                if (weakReference.get() != null) {
                    ((p00) weakReference.get()).k0();
                }
                break;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                if (weakReference.get() != null) {
                    ((x00) weakReference.get()).n = false;
                }
                break;
            default:
                if (weakReference.get() != null) {
                    ((x00) weakReference.get()).o = false;
                }
                break;
        }
    }

    public o00(p00 p00Var) {
        this.x = 0;
        this.y = new WeakReference(p00Var);
    }
}
