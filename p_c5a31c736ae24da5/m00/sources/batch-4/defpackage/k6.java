package defpackage;

import androidx.appcompat.widget.ActionBarOverlayLayout;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class k6 implements Runnable {
    public final /* synthetic */ int x;
    public final /* synthetic */ ActionBarOverlayLayout y;

    public /* synthetic */ k6(ActionBarOverlayLayout actionBarOverlayLayout, int i) {
        this.x = i;
        this.y = actionBarOverlayLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.x;
        ActionBarOverlayLayout actionBarOverlayLayout = this.y;
        switch (i) {
            case 0:
                actionBarOverlayLayout.b();
                actionBarOverlayLayout.T = actionBarOverlayLayout.A.animate().translationY(0.0f).setListener(actionBarOverlayLayout.U);
                break;
            default:
                actionBarOverlayLayout.b();
                actionBarOverlayLayout.T = actionBarOverlayLayout.A.animate().translationY(-actionBarOverlayLayout.A.getHeight()).setListener(actionBarOverlayLayout.U);
                break;
        }
    }
}
