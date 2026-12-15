package defpackage;

import android.graphics.Typeface;
import android.graphics.fonts.Font;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ld2 implements md2 {
    public final File a;

    public ld2(File file) {
        this.a = file;
    }

    @Override // defpackage.md2
    public final Typeface b() {
        Typeface typefaceCreateFromFile = Typeface.createFromFile(this.a);
        typefaceCreateFromFile.getClass();
        return typefaceCreateFromFile;
    }

    @Override // defpackage.md2
    public final Font.Builder c() {
        l16.B();
        return jd2.g(this.a);
    }

    @Override // defpackage.md2
    public final ByteBuffer d() throws IOException {
        FileInputStream fileInputStream = new FileInputStream(this.a);
        try {
            MappedByteBuffer map = fileInputStream.getChannel().map(FileChannel.MapMode.READ_ONLY, 0L, fileInputStream.getChannel().size());
            fileInputStream.close();
            int[] iArr = pd2.a;
            map.getClass();
            ByteBuffer byteBufferOrder = map.duplicate().order(ByteOrder.BIG_ENDIAN);
            if (byteBufferOrder.limit() >= 12) {
                try {
                    if (pd2.a(byteBufferOrder) != null) {
                        return map;
                    }
                } catch (IndexOutOfBoundsException unused) {
                    return map;
                }
            }
            return null;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                qj8.f(fileInputStream, th);
                throw th2;
            }
        }
    }
}
