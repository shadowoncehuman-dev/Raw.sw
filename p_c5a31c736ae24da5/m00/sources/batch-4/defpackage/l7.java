package defpackage;

import android.content.ClipData;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.ext.SdkExtensions;
import java.util.ArrayList;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class l7 extends t78 {
    public final int A;

    public l7(int i) {
        super(3);
        this.A = i;
        if (i > 1) {
            return;
        }
        p70.s("Max items must be higher than 1");
        throw null;
    }

    public final j7 D(xf2 xf2Var, Object obj) {
        ((n35) obj).getClass();
        return null;
    }

    public final Object M(int i, Intent intent) {
        if (i != -1) {
            intent = null;
        }
        if (intent != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Uri data = intent.getData();
            if (data != null) {
                linkedHashSet.add(data);
            }
            ClipData clipData = intent.getClipData();
            if (clipData != null || !linkedHashSet.isEmpty()) {
                if (clipData != null) {
                    int itemCount = clipData.getItemCount();
                    for (int i2 = 0; i2 < itemCount; i2++) {
                        Uri uri = clipData.getItemAt(i2).getUri();
                        if (uri != null) {
                            linkedHashSet.add(uri);
                        }
                    }
                }
                return new ArrayList(linkedHashSet);
            }
        }
        return dr1.x;
    }

    /* JADX INFO: renamed from: Q, reason: from bridge method before code generation */
    public final Intent u(xf2 xf2Var, n35 n35Var) {
        n35Var.getClass();
        int i = Build.VERSION.SDK_INT;
        int i2 = this.A;
        if (i >= 33 || (i >= 30 && SdkExtensions.getExtensionVersion(30) >= 2)) {
            Intent intent = new Intent("android.provider.action.PICK_IMAGES");
            intent.setType(oc8.t(n35Var.a));
            int iMin = Math.min(i2, n35Var.b);
            if (iMin <= 1 || iMin > o5.b()) {
                p70.s("Max items must be greater than 1 and lesser than or equal to MediaStore.getPickImagesMaxLimit()");
                return null;
            }
            intent.putExtra("android.provider.extra.PICK_IMAGES_MAX", iMin);
            intent.putExtra("android.provider.extra.PICK_IMAGES_LAUNCH_TAB", n35Var.d.a());
            intent.putExtra("android.provider.extra.PICK_IMAGES_IN_ORDER", n35Var.c);
            return intent;
        }
        if (oc8.r(xf2Var) == null) {
            Intent intent2 = new Intent("android.intent.action.OPEN_DOCUMENT");
            intent2.setType(oc8.t(n35Var.a));
            intent2.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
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
        int iMin2 = Math.min(i2, n35Var.b);
        if (iMin2 <= 1) {
            p70.s("Max items must be greater than 1");
            return null;
        }
        intent3.putExtra("androidx.activity.result.contract.extra.PICK_IMAGES_MAX", iMin2);
        intent3.putExtra("androidx.activity.result.contract.extra.PICK_IMAGES_LAUNCH_TAB", n35Var.d.a());
        intent3.putExtra("androidx.activity.result.contract.extra.PICK_IMAGES_IN_ORDER", n35Var.c);
        return intent3;
    }
}
