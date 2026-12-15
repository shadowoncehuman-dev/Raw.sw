package expo.modules.image;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import expo.modules.kotlin.sharedobjects.SharedRef;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lexpo/modules/image/Image;", "Lexpo/modules/kotlin/sharedobjects/SharedRef;", "Landroid/graphics/drawable/Drawable;", "expo-image_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Image extends SharedRef<Drawable> {
    public final String B;

    public Image(Drawable drawable) {
        super(drawable, null);
        this.B = "image";
    }

    @Override // expo.modules.kotlin.sharedobjects.SharedRef
    public final String D0() {
        return this.B;
    }

    @Override // expo.modules.kotlin.sharedobjects.SharedObject
    public final int q0() {
        Drawable drawable = (Drawable) this.z;
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap().getAllocationByteCount();
        }
        return drawable.getIntrinsicHeight() * drawable.getIntrinsicWidth();
    }
}
