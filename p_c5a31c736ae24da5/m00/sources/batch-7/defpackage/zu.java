package defpackage;

import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class zu implements t36 {
    public final /* synthetic */ int a = 1;
    public final ArrayList b;
    public final c71 c;
    public final t36 d;

    public zu(ArrayList arrayList, xu xuVar, c71 c71Var) {
        this.b = arrayList;
        this.d = xuVar;
        xq7.j(c71Var, "Argument must not be null");
        this.c = c71Var;
    }

    public final boolean a(Object obj, hy4 hy4Var) {
        int i = this.a;
        c71 c71Var = this.c;
        ArrayList arrayList = this.b;
        switch (i) {
            case 0:
                ImageHeaderParser.ImageType imageTypeF = t78.F(arrayList, (InputStream) obj, c71Var);
                return imageTypeF.equals(ImageHeaderParser.ImageType.AVIF) || imageTypeF.equals(ImageHeaderParser.ImageType.ANIMATED_AVIF);
            default:
                return !((Boolean) hy4Var.c(ln2.b)).booleanValue() && t78.F(arrayList, (InputStream) obj, c71Var) == ImageHeaderParser.ImageType.GIF;
        }
    }

    public final p36 b(Object obj, int i, int i2, hy4 hy4Var) {
        byte[] byteArray;
        int i3 = this.a;
        t36 t36Var = this.d;
        switch (i3) {
            case 0:
                return ((xu) t36Var).c(k80.b((InputStream) obj), hy4Var);
            default:
                InputStream inputStream = (InputStream) obj;
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(16384);
                try {
                    byte[] bArr = new byte[16384];
                    while (true) {
                        int i4 = inputStream.read(bArr);
                        if (i4 != -1) {
                            byteArrayOutputStream.write(bArr, 0, i4);
                        } else {
                            byteArrayOutputStream.flush();
                            byteArray = byteArrayOutputStream.toByteArray();
                        }
                        if (byteArray == null) {
                            return null;
                        }
                        return ((h80) t36Var).b(ByteBuffer.wrap(byteArray), i, i2, hy4Var);
                    }
                } catch (IOException e) {
                    if (Log.isLoggable("StreamGifDecoder", 5)) {
                        Log.w("StreamGifDecoder", "Error reading data from stream", e);
                    }
                    byteArray = null;
                }
                break;
        }
    }

    public zu(ArrayList arrayList, h80 h80Var, c71 c71Var) {
        this.b = arrayList;
        this.d = h80Var;
        this.c = c71Var;
    }
}
