package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import expo.modules.imagemanipulator.ImageLoadOptions;
import expo.modules.imagemanipulator.ImageManipulatorContext;
import expo.modules.kotlin.sharedobjects.SharedRef;
import expo.modules.kotlin.types.EitherOfThree;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class v03 implements Function1 {
    public final /* synthetic */ int x;
    public final /* synthetic */ y03 y;

    public /* synthetic */ v03(y03 y03Var, int i) {
        this.x = i;
        this.y = y03Var;
    }

    public final Object invoke(Object obj) throws sv1 {
        Bitmap bitmap;
        int i = this.x;
        y03 y03Var = this.y;
        switch (i) {
            case 0:
                Object[] objArr = (Object[]) obj;
                objArr.getClass();
                Object obj2 = objArr[0];
                ImageLoadOptions imageLoadOptions = (ImageLoadOptions) objArr[1];
                EitherOfThree eitherOfThree = (EitherOfThree) obj2;
                jz5 jz5Var = iz5.a;
                jz5Var.b(Uri.class);
                eitherOfThree.getClass();
                if (eitherOfThree.b(0)) {
                    jz5Var.b(Uri.class);
                    return new ImageManipulatorContext(y03Var.getRuntime(), new t58(y03Var.getAppContext().f, new t03(y03Var, imageLoadOptions, (Uri) eitherOfThree.a(0), null)));
                }
                jz5Var.b(SharedRef.class);
                if (eitherOfThree.b(1)) {
                    jz5Var.b(SharedRef.class);
                    return new ImageManipulatorContext(y03Var.getRuntime(), new t58(y03Var.getAppContext().f, new u03((Bitmap) ((SharedRef) eitherOfThree.a(1)).z, imageLoadOptions, null)));
                }
                jz5Var.b(SharedRef.class);
                Drawable drawable = (Drawable) ((SharedRef) eitherOfThree.a(2)).z;
                BitmapDrawable bitmapDrawable = drawable instanceof BitmapDrawable ? (BitmapDrawable) drawable : null;
                if (bitmapDrawable == null || (bitmap = bitmapDrawable.getBitmap()) == null) {
                    throw new sv1("The drawable cannot be converted to a bitmap", null);
                }
                return new ImageManipulatorContext(y03Var.getRuntime(), new t58(y03Var.getAppContext().f, new u03(bitmap, imageLoadOptions, null)));
            default:
                Object[] objArr2 = (Object[]) obj;
                objArr2.getClass();
                return new ImageManipulatorContext(y03Var.getRuntime(), new t58(y03Var.getAppContext().f, new t03(y03Var, null, (Uri) objArr2[0], null)));
        }
    }
}
