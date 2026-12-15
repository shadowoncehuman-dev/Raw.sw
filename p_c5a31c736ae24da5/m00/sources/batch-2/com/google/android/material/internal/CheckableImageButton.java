package com.google.android.material.internal;

import android.R;
import android.content.Context;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Checkable;
import defpackage.xf;
import defpackage.yf0;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class CheckableImageButton extends xf implements Checkable {
    public static final int[] E = {R.attr.state_checked};
    public boolean A;
    public boolean B;
    public boolean C;
    public yf0 D;

    public CheckableImageButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.B = true;
        this.C = true;
        nw7.p(this, new vs5(4, this));
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return this.A;
    }

    @Override // android.widget.ImageView, android.view.View
    public final int[] onCreateDrawableState(int i) {
        return this.A ? View.mergeDrawableStates(super.onCreateDrawableState(i + 1), E) : super.onCreateDrawableState(i);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        this.D = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof zf0)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        zf0 zf0Var = (zf0) parcelable;
        super.onRestoreInstanceState(zf0Var.x);
        setChecked(zf0Var.z);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        zf0 zf0Var = new zf0(super.onSaveInstanceState());
        zf0Var.z = this.A;
        return zf0Var;
    }

    public void setCheckable(boolean z) {
        if (this.B != z) {
            this.B = z;
            sendAccessibilityEvent(0);
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        if (!this.B || this.A == z) {
            return;
        }
        this.A = z;
        refreshDrawableState();
        sendAccessibilityEvent(2048);
    }

    @Override // android.view.View
    public void setFocusable(boolean z) {
        yf0 yf0Var;
        boolean zIsFocusable = isFocusable();
        super.setFocusable(z);
        if (zIsFocusable == z || (yf0Var = this.D) == null) {
            return;
        }
        yf0Var.c();
    }

    public void setOnFocusableChangedListener(yf0 yf0Var) {
        this.D = yf0Var;
    }

    public void setPressable(boolean z) {
        this.C = z;
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        if (this.C) {
            super.setPressed(z);
        }
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        setChecked(!this.A);
    }

    public CheckableImageButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.testranker.android.R.attr.imageButtonStyle);
    }

    public CheckableImageButton(Context context) {
        this(context, null);
    }
}
