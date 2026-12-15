package defpackage;

import android.graphics.Bitmap;
import android.net.Uri;
import expo.modules.imagemanipulator.ImageLoadOptions;
import expo.modules.interfaces.imageloader.ImageLoaderInterface;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class t03 extends i47 implements Function1 {
    public int A;
    public final /* synthetic */ y03 B;
    public final /* synthetic */ ImageLoadOptions C;
    public final /* synthetic */ Uri D;
    public ImageLoaderInterface x;
    public Integer y;
    public Integer z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t03(y03 y03Var, ImageLoadOptions imageLoadOptions, Uri uri, rt0 rt0Var) {
        super(1, rt0Var);
        this.B = y03Var;
        this.C = imageLoadOptions;
        this.D = uri;
    }

    public final rt0 create(rt0 rt0Var) {
        return new t03(this.B, this.C, this.D, rt0Var);
    }

    public final Object invoke(Object obj) {
        return ((t03) create((rt0) obj)).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) throws p03 {
        Integer num;
        Integer num2;
        int i = this.A;
        if (i == 0) {
            tn2.C(obj);
            Object obj2 = ((LinkedHashMap) this.B.getAppContext().j.z).get(ImageLoaderInterface.class);
            if (!(obj2 instanceof ImageLoaderInterface)) {
                obj2 = null;
            }
            ImageLoaderInterface imageLoaderInterface = (ImageLoaderInterface) obj2;
            if (imageLoaderInterface == null) {
                throw new p03("ImageLoader module not found, make sure 'expo-image-loader' is linked correctly", null);
            }
            ImageLoadOptions imageLoadOptions = this.C;
            Integer maxWidth = imageLoadOptions != null ? imageLoadOptions.getMaxWidth() : null;
            Integer maxHeight = imageLoadOptions != null ? imageLoadOptions.getMaxHeight() : null;
            this.x = imageLoaderInterface;
            this.y = maxWidth;
            this.z = maxHeight;
            this.A = 1;
            xc0 xc0Var = new xc0(1, ej2.u(this));
            xc0Var.u();
            Uri uri = this.D;
            d74 d74Var = new d74(xc0Var, uri, 17, false);
            if (maxWidth == null && maxHeight == null) {
                String string = uri.toString();
                string.getClass();
                imageLoaderInterface.b(string, d74Var);
            } else {
                String string2 = uri.toString();
                string2.getClass();
                imageLoaderInterface.a(string2, maxWidth, maxHeight, d74Var);
            }
            obj = xc0Var.s();
            ov0 ov0Var = ov0.x;
            if (obj == ov0Var) {
                return ov0Var;
            }
            num = maxHeight;
            num2 = maxWidth;
        } else {
            if (i != 1) {
                a66.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            num = this.z;
            num2 = this.y;
            tn2.C(obj);
        }
        return xq7.u((Bitmap) obj, num2, num);
    }
}
