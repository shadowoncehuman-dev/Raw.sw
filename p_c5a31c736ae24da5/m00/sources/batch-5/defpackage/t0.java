package defpackage;

import com.github.penfeizhou.animation.io.Reader;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class t0 extends u82 {
    public ByteBuffer x;

    public t0(Reader reader) {
        super(reader);
        this.x = null;
    }

    public final ByteBuffer a() {
        if (this.x == null) {
            int iAvailable = available();
            byte[] bArr = new byte[iAvailable];
            read(bArr, 0, iAvailable);
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(iAvailable);
            this.x = byteBufferAllocateDirect;
            byteBufferAllocateDirect.put(bArr);
        }
        this.x.flip();
        return this.x;
    }
}
