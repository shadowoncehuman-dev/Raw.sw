package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class dh6 implements TextWatcher {
    public final /* synthetic */ gz0 x;

    public dh6(gz0 gz0Var) {
        this.x = gz0Var;
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        gz0 gz0Var = this.x;
        Editable text = ((oh6) gz0Var).M.getText();
        ((oh6) gz0Var).y0 = text;
        boolean zIsEmpty = TextUtils.isEmpty(text);
        gz0Var.w(!zIsEmpty);
        int i4 = 8;
        if (((oh6) gz0Var).w0 && !((oh6) gz0Var).p0 && zIsEmpty) {
            ((oh6) gz0Var).R.setVisibility(8);
            i4 = 0;
        }
        ((oh6) gz0Var).T.setVisibility(i4);
        gz0Var.s();
        gz0Var.v();
        if (((oh6) gz0Var).k0 != null && !TextUtils.equals(charSequence, ((oh6) gz0Var).x0)) {
            kh6 kh6Var = ((oh6) gz0Var).k0;
            String string = charSequence.toString();
            ch6 ch6Var = (ch6) ((ax5) kh6Var).x;
            ch6Var.q(new zt5(ch6Var.J, ch6Var.getId(), string, 3));
        }
        ((oh6) gz0Var).x0 = charSequence.toString();
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
