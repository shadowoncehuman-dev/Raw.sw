package defpackage;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class r43 implements at6 {
    public boolean A;
    public final mv5 x;
    public final Inflater y;
    public int z;

    public r43(mv5 mv5Var, Inflater inflater) {
        this.x = mv5Var;
        this.y = inflater;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.A) {
            return;
        }
        this.y.end();
        this.A = true;
        this.x.close();
    }

    public final long e(v50 v50Var, long j) throws IOException {
        Inflater inflater = this.y;
        v50Var.getClass();
        if (j < 0) {
            p70.q(dr0.g(j, "byteCount < 0: "));
            return 0L;
        }
        if (this.A) {
            a66.m("closed");
            return 0L;
        }
        if (j != 0) {
            try {
                hi6 hi6VarD0 = v50Var.D0(1);
                int iMin = (int) Math.min(j, 8192 - hi6VarD0.c);
                boolean zNeedsInput = inflater.needsInput();
                mv5 mv5Var = this.x;
                if (zNeedsInput && !mv5Var.F()) {
                    hi6 hi6Var = mv5Var.y.x;
                    hi6Var.getClass();
                    int i = hi6Var.c;
                    int i2 = hi6Var.b;
                    int i3 = i - i2;
                    this.z = i3;
                    inflater.setInput(hi6Var.a, i2, i3);
                }
                int iInflate = inflater.inflate(hi6VarD0.a, hi6VarD0.c, iMin);
                int i4 = this.z;
                if (i4 != 0) {
                    int remaining = i4 - inflater.getRemaining();
                    this.z -= remaining;
                    mv5Var.skip(remaining);
                }
                if (iInflate > 0) {
                    hi6VarD0.c += iInflate;
                    long j2 = iInflate;
                    v50Var.y += j2;
                    return j2;
                }
                if (hi6VarD0.b == hi6VarD0.c) {
                    v50Var.x = hi6VarD0.a();
                    pi6.a(hi6VarD0);
                }
            } catch (DataFormatException e) {
                throw new IOException(e);
            }
        }
        return 0L;
    }

    public final long read(v50 v50Var, long j) throws IOException {
        v50Var.getClass();
        do {
            long jE = e(v50Var, j);
            if (jE > 0) {
                return jE;
            }
            Inflater inflater = this.y;
            if (inflater.finished() || inflater.needsDictionary()) {
                return -1L;
            }
        } while (!this.x.F());
        throw new EOFException("source exhausted prematurely");
    }

    public final nb7 timeout() {
        return this.x.x.timeout();
    }
}
