package defpackage;

import android.net.Uri;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class i87 implements w21 {
    public long A;
    public final w21 x;
    public final ca0 y;
    public boolean z;

    public i87(w21 w21Var, ca0 ca0Var) {
        w21Var.getClass();
        this.x = w21Var;
        ca0Var.getClass();
        this.y = ca0Var;
    }

    public final Uri b() {
        return this.x.b();
    }

    public final void close() throws ba0 {
        ca0 ca0Var = this.y;
        try {
            this.x.close();
            if (this.z) {
                this.z = false;
                if (ca0Var.d == null) {
                    return;
                }
                try {
                    ca0Var.a();
                } catch (IOException e) {
                    throw new ba0(e);
                }
            }
        } catch (Throwable th) {
            if (this.z) {
                this.z = false;
                if (ca0Var.d != null) {
                    try {
                        ca0Var.a();
                    } catch (IOException e2) {
                        throw new ba0(e2);
                    }
                }
            }
            throw th;
        }
    }

    public final long e(f31 f31Var) throws ba0 {
        long jE = this.x.e(f31Var);
        this.A = jE;
        if (jE == 0) {
            return 0L;
        }
        if (f31Var.g == -1 && jE != -1) {
            f31Var = f31Var.d(0L, jE);
        }
        int i = f31Var.i;
        this.z = true;
        ca0 ca0Var = this.y;
        ca0Var.getClass();
        f31Var.h.getClass();
        if (f31Var.g == -1 && (i & 2) == 2) {
            ca0Var.d = null;
        } else {
            ca0Var.d = f31Var;
            ca0Var.e = (i & 4) == 4 ? ca0Var.b : Long.MAX_VALUE;
            ca0Var.i = 0L;
            try {
                ca0Var.b(f31Var);
            } catch (IOException e) {
                throw new ba0(e);
            }
        }
        return this.A;
    }

    public final Map q() {
        return this.x.q();
    }

    public final int read(byte[] bArr, int i, int i2) throws ba0 {
        if (this.A == 0) {
            return -1;
        }
        int i3 = this.x.read(bArr, i, i2);
        if (i3 > 0) {
            ca0 ca0Var = this.y;
            f31 f31Var = ca0Var.d;
            if (f31Var != null) {
                int i4 = 0;
                while (i4 < i3) {
                    try {
                        if (ca0Var.h == ca0Var.e) {
                            ca0Var.a();
                            ca0Var.b(f31Var);
                        }
                        int iMin = (int) Math.min(i3 - i4, ca0Var.e - ca0Var.h);
                        OutputStream outputStream = ca0Var.g;
                        String str = sq7.a;
                        outputStream.write(bArr, i + i4, iMin);
                        i4 += iMin;
                        long j = iMin;
                        ca0Var.h += j;
                        ca0Var.i += j;
                    } catch (IOException e) {
                        throw new ba0(e);
                    }
                }
            }
            long j2 = this.A;
            if (j2 != -1) {
                this.A = j2 - ((long) i3);
            }
        }
        return i3;
    }

    public final void w(h71 h71Var) {
        h71Var.getClass();
        this.x.w(h71Var);
    }
}
