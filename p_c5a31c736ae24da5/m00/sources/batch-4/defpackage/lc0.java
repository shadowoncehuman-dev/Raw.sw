package defpackage;

import android.content.ClipData;
import android.content.ContentResolver;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.ext.SdkExtensions;
import com.facebook.react.bridge.ReactApplicationContext;
import expo.modules.imagepicker.CameraType;
import expo.modules.imagepicker.ExpoCropImageActivity;
import expo.modules.imagepicker.ImagePickerOptions;
import expo.modules.imagepicker.MediaType;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class lc0 implements oh {
    public final /* synthetic */ int x;
    public final hf4 y;

    public /* synthetic */ lc0(hf4 hf4Var, int i) {
        this.x = i;
        this.y = hf4Var;
    }

    @Override // defpackage.oh
    public final Intent a(re reVar, Serializable serializable) {
        px0 px0Var;
        r7 r7Var;
        String[] strArr;
        switch (this.x) {
            case 0:
                mc0 mc0Var = (mc0) serializable;
                mc0Var.getClass();
                ImagePickerOptions imagePickerOptions = mc0Var.y;
                Intent intentPutExtra = new Intent(imagePickerOptions.getNativeMediaTypes().toCameraIntentAction()).putExtra("output", Uri.parse(mc0Var.x));
                intentPutExtra.getClass();
                intentPutExtra.addFlags(3);
                if (t73.d(imagePickerOptions.getNativeMediaTypes().toCameraIntentAction(), "android.media.action.VIDEO_CAPTURE")) {
                    intentPutExtra.putExtra("android.intent.extra.durationLimit", imagePickerOptions.getVideoMaxDuration());
                }
                if (imagePickerOptions.getCameraType() == CameraType.FRONT) {
                    intentPutExtra.putExtra("android.intent.extras.LENS_FACING_FRONT", 1);
                    intentPutExtra.putExtra("android.intent.extras.CAMERA_FACING", 1);
                    intentPutExtra.putExtra("android.intent.extra.USE_FRONT_CAMERA", true);
                } else {
                    intentPutExtra.putExtra("android.intent.extras.LENS_FACING_BACK", 1);
                    intentPutExtra.putExtra("android.intent.extras.CAMERA_FACING", 0);
                    intentPutExtra.putExtra("android.intent.extra.USE_FRONT_CAMERA", false);
                }
                return intentPutExtra;
            case 1:
                lx0 lx0Var = (lx0) serializable;
                lx0Var.getClass();
                Intent intent = new Intent(reVar, (Class<?>) ExpoCropImageActivity.class);
                Uri uriM = vl8.m(lx0Var.z, reVar);
                Pair pair = new Pair("CROP_IMAGE_EXTRA_SOURCE", Uri.parse(lx0Var.x));
                mx0 mx0Var = new mx0(null, null, 0.0f, 0.0f, 0.0f, null, null, false, false, false, false, false, false, 0, 0.0f, false, 0, 0, 0.0f, 0, 0.0f, 0.0f, 0.0f, 0, 0, 0.0f, 0, 0, 0, 0, 0, 0, 0, 0, false, false, 0.0f, 0, null, -1, -1, 63);
                mx0Var.n0 = lx0Var.A;
                ImagePickerOptions imagePickerOptions2 = lx0Var.y;
                mx0Var.o0 = (int) (imagePickerOptions2.getQuality() * 100.0d);
                mx0Var.m0 = uriM;
                Pair aspect = imagePickerOptions2.getAspect();
                if (aspect != null) {
                    int iIntValue = ((Number) aspect.x).intValue();
                    int iIntValue2 = ((Number) aspect.y).intValue();
                    mx0Var.R = iIntValue;
                    mx0Var.S = iIntValue2;
                    mx0Var.Q = true;
                    mx0Var.P = 0.0f;
                }
                int i = kx0.a[imagePickerOptions2.getShape().ordinal()];
                if (i == 1) {
                    px0Var = px0.x;
                } else {
                    if (i != 2) {
                        c82.b();
                        return null;
                    }
                    px0Var = px0.y;
                }
                mx0Var.z = px0Var;
                intent.putExtra("CROP_IMAGE_EXTRA_BUNDLE", vv.d(pair, new Pair("CROP_IMAGE_EXTRA_OPTIONS", mx0Var)));
                return intent;
            default:
                b03 b03Var = (b03) serializable;
                b03Var.getClass();
                ImagePickerOptions imagePickerOptions3 = b03Var.x;
                if (imagePickerOptions3.getLegacy()) {
                    Intent type = new Intent("android.intent.action.GET_CONTENT").addCategory("android.intent.category.OPENABLE").setType("*/*");
                    int i2 = a03.a[imagePickerOptions3.getNativeMediaTypes().ordinal()];
                    if (i2 != 1) {
                        strArr = i2 != 2 ? new String[]{"image/*", "video/*"} : new String[]{"image/*"};
                    } else {
                        strArr = new String[]{"video/*"};
                    }
                    Intent intentPutExtra2 = type.putExtra("android.intent.extra.MIME_TYPES", strArr);
                    if (imagePickerOptions3.getAllowsMultipleSelection()) {
                        intentPutExtra2.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
                    }
                    intentPutExtra2.getClass();
                    return intentPutExtra2;
                }
                int i3 = Build.VERSION.SDK_INT;
                int iB = Integer.MAX_VALUE;
                int iB2 = (i3 < 33 && (i3 < 30 || SdkExtensions.getExtensionVersion(30) < 2)) ? Integer.MAX_VALUE : o5.b();
                int i4 = a03.a[imagePickerOptions3.getNativeMediaTypes().ordinal()];
                o7 o7Var = o7.a;
                if (i4 != 1) {
                    r7Var = i4 != 2 ? o7Var : p7.a;
                } else {
                    r7Var = q7.a;
                }
                boolean orderedSelection = imagePickerOptions3.getOrderedSelection();
                n7 defaultTab = imagePickerOptions3.getDefaultTab().toDefaultTab();
                defaultTab.getClass();
                n35 n35Var = new n35();
                n35Var.a = o7Var;
                if (i3 >= 33 || (i3 >= 30 && SdkExtensions.getExtensionVersion(30) >= 2)) {
                    o5.b();
                }
                n35Var.a = r7Var;
                n35Var.b = iB2;
                n35Var.c = orderedSelection;
                n35Var.d = defaultTab;
                if (imagePickerOptions3.getAllowsMultipleSelection()) {
                    int selectionLimit = imagePickerOptions3.getSelectionLimit();
                    if (selectionLimit == 1) {
                        return new k7(1).Q(reVar, n35Var);
                    }
                    if (selectionLimit > 1) {
                        return new l7(selectionLimit).u(reVar, n35Var);
                    }
                    if (selectionLimit == 0) {
                        if (i3 >= 33 || (i3 >= 30 && SdkExtensions.getExtensionVersion(30) >= 2)) {
                            iB = o5.b();
                        }
                        return new l7(iB).u(reVar, n35Var);
                    }
                }
                return new k7(1).Q(reVar, n35Var);
        }
    }

    @Override // defpackage.oh
    public final Object b(Serializable serializable, int i, Intent intent) {
        Object e13Var;
        int i2 = this.x;
        hf4 hf4Var = this.y;
        d13 d13Var = d13.a;
        c13 c13Var = c13.a;
        switch (i2) {
            case 0:
                mc0 mc0Var = (mc0) serializable;
                if (i == 0) {
                    return c13Var;
                }
                Uri uri = Uri.parse(mc0Var.x);
                uri.getClass();
                ReactApplicationContext reactApplicationContextF = hf4Var.getAppContext().b.f();
                if (reactApplicationContextF == null) {
                    p70.s("React Application Context is null");
                    return null;
                }
                ContentResolver contentResolver = reactApplicationContextF.getContentResolver();
                contentResolver.getClass();
                return new e13(hl0.S(new Pair(vl8.Q(contentResolver, uri), uri)));
            case 1:
                lx0 lx0Var = (lx0) serializable;
                if (i == 0) {
                    return c13Var;
                }
                if (i == 204 || i != -1) {
                    return d13Var;
                }
                ReactApplicationContext reactApplicationContextF2 = hf4Var.getAppContext().b.f();
                if (reactApplicationContextF2 == null) {
                    p70.s("React Application Context is null");
                    return null;
                }
                Uri uriM = vl8.m(lx0Var.z, reactApplicationContextF2);
                qj8.z(new ii(lx0Var, reactApplicationContextF2, null, 11));
                return new e13(hl0.S(new Pair(MediaType.IMAGE, uriM)));
            default:
                ImagePickerOptions imagePickerOptions = ((b03) serializable).x;
                if (i == 0) {
                    return c13Var;
                }
                if (intent == null) {
                    return d13Var;
                }
                Intent intent2 = i == -1 ? intent : null;
                if (intent2 == null) {
                    return d13Var;
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                Uri data = intent2.getData();
                if (data != null) {
                    linkedHashSet.add(data);
                }
                ClipData clipData = intent2.getClipData();
                if (clipData != null) {
                    bl blVar = new bl(3, clipData);
                    ArrayList arrayList = new ArrayList(il0.j0(blVar, 10));
                    Iterator it = blVar.iterator();
                    while (true) {
                        s13 s13Var = (s13) it;
                        if (s13Var.hasNext()) {
                            arrayList.add(((ClipData.Item) s13Var.next()).getUri());
                        } else {
                            linkedHashSet.addAll(arrayList);
                        }
                    }
                }
                List<Uri> listB1 = gl0.b1(linkedHashSet);
                if (imagePickerOptions.getAllowsMultipleSelection()) {
                    ArrayList arrayList2 = new ArrayList(il0.j0(listB1, 10));
                    for (Uri uri2 : listB1) {
                        arrayList2.add(new Pair(vl8.Q(c(), uri2), uri2));
                    }
                    List listX0 = arrayList2;
                    if (imagePickerOptions.getSelectionLimit() > 0) {
                        listX0 = gl0.X0(imagePickerOptions.getSelectionLimit(), arrayList2);
                    }
                    e13Var = new e13(listX0);
                } else if (intent.getData() != null) {
                    Uri data2 = intent.getData();
                    e13Var = data2 != null ? new e13(hl0.S(new Pair(vl8.Q(c(), data2), data2))) : null;
                } else {
                    Uri uri3 = (Uri) gl0.D0(listB1);
                    e13Var = uri3 != null ? new e13(hl0.S(new Pair(vl8.Q(c(), uri3), uri3))) : d13Var;
                }
                return e13Var == null ? d13Var : e13Var;
        }
    }

    public ContentResolver c() {
        ContentResolver contentResolver;
        ReactApplicationContext reactApplicationContextF = this.y.getAppContext().b.f();
        if (reactApplicationContextF != null && (contentResolver = reactApplicationContextF.getContentResolver()) != null) {
            return contentResolver;
        }
        of7.o();
        return null;
    }
}
