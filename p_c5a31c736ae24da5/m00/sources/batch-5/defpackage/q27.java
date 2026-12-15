package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class q27 implements a12 {
    public final v27 a;
    public final ue2 b;
    public final ArrayList c;
    public pd7 f;
    public int g;
    public int h;
    public long[] i;
    public long j;
    public byte[] e = sq7.b;
    public final y05 d = new y05();

    public q27(v27 v27Var, ue2 ue2Var) {
        ue2 ue2Var2;
        this.a = v27Var;
        if (ue2Var != null) {
            te2 te2VarA = ue2Var.a();
            te2VarA.m = je4.p("application/x-media3-cues");
            te2VarA.j = ue2Var.n;
            te2VarA.K = v27Var.g();
            ue2Var2 = new ue2(te2VarA);
        } else {
            ue2Var2 = null;
        }
        this.b = ue2Var2;
        this.c = new ArrayList();
        this.h = 0;
        this.i = sq7.c;
        this.j = -9223372036854775807L;
    }

    public final void a() {
        if (this.h == 5) {
            return;
        }
        this.a.reset();
        this.h = 5;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0084 */
    /* JADX WARN: Code duplicated, block: B:37:0x008c */
    /* JADX WARN: Code duplicated, block: B:41:0x00b8 */
    /* JADX WARN: Code duplicated, block: B:67:0x007e */
    public final int b(b12 b12Var, ka2 ka2Var) throws b15 {
        int i;
        long j;
        u27 u27Var;
        int i2;
        int i3 = this.h;
        t78.s((i3 == 0 || i3 == 5) ? false : true);
        if (this.h == 1) {
            int iC = b12Var.getLength() != -1 ? ml6.c(b12Var.getLength()) : 1024;
            if (iC > this.e.length) {
                this.e = new byte[iC];
            }
            this.g = 0;
            this.h = 2;
        }
        int i4 = this.h;
        ArrayList arrayList = this.c;
        if (i4 == 2) {
            byte[] bArr = this.e;
            if (bArr.length == this.g) {
                this.e = Arrays.copyOf(bArr, bArr.length + 1024);
            }
            byte[] bArr2 = this.e;
            int i5 = this.g;
            int i6 = b12Var.read(bArr2, i5, bArr2.length - i5);
            if (i6 != -1) {
                this.g += i6;
            }
            long length = b12Var.getLength();
            if (length != -1) {
                i = 0;
                if (this.g == length) {
                    try {
                        j = this.j;
                        if (j != -9223372036854775807L) {
                            u27Var = new u27(j, true);
                        } else {
                            u27Var = u27.c;
                        }
                        this.a.f(this.e, 0, this.g, u27Var, new k84(13, this));
                        Collections.sort(arrayList);
                        this.i = new long[arrayList.size()];
                        for (i2 = i; i2 < arrayList.size(); i2++) {
                            this.i[i2] = ((p27) arrayList.get(i2)).x;
                        }
                        this.e = sq7.b;
                        this.h = 4;
                    } catch (RuntimeException e) {
                        throw b15.a(e, "SubtitleParser failed.");
                    }
                }
            } else {
                i = 0;
            }
            if (i6 == -1) {
                try {
                    j = this.j;
                    if (j != -9223372036854775807L) {
                        u27Var = new u27(j, true);
                    } else {
                        u27Var = u27.c;
                    }
                    this.a.f(this.e, 0, this.g, u27Var, new k84(13, this));
                    Collections.sort(arrayList);
                    this.i = new long[arrayList.size()];
                    while (i2 < arrayList.size()) {
                        this.i[i2] = ((p27) arrayList.get(i2)).x;
                    }
                    this.e = sq7.b;
                    this.h = 4;
                } catch (RuntimeException e2) {
                    throw b15.a(e2, "SubtitleParser failed.");
                }
            }
        } else {
            i = 0;
        }
        if (this.h == 3) {
            if (b12Var.n(b12Var.getLength() != -1 ? ml6.c(b12Var.getLength()) : 1024) == -1) {
                long j2 = this.j;
                for (int iF = j2 == -9223372036854775807L ? i : sq7.f(this.i, j2, true); iF < arrayList.size(); iF++) {
                    g((p27) arrayList.get(iF));
                }
                this.h = 4;
            }
        }
        if (this.h == 4) {
            return -1;
        }
        return i;
    }

    public final boolean c(b12 b12Var) {
        return true;
    }

    public final void d(long j, long j2) {
        int i = this.h;
        t78.s((i == 0 || i == 5) ? false : true);
        this.j = j2;
        if (this.h == 2) {
            this.h = 1;
        }
        if (this.h == 4) {
            this.h = 3;
        }
    }

    public final void f(c12 c12Var) {
        t78.s(this.h == 0);
        pd7 pd7VarU = c12Var.u(0, 3);
        this.f = pd7VarU;
        ue2 ue2Var = this.b;
        if (ue2Var != null) {
            pd7VarU.g(ue2Var);
            c12Var.o();
            c12Var.v(new k43(-9223372036854775807L, new long[]{0}, new long[]{0}));
        }
        this.h = 1;
    }

    public final void g(p27 p27Var) {
        this.f.getClass();
        byte[] bArr = p27Var.y;
        int length = bArr.length;
        y05 y05Var = this.d;
        y05Var.getClass();
        y05Var.L(bArr, bArr.length);
        this.f.e(length, y05Var);
        this.f.a(p27Var.x, 1, length, 0, null);
    }
}
