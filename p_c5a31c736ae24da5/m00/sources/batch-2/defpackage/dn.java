package defpackage;

import android.media.MediaCodec;
import android.os.Bundle;
import android.os.HandlerThread;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class dn implements j44 {
    public static final ArrayDeque D = new ArrayDeque();
    public static final Object E = new Object();
    public final AtomicReference A;
    public final fp0 B;
    public boolean C;
    public final MediaCodec x;
    public final HandlerThread y;
    public j9 z;

    public dn(MediaCodec mediaCodec, HandlerThread handlerThread) {
        fp0 fp0Var = new fp0();
        this.x = mediaCodec;
        this.y = handlerThread;
        this.B = fp0Var;
        this.A = new AtomicReference();
    }

    public static cn e() {
        ArrayDeque arrayDeque = D;
        synchronized (arrayDeque) {
            try {
                if (arrayDeque.isEmpty()) {
                    return new cn();
                }
                return (cn) arrayDeque.removeFirst();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.j44
    public final void a() {
        RuntimeException runtimeException = (RuntimeException) this.A.getAndSet(null);
        if (runtimeException != null) {
            throw runtimeException;
        }
    }

    @Override // defpackage.j44
    public final void b(int i, hp0 hp0Var, long j, int i2) {
        a();
        cn cnVarE = e();
        cnVarE.a = i;
        cnVarE.b = 0;
        cnVarE.d = j;
        cnVarE.e = i2;
        MediaCodec.CryptoInfo cryptoInfo = cnVarE.c;
        cryptoInfo.numSubSamples = hp0Var.b;
        int[] iArr = (int[]) hp0Var.g;
        int[] iArrCopyOf = cryptoInfo.numBytesOfClearData;
        if (iArr != null) {
            if (iArrCopyOf == null || iArrCopyOf.length < iArr.length) {
                iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
            } else {
                System.arraycopy(iArr, 0, iArrCopyOf, 0, iArr.length);
            }
        }
        cryptoInfo.numBytesOfClearData = iArrCopyOf;
        int[] iArr2 = (int[]) hp0Var.h;
        int[] iArrCopyOf2 = cryptoInfo.numBytesOfEncryptedData;
        if (iArr2 != null) {
            if (iArrCopyOf2 == null || iArrCopyOf2.length < iArr2.length) {
                iArrCopyOf2 = Arrays.copyOf(iArr2, iArr2.length);
            } else {
                System.arraycopy(iArr2, 0, iArrCopyOf2, 0, iArr2.length);
            }
        }
        cryptoInfo.numBytesOfEncryptedData = iArrCopyOf2;
        byte[] bArr = (byte[]) hp0Var.f;
        byte[] bArrCopyOf = cryptoInfo.key;
        if (bArr != null) {
            if (bArrCopyOf == null || bArrCopyOf.length < bArr.length) {
                bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
            } else {
                System.arraycopy(bArr, 0, bArrCopyOf, 0, bArr.length);
            }
        }
        bArrCopyOf.getClass();
        cryptoInfo.key = bArrCopyOf;
        byte[] bArr2 = (byte[]) hp0Var.e;
        byte[] bArrCopyOf2 = cryptoInfo.iv;
        if (bArr2 != null) {
            if (bArrCopyOf2 == null || bArrCopyOf2.length < bArr2.length) {
                bArrCopyOf2 = Arrays.copyOf(bArr2, bArr2.length);
            } else {
                System.arraycopy(bArr2, 0, bArrCopyOf2, 0, bArr2.length);
            }
        }
        bArrCopyOf2.getClass();
        cryptoInfo.iv = bArrCopyOf2;
        cryptoInfo.mode = hp0Var.a;
        cryptoInfo.setPattern(new MediaCodec.CryptoInfo.Pattern(hp0Var.c, hp0Var.d));
        j9 j9Var = this.z;
        String str = sq7.a;
        j9Var.obtainMessage(2, cnVarE).sendToTarget();
    }

    @Override // defpackage.j44
    public final void c(Bundle bundle) {
        a();
        j9 j9Var = this.z;
        String str = sq7.a;
        j9Var.obtainMessage(4, bundle).sendToTarget();
    }

    @Override // defpackage.j44
    public final void d(int i, int i2, long j, int i3) {
        a();
        cn cnVarE = e();
        cnVarE.a = i;
        cnVarE.b = i2;
        cnVarE.d = j;
        cnVarE.e = i3;
        j9 j9Var = this.z;
        String str = sq7.a;
        j9Var.obtainMessage(1, cnVarE).sendToTarget();
    }

    @Override // defpackage.j44
    public final void flush() {
        if (this.C) {
            try {
                j9 j9Var = this.z;
                j9Var.getClass();
                j9Var.removeCallbacksAndMessages(null);
                fp0 fp0Var = this.B;
                synchronized (fp0Var) {
                    fp0Var.b = false;
                }
                j9 j9Var2 = this.z;
                j9Var2.getClass();
                j9Var2.obtainMessage(3).sendToTarget();
                synchronized (fp0Var) {
                    while (!fp0Var.b) {
                        fp0Var.a.getClass();
                        fp0Var.wait();
                    }
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException(e);
            }
        }
    }

    @Override // defpackage.j44
    public final void shutdown() {
        if (this.C) {
            flush();
            this.y.quit();
        }
        this.C = false;
    }

    @Override // defpackage.j44
    public final void start() {
        if (this.C) {
            return;
        }
        HandlerThread handlerThread = this.y;
        handlerThread.start();
        this.z = new j9(this, handlerThread.getLooper(), 1);
        this.C = true;
    }
}
