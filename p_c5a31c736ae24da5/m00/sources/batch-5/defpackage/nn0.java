package defpackage;

import android.view.View;
import android.view.Window;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class nn0 implements br3 {
    public final /* synthetic */ int x;
    public final /* synthetic */ Object y;

    public /* synthetic */ nn0(int i, Object obj) {
        this.x = i;
        this.y = obj;
    }

    public final void e(gr3 gr3Var, uq3 uq3Var) {
        Window window;
        View viewPeekDecorView;
        int i = this.x;
        Object obj = this.y;
        switch (i) {
            case 0:
                xf2 xf2Var = (xf2) obj;
                if (uq3Var == uq3.ON_STOP && (window = xf2Var.getWindow()) != null && (viewPeekDecorView = window.peekDecorView()) != null) {
                    viewPeekDecorView.cancelPendingInputEvents();
                    break;
                }
                break;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                xf2 xf2Var2 = (xf2) obj;
                if (uq3Var == uq3.ON_DESTROY) {
                    ((un0) xf2Var2).y.y = null;
                    if (!xf2Var2.isChangingConfigurations()) {
                        xf2Var2.e().a();
                    }
                    rn0 rn0Var = ((un0) xf2Var2).C;
                    xf2 xf2Var3 = rn0Var.A;
                    xf2Var3.getWindow().getDecorView().removeCallbacks(rn0Var);
                    xf2Var3.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(rn0Var);
                }
                break;
            default:
                jj2 jj2Var = (jj2) obj;
                if (uq3Var == uq3.ON_START) {
                    jj2Var.c = true;
                } else if (uq3Var == uq3.ON_STOP) {
                    jj2Var.c = false;
                }
                break;
        }
    }
}
