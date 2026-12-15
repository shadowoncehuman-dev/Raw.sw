package defpackage;

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class jq2 implements rp1 {
    public final ri6 a;
    public final boolean b;
    public final boolean c;
    public long g;
    public String i;
    public pd7 j;
    public iq2 k;
    public boolean l;
    public boolean n;
    public final boolean[] h = new boolean[3];
    public final by1 d = new by1(7);
    public final by1 e = new by1(8);
    public final by1 f = new by1(6);
    public long m = -9223372036854775807L;
    public final y05 o = new y05();

    public jq2(ri6 ri6Var, boolean z, boolean z2) {
        this.a = ri6Var;
        this.b = z;
        this.c = z2;
    }

    public final void a(y05 y05Var) {
        int i;
        this.j.getClass();
        String str = sq7.a;
        int i2 = y05Var.b;
        int i3 = y05Var.c;
        byte[] bArr = y05Var.a;
        this.g += (long) y05Var.a();
        this.j.e(y05Var.a(), y05Var);
        while (true) {
            int iL = ej2.l(bArr, i2, i3, this.h);
            if (iL == i3) {
                g(bArr, i2, i3);
                return;
            }
            int i4 = bArr[iL + 3] & 31;
            if (iL <= 0 || bArr[iL - 1] != 0) {
                i = 3;
            } else {
                iL--;
                i = 4;
            }
            int i5 = iL;
            int i6 = i;
            int i7 = i5 - i2;
            if (i7 > 0) {
                g(bArr, i2, i5);
            }
            int i8 = i3 - i5;
            long j = this.g - ((long) i8);
            f(j, this.m, i8, i7 < 0 ? -i7 : 0);
            h(j, this.m, i4);
            i2 = i5 + i6;
        }
    }

    public final void b() {
        this.g = 0L;
        this.n = false;
        this.m = -9223372036854775807L;
        ej2.f(this.h);
        this.d.f();
        this.e.f();
        this.f.f();
        this.a.d.i(0);
        iq2 iq2Var = this.k;
        if (iq2Var != null) {
            iq2Var.k = false;
            iq2Var.o = false;
            hq2 hq2Var = iq2Var.n;
            hq2Var.b = false;
            hq2Var.a = false;
        }
    }

    public final void c(c12 c12Var, yt5 yt5Var) {
        yt5Var.a();
        yt5Var.b();
        this.i = (String) yt5Var.b;
        yt5Var.b();
        pd7 pd7VarU = c12Var.u(yt5Var.e, 2);
        this.j = pd7VarU;
        this.k = new iq2(pd7VarU, this.b, this.c);
        this.a.b(c12Var, yt5Var);
    }

    public final void d(boolean z) {
        this.j.getClass();
        String str = sq7.a;
        if (z) {
            this.a.d.i(0);
            f(this.g, this.m, 0, 0);
            h(this.g, this.m, 9);
            f(this.g, this.m, 0, 0);
        }
    }

    public final void e(int i, long j) {
        this.m = j;
        this.n = ((i & 2) != 0) | this.n;
    }

    /* JADX WARN: Code duplicated, block: B:65:0x01f1 */
    /* JADX WARN: Code duplicated, block: B:66:0x01f3 */
    /* JADX WARN: Code duplicated, block: B:70:0x0209 */
    /* JADX WARN: Code duplicated, block: B:73:0x0210 */
    /* JADX WARN: Code duplicated, block: B:92:0x024d */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class oO00o0oOoo0.OOoOo000o000o$o00OO0OoO0O00o
    	at oO00o0oOoo0.OOoOo000o000o.OOO0OooOo0O000(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:17)
    	at ooO0OOo0oo00Oo0.O0OO00O0oooo0o.o00O0Oo0o0O(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:3)
    	at OoOOoOO00O0.o00O0Oo0o0O.o00oo0o0o000oOo(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:14)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.OOOO00oOO0O0o(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:102)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.ooO0Oo0O0OOo0(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:74)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.OOoo0o0ooo0O(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:21)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.OOoooOoOo0OO(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:1)
    	at oOoOOOOO000O.O0ooOOOO00OOOOO.apply(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:44)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.O0ooOOOO00OOOOO(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:32)
     */
    public final void f(long j, long j2, int i, int i2) {
        long j3;
        int i3;
        long j4;
        long j5;
        boolean z;
        boolean z2;
        int i4;
        int i5;
        int i6;
        int i7;
        boolean z3;
        k8 k8Var = this.a.d;
        if (!this.l || this.k.c) {
            by1 by1Var = this.d;
            by1Var.d(i2);
            by1 by1Var2 = this.e;
            by1Var2.d(i2);
            boolean z4 = this.l;
            boolean z5 = by1Var.e;
            if (z4) {
                if (z5) {
                    ui4 ui4VarI = ej2.I((byte[]) by1Var.f, 3, by1Var.c);
                    k8Var.v(ui4VarI.s);
                    this.k.d.append(ui4VarI.d, ui4VarI);
                    by1Var.f();
                } else if (by1Var2.e) {
                    be0 be0Var = new be0((byte[]) by1Var2.f, 4, by1Var2.c);
                    int iM = be0Var.m();
                    int iM2 = be0Var.m();
                    be0Var.s();
                    this.k.e.append(iM, new ti4(iM, iM2, be0Var.h()));
                    by1Var2.f();
                }
            } else if (z5 && by1Var2.e) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(Arrays.copyOf((byte[]) by1Var.f, by1Var.c));
                arrayList.add(Arrays.copyOf((byte[]) by1Var2.f, by1Var2.c));
                ui4 ui4VarI2 = ej2.I((byte[]) by1Var.f, 3, by1Var.c);
                int i8 = ui4VarI2.s;
                be0 be0Var2 = new be0((byte[]) by1Var2.f, 4, by1Var2.c);
                int iM3 = be0Var2.m();
                int iM4 = be0Var2.m();
                be0Var2.s();
                ti4 ti4Var = new ti4(iM3, iM4, be0Var2.h());
                int i9 = ui4VarI2.a;
                int i10 = ui4VarI2.b;
                int i11 = ui4VarI2.c;
                byte[] bArr = mk0.a;
                String str = String.format("avc1.%02X%02X%02X", Integer.valueOf(i9), Integer.valueOf(i10), Integer.valueOf(i11));
                pd7 pd7Var = this.j;
                te2 te2Var = new te2();
                te2Var.a = this.i;
                te2Var.l = je4.p("video/mp2t");
                te2Var.m = je4.p("video/avc");
                te2Var.j = str;
                te2Var.t = ui4VarI2.e;
                te2Var.u = ui4VarI2.f;
                te2Var.C = new sl0(ui4VarI2.p, ui4VarI2.q, ui4VarI2.r, null, ui4VarI2.h + 8, ui4VarI2.i + 8);
                te2Var.z = ui4VarI2.g;
                te2Var.p = arrayList;
                te2Var.o = i8;
                d37.m(te2Var, pd7Var);
                this.l = true;
                k8Var.v(i8);
                this.k.d.append(ui4VarI2.d, ui4VarI2);
                this.k.e.append(iM3, ti4Var);
                by1Var.f();
                by1Var2.f();
            }
        }
        by1 by1Var3 = this.f;
        if (by1Var3.d(i2)) {
            int iN = ej2.N((byte[]) by1Var3.f, by1Var3.c);
            byte[] bArr2 = (byte[]) by1Var3.f;
            y05 y05Var = this.o;
            y05Var.L(bArr2, iN);
            y05Var.N(4);
            k8Var.a(j2, y05Var);
        }
        iq2 iq2Var = this.k;
        boolean z6 = this.l;
        if (iq2Var.i == 9) {
            if (z6 && iq2Var.o) {
                j3 = iq2Var.j;
                i3 = i + ((int) (j - j3));
                j4 = iq2Var.q;
                if (j4 != -9223372036854775807L) {
                    j5 = iq2Var.p;
                    if (j3 != j5) {
                        iq2Var.a.a(j4, iq2Var.r ? 1 : 0, (int) (j3 - j5), i3, null);
                    }
                }
            }
            iq2Var.p = iq2Var.j;
            iq2Var.q = iq2Var.l;
            iq2Var.r = false;
            iq2Var.o = true;
        } else if (iq2Var.c) {
            hq2 hq2Var = iq2Var.n;
            hq2 hq2Var2 = iq2Var.m;
            if (hq2Var.a) {
                if (hq2Var2.a) {
                    ui4 ui4Var = hq2Var.c;
                    ui4Var.getClass();
                    ui4 ui4Var2 = hq2Var2.c;
                    ui4Var2.getClass();
                    int i12 = ui4Var2.m;
                    if (hq2Var.f != hq2Var2.f || hq2Var.g != hq2Var2.g || hq2Var.h != hq2Var2.h || ((hq2Var.i && hq2Var2.i && hq2Var.j != hq2Var2.j) || (((i5 = hq2Var.d) != (i6 = hq2Var2.d) && (i5 == 0 || i6 == 0)) || (((i7 = ui4Var.m) == 0 && i12 == 0 && (hq2Var.m != hq2Var2.m || hq2Var.n != hq2Var2.n)) || ((i7 == 1 && i12 == 1 && (hq2Var.o != hq2Var2.o || hq2Var.p != hq2Var2.p)) || (z3 = hq2Var.k) != hq2Var2.k || (z3 && hq2Var.l != hq2Var2.l)))))) {
                        if (z6) {
                            j3 = iq2Var.j;
                            i3 = i + ((int) (j - j3));
                            j4 = iq2Var.q;
                            if (j4 != -9223372036854775807L) {
                                j5 = iq2Var.p;
                                if (j3 != j5) {
                                    iq2Var.a.a(j4, iq2Var.r ? 1 : 0, (int) (j3 - j5), i3, null);
                                }
                            }
                        }
                        iq2Var.p = iq2Var.j;
                        iq2Var.q = iq2Var.l;
                        iq2Var.r = false;
                        iq2Var.o = true;
                    }
                } else {
                    if (z6) {
                        j3 = iq2Var.j;
                        i3 = i + ((int) (j - j3));
                        j4 = iq2Var.q;
                        if (j4 != -9223372036854775807L) {
                            j5 = iq2Var.p;
                            if (j3 != j5) {
                                iq2Var.a.a(j4, iq2Var.r ? 1 : 0, (int) (j3 - j5), i3, null);
                            }
                        }
                    }
                    iq2Var.p = iq2Var.j;
                    iq2Var.q = iq2Var.l;
                    iq2Var.r = false;
                    iq2Var.o = true;
                }
            }
        }
        if (iq2Var.b) {
            hq2 hq2Var3 = iq2Var.n;
            z = hq2Var3.b && ((i4 = hq2Var3.e) == 7 || i4 == 2);
        } else {
            z = iq2Var.s;
        }
        boolean z7 = iq2Var.r;
        int i13 = iq2Var.i;
        if (i13 == 5) {
            z2 = true;
        } else if (z) {
            z2 = true;
            if (i13 != 1) {
                z2 = false;
            }
        } else {
            z2 = false;
        }
        boolean z8 = z7 | z2;
        iq2Var.r = z8;
        iq2Var.i = 24;
        if (z8) {
            this.n = false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:107:? */
    /* JADX WARN: Code duplicated, block: B:108:? */
    /* JADX WARN: Code duplicated, block: B:58:0x0102 */
    /* JADX WARN: Code duplicated, block: B:59:0x0104 */
    /* JADX WARN: Code duplicated, block: B:61:0x0107 */
    /* JADX WARN: Code duplicated, block: B:64:0x010e */
    /* JADX WARN: Code duplicated, block: B:65:0x0113 */
    /* JADX WARN: Code duplicated, block: B:68:0x0118 */
    /* JADX WARN: Code duplicated, block: B:71:0x011f */
    /* JADX WARN: Code duplicated, block: B:81:0x0139 */
    public final void g(byte[] bArr, int i, int i2) {
        boolean zH;
        boolean z;
        boolean z2;
        int iM;
        int i3;
        int i4;
        int i5;
        int iN;
        int iN2;
        if (!this.l || this.k.c) {
            this.d.a(bArr, i, i2);
            this.e.a(bArr, i, i2);
        }
        this.f.a(bArr, i, i2);
        iq2 iq2Var = this.k;
        SparseArray sparseArray = iq2Var.e;
        be0 be0Var = iq2Var.f;
        if (iq2Var.k) {
            int i6 = i2 - i;
            byte[] bArr2 = iq2Var.g;
            int length = bArr2.length;
            int i7 = iq2Var.h + i6;
            if (length < i7) {
                iq2Var.g = Arrays.copyOf(bArr2, i7 * 2);
            }
            System.arraycopy(bArr, i, iq2Var.g, iq2Var.h, i6);
            int i8 = iq2Var.h + i6;
            iq2Var.h = i8;
            be0Var.b = iq2Var.g;
            boolean zH2 = false;
            be0Var.d = 0;
            be0Var.c = i8;
            be0Var.e = 0;
            be0Var.a();
            if (be0Var.d(8)) {
                be0Var.s();
                int i9 = be0Var.i(2);
                be0Var.t(5);
                if (be0Var.e()) {
                    be0Var.m();
                    if (be0Var.e()) {
                        int iM2 = be0Var.m();
                        if (!iq2Var.c) {
                            iq2Var.k = false;
                            hq2 hq2Var = iq2Var.n;
                            hq2Var.e = iM2;
                            hq2Var.b = true;
                            return;
                        }
                        if (be0Var.e()) {
                            int iM3 = be0Var.m();
                            if (sparseArray.indexOfKey(iM3) < 0) {
                                iq2Var.k = false;
                                return;
                            }
                            ti4 ti4Var = (ti4) sparseArray.get(iM3);
                            SparseArray sparseArray2 = iq2Var.d;
                            int i10 = ti4Var.a;
                            boolean z3 = ti4Var.b;
                            ui4 ui4Var = (ui4) sparseArray2.get(i10);
                            boolean z4 = ui4Var.j;
                            int i11 = ui4Var.n;
                            int i12 = ui4Var.l;
                            if (z4) {
                                if (!be0Var.d(2)) {
                                    return;
                                } else {
                                    be0Var.t(2);
                                }
                            }
                            if (be0Var.d(i12)) {
                                int i13 = be0Var.i(i12);
                                if (!ui4Var.k) {
                                    if (be0Var.d(1)) {
                                        zH = be0Var.h();
                                        if (zH) {
                                            if (!be0Var.d(1)) {
                                                return;
                                            }
                                            zH2 = be0Var.h();
                                            z = true;
                                        }
                                        if (iq2Var.i == 5) {
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                        if (z2) {
                                            iM = 0;
                                        } else if (!be0Var.e()) {
                                            return;
                                        } else {
                                            iM = be0Var.m();
                                        }
                                        i3 = ui4Var.m;
                                        if (i3 != 0) {
                                            if (be0Var.d(i11)) {
                                                i4 = be0Var.i(i11);
                                                if (!z3 && !zH) {
                                                    if (!be0Var.e()) {
                                                        return;
                                                    }
                                                    iN2 = be0Var.n();
                                                    i5 = 0;
                                                }
                                                iN = 0;
                                                hq2 hq2Var2 = iq2Var.n;
                                                hq2Var2.c = ui4Var;
                                                hq2Var2.d = i9;
                                                hq2Var2.e = iM2;
                                                hq2Var2.f = i13;
                                                hq2Var2.g = iM3;
                                                hq2Var2.h = zH;
                                                hq2Var2.i = z;
                                                hq2Var2.j = zH2;
                                                hq2Var2.k = z2;
                                                hq2Var2.l = iM;
                                                hq2Var2.m = i4;
                                                hq2Var2.n = iN2;
                                                hq2Var2.o = i5;
                                                hq2Var2.p = iN;
                                                hq2Var2.a = true;
                                                hq2Var2.b = true;
                                                iq2Var.k = false;
                                            }
                                            return;
                                        }
                                        if (i3 == 1 || ui4Var.o) {
                                            i4 = 0;
                                        } else {
                                            if (!be0Var.e()) {
                                                return;
                                            }
                                            int iN3 = be0Var.n();
                                            if (!z3 || zH) {
                                                i5 = iN3;
                                                i4 = 0;
                                                iN2 = 0;
                                                iN = 0;
                                            } else {
                                                if (!be0Var.e()) {
                                                    return;
                                                }
                                                iN = be0Var.n();
                                                iN2 = 0;
                                                i5 = iN3;
                                                i4 = 0;
                                            }
                                        }
                                        hq2 hq2Var3 = iq2Var.n;
                                        hq2Var3.c = ui4Var;
                                        hq2Var3.d = i9;
                                        hq2Var3.e = iM2;
                                        hq2Var3.f = i13;
                                        hq2Var3.g = iM3;
                                        hq2Var3.h = zH;
                                        hq2Var3.i = z;
                                        hq2Var3.j = zH2;
                                        hq2Var3.k = z2;
                                        hq2Var3.l = iM;
                                        hq2Var3.m = i4;
                                        hq2Var3.n = iN2;
                                        hq2Var3.o = i5;
                                        hq2Var3.p = iN;
                                        hq2Var3.a = true;
                                        hq2Var3.b = true;
                                        iq2Var.k = false;
                                        i5 = 0;
                                        iN2 = 0;
                                        iN = 0;
                                        hq2 hq2Var4 = iq2Var.n;
                                        hq2Var4.c = ui4Var;
                                        hq2Var4.d = i9;
                                        hq2Var4.e = iM2;
                                        hq2Var4.f = i13;
                                        hq2Var4.g = iM3;
                                        hq2Var4.h = zH;
                                        hq2Var4.i = z;
                                        hq2Var4.j = zH2;
                                        hq2Var4.k = z2;
                                        hq2Var4.l = iM;
                                        hq2Var4.m = i4;
                                        hq2Var4.n = iN2;
                                        hq2Var4.o = i5;
                                        hq2Var4.p = iN;
                                        hq2Var4.a = true;
                                        hq2Var4.b = true;
                                        iq2Var.k = false;
                                    }
                                    return;
                                }
                                zH = false;
                                z = false;
                                if (iq2Var.i == 5) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if (z2) {
                                    iM = 0;
                                } else if (!be0Var.e()) {
                                    return;
                                } else {
                                    iM = be0Var.m();
                                }
                                i3 = ui4Var.m;
                                if (i3 != 0) {
                                    if (i3 == 1) {
                                    }
                                    i4 = 0;
                                } else {
                                    if (be0Var.d(i11)) {
                                        return;
                                    }
                                    i4 = be0Var.i(i11);
                                    if (!z3) {
                                    }
                                }
                                i5 = 0;
                                iN2 = 0;
                                iN = 0;
                                hq2 hq2Var5 = iq2Var.n;
                                hq2Var5.c = ui4Var;
                                hq2Var5.d = i9;
                                hq2Var5.e = iM2;
                                hq2Var5.f = i13;
                                hq2Var5.g = iM3;
                                hq2Var5.h = zH;
                                hq2Var5.i = z;
                                hq2Var5.j = zH2;
                                hq2Var5.k = z2;
                                hq2Var5.l = iM;
                                hq2Var5.m = i4;
                                hq2Var5.n = iN2;
                                hq2Var5.o = i5;
                                hq2Var5.p = iN;
                                hq2Var5.a = true;
                                hq2Var5.b = true;
                                iq2Var.k = false;
                            }
                        }
                    }
                }
            }
        }
    }

    public final void h(long j, long j2, int i) {
        if (!this.l || this.k.c) {
            this.d.g(i);
            this.e.g(i);
        }
        this.f.g(i);
        iq2 iq2Var = this.k;
        boolean z = this.n;
        iq2Var.i = i;
        iq2Var.l = j2;
        iq2Var.j = j;
        iq2Var.s = z;
        if (!iq2Var.b || i != 1) {
            if (!iq2Var.c) {
                return;
            }
            if (i != 5 && i != 1 && i != 2) {
                return;
            }
        }
        hq2 hq2Var = iq2Var.m;
        iq2Var.m = iq2Var.n;
        iq2Var.n = hq2Var;
        hq2Var.b = false;
        hq2Var.a = false;
        iq2Var.h = 0;
        iq2Var.k = true;
    }
}
