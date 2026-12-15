package defpackage;

import android.content.ClipData;
import android.content.ClipDescription;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.PersistableBundle;
import com.facebook.react.bridge.ReactApplicationContext;
import expo.modules.clipboard.SetImageOptions;
import expo.modules.filesystem.PickFileOptions;
import expo.modules.image.Image;
import expo.modules.image.records.ImageLoadOptions;
import expo.modules.image.records.SourceMap;
import expo.modules.kotlin.exception.CodedException;
import expo.modules.kotlin.records.Record;
import expo.modules.kotlin.sharedobjects.SharedRef;
import java.io.File;
import java.util.List;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class jj0 extends i47 implements dk2 {
    public final /* synthetic */ Object A;
    public Record B;
    public final /* synthetic */ int x;
    public int y;
    public /* synthetic */ Object[] z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jj0(int i, rt0 rt0Var, Object obj) {
        super(3, rt0Var);
        this.x = i;
        this.A = obj;
    }

    public final Object g(Object obj, Object obj2, Object obj3) {
        int i = this.x;
        Object obj4 = this.A;
        Object[] objArr = (Object[]) obj2;
        rt0 rt0Var = (rt0) obj3;
        switch (i) {
            case 0:
                jj0 jj0Var = new jj0(0, rt0Var, (lj0) obj4);
                jj0Var.z = objArr;
                return jj0Var.invokeSuspend(Unit.INSTANCE);
            case 1:
                jj0 jj0Var2 = new jj0(1, rt0Var, (kz1) obj4);
                jj0Var2.z = objArr;
                return jj0Var2.invokeSuspend(Unit.INSTANCE);
            default:
                jj0 jj0Var3 = new jj0(2, rt0Var, (yx5) obj4);
                jj0Var3.z = objArr;
                return jj0Var3.invokeSuspend(Unit.INSTANCE);
        }
    }

    public final Object invokeSuspend(Object obj) throws Throwable {
        SetImageOptions setImageOptions;
        SourceMap sourceMap;
        List mimeTypes;
        PickFileOptions pickFileOptions;
        Boolean multipleFiles;
        int i = this.x;
        Object obj2 = this.A;
        ov0 ov0Var = ov0.x;
        switch (i) {
            case 0:
                lj0 lj0Var = (lj0) obj2;
                Object[] objArr = this.z;
                int i2 = this.y;
                try {
                    if (i2 == 0) {
                        tn2.C(obj);
                        Object obj3 = objArr[0];
                        SetImageOptions setImageOptions2 = (SetImageOptions) objArr[1];
                        String str = (String) obj3;
                        ReactApplicationContext reactApplicationContextC = lj0Var.c();
                        File file = (File) lj0Var.a.getValue();
                        this.z = null;
                        this.B = setImageOptions2;
                        this.y = 1;
                        obj = oc8.i(reactApplicationContextC, str, file, this);
                        if (obj == ov0Var) {
                            return ov0Var;
                        }
                        setImageOptions = setImageOptions2;
                    } else {
                        if (i2 != 1) {
                            a66.m("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        setImageOptions = (SetImageOptions) this.B;
                        tn2.C(obj);
                    }
                    ClipData clipData = (ClipData) obj;
                    boolean zIsSensitive = setImageOptions.isSensitive();
                    String str2 = mj0.a;
                    clipData.getClass();
                    if (zIsSensitive) {
                        ClipDescription description = clipData.getDescription();
                        PersistableBundle persistableBundle = new PersistableBundle();
                        persistableBundle.putBoolean("android.content.extra.IS_SENSITIVE", true);
                        description.setExtras(persistableBundle);
                    }
                    lj0Var.b().setPrimaryClip(clipData);
                    return Unit.INSTANCE;
                } catch (Throwable th) {
                    th.printStackTrace();
                    if (th instanceof CodedException) {
                        throw th;
                    }
                    throw new lu0("Failed to save image into clipboard", th);
                }
            case 1:
                kz1 kz1Var = (kz1) obj2;
                Object[] objArr2 = this.z;
                int i3 = this.y;
                if (i3 == 0) {
                    tn2.C(obj);
                    Object obj4 = objArr2[0];
                    ImageLoadOptions imageLoadOptions = (ImageLoadOptions) objArr2[1];
                    SourceMap sourceMap2 = (SourceMap) obj4;
                    mh appContext = kz1Var.getAppContext();
                    if (imageLoadOptions == null) {
                        imageLoadOptions = new ImageLoadOptions(0, 0, null, 7, null);
                    }
                    n21 n21Var = new n21(appContext, sourceMap2, imageLoadOptions);
                    this.z = null;
                    this.B = sourceMap2;
                    this.y = 1;
                    Object objX = n21Var.x(this);
                    if (objX == ov0Var) {
                        return ov0Var;
                    }
                    obj = objX;
                    sourceMap = sourceMap2;
                } else {
                    if (i3 != 1) {
                        a66.m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    sourceMap = (SourceMap) this.B;
                    tn2.C(obj);
                }
                Image image = (Image) obj;
                String uri = sourceMap.getUri();
                if (uri == null) {
                    uri = "";
                }
                kz1Var.b(((Drawable) ((SharedRef) image).z).getIntrinsicWidth(), ((Drawable) ((SharedRef) image).z).getIntrinsicHeight(), uri);
                return image;
            default:
                Object[] objArr3 = this.z;
                int i4 = this.y;
                if (i4 != 0) {
                    if (i4 == 1) {
                        pickFileOptions = (PickFileOptions) this.B;
                        tn2.C(obj);
                    } else {
                        a66.m("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                tn2.C(obj);
                PickFileOptions pickFileOptions2 = (PickFileOptions) objArr3[0];
                Object obj5 = ((yx5) obj2).x;
                if (obj5 == null) {
                    t73.J("filePickerLauncher");
                    throw null;
                }
                xh xhVar = (xh) obj5;
                Uri initialUri = pickFileOptions2 != null ? pickFileOptions2.getInitialUri() : null;
                if (pickFileOptions2 == null || (mimeTypes = pickFileOptions2.getMimeTypes()) == null) {
                    mimeTypes = dr1.x;
                }
                t42 t42Var = new t42(initialUri, mimeTypes, (pickFileOptions2 == null || (multipleFiles = pickFileOptions2.getMultipleFiles()) == null) ? false : multipleFiles.booleanValue(), q35.x);
                this.z = null;
                this.B = pickFileOptions2;
                this.y = 1;
                Object objA = xhVar.a(t42Var, this);
                if (objA == ov0Var) {
                    return ov0Var;
                }
                obj = objA;
                pickFileOptions = pickFileOptions2;
                w42 w42Var = (w42) obj;
                if (w42Var instanceof v42) {
                    return pickFileOptions != null ? t73.d(pickFileOptions.getMultipleFiles(), Boolean.TRUE) : false ? ((v42) w42Var).a : gl0.B0(((v42) w42Var).a);
                }
                if (w42Var instanceof u42) {
                    throw new o35();
                }
                c82.b();
                return null;
        }
    }
}
