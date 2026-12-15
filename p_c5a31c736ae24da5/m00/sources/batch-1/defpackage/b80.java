package defpackage;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class b80 implements k91, cy4 {
    public final ByteBuffer x;

    public b80(ByteBuffer byteBuffer, int i) {
        switch (i) {
            case 1:
                this.x = byteBuffer;
                byteBuffer.order(ByteOrder.BIG_ENDIAN);
                break;
            default:
                this.x = byteBuffer;
                break;
        }
    }

    @Override // defpackage.cy4
    public void b(byte[] bArr, Object obj, MessageDigest messageDigest) {
        Integer num = (Integer) obj;
        if (num == null) {
            return;
        }
        messageDigest.update(bArr);
        synchronized (this.x) {
            this.x.position(0);
            messageDigest.update(this.x.putInt(num.intValue()).array());
        }
    }

    @Override // defpackage.k91
    public int n() {
        return v() | (v() << 8);
    }

    @Override // defpackage.k91
    public long skip(long j) {
        ByteBuffer byteBuffer = this.x;
        int iMin = (int) Math.min(byteBuffer.remaining(), j);
        byteBuffer.position(byteBuffer.position() + iMin);
        return iMin;
    }

    @Override // defpackage.k91
    public int u(byte[] bArr, int i) {
        ByteBuffer byteBuffer = this.x;
        int iMin = Math.min(i, byteBuffer.remaining());
        if (iMin == 0) {
            return -1;
        }
        byteBuffer.get(bArr, 0, iMin);
        return iMin;
    }

    @Override // defpackage.k91
    public short v() throws j91 {
        ByteBuffer byteBuffer = this.x;
        if (byteBuffer.remaining() >= 1) {
            return (short) (byteBuffer.get() & 255);
        }
        throw new j91();
    }

    public b80() {
        this.x = ByteBuffer.allocate(4);
    }
}
