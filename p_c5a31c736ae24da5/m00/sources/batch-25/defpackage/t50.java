package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class t50 extends InputStream {
    public final /* synthetic */ int x;
    public final /* synthetic */ q60 y;

    public /* synthetic */ t50(q60 q60Var, int i) {
        this.x = i;
        this.y = q60Var;
    }

    @Override // java.io.InputStream
    public final int available() {
        int i = this.x;
        q60 q60Var = this.y;
        switch (i) {
            case 0:
                return (int) Math.min(((v50) q60Var).y, 2147483647L);
            default:
                mv5 mv5Var = (mv5) q60Var;
                if (!mv5Var.z) {
                    return (int) Math.min(mv5Var.y.y, 2147483647L);
                }
                c82.l("closed");
                return 0;
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        switch (this.x) {
            case 0:
                break;
            default:
                ((mv5) this.y).close();
                break;
        }
    }

    @Override // java.io.InputStream
    public final int read() {
        int i = this.x;
        q60 q60Var = this.y;
        switch (i) {
            case 0:
                v50 v50Var = (v50) q60Var;
                if (v50Var.y > 0) {
                    return v50Var.readByte() & 255;
                }
                return -1;
            default:
                mv5 mv5Var = (mv5) q60Var;
                v50 v50Var2 = mv5Var.y;
                if (mv5Var.z) {
                    c82.l("closed");
                    return 0;
                }
                if (v50Var2.y == 0 && mv5Var.x.read(v50Var2, 8192L) == -1) {
                    return -1;
                }
                return v50Var2.readByte() & 255;
        }
    }

    public final String toString() {
        int i = this.x;
        q60 q60Var = this.y;
        switch (i) {
            case 0:
                return ((v50) q60Var) + ".inputStream()";
            default:
                return ((mv5) q60Var) + ".inputStream()";
        }
    }

    @Override // java.io.InputStream
    public long transferTo(OutputStream outputStream) throws IOException {
        switch (this.x) {
            case 1:
                outputStream.getClass();
                mv5 mv5Var = (mv5) this.y;
                v50 v50Var = mv5Var.y;
                if (mv5Var.z) {
                    c82.l("closed");
                    return 0L;
                }
                long j = 0;
                while (true) {
                    if (v50Var.y == 0 && mv5Var.x.read(v50Var, 8192L) == -1) {
                        return j;
                    }
                    long j2 = v50Var.y;
                    j += j2;
                    vv.g(j2, 0L, j2);
                    hi6 hi6Var = v50Var.x;
                    while (j2 > 0) {
                        hi6Var.getClass();
                        int iMin = (int) Math.min(j2, hi6Var.c - hi6Var.b);
                        outputStream.write(hi6Var.a, hi6Var.b, iMin);
                        int i = hi6Var.b + iMin;
                        hi6Var.b = i;
                        long j3 = iMin;
                        v50Var.y -= j3;
                        j2 -= j3;
                        if (i == hi6Var.c) {
                            hi6 hi6VarA = hi6Var.a();
                            v50Var.x = hi6VarA;
                            pi6.a(hi6Var);
                            hi6Var = hi6VarA;
                        }
                    }
                }
                break;
            default:
                return super.transferTo(outputStream);
        }
    }

    private final void e() {
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) {
        int i3 = this.x;
        q60 q60Var = this.y;
        bArr.getClass();
        switch (i3) {
            case 0:
                return ((v50) q60Var).read(bArr, i, i2);
            default:
                mv5 mv5Var = (mv5) q60Var;
                v50 v50Var = mv5Var.y;
                if (!mv5Var.z) {
                    vv.g(bArr.length, i, i2);
                    if (v50Var.y == 0 && mv5Var.x.read(v50Var, 8192L) == -1) {
                        return -1;
                    }
                    return v50Var.read(bArr, i, i2);
                }
                c82.l("closed");
                return 0;
        }
    }
}
