package defpackage;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class hz2 {
    public static final hz2 c;
    public final Bitmap.Config a;
    public final Bitmap.Config b;

    static {
        be1 be1Var = new be1(17, false);
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        be1Var.y = config;
        be1Var.z = config;
        c = new hz2(be1Var);
    }

    public hz2(be1 be1Var) {
        this.a = (Bitmap.Config) be1Var.y;
        this.b = (Bitmap.Config) be1Var.z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || hz2.class != obj.getClass()) {
            return false;
        }
        hz2 hz2Var = (hz2) obj;
        return this.a == hz2Var.a && this.b == hz2Var.b;
    }

    public final int hashCode() {
        int iOrdinal = (this.a.ordinal() - 552645669) * 31;
        Bitmap.Config config = this.b;
        return (iOrdinal + (config != null ? config.ordinal() : 0)) * 923521;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ImageDecodeOptions{");
        t58 t58VarE0 = hl0.e0(this);
        t58VarE0.k(100, "minDecodeIntervalMs");
        t58VarE0.k(Integer.MAX_VALUE, "maxDimensionPx");
        t58VarE0.m("decodePreviewFrame", false);
        t58VarE0.m("useLastFrameForPreview", false);
        t58VarE0.m("useEncodedImageForPreview", false);
        t58VarE0.m("decodeAllFrames", false);
        t58VarE0.m("forceStaticImage", false);
        t58VarE0.p(this.a.name(), "bitmapConfigName");
        t58VarE0.p(this.b.name(), "animatedBitmapConfigName");
        t58VarE0.p(null, "customImageDecoder");
        t58VarE0.p(null, "bitmapTransformation");
        t58VarE0.p(null, "intermediateImageBitmapTransformation");
        t58VarE0.p(null, "colorSpace");
        return bv0.j(sb, t58VarE0.toString(), "}");
    }
}
