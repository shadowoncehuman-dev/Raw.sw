package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class x4 implements rp1 {
    public final /* synthetic */ int a;
    public final be0 b;
    public final y05 c;
    public final String d;
    public final int e;
    public final String f;
    public String g;
    public pd7 h;
    public int i;
    public int j;
    public boolean k;
    public long l;
    public ue2 m;
    public int n;
    public long o;

    public x4(String str, int i, int i2, String str2) {
        this.a = i2;
        switch (i2) {
            case 1:
                be0 be0Var = new be0(new byte[16], 16);
                this.b = be0Var;
                this.c = new y05(be0Var.b);
                this.i = 0;
                this.j = 0;
                this.k = false;
                this.o = -9223372036854775807L;
                this.d = str;
                this.e = i;
                this.f = str2;
                break;
            default:
                be0 be0Var2 = new be0(new byte[128], 128);
                this.b = be0Var2;
                this.c = new y05(be0Var2.b);
                this.i = 0;
                this.o = -9223372036854775807L;
                this.d = str;
                this.e = i;
                this.f = str2;
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:183:0x0369 */
    /* JADX WARN: Code duplicated, block: B:186:0x0377 */
    /* JADX WARN: Code duplicated, block: B:188:0x037f */
    /* JADX WARN: Code duplicated, block: B:195:0x0395 */
    /* JADX WARN: Code duplicated, block: B:196:0x0397 */
    /* JADX WARN: Code duplicated, block: B:197:0x039c */
    /* JADX WARN: Code duplicated, block: B:199:0x039f */
    /* JADX WARN: Code duplicated, block: B:201:0x03a5 */
    /* JADX WARN: Code duplicated, block: B:202:0x03ac */
    /* JADX WARN: Code duplicated, block: B:204:0x03b1 */
    /* JADX WARN: Multi-variable type inference failed */
    public final void a(y05 y05Var) {
        int i;
        int i2;
        int i3;
        int i4;
        String str;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        long j;
        y05Var = y05Var;
        int i20 = this.a;
        int i21 = this.e;
        String str2 = this.d;
        String str3 = this.f;
        be0 be0Var = this.b;
        long j2 = -9223372036854775807L;
        int i22 = 0;
        int i23 = 1;
        int i24 = 2;
        y05 y05Var2 = this.c;
        int i25 = 16;
        switch (i20) {
            case 0:
                this.h.getClass();
                while (y05Var.a() > 0) {
                    int i26 = this.i;
                    if (i26 == 0) {
                        while (true) {
                            if (y05Var.a() <= 0) {
                                i22 = 0;
                                i23 = 1;
                                i24 = 2;
                            } else if (this.k) {
                                int iA = y05Var.A();
                                if (iA == 119) {
                                    this.k = false;
                                    i23 = 1;
                                    this.i = 1;
                                    byte[] bArr = y05Var2.a;
                                    bArr[0] = 11;
                                    bArr[1] = 119;
                                    this.j = 2;
                                    i24 = 2;
                                    i22 = 0;
                                } else {
                                    this.k = iA == 11;
                                }
                            } else {
                                this.k = y05Var.A() == 11;
                            }
                        }
                    } else if (i26 == i23) {
                        byte[] bArr2 = y05Var2.a;
                        int iMin = Math.min(y05Var.a(), 128 - this.j);
                        y05Var.k(bArr2, this.j, iMin);
                        int i27 = this.j + iMin;
                        this.j = i27;
                        if (i27 == 128) {
                            be0Var.q(i22);
                            int[] iArr = a51.e;
                            int[] iArr2 = a51.c;
                            int iG = be0Var.g();
                            be0Var.t(40);
                            int i28 = be0Var.i(5) > 10 ? i23 : 0;
                            be0Var.q(iG);
                            if (i28 != 0) {
                                be0Var.t(i25);
                                int i29 = be0Var.i(i24);
                                if (i29 == 0) {
                                    i7 = 0;
                                } else if (i29 != i23) {
                                    i7 = i29 != i24 ? -1 : i24;
                                } else {
                                    i7 = i23;
                                }
                                be0Var.t(3);
                                i5 = (be0Var.i(11) + i23) * i24;
                                int i30 = be0Var.i(i24);
                                if (i30 == 3) {
                                    i6 = a51.d[be0Var.i(i24)];
                                    i8 = 3;
                                    i9 = 6;
                                } else {
                                    int i31 = be0Var.i(i24);
                                    int i32 = a51.b[i31];
                                    i6 = iArr2[i30];
                                    i8 = i31;
                                    i9 = i32;
                                }
                                i4 = i9 * 256;
                                int i33 = (i5 * i6) / (i9 * 32);
                                int i34 = be0Var.i(3);
                                boolean zH = be0Var.h();
                                int i35 = iArr[i34] + (zH ? 1 : 0);
                                be0Var.t(10);
                                if (be0Var.h()) {
                                    be0Var.t(8);
                                }
                                if (i34 == 0) {
                                    be0Var.t(5);
                                    if (be0Var.h()) {
                                        be0Var.t(8);
                                    }
                                }
                                if (i7 == 1 && be0Var.h()) {
                                    be0Var.t(16);
                                }
                                if (be0Var.h()) {
                                    if (i34 > 2) {
                                        be0Var.t(2);
                                    }
                                    if ((i34 & 1) == 0 || i34 <= 2) {
                                        i15 = 6;
                                    } else {
                                        i15 = 6;
                                        be0Var.t(6);
                                    }
                                    if ((i34 & 4) != 0) {
                                        be0Var.t(i15);
                                    }
                                    if (zH && be0Var.h()) {
                                        be0Var.t(5);
                                    }
                                    if (i7 == 0) {
                                        if (be0Var.h()) {
                                            i16 = 6;
                                            be0Var.t(6);
                                        } else {
                                            i16 = 6;
                                        }
                                        if (i34 == 0 && be0Var.h()) {
                                            be0Var.t(i16);
                                        }
                                        if (be0Var.h()) {
                                            be0Var.t(i16);
                                        }
                                        i10 = i35;
                                        int i36 = be0Var.i(2);
                                        if (i36 == 1) {
                                            be0Var.t(5);
                                        } else if (i36 == 2) {
                                            be0Var.t(12);
                                        } else {
                                            if (i36 == 3) {
                                                int i37 = be0Var.i(5);
                                                if (be0Var.h()) {
                                                    be0Var.t(5);
                                                    if (be0Var.h()) {
                                                        i18 = 4;
                                                        be0Var.t(4);
                                                    } else {
                                                        i18 = 4;
                                                    }
                                                    if (be0Var.h()) {
                                                        be0Var.t(i18);
                                                    }
                                                    if (be0Var.h()) {
                                                        be0Var.t(i18);
                                                    }
                                                    if (be0Var.h()) {
                                                        be0Var.t(i18);
                                                    }
                                                    if (be0Var.h()) {
                                                        be0Var.t(i18);
                                                    }
                                                    if (be0Var.h()) {
                                                        be0Var.t(i18);
                                                    }
                                                    if (be0Var.h()) {
                                                        be0Var.t(i18);
                                                    }
                                                    if (be0Var.h()) {
                                                        if (be0Var.h()) {
                                                            be0Var.t(i18);
                                                        }
                                                        if (be0Var.h()) {
                                                            be0Var.t(i18);
                                                        }
                                                    }
                                                }
                                                if (be0Var.h()) {
                                                    be0Var.t(5);
                                                    if (be0Var.h()) {
                                                        be0Var.t(7);
                                                        if (be0Var.h()) {
                                                            be0Var.t(8);
                                                            i17 = 2;
                                                        } else {
                                                            i17 = 2;
                                                        }
                                                    } else {
                                                        i17 = 2;
                                                    }
                                                } else {
                                                    i17 = 2;
                                                }
                                                be0Var.t((i37 + i17) * 8);
                                                be0Var.c();
                                            }
                                            if (i34 < i17) {
                                                if (be0Var.h()) {
                                                    be0Var.t(14);
                                                }
                                                if (i34 == 0 && be0Var.h()) {
                                                    be0Var.t(14);
                                                }
                                            }
                                            i11 = i8;
                                            if (be0Var.h()) {
                                                if (i11 == 0) {
                                                    be0Var.t(5);
                                                } else {
                                                    for (i19 = 0; i19 < i9; i19++) {
                                                        if (be0Var.h()) {
                                                            be0Var.t(5);
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        i17 = 2;
                                        if (i34 < i17) {
                                            if (be0Var.h()) {
                                                be0Var.t(14);
                                            }
                                            if (i34 == 0) {
                                                be0Var.t(14);
                                            }
                                        }
                                        i11 = i8;
                                        if (be0Var.h()) {
                                            if (i11 == 0) {
                                                be0Var.t(5);
                                            } else {
                                                while (i19 < i9) {
                                                    if (be0Var.h()) {
                                                        be0Var.t(5);
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        i10 = i35;
                                        i11 = i8;
                                    }
                                } else {
                                    i10 = i35;
                                    i11 = i8;
                                }
                                if (be0Var.h()) {
                                    be0Var.t(5);
                                    if (i34 == 2) {
                                        be0Var.t(4);
                                    }
                                    if (i34 >= 6) {
                                        be0Var.t(2);
                                    }
                                    if (be0Var.h()) {
                                        i14 = 8;
                                        be0Var.t(8);
                                    } else {
                                        i14 = 8;
                                    }
                                    if (i34 == 0 && be0Var.h()) {
                                        be0Var.t(i14);
                                    }
                                    i12 = 3;
                                    if (i30 < 3) {
                                        be0Var.s();
                                    }
                                } else {
                                    i12 = 3;
                                }
                                if (i7 == 0 && i11 != i12) {
                                    be0Var.s();
                                }
                                if (i7 == 2 && (i11 == i12 || be0Var.h())) {
                                    i13 = 6;
                                    be0Var.t(6);
                                } else {
                                    i13 = 6;
                                }
                                str = (be0Var.h() && be0Var.i(i13) == 1 && be0Var.i(8) == 1) ? "audio/eac3-joc" : "audio/eac3";
                                i = i33;
                                i3 = i10;
                            } else {
                                be0Var.t(32);
                                int i38 = be0Var.i(2);
                                String str4 = i38 == 3 ? null : "audio/ac3";
                                int i39 = be0Var.i(6);
                                i = a51.f[i39 / 2] * 1000;
                                int iH = a51.h(i38, i39);
                                be0Var.t(8);
                                int i40 = be0Var.i(3);
                                if ((i40 & 1) == 0 || i40 == 1) {
                                    i2 = 2;
                                } else {
                                    i2 = 2;
                                    be0Var.t(2);
                                }
                                if ((i40 & 4) != 0) {
                                    be0Var.t(i2);
                                }
                                if (i40 == i2) {
                                    be0Var.t(i2);
                                }
                                int i41 = i38 < 3 ? iArr2[i38] : -1;
                                i3 = iArr[i40] + (be0Var.h() ? 1 : 0);
                                i4 = 1536;
                                str = str4;
                                i5 = iH;
                                i6 = i41;
                            }
                            ue2 ue2Var = this.m;
                            if (ue2Var == null || i3 != ue2Var.F || i6 != ue2Var.G || !Objects.equals(str, ue2Var.n)) {
                                te2 te2Var = new te2();
                                te2Var.a = this.g;
                                te2Var.l = je4.p(str3);
                                te2Var.m = je4.p(str);
                                te2Var.E = i3;
                                te2Var.F = i6;
                                te2Var.d = str2;
                                te2Var.f = i21;
                                te2Var.i = i;
                                if ("audio/ac3".equals(str)) {
                                    te2Var.h = i;
                                }
                                ue2 ue2Var2 = new ue2(te2Var);
                                this.m = ue2Var2;
                                this.h.g(ue2Var2);
                            }
                            this.n = i5;
                            this.l = (((long) i4) * 1000000) / ((long) this.m.G);
                            y05Var2.N(0);
                            this.h.e(128, y05Var2);
                            this.i = 2;
                            i24 = 2;
                            i22 = 0;
                            i23 = 1;
                        } else {
                            y05Var = y05Var;
                        }
                    } else if (i26 == i24) {
                        int iMin2 = Math.min(y05Var.a(), this.n - this.j);
                        this.h.e(iMin2, y05Var);
                        int i42 = this.j + iMin2;
                        this.j = i42;
                        if (i42 == this.n) {
                            t78.s(this.o != -9223372036854775807L ? i23 : i22);
                            this.h.a(this.o, 1, this.n, 0, null);
                            this.o += this.l;
                            this.i = i22;
                        }
                    }
                    i25 = 16;
                }
                break;
            default:
                this.h.getClass();
                while (y05Var.a() > 0) {
                    int i43 = this.i;
                    if (i43 == 0) {
                        j = j2;
                        while (y05Var.a() > 0) {
                            if (this.k) {
                                int iA2 = y05Var.A();
                                this.k = iA2 == 172;
                                if (iA2 == 64 || iA2 == 65) {
                                    Object[] objArr = iA2 == 65;
                                    this.i = 1;
                                    byte[] bArr3 = y05Var2.a;
                                    bArr3[0] = -84;
                                    bArr3[1] = (byte) (objArr == true ? 65 : 64);
                                    this.j = 2;
                                }
                            } else {
                                this.k = y05Var.A() == 172;
                            }
                        }
                    } else if (i43 == 1) {
                        j = j2;
                        byte[] bArr4 = y05Var2.a;
                        int iMin3 = Math.min(y05Var.a(), 16 - this.j);
                        y05Var.k(bArr4, this.j, iMin3);
                        int i44 = this.j + iMin3;
                        this.j = i44;
                        if (i44 == 16) {
                            be0Var.q(0);
                            a5 a5VarC = ua1.C(be0Var);
                            int i45 = a5VarC.a;
                            ue2 ue2Var3 = this.m;
                            if (ue2Var3 == null || 2 != ue2Var3.F || i45 != ue2Var3.G || !"audio/ac4".equals(ue2Var3.n)) {
                                te2 te2Var2 = new te2();
                                te2Var2.a = this.g;
                                te2Var2.l = je4.p(str3);
                                te2Var2.m = je4.p("audio/ac4");
                                te2Var2.E = 2;
                                te2Var2.F = i45;
                                te2Var2.d = str2;
                                te2Var2.f = i21;
                                ue2 ue2Var4 = new ue2(te2Var2);
                                this.m = ue2Var4;
                                this.h.g(ue2Var4);
                            }
                            this.n = a5VarC.b;
                            this.l = (((long) a5VarC.c) * 1000000) / ((long) this.m.G);
                            y05Var2.N(0);
                            this.h.e(16, y05Var2);
                            this.i = 2;
                        }
                    } else if (i43 == 2) {
                        int iMin4 = Math.min(y05Var.a(), this.n - this.j);
                        this.h.e(iMin4, y05Var);
                        int i46 = this.j + iMin4;
                        this.j = i46;
                        if (i46 == this.n) {
                            t78.s(this.o != j2);
                            j = j2;
                            this.h.a(this.o, 1, this.n, 0, null);
                            this.o += this.l;
                            this.i = 0;
                        }
                    }
                    j2 = j;
                }
                break;
        }
    }

    public final void b() {
        switch (this.a) {
            case 0:
                this.i = 0;
                this.j = 0;
                this.k = false;
                this.o = -9223372036854775807L;
                break;
            default:
                this.i = 0;
                this.j = 0;
                this.k = false;
                this.o = -9223372036854775807L;
                break;
        }
    }

    public final void c(c12 c12Var, yt5 yt5Var) {
        switch (this.a) {
            case 0:
                yt5Var.a();
                yt5Var.b();
                this.g = (String) yt5Var.b;
                yt5Var.b();
                this.h = c12Var.u(yt5Var.e, 1);
                break;
            default:
                yt5Var.a();
                yt5Var.b();
                this.g = (String) yt5Var.b;
                yt5Var.b();
                this.h = c12Var.u(yt5Var.e, 1);
                break;
        }
    }

    public final void d(boolean z) {
        int i = this.a;
    }

    public final void e(int i, long j) {
        switch (this.a) {
            case 0:
                this.o = j;
                break;
            default:
                this.o = j;
                break;
        }
    }

    private final void f(boolean z) {
    }

    private final void g(boolean z) {
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public x4(String str) {
        this(null, 0, 0, str);
        this.a = 0;
    }
}
