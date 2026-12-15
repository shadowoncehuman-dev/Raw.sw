package defpackage;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class xw1 extends sw1 {
    public xw1(InputStream inputStream) {
        super(inputStream);
        if (inputStream.markSupported()) {
            ((sw1) this).x.mark(Integer.MAX_VALUE);
        } else {
            p70.s("Cannot create SeekableByteOrderedDataInputStream with stream that does not support mark/reset");
            throw null;
        }
    }

    public final void i(long j) throws IOException {
        int i = ((sw1) this).y;
        if (i > j) {
            ((sw1) this).y = 0;
            ((sw1) this).x.reset();
        } else {
            j -= (long) i;
        }
        e((int) j);
    }

    public xw1(byte[] bArr) {
        super(bArr);
        ((sw1) this).x.mark(Integer.MAX_VALUE);
    }
}
