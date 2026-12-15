package defpackage;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.os.SystemClock;
import android.view.Choreographer;
import android.view.Surface;
import io.sentry.a2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class zt7 {
    public final y44 a;
    public final eu7 b;
    public final long c;
    public boolean d;
    public long g;
    public boolean j;
    public boolean m;
    public boolean n;
    public int e = 0;
    public long f = -9223372036854775807L;
    public long h = -9223372036854775807L;
    public long i = -9223372036854775807L;
    public float k = 1.0f;
    public j57 l = j57.a;

    public zt7(Context context, y44 y44Var, long j) {
        this.a = y44Var;
        this.c = j;
        this.b = new eu7(context);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01bc */
    /* JADX WARN: Code duplicated, block: B:101:0x01bf */
    /* JADX WARN: Code duplicated, block: B:103:0x01c8 */
    /* JADX WARN: Code duplicated, block: B:106:0x01de */
    /* JADX WARN: Code duplicated, block: B:109:0x01fe */
    /* JADX WARN: Code duplicated, block: B:110:0x0200 */
    /* JADX WARN: Code duplicated, block: B:111:0x0204 */
    /* JADX WARN: Code duplicated, block: B:114:0x0216 */
    /* JADX WARN: Code duplicated, block: B:115:0x021a */
    /* JADX WARN: Code duplicated, block: B:147:0x02a0 */
    /* JADX WARN: Code duplicated, block: B:150:0x02ad */
    /* JADX WARN: Code duplicated, block: B:152:0x02af */
    /* JADX WARN: Code duplicated, block: B:161:0x02c3 */
    /* JADX WARN: Code duplicated, block: B:24:0x0082 */
    /* JADX WARN: Code duplicated, block: B:86:0x0178 */
    /* JADX WARN: Code duplicated, block: B:87:0x0179 */
    /* JADX WARN: Code duplicated, block: B:94:0x019b */
    /* JADX WARN: Code duplicated, block: B:96:0x01a5 */
    /* JADX WARN: Code duplicated, block: B:98:0x01af */
    /* JADX WARN: Multi-variable type inference failed */
    public final int a(long j, long j2, long j3, long j4, boolean z, boolean z2, v40 v40Var) {
        long j5;
        long j6;
        long j7;
        int i;
        int i2;
        boolean z3;
        long jNanoTime;
        eu7 eu7Var;
        long j8;
        int i3;
        int i4;
        bu7 bu7Var;
        long j9;
        long j10;
        long j11;
        long j12;
        long j13;
        boolean z4;
        long j14;
        float f;
        float f2;
        long j15;
        ea2 ea2Var;
        long j16;
        da2 da2Var;
        long j17;
        v40Var.a = -9223372036854775807L;
        v40Var.b = -9223372036854775807L;
        if (this.d && this.f == -9223372036854775807L) {
            this.f = j2;
        }
        if (this.h != j) {
            eu7 eu7Var2 = this.b;
            j5 = -9223372036854775807L;
            long j18 = eu7Var2.n;
            if (j18 != -1) {
                eu7Var2.q = j18;
                eu7Var2.r = eu7Var2.o;
                eu7Var2.s = eu7Var2.p;
                eu7Var2.k = eu7Var2.l;
            }
            eu7Var2.m++;
            ea2 ea2Var2 = eu7Var2.a;
            j6 = 1000;
            long j19 = j * 1000;
            ea2Var2.a.b(j19);
            if (ea2Var2.a.a()) {
                ea2Var2.c = false;
                j7 = 0;
            } else {
                j7 = 0;
                if (ea2Var2.d != -9223372036854775807L) {
                    if (ea2Var2.c) {
                        da2 da2Var2 = ea2Var2.b;
                        long j20 = da2Var2.d;
                        if (j20 == 0 ? false : da2Var2.g[(int) ((j20 - 1) % 15)]) {
                            ea2Var2.b.c();
                            ea2Var2.b.b(ea2Var2.d);
                        }
                    } else {
                        ea2Var2.b.c();
                        ea2Var2.b.b(ea2Var2.d);
                    }
                    ea2Var2.c = true;
                    ea2Var2.b.b(j19);
                }
            }
            if (ea2Var2.c && ea2Var2.b.a()) {
                da2 da2Var3 = ea2Var2.a;
                ea2Var2.a = ea2Var2.b;
                ea2Var2.b = da2Var3;
                ea2Var2.c = false;
            }
            ea2Var2.d = j19;
            ea2Var2.e = ea2Var2.a.a() ? 0 : ea2Var2.e + 1;
            eu7Var2.c();
            this.h = j;
        } else {
            j5 = -9223372036854775807L;
            j6 = 1000;
            j7 = 0;
        }
        long jO = (long) ((j - j2) / ((double) this.k));
        if (this.d) {
            this.l.getClass();
            jO -= sq7.O(SystemClock.elapsedRealtime()) - j3;
        }
        v40Var.a = jO;
        if (!z || z2) {
            if (this.m) {
                long j21 = -30000;
                if (this.i == j5 || this.j) {
                    int i5 = this.e;
                    if (i5 != 0) {
                        if (i5 == 1) {
                            i = 3;
                            i2 = 5;
                        } else if (i5 == 2) {
                            i = 3;
                            i2 = 5;
                            if (j2 >= j4) {
                            }
                        } else {
                            if (i5 != 3) {
                                a2.f();
                                return 0;
                            }
                            this.l.getClass();
                            i = 3;
                            i2 = 5;
                            long jO2 = sq7.O(SystemClock.elapsedRealtime()) - this.g;
                            if (this.d) {
                                long j22 = this.f;
                                if (j22 == j5 || j22 == j2 || jO >= -30000 || jO2 <= 100000) {
                                }
                            }
                        }
                        z3 = true;
                    } else {
                        i = 3;
                        i2 = 5;
                        z3 = this.d;
                    }
                    if (z3) {
                        return 0;
                    }
                    if (this.d && j2 != this.f) {
                        this.l.getClass();
                        jNanoTime = System.nanoTime();
                        eu7Var = this.b;
                        j8 = (v40Var.a * j6) + jNanoTime;
                        if (eu7Var.q != -1) {
                            if (eu7Var.a.a.a()) {
                                ea2Var = eu7Var.a;
                                if (ea2Var.a.a()) {
                                    da2Var = ea2Var.a;
                                    i4 = 2;
                                    j17 = da2Var.e;
                                    i3 = 1;
                                    if (j17 == j7) {
                                        j16 = j7;
                                    } else {
                                        j16 = da2Var.f / j17;
                                    }
                                } else {
                                    i3 = 1;
                                    i4 = 2;
                                    j16 = j5;
                                }
                                f = (eu7Var.m - eu7Var.q) * j16;
                                f2 = eu7Var.i;
                            } else {
                                i3 = 1;
                                i4 = 2;
                                f = (j - eu7Var.s) * j6;
                                f2 = eu7Var.i;
                            }
                            j15 = eu7Var.r + ((long) (f / f2));
                            if (Math.abs(j8 - j15) <= 20000000) {
                                j8 = j15;
                            } else {
                                eu7Var.b();
                            }
                        } else {
                            i3 = 1;
                            i4 = 2;
                            j21 = -30000;
                        }
                        eu7Var.n = eu7Var.m;
                        eu7Var.o = j8;
                        eu7Var.p = j;
                        bu7Var = eu7Var.c;
                        if (bu7Var == null) {
                            j12 = jNanoTime;
                        } else {
                            j9 = bu7Var.z;
                            long j23 = eu7Var.c.A;
                            if (j9 != j5 || j23 == j5) {
                                j12 = jNanoTime;
                            } else {
                                long j24 = (((j8 - j9) / j23) * j23) + j9;
                                if (j8 <= j24) {
                                    j10 = j24 - j23;
                                } else {
                                    j24 += j23;
                                    j10 = j24;
                                }
                                long j25 = j24 - j8;
                                long j26 = j8 - j10;
                                long jAbs = Math.abs(j25 - j26);
                                if (jAbs < j23 / 2) {
                                    j11 = j10;
                                    long j27 = j23 / 4;
                                    if (jAbs < j27) {
                                        j12 = jNanoTime;
                                        long j28 = eu7Var.k;
                                        if (j28 != j7) {
                                            eu7Var.l = j28;
                                        } else {
                                            if (j25 < j26) {
                                                j27 = -j27;
                                            }
                                            eu7Var.l = j27;
                                        }
                                    } else {
                                        j12 = jNanoTime;
                                        eu7Var.l = j7;
                                    }
                                } else {
                                    j11 = j10;
                                    j12 = jNanoTime;
                                    eu7Var.l = eu7Var.k;
                                }
                                if (j25 + eu7Var.l >= j26) {
                                    j24 = j11;
                                }
                                j8 = j24 - ((j23 * 80) / 100);
                            }
                        }
                        v40Var.b = j8;
                        j13 = (j8 - j12) / j6;
                        v40Var.a = j13;
                        if (this.i != j5 || this.j) {
                            z4 = 0;
                        } else {
                            z4 = i3;
                        }
                        if (this.a.O0(j13, j2, z2, z4)) {
                            return 4;
                        }
                        j14 = v40Var.a;
                        if (j14 >= j21 && !z2) {
                            return z4 != 0 ? i : i4;
                        }
                        if (j14 > 50000) {
                            return i3;
                        }
                    }
                    return i2;
                }
                i = 3;
                i2 = 5;
                z3 = false;
                if (z3) {
                    return 0;
                }
                if (this.d) {
                    this.l.getClass();
                    jNanoTime = System.nanoTime();
                    eu7Var = this.b;
                    j8 = (v40Var.a * j6) + jNanoTime;
                    if (eu7Var.q != -1) {
                        if (eu7Var.a.a.a()) {
                            ea2Var = eu7Var.a;
                            if (ea2Var.a.a()) {
                                da2Var = ea2Var.a;
                                i4 = 2;
                                j17 = da2Var.e;
                                i3 = 1;
                                if (j17 == j7) {
                                    j16 = j7;
                                } else {
                                    j16 = da2Var.f / j17;
                                }
                            } else {
                                i3 = 1;
                                i4 = 2;
                                j16 = j5;
                            }
                            f = (eu7Var.m - eu7Var.q) * j16;
                            f2 = eu7Var.i;
                        } else {
                            i3 = 1;
                            i4 = 2;
                            f = (j - eu7Var.s) * j6;
                            f2 = eu7Var.i;
                        }
                        j15 = eu7Var.r + ((long) (f / f2));
                        if (Math.abs(j8 - j15) <= 20000000) {
                            j8 = j15;
                        } else {
                            eu7Var.b();
                        }
                    } else {
                        i3 = 1;
                        i4 = 2;
                        j21 = -30000;
                    }
                    eu7Var.n = eu7Var.m;
                    eu7Var.o = j8;
                    eu7Var.p = j;
                    bu7Var = eu7Var.c;
                    if (bu7Var == null) {
                        j12 = jNanoTime;
                    } else {
                        j9 = bu7Var.z;
                        long j29 = eu7Var.c.A;
                        if (j9 != j5) {
                            j12 = jNanoTime;
                        } else {
                            j12 = jNanoTime;
                        }
                    }
                    v40Var.b = j8;
                    j13 = (j8 - j12) / j6;
                    v40Var.a = j13;
                    if (this.i != j5) {
                        z4 = 0;
                    } else {
                        z4 = 0;
                    }
                    if (this.a.O0(j13, j2, z2, z4)) {
                        return 4;
                    }
                    j14 = v40Var.a;
                    if (j14 >= j21) {
                    }
                    if (j14 > 50000) {
                        return i3;
                    }
                }
                return i2;
            }
            if (this.a.O0(jO, j2, z2, true)) {
                return 4;
            }
            if (!this.d || v40Var.a >= 30000) {
                this.n = true;
                return 5;
            }
        }
        return 3;
    }

    public final boolean b(boolean z) {
        if (z && (this.e == 3 || (!this.m && this.n))) {
            this.i = -9223372036854775807L;
            return true;
        }
        if (this.i == -9223372036854775807L) {
            return false;
        }
        this.l.getClass();
        if (SystemClock.elapsedRealtime() < this.i) {
            return true;
        }
        this.i = -9223372036854775807L;
        return false;
    }

    public final void c(boolean z) {
        long jElapsedRealtime;
        this.j = z;
        long j = this.c;
        if (j > 0) {
            this.l.getClass();
            jElapsedRealtime = SystemClock.elapsedRealtime() + j;
        } else {
            jElapsedRealtime = -9223372036854775807L;
        }
        this.i = jElapsedRealtime;
    }

    public final void d() {
        this.d = true;
        this.l.getClass();
        this.g = sq7.O(SystemClock.elapsedRealtime());
        eu7 eu7Var = this.b;
        eu7Var.d = true;
        eu7Var.b();
        DisplayManager displayManager = (DisplayManager) eu7Var.b.getSystemService("display");
        bu7 du7Var = null;
        if (displayManager != null) {
            try {
                Choreographer choreographer = Choreographer.getInstance();
                du7Var = Build.VERSION.SDK_INT >= 33 ? new du7(choreographer, displayManager) : new cu7(choreographer, displayManager);
            } catch (RuntimeException e) {
                q40.J("VideoFrameReleaseHelper", "Vsync sampling disabled due to platform error", e);
            }
        }
        eu7Var.c = du7Var;
        if (du7Var != null) {
            du7Var.a();
        }
        eu7Var.d(false);
    }

    public final void e(int i) {
        if (i == 0) {
            this.e = 1;
        } else if (i == 1) {
            this.e = 0;
        } else {
            if (i != 2) {
                a2.f();
                return;
            }
            this.e = Math.min(this.e, 2);
        }
        this.b.b();
    }

    public final void f(float f) {
        eu7 eu7Var = this.b;
        eu7Var.f = f;
        ea2 ea2Var = eu7Var.a;
        ea2Var.a.c();
        ea2Var.b.c();
        ea2Var.c = false;
        ea2Var.d = -9223372036854775807L;
        ea2Var.e = 0;
        eu7Var.c();
    }

    public final void g(Surface surface) {
        this.m = surface != null;
        this.n = false;
        eu7 eu7Var = this.b;
        if (eu7Var.e != surface) {
            eu7Var.a();
            eu7Var.e = surface;
            eu7Var.d(true);
        }
        this.e = Math.min(this.e, 1);
    }

    public final void h(float f) {
        t78.g(f > 0.0f);
        if (f == this.k) {
            return;
        }
        this.k = f;
        eu7 eu7Var = this.b;
        eu7Var.i = f;
        eu7Var.d(false);
    }
}
