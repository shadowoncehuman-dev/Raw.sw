package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.RadioButton;
import com.testranker.android.R;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class bg extends RadioButton implements vb7 {
    public wf A;
    public final ye x;
    public final k8 y;
    public final xg z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bg(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.radioButtonStyle);
        sb7.a(context);
        y97.a(this, getContext());
        ye yeVar = new ye(this, 1);
        this.x = yeVar;
        yeVar.g(attributeSet, R.attr.radioButtonStyle);
        k8 k8Var = new k8(this);
        this.y = k8Var;
        k8Var.m(attributeSet, R.attr.radioButtonStyle);
        xg xgVar = new xg(this);
        this.z = xgVar;
        xgVar.f(attributeSet, R.attr.radioButtonStyle);
        getEmojiTextViewHelper().b(attributeSet, R.attr.radioButtonStyle);
    }

    private wf getEmojiTextViewHelper() {
        if (this.A == null) {
            this.A = new wf(this);
        }
        return this.A;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        k8 k8Var = this.y;
        if (k8Var != null) {
            k8Var.b();
        }
        xg xgVar = this.z;
        if (xgVar != null) {
            xgVar.b();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        k8 k8Var = this.y;
        if (k8Var != null) {
            return k8Var.j();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        k8 k8Var = this.y;
        if (k8Var != null) {
            return k8Var.k();
        }
        return null;
    }

    @Override // defpackage.vb7
    public ColorStateList getSupportButtonTintList() {
        ye yeVar = this.x;
        if (yeVar != null) {
            return (ColorStateList) yeVar.b;
        }
        return null;
    }

    public PorterDuff.Mode getSupportButtonTintMode() {
        ye yeVar = this.x;
        if (yeVar != null) {
            return (PorterDuff.Mode) yeVar.c;
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.z.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.z.e();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        getEmojiTextViewHelper().c(z);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        k8 k8Var = this.y;
        if (k8Var != null) {
            k8Var.o();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        k8 k8Var = this.y;
        if (k8Var != null) {
            k8Var.p(i);
        }
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        super.setButtonDrawable(drawable);
        ye yeVar = this.x;
        if (yeVar != null) {
            if (yeVar.f) {
                yeVar.f = false;
            } else {
                yeVar.f = true;
                yeVar.a();
            }
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        xg xgVar = this.z;
        if (xgVar != null) {
            xgVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        xg xgVar = this.z;
        if (xgVar != null) {
            xgVar.b();
        }
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().d(z);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().a(inputFilterArr));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        k8 k8Var = this.y;
        if (k8Var != null) {
            k8Var.w(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        k8 k8Var = this.y;
        if (k8Var != null) {
            k8Var.x(mode);
        }
    }

    @Override // defpackage.vb7
    public void setSupportButtonTintList(ColorStateList colorStateList) {
        ye yeVar = this.x;
        if (yeVar != null) {
            yeVar.b = colorStateList;
            yeVar.d = true;
            yeVar.a();
        }
    }

    @Override // defpackage.vb7
    public void setSupportButtonTintMode(PorterDuff.Mode mode) {
        ye yeVar = this.x;
        if (yeVar != null) {
            yeVar.c = mode;
            yeVar.e = true;
            yeVar.a();
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        xg xgVar = this.z;
        xgVar.l(colorStateList);
        xgVar.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        xg xgVar = this.z;
        xgVar.m(mode);
        xgVar.b();
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(int i) {
        setButtonDrawable(l70.o(getContext(), i));
    }
}
