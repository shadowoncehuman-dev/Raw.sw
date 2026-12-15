package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.ViewGroup;
import com.google.android.material.timepicker.ChipTextInputComboView;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class lg0 implements TextWatcher {
    public final /* synthetic */ int x;
    public final /* synthetic */ ViewGroup y;

    public /* synthetic */ lg0(ViewGroup viewGroup, int i) {
        this.x = i;
        this.y = viewGroup;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        int i = this.x;
        ViewGroup viewGroup = this.y;
        switch (i) {
            case 0:
                ChipTextInputComboView chipTextInputComboView = (ChipTextInputComboView) viewGroup;
                if (!TextUtils.isEmpty(editable)) {
                    String strA = ChipTextInputComboView.a(chipTextInputComboView, editable);
                    if (TextUtils.isEmpty(strA)) {
                        strA = ChipTextInputComboView.a(chipTextInputComboView, "00");
                    }
                    chipTextInputComboView.A = strA;
                } else {
                    chipTextInputComboView.A = ChipTextInputComboView.a(chipTextInputComboView, "00");
                }
                break;
            default:
                ((fs1) viewGroup).a().a();
                break;
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        switch (this.x) {
            case 1:
                ((fs1) this.y).a().b();
                break;
        }
    }

    public final void a(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
