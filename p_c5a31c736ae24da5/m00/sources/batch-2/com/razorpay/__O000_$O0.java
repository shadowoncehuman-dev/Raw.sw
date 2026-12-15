package com.razorpay;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.RelativeLayout;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class __O000_$O0 {
    private float $0o__;
    private View $O0Oo$oo0o;
    private Context O$$$__o0Oo;
    private int OoOo_;
    private ViewGroup _$O0_o;
    private String _Oo_O_$;

    private void $O0Oo$oo0o() {
        int i_$O0_o;
        this.$O0Oo$oo0o = new View(this.O$$$__o0Oo);
        this.$O0Oo$oo0o.setLayoutParams(new RelativeLayout.LayoutParams(0, this.OoOo_));
        if (TextUtils.isEmpty(this._Oo_O_$)) {
            i_$O0_o = _$O0_o();
        } else {
            try {
                i_$O0_o = Color.parseColor(this._Oo_O_$);
            } catch (IllegalArgumentException unused) {
                i_$O0_o = _$O0_o();
            }
        }
        float[] fArr = new float[3];
        Color.colorToHSV(i_$O0_o, fArr);
        fArr[2] = fArr[2] * 0.8f;
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{i_$O0_o, Color.HSVToColor(fArr)});
        gradientDrawable.setCornerRadius(0.0f);
        this.$O0Oo$oo0o.setBackgroundDrawable(gradientDrawable);
        this._$O0_o.addView(this.$O0Oo$oo0o);
    }

    public __O000_$O0(Context context, ViewGroup viewGroup, String str) {
        this._Oo_O_$ = str;
        this.O$$$__o0Oo = context;
        this._$O0_o = viewGroup;
        O$$$__o0Oo();
        this.OoOo_ = O$$$__o0Oo(4);
        $O0Oo$oo0o();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void O$$$__o0Oo(int i, int i2) {
        O__0_0oO o__0_0oO = new O__0_0oO(this.$O0Oo$oo0o, O$$$__o0Oo((int) ((this.$0o__ * i) / 100.0f)));
        o__0_0oO.setDuration(i2);
        this.$O0Oo$oo0o.startAnimation(o__0_0oO);
        o__0_0oO.setAnimationListener(new Animation.AnimationListener() { // from class: com.razorpay.__O000_$O0.1
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }
        });
    }

    private void _$O0_o(int i) {
        O__0_0oO o__0_0oO = new O__0_0oO(this.$O0Oo$oo0o, O$$$__o0Oo((int) this.$0o__));
        o__0_0oO.setDuration(i);
        this.$O0Oo$oo0o.startAnimation(o__0_0oO);
        o__0_0oO.setAnimationListener(new Animation.AnimationListener() { // from class: com.razorpay.__O000_$O0.2
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                __O000_$O0.this.O$$$__o0Oo(0, 10);
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }
        });
    }

    public void hide() {
        _$O0_o(200);
    }

    public void show(int i) {
        if (i == 100) {
            hide();
        } else {
            O$$$__o0Oo(i, 500);
        }
    }

    public __O000_$O0(Context context, ViewGroup viewGroup) {
        this(context, viewGroup, null);
    }

    private int _$O0_o() {
        TypedValue typedValue = new TypedValue();
        if (this.O$$$__o0Oo.getTheme().resolveAttribute(android.R.attr.colorAccent, typedValue, true)) {
            return typedValue.data;
        }
        return Color.parseColor("#4aa3df");
    }

    private int O$$$__o0Oo(int i) {
        return (int) TypedValue.applyDimension(1, i, this.O$$$__o0Oo.getResources().getDisplayMetrics());
    }

    private void O$$$__o0Oo() {
        DisplayMetrics displayMetrics = this.O$$$__o0Oo.getResources().getDisplayMetrics();
        this.$0o__ = displayMetrics.widthPixels / displayMetrics.density;
    }
}
