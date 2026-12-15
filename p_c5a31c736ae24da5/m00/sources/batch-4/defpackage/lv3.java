package defpackage;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.media.ExifInterface;
import android.net.Uri;
import android.util.Pair;
import com.facebook.imageutils.BitmapUtil;
import com.facebook.imageutils.JfifUtil;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class lv3 extends a07 {
    public final /* synthetic */ d23 C;
    public final /* synthetic */ mv3 D;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lv3(mv3 mv3Var, ax axVar, xb5 xb5Var, ky kyVar, d23 d23Var) {
        super(axVar, xb5Var, kyVar, "LocalExifThumbnailProducer");
        this.D = mv3Var;
        this.C = d23Var;
    }

    public final void b(Object obj) {
        or1.i((or1) obj);
    }

    public final Map c(Object obj) {
        return j33.a("createdThumbnail", Boolean.toString(((or1) obj) != null));
    }

    /* JADX WARN: Code duplicated, block: B:4:0x000f */
    public final Object d() {
        AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor;
        ExifInterface exifInterface;
        Uri uri = this.C.b;
        mv3 mv3Var = this.D;
        ContentResolver contentResolver = mv3Var.c;
        String strA = dq7.a(contentResolver, uri);
        if (strA == null) {
            exifInterface = null;
        } else {
            try {
                File file = new File(strA);
                if (file.exists() && file.canRead()) {
                    exifInterface = new ExifInterface(strA);
                } else {
                    if ("content".equals(dq7.b(uri))) {
                        try {
                            assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openAssetFileDescriptor(uri, "r");
                        } catch (FileNotFoundException unused) {
                            assetFileDescriptorOpenAssetFileDescriptor = null;
                        }
                    } else {
                        assetFileDescriptorOpenAssetFileDescriptor = null;
                    }
                    if (assetFileDescriptorOpenAssetFileDescriptor != null) {
                        ExifInterface exifInterface2 = new ExifInterface(assetFileDescriptorOpenAssetFileDescriptor.getFileDescriptor());
                        assetFileDescriptorOpenAssetFileDescriptor.close();
                        exifInterface = exifInterface2;
                    } else {
                        exifInterface = null;
                    }
                }
            } catch (IOException unused2) {
            } catch (StackOverflowError unused3) {
                g12.f("StackOverflowError in ExifInterface constructor", mv3.class);
            }
        }
        if (exifInterface == null || !exifInterface.hasThumbnail()) {
            return null;
        }
        byte[] thumbnail = exifInterface.getThumbnail();
        thumbnail.getClass();
        be1 be1Var = mv3Var.b;
        be1Var.getClass();
        ya4 ya4Var = new ya4((qa4) be1Var.y, thumbnail.length);
        try {
            try {
                ya4Var.write(thumbnail, 0, thumbnail.length);
                wa4 wa4VarI = ya4Var.i();
                ya4Var.close();
                Pair pairDecodeDimensions = BitmapUtil.decodeDimensions(new r85(wa4VarI));
                String attribute = exifInterface.getAttribute("Orientation");
                attribute.getClass();
                int autoRotateAngleFromOrientation = JfifUtil.getAutoRotateAngleFromOrientation(Integer.parseInt(attribute));
                int iIntValue = pairDecodeDimensions != null ? ((Integer) pairDecodeDimensions.first).intValue() : -1;
                int iIntValue2 = pairDecodeDimensions != null ? ((Integer) pairDecodeDimensions.second).intValue() : -1;
                s71 s71VarM0 = s71.m0(wa4VarI);
                try {
                    or1 or1Var = new or1(s71VarM0);
                    s71VarM0.close();
                    or1Var.y = i91.a;
                    or1Var.z = autoRotateAngleFromOrientation;
                    or1Var.B = iIntValue;
                    or1Var.C = iIntValue2;
                    return or1Var;
                } catch (Throwable th) {
                    s71.w(s71VarM0);
                    throw th;
                }
            } catch (IOException e) {
                v05.X(e);
                throw null;
            }
        } catch (Throwable th2) {
            ya4Var.close();
            throw th2;
        }
    }
}
