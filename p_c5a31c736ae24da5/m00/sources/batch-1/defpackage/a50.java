package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a50 implements y40 {
    public int A;
    public Object B;
    public int x;
    public int y;
    public int z;

    @Override // defpackage.y40
    public int a() {
        return -1;
    }

    @Override // defpackage.y40
    public int b() {
        return this.x;
    }

    @Override // defpackage.y40
    public int c() {
        y05 y05Var = (y05) this.B;
        int i = this.y;
        if (i == 8) {
            return y05Var.A();
        }
        if (i == 16) {
            return y05Var.H();
        }
        int i2 = this.z;
        this.z = i2 + 1;
        if (i2 % 2 != 0) {
            return this.A & 15;
        }
        int iA = y05Var.A();
        this.A = iA;
        return (iA & 240) >> 4;
    }

    public long d() {
        int i = this.z;
        if (i == 0) {
            of7.c();
            return 0L;
        }
        long[] jArr = (long[]) this.B;
        int i2 = this.x;
        long j = jArr[i2];
        this.x = this.A & (i2 + 1);
        this.z = i - 1;
        return j;
    }
}
