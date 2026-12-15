package defpackage;

import expo.modules.audio.InterruptionMode;
import expo.modules.audio.RecordingDirectory;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract /* synthetic */ class yo {
    public static final /* synthetic */ int[] a = new int[InterruptionMode.values().length];
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[xo.values().length];
        try {
            iArr[0] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[3] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[1] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[2] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        int[] iArr2 = new int[RecordingDirectory.values().length];
        try {
            iArr2[RecordingDirectory.CACHE.ordinal()] = 1;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr2[RecordingDirectory.DOCUMENT.ordinal()] = 2;
        } catch (NoSuchFieldError unused6) {
        }
        b = iArr2;
    }
}
