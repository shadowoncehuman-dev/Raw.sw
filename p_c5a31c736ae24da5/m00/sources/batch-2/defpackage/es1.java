package defpackage;

import android.widget.EditText;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class es1 {
    public final /* synthetic */ fs1 a;

    public es1(fs1 fs1Var) {
        this.a = fs1Var;
    }

    public final void a(TextInputLayout textInputLayout) {
        fs1 fs1Var = this.a;
        lg0 lg0Var = fs1Var.S;
        if (fs1Var.P == textInputLayout.getEditText()) {
            return;
        }
        EditText editText = fs1Var.P;
        if (editText != null) {
            editText.removeTextChangedListener(lg0Var);
            if (fs1Var.P.getOnFocusChangeListener() == fs1Var.a().e()) {
                fs1Var.P.setOnFocusChangeListener(null);
            }
        }
        EditText editText2 = textInputLayout.getEditText();
        fs1Var.P = editText2;
        if (editText2 != null) {
            editText2.addTextChangedListener(lg0Var);
        }
        fs1Var.a().l(fs1Var.P);
        fs1Var.j(fs1Var.a());
    }
}
