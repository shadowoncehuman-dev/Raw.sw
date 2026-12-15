package defpackage;

import android.graphics.Bitmap;
import android.os.Trace;
import androidx.media3.exoplayer.image.ImageOutput;
import io.sentry.a2;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a23 extends py {
    public final h10 P;
    public final i61 Q;
    public final ArrayDeque R;
    public boolean S;
    public boolean T;
    public z13 U;
    public long V;
    public long W;
    public int X;
    public int Y;
    public ue2 Z;
    public i10 a0;
    public i61 b0;
    public ImageOutput c0;
    public Bitmap d0;
    public boolean e0;
    public ud0 f0;
    public ud0 g0;
    public int h0;
    public boolean i0;

    public a23(h10 h10Var) {
        super(4);
        this.P = h10Var;
        this.c0 = ImageOutput.a;
        this.Q = new i61(0);
        this.U = z13.c;
        this.R = new ArrayDeque();
        this.W = -9223372036854775807L;
        this.V = -9223372036854775807L;
        this.X = 0;
        this.Y = 1;
    }

    @Override // defpackage.py
    public final int D(ue2 ue2Var) {
        this.P.getClass();
        return h10.b(ue2Var);
    }

    /* JADX WARN: Code duplicated, block: B:45:0x008a */
    /* JADX WARN: Code duplicated, block: B:46:0x008c */
    /* JADX WARN: Code duplicated, block: B:47:0x00bf */
    /* JADX WARN: Code duplicated, block: B:51:0x00d9 */
    /* JADX WARN: Code duplicated, block: B:52:0x00db */
    /* JADX WARN: Code duplicated, block: B:55:0x00e0 */
    /* JADX WARN: Code duplicated, block: B:56:0x00e2 */
    /* JADX WARN: Code duplicated, block: B:57:0x00e4 */
    /* JADX WARN: Code duplicated, block: B:58:0x00e6 */
    /* JADX WARN: Code duplicated, block: B:60:0x00ea */
    /* JADX WARN: Code duplicated, block: B:72:0x0126 */
    /* JADX WARN: Code duplicated, block: B:74:0x013f */
    public final boolean G(long j) throws fx1 {
        boolean z;
        ud0 ud0Var;
        boolean z2;
        int i;
        int i2;
        int i3;
        ue2 ue2Var;
        Bitmap bitmapCreateBitmap;
        Bitmap bitmap = this.d0;
        if ((bitmap == null || this.f0 != null) && (this.Y != 0 || this.E == 2)) {
            ArrayDeque arrayDeque = this.R;
            if (bitmap == null) {
                this.a0.getClass();
                g10 g10Var = (g10) this.a0.l();
                if (g10Var != null) {
                    if (!g10Var.i(4)) {
                        t78.o(g10Var.B, "Non-EOS buffer came back from the decoder without bitmap.");
                        this.d0 = g10Var.B;
                        g10Var.y();
                        if (this.e0 && this.d0 != null && this.f0 != null) {
                            this.Z.getClass();
                            ue2 ue2Var2 = this.Z;
                            int i4 = ue2Var2.M;
                            int i5 = ue2Var2.N;
                            z = ((i4 != 1 && i5 == 1) || i4 == -1 || i5 == -1) ? false : true;
                            ud0Var = this.f0;
                            if (((Bitmap) ud0Var.z) == null) {
                                if (z) {
                                    int i6 = ud0Var.x;
                                    this.d0.getClass();
                                    int width = this.d0.getWidth();
                                    ue2 ue2Var3 = this.Z;
                                    ue2Var3.getClass();
                                    int i7 = width / ue2Var3.M;
                                    int height = this.d0.getHeight();
                                    ue2 ue2Var4 = this.Z;
                                    ue2Var4.getClass();
                                    int i8 = height / ue2Var4.N;
                                    int i9 = this.Z.M;
                                    bitmapCreateBitmap = Bitmap.createBitmap(this.d0, (i6 % i9) * i7, (i6 / i9) * i8, i7, i8);
                                } else {
                                    bitmapCreateBitmap = this.d0;
                                    bitmapCreateBitmap.getClass();
                                }
                                ud0Var.z = bitmapCreateBitmap;
                            }
                            Bitmap bitmap2 = (Bitmap) this.f0.z;
                            bitmap2.getClass();
                            long j2 = this.f0.y;
                            long j3 = j2 - j;
                            if (this.E == 2) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            i = this.Y;
                            if (i != 0) {
                                if (i != 1) {
                                    z2 = true;
                                } else {
                                    if (i == 3) {
                                        a2.f();
                                        return false;
                                    }
                                    z2 = false;
                                }
                            }
                            if (!z2 || j3 < 30000) {
                                this.c0.onImageAvailable(j2 - this.U.b, bitmap2);
                                ud0 ud0Var2 = this.f0;
                                ud0Var2.getClass();
                                long j4 = ud0Var2.y;
                                this.V = j4;
                                while (!arrayDeque.isEmpty() && j4 >= ((z13) arrayDeque.peek()).a) {
                                    this.U = (z13) arrayDeque.removeFirst();
                                }
                                this.Y = 3;
                                if (z) {
                                    ud0 ud0Var3 = this.f0;
                                    ud0Var3.getClass();
                                    i2 = ud0Var3.x;
                                    ue2 ue2Var5 = this.Z;
                                    ue2Var5.getClass();
                                    i3 = ue2Var5.N;
                                    ue2Var = this.Z;
                                    ue2Var.getClass();
                                    if (i2 == (i3 * ue2Var.M) - 1) {
                                        this.d0 = null;
                                    }
                                } else {
                                    this.d0 = null;
                                }
                                this.f0 = this.g0;
                                this.g0 = null;
                                return true;
                            }
                        }
                    } else {
                        if (this.X == 3) {
                            J();
                            this.Z.getClass();
                            I();
                            return false;
                        }
                        g10Var.y();
                        if (arrayDeque.isEmpty()) {
                            this.T = true;
                            return false;
                        }
                    }
                }
            } else if (this.e0) {
                this.Z.getClass();
                ue2 ue2Var6 = this.Z;
                int i10 = ue2Var6.M;
                int i11 = ue2Var6.N;
                if (i10 != 1) {
                }
                ud0Var = this.f0;
                if (((Bitmap) ud0Var.z) == null) {
                    if (z) {
                        int i12 = ud0Var.x;
                        this.d0.getClass();
                        int width2 = this.d0.getWidth();
                        ue2 ue2Var7 = this.Z;
                        ue2Var7.getClass();
                        int i13 = width2 / ue2Var7.M;
                        int height2 = this.d0.getHeight();
                        ue2 ue2Var8 = this.Z;
                        ue2Var8.getClass();
                        int i14 = height2 / ue2Var8.N;
                        int i15 = this.Z.M;
                        bitmapCreateBitmap = Bitmap.createBitmap(this.d0, (i12 % i15) * i13, (i12 / i15) * i14, i13, i14);
                    } else {
                        bitmapCreateBitmap = this.d0;
                        bitmapCreateBitmap.getClass();
                    }
                    ud0Var.z = bitmapCreateBitmap;
                }
                Bitmap bitmap3 = (Bitmap) this.f0.z;
                bitmap3.getClass();
                long j5 = this.f0.y;
                long j6 = j5 - j;
                if (this.E == 2) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                i = this.Y;
                if (i != 0) {
                    if (i != 1) {
                        z2 = true;
                    } else {
                        if (i == 3) {
                            a2.f();
                            return false;
                        }
                        z2 = false;
                    }
                }
                if (!z2) {
                }
                this.c0.onImageAvailable(j5 - this.U.b, bitmap3);
                ud0 ud0Var4 = this.f0;
                ud0Var4.getClass();
                long j7 = ud0Var4.y;
                this.V = j7;
                while (!arrayDeque.isEmpty()) {
                    this.U = (z13) arrayDeque.removeFirst();
                }
                this.Y = 3;
                if (z) {
                    ud0 ud0Var5 = this.f0;
                    ud0Var5.getClass();
                    i2 = ud0Var5.x;
                    ue2 ue2Var9 = this.Z;
                    ue2Var9.getClass();
                    i3 = ue2Var9.N;
                    ue2Var = this.Z;
                    ue2Var.getClass();
                    if (i2 == (i3 * ue2Var.M) - 1) {
                        this.d0 = null;
                    }
                } else {
                    this.d0 = null;
                }
                this.f0 = this.g0;
                this.g0 = null;
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x002f */
    /* JADX WARN: Code duplicated, block: B:21:0x0038 */
    /* JADX WARN: Code duplicated, block: B:23:0x004e */
    /* JADX WARN: Code duplicated, block: B:25:0x0056 */
    /* JADX WARN: Code duplicated, block: B:27:0x0059 */
    /* JADX WARN: Code duplicated, block: B:30:0x005e */
    /* JADX WARN: Code duplicated, block: B:32:0x0062 */
    /* JADX WARN: Code duplicated, block: B:36:0x0073 */
    /* JADX WARN: Code duplicated, block: B:38:0x007e */
    /* JADX WARN: Code duplicated, block: B:39:0x0080 */
    /* JADX WARN: Code duplicated, block: B:41:0x0083 */
    /* JADX WARN: Code duplicated, block: B:44:0x00a6 */
    /* JADX WARN: Code duplicated, block: B:45:0x00aa */
    /* JADX WARN: Code duplicated, block: B:47:0x00c1 */
    /* JADX WARN: Code duplicated, block: B:52:0x00d0 */
    /* JADX WARN: Code duplicated, block: B:60:0x00e1 */
    /* JADX WARN: Code duplicated, block: B:69:0x00fb */
    /* JADX WARN: Code duplicated, block: B:75:0x0105 */
    /* JADX WARN: Code duplicated, block: B:80:0x010d */
    /* JADX WARN: Code duplicated, block: B:83:0x011e */
    /* JADX WARN: Code duplicated, block: B:85:0x0123 */
    /* JADX WARN: Code duplicated, block: B:87:0x0134 */
    /* JADX WARN: Code duplicated, block: B:88:0x0137 */
    /* JADX WARN: Code duplicated, block: B:91:0x0143 */
    public final boolean H(long j) {
        int i;
        i61 i61Var;
        int iY;
        ByteBuffer byteBuffer;
        i61 i61Var2;
        boolean z;
        i61 i61Var3;
        long j2;
        boolean z2;
        ud0 ud0Var;
        boolean z3;
        ue2 ue2Var;
        boolean z4;
        boolean z5;
        ue2 ue2Var2;
        int i2;
        i61 i61Var4;
        if (!this.e0 || this.f0 == null) {
            d68 d68Var = this.z;
            d68Var.l();
            i10 i10Var = this.a0;
            if (i10Var != null && this.X != 3 && !this.S) {
                if (this.b0 == null) {
                    i61 i61Var5 = (i61) i10Var.e();
                    this.b0 = i61Var5;
                    if (i61Var5 != null) {
                        i = this.X;
                        i61Var = this.b0;
                        if (i == 2) {
                            i61Var.getClass();
                            ((w50) this.b0).y = 4;
                            i10 i10Var2 = this.a0;
                            i10Var2.getClass();
                            i10Var2.m(this.b0);
                            this.b0 = null;
                            this.X = 3;
                            return false;
                        }
                        iY = y(d68Var, i61Var, 0);
                        if (iY != -5) {
                            ue2 ue2Var3 = (ue2) d68Var.z;
                            ue2Var3.getClass();
                            this.Z = ue2Var3;
                            this.i0 = true;
                            this.X = 2;
                            return true;
                        }
                        if (iY != -4) {
                            this.b0.A();
                            byteBuffer = this.b0.B;
                            if (byteBuffer != null || byteBuffer.remaining() <= 0) {
                                i61Var2 = this.b0;
                                i61Var2.getClass();
                                if (i61Var2.i(4)) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                            } else {
                                z = true;
                            }
                            if (z) {
                                i61 i61Var6 = this.b0;
                                i61Var6.getClass();
                                i61Var6.z = this.Z;
                                i10 i10Var3 = this.a0;
                                i10Var3.getClass();
                                i61 i61Var7 = this.b0;
                                i61Var7.getClass();
                                i10Var3.m(i61Var7);
                                this.h0 = 0;
                            }
                            i61Var3 = this.b0;
                            i61Var3.getClass();
                            if (i61Var3.i(4)) {
                                this.e0 = true;
                            } else {
                                int i3 = this.h0;
                                j2 = i61Var3.D;
                                ud0 ud0Var2 = new ud0();
                                ud0Var2.x = i3;
                                ud0Var2.y = j2;
                                this.g0 = ud0Var2;
                                this.h0 = i3 + 1;
                                if (this.e0) {
                                    this.f0 = this.g0;
                                    this.g0 = null;
                                } else {
                                    if (j2 - 30000 <= j || j > 30000 + j2) {
                                        z2 = false;
                                    } else {
                                        z2 = true;
                                    }
                                    ud0Var = this.f0;
                                    if (ud0Var != null || ud0Var.y > j || j >= j2) {
                                        z3 = false;
                                    } else {
                                        z3 = true;
                                    }
                                    ue2Var = this.Z;
                                    ue2Var.getClass();
                                    if (ue2Var.M != -1 || (i2 = (ue2Var2 = this.Z).N) == -1 || i3 == (i2 * ue2Var2.M) - 1) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                    if (!z2 || z3 || z4) {
                                        z5 = true;
                                    } else {
                                        z5 = false;
                                    }
                                    this.e0 = z5;
                                    if (z3 || z2) {
                                        this.f0 = this.g0;
                                        this.g0 = null;
                                    }
                                }
                            }
                            i61Var4 = this.b0;
                            i61Var4.getClass();
                            if (i61Var4.i(4)) {
                                this.S = true;
                                this.b0 = null;
                                return false;
                            }
                            long j3 = this.W;
                            i61 i61Var8 = this.b0;
                            i61Var8.getClass();
                            this.W = Math.max(j3, i61Var8.D);
                            if (z) {
                                this.b0 = null;
                            } else {
                                i61 i61Var9 = this.b0;
                                i61Var9.getClass();
                                i61Var9.x();
                            }
                            return !this.e0;
                        }
                        if (iY != -3) {
                            a2.f();
                            return false;
                        }
                    }
                } else {
                    i = this.X;
                    i61Var = this.b0;
                    if (i == 2) {
                        i61Var.getClass();
                        ((w50) this.b0).y = 4;
                        i10 i10Var4 = this.a0;
                        i10Var4.getClass();
                        i10Var4.m(this.b0);
                        this.b0 = null;
                        this.X = 3;
                        return false;
                    }
                    iY = y(d68Var, i61Var, 0);
                    if (iY != -5) {
                        ue2 ue2Var4 = (ue2) d68Var.z;
                        ue2Var4.getClass();
                        this.Z = ue2Var4;
                        this.i0 = true;
                        this.X = 2;
                        return true;
                    }
                    if (iY != -4) {
                        this.b0.A();
                        byteBuffer = this.b0.B;
                        if (byteBuffer != null) {
                            i61Var2 = this.b0;
                            i61Var2.getClass();
                            if (i61Var2.i(4)) {
                                z = true;
                            } else {
                                z = false;
                            }
                        } else {
                            i61Var2 = this.b0;
                            i61Var2.getClass();
                            if (i61Var2.i(4)) {
                                z = true;
                            } else {
                                z = false;
                            }
                        }
                        if (z) {
                            i61 i61Var10 = this.b0;
                            i61Var10.getClass();
                            i61Var10.z = this.Z;
                            i10 i10Var5 = this.a0;
                            i10Var5.getClass();
                            i61 i61Var11 = this.b0;
                            i61Var11.getClass();
                            i10Var5.m(i61Var11);
                            this.h0 = 0;
                        }
                        i61Var3 = this.b0;
                        i61Var3.getClass();
                        if (i61Var3.i(4)) {
                            this.e0 = true;
                        } else {
                            int i4 = this.h0;
                            j2 = i61Var3.D;
                            ud0 ud0Var3 = new ud0();
                            ud0Var3.x = i4;
                            ud0Var3.y = j2;
                            this.g0 = ud0Var3;
                            this.h0 = i4 + 1;
                            if (this.e0) {
                                this.f0 = this.g0;
                                this.g0 = null;
                            } else {
                                if (j2 - 30000 <= j) {
                                    z2 = false;
                                } else {
                                    z2 = false;
                                }
                                ud0Var = this.f0;
                                if (ud0Var != null) {
                                    z3 = false;
                                } else {
                                    z3 = false;
                                }
                                ue2Var = this.Z;
                                ue2Var.getClass();
                                if (ue2Var.M != -1) {
                                    z4 = true;
                                } else {
                                    z4 = true;
                                }
                                if (z2) {
                                    z5 = true;
                                } else {
                                    z5 = true;
                                }
                                this.e0 = z5;
                                if (z3) {
                                    this.f0 = this.g0;
                                    this.g0 = null;
                                } else {
                                    this.f0 = this.g0;
                                    this.g0 = null;
                                }
                            }
                        }
                        i61Var4 = this.b0;
                        i61Var4.getClass();
                        if (i61Var4.i(4)) {
                            this.S = true;
                            this.b0 = null;
                            return false;
                        }
                        long j4 = this.W;
                        i61 i61Var12 = this.b0;
                        i61Var12.getClass();
                        this.W = Math.max(j4, i61Var12.D);
                        if (z) {
                            this.b0 = null;
                        } else {
                            i61 i61Var13 = this.b0;
                            i61Var13.getClass();
                            i61Var13.x();
                        }
                        return !this.e0;
                    }
                    if (iY != -3) {
                        a2.f();
                        return false;
                    }
                }
            }
        }
        return false;
    }

    public final void I() throws fx1 {
        if (this.i0) {
            ue2 ue2Var = this.Z;
            ue2Var.getClass();
            h10 h10Var = this.P;
            h10Var.getClass();
            int iB = h10.b(ue2Var);
            if (iB != py.b(4, 0, 0, 0) && iB != py.b(3, 0, 0, 0)) {
                throw d(new jz2("Provided decoder factory can't create decoder for format."), this.Z, false, 4005);
            }
            i10 i10Var = this.a0;
            if (i10Var != null) {
                i10Var.a();
            }
            this.a0 = new i10(h10Var.x);
            this.i0 = false;
        }
    }

    public final void J() {
        this.b0 = null;
        this.X = 0;
        this.W = -9223372036854775807L;
        i10 i10Var = this.a0;
        if (i10Var != null) {
            i10Var.a();
            this.a0 = null;
        }
    }

    @Override // defpackage.py, defpackage.j75
    public final void c(int i, Object obj) {
        if (i != 15) {
            return;
        }
        ImageOutput imageOutput = obj instanceof ImageOutput ? (ImageOutput) obj : null;
        if (imageOutput == null) {
            imageOutput = ImageOutput.a;
        }
        this.c0 = imageOutput;
    }

    @Override // defpackage.py
    public final String k() {
        return "ImageRenderer";
    }

    @Override // defpackage.py
    public final boolean m() {
        return this.T;
    }

    @Override // defpackage.py
    public final boolean o() {
        int i = this.Y;
        if (i != 3) {
            return i == 0 && this.e0;
        }
        return true;
    }

    @Override // defpackage.py
    public final void p() {
        this.Z = null;
        this.U = z13.c;
        this.R.clear();
        J();
        this.c0.a();
    }

    @Override // defpackage.py
    public final void q(boolean z, boolean z2) {
        this.Y = z2 ? 1 : 0;
    }

    @Override // defpackage.py
    public final void r(boolean z, boolean z2, long j) {
        this.Y = Math.min(this.Y, 1);
        this.T = false;
        this.S = false;
        this.d0 = null;
        this.f0 = null;
        this.g0 = null;
        this.e0 = false;
        this.b0 = null;
        i10 i10Var = this.a0;
        if (i10Var != null) {
            i10Var.flush();
        }
        this.R.clear();
    }

    @Override // defpackage.py
    public final void s() {
        J();
    }

    @Override // defpackage.py
    public final void t() {
        J();
        this.Y = Math.min(this.Y, 1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0023, code lost:
    
        if (r2 >= r6) goto L15;
     */
    @Override // defpackage.py
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void w(ue2[] r5, long r6, long r8, z84 r10) {
        /*
            r4 = this;
            z13 r5 = r4.U
            long r5 = r5.b
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r5 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r5 == 0) goto L31
            java.util.ArrayDeque r5 = r4.R
            boolean r6 = r5.isEmpty()
            if (r6 == 0) goto L26
            long r6 = r4.W
            int r10 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r10 == 0) goto L31
            long r2 = r4.V
            int r10 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r10 == 0) goto L26
            int r6 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r6 < 0) goto L26
            goto L31
        L26:
            z13 r6 = new z13
            long r0 = r4.W
            r6.<init>(r0, r8)
            r5.add(r6)
            return
        L31:
            z13 r5 = new z13
            r5.<init>(r0, r8)
            r4.U = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a23.w(ue2[], long, long, z84):void");
    }

    @Override // defpackage.py
    public final void z(long j, long j2) throws fx1 {
        if (this.T) {
            return;
        }
        if (this.Z == null) {
            d68 d68Var = this.z;
            d68Var.l();
            i61 i61Var = this.Q;
            i61Var.x();
            int iY = y(d68Var, i61Var, 2);
            if (iY != -5) {
                if (iY == -4) {
                    t78.s(i61Var.i(4));
                    this.S = true;
                    this.T = true;
                    return;
                }
                return;
            }
            ue2 ue2Var = (ue2) d68Var.z;
            ue2Var.getClass();
            this.Z = ue2Var;
            this.i0 = true;
        }
        if (this.a0 == null) {
            I();
        }
        try {
            Trace.beginSection("drainAndFeedDecoder");
            while (G(j)) {
            }
            while (H(j)) {
            }
            Trace.endSection();
        } catch (jz2 e) {
            throw d(e, null, false, 4003);
        }
    }
}
