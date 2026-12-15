package defpackage;

import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class jy7 extends ByteArrayOutputStream {
    public jy7(byte[] bArr) {
        super(0);
        ((ByteArrayOutputStream) this).buf = bArr;
    }

    public final ByteBuffer e(int i) {
        byte[] bArr = ((ByteArrayOutputStream) this).buf;
        if (bArr.length < i) {
            int length = bArr.length << 1;
            if (length - i < 0) {
                length = i;
            }
            if (length - 2147483639 > 0) {
                if (i < 0) {
                    throw new OutOfMemoryError();
                }
                length = i > 2147483639 ? Integer.MAX_VALUE : 2147483639;
            }
            ((ByteArrayOutputStream) this).buf = Arrays.copyOf(bArr, length);
        }
        return ByteBuffer.wrap(((ByteArrayOutputStream) this).buf);
    }

    public final byte[] i() {
        return ((ByteArrayOutputStream) this).buf;
    }

    public final void p(int i) {
        ((ByteArrayOutputStream) this).count = i;
    }
}
