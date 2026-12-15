package defpackage;

import expo.modules.video.enums.VideoChangeFrameRateStrategy;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract /* synthetic */ class ot7 {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[VideoChangeFrameRateStrategy.values().length];
        try {
            iArr[VideoChangeFrameRateStrategy.OFF.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[VideoChangeFrameRateStrategy.ONLY_IF_SEAMLESS.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        a = iArr;
    }
}
