package defpackage;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ya4 extends OutputStream {
    public final qa4 x;
    public s71 y;
    public int z;

    public ya4(qa4 qa4Var, int i) {
        if (i <= 0) {
            a66.m("Check failed.");
            throw null;
        }
        this.x = qa4Var;
        this.z = 0;
        this.y = s71.o0(qa4Var.get(i), qa4Var, s71.C);
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        s71.w(this.y);
        this.y = null;
        this.z = -1;
        e();
    }

    public final void e() {
        try {
            super.close();
        } catch (IOException e) {
            v05.X(e);
            throw null;
        }
    }

    public final wa4 i() {
        if (!s71.Z(this.y)) {
            throw new xa4("OutputStream no longer valid");
        }
        s71 s71Var = this.y;
        if (s71Var != null) {
            return new wa4(this.z, s71Var);
        }
        a66.m("Required value was null.");
        return null;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) {
        bArr.getClass();
        if (i < 0 || i2 < 0 || i + i2 > bArr.length) {
            StringBuilder sbN = dr0.n(bArr.length, "length=", i, "; regionStart=", "; regionLength=");
            sbN.append(i2);
            throw new ArrayIndexOutOfBoundsException(sbN.toString());
        }
        if (!s71.Z(this.y)) {
            throw new xa4("OutputStream no longer valid");
        }
        int i3 = this.z + i2;
        if (!s71.Z(this.y)) {
            throw new xa4("OutputStream no longer valid");
        }
        s71 s71Var = this.y;
        if (s71Var == null) {
            a66.m("Required value was null.");
            return;
        }
        if (i3 > ((pa4) s71Var.J()).e()) {
            qa4 qa4Var = this.x;
            pa4 pa4Var = (pa4) qa4Var.get(i3);
            s71 s71Var2 = this.y;
            if (s71Var2 == null) {
                a66.m("Required value was null.");
                return;
            }
            ((pa4) s71Var2.J()).p(pa4Var, this.z);
            s71 s71Var3 = this.y;
            s71Var3.getClass();
            s71Var3.close();
            this.y = s71.o0(pa4Var, qa4Var, s71.C);
        }
        s71 s71Var4 = this.y;
        if (s71Var4 == null) {
            a66.m("Required value was null.");
        } else {
            ((pa4) s71Var4.J()).G(this.z, i, i2, bArr);
            this.z += i2;
        }
    }

    @Override // java.io.OutputStream
    public final void write(int i) throws IOException {
        write(new byte[]{(byte) i});
    }
}
