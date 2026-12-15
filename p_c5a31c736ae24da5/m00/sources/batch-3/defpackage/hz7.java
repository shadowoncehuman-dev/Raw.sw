package defpackage;

import android.view.View;
import com.facebook.react.uimanager.BaseViewManager;
import com.facebook.react.views.virtual.view.ReactVirtualViewManager;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class hz7 extends ko8 {
    public final void o0(View view, String str, Object obj) {
        BaseViewManager baseViewManager = (BaseViewManager) ((ko8) this).y;
        str.getClass();
        switch (str) {
            case "renderState":
                ((ReactVirtualViewManager) baseViewManager).setRenderState(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case "initialHidden":
                ((ReactVirtualViewManager) baseViewManager).setInitialHidden(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "removeClippedSubviews":
                ((ReactVirtualViewManager) baseViewManager).setRemoveClippedSubviews(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            default:
                super.o0(view, str, obj);
                break;
        }
    }
}
