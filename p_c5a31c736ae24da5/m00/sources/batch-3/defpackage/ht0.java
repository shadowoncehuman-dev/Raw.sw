package defpackage;

import expo.modules.sharing.ContentType;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ht0 {
    public static ContentType a(String str) {
        if (m17.j0(str, "text/html", false) || m17.j0(str, "application/xhtml+xml", false)) {
            return ContentType.Website;
        }
        if (u17.h0(str, "image/", false)) {
            return ContentType.Image;
        }
        if (u17.h0(str, "video/", false)) {
            return ContentType.Video;
        }
        if (u17.h0(str, "audio/", false)) {
            return ContentType.Audio;
        }
        return u17.h0(str, "text/", false) ? ContentType.Text : ContentType.File;
    }
}
