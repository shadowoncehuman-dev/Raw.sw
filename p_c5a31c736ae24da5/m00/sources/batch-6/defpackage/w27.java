package defpackage;

import expo.modules.video.records.SubtitleTrack;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class w27 {
    public static SubtitleTrack a(ue2 ue2Var) {
        String str;
        String str2;
        if (ue2Var == null || (str = ue2Var.a) == null || (str2 = ue2Var.d) == null) {
            return null;
        }
        String displayLanguage = new Locale(str2).getDisplayLanguage();
        String str3 = ue2Var.b;
        int i = ue2Var.e;
        boolean z = false;
        if ((i & 1) != 0) {
            z = true;
        }
        return new SubtitleTrack(str, str2, displayLanguage, str3, z, (i & 4) != 0);
    }
}
