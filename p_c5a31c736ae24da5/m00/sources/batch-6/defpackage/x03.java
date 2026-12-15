package defpackage;

import android.graphics.Bitmap;
import android.net.Uri;
import expo.modules.imagemanipulator.ImageFormat;
import expo.modules.imagemanipulator.ImageRef;
import expo.modules.imagemanipulator.ManipulateOptions;
import expo.modules.kotlin.sharedobjects.SharedRef;
import java.io.File;
import java.util.UUID;
import kotlin.Pair;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class x03 extends i47 implements dk2 {
    public String A;
    public Bitmap B;
    public yx5 C;
    public int x;
    public /* synthetic */ Object[] y;
    public final /* synthetic */ y03 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x03(rt0 rt0Var, y03 y03Var) {
        super(3, rt0Var);
        this.z = y03Var;
    }

    public final Object g(Object obj, Object obj2, Object obj3) {
        x03 x03Var = new x03((rt0) obj3, this.z);
        x03Var.y = (Object[]) obj2;
        return x03Var.invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) throws s23 {
        String str;
        Bitmap bitmap;
        yx5 yx5Var;
        Object[] objArr = this.y;
        int i = this.x;
        if (i == 0) {
            tn2.C(obj);
            Object obj2 = objArr[0];
            ManipulateOptions manipulateOptions = (ManipulateOptions) objArr[1];
            ImageRef imageRef = (ImageRef) obj2;
            if (manipulateOptions == null) {
                manipulateOptions = new ManipulateOptions();
            }
            ManipulateOptions manipulateOptions2 = manipulateOptions;
            y03 y03Var = this.z;
            File fileC = y03Var.getAppContext().c();
            ImageFormat format = manipulateOptions2.getFormat();
            format.getClass();
            File file = new File(fileC, "ImageManipulator");
            if (!file.isDirectory() && !file.mkdirs()) {
                String path = file.getPath();
                path.getClass();
                throw new s23("Writing image data to the file has failed: ".concat(path), null);
            }
            String str2 = file + File.separator + UUID.randomUUID() + format.getFileExtension();
            int compress = (int) (manipulateOptions2.getCompress() * 100.0d);
            Bitmap bitmap2 = (Bitmap) ((SharedRef) imageRef).z;
            yx5 yx5Var2 = new yx5();
            mc1 mc1VarB = qj8.b(y03Var.getAppContext().f, new t62(str2, manipulateOptions2, bitmap2, compress, yx5Var2, null));
            this.y = null;
            this.A = str2;
            this.B = bitmap2;
            this.C = yx5Var2;
            this.x = 1;
            Object objM = mc1VarB.m(this);
            ov0 ov0Var = ov0.x;
            if (objM == ov0Var) {
                return ov0Var;
            }
            str = str2;
            bitmap = bitmap2;
            yx5Var = yx5Var2;
        } else {
            if (i != 1) {
                a66.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yx5Var = this.C;
            bitmap = this.B;
            str = this.A;
            tn2.C(obj);
        }
        return x14.U(new Pair[]{new Pair("uri", Uri.fromFile(new File(str)).toString()), new Pair("width", new Integer(bitmap.getWidth())), new Pair("height", new Integer(bitmap.getHeight())), new Pair("base64", yx5Var.x)});
    }
}
