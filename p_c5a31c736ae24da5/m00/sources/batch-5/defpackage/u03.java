package defpackage;

import android.graphics.Bitmap;
import expo.modules.imagemanipulator.ImageLoadOptions;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class u03 extends i47 implements Function1 {
    public final /* synthetic */ Bitmap x;
    public final /* synthetic */ ImageLoadOptions y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u03(Bitmap bitmap, ImageLoadOptions imageLoadOptions, rt0 rt0Var) {
        super(1, rt0Var);
        this.x = bitmap;
        this.y = imageLoadOptions;
    }

    public final rt0 create(rt0 rt0Var) {
        return new u03(this.x, this.y, rt0Var);
    }

    public final Object invoke(Object obj) {
        return ((u03) create((rt0) obj)).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        tn2.C(obj);
        ImageLoadOptions imageLoadOptions = this.y;
        return xq7.u(this.x, imageLoadOptions != null ? imageLoadOptions.getMaxWidth() : null, imageLoadOptions != null ? imageLoadOptions.getMaxHeight() : null);
    }
}
