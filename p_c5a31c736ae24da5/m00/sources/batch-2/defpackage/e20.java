package defpackage;

import android.graphics.RenderNode;
import android.graphics.drawable.ColorStateListDrawable;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract /* synthetic */ class e20 {
    public static /* synthetic */ RenderNode h() {
        return new RenderNode("BlurViewHost node");
    }

    public static /* bridge */ /* synthetic */ ColorStateListDrawable i(Drawable drawable) {
        return (ColorStateListDrawable) drawable;
    }

    public static /* bridge */ /* synthetic */ boolean p(Drawable drawable) {
        return drawable instanceof ColorStateListDrawable;
    }
}
