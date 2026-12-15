package defpackage;

import com.bumptech.glide.load.ImageHeaderParser;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class zw1 implements vz2 {
    public final ImageHeaderParser.ImageType a(ByteBuffer byteBuffer) {
        return ImageHeaderParser.ImageType.UNKNOWN;
    }

    public final boolean b(ByteBuffer byteBuffer, c71 c71Var) {
        return false;
    }

    public final int c(InputStream inputStream, c71 c71Var) {
        int iD = new yw1(inputStream).d(1, "Orientation");
        if (iD == 0) {
            return -1;
        }
        return iD;
    }

    public final int d(ByteBuffer byteBuffer, c71 c71Var) {
        AtomicReference atomicReference = k80.a;
        return c(new j80(byteBuffer), c71Var);
    }

    public final ImageHeaderParser.ImageType e(InputStream inputStream) {
        return ImageHeaderParser.ImageType.UNKNOWN;
    }

    public final boolean f(InputStream inputStream, c71 c71Var) {
        return false;
    }
}
