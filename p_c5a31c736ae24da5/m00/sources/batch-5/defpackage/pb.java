package defpackage;

import android.os.Build;
import com.bumptech.glide.load.ImageHeaderParser;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class pb implements t36 {
    public final /* synthetic */ int a;
    public final s58 b;

    public /* synthetic */ pb(s58 s58Var, int i) {
        this.a = i;
        this.b = s58Var;
    }

    public final boolean a(Object obj, hy4 hy4Var) {
        int i = this.a;
        s58 s58Var = this.b;
        switch (i) {
            case 0:
                ImageHeaderParser.ImageType imageTypeE = t78.E((ByteBuffer) obj, (ArrayList) s58Var.y);
                if (imageTypeE != ImageHeaderParser.ImageType.ANIMATED_WEBP) {
                    return Build.VERSION.SDK_INT >= 31 && imageTypeE == ImageHeaderParser.ImageType.ANIMATED_AVIF;
                }
                return true;
            default:
                ImageHeaderParser.ImageType imageTypeF = t78.F((ArrayList) s58Var.y, (InputStream) obj, (c71) s58Var.z);
                if (imageTypeF != ImageHeaderParser.ImageType.ANIMATED_WEBP) {
                    return Build.VERSION.SDK_INT >= 31 && imageTypeF == ImageHeaderParser.ImageType.ANIMATED_AVIF;
                }
                return true;
        }
    }

    public final p36 b(Object obj, int i, int i2, hy4 hy4Var) {
        switch (this.a) {
            case 0:
                return s58.d(l10.h((ByteBuffer) obj), i, i2, hy4Var);
            default:
                return s58.d(l10.h(k80.b((InputStream) obj)), i, i2, hy4Var);
        }
    }
}
