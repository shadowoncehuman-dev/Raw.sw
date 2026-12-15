package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class i61 extends w50 {
    public final hp0 A = new hp0();
    public ByteBuffer B;
    public boolean C;
    public long D;
    public ByteBuffer E;
    public final int F;
    public ue2 z;

    static {
        z54.a("media3.decoder");
    }

    public i61(int i) {
        this.F = i;
    }

    public final void A() {
        ByteBuffer byteBuffer = this.B;
        if (byteBuffer != null) {
            byteBuffer.flip();
        }
        ByteBuffer byteBuffer2 = this.E;
        if (byteBuffer2 != null) {
            byteBuffer2.flip();
        }
    }

    public void x() {
        this.y = 0;
        ByteBuffer byteBuffer = this.B;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
        ByteBuffer byteBuffer2 = this.E;
        if (byteBuffer2 != null) {
            byteBuffer2.clear();
        }
        this.C = false;
    }

    public final ByteBuffer y(int i) {
        int i2 = this.F;
        if (i2 == 1) {
            return ByteBuffer.allocate(i);
        }
        if (i2 == 2) {
            return ByteBuffer.allocateDirect(i);
        }
        ByteBuffer byteBuffer = this.B;
        throw new h61(dr0.f(byteBuffer == null ? 0 : byteBuffer.capacity(), "Buffer too small (", i, " < ", ")"));
    }

    public final void z(int i) {
        ByteBuffer byteBuffer = this.B;
        if (byteBuffer == null) {
            this.B = y(i);
            return;
        }
        int iCapacity = byteBuffer.capacity();
        int iPosition = byteBuffer.position();
        int i2 = i + iPosition;
        if (iCapacity >= i2) {
            this.B = byteBuffer;
            return;
        }
        ByteBuffer byteBufferY = y(i2);
        byteBufferY.order(byteBuffer.order());
        if (iPosition > 0) {
            byteBuffer.flip();
            byteBufferY.put(byteBuffer);
        }
        this.B = byteBufferY;
    }
}
