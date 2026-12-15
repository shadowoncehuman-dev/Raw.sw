package defpackage;

import io.sentry.a2;
import java.util.Objects;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class jc3 implements a12 {
    public c12 b;
    public int c;
    public int d;
    public int e;
    public ng4 g;
    public b12 h;
    public eg0 i;
    public yg4 j;
    public final y05 a = new y05(2);
    public long f = -1L;

    public final void a() {
        yg4 yg4Var = this.j;
        if (yg4Var != null) {
            yg4Var.getClass();
        }
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00fe */
    public final int b(b12 b12Var, ka2 ka2Var) {
        String strV;
        eg0 eg0VarR;
        g06 g06Var;
        int i;
        ng4 ng4Var;
        long j;
        int i2 = this.c;
        long j2 = -1;
        y05 y05Var = this.a;
        if (i2 == 0) {
            y05Var.K(2);
            b12Var.readFully(y05Var.a, 0, 2);
            int iH = y05Var.H();
            this.d = iH;
            if (iH == 65498) {
                if (this.f != -1) {
                    this.c = 4;
                    return 0;
                }
                g();
                return 0;
            }
            if ((iH < 65488 || iH > 65497) && iH != 65281) {
                this.c = 1;
            }
            return 0;
        }
        if (i2 == 1) {
            y05Var.K(2);
            b12Var.x(y05Var.a, 0, 2);
            this.e = y05Var.H() - 2;
            b12Var.t(2);
            this.c = 2;
            return 0;
        }
        if (i2 != 2) {
            if (i2 != 4) {
                if (i2 != 5) {
                    if (i2 == 6) {
                        return -1;
                    }
                    a2.f();
                    return 0;
                }
                if (this.i == null || b12Var != this.h) {
                    this.h = b12Var;
                    this.i = new eg0(b12Var, this.f);
                }
                yg4 yg4Var = this.j;
                yg4Var.getClass();
                int iB = yg4Var.b(this.i, ka2Var);
                if (iB == 1) {
                    ka2Var.b += this.f;
                }
                return iB;
            }
            long position = b12Var.getPosition();
            long j3 = this.f;
            if (position != j3) {
                ka2Var.b = j3;
                return 1;
            }
            if (!b12Var.h(y05Var.a, 0, 1, true)) {
                g();
                return 0;
            }
            b12Var.r();
            if (this.j == null) {
                this.j = new yg4(t27.n, 8);
            }
            eg0 eg0Var = new eg0(b12Var, this.f);
            this.i = eg0Var;
            if (!this.j.c(eg0Var)) {
                g();
                return 0;
            }
            yg4 yg4Var2 = this.j;
            long j4 = this.f;
            c12 c12Var = this.b;
            c12Var.getClass();
            yg4Var2.f(new eg0(j4, c12Var, 6));
            ng4 ng4Var2 = this.g;
            ng4Var2.getClass();
            c12 c12Var2 = this.b;
            c12Var2.getClass();
            pd7 pd7VarU = c12Var2.u(1024, 4);
            te2 te2Var = new te2();
            te2Var.l = je4.p("image/jpeg");
            te2Var.k = new jd4(ng4Var2);
            d37.m(te2Var, pd7VarU);
            this.c = 5;
            return 0;
        }
        if (this.d == 65505) {
            y05 y05Var2 = new y05(this.e);
            b12Var.readFully(y05Var2.a, 0, this.e);
            if (this.g == null && "http://ns.adobe.com/xap/1.0/".equals(y05Var2.v()) && (strV = y05Var2.v()) != null) {
                long length = b12Var.getLength();
                if (length == -1) {
                    ng4Var = null;
                } else {
                    try {
                        eg0VarR = a51.r(strV);
                    } catch (b15 | NumberFormatException | XmlPullParserException unused) {
                        q40.I("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
                        eg0VarR = null;
                    }
                    if (eg0VarR != null && (i = (g06Var = (g06) eg0VarR.z).A) >= 2) {
                        int i3 = i - 1;
                        long j5 = -1;
                        long j6 = -1;
                        long j7 = -1;
                        long j8 = -1;
                        while (i3 >= 0) {
                            mg4 mg4Var = (mg4) g06Var.get(i3);
                            String str = mg4Var.a;
                            boolean z = str.equals("video/mp4") || str.equals("video/quicktime");
                            if (i3 == 0) {
                                length -= mg4Var.c;
                                j = 0;
                            } else {
                                j = length - mg4Var.b;
                            }
                            long j9 = length;
                            length = j;
                            if (z && length != j9) {
                                j8 = j9 - length;
                                j7 = length;
                            }
                            if (i3 == 0) {
                                j6 = j9;
                                j5 = length;
                            }
                            i3--;
                            j2 = j2;
                        }
                        long j10 = j2;
                        if (j7 == j10 || j8 == j10 || j5 == j10 || j6 == j10) {
                            ng4Var = null;
                        } else {
                            ng4Var = new ng4(j5, j6, eg0VarR.y, j7, j8);
                        }
                    } else {
                        ng4Var = null;
                    }
                }
                this.g = ng4Var;
                if (ng4Var != null) {
                    this.f = ng4Var.d;
                }
            }
        } else {
            b12Var.t(this.e);
        }
        this.c = 0;
        return 0;
    }

    public final boolean c(b12 b12Var) {
        String strV;
        q81 q81Var = (q81) b12Var;
        y05 y05Var = this.a;
        y05Var.K(2);
        q81Var.h(y05Var.a, 0, 2, false);
        if (y05Var.H() == 65496) {
            while (true) {
                y05Var.K(2);
                q81Var.h(y05Var.a, 0, 2, false);
                int iH = y05Var.H();
                this.d = iH;
                if (iH == 65498) {
                    break;
                }
                y05Var.K(2);
                q81Var.x(y05Var.a, 0, 2);
                int iH2 = y05Var.H() - 2;
                if (iH2 < 0) {
                    break;
                }
                if (this.d != 65505) {
                    q81Var.a(iH2, false);
                } else {
                    y05Var.K(iH2);
                    q81Var.h(y05Var.a, 0, iH2, false);
                    if (Objects.equals(y05Var.v(), "http://ns.adobe.com/xap/1.0/") && (strV = y05Var.v()) != null) {
                        String[] strArr = a51.j;
                        for (int i = 0; i < 4; i++) {
                            if (strV.contains(strArr[i] + "=\"1\"")) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final void d(long j, long j2) {
        if (j == 0) {
            this.c = 0;
            this.j = null;
        } else if (this.c == 5) {
            yg4 yg4Var = this.j;
            yg4Var.getClass();
            yg4Var.d(j, j2);
        }
    }

    public final void f(c12 c12Var) {
        this.b = c12Var;
    }

    public final void g() {
        c12 c12Var = this.b;
        c12Var.getClass();
        c12Var.o();
        this.b.v(new tu(-9223372036854775807L));
        this.c = 6;
    }
}
