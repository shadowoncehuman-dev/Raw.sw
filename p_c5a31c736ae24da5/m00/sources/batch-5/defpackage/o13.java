package defpackage;

import expo.modules.imagepicker.CameraType;
import expo.modules.imagepicker.CropShape;
import expo.modules.imagepicker.DefaultTab;
import expo.modules.imagepicker.ImagePickerOptions;
import expo.modules.imagepicker.JSMediaTypes;
import expo.modules.imagepicker.MediaTypes;
import expo.modules.kotlin.records.Field;
import kotlin.Pair;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class o13 implements dz4 {
    public static final zy4 a;

    static {
        o13 o13Var = new o13();
        er1 er1Var = er1.x;
        s58[] s58VarArr = {new s58(by4.class, 24, er1Var)};
        s58[] s58VarArr2 = {new s58(Field.class, 24, er1Var)};
        fz4 fz4Var = kz4.k;
        mz4 mz4Var = mz4.x;
        cz4 cz4Var = new cz4("allowsEditing", mz4Var, s58VarArr2, fz4Var, 0, o13Var);
        cz4 cz4Var2 = new cz4("allowsMultipleSelection", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, fz4Var, 1, o13Var);
        cz4 cz4Var3 = new cz4("quality", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.g, 2, o13Var);
        s58[] s58VarArr3 = {new s58(Field.class, 24, er1Var)};
        fz4 fz4Var2 = kz4.a;
        a = new zy4(ImagePickerOptions.class, s58VarArr, new cz4[]{cz4Var, cz4Var2, cz4Var3, new cz4("selectionLimit", mz4Var, s58VarArr3, fz4Var2, 3, o13Var), new cz4("base64", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, fz4Var, 4, o13Var), new cz4("exif", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, fz4Var, 5, o13Var), new cz4("mediaTypes", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.b(Object[].class, false, hl0.T(new hz4[]{kz4.a(JSMediaTypes.class, false, null)})), 6, o13Var), new cz4("videoMaxDuration", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, fz4Var2, 7, o13Var), new cz4("aspect", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.b(Pair.class, true, hl0.T(new hz4[]{fz4Var2, fz4Var2})), 8, o13Var), new cz4("shape", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.a(CropShape.class, false, null), 9, o13Var), new cz4("cameraType", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.a(CameraType.class, false, null), 10, o13Var), new cz4("orderedSelection", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, fz4Var, 11, o13Var), new cz4("defaultTab", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.a(DefaultTab.class, false, null), 12, o13Var), new cz4("legacy", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, fz4Var, 13, o13Var), new cz4("nativeMediaTypes", mz4Var, un2.b, kz4.a(MediaTypes.class, false, null), 14, o13Var)}, new ta4[]{new ta4(2), new ta4(2)});
    }

    public final Object __pika$PropertyGet(Object obj, int i) {
        switch (i) {
            case 0:
                obj.getClass();
                return Boolean.valueOf(((ImagePickerOptions) obj).getAllowsEditing());
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                obj.getClass();
                return Boolean.valueOf(((ImagePickerOptions) obj).getAllowsMultipleSelection());
            case 2:
                obj.getClass();
                return Double.valueOf(((ImagePickerOptions) obj).getQuality());
            case 3:
                obj.getClass();
                return Integer.valueOf(((ImagePickerOptions) obj).getSelectionLimit());
            case 4:
                obj.getClass();
                return Boolean.valueOf(((ImagePickerOptions) obj).getBase64());
            case 5:
                obj.getClass();
                return Boolean.valueOf(((ImagePickerOptions) obj).getExif());
            case 6:
                obj.getClass();
                return ((ImagePickerOptions) obj).getMediaTypes();
            case 7:
                obj.getClass();
                return Integer.valueOf(((ImagePickerOptions) obj).getVideoMaxDuration());
            case 8:
                obj.getClass();
                return ((ImagePickerOptions) obj).getAspect();
            case 9:
                obj.getClass();
                return ((ImagePickerOptions) obj).getShape();
            case 10:
                obj.getClass();
                return ((ImagePickerOptions) obj).getCameraType();
            case 11:
                obj.getClass();
                return Boolean.valueOf(((ImagePickerOptions) obj).getOrderedSelection());
            case 12:
                obj.getClass();
                return ((ImagePickerOptions) obj).getDefaultTab();
            case 13:
                obj.getClass();
                return Boolean.valueOf(((ImagePickerOptions) obj).getLegacy());
            case 14:
                obj.getClass();
                return ((ImagePickerOptions) obj).getNativeMediaTypes();
            default:
                jf4.k(String.valueOf(i));
                return null;
        }
    }

    public final void __pika$PropertySet(Object obj, int i, Object obj2) {
        switch (i) {
            case 0:
                obj2.getClass();
                ((ImagePickerOptions) obj).setAllowsEditing(((Boolean) obj2).booleanValue());
                break;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                obj2.getClass();
                ((ImagePickerOptions) obj).setAllowsMultipleSelection(((Boolean) obj2).booleanValue());
                break;
            case 2:
                obj2.getClass();
                ((ImagePickerOptions) obj).setQuality(((Double) obj2).doubleValue());
                break;
            case 3:
                obj2.getClass();
                ((ImagePickerOptions) obj).setSelectionLimit(((Integer) obj2).intValue());
                break;
            case 4:
                obj2.getClass();
                ((ImagePickerOptions) obj).setBase64(((Boolean) obj2).booleanValue());
                break;
            case 5:
                obj2.getClass();
                ((ImagePickerOptions) obj).setExif(((Boolean) obj2).booleanValue());
                break;
            case 6:
                obj2.getClass();
                ((ImagePickerOptions) obj).setMediaTypes((JSMediaTypes[]) obj2);
                break;
            case 7:
                obj2.getClass();
                ((ImagePickerOptions) obj).setVideoMaxDuration(((Integer) obj2).intValue());
                break;
            case 8:
                ((ImagePickerOptions) obj).setAspect((Pair) obj2);
                break;
            case 9:
                obj2.getClass();
                ((ImagePickerOptions) obj).setShape((CropShape) obj2);
                break;
            case 10:
                obj2.getClass();
                ((ImagePickerOptions) obj).setCameraType((CameraType) obj2);
                break;
            case 11:
                obj2.getClass();
                ((ImagePickerOptions) obj).orderedSelection = ((Boolean) obj2).booleanValue();
                break;
            case 12:
                obj2.getClass();
                ((ImagePickerOptions) obj).defaultTab = (DefaultTab) obj2;
                break;
            case 13:
                obj2.getClass();
                ((ImagePickerOptions) obj).legacy = ((Boolean) obj2).booleanValue();
                break;
            case 14:
                c82.r("Property 'nativeMediaTypes' does not have a backing field and cannot be set.");
                break;
            default:
                jf4.k(String.valueOf(i));
                break;
        }
    }
}
