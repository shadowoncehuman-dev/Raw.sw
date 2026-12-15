package defpackage;

import android.os.Bundle;
import android.text.Editable;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class eo5 extends om5 {
    public final /* synthetic */ fo5 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eo5(fo5 fo5Var, boolean z, int i) {
        super(i, fo5Var, z);
        this.x = fo5Var;
    }

    @Override // defpackage.om5, defpackage.f5
    public final boolean g(View view, int i, Bundle bundle) {
        view.getClass();
        if (i != 16) {
            return super.g(view, i, bundle);
        }
        fo5 fo5Var = this.x;
        Editable text = fo5Var.getText();
        if (text == null) {
            a66.m("Required value was null.");
            return false;
        }
        int length = text.length();
        if (length > 0) {
            fo5Var.setSelection(length);
        }
        return fo5Var.j();
    }
}
