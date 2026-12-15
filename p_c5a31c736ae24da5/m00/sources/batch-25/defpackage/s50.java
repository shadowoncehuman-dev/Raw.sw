package defpackage;

import java.io.Closeable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class s50 implements Closeable {
    public byte[] B;
    public v50 x;
    public boolean y;
    public hi6 z;
    public long A = -1L;
    public int C = -1;
    public int D = -1;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.x == null) {
            a66.m("not attached to a buffer");
            return;
        }
        this.x = null;
        this.z = null;
        this.A = -1L;
        this.B = null;
        this.C = -1;
        this.D = -1;
    }

    public final void e() {
        v50 v50Var = this.x;
        if (v50Var == null) {
            a66.m("not attached to a buffer");
            return;
        }
        if (!this.y) {
            a66.m("expandBuffer() only permitted for read/write buffers");
            return;
        }
        long j = v50Var.y;
        hi6 hi6VarD0 = v50Var.D0(1);
        int i = 8192 - hi6VarD0.c;
        hi6VarD0.c = 8192;
        v50Var.y = ((long) i) + j;
        this.z = hi6VarD0;
        this.A = j;
        this.B = hi6VarD0.a;
        this.C = 8192 - i;
        this.D = 8192;
    }

    public final int i() {
        long j = this.A;
        v50 v50Var = this.x;
        v50Var.getClass();
        if (j != v50Var.y) {
            long j2 = this.A;
            return j2 == -1 ? q(0L) : q(j2 + ((long) (this.D - this.C)));
        }
        a66.m("no more bytes");
        return 0;
    }

    public final void p(long j) {
        v50 v50Var = this.x;
        if (v50Var == null) {
            a66.m("not attached to a buffer");
            return;
        }
        if (!this.y) {
            a66.m("resizeBuffer() only permitted for read/write buffers");
            return;
        }
        long j2 = v50Var.y;
        if (j <= j2) {
            if (j < 0) {
                p70.q(dr0.g(j, "newSize < 0: "));
                return;
            }
            long j3 = j2 - j;
            while (j3 > 0) {
                hi6 hi6Var = v50Var.x;
                hi6Var.getClass();
                hi6 hi6Var2 = hi6Var.g;
                hi6Var2.getClass();
                int i = hi6Var2.c;
                long j4 = i - hi6Var2.b;
                if (j4 > j3) {
                    hi6Var2.c = i - ((int) j3);
                    break;
                } else {
                    v50Var.x = hi6Var2.a();
                    pi6.a(hi6Var2);
                    j3 -= j4;
                }
            }
            this.z = null;
            this.A = j;
            this.B = null;
            this.C = -1;
            this.D = -1;
        } else if (j > j2) {
            long j5 = j - j2;
            int i2 = 1;
            boolean z = true;
            for (long j6 = 0; j5 > j6; j6 = 0) {
                hi6 hi6VarD0 = v50Var.D0(i2);
                int iMin = (int) Math.min(j5, 8192 - hi6VarD0.c);
                int i3 = hi6VarD0.c + iMin;
                hi6VarD0.c = i3;
                j5 -= (long) iMin;
                if (z) {
                    this.z = hi6VarD0;
                    this.A = j2;
                    this.B = hi6VarD0.a;
                    this.C = i3 - iMin;
                    this.D = i3;
                    z = false;
                }
                i2 = 1;
            }
        }
        v50Var.y = j;
    }

    public final int q(long j) {
        v50 v50Var = this.x;
        if (v50Var == null) {
            a66.m("not attached to a buffer");
            return 0;
        }
        if (j >= -1) {
            long j2 = v50Var.y;
            if (j <= j2) {
                if (j == -1 || j == j2) {
                    this.z = null;
                    this.A = j;
                    this.B = null;
                    this.C = -1;
                    this.D = -1;
                    return -1;
                }
                hi6 hi6Var = v50Var.x;
                hi6 hi6Var2 = this.z;
                long j3 = 0;
                if (hi6Var2 != null) {
                    long j4 = this.A - ((long) (this.C - hi6Var2.b));
                    if (j4 > j) {
                        hi6Var2 = hi6Var;
                        hi6Var = hi6Var2;
                        j2 = j4;
                    } else {
                        j3 = j4;
                    }
                } else {
                    hi6Var2 = hi6Var;
                }
                if (j2 - j > j - j3) {
                    while (true) {
                        hi6Var2.getClass();
                        long j5 = ((long) (hi6Var2.c - hi6Var2.b)) + j3;
                        if (j < j5) {
                            break;
                        }
                        hi6Var2 = hi6Var2.f;
                        j3 = j5;
                    }
                } else {
                    while (j2 > j) {
                        hi6Var.getClass();
                        hi6Var = hi6Var.g;
                        hi6Var.getClass();
                        j2 -= (long) (hi6Var.c - hi6Var.b);
                    }
                    hi6Var2 = hi6Var;
                    j3 = j2;
                }
                if (this.y) {
                    hi6Var2.getClass();
                    if (hi6Var2.d) {
                        byte[] bArr = hi6Var2.a;
                        hi6 hi6Var3 = new hi6(Arrays.copyOf(bArr, bArr.length), hi6Var2.b, hi6Var2.c, false, true);
                        if (v50Var.x == hi6Var2) {
                            v50Var.x = hi6Var3;
                        }
                        hi6Var2.b(hi6Var3);
                        hi6 hi6Var4 = hi6Var3.g;
                        hi6Var4.getClass();
                        hi6Var4.a();
                        hi6Var2 = hi6Var3;
                    }
                }
                this.z = hi6Var2;
                this.A = j;
                hi6Var2.getClass();
                this.B = hi6Var2.a;
                int i = hi6Var2.b + ((int) (j - j3));
                this.C = i;
                int i2 = hi6Var2.c;
                this.D = i2;
                return i2 - i;
            }
        }
        StringBuilder sbL = bv0.l(j, "offset=", " > size=");
        sbL.append(v50Var.y);
        throw new ArrayIndexOutOfBoundsException(sbL.toString());
    }
}
