package defpackage;

import com.bumptech.glide.load.ImageHeaderParser;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public interface vz2 {
    ImageHeaderParser.ImageType a(ByteBuffer byteBuffer);

    boolean b(ByteBuffer byteBuffer, c71 c71Var);

    int c(InputStream inputStream, c71 c71Var);

    int d(ByteBuffer byteBuffer, c71 c71Var);

    ImageHeaderParser.ImageType e(InputStream inputStream);

    boolean f(InputStream inputStream, c71 c71Var);
}
