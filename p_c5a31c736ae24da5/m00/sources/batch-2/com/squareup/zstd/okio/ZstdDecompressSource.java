package com.squareup.zstd.okio;

import com.squareup.zstd.Zstd;
import com.squareup.zstd.ZstdDecompressor;
import defpackage.dr0;
import java.io.EOFException;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000f\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\nJ\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001c\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0019R\u0016\u0010\u001d\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010 \u001a\u00020\u001f8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b \u0010!¨\u0006\""}, d2 = {"Lcom/squareup/zstd/okio/ZstdDecompressSource;", "Lat6;", "Lq60;", "source", "Lcom/squareup/zstd/ZstdDecompressor;", "decompressor", "<init>", "(Lq60;Lcom/squareup/zstd/ZstdDecompressor;)V", "", "refillIfNecessary", "()V", "Lv50;", "sink", "", "byteCount", "read", "(Lv50;J)J", "close", "Lnb7;", "timeout", "()Lnb7;", "Lq60;", "Lcom/squareup/zstd/ZstdDecompressor;", "Ls50;", "inputCursor", "Ls50;", "outputBuffer", "Lv50;", "outputCursor", "lastDecompressResult", "J", "", "closed", "Z", "zstd-kmp-okio_release"},
    k = 1, mv = {2, 2, 0}, xi = 48)
public final class ZstdDecompressSource implements at6 {
    public boolean closed;
    private final ZstdDecompressor decompressor;
    private final s50 inputCursor;
    private long lastDecompressResult;
    private final v50 outputBuffer;
    private final s50 outputCursor;
    public final q60 source;

    public ZstdDecompressSource(q60 q60Var, ZstdDecompressor zstdDecompressor) {
        q60Var.getClass();
        zstdDecompressor.getClass();
        this.source = q60Var;
        this.decompressor = zstdDecompressor;
        this.inputCursor = new s50();
        this.outputBuffer = new v50();
        this.outputCursor = new s50();
    }

    private final void refillIfNecessary() throws Throwable {
        Throwable th;
        Throwable th2;
        while (this.outputBuffer.F()) {
            long jDecompressStream = 0;
            if (!this.source.f0(1L)) {
                if (this.lastDecompressResult != 0) {
                    throw new EOFException("EOF before end of stream");
                }
                return;
            }
            s50 s50VarK = this.outputBuffer.K(this.outputCursor);
            try {
                long j = this.outputBuffer.y;
                s50VarK.e();
                v50 v50VarF = this.source.f();
                s50 s50Var = this.inputCursor;
                v50VarF.getClass();
                s50Var.getClass();
                byte[] bArr = g.a;
                if (s50Var == vv.b) {
                    s50Var = new s50();
                }
                if (s50Var.x != null) {
                    throw new IllegalStateException("already attached to a buffer");
                }
                s50Var.x = v50VarF;
                s50Var.y = false;
                th = null;
                try {
                    s50Var.i();
                    ZstdDecompressor zstdDecompressor = this.decompressor;
                    byte[] bArr2 = s50VarK.B;
                    bArr2.getClass();
                    int i = s50VarK.D;
                    int i2 = s50VarK.C;
                    byte[] bArr3 = s50Var.B;
                    bArr3.getClass();
                    jDecompressStream = zstdDecompressor.decompressStream(bArr2, i, i2, bArr3, s50Var.D, s50Var.C);
                    try {
                        s50Var.close();
                        th2 = null;
                    } catch (Throwable th3) {
                        th2 = th3;
                    }
                } catch (Throwable th4) {
                    try {
                        s50Var.close();
                    } catch (Throwable th5) {
                        hl0.d(th4, th5);
                    }
                    th2 = th4;
                }
                if (th2 != null) {
                    throw th2;
                }
                this.source.skip(this.decompressor.inputBytesProcessed);
                s50VarK.p(j + ((long) this.decompressor.outputBytesProcessed));
                try {
                    s50VarK.close();
                } catch (Throwable th6) {
                    th = th6;
                }
            } catch (Throwable th7) {
                th = th7;
                try {
                    s50VarK.close();
                } catch (Throwable th8) {
                    hl0.d(th, th8);
                }
            }
            if (th != null) {
                throw th;
            }
            this.lastDecompressResult = jDecompressStream;
            String errorName = Zstd.getErrorName(jDecompressStream);
            if (errorName != null) {
                c82.l("zstd decompress failed: ".concat(errorName));
                return;
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        Throwable th;
        if (this.closed) {
            return;
        }
        this.closed = true;
        this.outputBuffer.e();
        q60 q60Var = this.source;
        try {
            th = null;
            j93.e(this.decompressor, null);
            if (q60Var != null) {
                try {
                    q60Var.close();
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            if (q60Var != null) {
                try {
                    q60Var.close();
                } catch (Throwable th4) {
                    hl0.d(th, th4);
                }
            }
        }
        if (th != null) {
            throw th;
        }
    }

    public long read(v50 sink, long byteCount) throws Throwable {
        sink.getClass();
        if (byteCount < 0) {
            p70.q(dr0.g(byteCount, "byteCount < 0: "));
            return 0L;
        }
        if (this.closed) {
            a66.m("closed");
            return 0L;
        }
        if (byteCount == 0) {
            return 0L;
        }
        refillIfNecessary();
        return this.outputBuffer.read(sink, byteCount);
    }

    public nb7 timeout() {
        return this.source.timeout();
    }
}
