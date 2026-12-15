package com.bumptech.glide.load;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public enum ImageHeaderParser$ImageType {
    GIF(true),
    JPEG(false),
    RAW(false),
    PNG_A(true),
    PNG(false),
    WEBP_A(true),
    WEBP(false),
    ANIMATED_WEBP(true),
    AVIF(true),
    ANIMATED_AVIF(true),
    UNKNOWN(false);

    public final boolean x;

    ImageHeaderParser$ImageType(boolean z) {
        this.x = z;
    }

    public boolean hasAlpha() {
        return this.x;
    }

    public boolean isWebp() {
        int i = uz2.a[ordinal()];
        return i == 1 || i == 2 || i == 3;
    }
}
