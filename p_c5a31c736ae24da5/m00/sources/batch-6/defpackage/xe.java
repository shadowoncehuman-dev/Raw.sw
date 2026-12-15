package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.CheckedTextView;
import com.testranker.android.R;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class xe extends CheckedTextView {
    public wf A;
    public final ye x;
    public final k8 y;
    public final xg z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xe(Context context, AttributeSet attributeSet) {
        int resourceId;
        int resourceId2;
        super(context, attributeSet, R.attr.checkedTextViewStyle);
        sb7.a(context);
        y97.a(this, getContext());
        xg xgVar = new xg(this);
        this.z = xgVar;
        xgVar.f(attributeSet, R.attr.checkedTextViewStyle);
        xgVar.b();
        k8 k8Var = new k8(this);
        this.y = k8Var;
        k8Var.m(attributeSet, R.attr.checkedTextViewStyle);
        this.x = new ye(this, 0);
        Context context2 = getContext();
        int[] iArr = fi5.l;
        zu4 zu4VarK = zu4.k(R.attr.checkedTextViewStyle, 0, context2, attributeSet, iArr);
        TypedArray typedArray = (TypedArray) zu4VarK.z;
        nw7.o(this, getContext(), iArr, attributeSet, (TypedArray) zu4VarK.z, R.attr.checkedTextViewStyle, 0);
        try {
            if (typedArray.hasValue(1) && (resourceId2 = typedArray.getResourceId(1, 0)) != 0) {
                try {
                    setCheckMarkDrawable(l70.o(getContext(), resourceId2));
                } catch (Resources.NotFoundException unused) {
                    if (typedArray.hasValue(0)) {
                        setCheckMarkDrawable(l70.o(getContext(), resourceId));
                    }
                }
            } else if (typedArray.hasValue(0) && (resourceId = typedArray.getResourceId(0, 0)) != 0) {
                setCheckMarkDrawable(l70.o(getContext(), resourceId));
            }
            if (typedArray.hasValue(2)) {
                setCheckMarkTintList(zu4VarK.d(2));
            }
            if (typedArray.hasValue(3)) {
                setCheckMarkTintMode(zl1.c(typedArray.getInt(3, -1), null));
            }
            zu4VarK.l();
            getEmojiTextViewHelper().b(attributeSet, R.attr.checkedTextViewStyle);
        } catch (Throwable th) {
            zu4VarK.l();
            throw th;
        }
    }

    private wf getEmojiTextViewHelper() {
        if (this.A == null) {
            this.A = new wf(this);
        }
        return this.A;
    }

    @Override // android.widget.CheckedTextView, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        xg xgVar = this.z;
        if (xgVar != null) {
            xgVar.b();
        }
        k8 k8Var = this.y;
        if (k8Var != null) {
            k8Var.b();
        }
        ye yeVar = this.x;
        if (yeVar != null) {
            yeVar.b();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return zj4.I(super.getCustomSelectionActionModeCallback());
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

    public ColorStateList getSupportCheckMarkTintList() {
        ye yeVar = this.x;
        if (yeVar != null) {
            return (ColorStateList) yeVar.b;
        }
        return null;
    }

    public PorterDuff.Mode getSupportCheckMarkTintMode() {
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

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        q40.y(editorInfo, inputConnectionOnCreateInputConnection, this);
        return inputConnectionOnCreateInputConnection;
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

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(Drawable drawable) {
        super.setCheckMarkDrawable(drawable);
        ye yeVar = this.x;
        if (yeVar != null) {
            if (yeVar.f) {
                yeVar.f = false;
            } else {
                yeVar.f = true;
                yeVar.b();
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

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(zj4.J(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().d(z);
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

    public void setSupportCheckMarkTintList(ColorStateList colorStateList) {
        ye yeVar = this.x;
        if (yeVar != null) {
            yeVar.b = colorStateList;
            yeVar.d = true;
            yeVar.b();
        }
    }

    public void setSupportCheckMarkTintMode(PorterDuff.Mode mode) {
        ye yeVar = this.x;
        if (yeVar != null) {
            yeVar.c = mode;
            yeVar.e = true;
            yeVar.b();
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

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        xg xgVar = this.z;
        if (xgVar != null) {
            xgVar.g(context, i);
        }
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(int i) {
        setCheckMarkDrawable(l70.o(getContext(), i));
    }
}
