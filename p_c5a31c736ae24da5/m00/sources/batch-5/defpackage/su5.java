package defpackage;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class su5 implements View.OnLayoutChangeListener {
    public uu5 x;

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        uu5 uu5Var;
        view.getClass();
        uu5 uu5Var2 = this.x;
        if (uu5Var2 == null || !uu5Var2.getRemoveClippedSubviews() || (uu5Var = this.x) == null) {
            return;
        }
        uu5.access$updateSubviewClipStatus(uu5Var, view);
    }
}
