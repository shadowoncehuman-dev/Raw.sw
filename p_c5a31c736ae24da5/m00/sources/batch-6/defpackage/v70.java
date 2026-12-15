package defpackage;

import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class v70 extends dx {
    public final js B;
    public Uri C;
    public byte[] D;
    public int E;
    public int F;
    public boolean G;

    public v70(byte[] bArr) {
        js jsVar = new js(2, bArr);
        super(false);
        this.B = jsVar;
        t78.g(bArr.length > 0);
    }

    public final Uri b() {
        return this.C;
    }

    public final void close() {
        if (this.G) {
            this.G = false;
            c();
        }
        this.C = null;
        this.D = null;
    }

    public final long e(f31 f31Var) throws z21 {
        g();
        Uri uri = f31Var.a;
        long j = f31Var.g;
        this.C = uri;
        byte[] bArr = (byte[]) this.B.y;
        this.D = bArr;
        long j2 = f31Var.f;
        if (j2 > bArr.length) {
            throw new z21(2008);
        }
        int i = (int) j2;
        this.E = i;
        int length = bArr.length - i;
        this.F = length;
        if (j != -1) {
            this.F = (int) Math.min(length, j);
        }
        this.G = true;
        j(f31Var);
        return j != -1 ? j : this.F;
    }

    public final int read(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        int i3 = this.F;
        if (i3 == 0) {
            return -1;
        }
        int iMin = Math.min(i2, i3);
        byte[] bArr2 = this.D;
        bArr2.getClass();
        System.arraycopy(bArr2, this.E, bArr, i, iMin);
        this.E += iMin;
        this.F -= iMin;
        a(iMin);
        return iMin;
    }
}
