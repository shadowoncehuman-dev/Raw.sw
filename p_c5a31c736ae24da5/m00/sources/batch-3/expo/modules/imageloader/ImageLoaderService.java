package expo.modules.imageloader;

import android.content.Context;
import android.graphics.Bitmap;
import com.bumptech.glide.a;
import defpackage.ge0;
import defpackage.gl0;
import expo.modules.interfaces.imageloader.ImageLoaderInterface;
import expo.modules.notifications.service.NotificationsService;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@dk6(clazz = ImageLoaderInterface.class)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lexpo/modules/imageloader/ImageLoaderService;", "Lexpo/modules/interfaces/imageloader/ImageLoaderInterface;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "expo-image-loader_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
public final class ImageLoaderService implements ImageLoaderInterface {
    public final Context a;

    public ImageLoaderService(Context context) {
        context.getClass();
        this.a = context;
    }

    public static String d(String str) {
        return u17.h0(str, "asset:///", false) ? pa3.h(gl0.J0(m17.D0(str, new String[]{"/"}, 6)), "file:///android_asset/") : str;
    }

    @Override // expo.modules.interfaces.imageloader.ImageLoaderInterface
    public final void a(String str, Integer num, Integer num2, d74 d74Var) {
        String strD = d(str);
        n26 n26Var = (n26) ((n26) a.c(this.a).d(Bitmap.class).u(z26.H).d(qi1.b)).o(true);
        n26Var.getClass();
        jl1 jl1Var = kl1.a;
        qy qyVarP = n26Var.p(new ge0());
        qyVarP.L = true;
        ((n26) qyVarP).z(strD).x(new q03(num != null ? num.intValue() : Integer.MIN_VALUE, num2 != null ? num2.intValue() : Integer.MIN_VALUE, d74Var), null, q58.a);
    }

    @Override // expo.modules.interfaces.imageloader.ImageLoaderInterface
    public final void b(String str, i03 i03Var) {
        ((n26) ((n26) a.c(this.a).d(Bitmap.class).u(z26.H).d(qi1.b)).o(true)).z(d(str)).x(new q03(Integer.MIN_VALUE, Integer.MIN_VALUE, i03Var), null, q58.a);
    }

    @Override // expo.modules.interfaces.imageloader.ImageLoaderInterface
    public final aq6 c(String str) {
        aq6 aq6Var = new aq6();
        b(str, new rr5(19, aq6Var));
        return aq6Var;
    }
}
