package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import android.widget.TextView;
import com.testranker.android.R;
import java.lang.reflect.Method;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class nc7 implements View.OnLongClickListener, View.OnHoverListener, View.OnAttachStateChangeListener {
    public static nc7 H;
    public static nc7 I;
    public final mc7 A;
    public final mc7 B;
    public int C;
    public int D;
    public oc7 E;
    public boolean F;
    public boolean G;
    public final View x;
    public final CharSequence y;
    public final int z;

    /* JADX WARN: Type inference failed for: r0v0, types: [mc7] */
    /* JADX WARN: Type inference failed for: r0v1, types: [mc7] */
    public nc7(View view, CharSequence charSequence) {
        final int i = 0;
        this.A = new Runnable(this) { // from class: mc7
            public final /* synthetic */ nc7 y;

            {
                this.y = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i2 = i;
                nc7 nc7Var = this.y;
                switch (i2) {
                    case 0:
                        nc7Var.c(false);
                        break;
                    default:
                        nc7Var.a();
                        break;
                }
            }
        };
        final int i2 = 1;
        this.B = new Runnable(this) { // from class: mc7
            public final /* synthetic */ nc7 y;

            {
                this.y = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i3 = i2;
                nc7 nc7Var = this.y;
                switch (i3) {
                    case 0:
                        nc7Var.c(false);
                        break;
                    default:
                        nc7Var.a();
                        break;
                }
            }
        };
        this.x = view;
        this.y = charSequence;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(view.getContext());
        Method method = ow7.a;
        this.z = Build.VERSION.SDK_INT >= 28 ? lt0.n(viewConfiguration) : viewConfiguration.getScaledTouchSlop() / 2;
        this.G = true;
        view.setOnLongClickListener(this);
        view.setOnHoverListener(this);
    }

    public static void b(nc7 nc7Var) {
        nc7 nc7Var2 = H;
        if (nc7Var2 != null) {
            nc7Var2.x.removeCallbacks(nc7Var2.A);
        }
        H = nc7Var;
        if (nc7Var != null) {
            nc7Var.x.postDelayed(nc7Var.A, ViewConfiguration.getLongPressTimeout());
        }
    }

    public final void a() {
        nc7 nc7Var = I;
        View view = this.x;
        if (nc7Var == this) {
            I = null;
            oc7 oc7Var = this.E;
            if (oc7Var != null) {
                View view2 = (View) oc7Var.c;
                if (view2.getParent() != null) {
                    ((WindowManager) ((Context) oc7Var.b).getSystemService("window")).removeView(view2);
                }
                this.E = null;
                this.G = true;
                view.removeOnAttachStateChangeListener(this);
            } else {
                Log.e("TooltipCompatHandler", "sActiveHandler.mPopup == null");
            }
        }
        if (H == this) {
            b(null);
        }
        view.removeCallbacks(this.B);
    }

    public final void c(boolean z) {
        int height;
        int i;
        int i2;
        int i3;
        long longPressTimeout;
        long j;
        long j2;
        View view = this.x;
        if (view.isAttachedToWindow()) {
            b(null);
            nc7 nc7Var = I;
            if (nc7Var != null) {
                nc7Var.a();
            }
            I = this;
            this.F = z;
            oc7 oc7Var = new oc7(view.getContext());
            View view2 = (View) oc7Var.c;
            Context context = (Context) oc7Var.b;
            this.E = oc7Var;
            int width = this.C;
            int i4 = this.D;
            boolean z2 = this.F;
            WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) oc7Var.e;
            if (view2.getParent() != null && view2.getParent() != null) {
                ((WindowManager) context.getSystemService("window")).removeView(view2);
            }
            ((TextView) oc7Var.d).setText(this.y);
            int[] iArr = (int[]) oc7Var.h;
            int[] iArr2 = (int[]) oc7Var.g;
            Rect rect = (Rect) oc7Var.f;
            layoutParams.token = view.getApplicationWindowToken();
            int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(R.dimen.tooltip_precise_anchor_threshold);
            if (view.getWidth() < dimensionPixelOffset) {
                width = view.getWidth() / 2;
            }
            if (view.getHeight() >= dimensionPixelOffset) {
                int dimensionPixelOffset2 = context.getResources().getDimensionPixelOffset(R.dimen.tooltip_precise_anchor_extra_offset);
                height = i4 + dimensionPixelOffset2;
                i = i4 - dimensionPixelOffset2;
            } else {
                height = view.getHeight();
                i = 0;
            }
            layoutParams.gravity = 49;
            int dimensionPixelOffset3 = context.getResources().getDimensionPixelOffset(z2 ? R.dimen.tooltip_y_offset_touch : R.dimen.tooltip_y_offset_non_touch);
            View rootView = view.getRootView();
            ViewGroup.LayoutParams layoutParams2 = rootView.getLayoutParams();
            int i5 = width;
            if (!(layoutParams2 instanceof WindowManager.LayoutParams) || ((WindowManager.LayoutParams) layoutParams2).type != 2) {
                for (Context context2 = view.getContext(); context2 instanceof ContextWrapper; context2 = ((ContextWrapper) context2).getBaseContext()) {
                    if (context2 instanceof Activity) {
                        rootView = ((Activity) context2).getWindow().getDecorView();
                        break;
                    }
                }
            }
            if (rootView == null) {
                Log.e("TooltipPopup", "Cannot find app view");
                i3 = 1;
            } else {
                rootView.getWindowVisibleDisplayFrame(rect);
                if (rect.left >= 0 || rect.top >= 0) {
                    i2 = 0;
                    i3 = 1;
                } else {
                    Resources resources = context.getResources();
                    i3 = 1;
                    int identifier = resources.getIdentifier("status_bar_height", "dimen", "android");
                    int dimensionPixelSize = identifier != 0 ? resources.getDimensionPixelSize(identifier) : 0;
                    DisplayMetrics displayMetrics = resources.getDisplayMetrics();
                    i2 = 0;
                    rect.set(0, dimensionPixelSize, displayMetrics.widthPixels, displayMetrics.heightPixels);
                }
                rootView.getLocationOnScreen(iArr);
                view.getLocationOnScreen(iArr2);
                int i6 = iArr2[i2] - iArr[i2];
                iArr2[i2] = i6;
                iArr2[i3] = iArr2[i3] - iArr[i3];
                layoutParams.x = (i6 + i5) - (rootView.getWidth() / 2);
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i2, i2);
                view2.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                int measuredHeight = view2.getMeasuredHeight();
                int i7 = iArr2[i3];
                int i8 = ((i7 + i) - dimensionPixelOffset3) - measuredHeight;
                int i9 = i7 + height + dimensionPixelOffset3;
                if (z2) {
                    if (i8 >= 0) {
                        layoutParams.y = i8;
                    } else {
                        layoutParams.y = i9;
                    }
                } else if (measuredHeight + i9 <= rect.height()) {
                    layoutParams.y = i9;
                } else {
                    layoutParams.y = i8;
                }
            }
            ((WindowManager) context.getSystemService("window")).addView(view2, layoutParams);
            view.addOnAttachStateChangeListener(this);
            if (this.F) {
                j2 = 2500;
            } else {
                WeakHashMap weakHashMap = nw7.a;
                if ((view.getWindowSystemUiVisibility() & 1) == i3) {
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                    j = 3000;
                } else {
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                    j = 15000;
                }
                j2 = j - longPressTimeout;
            }
            mc7 mc7Var = this.B;
            view.removeCallbacks(mc7Var);
            view.postDelayed(mc7Var, j2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0066 */
    @Override // android.view.View.OnHoverListener
    public final boolean onHover(View view, MotionEvent motionEvent) {
        if (this.E == null || !this.F) {
            View view2 = this.x;
            AccessibilityManager accessibilityManager = (AccessibilityManager) view2.getContext().getSystemService("accessibility");
            if (!accessibilityManager.isEnabled() || !accessibilityManager.isTouchExplorationEnabled()) {
                int action = motionEvent.getAction();
                if (action != 7) {
                    if (action == 10) {
                        this.G = true;
                        a();
                        return false;
                    }
                } else if (view2.isEnabled() && this.E == null) {
                    int x = (int) motionEvent.getX();
                    int y = (int) motionEvent.getY();
                    if (this.G) {
                        this.C = x;
                        this.D = y;
                        this.G = false;
                        b(this);
                    } else {
                        int iAbs = Math.abs(x - this.C);
                        int i = this.z;
                        if (iAbs > i || Math.abs(y - this.D) > i) {
                            this.C = x;
                            this.D = y;
                            this.G = false;
                            b(this);
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        this.C = view.getWidth() / 2;
        this.D = view.getHeight() / 2;
        c(true);
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        a();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }
}
