package defpackage;

import io.sentry.a2;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class yr0 extends InputStream {
    public final qi2 x;
    public boolean y = true;
    public InputStream z;

    public yr0(qi2 qi2Var) {
        this.x = qi2Var;
    }

    public final j0 e() throws IOException {
        qi2 qi2Var = this.x;
        int i = ((or3) qi2Var.z).read();
        y yVarE = i < 0 ? null : qi2Var.E(i);
        if (yVarE == null) {
            return null;
        }
        if (yVarE instanceof j0) {
            return (j0) yVarE;
        }
        a2.m(yVarE.getClass(), "unknown object encountered: ");
        return null;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        j0 j0VarE;
        int i3 = 0;
        if (this.z == null) {
            if (!this.y || (j0VarE = e()) == null) {
                return -1;
            }
            this.y = false;
            this.z = j0VarE.a();
        }
        while (true) {
            int i4 = this.z.read(bArr, i + i3, i2 - i3);
            if (i4 >= 0) {
                i3 += i4;
                if (i3 == i2) {
                    return i3;
                }
            } else {
                j0 j0VarE2 = e();
                if (j0VarE2 == null) {
                    this.z = null;
                    if (i3 < 1) {
                        return -1;
                    }
                    return i3;
                }
                this.z = j0VarE2.a();
            }
        }
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        j0 j0VarE;
        if (this.z == null) {
            if (!this.y || (j0VarE = e()) == null) {
                return -1;
            }
            this.y = false;
            this.z = j0VarE.a();
        }
        while (true) {
            int i = this.z.read();
            if (i >= 0) {
                return i;
            }
            j0 j0VarE2 = e();
            if (j0VarE2 == null) {
                this.z = null;
                return -1;
            }
            this.z = j0VarE2.a();
        }
    }
}
