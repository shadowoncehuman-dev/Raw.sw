package defpackage;

import android.graphics.Bitmap;
import android.util.Log;
import java.nio.ByteBuffer;
import org.aomedia.avif.android.AvifDecoder;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class xu implements t36 {
    public final x10 a;

    public xu(x10 x10Var) {
        xq7.j(x10Var, "Argument must not be null");
        this.a = x10Var;
    }

    public final boolean a(Object obj, hy4 hy4Var) {
        ByteBuffer byteBuffer = (ByteBuffer) obj;
        if (!byteBuffer.isDirect()) {
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(byteBuffer.remaining());
            byteBufferAllocateDirect.put(byteBuffer);
            byteBufferAllocateDirect.flip();
            byteBuffer = byteBufferAllocateDirect;
        }
        return AvifDecoder.isAvifImage(byteBuffer);
    }

    public final /* bridge */ /* synthetic */ p36 b(Object obj, int i, int i2, hy4 hy4Var) {
        return c((ByteBuffer) obj, hy4Var);
    }

    public final p36 c(ByteBuffer byteBuffer, hy4 hy4Var) {
        Bitmap.Config configF;
        if (!byteBuffer.isDirect()) {
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(byteBuffer.remaining());
            byteBufferAllocateDirect.put(byteBuffer);
            byteBufferAllocateDirect.flip();
            byteBuffer = byteBufferAllocateDirect;
        }
        AvifDecoder.Info info = new AvifDecoder.Info();
        if (!AvifDecoder.getInfo(byteBuffer, byteBuffer.remaining(), info)) {
            if (Log.isLoggable("AvifBitmapDecoder", 6)) {
                Log.e("AvifBitmapDecoder", "Requested to decode byte buffer which cannot be handled by AvifDecoder");
            }
            return null;
        }
        if (hy4Var.c(ml1.f) == q51.y) {
            configF = Bitmap.Config.RGB_565;
        } else {
            configF = info.depth == 8 ? Bitmap.Config.ARGB_8888 : jm.f();
        }
        int i = info.width;
        int i2 = info.height;
        x10 x10Var = this.a;
        Bitmap bitmapH = x10Var.h(i, i2, configF);
        if (AvifDecoder.decode(byteBuffer, byteBuffer.remaining(), bitmapH)) {
            return y10.b(x10Var, bitmapH);
        }
        if (Log.isLoggable("AvifBitmapDecoder", 6)) {
            Log.e("AvifBitmapDecoder", "Failed to decode ByteBuffer as Avif.");
        }
        x10Var.g(bitmapH);
        return null;
    }
}
