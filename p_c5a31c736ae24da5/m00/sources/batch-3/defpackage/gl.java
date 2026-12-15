package defpackage;

import android.os.SharedMemory;
import android.system.ErrnoException;
import android.util.Log;
import java.io.Closeable;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class gl implements pa4, Closeable {
    public SharedMemory x;
    public ByteBuffer y;
    public final long z;

    public gl(int i) {
        q58.s(Boolean.valueOf(i > 0));
        try {
            SharedMemory sharedMemoryCreate = SharedMemory.create("AshmemMemoryChunk", i);
            this.x = sharedMemoryCreate;
            this.y = sharedMemoryCreate.mapReadWrite();
            this.z = System.identityHashCode(this);
        } catch (ErrnoException e) {
            a66.h("Fail to create AshmemMemory", e);
            throw null;
        }
    }

    public final synchronized int B(int i, int i2, int i3, byte[] bArr) {
        int iB;
        this.y.getClass();
        iB = un2.b(i, i3, e());
        un2.g(i, bArr.length, i2, iB, e());
        this.y.position(i);
        this.y.get(bArr, i2, iB);
        return iB;
    }

    public final synchronized int G(int i, int i2, int i3, byte[] bArr) {
        int iB;
        this.y.getClass();
        iB = un2.b(i, i3, e());
        un2.g(i, bArr.length, i2, iB, e());
        this.y.position(i);
        this.y.put(bArr, i2, iB);
        return iB;
    }

    public final long J() {
        throw new UnsupportedOperationException("Cannot get the pointer of an  AshmemMemoryChunk");
    }

    public final void K(pa4 pa4Var, int i) {
        if (!(pa4Var instanceof gl)) {
            p70.s("Cannot copy two incompatible MemoryChunks");
            return;
        }
        q58.w(!isClosed());
        gl glVar = (gl) pa4Var;
        q58.w(!glVar.isClosed());
        this.y.getClass();
        glVar.y.getClass();
        un2.g(0, glVar.e(), 0, i, e());
        this.y.position(0);
        glVar.y.position(0);
        byte[] bArr = new byte[i];
        this.y.get(bArr, 0, i);
        glVar.y.put(bArr, 0, i);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        try {
            if (!isClosed()) {
                SharedMemory sharedMemory = this.x;
                if (sharedMemory != null) {
                    sharedMemory.close();
                }
                ByteBuffer byteBuffer = this.y;
                if (byteBuffer != null) {
                    SharedMemory.unmap(byteBuffer);
                }
                this.y = null;
                this.x = null;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final int e() {
        this.x.getClass();
        return this.x.getSize();
    }

    public final long i() {
        return this.z;
    }

    public final synchronized boolean isClosed() {
        return this.y == null || this.x == null;
    }

    public final void p(pa4 pa4Var, int i) {
        if (pa4Var.i() == this.z) {
            Log.w("AshmemMemoryChunk", "Copying from AshmemMemoryChunk " + Long.toHexString(this.z) + " to AshmemMemoryChunk " + Long.toHexString(pa4Var.i()) + " which are the same ");
            q58.s(Boolean.FALSE);
        }
        if (pa4Var.i() < this.z) {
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

    public final synchronized byte q(int i) {
        boolean z = true;
        q58.w(!isClosed());
        q58.s(Boolean.valueOf(i >= 0));
        if (i >= e()) {
            z = false;
        }
        q58.s(Boolean.valueOf(z));
        this.y.getClass();
        return this.y.get(i);
    }

    public final ByteBuffer w() {
        return this.y;
    }
}
