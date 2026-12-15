package defpackage;

import expo.modules.imagepicker.DefaultTab;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract /* synthetic */ class lb1 {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[DefaultTab.values().length];
        try {
            iArr[DefaultTab.PHOTOS.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[DefaultTab.ALBUMS.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        a = iArr;
    }
}
