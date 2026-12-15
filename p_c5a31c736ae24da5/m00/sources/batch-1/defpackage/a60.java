package defpackage;

import android.util.Log;
import java.io.Closeable;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a60 implements pa4, Closeable {
    public final int x;
    public ByteBuffer y;
    public final long z = System.identityHashCode(this);

    public a60(int i) {
        this.x = i;
        this.y = ByteBuffer.allocateDirect(i);
    }

    @Override // defpackage.pa4
    public final synchronized int B(int i, int i2, int i3, byte[] bArr) {
        int iB;
        if (isClosed()) {
            throw new IllegalStateException("Check failed.");
        }
        if (w() == null) {
            throw new IllegalStateException("Required value was null.");
        }
        iB = un2.b(i, i3, this.x);
        un2.g(i, bArr.length, i2, iB, this.x);
        ByteBuffer byteBufferW = w();
        byteBufferW.getClass();
        byteBufferW.position(i);
        ByteBuffer byteBufferW2 = w();
        byteBufferW2.getClass();
        byteBufferW2.get(bArr, i2, iB);
        return iB;
    }

    @Override // defpackage.pa4
    public final synchronized int G(int i, int i2, int i3, byte[] bArr) {
        int iB;
        if (isClosed()) {
            throw new IllegalStateException("Check failed.");
        }
        if (w() == null) {
            throw new IllegalStateException("Required value was null.");
        }
        iB = un2.b(i, i3, this.x);
        un2.g(i, bArr.length, i2, iB, this.x);
        ByteBuffer byteBufferW = w();
        byteBufferW.getClass();
        byteBufferW.position(i);
        ByteBuffer byteBufferW2 = w();
        byteBufferW2.getClass();
        byteBufferW2.put(bArr, i2, iB);
        return iB;
    }

    @Override // defpackage.pa4
    public final long J() {
        throw new UnsupportedOperationException("Cannot get the pointer of a BufferMemoryChunk");
    }

    public final void K(pa4 pa4Var, int i) {
        if (!(pa4Var instanceof a60)) {
            p70.s("Cannot copy two incompatible MemoryChunks");
            return;
        }
        if (isClosed()) {
            a66.m("Check failed.");
            return;
        }
        a60 a60Var = (a60) pa4Var;
        if (a60Var.isClosed()) {
            a66.m("Check failed.");
            return;
        }
        if (w() == null) {
            a66.m("Required value was null.");
            return;
        }
        un2.g(0, a60Var.x, 0, i, this.x);
        ByteBuffer byteBufferW = w();
        byteBufferW.getClass();
        byteBufferW.position(0);
        ByteBuffer byteBufferW2 = a60Var.w();
        if (byteBufferW2 == null) {
            a66.m("Required value was null.");
            return;
        }
        byteBufferW2.position(0);
        byte[] bArr = new byte[i];
        ByteBuffer byteBufferW3 = w();
        byteBufferW3.getClass();
        byteBufferW3.get(bArr, 0, i);
        byteBufferW2.put(bArr, 0, i);
    }

    @Override // defpackage.pa4, java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        this.y = null;
    }

    @Override // defpackage.pa4
    public final int e() {
        return this.x;
    }

    @Override // defpackage.pa4
    public final long i() {
        return this.z;
    }

    @Override // defpackage.pa4
    public final synchronized boolean isClosed() {
        return w() == null;
    }

    @Override // defpackage.pa4
    public final void p(pa4 pa4Var, int i) {
        long jI = pa4Var.i();
        long j = this.z;
        if (jI == j) {
            Log.w("BufferMemoryChunk", dr0.k("Copying from BufferMemoryChunk ", Long.toHexString(j), " to BufferMemoryChunk ", Long.toHexString(pa4Var.i()), " which are the same "));
            p70.s("Failed requirement.");
        } else if (pa4Var.i() < this.z) {
            synchronized (pa4Var) {
                synchronized (this) {
                    K(pa4Var, i);
                }
            }
        } else {
            synchronized (this) {
                synchronized (pa4Var) {
                    K(pa4Var, i);
                }
            }
        }
    }

    @Override // defpackage.pa4
    public final synchronized byte q(int i) {
        ByteBuffer byteBufferW;
        if (isClosed()) {
            throw new IllegalStateException("Check failed.");
        }
        if (i < 0) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (i >= this.x) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (w() == null) {
            throw new IllegalStateException("Required value was null.");
        }
        byteBufferW = w();
        byteBufferW.getClass();
        return byteBufferW.get(i);
    }

    @Override // defpackage.pa4
    public final synchronized ByteBuffer w() {
        return this.y;
    }
}
