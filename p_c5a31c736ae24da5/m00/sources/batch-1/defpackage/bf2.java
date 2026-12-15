package defpackage;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import com.facebook.imageutils.JfifUtil;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class bf2 implements Runnable {
    public final /* synthetic */ int x;
    public final /* synthetic */ cf2 y;

    public /* synthetic */ bf2(cf2 cf2Var, int i) {
        this.x = i;
        this.y = cf2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.x;
        cf2 cf2Var = this.y;
        switch (i) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                ViewParent parent = cf2Var.A.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
                break;
            default:
                cf2Var.a();
                View view = cf2Var.A;
                if (view.isEnabled() && !view.isLongClickable() && cf2Var.c()) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                    view.onTouchEvent(motionEventObtain);
                    motionEventObtain.recycle();
                    cf2Var.D = true;
                    break;
                }
                break;
        }
    }
}
