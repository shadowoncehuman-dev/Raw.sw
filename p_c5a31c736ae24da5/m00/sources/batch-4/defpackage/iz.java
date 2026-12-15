package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class iz extends i61 {
    public long G;
    public int H;
    public int I;

    public final boolean B(i61 i61Var) {
        ByteBuffer byteBuffer;
        t78.g(!i61Var.i(1073741824));
        t78.g(!i61Var.i(268435456));
        t78.g(!i61Var.i(4));
        if (C()) {
            if (this.H >= this.I) {
                return false;
            }
            ByteBuffer byteBuffer2 = i61Var.B;
            if (byteBuffer2 != null && (byteBuffer = ((i61) this).B) != null) {
                if (byteBuffer2.remaining() + byteBuffer.position() > 3072000) {
                    return false;
                }
            }
        }
        int i = this.H;
        this.H = i + 1;
        if (i == 0) {
            ((i61) this).D = i61Var.D;
            if (i61Var.i(1)) {
                ((w50) this).y = 1;
            }
        }
        ByteBuffer byteBuffer3 = i61Var.B;
        if (byteBuffer3 != null) {
            z(byteBuffer3.remaining());
            ((i61) this).B.put(byteBuffer3);
        }
        this.G = i61Var.D;
        return true;
    }

    public final boolean C() {
        return this.H > 0;
    }

    public final void x() {
        super.x();
        this.H = 0;
    }
}
