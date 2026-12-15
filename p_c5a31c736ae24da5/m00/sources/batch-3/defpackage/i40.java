package defpackage;

import android.view.GestureDetector;
import android.view.MotionEvent;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import expo.modules.notifications.service.NotificationsService;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class i40 extends GestureDetector.SimpleOnGestureListener {
    public final /* synthetic */ int x;
    public final /* synthetic */ Object y;

    public /* synthetic */ i40(int i, Object obj) {
        this.x = i;
        this.y = obj;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        int i = this.x;
        Object obj = this.y;
        switch (i) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                BottomSheetBehavior bottomSheetBehavior = ((j40) obj).B;
                if (bottomSheetBehavior == null || !bottomSheetBehavior.J) {
                    return super.onDoubleTap(motionEvent);
                }
                bottomSheetBehavior.S(5);
                return true;
            default:
                id6 id6Var = (id6) obj;
                id6Var.m = motionEvent.getX();
                id6Var.n = motionEvent.getY();
                id6Var.o = 1;
                return true;
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        switch (this.x) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                return ((j40) this.y).isClickable();
            default:
                return super.onDown(motionEvent);
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        switch (this.x) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                return ((j40) this.y).c();
            default:
                return super.onSingleTapConfirmed(motionEvent);
        }
    }
}
