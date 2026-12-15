package defpackage;

import android.view.View;
import androidx.media3.ui.PlayerView;
import expo.modules.video.FullscreenPlayerActivity;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class nj2 implements View.OnLayoutChangeListener {
    public final /* synthetic */ FullscreenPlayerActivity x;
    public final /* synthetic */ boolean y;

    public /* synthetic */ nj2(FullscreenPlayerActivity fullscreenPlayerActivity, boolean z) {
        this.x = fullscreenPlayerActivity;
        this.y = z;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        PlayerView playerView = this.x.A;
        if (playerView != null) {
            qs5.M(playerView, this.y);
        } else {
            t73.J("playerView");
            throw null;
        }
    }
}
