package expo.modules.imagemanipulator;

import android.graphics.Bitmap;
import defpackage.p76;
import expo.modules.kotlin.sharedobjects.SharedRef;
import expo.modules.notifications.service.NotificationsService;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lexpo/modules/imagemanipulator/ImageRef;", "Lexpo/modules/kotlin/sharedobjects/SharedRef;", "Landroid/graphics/Bitmap;", "expo-image-manipulator_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
public final class ImageRef extends SharedRef<Bitmap> {
    public final String B;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageRef(Bitmap bitmap, p76 p76Var) {
        super(bitmap, p76Var);
        bitmap.getClass();
        p76Var.getClass();
        this.B = "image";
    }

    /* JADX INFO: renamed from: D0, reason: from getter */
    public final String getB() {
        return this.B;
    }

    public final int q0() {
        return ((Bitmap) ((SharedRef) this).z).getAllocationByteCount();
    }
}
