package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.widget.ImageView;
import com.bumptech.glide.a;
import com.canhub.cropper.CropImageView;
import com.facebook.imageutils.JfifUtil;
import com.facebook.imageutils.TiffUtil;
import com.facebook.react.bridge.ReactApplicationContext;
import expo.modules.image.records.DecodeFormat;
import expo.modules.image.records.ImageLoadOptions;
import expo.modules.video.player.VideoPlayer;
import expo.modules.video.records.VideoSource;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class c10 extends i47 implements Function2 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ int x;
    public /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c10(rt0 rt0Var, xj4 xj4Var, Object obj, String str, int i) {
        super(2, rt0Var);
        this.x = i;
        this.y = xj4Var;
        this.z = obj;
        this.A = str;
    }

    public final rt0 create(Object obj, rt0 rt0Var) {
        int i = this.x;
        Object obj2 = this.A;
        Object obj3 = this.z;
        switch (i) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                c10 c10Var = new c10((d10) obj3, (b10) obj2, rt0Var, 0);
                c10Var.y = obj;
                return c10Var;
            case 1:
                c10 c10Var2 = new c10((p10) obj3, (o10) obj2, rt0Var, 1);
                c10Var2.y = obj;
                return c10Var2;
            case 2:
                return new c10((ReactApplicationContext) obj3, this.y, (n21) obj2, rt0Var);
            case TiffUtil.TIFF_TYPE_SHORT /* 3 */:
                c10 c10Var3 = new c10((da5) obj3, (Long) obj2, rt0Var, 3);
                c10Var3.y = obj;
                return c10Var3;
            case 4:
                return new c10(rt0Var, (xj4) this.y, (String) obj3, (String) obj2, 4);
            case 5:
                return new c10(rt0Var, (xj4) this.y, (uk4) obj3, (String) obj2, 5);
            case 6:
                return new c10((Bitmap) this.y, (z06) obj3, (ImageView) obj2, rt0Var, 6);
            default:
                return new c10((VideoPlayer) this.y, (VideoSource) obj3, (cd5) obj2, rt0Var, 7);
        }
    }

    public final Object invoke(Object obj, Object obj2) {
        switch (this.x) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                return ((c10) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            case 1:
                return ((c10) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            case 2:
                return ((c10) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            case TiffUtil.TIFF_TYPE_SHORT /* 3 */:
                return ((c10) create((ii4) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            case 4:
                return ((c10) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            case 5:
                return ((c10) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            case 6:
                return ((c10) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            default:
                return ((c10) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final Object invokeSuspend(Object obj) {
        CropImageView cropImageView;
        CropImageView cropImageView2;
        int i = this.x;
        Object obj2 = this.A;
        Object obj3 = this.z;
        switch (i) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                b10 b10Var = (b10) obj2;
                tn2.C(obj);
                if (!zj4.u((nv0) this.y) || (cropImageView = (CropImageView) ((d10) obj3).y.get()) == null) {
                    Bitmap bitmap = b10Var.a;
                    if (bitmap != null) {
                        bitmap.recycle();
                    }
                } else {
                    cropImageView.l0 = null;
                    cropImageView.i();
                    rx0 rx0Var = cropImageView.b0;
                    if (rx0Var != null) {
                        rx0Var.c(cropImageView, new ox0(cropImageView.c0, b10Var.b, b10Var.c, cropImageView.getCropPoints(), cropImageView.getCropRect(), cropImageView.getWholeImageRect(), cropImageView.getRotatedDegrees(), b10Var.d));
                    }
                }
                return Unit.INSTANCE;
            case 1:
                o10 o10Var = (o10) obj2;
                Uri uri = o10Var.a;
                tn2.C(obj);
                if (!zj4.u((nv0) this.y) || (cropImageView2 = (CropImageView) ((p10) obj3).B.get()) == null) {
                    Bitmap bitmap2 = o10Var.b;
                    if (bitmap2 != null) {
                        bitmap2.recycle();
                    }
                } else {
                    cropImageView2.k0 = null;
                    cropImageView2.i();
                    Exception exc = o10Var.g;
                    if (exc == null) {
                        int i2 = o10Var.d;
                        cropImageView2.G = i2;
                        cropImageView2.I = o10Var.e;
                        cropImageView2.J = o10Var.f;
                        cropImageView2.g(o10Var.b, 0, uri, o10Var.c, i2);
                    }
                    vx0 vx0Var = cropImageView2.a0;
                    if (vx0Var != null) {
                        vx0Var.g(cropImageView2, uri, exc);
                    }
                }
                return Unit.INSTANCE;
            case 2:
                tn2.C(obj);
                n26 n26VarZ = a.c((ReactApplicationContext) obj3).d(Drawable.class).z(this.y);
                n26VarZ.getClass();
                jl1 jl1Var = kl1.a;
                qy qyVarP = n26VarZ.p(new ge0());
                qyVarP.L = true;
                n26 n26VarU = (n26) qyVarP;
                ImageLoadOptions imageLoadOptions = (ImageLoadOptions) ((n21) obj2).z;
                if (imageLoadOptions.getMaxWidth() <= 0 && imageLoadOptions.getMaxHeight() <= 0) {
                    qy qyVarE = n26VarU.e(new ec6(DecodeFormat.ARGB_8888));
                    qyVarE.getClass();
                    n26VarU = (n26) qyVarE;
                }
                Integer tintColor = imageLoadOptions.getTintColor();
                if (tintColor != null) {
                    n26VarU = n26VarU.u(new c36().m(ez0.a, new Integer(tintColor.intValue())));
                    n26VarU.getClass();
                }
                return n26VarU.A(imageLoadOptions.getMaxWidth(), imageLoadOptions.getMaxHeight()).get();
            case TiffUtil.TIFF_TYPE_SHORT /* 3 */:
                tn2.C(obj);
                ((ii4) this.y).c((da5) obj3, (Long) obj2);
                return Unit.INSTANCE;
            case 4:
                tn2.C(obj);
                xj4.access$loadExtension((xj4) this.y, (String) obj3, (String) obj2);
                return Unit.INSTANCE;
            case 5:
                tn2.C(obj);
                xj4.access$prepare((xj4) this.y, (uk4) obj3, (String) obj2);
                return Unit.INSTANCE;
            case 6:
                tn2.C(obj);
                Bitmap bitmap3 = (Bitmap) this.y;
                if (bitmap3 != null) {
                    ((ImageView) obj2).setImageBitmap(bitmap3);
                } else {
                    z06.a((z06) obj3);
                }
                return Unit.INSTANCE;
            default:
                tn2.C(obj);
                VideoPlayer videoPlayer = (VideoPlayer) this.y;
                videoPlayer.L = (VideoSource) obj3;
                videoPlayer.O0();
                cd5 cd5Var = (cd5) obj2;
                if (cd5Var != null) {
                    cd5Var.e();
                }
                return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c10(ReactApplicationContext reactApplicationContext, Object obj, n21 n21Var, rt0 rt0Var) {
        super(2, rt0Var);
        this.x = 2;
        this.z = reactApplicationContext;
        this.y = obj;
        this.A = n21Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c10(Object obj, Object obj2, rt0 rt0Var, int i) {
        super(2, rt0Var);
        this.x = i;
        this.z = obj;
        this.A = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c10(Object obj, Object obj2, Object obj3, rt0 rt0Var, int i) {
        super(2, rt0Var);
        this.x = i;
        this.y = obj;
        this.z = obj2;
        this.A = obj3;
    }
}
