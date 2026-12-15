package com.facebook.soloader;

import android.os.Trace;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class Api18TraceUtils {
    public static void a(String str, String str2, String str3) {
        String strI = bv0.i(str, str2, str3);
        if (strI.length() > 127 && str2 != null) {
            int length = (127 - str.length()) - str3.length();
            StringBuilder sbM = bv0.m(str);
            sbM.append(str2.substring(0, length));
            sbM.append(str3);
            strI = sbM.toString();
        }
        Trace.beginSection(strI);
    }
}
