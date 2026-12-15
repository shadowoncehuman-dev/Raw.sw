package defpackage;

import android.content.ClipData;
import android.content.ClipDescription;
import android.content.ClipboardManager;
import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.webkit.URLUtil;
import com.facebook.react.bridge.ReactApplicationContext;
import expo.modules.clipboard.GetImageOptions;
import expo.modules.filesystem.FileSystemDirectory;
import expo.modules.imagemanipulator.ImageManipulatorContext;
import expo.modules.imagemanipulator.ImageRef;
import expo.modules.imagepicker.ImagePickerOptions;
import expo.modules.kotlin.exception.CodedException;
import expo.modules.video.player.VideoPlayer;
import expo.modules.video.records.VideoSource;
import expo.modules.video.records.VideoThumbnailOptions;
import java.io.File;
import java.io.FileInputStream;
import java.net.URI;
import java.security.MessageDigest;
import java.util.List;
import java.util.Map;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class vl extends i47 implements dk2 {
    public /* synthetic */ Object A;
    public final /* synthetic */ int x;
    public int y;
    public /* synthetic */ Object[] z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vl(int i, rt0 rt0Var, Object obj) {
        super(3, rt0Var);
        this.x = i;
        this.A = obj;
    }

    public final Object g(Object obj, Object obj2, Object obj3) {
        int i = 3;
        switch (this.x) {
            case 0:
                vl vlVar = new vl(0, (rt0) obj3, (zl) this.A);
                vlVar.z = (Object[]) obj2;
                return vlVar.invokeSuspend(Unit.INSTANCE);
            case 1:
                vl vlVar2 = new vl(1, (rt0) obj3, (lj0) this.A);
                vlVar2.z = (Object[]) obj2;
                return vlVar2.invokeSuspend(Unit.INSTANCE);
            case 2:
                vl vlVar3 = new vl(2, (rt0) obj3, (yx5) this.A);
                vlVar3.z = (Object[]) obj2;
                return vlVar3.invokeSuspend(Unit.INSTANCE);
            case 3:
                vl vlVar4 = new vl(i, (rt0) obj3, (y03) this.A);
                vlVar4.z = (Object[]) obj2;
                return vlVar4.invokeSuspend(Unit.INSTANCE);
            case 4:
                vl vlVar5 = new vl(4, (rt0) obj3, (n13) this.A);
                vlVar5.z = (Object[]) obj2;
                return vlVar5.invokeSuspend(Unit.INSTANCE);
            case 5:
                vl vlVar6 = new vl(5, (rt0) obj3, (su7) this.A);
                vlVar6.z = (Object[]) obj2;
                return vlVar6.invokeSuspend(Unit.INSTANCE);
            default:
                vl vlVar7 = new vl(i, (rt0) obj3);
                vlVar7.A = (ub2) obj;
                vlVar7.z = (Object[]) obj2;
                return vlVar7.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Code duplicated, block: B:185:0x0353 */
    /* JADX WARN: Code duplicated, block: B:228:? */
    public final Object invokeSuspend(Object obj) throws Exception {
        String strJ0;
        String strJ1;
        Object objA;
        Object objU;
        ClipData.Item itemA;
        Object objA2;
        Object objP;
        Uri uri;
        wr0 wr0Var;
        int i = this.x;
        ov0 ov0Var = ov0.x;
        int i2 = 0;
        wr0 wr0Var2 = null;
        switch (i) {
            case 0:
                zl zlVar = (zl) this.A;
                Object[] objArr = this.z;
                int i3 = this.y;
                if (i3 != 0) {
                    if (i3 == 1 || i3 == 2) {
                        tn2.C(obj);
                        return obj;
                    }
                    a66.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                tn2.C(obj);
                Object obj2 = objArr[0];
                Object obj3 = objArr[1];
                String str = (String) objArr[2];
                String str2 = (String) obj3;
                URI uri2 = (URI) obj2;
                if (t73.d(uri2.getScheme(), "file")) {
                    String string = uri2.toString();
                    string.getClass();
                    if (!u17.h0(string, "file:///android_res/", false)) {
                        return uri2;
                    }
                }
                if (str2 == null) {
                    MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                    String string2 = uri2.toString();
                    string2.getClass();
                    byte[] bytes = string2.getBytes(qf0.a);
                    bytes.getClass();
                    byte[] bArrDigest = messageDigest.digest(bytes);
                    bArrDigest.getClass();
                    strJ0 = zk.j0(bArrDigest, "", new ul(0), 30);
                } else {
                    strJ0 = str2;
                }
                File file = new File(zlVar.getAppContext().c() + "/ExponentAsset-" + strJ0 + "." + str);
                if (file.exists()) {
                    if (str2 != null) {
                        try {
                            MessageDigest messageDigest2 = MessageDigest.getInstance("MD5");
                            byte[] bArr = new byte[8192];
                            FileInputStream fileInputStream = new FileInputStream(file);
                            while (true) {
                                try {
                                    int i4 = fileInputStream.read(bArr);
                                    if (i4 == -1) {
                                        fileInputStream.close();
                                        byte[] bArrDigest2 = messageDigest2.digest();
                                        bArrDigest2.getClass();
                                        strJ1 = zk.j0(bArrDigest2, "", new ul(25), 30);
                                        if (!str2.equals(strJ1)) {
                                            mh appContext = zlVar.getAppContext();
                                            this.z = null;
                                            this.y = 2;
                                            objA = zl.a(zlVar, appContext, uri2, file, this);
                                            if (objA != ov0Var) {
                                                return objA;
                                            }
                                        }
                                    } else {
                                        messageDigest2.update(bArr, 0, i4);
                                    }
                                    if (!str2.equals(strJ1)) {
                                        mh appContext2 = zlVar.getAppContext();
                                        this.z = null;
                                        this.y = 2;
                                        objA = zl.a(zlVar, appContext2, uri2, file, this);
                                        if (objA != ov0Var) {
                                            return objA;
                                        }
                                    }
                                } catch (Throwable th) {
                                    try {
                                        throw th;
                                    } catch (Throwable th2) {
                                        qj8.f(fileInputStream, th);
                                        throw th2;
                                    }
                                }
                                e.printStackTrace();
                                strJ1 = null;
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                            strJ1 = null;
                        }
                    }
                    return Uri.fromFile(file);
                }
                mh appContext3 = zlVar.getAppContext();
                this.z = null;
                this.y = 1;
                Object objA3 = zl.a(zlVar, appContext3, uri2, file, this);
                if (objA3 != ov0Var) {
                    return objA3;
                }
                return ov0Var;
            case 1:
                lj0 lj0Var = (lj0) this.A;
                Object[] objArr2 = this.z;
                int i5 = this.y;
                try {
                    if (i5 != 0) {
                        if (i5 != 1) {
                            a66.m("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        tn2.C(obj);
                        objU = obj;
                        return ((h23) objU).a();
                    }
                    tn2.C(obj);
                    GetImageOptions getImageOptions = (GetImageOptions) objArr2[0];
                    ClipboardManager clipboardManagerB = lj0Var.b();
                    ClipDescription primaryClipDescription = lj0Var.b().getPrimaryClipDescription();
                    if (!(primaryClipDescription != null ? primaryClipDescription.hasMimeType("image/*") : false)) {
                        clipboardManagerB = null;
                    }
                    Uri uri3 = (clipboardManagerB == null || (itemA = lj0.a(lj0Var, clipboardManagerB)) == null) ? null : itemA.getUri();
                    if (uri3 != null) {
                        ReactApplicationContext reactApplicationContextC = lj0Var.c();
                        this.z = null;
                        this.y = 1;
                        objU = oc8.u(reactApplicationContextC, uri3, getImageOptions, this);
                        if (objU == ov0Var) {
                            return ov0Var;
                        }
                        return ((h23) objU).a();
                    }
                    return null;
                } catch (Throwable th3) {
                    th3.printStackTrace();
                    if (th3 instanceof CodedException) {
                        throw th3;
                    }
                    throw (th3 instanceof SecurityException ? new xo4("App has no permission to read this clipboard item", th3) : new o15("Failed to get image from clipboard", th3));
                }
            case 2:
                Object[] objArr3 = this.z;
                int i6 = this.y;
                if (i6 != 0) {
                    if (i6 == 1) {
                        tn2.C(obj);
                        objA2 = obj;
                    } else {
                        a66.m("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                tn2.C(obj);
                Uri uri4 = (Uri) objArr3[0];
                Object obj4 = ((yx5) this.A).x;
                if (obj4 == null) {
                    t73.J("filePickerLauncher");
                    throw null;
                }
                t42 t42Var = new t42(uri4, dr1.x, false, q35.y);
                this.z = null;
                this.y = 1;
                objA2 = ((xh) obj4).a(t42Var, this);
                if (objA2 == ov0Var) {
                    return ov0Var;
                }
                w42 w42Var = (w42) objA2;
                if (w42Var instanceof v42) {
                    Object objB0 = gl0.B0(((v42) w42Var).a);
                    objB0.getClass();
                    return (FileSystemDirectory) objB0;
                }
                if (w42Var instanceof u42) {
                    throw new o35();
                }
                c82.b();
                return null;
            case 3:
                Object[] objArr4 = this.z;
                int i7 = this.y;
                if (i7 == 0) {
                    tn2.C(obj);
                    ImageManipulatorContext imageManipulatorContext = (ImageManipulatorContext) objArr4[0];
                    this.z = null;
                    this.y = 1;
                    objP = imageManipulatorContext.z.P(this);
                    if (objP == ov0Var) {
                        return ov0Var;
                    }
                } else {
                    if (i7 != 1) {
                        a66.m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    tn2.C(obj);
                    objP = obj;
                }
                return new ImageRef((Bitmap) objP, ((y03) this.A).getRuntime());
            case 4:
                Object[] objArr5 = this.z;
                int i8 = this.y;
                if (i8 != 0) {
                    if (i8 == 1) {
                        tn2.C(obj);
                        return obj;
                    }
                    a66.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                tn2.C(obj);
                ImagePickerOptions imagePickerOptions = (ImagePickerOptions) objArr5[0];
                b03 imageLibraryContractOptions = imagePickerOptions.toImageLibraryContractOptions();
                n13 n13Var = (n13) this.A;
                w31 w31Var = new w31(n13Var, imageLibraryContractOptions, null, 2);
                this.z = null;
                this.y = 1;
                Object objC = n13.c(n13Var, w31Var, imagePickerOptions, this);
                return objC == ov0Var ? ov0Var : objC;
            case 5:
                Object[] objArr6 = this.z;
                int i9 = this.y;
                if (i9 != 0) {
                    if (i9 == 1) {
                        tn2.C(obj);
                        return obj;
                    }
                    a66.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                tn2.C(obj);
                Object obj5 = objArr6[0];
                Object obj6 = objArr6[1];
                VideoThumbnailOptions videoThumbnailOptions = (VideoThumbnailOptions) objArr6[2];
                List list = (List) obj6;
                VideoPlayer videoPlayer = (VideoPlayer) obj5;
                VideoSource videoSource = videoPlayer.L;
                if (videoSource == null) {
                    wy2 wy2Var = videoPlayer.M;
                    wj3 wj3Var = VideoPlayer.j0[2];
                    wy2Var.getClass();
                    wj3Var.getClass();
                    videoSource = (VideoSource) wy2Var.a;
                }
                if (videoSource == null || (uri = videoSource.getUri()) == null) {
                    a66.m("Video source is not set");
                    return null;
                }
                String string3 = uri.toString();
                string3.getClass();
                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                if (URLUtil.isFileUrl(string3)) {
                    mediaMetadataRetriever.setDataSource(u17.f0(string3, "file://", ""));
                } else if (URLUtil.isContentUrl(string3)) {
                    ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = videoPlayer.z.getContentResolver().openFileDescriptor(uri, "r");
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        try {
                            FileInputStream fileInputStream2 = new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                            try {
                                mediaMetadataRetriever.setDataSource(fileInputStream2.getFD());
                                fileInputStream2.close();
                                parcelFileDescriptorOpenFileDescriptor.close();
                            } catch (Throwable th4) {
                                try {
                                    throw th4;
                                } catch (Throwable th5) {
                                    qj8.f(fileInputStream2, th4);
                                    throw th5;
                                }
                            }
                        } catch (Throwable th6) {
                            try {
                                throw th6;
                            } catch (Throwable th7) {
                                qj8.f(parcelFileDescriptorOpenFileDescriptor, th6);
                                throw th7;
                            }
                        }
                    }
                } else {
                    Map<String, String> headers = videoSource.getHeaders();
                    if (headers == null) {
                        headers = er1.x;
                    }
                    mediaMetadataRetriever.setDataSource(string3, headers);
                }
                t62 t62Var = new t62(list, (su7) this.A, videoThumbnailOptions, null, 6);
                this.z = null;
                this.y = 1;
                Object objB = ve2.B(mediaMetadataRetriever, t62Var, this);
                return objB == ov0Var ? ov0Var : objB;
            default:
                int i10 = this.y;
                if (i10 == 0) {
                    tn2.C(obj);
                    ub2 ub2Var = (ub2) this.A;
                    wr0[] wr0VarArr = (wr0[]) this.z;
                    int length = wr0VarArr.length;
                    while (true) {
                        wr0Var = ur0.a;
                        if (i2 < length) {
                            wr0 wr0Var3 = wr0VarArr[i2];
                            if (t73.d(wr0Var3, wr0Var)) {
                                i2++;
                            } else {
                                wr0Var2 = wr0Var3;
                            }
                        }
                    }
                    if (wr0Var2 != null) {
                        wr0Var = wr0Var2;
                    }
                    this.y = 1;
                    if (ub2Var.d(wr0Var, this) == ov0Var) {
                        return ov0Var;
                    }
                } else {
                    if (i10 != 1) {
                        a66.m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    tn2.C(obj);
                }
                return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vl(int i, rt0 rt0Var) {
        super(i, rt0Var);
        this.x = 6;
    }
}
