package defpackage;

import android.widget.AbsListView;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class at3 implements AbsListView.OnScrollListener {
    public final /* synthetic */ ct3 a;

    public at3(ct3 ct3Var) {
        this.a = ct3Var;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScrollStateChanged(AbsListView absListView, int i) {
        ct3 ct3Var = this.a;
        zs3 zs3Var = ct3Var.O;
        ag agVar = ct3Var.W;
        if (i != 1 || agVar.getInputMethodMode() == 2 || agVar.getContentView() == null) {
            return;
        }
        ct3Var.S.removeCallbacks(zs3Var);
        zs3Var.run();
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScroll(AbsListView absListView, int i, int i2, int i3) {
    }
}
