package defpackage;

import android.graphics.Bitmap;
import android.os.SystemClock;
import android.util.Log;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class f10 implements x36 {
    public static final dy4 y = dy4.a(90, "com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionQuality");
    public static final dy4 z = dy4.b("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionFormat");
    public final c71 x;

    public f10(c71 c71Var) {
        this.x = c71Var;
    }

    public final boolean m(Object obj, File file, hy4 hy4Var) throws Throwable {
        IOException e;
        Throwable th;
        boolean z2;
        Bitmap bitmap = (Bitmap) ((p36) obj).get();
        dy4 dy4Var = z;
        Bitmap.CompressFormat compressFormat = (Bitmap.CompressFormat) hy4Var.c(dy4Var);
        if (compressFormat == null) {
            compressFormat = bitmap.hasAlpha() ? Bitmap.CompressFormat.PNG : Bitmap.CompressFormat.JPEG;
        }
        bitmap.getWidth();
        bitmap.getHeight();
        int i = hx3.b;
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        int iIntValue = ((Integer) hy4Var.c(y)).intValue();
        OutputStream o60Var = null;
        try {
            try {
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    c71 c71Var = this.x;
                    if (c71Var != null) {
                        try {
                            o60Var = new o60(fileOutputStream, c71Var);
                        } catch (IOException e2) {
                            e = e2;
                            o60Var = fileOutputStream;
                            if (Log.isLoggable("BitmapEncoder", 3)) {
                                Log.d("BitmapEncoder", "Failed to encode Bitmap", e);
                            }
                            if (o60Var != null) {
                                try {
                                    o60Var.close();
                                } catch (IOException unused) {
                                }
                            }
                            z2 = false;
                        } catch (Throwable th2) {
                            th = th2;
                            o60Var = fileOutputStream;
                            if (o60Var != null) {
                                try {
                                    o60Var.close();
                                } catch (IOException unused2) {
                                }
                            }
                            throw th;
                        }
                    } else {
                        o60Var = fileOutputStream;
                    }
                    bitmap.compress(compressFormat, iIntValue, o60Var);
                    o60Var.close();
                    try {
                        o60Var.close();
                    } catch (IOException unused3) {
                    }
                    z2 = true;
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (IOException e3) {
                e = e3;
            }
            if (Log.isLoggable("BitmapEncoder", 2)) {
                Log.v("BitmapEncoder", "Compressed with type: " + compressFormat + " of size " + hl0.H(bitmap) + " in " + hx3.a(jElapsedRealtimeNanos) + ", options format: " + hy4Var.c(dy4Var) + ", hasAlpha: " + bitmap.hasAlpha());
            }
            return z2;
        } catch (Throwable th4) {
            throw th4;
        }
    }

    public final int p(hy4 hy4Var) {
        return 2;
    }
}
