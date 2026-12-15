package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import androidx.appcompat.widget.Toolbar;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class tz0 extends Toolbar {
    public boolean A0;
    public final sz0 B0;
    public final of6 u0;
    public final boolean v0;
    public final boolean w0;
    public n53 x0;
    public boolean y0;
    public boolean z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tz0(Context context, of6 of6Var) {
        super(context);
        context.getClass();
        this.u0 = of6Var;
        this.v0 = true;
        this.w0 = true;
        this.x0 = n53.e;
        getMenu();
        this.B0 = new sz0(0, this);
    }

    public final of6 getConfig() {
        return this.u0;
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        int iMax;
        this.A0 = true;
        WindowInsets windowInsetsOnApplyWindowInsets = super.onApplyWindowInsets(windowInsets);
        n53 n53VarA = l70.A(this, 128, windowInsetsOnApplyWindowInsets);
        n53 n53VarA2 = l70.A(this, 519, windowInsetsOnApplyWindowInsets);
        of6 of6Var = this.u0;
        boolean consumeTopInset = of6Var.getLegacyTopInsetBehavior() ? true : of6Var.getConsumeTopInset();
        boolean consumeLeftInset = of6Var.getConsumeLeftInset();
        boolean consumeRightInset = of6Var.getConsumeRightInset();
        boolean consumeBottomInset = of6Var.getConsumeBottomInset();
        if (!consumeTopInset && !consumeLeftInset && !consumeRightInset && !consumeBottomInset) {
            this.A0 = false;
            this.x0 = n53.e;
            w();
            return windowInsetsOnApplyWindowInsets;
        }
        n53 n53VarC = n53.c(consumeLeftInset ? n53VarA.a + n53VarA2.a : 0, 0, consumeRightInset ? n53VarA.c + n53VarA2.c : 0, 0);
        if (consumeTopInset) {
            iMax = Math.max(n53VarA.b, this.w0 ? n53VarA2.b : 0);
        } else {
            iMax = 0;
        }
        n53 n53VarC2 = n53.c(0, iMax, 0, consumeBottomInset ? n53VarA.d : 0);
        n53 n53VarC3 = n53.c(n53VarC.a + n53VarC2.a, n53VarC.b + n53VarC2.b, n53VarC.c + n53VarC2.c, n53VarC.d + n53VarC2.d);
        if (!t73.d(this.x0, n53VarC3)) {
            this.x0 = n53VarC3;
            int i = n53VarC3.a;
            int i2 = n53VarC3.b;
            int i3 = n53VarC3.c;
            int i4 = n53VarC3.d;
            this.y0 = this.v0;
            setPadding(i, i2, i3, i4);
        }
        return windowInsetsOnApplyWindowInsets;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        Activity currentActivity;
        super.onAttachedToWindow();
        of6 of6Var = this.u0;
        if (of6Var.getLegacyTopInsetBehavior() || !of6Var.getConsumeTopInset() || this.A0) {
            return;
        }
        Context context = getContext();
        z97 z97Var = context instanceof z97 ? (z97) context : null;
        if (z97Var == null || (currentActivity = z97Var.a.getCurrentActivity()) == null) {
            return;
        }
        View decorView = currentActivity.getWindow().getDecorView();
        decorView.getClass();
        WeakHashMap weakHashMap = nw7.a;
        h48 h48VarA = gw7.a(decorView);
        int i = h48VarA == null ? 0 : h48VarA.a.h(647).b;
        if (i > 0) {
            int paddingLeft = getPaddingLeft();
            int paddingRight = getPaddingRight();
            int paddingBottom = getPaddingBottom();
            this.y0 = this.v0;
            setPadding(paddingLeft, i, paddingRight, paddingBottom);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.A0 = false;
        this.x0 = n53.e;
        w();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.u0.c(this, z || this.y0);
        this.y0 = false;
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        sz0 sz0Var;
        Window window;
        WindowManager.LayoutParams attributes;
        super.requestLayout();
        Context context = getContext();
        context.getClass();
        Activity currentActivity = ((z97) context).a.getCurrentActivity();
        Integer numValueOf = (currentActivity == null || (window = currentActivity.getWindow()) == null || (attributes = window.getAttributes()) == null) ? null : Integer.valueOf(attributes.softInputMode);
        if (Build.VERSION.SDK_INT > 29 || numValueOf == null || numValueOf.intValue() != 32 || this.z0 || (sz0Var = this.B0) == null) {
            return;
        }
        this.z0 = true;
        jn5 jn5Var = jn5.f;
        if (jn5Var != null) {
            jn5Var.b(in5.z, sz0Var);
        } else {
            a66.m("ReactChoreographer needs to be initialized.");
        }
    }

    public final void w() {
        if (getPaddingTop() == 0 && getPaddingBottom() == 0 && getPaddingLeft() == 0 && getPaddingRight() == 0) {
            return;
        }
        this.y0 = this.v0;
        setPadding(0, 0, 0, 0);
    }
}
