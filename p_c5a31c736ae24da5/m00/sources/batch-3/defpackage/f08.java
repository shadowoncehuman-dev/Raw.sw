package defpackage;

import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class f08 extends u07 {
    public wd7 n;
    public int o;
    public boolean p;
    public dh4 q;
    public mv1 r;

    @Override // defpackage.u07
    public final void a(long j) {
        this.g = j;
        this.p = j != 0;
        dh4 dh4Var = this.q;
        this.o = dh4Var != null ? dh4Var.e : 0;
    }

    @Override // defpackage.u07
    public final long b(y05 y05Var) {
        byte b = y05Var.a[0];
        if ((b & 1) == 1) {
            return -1L;
        }
        wd7 wd7Var = this.n;
        wd7Var.getClass();
        boolean z = ((f21[]) wd7Var.C)[(b >> 1) & (255 >>> (8 - wd7Var.y))].y;
        dh4 dh4Var = (dh4) wd7Var.z;
        int i = !z ? dh4Var.e : dh4Var.f;
        long j = this.p ? (this.o + i) / 4 : 0;
        byte[] bArr = y05Var.a;
        int length = bArr.length;
        int i2 = y05Var.c + 4;
        if (length < i2) {
            byte[] bArrCopyOf = Arrays.copyOf(bArr, i2);
            y05Var.L(bArrCopyOf, bArrCopyOf.length);
        } else {
            y05Var.M(i2);
        }
        byte[] bArr2 = y05Var.a;
        int i3 = y05Var.c;
        bArr2[i3 - 4] = (byte) (j & 255);
        bArr2[i3 - 3] = (byte) ((j >>> 8) & 255);
        bArr2[i3 - 2] = (byte) ((j >>> 16) & 255);
        bArr2[i3 - 1] = (byte) ((j >>> 24) & 255);
        this.p = true;
        this.o = i;
        return j;
    }

    /* JADX WARN: Code duplicated, block: B:166:0x03ad */
    /* JADX WARN: Code duplicated, block: B:168:0x03b0 */
    /* JADX WARN: Type inference failed for: r1v48, types: [byte[], java.io.Serializable] */
    @Override // defpackage.u07
    public final boolean c(y05 y05Var, long j, ba5 ba5Var) throws b15 {
        wd7 wd7Var;
        if (this.n != null) {
            ((ue2) ba5Var.x).getClass();
            return false;
        }
        dh4 dh4Var = this.q;
        int i = 4;
        if (dh4Var != null) {
            mv1 mv1Var = this.r;
            if (mv1Var == null) {
                this.r = u53.E(y05Var, true, true);
            } else {
                int i2 = y05Var.c;
                byte[] bArr = new byte[i2];
                System.arraycopy(y05Var.a, 0, bArr, 0, i2);
                int i3 = dh4Var.a;
                int i4 = 5;
                u53.H(5, y05Var, false);
                int iA = y05Var.A() + 1;
                be0 be0Var = new be0(y05Var.a);
                int i5 = 8;
                be0Var.t(y05Var.b * 8);
                int i6 = 0;
                while (true) {
                    int i7 = 16;
                    if (i6 < iA) {
                        int i8 = i5;
                        if (be0Var.i(24) != 5653314) {
                            throw b15.a(null, "expected code book to start with [0x56, 0x43, 0x42] at " + ((be0Var.d * 8) + be0Var.e));
                        }
                        int i9 = be0Var.i(16);
                        int i10 = be0Var.i(24);
                        if (be0Var.h()) {
                            be0Var.t(i4);
                            int i11 = 0;
                            while (i11 < i10) {
                                int i12 = 0;
                                for (int i13 = i10 - i11; i13 > 0; i13 >>>= 1) {
                                    i12++;
                                }
                                i11 += be0Var.i(i12);
                            }
                        } else {
                            boolean zH = be0Var.h();
                            for (int i14 = 0; i14 < i10; i14++) {
                                if (!zH) {
                                    be0Var.t(i4);
                                } else if (be0Var.h()) {
                                    be0Var.t(i4);
                                }
                            }
                        }
                        int i15 = be0Var.i(4);
                        if (i15 > 2) {
                            throw b15.a(null, "lookup type greater than 2 not decodable: " + i15);
                        }
                        if (i15 == 1 || i15 == 2) {
                            be0Var.t(32);
                            be0Var.t(32);
                            int i16 = be0Var.i(4) + 1;
                            be0Var.t(1);
                            be0Var.t((int) ((i15 == 1 ? i9 != 0 ? (long) Math.floor(Math.pow(i10, 1.0d / ((double) i9))) : 0L : ((long) i10) * ((long) i9)) * ((long) i16)));
                        }
                        i6++;
                        i5 = i8;
                        i4 = 5;
                    } else {
                        int i17 = i5;
                        int i18 = 6;
                        int i19 = be0Var.i(6) + 1;
                        for (int i20 = 0; i20 < i19; i20++) {
                            if (be0Var.i(16) != 0) {
                                throw b15.a(null, "placeholder of time domain transforms not zeroed out");
                            }
                        }
                        int i21 = 1;
                        int i22 = be0Var.i(6) + 1;
                        int i23 = 0;
                        while (true) {
                            int i24 = 3;
                            if (i23 >= i22) {
                                int i25 = be0Var.i(i18) + 1;
                                int i26 = 0;
                                while (i26 < i25) {
                                    if (be0Var.i(16) > 2) {
                                        throw b15.a(null, "residueType greater than 2 is not decodable");
                                    }
                                    be0Var.t(24);
                                    be0Var.t(24);
                                    be0Var.t(24);
                                    int i27 = be0Var.i(i18) + 1;
                                    int i28 = 8;
                                    be0Var.t(8);
                                    int[] iArr = new int[i27];
                                    for (int i29 = 0; i29 < i27; i29++) {
                                        iArr[i29] = ((be0Var.h() ? be0Var.i(5) : 0) * 8) + be0Var.i(3);
                                    }
                                    int i30 = 0;
                                    while (i30 < i27) {
                                        int i31 = 0;
                                        while (i31 < i28) {
                                            if ((iArr[i30] & (1 << i31)) != 0) {
                                                be0Var.t(i28);
                                            }
                                            i31++;
                                            i28 = 8;
                                        }
                                        i30++;
                                        i28 = 8;
                                    }
                                    i26++;
                                    i18 = 6;
                                }
                                int i32 = be0Var.i(i18) + 1;
                                for (int i33 = 0; i33 < i32; i33++) {
                                    int i34 = be0Var.i(16);
                                    if (i34 != 0) {
                                        q40.l("VorbisUtil", "mapping type other than 0 not supported: " + i34);
                                    } else {
                                        int i35 = be0Var.h() ? be0Var.i(4) + 1 : 1;
                                        if (be0Var.h()) {
                                            int i36 = be0Var.i(8) + 1;
                                            for (int i37 = 0; i37 < i36; i37++) {
                                                int i38 = i3 - 1;
                                                int i39 = 0;
                                                for (int i40 = i38; i40 > 0; i40 >>>= 1) {
                                                    i39++;
                                                }
                                                be0Var.t(i39);
                                                int i41 = 0;
                                                while (i38 > 0) {
                                                    i41++;
                                                    i38 >>>= 1;
                                                }
                                                be0Var.t(i41);
                                            }
                                        }
                                        if (be0Var.i(2) != 0) {
                                            throw b15.a(null, "to reserved bits must be zero after mapping coupling steps");
                                        }
                                        if (i35 > 1) {
                                            for (int i42 = 0; i42 < i3; i42++) {
                                                be0Var.t(4);
                                            }
                                        }
                                        for (int i43 = 0; i43 < i35; i43++) {
                                            be0Var.t(8);
                                            be0Var.t(8);
                                            be0Var.t(8);
                                        }
                                    }
                                }
                                int i44 = be0Var.i(6);
                                int i45 = i44 + 1;
                                f21[] f21VarArr = new f21[i45];
                                for (int i46 = 0; i46 < i45; i46++) {
                                    boolean zH2 = be0Var.h();
                                    be0Var.i(16);
                                    be0Var.i(16);
                                    be0Var.i(8);
                                    f21VarArr[i46] = new f21(8, zH2);
                                }
                                if (!be0Var.h()) {
                                    throw b15.a(null, "framing bit after modes not set as expected");
                                }
                                int i47 = 0;
                                while (i44 > 0) {
                                    i47++;
                                    i44 >>>= 1;
                                }
                                wd7Var = new wd7(dh4Var, mv1Var, bArr, f21VarArr, i47);
                                break;
                            }
                            int i48 = be0Var.i(i7);
                            if (i48 == 0) {
                                int i49 = i17;
                                be0Var.t(i49);
                                be0Var.t(16);
                                be0Var.t(16);
                                be0Var.t(6);
                                be0Var.t(i49);
                                int i50 = be0Var.i(4) + 1;
                                int i51 = 0;
                                while (i51 < i50) {
                                    be0Var.t(i49);
                                    i51++;
                                    i49 = 8;
                                }
                            } else {
                                if (i48 != i21) {
                                    throw b15.a(null, "floor type greater than 1 not decodable: " + i48);
                                }
                                int i52 = be0Var.i(5);
                                int[] iArr2 = new int[i52];
                                int i53 = -1;
                                for (int i54 = 0; i54 < i52; i54++) {
                                    int i55 = be0Var.i(i);
                                    iArr2[i54] = i55;
                                    if (i55 > i53) {
                                        i53 = i55;
                                    }
                                }
                                int i56 = i53 + 1;
                                int[] iArr3 = new int[i56];
                                int i57 = 0;
                                while (i57 < i56) {
                                    iArr3[i57] = be0Var.i(i24) + 1;
                                    int i58 = be0Var.i(2);
                                    int i59 = i17;
                                    if (i58 > 0) {
                                        be0Var.t(i59);
                                    }
                                    int[] iArr4 = iArr3;
                                    int i60 = 0;
                                    for (int i61 = 1; i60 < (i61 << i58); i61 = 1) {
                                        be0Var.t(i59);
                                        i60++;
                                        i59 = 8;
                                    }
                                    i57++;
                                    iArr3 = iArr4;
                                    i17 = 8;
                                    i24 = 3;
                                }
                                int[] iArr5 = iArr3;
                                be0Var.t(2);
                                int i62 = be0Var.i(4);
                                int i63 = 0;
                                int i64 = 0;
                                for (int i65 = 0; i65 < i52; i65++) {
                                    i63 += iArr5[iArr2[i65]];
                                    while (i64 < i63) {
                                        be0Var.t(i62);
                                        i64++;
                                    }
                                }
                            }
                            i23++;
                            i17 = 8;
                            i18 = 6;
                            i = 4;
                            i7 = 16;
                            i21 = 1;
                        }
                    }
                }
            }
            this.n = wd7Var;
            if (wd7Var == null) {
                return true;
            }
            dh4 dh4Var2 = (dh4) wd7Var.z;
            ArrayList arrayList = new ArrayList();
            arrayList.add((byte[]) dh4Var2.g);
            arrayList.add((byte[]) wd7Var.B);
            jd4 jd4VarC = u53.C(e33.l(((mv1) wd7Var.A).a));
            te2 te2Var = new te2();
            te2Var.l = je4.p("audio/ogg");
            te2Var.m = je4.p("audio/vorbis");
            te2Var.h = dh4Var2.d;
            te2Var.i = dh4Var2.c;
            te2Var.E = dh4Var2.a;
            te2Var.F = dh4Var2.b;
            te2Var.p = arrayList;
            te2Var.k = jd4VarC;
            ba5Var.x = new ue2(te2Var);
            return true;
        }
        u53.H(1, y05Var, false);
        y05Var.s();
        int iA2 = y05Var.A();
        int iS = y05Var.s();
        int iO = y05Var.o();
        if (iO <= 0) {
            iO = -1;
        }
        int iO2 = y05Var.o();
        int i66 = iO2 > 0 ? iO2 : -1;
        y05Var.o();
        int iA3 = y05Var.A();
        int iPow = (int) Math.pow(2.0d, iA3 & 15);
        int iPow2 = (int) Math.pow(2.0d, (iA3 & 240) >> 4);
        y05Var.A();
        ?? CopyOf = Arrays.copyOf(y05Var.a, y05Var.c);
        dh4 dh4Var3 = new dh4();
        dh4Var3.a = iA2;
        dh4Var3.b = iS;
        dh4Var3.c = iO;
        dh4Var3.d = i66;
        dh4Var3.e = iPow;
        dh4Var3.f = iPow2;
        dh4Var3.g = CopyOf;
        this.q = dh4Var3;
        wd7Var = null;
        this.n = wd7Var;
        if (wd7Var == null) {
            return true;
        }
        dh4 dh4Var4 = (dh4) wd7Var.z;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add((byte[]) dh4Var4.g);
        arrayList2.add((byte[]) wd7Var.B);
        jd4 jd4VarC2 = u53.C(e33.l(((mv1) wd7Var.A).a));
        te2 te2Var2 = new te2();
        te2Var2.l = je4.p("audio/ogg");
        te2Var2.m = je4.p("audio/vorbis");
        te2Var2.h = dh4Var4.d;
        te2Var2.i = dh4Var4.c;
        te2Var2.E = dh4Var4.a;
        te2Var2.F = dh4Var4.b;
        te2Var2.p = arrayList2;
        te2Var2.k = jd4VarC2;
        ba5Var.x = new ue2(te2Var2);
        return true;
    }

    @Override // defpackage.u07
    public final void d(boolean z) {
        super.d(z);
        if (z) {
            this.n = null;
            this.q = null;
            this.r = null;
        }
        this.o = 0;
        this.p = false;
    }
}
