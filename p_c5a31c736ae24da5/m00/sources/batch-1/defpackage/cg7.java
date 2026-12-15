package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class cg7 {
    public final byte[] a = new byte[10];
    public boolean b;
    public int c;
    public long d;
    public int e;
    public int f;
    public int g;

    public final void a(pd7 pd7Var, od7 od7Var) {
        if (this.c > 0) {
            pd7Var.a(this.d, this.e, this.f, this.g, od7Var);
            this.c = 0;
        }
    }

    public final void b(pd7 pd7Var, long j, int i, int i2, int i3, od7 od7Var) {
        t78.r("TrueHD chunk samples must be contiguous in the sample queue.", this.g <= i2 + i3);
        if (this.b) {
            int i4 = this.c;
            int i5 = i4 + 1;
            this.c = i5;
            if (i4 == 0) {
                this.d = j;
                this.e = i;
                this.f = 0;
            }
            this.f += i2;
            this.g = i3;
            if (i5 >= 16) {
                a(pd7Var, od7Var);
            }
        }
    }

    public final void c(b12 b12Var) {
        if (this.b) {
            return;
        }
        byte[] bArr = this.a;
        int i = 0;
        b12Var.x(bArr, 0, 10);
        b12Var.r();
        if (bArr[4] == -8 && bArr[5] == 114 && bArr[6] == 111) {
            byte b = bArr[7];
            if ((b & 254) == 186) {
                i = 40 << ((bArr[((b & 255) == 187 ? 1 : 0) != 0 ? '\t' : '\b'] >> 4) & 7);
            }
        }
        if (i == 0) {
            return;
        }
        this.b = true;
    }
}
