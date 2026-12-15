package defpackage;

import android.content.Context;
import android.view.accessibility.CaptioningManager;
import androidx.media3.ui.PlayerView;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class z27 extends CaptioningManager.CaptioningChangeListener {
    public final /* synthetic */ PlayerView a;
    public final /* synthetic */ Context b;

    public z27(PlayerView playerView, Context context) {
        this.a = playerView;
        this.b = context;
    }

    @Override // android.view.accessibility.CaptioningManager.CaptioningChangeListener
    public final void onEnabledChanged(boolean z) {
        q40.i(this.a, this.b);
    }

    @Override // android.view.accessibility.CaptioningManager.CaptioningChangeListener
    public final void onFontScaleChanged(float f) {
        q40.i(this.a, this.b);
    }

    @Override // android.view.accessibility.CaptioningManager.CaptioningChangeListener
    public final void onUserStyleChanged(CaptioningManager.CaptionStyle captionStyle) {
        captionStyle.getClass();
        q40.i(this.a, this.b);
    }
}
