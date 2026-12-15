package defpackage;

import com.truecaller.android.sdk.oAuth.TcSdkOptions;
import io.sentry.a2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class eh4 implements rp1 {
    public String e;
    public pd7 f;
    public boolean i;
    public int k;
    public int l;
    public int n;
    public int o;
    public int s;
    public boolean u;
    public int d = 0;
    public final y05 a = new y05(new byte[15], 2);
    public final be0 b = new be0();
    public final y05 c = new y05();
    public final gn p = new gn();
    public int q = -2147483647;
    public int r = -1;
    public long t = -1L;
    public boolean j = true;
    public boolean m = true;
    public double g = -9.223372036854776E18d;
    public double h = -9.223372036854776E18d;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:155:0x02c0 */
    /* JADX WARN: Code duplicated, block: B:157:0x02c7 */
    /* JADX WARN: Code duplicated, block: B:159:0x02db */
    /* JADX WARN: Code duplicated, block: B:162:0x02e5 */
    /* JADX WARN: Code duplicated, block: B:189:0x03b7 */
    /* JADX WARN: Instruction removed from duplicated block: B:155:0x02c0, please report this as an issue */
    public final void a(y05 y05Var) throws b15 {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        char c;
        byte[] bArr;
        long j;
        long j2;
        g06 g06VarR;
        int i6;
        long j3;
        boolean z;
        int i7;
        this.f.getClass();
        while (y05Var.a() > 0) {
            int i8 = this.d;
            int i9 = 8;
            int i10 = 3;
            int i11 = 1;
            if (i8 != 0) {
                y05 y05Var2 = this.c;
                gn gnVar = this.p;
                if (i8 == 1) {
                    int iA = y05Var.a();
                    y05 y05Var3 = this.a;
                    int iMin = Math.min(iA, y05Var3.a());
                    y05Var.k(y05Var3.a, y05Var3.b, iMin);
                    y05Var3.O(iMin);
                    if (y05Var3.a() == 0) {
                        int i12 = y05Var3.c;
                        byte[] bArr2 = y05Var3.a;
                        be0 be0Var = this.b;
                        be0Var.p(bArr2, i12);
                        be0Var.f();
                        int iH = qs5.H(be0Var, 3, 8, 8);
                        gnVar.y = iH;
                        if (iH != -1) {
                            t78.g(Math.max(Math.max(2, 8), 32) <= 63);
                            pb6.i(pb6.i(3L, 255L), 4294967296L);
                            if (be0Var.b() < 2) {
                                j3 = -1;
                            } else {
                                long jK = be0Var.k(2);
                                if (jK == 3) {
                                    if (be0Var.b() >= 8) {
                                        long jK2 = be0Var.k(8);
                                        jK += jK2;
                                        if (jK2 == 255) {
                                            if (be0Var.b() >= 32) {
                                                jK = be0Var.k(32) + jK;
                                            }
                                        }
                                    }
                                    j3 = -1;
                                }
                                j3 = jK;
                            }
                            gnVar.z = j3;
                            if (j3 == -1) {
                                z = false;
                            } else {
                                if (j3 > 16) {
                                    throw b15.c("Contains sub-stream with an invalid packet label " + gnVar.z);
                                }
                                if (j3 == 0) {
                                    int i13 = gnVar.y;
                                    if (i13 == 1) {
                                        throw b15.a(null, "Mpegh3daConfig packet with invalid packet label 0");
                                    }
                                    if (i13 == 2) {
                                        throw b15.a(null, "Mpegh3daFrame packet with invalid packet label 0");
                                    }
                                    if (i13 == 17) {
                                        throw b15.a(null, "AudioTruncation packet with invalid packet label 0");
                                    }
                                }
                                int iH2 = qs5.H(be0Var, 11, 24, 24);
                                gnVar.A = iH2;
                                if (iH2 != -1) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                            }
                        } else {
                            z = false;
                        }
                        if (z) {
                            i7 = 0;
                            this.n = 0;
                            this.o = gnVar.A + i12 + this.o;
                        } else {
                            i7 = 0;
                        }
                        if (z) {
                            y05Var3.N(i7);
                            this.f.e(y05Var3.c, y05Var3);
                            y05Var3.K(2);
                            y05Var2.K(gnVar.A);
                            this.m = true;
                            this.d = 2;
                        } else {
                            int i14 = y05Var3.c;
                            if (i14 < 15) {
                                y05Var3.M(i14 + 1);
                                this.m = false;
                            }
                        }
                    } else {
                        this.m = false;
                    }
                } else {
                    if (i8 != 2) {
                        a2.f();
                        return;
                    }
                    int i15 = gnVar.y;
                    if (i15 == 1 || i15 == 17) {
                        int i16 = y05Var.b;
                        int iMin2 = Math.min(y05Var.a(), y05Var2.a());
                        y05Var.k(y05Var2.a, y05Var2.b, iMin2);
                        y05Var2.O(iMin2);
                        y05Var.N(i16);
                    }
                    int iMin3 = Math.min(y05Var.a(), gnVar.A - this.n);
                    this.f.e(iMin3, y05Var);
                    int i17 = this.n + iMin3;
                    this.n = i17;
                    if (i17 != gnVar.A) {
                        continue;
                    } else {
                        int i18 = gnVar.y;
                        if (i18 == 1) {
                            byte[] bArr3 = y05Var2.a;
                            be0 be0Var2 = new be0(bArr3, bArr3.length);
                            int i19 = be0Var2.i(8);
                            int i20 = be0Var2.i(5);
                            if (i20 != 31) {
                                switch (i20) {
                                    case 0:
                                        i4 = 96000;
                                        break;
                                    case 1:
                                        i4 = 88200;
                                        break;
                                    case 2:
                                        i4 = 64000;
                                        break;
                                    case 3:
                                        i4 = 48000;
                                        break;
                                    case 4:
                                        i4 = 44100;
                                        break;
                                    case 5:
                                        i4 = 32000;
                                        break;
                                    case 6:
                                        i4 = 24000;
                                        break;
                                    case 7:
                                        i4 = 22050;
                                        break;
                                    case 8:
                                        i4 = 16000;
                                        break;
                                    case 9:
                                        i4 = 12000;
                                        break;
                                    case 10:
                                        i4 = 11025;
                                        break;
                                    case 11:
                                        i4 = 8000;
                                        break;
                                    case 12:
                                        i4 = 7350;
                                        break;
                                    case 13:
                                    case 14:
                                    default:
                                        throw b15.c("Unsupported sampling rate index " + i20);
                                    case 15:
                                        i4 = 57600;
                                        break;
                                    case 16:
                                        i4 = 51200;
                                        break;
                                    case 17:
                                        i4 = 40000;
                                        break;
                                    case TcSdkOptions.SDK_CONSENT_HEADING_MANAGE_YOUR_DETAILS_WITH /* 18 */:
                                        i4 = 38400;
                                        break;
                                    case TcSdkOptions.SDK_CONSENT_HEADING_LOGIN_TO_WITH_ONE_TAP /* 19 */:
                                        i4 = 34150;
                                        break;
                                    case TcSdkOptions.SDK_CONSENT_HEADING_SUBSCRIBE_TO /* 20 */:
                                        i4 = 28800;
                                        break;
                                    case TcSdkOptions.SDK_CONSENT_HEADING_GET_UPDATES_FROM /* 21 */:
                                        i4 = 25600;
                                        break;
                                    case TcSdkOptions.SDK_CONSENT_HEADING_CONTINUE_READING_ON /* 22 */:
                                        i4 = 20000;
                                        break;
                                    case TcSdkOptions.SDK_CONSENT_HEADING_GET_NEW_UPDATES_FROM /* 23 */:
                                        i4 = 19200;
                                        break;
                                    case TcSdkOptions.SDK_CONSENT_HEADING_LOGIN_SIGNUP_WITH /* 24 */:
                                        i4 = 17075;
                                        break;
                                    case 25:
                                        i4 = 14400;
                                        break;
                                    case 26:
                                        i4 = 12800;
                                        break;
                                    case 27:
                                        i4 = 9600;
                                        break;
                                }
                            } else {
                                i4 = be0Var2.i(24);
                            }
                            int i21 = be0Var2.i(3);
                            if (i21 == 0) {
                                i5 = 768;
                            } else if (i21 == 1) {
                                i5 = 1024;
                            } else if (i21 == 2 || i21 == 3) {
                                i5 = 2048;
                            } else {
                                if (i21 != 4) {
                                    throw b15.c("Unsupported coreSbrFrameLengthIndex " + i21);
                                }
                                i5 = 4096;
                            }
                            int i22 = i5;
                            if (i21 == 0 || i21 == 1) {
                                c = 0;
                            } else if (i21 == 2) {
                                c = 2;
                            } else if (i21 == 3) {
                                c = 3;
                            } else {
                                if (i21 != 4) {
                                    throw b15.c("Unsupported coreSbrFrameLengthIndex " + i21);
                                }
                                c = 1;
                            }
                            be0Var2.t(2);
                            qs5.O(be0Var2);
                            int i23 = be0Var2.i(5);
                            int i24 = 0;
                            int iH3 = 0;
                            while (true) {
                                int i25 = i11;
                                int i26 = 16;
                                if (i24 < i23 + 1) {
                                    int i27 = be0Var2.i(3);
                                    iH3 = qs5.H(be0Var2, 5, 8, 16) + 1 + iH3;
                                    if ((i27 == 0 || i27 == 2) && be0Var2.h()) {
                                        qs5.O(be0Var2);
                                    }
                                    i24++;
                                    i11 = i25;
                                } else {
                                    int iH4 = qs5.H(be0Var2, 4, 8, 16) + 1;
                                    be0Var2.s();
                                    int i28 = 0;
                                    while (true) {
                                        double d = 2.0d;
                                        if (i28 < iH4) {
                                            int i29 = be0Var2.i(2);
                                            if (i29 == 0) {
                                                be0Var2.t(i10);
                                                if (be0Var2.h()) {
                                                    be0Var2.t(13);
                                                }
                                                if (c > 0) {
                                                    qs5.N(be0Var2);
                                                }
                                            } else if (i29 == i25) {
                                                be0Var2.t(i10);
                                                boolean zH = be0Var2.h();
                                                if (zH) {
                                                    be0Var2.t(13);
                                                }
                                                if (zH) {
                                                    be0Var2.s();
                                                }
                                                if (c > 0) {
                                                    qs5.N(be0Var2);
                                                    i6 = be0Var2.i(2);
                                                } else {
                                                    i6 = 0;
                                                }
                                                if (i6 > 0) {
                                                    be0Var2.t(6);
                                                    int i30 = be0Var2.i(2);
                                                    be0Var2.t(4);
                                                    if (be0Var2.h()) {
                                                        be0Var2.t(5);
                                                    }
                                                    if (i6 == 2 || i6 == i10) {
                                                        be0Var2.t(6);
                                                    }
                                                    if (i30 == 2) {
                                                        be0Var2.s();
                                                    }
                                                }
                                                int iFloor = ((int) Math.floor(Math.log(iH3 - 1) / Math.log(2.0d))) + 1;
                                                int i31 = be0Var2.i(2);
                                                if (i31 > 0 && be0Var2.h()) {
                                                    be0Var2.t(iFloor);
                                                }
                                                if (be0Var2.h()) {
                                                    be0Var2.t(iFloor);
                                                }
                                                if (c == 0 && i31 == 0) {
                                                    be0Var2.s();
                                                }
                                            } else if (i29 == i10) {
                                                qs5.H(be0Var2, 4, i9, i26);
                                                int iH5 = qs5.H(be0Var2, 4, i9, i26);
                                                if (be0Var2.h()) {
                                                    qs5.H(be0Var2, i9, i26, 0);
                                                }
                                                be0Var2.s();
                                                if (iH5 > 0) {
                                                    be0Var2.t(iH5 * 8);
                                                }
                                            }
                                            i28++;
                                            i9 = 8;
                                            i10 = 3;
                                            i26 = 16;
                                            i25 = 1;
                                        } else {
                                            if (be0Var2.h()) {
                                                int i32 = 8;
                                                int iH6 = qs5.H(be0Var2, 2, 4, 8) + 1;
                                                int i33 = 0;
                                                bArr = null;
                                                while (i33 < iH6) {
                                                    int iH7 = qs5.H(be0Var2, 4, i32, 16);
                                                    int iH8 = qs5.H(be0Var2, 4, i32, 16);
                                                    if (iH7 == 7) {
                                                        int i34 = be0Var2.i(4) + 1;
                                                        be0Var2.t(4);
                                                        byte[] bArr4 = new byte[i34];
                                                        for (int i35 = 0; i35 < i34; i35++) {
                                                            bArr4[i35] = (byte) be0Var2.i(i32);
                                                        }
                                                        bArr = bArr4;
                                                    } else {
                                                        be0Var2.t(iH8 * i32);
                                                    }
                                                    i33++;
                                                    i32 = 8;
                                                }
                                            } else {
                                                bArr = null;
                                            }
                                            switch (i4) {
                                                case 14700:
                                                case 16000:
                                                    d = 3.0d;
                                                    this.q = (int) (((double) i4) * d);
                                                    this.r = (int) (((double) i22) * d);
                                                    j = this.t;
                                                    j2 = gnVar.z;
                                                    if (j != j2) {
                                                        this.t = j2;
                                                        String strConcat = i19 != -1 ? "mhm1".concat(String.format(".%02X", Integer.valueOf(i19))) : "mhm1";
                                                        if (bArr != null || bArr.length <= 0) {
                                                            g06VarR = null;
                                                        } else {
                                                            g06VarR = e33.r(sq7.b, bArr);
                                                        }
                                                        te2 te2Var = new te2();
                                                        te2Var.a = this.e;
                                                        te2Var.l = je4.p("video/mp2t");
                                                        te2Var.m = je4.p("audio/mhm1");
                                                        te2Var.F = this.q;
                                                        te2Var.j = strConcat;
                                                        te2Var.p = g06VarR;
                                                        this.f.g(new ue2(te2Var));
                                                    }
                                                    i2 = 1;
                                                    this.u = true;
                                                    break;
                                                case 22050:
                                                case 24000:
                                                    this.q = (int) (((double) i4) * d);
                                                    this.r = (int) (((double) i22) * d);
                                                    j = this.t;
                                                    j2 = gnVar.z;
                                                    if (j != j2) {
                                                        this.t = j2;
                                                        if (i19 != -1) {
                                                        }
                                                        if (bArr != null) {
                                                            g06VarR = null;
                                                        } else {
                                                            g06VarR = null;
                                                        }
                                                        te2 te2Var2 = new te2();
                                                        te2Var2.a = this.e;
                                                        te2Var2.l = je4.p("video/mp2t");
                                                        te2Var2.m = je4.p("audio/mhm1");
                                                        te2Var2.F = this.q;
                                                        te2Var2.j = strConcat;
                                                        te2Var2.p = g06VarR;
                                                        this.f.g(new ue2(te2Var2));
                                                    }
                                                    i2 = 1;
                                                    this.u = true;
                                                    break;
                                                case 29400:
                                                case 32000:
                                                case 58800:
                                                case 64000:
                                                    d = 1.5d;
                                                    this.q = (int) (((double) i4) * d);
                                                    this.r = (int) (((double) i22) * d);
                                                    j = this.t;
                                                    j2 = gnVar.z;
                                                    if (j != j2) {
                                                        this.t = j2;
                                                        if (i19 != -1) {
                                                        }
                                                        if (bArr != null) {
                                                            g06VarR = null;
                                                        } else {
                                                            g06VarR = null;
                                                        }
                                                        te2 te2Var3 = new te2();
                                                        te2Var3.a = this.e;
                                                        te2Var3.l = je4.p("video/mp2t");
                                                        te2Var3.m = je4.p("audio/mhm1");
                                                        te2Var3.F = this.q;
                                                        te2Var3.j = strConcat;
                                                        te2Var3.p = g06VarR;
                                                        this.f.g(new ue2(te2Var3));
                                                    }
                                                    i2 = 1;
                                                    this.u = true;
                                                    break;
                                                case 44100:
                                                case 48000:
                                                case 88200:
                                                case 96000:
                                                    d = 1.0d;
                                                    this.q = (int) (((double) i4) * d);
                                                    this.r = (int) (((double) i22) * d);
                                                    j = this.t;
                                                    j2 = gnVar.z;
                                                    if (j != j2) {
                                                        this.t = j2;
                                                        if (i19 != -1) {
                                                        }
                                                        if (bArr != null) {
                                                            g06VarR = null;
                                                        } else {
                                                            g06VarR = null;
                                                        }
                                                        te2 te2Var4 = new te2();
                                                        te2Var4.a = this.e;
                                                        te2Var4.l = je4.p("video/mp2t");
                                                        te2Var4.m = je4.p("audio/mhm1");
                                                        te2Var4.F = this.q;
                                                        te2Var4.j = strConcat;
                                                        te2Var4.p = g06VarR;
                                                        this.f.g(new ue2(te2Var4));
                                                    }
                                                    i2 = 1;
                                                    this.u = true;
                                                    break;
                                                default:
                                                    throw b15.c("Unsupported sampling rate " + i4);
                                            }
                                        }
                                    }
                                }
                            }
                        } else {
                            if (i18 == 17) {
                                byte[] bArr5 = y05Var2.a;
                                be0 be0Var3 = new be0(bArr5, bArr5.length);
                                if (be0Var3.h()) {
                                    be0Var3.t(2);
                                    i3 = be0Var3.i(13);
                                } else {
                                    i3 = 0;
                                }
                                this.s = i3;
                            } else if (i18 == 2) {
                                if (this.u) {
                                    this.j = false;
                                    i = 1;
                                } else {
                                    i = 0;
                                }
                                double d2 = (((double) (this.r - this.s)) * 1000000.0d) / ((double) this.q);
                                long jRound = Math.round(this.g);
                                if (this.i) {
                                    this.i = false;
                                    this.g = this.h;
                                } else {
                                    this.g += d2;
                                }
                                this.f.a(jRound, i, this.o, 0, null);
                                this.u = false;
                                this.s = 0;
                                this.o = 0;
                            }
                            i2 = 1;
                        }
                        this.d = i2;
                    }
                }
            } else {
                int i36 = this.k;
                if ((i36 & 2) == 0) {
                    y05Var.N(y05Var.c);
                } else {
                    if ((i36 & 4) == 0) {
                        while (true) {
                            if (y05Var.a() > 0) {
                                int i37 = this.l << 8;
                                this.l = i37;
                                int iA2 = i37 | y05Var.A();
                                this.l = iA2;
                                if ((iA2 & 16777215) == 12583333) {
                                    y05Var.N(y05Var.b - 3);
                                    this.l = 0;
                                }
                            }
                        }
                    }
                    this.d = 1;
                }
            }
        }
    }

    public final void b() {
        this.d = 0;
        this.l = 0;
        this.a.K(2);
        this.n = 0;
        this.o = 0;
        this.q = -2147483647;
        this.r = -1;
        this.s = 0;
        this.t = -1L;
        this.u = false;
        this.i = false;
        this.m = true;
        this.j = true;
        this.g = -9.223372036854776E18d;
        this.h = -9.223372036854776E18d;
    }

    public final void c(c12 c12Var, yt5 yt5Var) {
        yt5Var.a();
        yt5Var.b();
        this.e = (String) yt5Var.b;
        yt5Var.b();
        this.f = c12Var.u(yt5Var.e, 1);
    }

    public final void e(int i, long j) {
        this.k = i;
        if (!this.j && (this.o != 0 || !this.m)) {
            this.i = true;
        }
        if (j != -9223372036854775807L) {
            if (this.i) {
                this.h = j;
            } else {
                this.g = j;
            }
        }
    }

    public final void d(boolean z) {
    }
}
