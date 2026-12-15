package com.facebook.imagepipeline.memory;

import android.util.Log;
import defpackage.ak4;
import defpackage.pa4;
import defpackage.un2;
import java.io.Closeable;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class NativeMemoryChunk implements pa4, Closeable {
    public final long x;
    public final int y;
    public boolean z;

    static {
        ak4.t("imagepipeline");
    }

    public NativeMemoryChunk(int i) {
        q58.s(Boolean.valueOf(i > 0));
        this.y = i;
        this.x = nativeAllocate(i);
        this.z = false;
    }

    private static native long nativeAllocate(int i);

    private static native void nativeCopyFromByteArray(long j, byte[] bArr, int i, int i2);

    private static native void nativeCopyToByteArray(long j, byte[] bArr, int i, int i2);

    private static native void nativeFree(long j);

    private static native void nativeMemcpy(long j, long j2, int i);

    private static native byte nativeReadByte(long j);

    @Override // defpackage.pa4
    public final synchronized int B(int i, int i2, int i3, byte[] bArr) {
        int iB;
        q58.w(!isClosed());
        iB = un2.b(i, i3, this.y);
        un2.g(i, bArr.length, i2, iB, this.y);
        nativeCopyToByteArray(this.x + ((long) i), bArr, i2, iB);
        return iB;
    }

    @Override // defpackage.pa4
    public final synchronized int G(int i, int i2, int i3, byte[] bArr) {
        int iB;
        q58.w(!isClosed());
        iB = un2.b(i, i3, this.y);
        un2.g(i, bArr.length, i2, iB, this.y);
        nativeCopyFromByteArray(this.x + ((long) i), bArr, i2, iB);
        return iB;
    }

    @Override // defpackage.pa4
    public final long J() {
        return this.x;
    }

    public final void K(pa4 pa4Var, int i) {
        if (!(pa4Var instanceof NativeMemoryChunk)) {
            p70.s("Cannot copy two incompatible MemoryChunks");
            return;
        }
        q58.w(!isClosed());
        NativeMemoryChunk nativeMemoryChunk = (NativeMemoryChunk) pa4Var;
        q58.w(!nativeMemoryChunk.isClosed());
        un2.g(0, nativeMemoryChunk.y, 0, i, this.y);
        nativeMemcpy(nativeMemoryChunk.x, this.x, i);
    }

    @Override // defpackage.pa4, java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        if (!this.z) {
            this.z = true;
            nativeFree(this.x);
        }
    }

    @Override // defpackage.pa4
    public final int e() {
        return this.y;
    }

    public final void finalize() throws Throwable {
        if (isClosed()) {
            return;
        }
        Log.w("NativeMemoryChunk", "finalize: Chunk " + Integer.toHexString(System.identityHashCode(this)) + " still active. ");
        try {
            close();
        } finally {
            super.finalize();
        }
    }

    @Override // defpackage.pa4
    public final long i() {
        return this.x;
    }

    @Override // defpackage.pa4
    public final synchronized boolean isClosed() {
        return this.z;
    }

    @Override // defpackage.pa4
    public final void p(pa4 pa4Var, int i) {
        if (pa4Var.i() == this.x) {
            Log.w("NativeMemoryChunk", "Copying from NativeMemoryChunk " + Integer.toHexString(System.identityHashCode(this)) + " to NativeMemoryChunk " + Integer.toHexString(System.identityHashCode(pa4Var)) + " which share the same address " + Long.toHexString(this.x));
            q58.s(Boolean.FALSE);
        }
        if (pa4Var.i() < this.x) {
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
        boolean z = true;
        q58.w(!isClosed());
        q58.s(Boolean.valueOf(i >= 0));
        if (i >= this.y) {
            z = false;
        }
        q58.s(Boolean.valueOf(z));
        return nativeReadByte(this.x + ((long) i));
    }

    @Override // defpackage.pa4
    public final ByteBuffer w() {
        return null;
    }
}
