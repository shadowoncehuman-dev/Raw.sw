package defpackage;

import android.graphics.PointF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.uimanager.events.EventDispatcher;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class w93 {
    public final ViewGroup a;
    public int b;
    public final float[] c;
    public boolean d;
    public long e;
    public final xc7 f;

    public w93(ViewGroup viewGroup) {
        viewGroup.getClass();
        this.a = viewGroup;
        this.b = -1;
        this.c = new float[2];
        this.e = Long.MIN_VALUE;
        this.f = new xc7();
    }

    public final void a(MotionEvent motionEvent, EventDispatcher eventDispatcher) {
        if (this.b == -1) {
            g12.s("ReactNative", "Can't cancel already finished gesture. Is a child View trying to start a gesture from an UP/CANCEL event?");
            return;
        }
        sn2.b(!this.d, "Expected to not have already sent a cancel for this gesture");
        sn2.c(eventDispatcher);
        d95 d95Var = wc7.f;
        int iS = t73.s(this.a);
        int i = this.b;
        long j = this.e;
        float[] fArr = this.c;
        eventDispatcher.e(hj7.D(iS, i, yc7.CANCEL, motionEvent, j, fArr[0], fArr[1], this.f));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int b(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        PointF pointF = dd7.a;
        ViewGroup viewGroup = this.a;
        viewGroup.getClass();
        UiThreadUtil.assertOnUiThread();
        int id = viewGroup.getId();
        float[] fArr = this.c;
        fArr[0] = x;
        fArr[1] = y;
        View viewC = dd7.c(viewGroup, null, fArr);
        if (viewC != 0) {
            while (viewC != 0 && viewC.getId() <= 0) {
                Object parent = viewC.getParent();
                viewC = parent instanceof View ? (View) parent : 0;
            }
            if (viewC != 0) {
                return viewC instanceof nn5 ? ((nn5) viewC).reactTagForTouch(fArr[0], fArr[1]) : viewC.getId();
            }
        }
        return id;
    }

    public final void c(MotionEvent motionEvent, EventDispatcher eventDispatcher, ReactContext reactContext) {
        UIManager uIManagerT;
        UIManager uIManagerT2;
        UIManager uIManagerT3;
        motionEvent.getClass();
        eventDispatcher.getClass();
        int action = motionEvent.getAction() & 255;
        yc7 yc7Var = yc7.START;
        float[] fArr = this.c;
        ViewGroup viewGroup = this.a;
        if (action == 0) {
            if (this.b != -1) {
                g12.g("ReactNative", "Got DOWN touch before receiving UP or CANCEL from last gesture");
            }
            this.d = false;
            this.e = motionEvent.getEventTime();
            this.b = b(motionEvent);
            int iS = t73.s(viewGroup);
            int i = this.b;
            if (reactContext != null && (uIManagerT3 = t73.t(reactContext)) != null) {
                uIManagerT3.markActiveTouchForTag(iS, i);
            }
            d95 d95Var = wc7.f;
            eventDispatcher.e(hj7.D(t73.s(viewGroup), this.b, yc7Var, motionEvent, this.e, fArr[0], fArr[1], this.f));
            return;
        }
        if (this.d) {
            return;
        }
        int i2 = this.b;
        if (i2 == -1) {
            g12.g("ReactNative", "Unexpected state: received touch event but didn't get starting ACTION_DOWN for this gesture before");
            return;
        }
        yc7 yc7Var2 = yc7.END;
        if (action == 1) {
            b(motionEvent);
            int iS2 = t73.s(viewGroup);
            d95 d95Var2 = wc7.f;
            eventDispatcher.e(hj7.D(iS2, this.b, yc7Var2, motionEvent, this.e, fArr[0], fArr[1], this.f));
            int i3 = this.b;
            if (reactContext != null && (uIManagerT2 = t73.t(reactContext)) != null) {
                uIManagerT2.sweepActiveTouchForTag(iS2, i3);
            }
            this.b = -1;
            this.e = Long.MIN_VALUE;
            return;
        }
        if (action == 2) {
            b(motionEvent);
            d95 d95Var3 = wc7.f;
            eventDispatcher.e(hj7.D(t73.s(viewGroup), this.b, yc7.MOVE, motionEvent, this.e, fArr[0], fArr[1], this.f));
            return;
        }
        if (action == 5) {
            d95 d95Var4 = wc7.f;
            eventDispatcher.e(hj7.D(t73.s(viewGroup), this.b, yc7Var, motionEvent, this.e, fArr[0], fArr[1], this.f));
            return;
        }
        if (action == 6) {
            d95 d95Var5 = wc7.f;
            eventDispatcher.e(hj7.D(t73.s(viewGroup), this.b, yc7Var2, motionEvent, this.e, fArr[0], fArr[1], this.f));
            return;
        }
        if (action != 3) {
            g12.s("ReactNative", "Warning : touch event was ignored. Action=" + action + " Target=" + i2);
            return;
        }
        if (this.f.a.get((int) motionEvent.getDownTime(), -1) != -1) {
            a(motionEvent, eventDispatcher);
        } else {
            g12.g("ReactNative", "Received an ACTION_CANCEL touch event for which we have no corresponding ACTION_DOWN");
        }
        int iS3 = t73.s(viewGroup);
        int i4 = this.b;
        if (reactContext != null && (uIManagerT = t73.t(reactContext)) != null) {
            uIManagerT.sweepActiveTouchForTag(iS3, i4);
        }
        this.b = -1;
        this.e = Long.MIN_VALUE;
    }

    public final void d(MotionEvent motionEvent, EventDispatcher eventDispatcher, ReactContext reactContext) {
        UIManager uIManagerT;
        eventDispatcher.getClass();
        if (this.d) {
            return;
        }
        a(motionEvent, eventDispatcher);
        this.d = true;
        if (this.b != -1) {
            int iS = t73.s(this.a);
            int i = this.b;
            if (reactContext != null && (uIManagerT = t73.t(reactContext)) != null) {
                uIManagerT.sweepActiveTouchForTag(iS, i);
            }
        }
        this.b = -1;
    }
}
