package defpackage;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.util.Log;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class m10 implements t36 {
    public final /* synthetic */ int a;
    public final Object b;

    public m10(int i) {
        this.a = i;
        switch (i) {
            case 1:
                this.b = new d80(2);
                break;
            default:
                this.b = new lp1(15);
                break;
        }
    }

    public final boolean a(Object obj, hy4 hy4Var) {
        switch (this.a) {
            case 0:
                l10.r(obj);
                return true;
            case 1:
                ((ByteBuffer) obj).getClass();
                hy4Var.getClass();
                return true;
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                return true;
            default:
                InputStream inputStream = (InputStream) obj;
                if (!((Boolean) hy4Var.c(zb.b)).booleanValue() && q40.v(new r3(inputStream))) {
                    return true;
                }
                if (!((Boolean) hy4Var.c(zb.c)).booleanValue() && x78.v(new r3(inputStream))) {
                    return true;
                }
                if (((Boolean) hy4Var.c(zb.a)).booleanValue() || !t78.J(new r3(inputStream))) {
                    return !((Boolean) hy4Var.c(zb.e)).booleanValue() && zj4.t(new r3(inputStream));
                }
                return true;
        }
    }

    public final p36 b(Object obj, int i, int i2, hy4 hy4Var) {
        byte[] byteArray;
        int i3 = this.a;
        Object obj2 = this.b;
        switch (i3) {
            case 0:
                return c(l5.c(obj), i, i2, hy4Var);
            case 1:
                ByteBuffer byteBuffer = (ByteBuffer) obj;
                byteBuffer.getClass();
                hy4Var.getClass();
                AtomicReference atomicReference = k80.a;
                return ((d80) obj2).c(new j80(byteBuffer), i, i2, hy4Var);
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                return y10.b((x10) obj2, ((sy6) obj).b());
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
                        return ((d80) obj2).b(ByteBuffer.wrap(byteArray), i, i2, hy4Var);
                    }
                } catch (IOException unused) {
                    byteArray = null;
                }
                break;
        }
    }

    public y10 c(ImageDecoder.Source source, int i, int i2, hy4 hy4Var) throws IOException {
        Bitmap bitmapDecodeBitmap = ImageDecoder.decodeBitmap(source, new la1(i, i2, hy4Var));
        if (Log.isLoggable("BitmapImageDecoder", 2)) {
            Log.v("BitmapImageDecoder", "Decoded [" + bitmapDecodeBitmap.getWidth() + "x" + bitmapDecodeBitmap.getHeight() + "] for [" + i + "x" + i2 + "]");
        }
        return new y10((lp1) this.b, bitmapDecodeBitmap);
    }

    public /* synthetic */ m10(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }
}
