package defpackage;

import android.util.SparseArray;
import com.facebook.imageutils.JfifUtil;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ah5 implements a12 {
    public boolean e;
    public boolean f;
    public boolean g;
    public long h;
    public ia2 i;
    public c12 j;
    public boolean k;
    public final qb7 a = new qb7(0L);
    public final y05 c = new y05(4096);
    public final SparseArray b = new SparseArray();
    public final yg5 d = new yg5(0);

    @Override // defpackage.a12
    public final int b(b12 b12Var, ka2 ka2Var) {
        char c;
        rp1 dq2Var;
        long j;
        this.j.getClass();
        long length = b12Var.getLength();
        long j2 = -9223372036854775807L;
        yg5 yg5Var = this.d;
        if (length != -1) {
            c = 3;
            if (!yg5Var.d) {
                qb7 qb7Var = yg5Var.b;
                y05 y05Var = yg5Var.c;
                if (!yg5Var.f) {
                    long length2 = b12Var.getLength();
                    int iMin = (int) Math.min(20000L, length2);
                    long j3 = length2 - ((long) iMin);
                    if (b12Var.getPosition() != j3) {
                        ka2Var.b = j3;
                        return 1;
                    }
                    y05Var.K(iMin);
                    b12Var.r();
                    b12Var.x(y05Var.a, 0, iMin);
                    int i = y05Var.b;
                    for (int i2 = y05Var.c - 4; i2 >= i; i2--) {
                        if (yg5.b(y05Var.a, i2) == 442) {
                            y05Var.N(i2 + 4);
                            long jC = yg5.c(y05Var);
                            if (jC != -9223372036854775807L) {
                                j2 = jC;
                                break;
                            }
                        }
                    }
                    yg5Var.h = j2;
                    yg5Var.f = true;
                    return 0;
                }
                if (yg5Var.h == -9223372036854775807L) {
                    yg5Var.a(b12Var);
                    return 0;
                }
                if (yg5Var.e) {
                    long j4 = yg5Var.g;
                    if (j4 == -9223372036854775807L) {
                        yg5Var.a(b12Var);
                        return 0;
                    }
                    yg5Var.i = qb7Var.c(yg5Var.h) - qb7Var.b(j4);
                    yg5Var.a(b12Var);
                    return 0;
                }
                int iMin2 = (int) Math.min(20000L, b12Var.getLength());
                if (b12Var.getPosition() != 0) {
                    ka2Var.b = 0L;
                    return 1;
                }
                y05Var.K(iMin2);
                b12Var.r();
                b12Var.x(y05Var.a, 0, iMin2);
                int i3 = y05Var.c;
                for (int i4 = y05Var.b; i4 < i3 - 3; i4++) {
                    if (yg5.b(y05Var.a, i4) == 442) {
                        y05Var.N(i4 + 4);
                        long jC2 = yg5.c(y05Var);
                        if (jC2 != -9223372036854775807L) {
                            j = jC2;
                            yg5Var.g = j;
                            yg5Var.e = true;
                            return 0;
                        }
                    }
                }
                j = -9223372036854775807L;
                yg5Var.g = j;
                yg5Var.e = true;
                return 0;
            }
        } else {
            c = 3;
        }
        if (!this.k) {
            this.k = true;
            long j5 = yg5Var.i;
            if (j5 != -9223372036854775807L) {
                ia2 ia2Var = new ia2(new o71(15), new s58(yg5Var.b), j5, j5 + 1, 0L, length, 188L, 1000);
                this.i = ia2Var;
                this.j.v(ia2Var.a);
            } else {
                this.j.v(new tu(j5));
            }
        }
        ia2 ia2Var2 = this.i;
        if (ia2Var2 != null && ia2Var2.c != null) {
            return ia2Var2.b(b12Var, ka2Var);
        }
        b12Var.r();
        long jI = length != -1 ? length - b12Var.i() : -1L;
        if (jI != -1 && jI < 4) {
            return -1;
        }
        y05 y05Var2 = this.c;
        if (!b12Var.h(y05Var2.a, 0, 4, true)) {
            return -1;
        }
        y05Var2.N(0);
        int iM = y05Var2.m();
        if (iM == 441) {
            return -1;
        }
        if (iM == 442) {
            b12Var.x(y05Var2.a, 0, 10);
            y05Var2.N(9);
            b12Var.t((y05Var2.A() & 7) + 14);
            return 0;
        }
        if (iM == 443) {
            b12Var.x(y05Var2.a, 0, 2);
            y05Var2.N(0);
            b12Var.t(y05Var2.H() + 6);
            return 0;
        }
        if (((iM & (-256)) >> 8) != 1) {
            b12Var.t(1);
            return 0;
        }
        int i5 = iM & JfifUtil.MARKER_FIRST_BYTE;
        SparseArray sparseArray = this.b;
        zg5 zg5Var = (zg5) sparseArray.get(i5);
        if (!this.e) {
            if (zg5Var == null) {
                if (i5 == 189) {
                    dq2Var = new x4("video/mp2p");
                    this.f = true;
                    this.h = b12Var.getPosition();
                } else if ((iM & 224) == 192) {
                    dq2Var = new ch4(null, 0, "video/mp2p");
                    this.f = true;
                    this.h = b12Var.getPosition();
                } else if ((iM & 240) == 224) {
                    dq2Var = new dq2(null, "video/mp2p");
                    this.g = true;
                    this.h = b12Var.getPosition();
                } else {
                    dq2Var = null;
                }
                if (dq2Var != null) {
                    dq2Var.c(this.j, new yt5(i5, IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER));
                    zg5Var = new zg5(dq2Var, this.a);
                    sparseArray.put(i5, zg5Var);
                }
            }
            if (b12Var.getPosition() > ((this.f && this.g) ? this.h + 8192 : 1048576L)) {
                this.e = true;
                this.j.o();
            }
        }
        b12Var.x(y05Var2.a, 0, 2);
        y05Var2.N(0);
        int iH = y05Var2.H() + 6;
        if (zg5Var == null) {
            b12Var.t(iH);
            return 0;
        }
        y05Var2.K(iH);
        b12Var.readFully(y05Var2.a, 0, iH);
        y05Var2.N(6);
        rp1 rp1Var = zg5Var.a;
        be0 be0Var = zg5Var.c;
        y05Var2.k(be0Var.b, 0, 3);
        be0Var.q(0);
        be0Var.t(8);
        zg5Var.d = be0Var.h();
        zg5Var.e = be0Var.h();
        be0Var.t(6);
        y05Var2.k(be0Var.b, 0, be0Var.i(8));
        be0Var.q(0);
        qb7 qb7Var2 = zg5Var.b;
        zg5Var.g = 0L;
        if (zg5Var.d) {
            be0Var.t(4);
            long jI2 = ((long) be0Var.i(3)) << 30;
            be0Var.t(1);
            long jI3 = jI2 | ((long) (be0Var.i(15) << 15));
            be0Var.t(1);
            long jI4 = jI3 | ((long) be0Var.i(15));
            be0Var.t(1);
            if (!zg5Var.f && zg5Var.e) {
                be0Var.t(4);
                long jI5 = ((long) be0Var.i(3)) << 30;
                be0Var.t(1);
                long jI6 = jI5 | ((long) (be0Var.i(15) << 15));
                be0Var.t(1);
                long jI7 = jI6 | ((long) be0Var.i(15));
                be0Var.t(1);
                qb7Var2.b(jI7);
                zg5Var.f = true;
            }
            zg5Var.g = qb7Var2.b(jI4);
        }
        rp1Var.e(4, zg5Var.g);
        rp1Var.a(y05Var2);
        rp1Var.d(false);
        y05Var2.M(y05Var2.a.length);
        return 0;
    }

    @Override // defpackage.a12
    public final boolean c(b12 b12Var) {
        byte[] bArr = new byte[14];
        q81 q81Var = (q81) b12Var;
        q81Var.h(bArr, 0, 14, false);
        if (442 == (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) && (bArr[4] & 196) == 68 && (bArr[6] & 4) == 4 && (bArr[8] & 4) == 4 && (bArr[9] & 1) == 1 && (bArr[12] & 3) == 3) {
            q81Var.a(bArr[13] & 7, false);
            q81Var.h(bArr, 0, 3, false);
            if (1 == (((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8) | (bArr[2] & 255))) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.a12
    public final void d(long j, long j2) {
        long j3;
        SparseArray sparseArray = this.b;
        qb7 qb7Var = this.a;
        synchronized (qb7Var) {
            j3 = qb7Var.b;
        }
        boolean z = j3 == -9223372036854775807L;
        if (!z) {
            long jD = qb7Var.d();
            z = (jD == -9223372036854775807L || jD == 0 || jD == j2) ? false : true;
        }
        if (z) {
            qb7Var.f(j2);
        }
        ia2 ia2Var = this.i;
        if (ia2Var != null) {
            ia2Var.d(j2);
        }
        for (int i = 0; i < sparseArray.size(); i++) {
            zg5 zg5Var = (zg5) sparseArray.valueAt(i);
            zg5Var.f = false;
            zg5Var.a.b();
        }
    }

    @Override // defpackage.a12
    public final void f(c12 c12Var) {
        this.j = c12Var;
    }

    @Override // defpackage.a12
    public final void a() {
    }
}
