package defpackage;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class cf2 implements View.OnTouchListener, View.OnAttachStateChangeListener {
    public final View A;
    public bf2 B;
    public bf2 C;
    public boolean D;
    public int E;
    public final int[] F = new int[2];
    public final float x;
    public final int y;
    public final int z;

    public cf2(View view) {
        this.A = view;
        view.setLongClickable(true);
        view.addOnAttachStateChangeListener(this);
        this.x = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        int tapTimeout = ViewConfiguration.getTapTimeout();
        this.y = tapTimeout;
        this.z = (ViewConfiguration.getLongPressTimeout() + tapTimeout) / 2;
    }

    public final void a() {
        bf2 bf2Var = this.C;
        View view = this.A;
        if (bf2Var != null) {
            view.removeCallbacks(bf2Var);
        }
        bf2 bf2Var2 = this.B;
        if (bf2Var2 != null) {
            view.removeCallbacks(bf2Var2);
        }
    }

    public abstract bp6 b();

    public abstract boolean c();

    public boolean d() {
        bp6 bp6VarB = b();
        if (bp6VarB == null || !bp6VarB.a()) {
            return true;
        }
        bp6VarB.dismiss();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005c */
    /* JADX WARN: Code duplicated, block: B:24:0x0062 */
    /* JADX WARN: Code duplicated, block: B:25:0x0065 */
    /* JADX WARN: Code duplicated, block: B:50:0x00cb */
    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z;
        gn1 gn1VarK;
        boolean z2 = this.D;
        View view2 = this.A;
        if (z2) {
            bp6 bp6VarB = b();
            if (bp6VarB != null && bp6VarB.a() && (gn1VarK = bp6VarB.k()) != null && gn1VarK.isShown()) {
                MotionEvent motionEventObtainNoHistory = MotionEvent.obtainNoHistory(motionEvent);
                int[] iArr = this.F;
                view2.getLocationOnScreen(iArr);
                motionEventObtainNoHistory.offsetLocation(iArr[0], iArr[1]);
                gn1VarK.getLocationOnScreen(iArr);
                motionEventObtainNoHistory.offsetLocation(-iArr[0], -iArr[1]);
                boolean zB = gn1VarK.b(motionEventObtainNoHistory, this.E);
                motionEventObtainNoHistory.recycle();
                int actionMasked = motionEvent.getActionMasked();
                boolean z3 = (actionMasked == 1 || actionMasked == 3) ? false : true;
                if (zB && z3) {
                    z = true;
                } else if (d()) {
                    z = false;
                } else {
                    z = true;
                }
            } else if (d()) {
                z = true;
            } else {
                z = false;
            }
        } else {
            if (view2.isEnabled()) {
                int actionMasked2 = motionEvent.getActionMasked();
                if (actionMasked2 == 0) {
                    this.E = motionEvent.getPointerId(0);
                    if (this.B == null) {
                        this.B = new bf2(this, 0);
                    }
                    view2.postDelayed(this.B, this.y);
                    if (this.C == null) {
                        this.C = new bf2(this, 1);
                    }
                    view2.postDelayed(this.C, this.z);
                } else if (actionMasked2 == 1) {
                    a();
                } else if (actionMasked2 == 2) {
                    int iFindPointerIndex = motionEvent.findPointerIndex(this.E);
                    if (iFindPointerIndex >= 0) {
                        float x = motionEvent.getX(iFindPointerIndex);
                        float y = motionEvent.getY(iFindPointerIndex);
                        float f = this.x;
                        float f2 = -f;
                        if (x < f2 || y < f2 || x >= (view2.getRight() - view2.getLeft()) + f || y >= (view2.getBottom() - view2.getTop()) + f) {
                            a();
                            view2.getParent().requestDisallowInterceptTouchEvent(true);
                            if (c()) {
                                z = true;
                            }
                        }
                    }
                } else if (actionMasked2 == 3) {
                    a();
                }
                z = false;
            } else {
                z = false;
            }
            if (z) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                view2.onTouchEvent(motionEventObtain);
                motionEventObtain.recycle();
            }
        }
        this.D = z;
        return z || z2;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.D = false;
        this.E = -1;
        bf2 bf2Var = this.B;
        if (bf2Var != null) {
            this.A.removeCallbacks(bf2Var);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }
}
