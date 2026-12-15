package defpackage;

import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.EditText;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class e97 extends f5 {
    public final TextInputLayout d;

    public e97(TextInputLayout textInputLayout) {
        this.d = textInputLayout;
    }

    @Override // defpackage.f5
    public final void d(v5 v5Var, View view) {
        CharSequence charSequence;
        CharSequence charSequence2;
        AccessibilityNodeInfo accessibilityNodeInfo = v5Var.a;
        this.a.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        TextInputLayout textInputLayout = this.d;
        EditText editText = textInputLayout.getEditText();
        CharSequence text = editText != null ? editText.getText() : null;
        CharSequence hint = textInputLayout.getHint();
        CharSequence helperText = textInputLayout.getHelperText();
        CharSequence error = textInputLayout.getError();
        CharSequence placeholderText = textInputLayout.getPlaceholderText();
        int counterMaxLength = textInputLayout.getCounterMaxLength();
        CharSequence counterOverflowDescription = textInputLayout.getCounterOverflowDescription();
        boolean zIsEmpty = TextUtils.isEmpty(text);
        boolean zIsEmpty2 = TextUtils.isEmpty(hint);
        boolean z = textInputLayout.S0;
        boolean zIsEmpty3 = TextUtils.isEmpty(error);
        boolean z2 = (zIsEmpty3 && TextUtils.isEmpty(counterOverflowDescription)) ? false : true;
        String string = !zIsEmpty2 ? hint.toString() : "";
        if (TextUtils.isEmpty(helperText)) {
            charSequence = error;
            charSequence2 = counterOverflowDescription;
        } else {
            q43 q43Var = textInputLayout.H;
            charSequence = error;
            charSequence2 = counterOverflowDescription;
            if (q43Var.o == 2 && q43Var.y != null && !TextUtils.isEmpty(q43Var.w)) {
                if (TextUtils.isEmpty(string)) {
                    string = helperText.toString();
                } else {
                    string = string + ", " + ((Object) helperText);
                }
            }
        }
        az6 az6Var = textInputLayout.y;
        bh bhVar = az6Var.y;
        if (bhVar.getVisibility() == 0) {
            accessibilityNodeInfo.setLabelFor(bhVar);
            accessibilityNodeInfo.setTraversalAfter(bhVar);
        } else {
            accessibilityNodeInfo.setTraversalAfter(az6Var.A);
        }
        if (!zIsEmpty) {
            v5Var.q(text);
        } else if (!TextUtils.isEmpty(string)) {
            v5Var.q(string);
            if (!z && placeholderText != null) {
                v5Var.q(string + ", " + ((Object) placeholderText));
            }
        } else if (placeholderText != null) {
            v5Var.q(placeholderText);
        }
        if (!TextUtils.isEmpty(string)) {
            int i = Build.VERSION.SDK_INT;
            if (i >= 26) {
                v5Var.n(string);
            } else {
                if (!zIsEmpty) {
                    string = ((Object) text) + ", " + string;
                }
                v5Var.q(string);
            }
            if (i >= 26) {
                a.t(accessibilityNodeInfo, zIsEmpty);
            } else {
                v5Var.h(4, zIsEmpty);
            }
        }
        if (text == null || text.length() != counterMaxLength) {
            counterMaxLength = -1;
        }
        accessibilityNodeInfo.setMaxTextLength(counterMaxLength);
        if (z2) {
            accessibilityNodeInfo.setError(!zIsEmpty3 ? charSequence : charSequence2);
        }
        textInputLayout.z.a().m(v5Var);
    }

    @Override // defpackage.f5
    public final void e(View view, AccessibilityEvent accessibilityEvent) {
        super.e(view, accessibilityEvent);
        this.d.z.a().n(accessibilityEvent);
    }
}
