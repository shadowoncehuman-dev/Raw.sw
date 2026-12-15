package defpackage;

import android.widget.PopupWindow;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class sb4 implements PopupWindow.OnDismissListener {
    public final /* synthetic */ tb4 x;

    public sb4(tb4 tb4Var) {
        this.x = tb4Var;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.x.c();
    }
}
