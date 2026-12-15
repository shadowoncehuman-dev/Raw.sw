package expo.modules.image.svg;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.a;
import expo.modules.notifications.service.NotificationsService;
import java.io.InputStream;
import java.nio.ByteBuffer;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lexpo/modules/image/svg/SVGModule;", "Lun2;", "expo-image_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
public final class SVGModule extends un2 {
    public final void O(Context context, a aVar, e06 e06Var) {
        e06Var.d("legacy_append", InputStream.class, ja6.class, new d80(2));
        e06Var.d("legacy_append", ByteBuffer.class, ja6.class, new m10(1));
        e06Var.k(ja6.class, Drawable.class, new dk4(5));
    }
}
