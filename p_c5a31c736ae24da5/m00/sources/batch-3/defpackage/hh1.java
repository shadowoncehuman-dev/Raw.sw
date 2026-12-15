package defpackage;

import android.app.Dialog;
import android.content.DialogInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class hh1 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ jh1 x;

    public hh1(jh1 jh1Var) {
        this.x = jh1Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        jh1 jh1Var = this.x;
        Dialog dialog = jh1Var.E0;
        if (dialog != null) {
            jh1Var.onDismiss(dialog);
        }
    }
}
