package defpackage;

import com.swmansion.reanimated.pseudoSelectors.TouchHoverCoordinator;
import java.lang.ref.WeakReference;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class zc7 implements Function1 {
    public final /* synthetic */ int x;
    public final /* synthetic */ TouchHoverCoordinator y;

    public /* synthetic */ zc7(TouchHoverCoordinator touchHoverCoordinator, int i) {
        this.x = i;
        this.y = touchHoverCoordinator;
    }

    public final Object invoke(Object obj) {
        boolean zB;
        int i = this.x;
        TouchHoverCoordinator touchHoverCoordinator = this.y;
        WeakReference weakReference = (WeakReference) obj;
        switch (i) {
            case 0:
                zB = TouchHoverCoordinator.b(touchHoverCoordinator, weakReference);
                break;
            default:
                zB = TouchHoverCoordinator.d(touchHoverCoordinator, weakReference);
                break;
        }
        return Boolean.valueOf(zB);
    }
}
