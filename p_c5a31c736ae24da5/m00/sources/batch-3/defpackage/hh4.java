package defpackage;

import android.graphics.BlendMode;
import android.graphics.RenderNode;
import android.graphics.fonts.Font;
import android.view.SurfaceControl;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract /* synthetic */ class hh4 {
    public static /* synthetic */ RenderNode A() {
        return new RenderNode("BlurView node");
    }

    public static /* bridge */ /* synthetic */ BlendMode a(Object obj) {
        return (BlendMode) obj;
    }

    public static /* synthetic */ RenderNode c() {
        return new RenderNode("OffscreenLayer.main");
    }

    public static /* bridge */ /* synthetic */ Font e(Object obj) {
        return (Font) obj;
    }

    public static /* synthetic */ SurfaceControl.Transaction h() {
        return new SurfaceControl.Transaction();
    }

    public static /* bridge */ /* synthetic */ boolean t(Object obj) {
        return obj instanceof BlendMode;
    }

    public static /* synthetic */ RenderNode u() {
        return new RenderNode("OffscreenLayer.shadow");
    }
}
