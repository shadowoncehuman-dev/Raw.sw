package defpackage;

import android.content.ClipData;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.ext.SdkExtensions;
import android.util.Log;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class k7 extends t78 {
    public final /* synthetic */ int A;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k7(int i) {
        super(3);
        this.A = i;
    }

    public j7 D(xf2 xf2Var, Object obj) {
        switch (this.A) {
            case 0:
                ((String) obj).getClass();
                return null;
            case 1:
                ((n35) obj).getClass();
                return null;
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                String[] strArr = (String[]) obj;
                strArr.getClass();
                if (strArr.length == 0) {
                    return new j7(er1.x);
                }
                for (String str : strArr) {
                    if (lq7.n(xf2Var, str) != 0) {
                        return null;
                    }
                }
                int iQ = y14.Q(strArr.length);
                if (iQ < 16) {
                    iQ = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iQ);
                for (String str2 : strArr) {
                    linkedHashMap.put(str2, Boolean.TRUE);
                }
                return new j7(linkedHashMap);
            case ma5.INTEGER_FIELD_NUMBER /* 3 */:
            default:
                return super.D(xf2Var, obj);
            case ma5.LONG_FIELD_NUMBER /* 4 */:
                ((Uri) obj).getClass();
                return null;
        }
    }

    public final Object M(int i, Intent intent) {
        List arrayList;
        switch (this.A) {
            case 0:
                if (i != -1) {
                    intent = null;
                }
                if (intent != null) {
                    return intent.getData();
                }
                return null;
            case 1:
                if (i != -1) {
                    intent = null;
                }
                if (intent == null) {
                    return null;
                }
                Uri data = intent.getData();
                if (data != null) {
                    return data;
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                Uri data2 = intent.getData();
                if (data2 != null) {
                    linkedHashSet.add(data2);
                }
                ClipData clipData = intent.getClipData();
                if (clipData == null && linkedHashSet.isEmpty()) {
                    arrayList = dr1.x;
                } else {
                    if (clipData != null) {
                        int itemCount = clipData.getItemCount();
                        for (int i2 = 0; i2 < itemCount; i2++) {
                            Uri uri = clipData.getItemAt(i2).getUri();
                            if (uri != null) {
                                linkedHashSet.add(uri);
                            }
                        }
                    }
                    arrayList = new ArrayList(linkedHashSet);
                }
                return (Uri) gl0.D0(arrayList);
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                if (i == -1 && intent != null) {
                    String[] stringArrayExtra = intent.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
                    int[] intArrayExtra = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
                    if (intArrayExtra != null && stringArrayExtra != null) {
                        ArrayList arrayList2 = new ArrayList(intArrayExtra.length);
                        for (int i3 : intArrayExtra) {
                            arrayList2.add(Boolean.valueOf(i3 == 0));
                        }
                        return x14.a0(gl0.h1(zk.c0(stringArrayExtra), arrayList2));
                    }
                }
                return er1.x;
            case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                return new h7(i, intent);
            case ma5.LONG_FIELD_NUMBER /* 4 */:
                return Boolean.valueOf(i == -1);
            default:
                return new h7(i, intent);
        }
    }

    public Intent Q(xf2 xf2Var, n35 n35Var) {
        n35Var.getClass();
        int i = Build.VERSION.SDK_INT;
        if (i >= 33 || (i >= 30 && SdkExtensions.getExtensionVersion(30) >= 2)) {
            Intent intent = new Intent("android.provider.action.PICK_IMAGES");
            intent.setType(oc8.t(n35Var.a));
            intent.putExtra("android.provider.extra.PICK_IMAGES_LAUNCH_TAB", n35Var.d.a());
            return intent;
        }
        if (oc8.r(xf2Var) == null) {
            Intent intent2 = new Intent("android.intent.action.OPEN_DOCUMENT");
            intent2.setType(oc8.t(n35Var.a));
            if (intent2.getType() == null) {
                intent2.setType("*/*");
                intent2.putExtra("android.intent.extra.MIME_TYPES", new String[]{"image/*", "video/*"});
            }
            return intent2;
        }
        ResolveInfo resolveInfoR = oc8.r(xf2Var);
        if (resolveInfoR == null) {
            a66.m("Required value was null.");
            return null;
        }
        ActivityInfo activityInfo = resolveInfoR.activityInfo;
        Intent intent3 = new Intent("androidx.activity.result.contract.action.PICK_IMAGES");
        intent3.setClassName(activityInfo.applicationInfo.packageName, activityInfo.name);
        intent3.setType(oc8.t(n35Var.a));
        intent3.putExtra("androidx.activity.result.contract.extra.PICK_IMAGES_LAUNCH_TAB", n35Var.d.a());
        return intent3;
    }

    public final Intent u(xf2 xf2Var, Object obj) {
        Bundle bundleExtra;
        switch (this.A) {
            case 0:
                String str = (String) obj;
                str.getClass();
                Intent type = new Intent("android.intent.action.GET_CONTENT").addCategory("android.intent.category.OPENABLE").setType(str);
                type.getClass();
                return type;
            case 1:
                return Q(xf2Var, (n35) obj);
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                String[] strArr = (String[]) obj;
                strArr.getClass();
                Intent intentPutExtra = new Intent("androidx.activity.result.contract.action.REQUEST_PERMISSIONS").putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr);
                intentPutExtra.getClass();
                return intentPutExtra;
            case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                Intent intent = (Intent) obj;
                intent.getClass();
                return intent;
            case ma5.LONG_FIELD_NUMBER /* 4 */:
                Uri uri = (Uri) obj;
                uri.getClass();
                Intent intentPutExtra2 = new Intent("android.media.action.IMAGE_CAPTURE").putExtra("output", uri);
                intentPutExtra2.getClass();
                return intentPutExtra2;
            default:
                v63 v63Var = (v63) obj;
                Intent intent2 = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST");
                Intent intent3 = v63Var.y;
                if (intent3 != null && (bundleExtra = intent3.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) != null) {
                    intent2.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundleExtra);
                    intent3.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                    if (intent3.getBooleanExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", false)) {
                        v63Var = new v63(v63Var.x, null, v63Var.z, v63Var.A);
                    }
                }
                intent2.putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", v63Var);
                if (kg2.L(2)) {
                    Log.v("FragmentManager", "CreateIntent created the following intent: " + intent2);
                }
                return intent2;
        }
    }
}
