package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import expo.modules.notifications.R;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class fg extends be1 {
    public final eg B;
    public Drawable C;
    public ColorStateList D;
    public PorterDuff.Mode E;
    public boolean F;
    public boolean G;

    public fg(eg egVar) {
        super(egVar);
        this.D = null;
        this.E = null;
        this.F = false;
        this.G = false;
        this.B = egVar;
    }

    public final void s(AttributeSet attributeSet, int i) {
        super.s(attributeSet, R.attr.seekBarStyle);
        eg egVar = this.B;
        Context context = egVar.getContext();
        int[] iArr = fi5.g;
        zu4 zu4VarK = zu4.k(R.attr.seekBarStyle, 0, context, attributeSet, iArr);
        TypedArray typedArray = (TypedArray) zu4VarK.z;
        nw7.o(egVar, egVar.getContext(), iArr, attributeSet, (TypedArray) zu4VarK.z, R.attr.seekBarStyle, 0);
        Drawable drawableH = zu4VarK.h(0);
        if (drawableH != null) {
            egVar.setThumb(drawableH);
        }
        Drawable drawableE = zu4VarK.e(1);
        Drawable drawable = this.C;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        this.C = drawableE;
        if (drawableE != null) {
            drawableE.setCallback(egVar);
            drawableE.setLayoutDirection(egVar.getLayoutDirection());
            if (drawableE.isStateful()) {
                drawableE.setState(egVar.getDrawableState());
            }
            y();
        }
        egVar.invalidate();
        if (typedArray.hasValue(3)) {
            this.E = zl1.c(typedArray.getInt(3, -1), this.E);
            this.G = true;
        }
        if (typedArray.hasValue(2)) {
            this.D = zu4VarK.d(2);
            this.F = true;
        }
        zu4VarK.l();
        y();
    }

    public final void y() {
        Drawable drawable = this.C;
        if (drawable != null) {
            if (this.F || this.G) {
                Drawable drawableMutate = drawable.mutate();
                this.C = drawableMutate;
                if (this.F) {
                    drawableMutate.setTintList(this.D);
                }
                if (this.G) {
                    this.C.setTintMode(this.E);
                }
                if (this.C.isStateful()) {
                    this.C.setState(this.B.getDrawableState());
                }
            }
        }
    }

    public final void z(Canvas canvas) {
        if (this.C != null) {
            eg egVar = this.B;
            int max = egVar.getMax();
            if (max > 1) {
                int intrinsicWidth = this.C.getIntrinsicWidth();
                int intrinsicHeight = this.C.getIntrinsicHeight();
                int i = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                int i2 = intrinsicHeight >= 0 ? intrinsicHeight / 2 : 1;
                this.C.setBounds(-i, -i2, i, i2);
                float width = ((egVar.getWidth() - egVar.getPaddingLeft()) - egVar.getPaddingRight()) / max;
                int iSave = canvas.save();
                canvas.translate(egVar.getPaddingLeft(), egVar.getHeight() / 2);
                for (int i3 = 0; i3 <= max; i3++) {
                    this.C.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(iSave);
            }
        }
    }
}
