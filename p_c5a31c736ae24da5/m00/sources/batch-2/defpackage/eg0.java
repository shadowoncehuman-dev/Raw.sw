package defpackage;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class eg0 implements z11, b12, c12, bx4 {
    public final /* synthetic */ int x;
    public long y;
    public Object z;

    public eg0(b12 b12Var, long j) {
        this.x = 5;
        this.z = b12Var;
        t78.g(b12Var.getPosition() >= j);
        this.y = j;
    }

    @Override // defpackage.z11
    public boolean A() {
        return true;
    }

    public void B() {
        if (((eg0) this.z) == null) {
            this.z = new eg0();
        }
    }

    public boolean C(int i) {
        if (i < 64) {
            return ((1 << i) & this.y) != 0;
        }
        B();
        return ((eg0) this.z).C(i - 64);
    }

    @Override // defpackage.z11
    public long D() {
        return 0L;
    }

    @Override // defpackage.z11
    public long E(long j) {
        return ((pg0) this.z).a;
    }

    @Override // defpackage.z11
    public long F(long j, long j2) {
        return ((pg0) this.z).a;
    }

    public long G() {
        wb wbVar = (wb) this.z;
        long j = this.y;
        if (j != -1) {
            return j;
        }
        this.y = 0L;
        int iB = wbVar.b();
        int i = 0;
        while (true) {
            long j2 = this.y;
            if (i >= iB) {
                return j2;
            }
            this.y = j2 + ((long) wbVar.c(i));
            i++;
        }
    }

    public void H(int i, boolean z) {
        if (i >= 64) {
            B();
            ((eg0) this.z).H(i - 64, z);
            return;
        }
        long j = this.y;
        boolean z2 = (Long.MIN_VALUE & j) != 0;
        long j2 = (1 << i) - 1;
        this.y = ((j & (~j2)) << 1) | (j & j2);
        if (z) {
            K(i);
        } else {
            y(i);
        }
        if (z2 || ((eg0) this.z) != null) {
            B();
            ((eg0) this.z).H(0, z2);
        }
    }

    public boolean I(int i) {
        if (i >= 64) {
            B();
            return ((eg0) this.z).I(i - 64);
        }
        long j = 1 << i;
        long j2 = this.y;
        boolean z = (j2 & j) != 0;
        long j3 = j2 & (~j);
        this.y = j3;
        long j4 = j - 1;
        this.y = (j3 & j4) | Long.rotateRight((~j4) & j3, 1);
        eg0 eg0Var = (eg0) this.z;
        if (eg0Var != null) {
            if (eg0Var.C(0)) {
                K(63);
            }
            ((eg0) this.z).I(0);
        }
        return z;
    }

    public void J() {
        this.y = 0L;
        eg0 eg0Var = (eg0) this.z;
        if (eg0Var != null) {
            eg0Var.J();
        }
    }

    public void K(int i) {
        if (i < 64) {
            this.y |= 1 << i;
        } else {
            B();
            ((eg0) this.z).K(i - 64);
        }
    }

    public /* synthetic */ void a(Exception exc) {
        aw4 aw4Var = (aw4) this.z;
        ((AtomicLong) aw4Var.z).set(this.y);
    }

    @Override // defpackage.z11
    public long c(long j) {
        return ((pg0) this.z).e[(int) j] - this.y;
    }

    public boolean d(byte[] bArr, int i, int i2, boolean z) {
        return ((b12) this.z).d(bArr, 0, i2, z);
    }

    public boolean f(int i, boolean z) {
        return ((b12) this.z).f(i, true);
    }

    @Override // defpackage.z11
    public long g(long j, long j2) {
        return ((pg0) this.z).d[(int) j];
    }

    public long getLength() {
        return ((b12) this.z).getLength() - this.y;
    }

    public long getPosition() {
        return ((b12) this.z).getPosition() - this.y;
    }

    public boolean h(byte[] bArr, int i, int i2, boolean z) {
        return ((b12) this.z).h(bArr, i, i2, z);
    }

    public long i() {
        return ((b12) this.z).i() - this.y;
    }

    @Override // defpackage.z11
    public long j(long j, long j2) {
        return 0L;
    }

    public void k(int i) {
        ((b12) this.z).k(i);
    }

    @Override // defpackage.z11
    public long l(long j, long j2) {
        return -9223372036854775807L;
    }

    @Override // defpackage.z11
    public rl5 m(long j) {
        pg0 pg0Var = (pg0) this.z;
        int i = (int) j;
        return new rl5(pg0Var.c[i], null, pg0Var.b[i]);
    }

    public int n(int i) {
        return ((b12) this.z).n(i);
    }

    public void o() {
        ((c12) this.z).o();
    }

    public int p(byte[] bArr, int i, int i2) {
        return ((b12) this.z).p(bArr, i, i2);
    }

    public void r() {
        ((b12) this.z).r();
    }

    public int read(byte[] bArr, int i, int i2) {
        return ((b12) this.z).read(bArr, i, i2);
    }

    public void readFully(byte[] bArr, int i, int i2) {
        ((b12) this.z).readFully(bArr, i, i2);
    }

    @Override // defpackage.z11
    public long s(long j, long j2) {
        return sq7.f(((pg0) this.z).e, j + this.y, true);
    }

    public void t(int i) {
        ((b12) this.z).t(i);
    }

    public String toString() {
        switch (this.x) {
            case 0:
                if (((eg0) this.z) == null) {
                    return Long.toBinaryString(this.y);
                }
                return ((eg0) this.z).toString() + "xx" + Long.toBinaryString(this.y);
            default:
                return super.toString();
        }
    }

    public pd7 u(int i, int i2) {
        return ((c12) this.z).u(i, i2);
    }

    public void v(zh6 zh6Var) {
        ((c12) this.z).v(new bz6(this, zh6Var, zh6Var));
    }

    public void x(byte[] bArr, int i, int i2) {
        ((b12) this.z).x(bArr, i, i2);
    }

    public void y(int i) {
        if (i < 64) {
            this.y &= ~(1 << i);
            return;
        }
        eg0 eg0Var = (eg0) this.z;
        if (eg0Var != null) {
            eg0Var.y(i - 64);
        }
    }

    public int z(int i) {
        eg0 eg0Var = (eg0) this.z;
        if (eg0Var == null) {
            long j = this.y;
            return i >= 64 ? Long.bitCount(j) : Long.bitCount(((1 << i) - 1) & j);
        }
        if (i < 64) {
            return Long.bitCount(((1 << i) - 1) & this.y);
        }
        return Long.bitCount(this.y) + eg0Var.z(i - 64);
    }

    public /* synthetic */ eg0(Object obj, long j, int i) {
        this.x = i;
        this.z = obj;
        this.y = j;
    }

    public eg0(s9 s9Var) {
        this.x = 8;
        lq7.l(s9Var);
        this.z = s9Var;
    }

    public eg0(wb wbVar) {
        this.x = 2;
        this.z = wbVar;
        this.y = -1L;
    }

    public eg0(q60 q60Var) {
        this.x = 3;
        q60Var.getClass();
        this.z = q60Var;
        this.y = 262144L;
    }

    public /* synthetic */ eg0(long j, Object obj, int i) {
        this.x = i;
        this.y = j;
        this.z = obj;
    }

    public eg0() {
        this.x = 0;
        this.y = 0L;
    }
}
