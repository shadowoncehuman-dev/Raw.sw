package defpackage;

import java.io.OutputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class lv5 implements p60 {
    public final yq6 x;
    public final v50 y;
    public boolean z;

    public lv5(yq6 yq6Var) {
        yq6Var.getClass();
        this.x = yq6Var;
        this.y = new v50();
    }

    @Override // defpackage.p60
    public final long D(at6 at6Var) {
        at6Var.getClass();
        long j = 0;
        while (true) {
            long j2 = at6Var.read(this.y, 8192L);
            if (j2 == -1) {
                return j;
            }
            j += j2;
            L();
        }
    }

    @Override // defpackage.p60
    public final p60 L() {
        if (this.z) {
            a66.m("closed");
            return null;
        }
        v50 v50Var = this.y;
        long jP = v50Var.p();
        if (jP > 0) {
            this.x.write(v50Var, jP);
        }
        return this;
    }

    @Override // defpackage.p60
    public final p60 T(String str) {
        str.getClass();
        if (this.z) {
            a66.m("closed");
            return null;
        }
        this.y.L0(str);
        L();
        return this;
    }

    @Override // defpackage.p60
    public final p60 c0(long j) {
        if (this.z) {
            a66.m("closed");
            return null;
        }
        this.y.H0(j);
        L();
        return this;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() {
        yq6 yq6Var = this.x;
        if (this.z) {
            return;
        }
        v50 v50Var = this.y;
        long j = v50Var.y;
        if (j > 0) {
            yq6Var.write(v50Var, j);
        }
        Throwable th = null;
        try {
            yq6Var.close();
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        this.z = true;
        if (th != null) {
            throw th;
        }
    }

    @Override // defpackage.p60
    public final v50 f() {
        return this.y;
    }

    @Override // defpackage.p60, java.io.Flushable
    public final void flush() {
        if (this.z) {
            a66.m("closed");
            return;
        }
        v50 v50Var = this.y;
        long j = v50Var.y;
        yq6 yq6Var = this.x;
        if (j > 0) {
            yq6Var.write(v50Var, j);
        }
        yq6Var.flush();
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.z;
    }

    @Override // defpackage.p60
    public final p60 s0(x80 x80Var) {
        x80Var.getClass();
        if (this.z) {
            a66.m("closed");
            return null;
        }
        this.y.E0(x80Var);
        L();
        return this;
    }

    public final nb7 timeout() {
        return this.x.timeout();
    }

    public final String toString() {
        return "buffer(" + this.x + ')';
    }

    @Override // defpackage.p60
    public final p60 v() {
        if (this.z) {
            a66.m("closed");
            return null;
        }
        v50 v50Var = this.y;
        long j = v50Var.y;
        if (j > 0) {
            this.x.write(v50Var, j);
        }
        return this;
    }

    @Override // defpackage.p60
    public final p60 write(byte[] bArr) {
        bArr.getClass();
        if (this.z) {
            a66.m("closed");
            return null;
        }
        this.y.m29write(bArr, 0, bArr.length);
        L();
        return this;
    }

    @Override // defpackage.p60
    public final p60 writeByte(int i) {
        if (this.z) {
            a66.m("closed");
            return null;
        }
        this.y.F0(i);
        L();
        return this;
    }

    @Override // defpackage.p60
    public final p60 writeInt(int i) {
        if (this.z) {
            a66.m("closed");
            return null;
        }
        this.y.I0(i);
        L();
        return this;
    }

    @Override // defpackage.p60
    public final p60 writeShort(int i) {
        if (this.z) {
            a66.m("closed");
            return null;
        }
        this.y.J0(i);
        L();
        return this;
    }

    @Override // defpackage.p60
    public final p60 y0(long j) {
        if (this.z) {
            a66.m("closed");
            return null;
        }
        this.y.G0(j);
        L();
        return this;
    }

    @Override // defpackage.p60
    public final OutputStream z0() {
        return new u50(this, 1);
    }

    public final void write(v50 v50Var, long j) {
        v50Var.getClass();
        if (!this.z) {
            this.y.write(v50Var, j);
            L();
        } else {
            a66.m("closed");
        }
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        if (!this.z) {
            int iWrite = this.y.write(byteBuffer);
            L();
            return iWrite;
        }
        a66.m("closed");
        return 0;
    }

    @Override // defpackage.p60
    public final p60 write(byte[] bArr, int i, int i2) {
        bArr.getClass();
        if (!this.z) {
            this.y.m29write(bArr, i, i2);
            L();
            return this;
        }
        a66.m("closed");
        return null;
    }
}
