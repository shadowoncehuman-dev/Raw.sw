package defpackage;

import android.animation.ValueAnimator;
import android.widget.TextView;
import com.facebook.imageutils.JfifUtil;
import com.facebook.imageutils.TiffUtil;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a40 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a40(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                m34 m34Var = ((BottomSheetBehavior) obj).j;
                if (m34Var != null) {
                    k34 k34Var = m34Var.y;
                    if (k34Var.i != fFloatValue) {
                        k34Var.i = fFloatValue;
                        m34Var.C = true;
                        m34Var.D = true;
                        m34Var.invalidateSelf();
                    }
                }
                break;
            case 1:
                ((cl0) obj).setScrimAlpha(((Integer) valueAnimator.getAnimatedValue()).intValue());
                break;
            case 2:
                int iFloatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f);
                l22 l22Var = (l22) obj;
                l22Var.c.setAlpha(iFloatValue);
                l22Var.d.setAlpha(iFloatValue);
                l22Var.s.invalidate();
                break;
            case TiffUtil.TIFF_TYPE_SHORT /* 3 */:
                ((TextInputLayout) obj).T0.A(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                float fFloatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                TextView textView = (TextView) obj;
                textView.setScaleX(fFloatValue2);
                textView.setScaleY(fFloatValue2);
                break;
        }
    }
}
