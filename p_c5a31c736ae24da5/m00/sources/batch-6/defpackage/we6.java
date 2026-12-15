package defpackage;

import android.view.ViewParent;
import com.facebook.react.bridge.ReactContext;
import com.google.android.material.bottomsheet.BottomSheetBehavior;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class we6 extends uu5 {
    public float A;
    public int B;
    public boolean C;
    public final g40 D;
    public final ReactContext x;
    public int y;
    public boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public we6(z97 z97Var) {
        super(z97Var);
        z97Var.getClass();
        this.x = z97Var;
        this.D = new g40(4, this);
    }

    private final boolean getHasReceivedInitialLayoutFromParent() {
        return this.y > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getReactHeight() {
        return getMeasuredHeight();
    }

    private final int getReactWidth() {
        return getMeasuredWidth();
    }

    private final fe6 getScreenParent() {
        ViewParent parent = getParent();
        if (parent instanceof fe6) {
            return (fe6) parent;
        }
        return null;
    }

    private final BottomSheetBehavior<fe6> getSheetBehavior() {
        fe6 screenParent = getScreenParent();
        if (screenParent != null) {
            return screenParent.getSheetBehavior();
        }
        p70.s("Required value was null.");
        return null;
    }

    public final ReactContext getReactContext() {
        return this.x;
    }

    public final void j(h48 h48Var) {
        h48Var.getClass();
        int i = h48Var.a.h(8).d;
        fe6 screenParent = getScreenParent();
        this.B = (int) (i + (screenParent != null ? screenParent.getTranslationY() : 0.0f));
        k(this.y, getReactHeight(), o(this.A), this.B);
    }

    public final void k(int i, int i2, int i3, int i4) {
        int iMax = ((i - i2) - i3) - Math.max(i4, 0);
        int reactHeight = getReactHeight();
        setTop(Math.max(iMax, 0));
        setBottom(getTop() + reactHeight);
    }

    public final void l(int i) {
        this.y = i;
        int reactHeight = getReactHeight();
        BottomSheetBehavior<fe6> sheetBehavior = getSheetBehavior();
        if (sheetBehavior != null) {
            k(i, reactHeight, n(sheetBehavior.O), 0);
        } else {
            p70.s("Required value was null.");
        }
    }

    public final void m(BottomSheetBehavior bottomSheetBehavior) {
        if (this.C) {
            return;
        }
        bottomSheetBehavior.x(this.D);
        this.C = true;
    }

    public final int n(int i) {
        BottomSheetBehavior<fe6> sheetBehavior = getSheetBehavior();
        if (sheetBehavior == null) {
            p70.s("Required value was null.");
            return 0;
        }
        if (i == 3) {
            return sheetBehavior.G();
        }
        if (i == 4) {
            return this.y - (sheetBehavior.g ? -1 : sheetBehavior.f);
        }
        if (i == 5) {
            return this.y;
        }
        if (i == 6) {
            return (int) ((1.0f - sheetBehavior.G) * this.y);
        }
        p70.s("[RNScreens] use of stable-state method for unstable state");
        return 0;
    }

    public final int o(float f) {
        fe6 screenParent = getScreenParent();
        if (screenParent != null) {
            return screenParent.getTop();
        }
        return (int) ((f * n(3)) + ((1.0f - f) * n(4)));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        BottomSheetBehavior<fe6> sheetBehavior = getSheetBehavior();
        if (sheetBehavior != null) {
            m(sheetBehavior);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        BottomSheetBehavior<fe6> sheetBehavior = getSheetBehavior();
        if (sheetBehavior == null || !this.C) {
            return;
        }
        sheetBehavior.L(this.D);
        this.C = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (getHasReceivedInitialLayoutFromParent()) {
            int i5 = this.y;
            int i6 = i4 - i2;
            BottomSheetBehavior<fe6> sheetBehavior = getSheetBehavior();
            if (sheetBehavior != null) {
                k(i5, i6, n(sheetBehavior.O), this.B);
            } else {
                p70.s("Required value was null.");
            }
        }
    }
}
