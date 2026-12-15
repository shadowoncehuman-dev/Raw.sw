package defpackage;

import android.view.Choreographer;
import android.view.View;
import com.facebook.react.modules.core.JavaTimerManager;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class sz0 implements Choreographer.FrameCallback {
    public final /* synthetic */ int x;
    public final /* synthetic */ Object y;

    public /* synthetic */ sz0(int i, Object obj) {
        this.x = i;
        this.y = obj;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        switch (this.x) {
            case 0:
                tz0 tz0Var = (tz0) this.y;
                tz0Var.z0 = false;
                tz0Var.measure(View.MeasureSpec.makeMeasureSpec(tz0Var.getWidth(), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(tz0Var.getHeight(), Integer.MIN_VALUE));
                tz0Var.layout(tz0Var.getLeft(), tz0Var.getTop(), tz0Var.getRight(), tz0Var.getBottom());
                break;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                if (!((JavaTimerManager) this.y).E.get() || ((JavaTimerManager) this.y).F.get()) {
                    cb3 cb3Var = ((JavaTimerManager) this.y).I;
                    if (cb3Var != null) {
                        cb3Var.y = true;
                    }
                    JavaTimerManager javaTimerManager = (JavaTimerManager) this.y;
                    cb3 cb3Var2 = new cb3(javaTimerManager, j);
                    javaTimerManager.I = cb3Var2;
                    javaTimerManager.x.runOnJSQueueThread(cb3Var2);
                    ((JavaTimerManager) this.y).z.b(in5.B, this);
                }
                break;
            default:
                pe6 pe6Var = (pe6) this.y;
                pe6Var.B = false;
                pe6Var.measure(View.MeasureSpec.makeMeasureSpec(pe6Var.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(pe6Var.getHeight(), 1073741824));
                pe6Var.layout(pe6Var.getLeft(), pe6Var.getTop(), pe6Var.getRight(), pe6Var.getBottom());
                break;
        }
    }
}
