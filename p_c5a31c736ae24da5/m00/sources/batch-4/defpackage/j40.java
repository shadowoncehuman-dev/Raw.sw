package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.ContextThemeWrapper;
import android.view.GestureDetector;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.testranker.android.R;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class j40 extends yf implements AccessibilityManager.AccessibilityStateChangeListener {
    public final AccessibilityManager A;
    public BottomSheetBehavior B;
    public final GestureDetector C;
    public boolean D;
    public boolean E;
    public boolean F;
    public final String G;
    public final String H;
    public final String I;
    public final g40 J;

    public j40(ContextThemeWrapper contextThemeWrapper) {
        super(a51.x(contextThemeWrapper, null, R.attr.bottomSheetDragHandleStyle, R.style.Widget_Material3_BottomSheet_DragHandle), null, R.attr.bottomSheetDragHandleStyle);
        this.E = false;
        this.F = false;
        this.G = getResources().getString(R.string.bottomsheet_action_expand_description);
        this.H = getResources().getString(R.string.bottomsheet_action_half_expand_description);
        this.I = getResources().getString(R.string.bottomsheet_action_collapse_description);
        this.J = new g40(1, this);
        i40 i40Var = new i40(0, this);
        Context context = getContext();
        this.C = new GestureDetector(context, i40Var, new Handler(Looper.getMainLooper()));
        this.A = (AccessibilityManager) context.getSystemService("accessibility");
        nw7.p(this, new vs5(3, this));
    }

    /* JADX WARN: Code duplicated, block: B:16:0x001e */
    /* JADX WARN: Code duplicated, block: B:17:0x001f */
    private int getNextState() {
        BottomSheetBehavior bottomSheetBehavior = this.B;
        if (bottomSheetBehavior == null) {
            return -1;
        }
        boolean z = bottomSheetBehavior.b;
        int i = bottomSheetBehavior.O;
        if (i == 3) {
            if (z) {
                return 4;
            }
            return 6;
        }
        if (i != 4) {
            if (i != 6) {
                return -1;
            }
            if (!this.D) {
                return 4;
            }
        } else if (!z) {
            return 6;
        }
        return 3;
    }

    private void setBottomSheetBehavior(BottomSheetBehavior<?> bottomSheetBehavior) {
        BottomSheetBehavior bottomSheetBehavior2 = this.B;
        g40 g40Var = this.J;
        if (bottomSheetBehavior2 != null) {
            bottomSheetBehavior2.L(g40Var);
            this.B.M(null);
            this.B.Z = null;
        }
        this.B = bottomSheetBehavior;
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.M(this);
            BottomSheetBehavior bottomSheetBehavior3 = this.B;
            bottomSheetBehavior3.getClass();
            bottomSheetBehavior3.Z = new WeakReference(this);
            d(this.B.O);
            this.B.x(g40Var);
        }
        setClickable(this.B != null);
    }

    public final boolean c() {
        if (this.B == null) {
            return false;
        }
        int nextState = getNextState();
        if (nextState == -1) {
            return true;
        }
        this.B.S(nextState);
        return true;
    }

    public final void d(int i) {
        String str;
        if (i == 4) {
            this.D = true;
        } else if (i == 3) {
            this.D = false;
        }
        int nextState = getNextState();
        if (nextState == 3) {
            str = this.G;
        } else if (nextState != 4) {
            str = nextState != 6 ? null : this.H;
        } else {
            str = this.I;
        }
        nw7.n(this, p5.g, str, new js(1, this));
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        BottomSheetBehavior<?> bottomSheetBehavior;
        super.onAttachedToWindow();
        View view = this;
        while (true) {
            Object parent = view.getParent();
            bottomSheetBehavior = null;
            view = parent instanceof View ? (View) parent : null;
            if (view == null) {
                break;
            }
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof iu0) {
                fu0 fu0Var = ((iu0) layoutParams).a;
                if (fu0Var instanceof BottomSheetBehavior) {
                    bottomSheetBehavior = (BottomSheetBehavior) fu0Var;
                    break;
                }
            }
        }
        setBottomSheetBehavior(bottomSheetBehavior);
        AccessibilityManager accessibilityManager = this.A;
        if (accessibilityManager != null) {
            accessibilityManager.addAccessibilityStateChangeListener(this);
            accessibilityManager.isEnabled();
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        AccessibilityManager accessibilityManager = this.A;
        if (accessibilityManager != null) {
            accessibilityManager.removeAccessibilityStateChangeListener(this);
        }
        setBottomSheetBehavior(null);
        super.onDetachedFromWindow();
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (!isEnabled()) {
            return super.onKeyDown(i, keyEvent);
        }
        if (i == 23 || i == 66) {
            return this.F ? performClick() : c();
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return (this.F || this.E) ? super.onTouchEvent(motionEvent) : this.C.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.F = onClickListener != null;
        super.setOnClickListener(onClickListener);
    }

    @Override // android.view.View
    public void setOnTouchListener(View.OnTouchListener onTouchListener) {
        this.E = onTouchListener != null;
        super.setOnTouchListener(onTouchListener);
    }

    @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
    public final void onAccessibilityStateChanged(boolean z) {
    }
}
