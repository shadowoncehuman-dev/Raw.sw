package defpackage;

import android.view.ScrollFeedbackProvider;
import androidx.core.widget.NestedScrollView;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class fg6 implements gg6 {
    public final ScrollFeedbackProvider x;

    public fg6(NestedScrollView nestedScrollView) {
        this.x = ScrollFeedbackProvider.createProvider(nestedScrollView);
    }

    public final void onScrollLimit(int i, int i2, int i3, boolean z) {
        this.x.onScrollLimit(i, i2, i3, z);
    }

    public final void onScrollProgress(int i, int i2, int i3, int i4) {
        this.x.onScrollProgress(i, i2, i3, i4);
    }
}
