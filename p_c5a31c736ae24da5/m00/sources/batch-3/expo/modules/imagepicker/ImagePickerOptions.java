package expo.modules.imagepicker;

import expo.modules.kotlin.records.Field;
import expo.modules.kotlin.records.Record;
import expo.modules.notifications.service.NotificationsService;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001jB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0013\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R(\u0010\u0012\u001a\u00020\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0012\u0010\u0013\u0012\u0004\b\u0018\u0010\u0005\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R(\u0010\u0019\u001a\u00020\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0019\u0010\u0013\u0012\u0004\b\u001c\u0010\u0005\u001a\u0004\b\u001a\u0010\u0015\"\u0004\b\u001b\u0010\u0017R(\u0010\u001e\u001a\u00020\u001d8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u001e\u0010\u001f\u0012\u0004\b$\u0010\u0005\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R(\u0010&\u001a\u00020%8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b&\u0010'\u0012\u0004\b,\u0010\u0005\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R(\u0010-\u001a\u00020\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b-\u0010\u0013\u0012\u0004\b0\u0010\u0005\u001a\u0004\b.\u0010\u0015\"\u0004\b/\u0010\u0017R(\u00101\u001a\u00020\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b1\u0010\u0013\u0012\u0004\b4\u0010\u0005\u001a\u0004\b2\u0010\u0015\"\u0004\b3\u0010\u0017R.\u00107\u001a\b\u0012\u0004\u0012\u000206058\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b7\u00108\u0012\u0004\b=\u0010\u0005\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R(\u0010>\u001a\u00020%8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b>\u0010'\u0012\u0004\bA\u0010\u0005\u001a\u0004\b?\u0010)\"\u0004\b@\u0010+R6\u0010C\u001a\u0010\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020%\u0018\u00010B8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bC\u0010D\u0012\u0004\bI\u0010\u0005\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR(\u0010K\u001a\u00020J8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bK\u0010L\u0012\u0004\bQ\u0010\u0005\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR(\u0010S\u001a\u00020R8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bS\u0010T\u0012\u0004\bY\u0010\u0005\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR \u0010Z\u001a\u00020\u00118\u0006X\u0087D¢\u0006\u0012\n\u0004\bZ\u0010\u0013\u0012\u0004\b\\\u0010\u0005\u001a\u0004\b[\u0010\u0015R \u0010^\u001a\u00020]8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b^\u0010_\u0012\u0004\bb\u0010\u0005\u001a\u0004\b`\u0010aR \u0010c\u001a\u00020\u00118\u0006X\u0087D¢\u0006\u0012\n\u0004\bc\u0010\u0013\u0012\u0004\be\u0010\u0005\u001a\u0004\bd\u0010\u0015R\u0011\u0010i\u001a\u00020f8F¢\u0006\u0006\u001a\u0004\bg\u0010h¨\u0006k"},
    d2 = {"Lexpo/modules/imagepicker/ImagePickerOptions;", "Lexpo/modules/kotlin/records/Record;", "Ljava/io/Serializable;", "Laz4;", "<init>", "()V", "", "uri", "Lmc0;", "toCameraContractOptions", "(Ljava/lang/String;)Lmc0;", "Lb03;", "toImageLibraryContractOptions", "()Lb03;", "Lzy4;", "getIntrospectionData", "()Lzy4;", "", "allowsEditing", "Z", "getAllowsEditing", "()Z", "setAllowsEditing", "(Z)V", "getAllowsEditing$annotations", "allowsMultipleSelection", "getAllowsMultipleSelection", "setAllowsMultipleSelection", "getAllowsMultipleSelection$annotations", "", "quality", "D", "getQuality", "()D", "setQuality", "(D)V", "getQuality$annotations", "", "selectionLimit", "I", "getSelectionLimit", "()I", "setSelectionLimit", "(I)V", "getSelectionLimit$annotations", "base64", "getBase64", "setBase64", "getBase64$annotations", "exif", "getExif", "setExif", "getExif$annotations", "", "Lexpo/modules/imagepicker/JSMediaTypes;", "mediaTypes", "[Lexpo/modules/imagepicker/JSMediaTypes;", "getMediaTypes", "()[Lexpo/modules/imagepicker/JSMediaTypes;", "setMediaTypes", "([Lexpo/modules/imagepicker/JSMediaTypes;)V", "getMediaTypes$annotations", "videoMaxDuration", "getVideoMaxDuration", "setVideoMaxDuration", "getVideoMaxDuration$annotations", "Lkotlin/Pair;", "aspect", "Lkotlin/Pair;", "getAspect", "()Lkotlin/Pair;", "setAspect", "(Lkotlin/Pair;)V", "getAspect$annotations", "Lexpo/modules/imagepicker/CropShape;", "shape", "Lexpo/modules/imagepicker/CropShape;", "getShape", "()Lexpo/modules/imagepicker/CropShape;", "setShape", "(Lexpo/modules/imagepicker/CropShape;)V", "getShape$annotations", "Lexpo/modules/imagepicker/CameraType;", "cameraType", "Lexpo/modules/imagepicker/CameraType;", "getCameraType", "()Lexpo/modules/imagepicker/CameraType;", "setCameraType", "(Lexpo/modules/imagepicker/CameraType;)V", "getCameraType$annotations", "orderedSelection", "getOrderedSelection", "getOrderedSelection$annotations", "Lexpo/modules/imagepicker/DefaultTab;", "defaultTab", "Lexpo/modules/imagepicker/DefaultTab;", "getDefaultTab", "()Lexpo/modules/imagepicker/DefaultTab;",
    "getDefaultTab$annotations", "legacy", "getLegacy", "getLegacy$annotations", "Lexpo/modules/imagepicker/MediaTypes;", "getNativeMediaTypes", "()Lexpo/modules/imagepicker/MediaTypes;", "nativeMediaTypes", "o13", "expo-image-picker_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
public final class ImagePickerOptions implements Record, Serializable, az4 {
    public boolean allowsEditing;
    public boolean allowsMultipleSelection;
    public Pair<Integer, Integer> aspect;
    public boolean base64;
    public boolean exif;
    public boolean legacy;
    public boolean orderedSelection;
    public int selectionLimit;
    public int videoMaxDuration;
    public double quality = 1.0d;
    public JSMediaTypes[] mediaTypes = {JSMediaTypes.IMAGES};
    public CropShape shape = CropShape.RECTANGLE;
    public CameraType cameraType = CameraType.BACK;
    public DefaultTab defaultTab = DefaultTab.PHOTOS;

    public final boolean getAllowsEditing() {
        return this.allowsEditing;
    }

    public final boolean getAllowsMultipleSelection() {
        return this.allowsMultipleSelection;
    }

    public final Pair<Integer, Integer> getAspect() {
        return this.aspect;
    }

    public final boolean getBase64() {
        return this.base64;
    }

    public final CameraType getCameraType() {
        return this.cameraType;
    }

    public final DefaultTab getDefaultTab() {
        return this.defaultTab;
    }

    public final boolean getExif() {
        return this.exif;
    }

    public zy4 getIntrospectionData() {
        return o13.a;
    }

    public final boolean getLegacy() {
        return this.legacy;
    }

    public final JSMediaTypes[] getMediaTypes() {
        return this.mediaTypes;
    }

    public final MediaTypes getNativeMediaTypes() {
        v94 v94Var = MediaTypes.Companion;
        JSMediaTypes[] jSMediaTypesArr = this.mediaTypes;
        v94Var.getClass();
        jSMediaTypesArr.getClass();
        JSMediaTypes jSMediaTypes = JSMediaTypes.VIDEOS;
        if (zk.R(jSMediaTypes, jSMediaTypesArr)) {
            return (!zk.R(jSMediaTypes, jSMediaTypesArr) || zk.R(JSMediaTypes.IMAGES, jSMediaTypesArr)) ? MediaTypes.ALL : MediaTypes.VIDEOS;
        }
        return MediaTypes.IMAGES;
    }

    public final boolean getOrderedSelection() {
        return this.orderedSelection;
    }

    public final double getQuality() {
        return this.quality;
    }

    public final int getSelectionLimit() {
        return this.selectionLimit;
    }

    public final CropShape getShape() {
        return this.shape;
    }

    public final int getVideoMaxDuration() {
        return this.videoMaxDuration;
    }

    public final void setAllowsEditing(boolean z) {
        this.allowsEditing = z;
    }

    public final void setAllowsMultipleSelection(boolean z) {
        this.allowsMultipleSelection = z;
    }

    public final void setAspect(Pair<Integer, Integer> pair) {
        this.aspect = pair;
    }

    public final void setBase64(boolean z) {
        this.base64 = z;
    }

    public final void setCameraType(CameraType cameraType) {
        cameraType.getClass();
        this.cameraType = cameraType;
    }

    public final void setExif(boolean z) {
        this.exif = z;
    }

    public final void setMediaTypes(JSMediaTypes[] jSMediaTypesArr) {
        jSMediaTypesArr.getClass();
        this.mediaTypes = jSMediaTypesArr;
    }

    public final void setQuality(double d) {
        this.quality = d;
    }

    public final void setSelectionLimit(int i) {
        this.selectionLimit = i;
    }

    public final void setShape(CropShape cropShape) {
        cropShape.getClass();
        this.shape = cropShape;
    }

    public final void setVideoMaxDuration(int i) {
        this.videoMaxDuration = i;
    }

    public final mc0 toCameraContractOptions(String uri) {
        uri.getClass();
        return new mc0(uri, this);
    }

    public final b03 toImageLibraryContractOptions() {
        return new b03(this);
    }

    @Field
    public static /* synthetic */ void getAllowsEditing$annotations() {
    }

    @Field
    public static /* synthetic */ void getAllowsMultipleSelection$annotations() {
    }

    @Field
    public static /* synthetic */ void getAspect$annotations() {
    }

    @Field
    public static /* synthetic */ void getBase64$annotations() {
    }

    @Field
    public static /* synthetic */ void getCameraType$annotations() {
    }

    @Field
    public static /* synthetic */ void getDefaultTab$annotations() {
    }

    @Field
    public static /* synthetic */ void getExif$annotations() {
    }

    @Field
    public static /* synthetic */ void getLegacy$annotations() {
    }

    @Field
    public static /* synthetic */ void getMediaTypes$annotations() {
    }

    @Field
    public static /* synthetic */ void getOrderedSelection$annotations() {
    }

    @Field
    public static /* synthetic */ void getQuality$annotations() {
    }

    @Field
    public static /* synthetic */ void getSelectionLimit$annotations() {
    }

    @Field
    public static /* synthetic */ void getShape$annotations() {
    }

    @Field
    public static /* synthetic */ void getVideoMaxDuration$annotations() {
    }
}
