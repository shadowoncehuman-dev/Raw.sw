package defpackage;

import io.sentry.a2;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class xr0 extends InputStream {
    public w A;
    public InputStream B;
    public final qi2 x;
    public boolean y = true;
    public int z = 0;

    public xr0(qi2 qi2Var) {
        this.x = qi2Var;
    }

    public final w e() throws IOException {
        qi2 qi2Var = this.x;
        int i = ((or3) qi2Var.z).read();
        y yVarE = i < 0 ? null : qi2Var.E(i);
        if (yVarE == null) {
            return null;
        }
        if (!(yVarE instanceof w)) {
            a2.m(yVarE.getClass(), "unknown object encountered: ");
            return null;
        }
        if (this.z == 0) {
            return (w) yVarE;
        }
        c82.l("only the last nested bitstring can have padding");
        return null;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        int i3 = 0;
        if (this.B == null) {
            if (!this.y) {
                return -1;
            }
            w wVarE = e();
            this.A = wVarE;
            if (wVarE == null) {
                return -1;
            }
            this.y = false;
            this.B = wVarE.c();
        }
        while (true) {
            int i4 = this.B.read(bArr, i + i3, i2 - i3);
            if (i4 >= 0) {
                i3 += i4;
                if (i3 == i2) {
                    return i3;
                }
            } else {
                this.z = this.A.d();
                w wVarE2 = e();
                this.A = wVarE2;
                if (wVarE2 == null) {
                    this.B = null;
                    if (i3 < 1) {
                        return -1;
                    }
                    return i3;
                }
                this.B = wVarE2.c();
            }
        }
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        if (this.B == null) {
            if (this.y) {
                w wVarE = e();
                this.A = wVarE;
                if (wVarE != null) {
                    this.y = false;
                    this.B = wVarE.c();
                }
            }
            return -1;
        }
        while (true) {
            int i = this.B.read();
            if (i >= 0) {
                return i;
            }
            this.z = this.A.d();
            w wVarE2 = e();
            this.A = wVarE2;
            if (wVarE2 == null) {
                this.B = null;
                return -1;
            }
            this.B = wVarE2.c();
        }
    }
}
