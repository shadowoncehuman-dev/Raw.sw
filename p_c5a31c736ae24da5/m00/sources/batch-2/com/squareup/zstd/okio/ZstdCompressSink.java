package com.squareup.zstd.okio;

import com.squareup.zstd.Zstd;
import com.squareup.zstd.ZstdCompressor;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u001fR\u0016\u0010\"\u001a\u00020!8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lcom/squareup/zstd/okio/ZstdCompressSink;", "Lyq6;", "Lp60;", "sink", "Lcom/squareup/zstd/ZstdCompressor;", "compressor", "<init>", "(Lp60;Lcom/squareup/zstd/ZstdCompressor;)V", "", "mode", "", "compress", "(I)V", "Lv50;", "source", "", "byteCount", "write", "(Lv50;J)V", "flush", "()V", "close", "Lnb7;", "timeout", "()Lnb7;", "Lp60;", "Lcom/squareup/zstd/ZstdCompressor;", "inputBuffer", "Lv50;", "Ls50;", "inputCursor", "Ls50;", "outputCursor", "", "closed", "Z",
    "zstd-kmp-okio_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ZstdCompressSink implements yq6 {
    public boolean closed;
    private final ZstdCompressor compressor;
    private final v50 inputBuffer;
    private final s50 inputCursor;
    private final s50 outputCursor;
    public final p60 sink;

    public ZstdCompressSink(p60 p60Var, ZstdCompressor zstdCompressor) {
        p60Var.getClass();
        zstdCompressor.getClass();
        this.sink = p60Var;
        this.compressor = zstdCompressor;
        this.inputBuffer = new v50();
        this.inputCursor = new s50();
        this.outputCursor = new s50();
    }

    /* JADX WARN: Code duplicated, block: B:57:0x00ea */
    /* JADX WARN: Code duplicated, block: B:59:0x00f5 */
    /* JADX WARN: Code duplicated, block: B:60:0x00f7 */
    /* JADX WARN: Code duplicated, block: B:63:0x00fc */
    /* JADX WARN: Code duplicated, block: B:91:0x0113 */
    /* JADX WARN: Code duplicated, block: B:92:0x0109 */
    /* JADX WARN: Code duplicated, block: B:93:0x0104 */
    /* JADX WARN: Code duplicated, block: B:95:0x0105 */
    private final void compress(int mode) throws Throwable {
        long jP;
        Throwable th;
        long j;
        Throwable th2;
        long j2;
        Throwable th3;
        String errorName;
        Throwable th4;
        Throwable th5;
        v50 v50Var = this.inputBuffer;
        long jCompressStream2 = 0;
        if (mode == 0) {
            jP = v50Var.p();
            if (jP == 0) {
                return;
            }
        } else {
            jP = v50Var.y;
        }
        while (true) {
            s50 s50VarK = this.sink.f().K(this.outputCursor);
            try {
                long j3 = this.sink.f().y;
                s50VarK.e();
                th3 = null;
                try {
                    try {
                        try {
                            if (jP > jCompressStream2) {
                                v50 v50Var2 = this.inputBuffer;
                                s50 s50Var = this.inputCursor;
                                v50Var2.getClass();
                                s50Var.getClass();
                                byte[] bArr = g.a;
                                if (s50Var == vv.b) {
                                    s50Var = new s50();
                                }
                                if (s50Var.x != null) {
                                    j = jCompressStream2;
                                    throw new IllegalStateException("already attached to a buffer");
                                }
                                s50Var.x = v50Var2;
                                s50Var.y = false;
                                try {
                                    s50Var.i();
                                    ZstdCompressor zstdCompressor = this.compressor;
                                    byte[] bArr2 = s50VarK.B;
                                    bArr2.getClass();
                                    int i = s50VarK.D;
                                    int i2 = s50VarK.C;
                                    byte[] bArr3 = s50Var.B;
                                    bArr3.getClass();
                                    j = jCompressStream2;
                                    try {
                                        jCompressStream2 = zstdCompressor.compressStream2(bArr2, i, i2, bArr3, s50Var.D, s50Var.C, mode);
                                        try {
                                            s50Var.close();
                                            th5 = null;
                                        } catch (Throwable th6) {
                                            th5 = th6;
                                        }
                                    } catch (Throwable th7) {
                                        th4 = th7;
                                        Throwable th8 = th4;
                                        try {
                                            s50Var.close();
                                        } catch (Throwable th9) {
                                            hl0.d(th8, th9);
                                        }
                                        th5 = th8;
                                        jCompressStream2 = j;
                                    }
                                } catch (Throwable th10) {
                                    th4 = th10;
                                    j = jCompressStream2;
                                }
                                if (th5 != null) {
                                    throw th5;
                                }
                                long j4 = this.compressor.inputBytesProcessed;
                                jP -= j4;
                                this.inputBuffer.skip(j4);
                                th = th;
                                th2 = th;
                                j2 = j;
                                try {
                                    s50VarK.close();
                                } catch (Throwable th11) {
                                    hl0.d(th2, th11);
                                }
                                th3 = th2;
                                jCompressStream2 = j2;
                                jP = jP;
                                if (th3 == null) {
                                    throw th3;
                                }
                                this.sink.L();
                                errorName = Zstd.getErrorName(jCompressStream2);
                                if (errorName == null) {
                                    c82.l("zstd compress failed: ".concat(errorName));
                                    return;
                                }
                                if (mode == 0) {
                                    if (jP == j) {
                                        return;
                                    }
                                } else if (jP == j && jCompressStream2 == j) {
                                    return;
                                }
                                jCompressStream2 = j;
                            } else {
                                j = jCompressStream2;
                                ZstdCompressor zstdCompressor2 = this.compressor;
                                byte[] bArr4 = s50VarK.B;
                                bArr4.getClass();
                                jCompressStream2 = zstdCompressor2.compressStream2(bArr4, s50VarK.D, s50VarK.C, OkioZstd.getEmptyByteArray(), 0, 0, mode);
                            }
                            s50VarK.close();
                        } catch (Throwable th12) {
                            th3 = th12;
                        }
                        s50VarK.p(j3 + ((long) this.compressor.outputBytesProcessed));
                    } catch (Throwable th13) {
                        j2 = jCompressStream2;
                        th2 = th13;
                        try {
                            s50VarK.close();
                        } catch (Throwable th14) {
                            hl0.d(th2, th14);
                        }
                        th3 = th2;
                        jCompressStream2 = j2;
                        jP = jP;
                    }
                } catch (Throwable th15) {
                    th = th15;
                    th2 = th;
                    j2 = j;
                    try {
                        s50VarK.close();
                    } catch (Throwable th16) {
                        hl0.d(th2, th16);
                    }
                    th3 = th2;
                    jCompressStream2 = j2;
                    jP = jP;
                }
            } catch (Throwable th17) {
                th = th17;
                j = jCompressStream2;
            }
            if (th3 == null) {
                throw th3;
            }
            this.sink.L();
            errorName = Zstd.getErrorName(jCompressStream2);
            if (errorName == null) {
                c82.l("zstd compress failed: ".concat(errorName));
                return;
            }
            if (mode == 0) {
                if (jP == j) {
                    return;
                }
            } else if (jP == j) {
                continue;
            }
            jCompressStream2 = j;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        Throwable th;
        if (this.closed) {
            return;
        }
        this.closed = true;
        p60 p60Var = this.sink;
        try {
            ZstdCompressor zstdCompressor = this.compressor;
            try {
                compress(2);
                th = null;
                j93.e(zstdCompressor, null);
                if (p60Var != null) {
                    try {
                        p60Var.close();
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    j93.e(zstdCompressor, th3);
                    throw th4;
                }
            }
        } catch (Throwable th5) {
            th = th5;
            if (p60Var != null) {
                try {
                    p60Var.close();
                } catch (Throwable th6) {
                    hl0.d(th, th6);
                }
            }
        }
        if (th != null) {
            throw th;
        }
    }

    @Override // java.io.Flushable
    public void flush() throws Throwable {
        if (this.closed) {
            a66.m("closed");
        } else {
            compress(1);
            this.sink.flush();
        }
    }

    public nb7 timeout() {
        return this.sink.timeout();
    }

    public void write(v50 source, long byteCount) throws Throwable {
        source.getClass();
        if (this.closed) {
            a66.m("closed");
        } else {
            this.inputBuffer.write(source, byteCount);
            compress(0);
        }
    }
}
