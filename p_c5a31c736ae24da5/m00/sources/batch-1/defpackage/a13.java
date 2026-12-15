package defpackage;

import android.os.Bundle;
import com.facebook.imageutils.JfifUtil;
import com.facebook.imageutils.TiffUtil;
import expo.modules.imagepicker.ImagePickerAsset;
import expo.modules.imagepicker.MediaType;
import expo.modules.kotlin.records.Field;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a13 implements dz4 {
    public static final zy4 a;

    static {
        a13 a13Var = new a13();
        er1 er1Var = er1.x;
        s58[] s58VarArr = {new s58(by4.class, 24, er1Var)};
        s58[] s58VarArr2 = {new s58(Field.class, 24, er1Var)};
        fz4 fz4Var = kz4.j;
        mz4 mz4Var = mz4.x;
        cz4 cz4Var = new cz4("assetId", mz4Var, s58VarArr2, fz4Var, 0, a13Var);
        cz4 cz4Var2 = new cz4("type", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.a(MediaType.class, true, null), 1, a13Var);
        cz4 cz4Var3 = new cz4("uri", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.i, 2, a13Var);
        s58[] s58VarArr3 = {new s58(Field.class, 24, er1Var)};
        fz4 fz4Var2 = kz4.a;
        cz4 cz4Var4 = new cz4("width", mz4Var, s58VarArr3, fz4Var2, 3, a13Var);
        cz4 cz4Var5 = new cz4("height", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, fz4Var2, 4, a13Var);
        cz4 cz4Var6 = new cz4("fileName", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, fz4Var, 5, a13Var);
        cz4 cz4Var7 = new cz4("fileSize", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.d, 6, a13Var);
        cz4 cz4Var8 = new cz4("mimeType", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, fz4Var, 7, a13Var);
        cz4 cz4Var9 = new cz4("base64", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, fz4Var, 8, a13Var);
        cz4 cz4Var10 = new cz4("exif", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.a(Bundle.class, true, null), 9, a13Var);
        s58[] s58VarArr4 = {new s58(Field.class, 24, er1Var)};
        fz4 fz4Var3 = kz4.b;
        a = new zy4(ImagePickerAsset.class, s58VarArr, new cz4[]{cz4Var, cz4Var2, cz4Var3, cz4Var4, cz4Var5, cz4Var6, cz4Var7, cz4Var8, cz4Var9, cz4Var10, new cz4("duration", mz4Var, s58VarArr4, fz4Var3, 10, a13Var), new cz4("rotation", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, fz4Var3, 11, a13Var)}, un2.c);
    }

    public final Object __pika$PropertyGet(Object obj, int i) {
        switch (i) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                obj.getClass();
                return ((ImagePickerAsset) obj).getAssetId();
            case 1:
                obj.getClass();
                return ((ImagePickerAsset) obj).getType();
            case 2:
                obj.getClass();
                return ((ImagePickerAsset) obj).getUri();
            case TiffUtil.TIFF_TYPE_SHORT /* 3 */:
                obj.getClass();
                return Integer.valueOf(((ImagePickerAsset) obj).getWidth());
            case 4:
                obj.getClass();
                return Integer.valueOf(((ImagePickerAsset) obj).getHeight());
            case 5:
                obj.getClass();
                return ((ImagePickerAsset) obj).getFileName();
            case 6:
                obj.getClass();
                return ((ImagePickerAsset) obj).getFileSize();
            case 7:
                obj.getClass();
                return ((ImagePickerAsset) obj).getMimeType();
            case 8:
                obj.getClass();
                return ((ImagePickerAsset) obj).getBase64();
            case 9:
                obj.getClass();
                return ((ImagePickerAsset) obj).getExif();
            case 10:
                obj.getClass();
                return ((ImagePickerAsset) obj).getDuration();
            case 11:
                obj.getClass();
                return ((ImagePickerAsset) obj).getRotation();
            default:
                jf4.k(String.valueOf(i));
                return null;
        }
    }

    public final void __pika$PropertySet(Object obj, int i, Object obj2) {
        switch (i) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                ((ImagePickerAsset) obj).assetId = (String) obj2;
                break;
            case 1:
                ((ImagePickerAsset) obj).type = (MediaType) obj2;
                break;
            case 2:
                obj2.getClass();
                ((ImagePickerAsset) obj).uri = (String) obj2;
                break;
            case TiffUtil.TIFF_TYPE_SHORT /* 3 */:
                obj2.getClass();
                ((ImagePickerAsset) obj).width = ((Integer) obj2).intValue();
                break;
            case 4:
                obj2.getClass();
                ((ImagePickerAsset) obj).height = ((Integer) obj2).intValue();
                break;
            case 5:
                ((ImagePickerAsset) obj).fileName = (String) obj2;
                break;
            case 6:
                ((ImagePickerAsset) obj).fileSize = (Long) obj2;
                break;
            case 7:
                ((ImagePickerAsset) obj).mimeType = (String) obj2;
                break;
            case 8:
                ((ImagePickerAsset) obj).base64 = (String) obj2;
                break;
            case 9:
                ((ImagePickerAsset) obj).exif = (Bundle) obj2;
                break;
            case 10:
                ((ImagePickerAsset) obj).duration = (Integer) obj2;
                break;
            case 11:
                ((ImagePickerAsset) obj).rotation = (Integer) obj2;
                break;
            default:
                jf4.k(String.valueOf(i));
                break;
        }
    }
}
