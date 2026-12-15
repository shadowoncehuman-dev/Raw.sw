package defpackage;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.util.Log;
import android.view.ActionMode;
import android.view.DragEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.view.textclassifier.TextClassifier;
import android.widget.EditText;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class vf extends EditText implements fx4 {
    public final x97 A;
    public final ba5 B;
    public uf C;
    public final k8 x;
    public final xg y;
    public final s58 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vf(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        sb7.a(context);
        y97.a(this, getContext());
        k8 k8Var = new k8(this);
        this.x = k8Var;
        k8Var.m(attributeSet, i);
        xg xgVar = new xg(this);
        this.y = xgVar;
        xgVar.f(attributeSet, i);
        xgVar.b();
        s58 s58Var = new s58(4, false);
        s58Var.y = this;
        this.z = s58Var;
        this.A = new x97();
        ba5 ba5Var = new ba5(this);
        this.B = ba5Var;
        ba5Var.N0(attributeSet, i);
        KeyListener keyListener = getKeyListener();
        if (keyListener instanceof NumberKeyListener) {
            return;
        }
        boolean zIsFocusable = super.isFocusable();
        boolean zIsClickable = super.isClickable();
        boolean zIsLongClickable = super.isLongClickable();
        int inputType = super.getInputType();
        KeyListener keyListenerF0 = ba5Var.F0(keyListener);
        if (keyListenerF0 == keyListener) {
            return;
        }
        super.setKeyListener(keyListenerF0);
        super.setRawInputType(inputType);
        super.setFocusable(zIsFocusable);
        super.setClickable(zIsClickable);
        super.setLongClickable(zIsLongClickable);
    }

    private uf getSuperCaller() {
        if (this.C == null) {
            this.C = new uf(this);
        }
        return this.C;
    }

    public final ts0 a(ts0 ts0Var) {
        this.A.getClass();
        return x97.a(this, ts0Var);
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        k8 k8Var = this.x;
        if (k8Var != null) {
            k8Var.b();
        }
        xg xgVar = this.y;
        if (xgVar != null) {
            xgVar.b();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return zj4.I(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        k8 k8Var = this.x;
        if (k8Var != null) {
            return k8Var.j();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        k8 k8Var = this.x;
        if (k8Var != null) {
            return k8Var.k();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.y.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.y.e();
    }

    @Override // android.widget.EditText, android.widget.TextView
    public Editable getText() {
        return Build.VERSION.SDK_INT >= 28 ? super.getText() : super.getEditableText();
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        s58 s58Var;
        if (Build.VERSION.SDK_INT >= 28 || (s58Var = this.z) == null) {
            return super.getTextClassifier();
        }
        TextClassifier textClassifier = (TextClassifier) s58Var.z;
        return textClassifier == null ? rg.a((TextView) s58Var.y) : textClassifier;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0058 */
    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        int i;
        String[] strArrI;
        String[] stringArray;
        InputConnection e53Var;
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.y.getClass();
        xg.h(editorInfo, inputConnectionOnCreateInputConnection, this);
        q40.y(editorInfo, inputConnectionOnCreateInputConnection, this);
        if (inputConnectionOnCreateInputConnection != null && (i = Build.VERSION.SDK_INT) <= 30 && (strArrI = nw7.i(this)) != null) {
            if (i >= 25) {
                mp1.a(editorInfo, strArrI);
            } else {
                if (editorInfo.extras == null) {
                    editorInfo.extras = new Bundle();
                }
                editorInfo.extras.putStringArray("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES", strArrI);
                editorInfo.extras.putStringArray("android.support.v13.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES", strArrI);
            }
            js jsVar = new js(24, this);
            if (i >= 25) {
                e53Var = new d53(inputConnectionOnCreateInputConnection, jsVar);
            } else {
                String[] strArr = yh7.a;
                if (i >= 25) {
                    stringArray = mp1.b(editorInfo);
                    if (stringArray != null) {
                        strArr = stringArray;
                    }
                } else {
                    Bundle bundle = editorInfo.extras;
                    if (bundle != null) {
                        stringArray = bundle.getStringArray("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES");
                        if (stringArray == null) {
                            stringArray = editorInfo.extras.getStringArray("android.support.v13.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES");
                        }
                        if (stringArray != null) {
                            strArr = stringArray;
                        }
                    }
                }
                if (strArr.length != 0) {
                    e53Var = new e53(inputConnectionOnCreateInputConnection, jsVar);
                }
            }
            inputConnectionOnCreateInputConnection = e53Var;
        }
        return this.B.Q0(inputConnectionOnCreateInputConnection, editorInfo);
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = Build.VERSION.SDK_INT;
        if (i < 30 || i >= 33) {
            return;
        }
        ((InputMethodManager) getContext().getSystemService("input_method")).isActive(this);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onDragEvent(DragEvent dragEvent) {
        Activity activity;
        boolean zA = false;
        if (Build.VERSION.SDK_INT < 31 && dragEvent.getLocalState() == null && nw7.i(this) != null) {
            Context context = getContext();
            while (true) {
                if (!(context instanceof ContextWrapper)) {
                    activity = null;
                    break;
                }
                if (context instanceof Activity) {
                    activity = (Activity) context;
                    break;
                }
                context = ((ContextWrapper) context).getBaseContext();
            }
            if (activity == null) {
                Log.i("ReceiveContent", "Can't handle drop: no activity: view=" + this);
            } else if (dragEvent.getAction() != 1 && dragEvent.getAction() == 3) {
                zA = dg.a(dragEvent, this, activity);
            }
        }
        if (zA) {
            return true;
        }
        return super.onDragEvent(dragEvent);
    }

    @Override // android.widget.EditText, android.widget.TextView
    public boolean onTextContextMenuItem(int i) {
        qs0 pm4Var;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 31 || nw7.i(this) == null || !(i == 16908322 || i == 16908337)) {
            return super.onTextContextMenuItem(i);
        }
        ClipboardManager clipboardManager = (ClipboardManager) getContext().getSystemService("clipboard");
        ClipData primaryClip = clipboardManager == null ? null : clipboardManager.getPrimaryClip();
        if (primaryClip != null && primaryClip.getItemCount() > 0) {
            if (i2 >= 31) {
                pm4Var = new pm4(primaryClip, 1);
            } else {
                rs0 rs0Var = new rs0();
                rs0Var.y = primaryClip;
                rs0Var.z = 1;
                pm4Var = rs0Var;
            }
            pm4Var.b(i == 16908322 ? 0 : 1);
            nw7.l(this, pm4Var.build());
        }
        return true;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        k8 k8Var = this.x;
        if (k8Var != null) {
            k8Var.o();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        k8 k8Var = this.x;
        if (k8Var != null) {
            k8Var.p(i);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        xg xgVar = this.y;
        if (xgVar != null) {
            xgVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        xg xgVar = this.y;
        if (xgVar != null) {
            xgVar.b();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(zj4.J(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z) {
        this.B.a1(z);
    }

    @Override // android.widget.TextView
    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.B.F0(keyListener));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        k8 k8Var = this.x;
        if (k8Var != null) {
            k8Var.w(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        k8 k8Var = this.x;
        if (k8Var != null) {
            k8Var.x(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        xg xgVar = this.y;
        xgVar.l(colorStateList);
        xgVar.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        xg xgVar = this.y;
        xgVar.m(mode);
        xgVar.b();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        xg xgVar = this.y;
        if (xgVar != null) {
            xgVar.g(context, i);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        s58 s58Var;
        if (Build.VERSION.SDK_INT >= 28 || (s58Var = this.z) == null) {
            super.setTextClassifier(textClassifier);
        } else {
            s58Var.z = textClassifier;
        }
    }
}
