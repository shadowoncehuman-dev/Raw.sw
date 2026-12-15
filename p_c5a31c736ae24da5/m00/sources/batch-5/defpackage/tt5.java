package defpackage;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class tt5 extends t47 {
    public boolean t0;
    public Integer u0;
    public Integer v0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tt5(Context context) {
        super(context);
        context.getClass();
        this.t0 = true;
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        setBackground(new RippleDrawable(new ColorStateList(new int[][]{new int[]{R.attr.state_pressed}}, new int[]{i}), new ColorDrawable(i), null));
    }

    @Override // defpackage.t47, android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z) {
        if (!this.t0 || isChecked() == z) {
            super.setChecked(isChecked());
            return;
        }
        this.t0 = false;
        super.setChecked(z);
        setTrackColor(z);
    }

    public final void setOn(boolean z) {
        if (isChecked() != z) {
            super.setChecked(z);
            setTrackColor(z);
        }
        this.t0 = true;
    }

    public final void setThumbColor(Integer num) {
        Drawable thumbDrawable = super.getThumbDrawable();
        thumbDrawable.getClass();
        if (num == null) {
            thumbDrawable.clearColorFilter();
        } else {
            thumbDrawable.setColorFilter(new PorterDuffColorFilter(num.intValue(), PorterDuff.Mode.MULTIPLY));
        }
        if (num == null || !(getBackground() instanceof RippleDrawable)) {
            return;
        }
        ColorStateList colorStateList = new ColorStateList(new int[][]{new int[]{R.attr.state_pressed}}, new int[]{num.intValue()});
        Drawable background = getBackground();
        background.getClass();
        ((RippleDrawable) background).setColor(colorStateList);
    }

    public final void setTrackColor(Integer num) {
        Drawable trackDrawable = super.getTrackDrawable();
        trackDrawable.getClass();
        if (num == null) {
            trackDrawable.clearColorFilter();
        } else {
            trackDrawable.setColorFilter(new PorterDuffColorFilter(num.intValue(), PorterDuff.Mode.MULTIPLY));
        }
    }

    public final void setTrackColorForFalse(Integer num) {
        if (t73.d(num, this.u0)) {
            return;
        }
        this.u0 = num;
        if (isChecked()) {
            return;
        }
        setTrackColor(this.u0);
    }

    public final void setTrackColorForTrue(Integer num) {
        if (t73.d(num, this.v0)) {
            return;
        }
        this.v0 = num;
        if (isChecked()) {
            setTrackColor(this.v0);
        }
    }

    private final void setTrackColor(boolean z) {
        Integer num = this.v0;
        if (num == null && this.u0 == null) {
            return;
        }
        if (!z) {
            num = this.u0;
        }
        setTrackColor(num);
    }
}
