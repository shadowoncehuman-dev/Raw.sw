package defpackage;

import expo.modules.sharing.ShareType;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ln6 {
    public static ShareType a(String str) {
        if (u17.h0(str, "image/", false)) {
            return ShareType.Image;
        }
        if (u17.h0(str, "video/", false)) {
            return ShareType.Video;
        }
        return u17.h0(str, "audio/", false) ? ShareType.Audio : ShareType.File;
    }
}
