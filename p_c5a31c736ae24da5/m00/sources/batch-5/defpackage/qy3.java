package defpackage;

import java.lang.ref.WeakReference;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class qy3 implements sz3 {
    public final /* synthetic */ int a;
    public final WeakReference b;

    public qy3(ry3 ry3Var, int i) {
        this.a = i;
        switch (i) {
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                this.b = new WeakReference(ry3Var);
                break;
            default:
                this.b = new WeakReference(ry3Var);
                break;
        }
    }

    public final void onResult(Object obj) {
        int i = this.a;
        WeakReference weakReference = this.b;
        switch (i) {
            case 0:
                Throwable th = (Throwable) obj;
                ry3 ry3Var = (ry3) weakReference.get();
                if (ry3Var != null) {
                    int i2 = ry3Var.D;
                    if (i2 != 0) {
                        ry3Var.setImageResource(i2);
                    }
                    sz3 sz3Var = ry3Var.C;
                    if (sz3Var == null) {
                        sz3Var = ry3.N;
                    }
                    sz3Var.onResult(th);
                    break;
                }
                break;
            default:
                zy3 zy3Var = (zy3) obj;
                ry3 ry3Var2 = (ry3) weakReference.get();
                if (ry3Var2 != null) {
                    ry3Var2.setComposition(zy3Var);
                    break;
                }
                break;
        }
    }
}
