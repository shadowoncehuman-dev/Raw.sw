package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import expo.modules.notifications.service.NotificationsService;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class fb2 extends mm2 {
    public static final double Z = Math.cos(Math.toRadians(30.0d / 2.0d));
    public static final double a0 = Math.cos(Math.toRadians(60.0d / 2.0d));
    public int W;
    public VelocityTracker Y;
    public int R = 1;
    public int S = 1;
    public final long T = 800L;
    public final long U = 2000L;
    public final Handler V = new Handler(Looper.getMainLooper());
    public final lt1 X = new lt1(6, this);

    public static final boolean M(fb2 fb2Var, is7 is7Var, int i, double d) {
        is7 is7Var2;
        if ((fb2Var.S & i) != i) {
            return false;
        }
        is7 is7Var3 = is7.d;
        switch (i) {
            case NotificationsService.ERROR_CODE /* 1 */:
                is7Var2 = is7.e;
                break;
            case 2:
                is7Var2 = is7.d;
                break;
            case 3:
            case 7:
            default:
                is7Var2 = is7.l;
                break;
            case 4:
                is7Var2 = is7.f;
                break;
            case 5:
                is7Var2 = is7.h;
                break;
            case 6:
                is7Var2 = is7.j;
                break;
            case 8:
                is7Var2 = is7.g;
                break;
            case 9:
                is7Var2 = is7.i;
                break;
            case 10:
                is7Var2 = is7.k;
                break;
        }
        is7Var2.getClass();
        return (is7Var.b * is7Var2.b) + (is7Var.a * is7Var2.a) > d;
    }

    public final void B() {
        super.B();
        this.R = 1;
        this.S = 1;
    }

    public final boolean L(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        VelocityTracker velocityTracker = this.Y;
        float rawX = motionEvent.getRawX() - motionEvent.getX();
        float rawY = motionEvent.getRawY() - motionEvent.getY();
        motionEvent.offsetLocation(rawX, rawY);
        velocityTracker.getClass();
        velocityTracker.addMovement(motionEvent);
        motionEvent.offsetLocation(-rawX, -rawY);
        is7 is7Var = is7.d;
        VelocityTracker velocityTracker2 = this.Y;
        velocityTracker2.getClass();
        velocityTracker2.computeCurrentVelocity(1000);
        is7 is7Var2 = new is7(velocityTracker2.getXVelocity(), velocityTracker2.getYVelocity());
        Integer[] numArr = {2, 1, 4, 8};
        ArrayList arrayList = new ArrayList(4);
        for (int i = 0; i < 4; i++) {
            arrayList.add(Boolean.valueOf(M(this, is7Var2, numArr[i].intValue(), Z)));
        }
        Integer[] numArr2 = {5, 9, 6, 10};
        ArrayList arrayList2 = new ArrayList(4);
        for (int i2 = 0; i2 < 4; i2++) {
            arrayList2.add(Boolean.valueOf(M(this, is7Var2, numArr2[i2].intValue(), a0)));
        }
        if (arrayList.isEmpty()) {
            z = false;
            break;
        }
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                z = false;
                break;
            }
            if (((Boolean) it.next()).booleanValue()) {
                z = true;
                break;
            }
        }
        if (arrayList2.isEmpty()) {
            z2 = false;
            break;
        }
        Iterator it2 = arrayList2.iterator();
        while (true) {
            if (!it2.hasNext()) {
                z2 = false;
                break;
            }
            if (((Boolean) it2.next()).booleanValue()) {
                z2 = true;
                break;
            }
        }
        boolean z3 = z | z2;
        boolean z4 = is7Var2.c > ((double) this.U);
        if (this.W != this.R || !z3 || !z4) {
            return false;
        }
        this.V.removeCallbacksAndMessages(null);
        a(false);
        return true;
    }

    public final void a(boolean z) {
        super.a(z);
        k();
    }

    public final void u() {
        this.V.removeCallbacksAndMessages(null);
    }

    public final void w(MotionEvent motionEvent, MotionEvent motionEvent2) {
        motionEvent2.getClass();
        if (J(motionEvent2)) {
            return;
        }
        int i = ((mm2) this).h;
        if (i == 0) {
            this.Y = VelocityTracker.obtain();
            d();
            this.W = 1;
            Handler handler = this.V;
            handler.removeCallbacksAndMessages(null);
            handler.postDelayed(this.X, this.T);
        }
        if (i == 2) {
            L(motionEvent2);
            if (motionEvent2.getPointerCount() > this.W) {
                this.W = motionEvent2.getPointerCount();
            }
            if (motionEvent2.getActionMasked() != 1 || L(motionEvent2)) {
                return;
            }
            m();
        }
    }

    public final void z() {
        VelocityTracker velocityTracker = this.Y;
        if (velocityTracker != null) {
            velocityTracker.recycle();
        }
        this.Y = null;
        this.V.removeCallbacksAndMessages(null);
    }
}
