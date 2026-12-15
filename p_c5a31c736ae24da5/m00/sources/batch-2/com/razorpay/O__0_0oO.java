package com.razorpay;

import android.view.View;
import android.view.animation.Animation;
import android.view.animation.Transformation;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class O__0_0oO extends Animation {
    private View $O0Oo$oo0o;
    private int O$$$__o0Oo;
    private int _$O0_o;

    public O__0_0oO(View view, int i) {
        this.$O0Oo$oo0o = view;
        this.O$$$__o0Oo = i;
        this._$O0_o = view.getWidth();
    }

    @Override // android.view.animation.Animation
    public void applyTransformation(float f, Transformation transformation) {
        int i = this._$O0_o;
        this.$O0Oo$oo0o.getLayoutParams().width = i + ((int) ((this.O$$$__o0Oo - i) * f));
        this.$O0Oo$oo0o.requestLayout();
    }

    @Override // android.view.animation.Animation
    public void initialize(int i, int i2, int i3, int i4) {
        super.initialize(i, i2, i3, i4);
    }

    @Override // android.view.animation.Animation
    public boolean willChangeBounds() {
        return true;
    }
}
