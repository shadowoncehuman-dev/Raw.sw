package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class is6 extends js6 {
    public static is6 a(String str, Context context, ks6[] ks6VarArr) {
        StringBuilder sbN = bv0.n("couldn't find DSO to load: ", str, "\n\texisting SO sources: ");
        for (int i = 0; i < ks6VarArr.length; i++) {
            sbN.append("\n\t\tSoSource ");
            sbN.append(i);
            sbN.append(": ");
            sbN.append(ks6VarArr[i].toString());
        }
        if (context != null) {
            sbN.append("\n\tNative lib dir: ");
            sbN.append(context.getApplicationInfo().nativeLibraryDir);
            sbN.append("\n");
        }
        return new is6(str, sbN.toString());
    }
}
