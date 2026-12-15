package defpackage;

import android.view.MotionEvent;
import android.view.View;
import com.swmansion.reanimated.pseudoSelectors.TouchHoverCoordinator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class ad7 implements View.OnHoverListener {
    public final /* synthetic */ TouchHoverCoordinator x;
    public final /* synthetic */ View y;

    public /* synthetic */ ad7(TouchHoverCoordinator touchHoverCoordinator, View view) {
        this.x = touchHoverCoordinator;
        this.y = view;
    }

    @Override // android.view.View.OnHoverListener
    public final boolean onHover(View view, MotionEvent motionEvent) {
        return TouchHoverCoordinator.c(this.x, this.y, view, motionEvent);
    }
}
