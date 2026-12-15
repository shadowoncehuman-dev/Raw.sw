package defpackage;

import android.R;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.PaintDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RectShape;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import android.provider.Settings;
import android.util.TypedValue;
import android.view.Choreographer;
import android.view.Display;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.swmansion.gesturehandler.react.RNGestureHandlerModule;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class hj5 extends ViewGroup implements cl4, js5 {
    public static hj5 C0;
    public static hj5 D0;
    public boolean A;
    public boolean A0;
    public Integer B;
    public Double C;
    public Boolean D;
    public String E;
    public bl4 F;
    public Integer G;
    public boolean H;
    public boolean I;
    public boolean J;
    public int K;
    public int L;
    public int M;
    public int N;
    public float O;
    public float P;
    public float Q;
    public float R;
    public int S;
    public int T;
    public float U;
    public float V;
    public float W;
    public Integer a0;
    public float b0;
    public float c0;
    public boolean d0;
    public z75 e0;
    public boolean f0;
    public long g0;
    public int h0;
    public boolean i0;
    public AnimatorSet j0;
    public PaintDrawable k0;
    public long l0;
    public dj5 m0;
    public j03 n0;
    public cj5 o0;
    public boolean p0;
    public boolean q0;
    public boolean r0;
    public gj5 s0;
    public final int[] t0;
    public boolean u0;
    public RippleDrawable v0;
    public boolean w0;
    public Integer x;
    public boolean x0;
    public Integer y;
    public boolean y0;
    public boolean z;
    public boolean z0;
    public static final TypedValue B0 = new TypedValue();
    public static final b81 E0 = new b81(3);
    public static final ej5 F0 = new ej5();

    public hj5(z97 z97Var) {
        super(z97Var);
        this.I = true;
        this.K = 50;
        this.L = 100;
        this.M = -1;
        this.N = -1;
        this.O = 1.0f;
        this.P = 1.0f;
        this.Q = 1.0f;
        this.R = 1.0f;
        this.S = 50;
        this.T = 100;
        this.U = -1.0f;
        this.V = -1.0f;
        this.W = -1.0f;
        this.e0 = z75.B;
        this.g0 = -1L;
        this.h0 = -1;
        this.t0 = new int[2];
        setOnClickListener(E0);
        setClickable(true);
        setFocusable(true);
        this.f0 = true;
        setClipChildren(false);
    }

    private final float getAnimatorDurationScale() {
        if (Build.VERSION.SDK_INT >= 33) {
            return o5.a();
        }
        try {
            return Settings.Global.getFloat(getContext().getContentResolver(), "animator_duration_scale");
        } catch (Settings.SettingNotFoundException unused) {
            return 1.0f;
        }
    }

    private final boolean getEffectiveHover() {
        return this.q0 && isEnabled();
    }

    private final boolean getHasOpacityAnimation() {
        return (this.O == 1.0f && this.P == 1.0f && getHoverOpacity() == 1.0f) ? false : true;
    }

    private final boolean getHasScaleAnimation() {
        return (this.Q == 1.0f && this.R == 1.0f && getHoverScale() == 1.0f) ? false : true;
    }

    private final boolean getHasUnderlayAnimation() {
        if (this.k0 != null) {
            return (this.b0 == this.c0 && getHoverUnderlayOpacity() == this.c0) ? false : true;
        }
        return false;
    }

    private final float getRestingOpacity() {
        return getEffectiveHover() ? getHoverOpacity() : this.P;
    }

    private final float getRestingScale() {
        return getEffectiveHover() ? getHoverScale() : this.R;
    }

    private final float getRestingUnderlayOpacity() {
        return getEffectiveHover() ? getHoverUnderlayOpacity() : this.c0;
    }

    public static void n(hj5 hj5Var, long j) {
        hj5Var.m0 = null;
        hj5Var.q(hj5Var.getRestingOpacity(), hj5Var.getRestingScale(), hj5Var.getRestingUnderlayOpacity(), j);
    }

    public static boolean w(cl clVar) {
        Iterator it = clVar.iterator();
        while (true) {
            a3 a3Var = (a3) it;
            if (!a3Var.hasNext()) {
                return false;
            }
            View view = (View) a3Var.next();
            if (view instanceof hj5) {
                hj5 hj5Var = (hj5) view;
                if (hj5Var.x0 || hj5Var.isPressed()) {
                    return true;
                }
            }
            if ((view instanceof ViewGroup) && w(new cl(7, (ViewGroup) view))) {
                return true;
            }
        }
    }

    public final boolean a() {
        return false;
    }

    public final boolean b(List list, fl4 fl4Var) {
        list.getClass();
        if (list.isEmpty()) {
            return true;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            mm2 mm2Var = (mm2) it.next();
            if (!mm2Var.H(fl4Var) && !fl4Var.H(mm2Var) && !t73.d(mm2Var.f, this) && !(mm2Var instanceof vt2)) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x003f */
    /* JADX WARN: Code duplicated, block: B:26:0x0043 */
    /* JADX WARN: Code duplicated, block: B:29:0x0051 */
    /* JADX WARN: Code duplicated, block: B:31:0x005b */
    /* JADX WARN: Code duplicated, block: B:36:0x0069 */
    /* JADX WARN: Code duplicated, block: B:67:0x009e */
    /* JADX WARN: Code duplicated, block: B:68:0x0080 */
    /* JADX WARN: Code duplicated, block: B:69:0x0080 */
    /* JADX WARN: Code duplicated, block: B:72:0x006d */
    /* JADX WARN: Code duplicated, block: B:73:0x007c */
    /* JADX WARN: Code duplicated, block: B:76:0x004b */
    public final boolean c(MotionEvent motionEvent) {
        a3 a3Var;
        boolean z;
        View view;
        hj5 hj5Var;
        boolean z2 = false;
        if (motionEvent.getAction() != 3 && motionEvent.getAction() != 1 && motionEvent.getActionMasked() != 6) {
            int i = 0;
            while (true) {
                if (!(i < getChildCount())) {
                    hj5 hj5Var2 = C0;
                    if (hj5Var2 != null) {
                        if (!this.I) {
                            if (!(hj5Var2 != null ? hj5Var2.I : false)) {
                                break;
                            }
                            break;
                        }
                        if (hj5Var2 != this) {
                            break;
                        }
                        break;
                    }
                    C0 = this;
                    z2 = true;
                    break;
                }
                int i2 = i + 1;
                View childAt = getChildAt(i);
                if (childAt == null) {
                    a66.a();
                    return false;
                }
                if (childAt instanceof hj5) {
                    hj5 hj5Var3 = (hj5) childAt;
                    if (hj5Var3.x0 || hj5Var3.isPressed()) {
                        break;
                    }
                    if (childAt instanceof ViewGroup) {
                        a3Var = new a3(7, (ViewGroup) childAt);
                        while (true) {
                            if (a3Var.hasNext()) {
                                z = false;
                                break;
                            }
                            view = (View) a3Var.next();
                            if (view instanceof hj5) {
                                hj5Var = (hj5) view;
                                if (hj5Var.x0 && !hj5Var.isPressed()) {
                                    if ((view instanceof ViewGroup) || !w(new cl(7, (ViewGroup) view))) {
                                    }
                                }
                            } else if (view instanceof ViewGroup) {
                            }
                            z = true;
                            break;
                        }
                        if (z) {
                            break;
                        }
                    }
                    i = i2;
                } else {
                    if (childAt instanceof ViewGroup) {
                        a3Var = new a3(7, (ViewGroup) childAt);
                        while (true) {
                            if (a3Var.hasNext()) {
                                z = false;
                                break;
                            }
                            view = (View) a3Var.next();
                            if (view instanceof hj5) {
                                hj5Var = (hj5) view;
                                if (hj5Var.x0) {
                                }
                            } else if (view instanceof ViewGroup) {
                            }
                            z = true;
                            break;
                        }
                        if (z) {
                            break;
                            break;
                        }
                    }
                    i = i2;
                }
            }
            if (z2) {
                this.x0 = true;
            }
        }
        return z2;
    }

    public final boolean d() {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.getClass();
        PaintDrawable paintDrawable = this.k0;
        if (paintDrawable != null) {
            canvas.save();
            qx4.e(this, canvas, null);
            paintDrawable.setBounds(0, 0, getWidth(), getHeight());
            paintDrawable.draw(canvas);
            canvas.restore();
        }
        RippleDrawable rippleDrawable = this.v0;
        if (rippleDrawable != null) {
            if (!this.A) {
                canvas.save();
                qx4.e(this, canvas, null);
            }
            rippleDrawable.setBounds(0, 0, getWidth(), getHeight());
            rippleDrawable.draw(canvas);
            if (!this.A) {
                canvas.restore();
            }
        }
        if (!this.w0) {
            super.dispatchDraw(canvas);
            return;
        }
        canvas.save();
        qx4.e(this, canvas, null);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        if (motionEvent.getActionMasked() == 0) {
            this.A0 = true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final void drawableHotspotChanged(float f, float f2) {
        hj5 hj5Var = C0;
        if (hj5Var == null || hj5Var == this) {
            super.drawableHotspotChanged(f, f2);
            RippleDrawable rippleDrawable = this.v0;
            if (rippleDrawable != null) {
                rippleDrawable.setHotspot(f, f2);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        RippleDrawable rippleDrawable = this.v0;
        if (rippleDrawable == null || !rippleDrawable.isStateful()) {
            return;
        }
        rippleDrawable.setState(getDrawableState());
    }

    public final void e(fl4 fl4Var, int i) {
        if (this.B == null) {
            return;
        }
        boolean z = this.z0;
        if (i == 2) {
            this.A0 = false;
            u(fj5.y, fl4Var);
            this.y0 = false;
            if (this.J && this.M >= 0) {
                j03 j03Var = new j03(this, 27, fl4Var);
                this.n0 = j03Var;
                Handler handler = getHandler();
                if (handler != null) {
                    handler.postDelayed(j03Var, this.M);
                }
            }
        }
        if (i == 1 || i == 3 || i == 5) {
            if (z) {
                u(fj5.z, fl4Var);
            }
            j03 j03Var2 = this.n0;
            if (j03Var2 != null) {
                Handler handler2 = getHandler();
                if (handler2 != null) {
                    handler2.removeCallbacks(j03Var2);
                }
                this.n0 = null;
            }
        }
        if (i == 5 && !this.y0 && z) {
            u(fj5.x, fl4Var);
        }
        if (i == 1 || i == 3 || i == 5) {
            u(fj5.D, fl4Var);
        }
    }

    public final void f(fl4 fl4Var) {
        boolean z;
        if (this.B == null || (z = ((mm2) fl4Var).k) == this.z0) {
            return;
        }
        if (z) {
            u(fj5.y, fl4Var);
            return;
        }
        u(fj5.z, fl4Var);
        j03 j03Var = this.n0;
        if (j03Var != null) {
            Handler handler = getHandler();
            if (handler != null) {
                handler.removeCallbacks(j03Var);
            }
            this.n0 = null;
        }
    }

    public final boolean g() {
        return false;
    }

    public final float getActiveOpacity() {
        return this.O;
    }

    public final float getActiveScale() {
        return this.Q;
    }

    public final float getActiveUnderlayOpacity() {
        return this.b0;
    }

    public final float getDefaultOpacity() {
        return this.P;
    }

    public final float getDefaultScale() {
        return this.R;
    }

    public final float getDefaultUnderlayOpacity() {
        return this.c0;
    }

    public final boolean getExclusive() {
        return this.I;
    }

    public final boolean getHasLongPressHandler() {
        return this.J;
    }

    public final int getHoverAnimationInDuration() {
        return this.S;
    }

    public final int getHoverAnimationOutDuration() {
        return this.T;
    }

    public final float getHoverOpacity() {
        float f = this.U;
        return f < 0.0f ? this.P : f;
    }

    public final float getHoverScale() {
        float f = this.V;
        return f < 0.0f ? this.R : f;
    }

    public final float getHoverUnderlayOpacity() {
        float f = this.W;
        return f < 0.0f ? this.c0 : f;
    }

    public final int getLongPressAnimationOutDuration() {
        int i = this.N;
        return i < 0 ? this.L : i;
    }

    public final int getLongPressDuration() {
        return this.M;
    }

    public final Boolean getManagedHandlerCancelOnLeave() {
        return this.D;
    }

    public final bl4 getManagedHandlerHitSlop() {
        return this.F;
    }

    public final boolean getManagedHandlerNeedsUpdate() {
        return this.H;
    }

    public final Integer getManagedHandlerTag() {
        return this.B;
    }

    public final String getManagedHandlerTestID() {
        return this.E;
    }

    public final Integer getModuleId() {
        return this.G;
    }

    public final boolean getNeedsOffscreenAlphaCompositing() {
        return this.d0;
    }

    public final Double getPendingHandlerTag() {
        return this.C;
    }

    public z75 getPointerEvents() {
        return this.e0;
    }

    public final Integer getRippleColor() {
        return this.x;
    }

    public final Integer getRippleRadius() {
        return this.y;
    }

    public final int getTapAnimationInDuration() {
        return this.K;
    }

    public final int getTapAnimationOutDuration() {
        return this.L;
    }

    public final Integer getUnderlayColor() {
        return this.a0;
    }

    public final boolean getUseBorderlessDrawable() {
        return this.A;
    }

    public final boolean getUseDrawableOnForeground() {
        return this.z;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return this.d0;
    }

    public final Boolean j(mm2 mm2Var) {
        mm2Var.getClass();
        return null;
    }

    public final boolean k(boolean z) {
        return z || !this.A0;
    }

    public final Boolean l(View view, MotionEvent motionEvent) {
        if (view != null) {
            return Boolean.valueOf(view.onTouchEvent(motionEvent));
        }
        return null;
    }

    public final void m(MotionEvent motionEvent) {
        if (C0 == this) {
            C0 = null;
            D0 = this;
        }
        this.x0 = false;
    }

    public final void o() {
        if (isPressed()) {
            return;
        }
        if (getEffectiveHover()) {
            q(getHoverOpacity(), getHoverScale(), getHoverUnderlayOpacity(), this.S);
        } else {
            q(this.P, this.R, this.c0, this.T);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        Handler handler;
        Handler handler2;
        dj5 dj5Var = this.m0;
        if (dj5Var != null && (handler2 = getHandler()) != null) {
            handler2.removeCallbacks(dj5Var);
        }
        this.m0 = null;
        j03 j03Var = this.n0;
        if (j03Var != null && (handler = getHandler()) != null) {
            handler.removeCallbacks(j03Var);
        }
        this.n0 = null;
        s();
        AnimatorSet animatorSet = this.j0;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.j0 = null;
        this.q0 = false;
        r();
        if (C0 == this) {
            C0 = null;
        }
        if (D0 == this) {
            D0 = null;
        }
        super.onDetachedFromWindow();
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002e */
    /* JADX WARN: Code duplicated, block: B:24:0x004d */
    /* JADX WARN: Code duplicated, block: B:44:0x009a */
    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        int actionMasked = motionEvent.getActionMasked();
        int i = 2;
        if (actionMasked == 9) {
            s();
            if (!this.q0) {
                this.q0 = true;
                Activity activityA = u02.a(getContext());
                View viewFindViewById = activityA != null ? activityA.findViewById(R.id.content) : null;
                int[] iArr = this.t0;
                if (viewFindViewById != null) {
                    viewFindViewById.getLocationOnScreen(iArr);
                } else {
                    iArr[0] = 0;
                    iArr[1] = 0;
                }
                int toolType = motionEvent.getToolType(0);
                if (toolType == 1) {
                    i = 0;
                } else if (toolType == 2) {
                    i = 1;
                } else if (toolType != 3) {
                    if (toolType != 4) {
                        i = 4;
                    } else {
                        i = 1;
                    }
                }
                this.s0 = v(motionEvent, i);
                t();
                o();
            }
        } else if (actionMasked == 10) {
            if (isPressed()) {
                this.q0 = false;
                this.r0 = false;
                int toolType2 = motionEvent.getToolType(0);
                if (toolType2 == 1) {
                    i = 0;
                } else if (toolType2 == 2) {
                    i = 1;
                } else if (toolType2 != 3) {
                    if (toolType2 != 4) {
                        i = 4;
                    } else {
                        i = 1;
                    }
                }
                this.s0 = v(motionEvent, i);
                t();
            } else {
                s();
                int toolType3 = motionEvent.getToolType(0);
                if (toolType3 == 1) {
                    i = 0;
                } else if (toolType3 == 2) {
                    i = 1;
                } else if (toolType3 != 3) {
                    if (toolType3 != 4) {
                        i = 4;
                    } else {
                        i = 1;
                    }
                }
                cj5 cj5Var = new cj5(this, v(motionEvent, i));
                this.o0 = cj5Var;
                Choreographer.getInstance().postFrameCallback(cj5Var);
            }
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        accessibilityNodeInfo.getClass();
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        Object tag = getTag(expo.modules.notifications.R.id.react_test_id);
        if (tag instanceof String) {
            accessibilityNodeInfo.setViewIdResourceName((String) tag);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        if (super.onInterceptTouchEvent(motionEvent)) {
            return true;
        }
        onTouchEvent(motionEvent);
        return isPressed();
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        this.i0 = true;
        return super.onKeyUp(i, keyEvent);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f0 = true;
        y();
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0107 */
    /* JADX WARN: Code duplicated, block: B:103:0x010f */
    /* JADX WARN: Code duplicated, block: B:105:0x0113 */
    /* JADX WARN: Code duplicated, block: B:107:0x0117 */
    /* JADX WARN: Code duplicated, block: B:111:0x011e */
    /* JADX WARN: Code duplicated, block: B:49:0x0084 */
    /* JADX WARN: Code duplicated, block: B:60:0x009c */
    /* JADX WARN: Code duplicated, block: B:64:0x00ab */
    /* JADX WARN: Code duplicated, block: B:66:0x00af */
    /* JADX WARN: Code duplicated, block: B:68:0x00b5 */
    /* JADX WARN: Code duplicated, block: B:69:0x00b7 */
    /* JADX WARN: Code duplicated, block: B:70:0x00b9 */
    /* JADX WARN: Code duplicated, block: B:72:0x00bc */
    /* JADX WARN: Code duplicated, block: B:73:0x00be */
    /* JADX WARN: Code duplicated, block: B:74:0x00c0 */
    /* JADX WARN: Code duplicated, block: B:80:0x00d9 */
    /* JADX WARN: Code duplicated, block: B:93:0x00f6 */
    /* JADX WARN: Code duplicated, block: B:95:0x00fc */
    /* JADX WARN: Code duplicated, block: B:96:0x00fe */
    /* JADX WARN: Code duplicated, block: B:97:0x0100 */
    /* JADX WARN: Code duplicated, block: B:98:0x0102 */
    /* JADX WARN: Code duplicated, block: B:99:0x0104 */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0104, code lost:
    
        if (r7 != 6) goto L112;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onTouchEvent(android.view.MotionEvent r10) {
        /*
            Method dump skipped, instruction units count: 289
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hj5.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void p() {
        Handler handler;
        dj5 dj5Var = this.m0;
        if (dj5Var != null && (handler = getHandler()) != null) {
            handler.removeCallbacks(dj5Var);
        }
        long j = this.K;
        long j2 = this.L;
        long j3 = this.M;
        long longPressAnimationOutDuration = getLongPressAnimationOutDuration();
        long jUptimeMillis = SystemClock.uptimeMillis() - this.l0;
        if (j3 >= 0 && jUptimeMillis >= j3) {
            q(getRestingOpacity(), getRestingScale(), getRestingUnderlayOpacity(), longPressAnimationOutDuration);
            return;
        }
        if (jUptimeMillis >= j) {
            q(getRestingOpacity(), getRestingScale(), getRestingUnderlayOpacity(), j2);
            return;
        }
        if (2 * jUptimeMillis >= j2) {
            q(getRestingOpacity(), getRestingScale(), getRestingUnderlayOpacity(), jUptimeMillis);
            return;
        }
        long j4 = j - jUptimeMillis;
        q(this.O, this.Q, this.b0, j4);
        dj5 dj5Var2 = new dj5(this, j2);
        this.m0 = dj5Var2;
        Handler handler2 = getHandler();
        if (handler2 != null) {
            handler2.postDelayed(dj5Var2, (long) (j4 * getAnimatorDurationScale()));
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0029 */
    /* JADX WARN: Code duplicated, block: B:19:0x002d */
    /* JADX WARN: Code duplicated, block: B:22:0x003b */
    /* JADX WARN: Code duplicated, block: B:24:0x0045 */
    /* JADX WARN: Code duplicated, block: B:29:0x0053 */
    /* JADX WARN: Code duplicated, block: B:65:0x00be */
    /* JADX WARN: Code duplicated, block: B:66:0x0069 */
    /* JADX WARN: Code duplicated, block: B:67:0x0069 */
    /* JADX WARN: Code duplicated, block: B:68:0x0065 */
    /* JADX WARN: Code duplicated, block: B:71:0x0057 */
    /* JADX WARN: Code duplicated, block: B:74:0x0035 */
    @Override // android.view.View
    public final boolean performClick() {
        a3 a3Var;
        View view;
        hj5 hj5Var;
        int i = 0;
        while (true) {
            boolean z = true;
            if (!(i < getChildCount())) {
                Context context = getContext();
                context.getClass();
                Object systemService = context.getSystemService("accessibility");
                systemService.getClass();
                if (((AccessibilityManager) systemService).isTouchExplorationEnabled() && !isPressed()) {
                    int i2 = wj5.B;
                    wj5 wj5VarJ = tn2.j(this);
                    if (wj5VarJ != null) {
                        wj5VarJ.i(this);
                    }
                } else if (this.i0) {
                    int i3 = wj5.B;
                    wj5 wj5VarJ2 = tn2.j(this);
                    if (wj5VarJ2 != null) {
                        wj5VarJ2.i(this);
                    }
                    this.i0 = false;
                }
                if (D0 != this) {
                    break;
                }
                if (C0 == this) {
                    C0 = null;
                    D0 = this;
                }
                D0 = null;
                return super.performClick();
            }
            int i4 = i + 1;
            View childAt = getChildAt(i);
            if (childAt == null) {
                a66.a();
                return false;
            }
            if (childAt instanceof hj5) {
                hj5 hj5Var2 = (hj5) childAt;
                if (hj5Var2.x0 || hj5Var2.isPressed()) {
                    break;
                }
                if (childAt instanceof ViewGroup) {
                    a3Var = new a3(7, (ViewGroup) childAt);
                    while (true) {
                        if (a3Var.hasNext()) {
                            z = false;
                            break;
                        }
                        view = (View) a3Var.next();
                        if (view instanceof hj5) {
                            hj5Var = (hj5) view;
                            if (!hj5Var.x0 && !hj5Var.isPressed()) {
                                if (!(view instanceof ViewGroup) && w(new cl(7, (ViewGroup) view))) {
                                    break;
                                }
                            } else {
                                break;
                            }
                        } else if (!(view instanceof ViewGroup)) {
                        }
                    }
                    if (z) {
                        break;
                    }
                }
                i = i4;
            } else {
                if (childAt instanceof ViewGroup) {
                    a3Var = new a3(7, (ViewGroup) childAt);
                    while (true) {
                        if (a3Var.hasNext()) {
                            z = false;
                            break;
                        }
                        view = (View) a3Var.next();
                        if (view instanceof hj5) {
                            hj5Var = (hj5) view;
                            if (!hj5Var.x0) {
                                break;
                            }
                            break;
                            break;
                        }
                        if (!(view instanceof ViewGroup)) {
                        }
                    }
                    if (z) {
                        break;
                        break;
                    }
                }
                i = i4;
            }
        }
        return false;
    }

    public final void q(float f, float f2, float f3, long j) {
        float f4;
        if (getHasOpacityAnimation() || getHasScaleAnimation() || getHasUnderlayAnimation()) {
            AnimatorSet animatorSet = this.j0;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            this.j0 = null;
            float animatorDurationScale = (long) (j * getAnimatorDurationScale());
            Display display = getDisplay();
            if (display != null) {
                Display.Mode[] supportedModes = display.getSupportedModes();
                supportedModes.getClass();
                float refreshRate = 0.0f;
                for (Display.Mode mode : supportedModes) {
                    if (mode.getRefreshRate() > refreshRate) {
                        refreshRate = mode.getRefreshRate();
                    }
                }
                if (refreshRate <= 0.0f) {
                    refreshRate = display.getRefreshRate() > 0.0f ? display.getRefreshRate() : 60.0f;
                }
                f4 = 1000.0f / refreshRate;
            } else {
                f4 = 16.0f;
            }
            if (animatorDurationScale < f4) {
                if (getHasOpacityAnimation()) {
                    setAlpha(f);
                }
                if (getHasScaleAnimation()) {
                    setScaleX(f2);
                    setScaleY(f2);
                }
                if (getHasUnderlayAnimation()) {
                    PaintDrawable paintDrawable = this.k0;
                    paintDrawable.getClass();
                    paintDrawable.setAlpha((int) (f3 * 255.0f));
                    return;
                }
                return;
            }
            ArrayList arrayList = new ArrayList();
            if (getHasOpacityAnimation()) {
                arrayList.add(ObjectAnimator.ofFloat(this, "alpha", f));
            }
            if (getHasScaleAnimation()) {
                arrayList.add(ObjectAnimator.ofFloat(this, "scaleX", f2));
                arrayList.add(ObjectAnimator.ofFloat(this, "scaleY", f2));
            }
            if (getHasUnderlayAnimation()) {
                PaintDrawable paintDrawable2 = this.k0;
                paintDrawable2.getClass();
                arrayList.add(ObjectAnimator.ofInt(paintDrawable2, "alpha", (int) (f3 * 255.0f)));
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            animatorSet2.playTogether(arrayList);
            animatorSet2.setDuration(j);
            animatorSet2.setInterpolator(new h22(1));
            animatorSet2.start();
            this.j0 = animatorSet2;
        }
    }

    public final void r() {
        if (getHasOpacityAnimation()) {
            setAlpha(this.P);
        }
        if (getHasScaleAnimation()) {
            setScaleX(this.R);
            setScaleY(this.R);
        }
        PaintDrawable paintDrawable = this.k0;
        if (paintDrawable != null) {
            paintDrawable.setAlpha((int) (this.c0 * 255.0f));
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        Integer num;
        Integer num2;
        om2 orchestrator;
        mm2 mm2VarF;
        super.requestDisallowInterceptTouchEvent(z);
        if (!z || (num = this.G) == null || (num2 = this.B) == null) {
            return;
        }
        int iIntValue = num2.intValue();
        int i = wj5.B;
        wj5 wj5VarJ = tn2.j(this);
        if (wj5VarJ == null || (orchestrator = wj5VarJ.getOrchestrator()) == null) {
            return;
        }
        RNGestureHandlerModule.Companion.getClass();
        tj5 tj5Var = (tj5) RNGestureHandlerModule.access$getRegistries$cp().get(num);
        if (tj5Var == null || (mm2VarF = tj5Var.f(iIntValue)) == null || orchestrator.l || mm2VarF.f == null) {
            return;
        }
        mm2VarF.e();
    }

    public final void s() {
        cj5 cj5Var = this.o0;
        if (cj5Var != null) {
            Choreographer.getInstance().removeFrameCallback(cj5Var);
        }
        this.o0 = null;
    }

    public final void setActiveOpacity(float f) {
        this.O = f;
    }

    public final void setActiveScale(float f) {
        this.Q = f;
    }

    public final void setActiveUnderlayOpacity(float f) {
        this.b0 = f;
        this.f0 = true;
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        qx4.L(this, Integer.valueOf(i));
    }

    public final void setDefaultOpacity(float f) {
        this.P = f;
    }

    public final void setDefaultScale(float f) {
        this.R = f;
    }

    public final void setDefaultUnderlayOpacity(float f) {
        this.c0 = f;
        this.f0 = true;
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        hj5 hj5Var;
        Handler handler;
        boolean z2 = z != isEnabled();
        super.setEnabled(z);
        if (z2) {
            if (z || !isPressed()) {
                hj5Var = this;
            } else {
                setPressed(false);
                dj5 dj5Var = this.m0;
                if (dj5Var != null && (handler = getHandler()) != null) {
                    handler.removeCallbacks(dj5Var);
                }
                this.m0 = null;
                hj5Var = this;
                hj5Var.q(getRestingOpacity(), getRestingScale(), getRestingUnderlayOpacity(), 0L);
            }
            hj5Var.H = true;
            hj5Var.t();
            if (hj5Var.q0) {
                hj5Var.o();
            }
        }
    }

    public final void setExclusive(boolean z) {
        this.I = z;
    }

    public final void setHasLongPressHandler(boolean z) {
        this.J = z;
    }

    public final void setHoverAnimationInDuration(int i) {
        this.S = i;
    }

    public final void setHoverAnimationOutDuration(int i) {
        this.T = i;
    }

    public final void setHoverOpacity(float f) {
        this.U = f;
    }

    public final void setHoverScale(float f) {
        this.V = f;
    }

    public final void setHoverUnderlayOpacity(float f) {
        this.W = f;
        this.f0 = true;
    }

    public final void setLongPressAnimationOutDuration(int i) {
        this.N = i;
    }

    public final void setLongPressDuration(int i) {
        this.M = i;
    }

    public final void setManagedHandlerCancelOnLeave(Boolean bool) {
        this.D = bool;
        this.H = true;
    }

    public final void setManagedHandlerHitSlop(bl4 bl4Var) {
        this.F = bl4Var;
        this.H = true;
    }

    public final void setManagedHandlerNeedsUpdate(boolean z) {
        this.H = z;
    }

    public final void setManagedHandlerTag(Integer num) {
        this.B = num;
    }

    public final void setManagedHandlerTestID(String str) {
        this.E = str;
        this.H = true;
    }

    public final void setModuleId(Integer num) {
        this.G = num;
        this.H = true;
    }

    public final void setNeedsOffscreenAlphaCompositing(boolean z) {
        this.d0 = z;
    }

    public final void setOverflow(String str) {
        this.w0 = t73.d(str, "hidden");
        invalidate();
    }

    public final void setPendingHandlerTag(Double d) {
        this.C = d;
        this.H = true;
    }

    public void setPointerEvents(z75 z75Var) {
        z75Var.getClass();
        this.e0 = z75Var;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0036 */
    /* JADX WARN: Code duplicated, block: B:26:0x003a */
    /* JADX WARN: Code duplicated, block: B:29:0x0048 */
    /* JADX WARN: Code duplicated, block: B:31:0x0052 */
    /* JADX WARN: Code duplicated, block: B:36:0x0060 */
    /* JADX WARN: Code duplicated, block: B:47:0x007d */
    /* JADX WARN: Code duplicated, block: B:73:0x007d */
    /* JADX WARN: Code duplicated, block: B:74:0x0077 */
    /* JADX WARN: Code duplicated, block: B:75:0x0077 */
    /* JADX WARN: Code duplicated, block: B:78:0x0064 */
    /* JADX WARN: Code duplicated, block: B:79:0x0073 */
    /* JADX WARN: Code duplicated, block: B:82:0x0042 */
    @Override // android.view.View
    public void setPressed(boolean z) {
        boolean z2;
        hj5 hj5Var;
        a3 a3Var;
        boolean z3;
        View view;
        hj5 hj5Var2;
        if (!this.I) {
            hj5 hj5Var3 = C0;
            z2 = true;
            if (hj5Var3 != null && hj5Var3.I) {
                z2 = false;
                break;
            }
            int i = 0;
            while (true) {
                if (!(i < getChildCount())) {
                    break;
                }
                int i2 = i + 1;
                View childAt = getChildAt(i);
                if (childAt == null) {
                    a66.a();
                    return;
                }
                if (childAt instanceof hj5) {
                    hj5 hj5Var4 = (hj5) childAt;
                    if (!hj5Var4.x0 && !hj5Var4.isPressed()) {
                        if (childAt instanceof ViewGroup) {
                            a3Var = new a3(7, (ViewGroup) childAt);
                            while (true) {
                                if (a3Var.hasNext()) {
                                    z3 = false;
                                    break;
                                }
                                view = (View) a3Var.next();
                                if (view instanceof hj5) {
                                    hj5Var2 = (hj5) view;
                                    if (hj5Var2.x0 && !hj5Var2.isPressed()) {
                                        if ((view instanceof ViewGroup) || !w(new cl(7, (ViewGroup) view))) {
                                        }
                                    }
                                } else if (view instanceof ViewGroup) {
                                }
                                z3 = true;
                                break;
                            }
                            if (z3) {
                            }
                        }
                        i = i2;
                    }
                } else {
                    if (childAt instanceof ViewGroup) {
                        a3Var = new a3(7, (ViewGroup) childAt);
                        while (true) {
                            if (a3Var.hasNext()) {
                                z3 = false;
                                break;
                            }
                            view = (View) a3Var.next();
                            if (view instanceof hj5) {
                                hj5Var2 = (hj5) view;
                                if (hj5Var2.x0) {
                                }
                            } else if (view instanceof ViewGroup) {
                            }
                            z3 = true;
                            break;
                        }
                        if (z3) {
                        }
                    }
                    i = i2;
                }
                z2 = false;
                break;
            }
        }
        z2 = false;
        break;
        if (!z || C0 == this || z2) {
            this.x0 = z;
            super.setPressed(z);
            if (z) {
                dj5 dj5Var = this.m0;
                if (dj5Var != null) {
                    Handler handler = getHandler();
                    if (handler != null) {
                        handler.removeCallbacks(dj5Var);
                    }
                    this.m0 = null;
                }
                this.l0 = SystemClock.uptimeMillis();
                hj5Var = this;
                hj5Var.q(this.O, this.Q, this.b0, this.K);
            } else {
                hj5Var = this;
                hj5Var.p();
            }
        } else {
            hj5Var = this;
        }
        if (z || C0 != hj5Var) {
            return;
        }
        hj5Var.x0 = false;
    }

    public final void setRippleColor(Integer num) {
        this.x = num;
        this.f0 = true;
    }

    public final void setRippleRadius(Integer num) {
        this.y = num;
        this.f0 = true;
    }

    public final void setTapAnimationInDuration(int i) {
        this.K = i;
    }

    public final void setTapAnimationOutDuration(int i) {
        this.L = i;
    }

    public final void setTouched(boolean z) {
        this.x0 = z;
    }

    public final void setUnderlayColor(Integer num) {
        this.a0 = num;
        this.f0 = true;
    }

    public final void setUseBorderlessDrawable(boolean z) {
        this.A = z;
    }

    public final void setUseDrawableOnForeground(boolean z) {
        this.z = z;
        this.f0 = true;
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public final void t() {
        boolean effectiveHover;
        if (this.B == null || (effectiveHover = getEffectiveHover()) == this.u0) {
            return;
        }
        this.u0 = effectiveHover;
        fj5 fj5Var = effectiveHover ? fj5.B : fj5.C;
        gj5 gj5Var = this.s0;
        if (gj5Var == null) {
            return;
        }
        Context context = getContext();
        ReactContext reactContext = context instanceof ReactContext ? (ReactContext) context : null;
        if (reactContext == null) {
            return;
        }
        getId();
        EventDispatcher eventDispatcherN = t73.n(reactContext);
        bj5 bj5Var = (bj5) bj5.c.f();
        if (bj5Var == null) {
            bj5Var = new bj5();
        }
        bj5Var.init(t73.s(this), getId());
        bj5Var.a = fj5Var;
        bj5Var.b = new aj5(ak4.A(gj5Var.a), ak4.A(gj5Var.b), ak4.A(gj5Var.c), ak4.A(gj5Var.d), 1, gj5Var.e, gj5Var.f);
        eventDispatcherN.e(bj5Var);
    }

    public final void u(fj5 fj5Var, fl4 fl4Var) {
        Context context = getContext();
        ReactContext reactContext = context instanceof ReactContext ? (ReactContext) context : null;
        if (reactContext == null) {
            return;
        }
        getId();
        EventDispatcher eventDispatcherN = t73.n(reactContext);
        bj5 bj5Var = (bj5) bj5.c.f();
        if (bj5Var == null) {
            bj5Var = new bj5();
        }
        bj5Var.init(t73.s(this), getId());
        bj5Var.a = fj5Var;
        bj5Var.b = new aj5(ak4.A(((mm2) fl4Var).y), ak4.A(((mm2) fl4Var).z), ak4.A(fl4Var.o()), ak4.A(fl4Var.p()), ((mm2) fl4Var).D, ((mm2) fl4Var).I, ((mm2) fl4Var).k);
        eventDispatcherN.e(bj5Var);
        if (fj5Var == fj5.y) {
            this.z0 = true;
        } else if (fj5Var == fj5.z) {
            this.z0 = false;
        }
    }

    public final gj5 v(MotionEvent motionEvent, int i) {
        Integer num;
        mm2 mm2VarF;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        float rawX = motionEvent.getRawX();
        int[] iArr = this.t0;
        boolean zS = false;
        float f = rawX - iArr[0];
        float rawY = motionEvent.getRawY() - iArr[1];
        float x2 = motionEvent.getX();
        float y2 = motionEvent.getY();
        Integer num2 = this.G;
        if (num2 != null && (num = this.B) != null) {
            int iIntValue = num.intValue();
            RNGestureHandlerModule.Companion.getClass();
            tj5 tj5Var = (tj5) RNGestureHandlerModule.access$getRegistries$cp().get(num2);
            if (tj5Var != null && (mm2VarF = tj5Var.f(iIntValue)) != null) {
                zS = mm2VarF.s(this, x2, y2);
            }
        }
        return new gj5(x, y, f, rawY, i, zS);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        drawable.getClass();
        return super.verifyDrawable(drawable) || drawable.equals(this.k0) || drawable.equals(this.v0);
    }

    public final boolean x(MotionEvent motionEvent) {
        return motionEvent.getX() >= 0.0f && motionEvent.getY() >= 0.0f && motionEvent.getX() < ((float) getWidth()) && motionEvent.getY() < ((float) getHeight());
    }

    public final void y() {
        ColorStateList colorStateList;
        RippleDrawable rippleDrawable;
        PaintDrawable paintDrawable;
        if (this.f0) {
            this.f0 = false;
            setForeground(null);
            Integer num = this.x;
            if (num != null && num.intValue() == 0) {
                rippleDrawable = null;
            } else {
                int[][] iArr = {new int[]{R.attr.state_enabled}};
                Integer num2 = this.y;
                Integer num3 = this.x;
                if (num3 != null) {
                    colorStateList = new ColorStateList(iArr, new int[]{num3.intValue()});
                } else {
                    Resources.Theme theme = getContext().getTheme();
                    TypedValue typedValue = B0;
                    theme.resolveAttribute(R.attr.colorControlHighlight, typedValue, true);
                    colorStateList = new ColorStateList(iArr, new int[]{typedValue.data});
                }
                rippleDrawable = new RippleDrawable(colorStateList, null, this.A ? null : new ShapeDrawable(new RectShape()));
                if (num2 != null) {
                    rippleDrawable.setRadius((int) ak4.E(num2.intValue()));
                }
            }
            Integer num4 = this.a0;
            boolean z = num4 != null && Color.alpha(num4.intValue()) == 0;
            boolean z2 = (this.c0 == 0.0f && this.b0 == 0.0f && getHoverUnderlayOpacity() == 0.0f) ? false : true;
            if (z || !z2) {
                paintDrawable = null;
            } else {
                Integer num5 = this.a0;
                paintDrawable = new PaintDrawable(num5 != null ? num5.intValue() : -16777216);
                paintDrawable.setAlpha((int) (this.c0 * 255.0f));
            }
            this.k0 = paintDrawable;
            if (paintDrawable != null) {
                paintDrawable.setCallback(this);
            }
            if (!this.z || rippleDrawable == null) {
                this.v0 = rippleDrawable;
                if (rippleDrawable != null) {
                    rippleDrawable.setCallback(this);
                }
            } else {
                setForeground(rippleDrawable);
                this.v0 = null;
            }
            r();
        }
    }

    public final void i(MotionEvent motionEvent) {
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDrawableHotspotChanged(float f, float f2) {
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }
}
