package defpackage;

import android.R;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ks5 {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:39:0x0065 */
    public static int a(String str) {
        if (str == null) {
            g12.s("ReactNative", "ProgressBar needs to have a style, null received");
            return R.attr.progressBarStyle;
        }
        switch (str) {
            case "Normal":
                if (!str.equals("Normal")) {
                    g12.s("ReactNative", "Unknown ProgressBar style: ".concat(str));
                }
                return R.attr.progressBarStyle;
            case "SmallInverse":
                return R.attr.progressBarStyleSmallInverse;
            case "Horizontal":
                return R.attr.progressBarStyleHorizontal;
            case "Inverse":
                return R.attr.progressBarStyleInverse;
            case "LargeInverse":
                return R.attr.progressBarStyleLargeInverse;
            case "Large":
                return R.attr.progressBarStyleLarge;
            case "Small":
                return R.attr.progressBarStyleSmall;
            default:
                g12.s("ReactNative", "Unknown ProgressBar style: ".concat(str));
        }
    }
}
