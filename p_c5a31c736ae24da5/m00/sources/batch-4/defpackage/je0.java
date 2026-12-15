package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class je0 extends w28 {
    public final ArrayList k;
    public int l;

    public je0(or0 or0Var, int i) {
        or0 or0Var2;
        super(or0Var);
        ArrayList<w28> arrayList = new ArrayList();
        this.k = arrayList;
        ((w28) this).f = i;
        or0 or0Var3 = ((w28) this).b;
        or0 or0VarM = or0Var3.m(i);
        while (true) {
            or0Var2 = or0Var3;
            or0Var3 = or0VarM;
            if (or0Var3 == null) {
                break;
            } else {
                or0VarM = or0Var3.m(((w28) this).f);
            }
        }
        ((w28) this).b = or0Var2;
        int i2 = ((w28) this).f;
        arrayList.add(i2 == 0 ? or0Var2.d : i2 == 1 ? or0Var2.e : null);
        or0 or0VarL = or0Var2.l(((w28) this).f);
        while (or0VarL != null) {
            int i3 = ((w28) this).f;
            arrayList.add(i3 == 0 ? or0VarL.d : i3 == 1 ? or0VarL.e : null);
            or0VarL = or0VarL.l(((w28) this).f);
        }
        for (w28 w28Var : arrayList) {
            int i4 = ((w28) this).f;
            if (i4 == 0) {
                w28Var.b.b = this;
            } else if (i4 == 1) {
                w28Var.b.c = this;
            }
        }
        if (((w28) this).f == 0 && ((pr0) ((w28) this).b.T).v0 && arrayList.size() > 1) {
            ((w28) this).b = ((w28) bv0.d(1, arrayList)).b;
        }
        int i5 = ((w28) this).f;
        or0 or0Var4 = ((w28) this).b;
        this.l = i5 == 0 ? or0Var4.i0 : or0Var4.j0;
    }

    /* JADX WARN: Code duplicated, block: B:293:0x00e8 */
    /* JADX WARN: Code duplicated, block: B:62:0x00ce */
    /* JADX WARN: Code duplicated, block: B:64:0x00da */
    /* JADX WARN: Code duplicated, block: B:65:0x00dd */
    /* JADX WARN: Code duplicated, block: B:67:0x00e0 */
    public final void a(yd1 yd1Var) {
        int i;
        int i2;
        boolean z;
        float f;
        int i3;
        int i4;
        int i5;
        int i6;
        float f2;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        float f3;
        ee1 ee1Var = ((w28) this).h;
        if (ee1Var.j) {
            ee1 ee1Var2 = ((w28) this).i;
            if (ee1Var2.j) {
                or0 or0Var = ((w28) this).b.T;
                boolean z2 = or0Var instanceof pr0 ? ((pr0) or0Var).v0 : false;
                int i13 = ee1Var2.g - ee1Var.g;
                ArrayList arrayList = this.k;
                int size = arrayList.size();
                int i14 = 0;
                while (true) {
                    i = -1;
                    i2 = 8;
                    if (i14 >= size) {
                        i14 = -1;
                        break;
                    } else if (((w28) arrayList.get(i14)).b.g0 != 8) {
                        break;
                    } else {
                        i14++;
                    }
                }
                int i15 = size - 1;
                for (int i16 = i15; i16 >= 0; i16--) {
                    if (((w28) arrayList.get(i16)).b.g0 != 8) {
                        i = i16;
                        break;
                    }
                }
                int i17 = 0;
                while (true) {
                    if (i17 >= 2) {
                        z = z2;
                        f = 0.0f;
                        i3 = 0;
                        i4 = 0;
                        i5 = 0;
                        break;
                    }
                    f = 0.0f;
                    int i18 = 0;
                    i5 = 0;
                    int i19 = 0;
                    int i20 = 0;
                    while (i18 < size) {
                        w28 w28Var = (w28) arrayList.get(i18);
                        or0 or0Var2 = w28Var.b;
                        boolean z3 = z2;
                        if (or0Var2.g0 == i2) {
                            i11 = i17;
                        } else {
                            i20++;
                            if (i18 > 0 && i18 >= i14) {
                                i5 += w28Var.h.f;
                            }
                            sh1 sh1Var = w28Var.e;
                            int i21 = ((ee1) sh1Var).g;
                            i11 = i17;
                            boolean z4 = w28Var.d != 3;
                            if (z4) {
                                int i22 = ((w28) this).f;
                                if (i22 == 0 && !((ee1) ((w28) or0Var2.d).e).j) {
                                    return;
                                }
                                if (i22 == 1 && !((ee1) ((w28) or0Var2.e).e).j) {
                                    return;
                                }
                            } else {
                                if (w28Var.a == 1 && i11 == 0) {
                                    i12 = sh1Var.m;
                                    i19++;
                                } else {
                                    if (((ee1) sh1Var).j) {
                                        i12 = i21;
                                    }
                                    if (z4) {
                                        i5 += i12;
                                    } else {
                                        i19++;
                                        f3 = or0Var2.k0[((w28) this).f];
                                        if (f3 >= 0.0f) {
                                            f += f3;
                                        }
                                    }
                                    if (i18 >= i15 && i18 < i) {
                                        i5 += -w28Var.i.f;
                                    }
                                }
                                z4 = true;
                                if (z4) {
                                    i19++;
                                    f3 = or0Var2.k0[((w28) this).f];
                                    if (f3 >= 0.0f) {
                                        f += f3;
                                    }
                                } else {
                                    i5 += i12;
                                }
                                if (i18 >= i15) {
                                }
                            }
                            i12 = i21;
                            if (z4) {
                                i19++;
                                f3 = or0Var2.k0[((w28) this).f];
                                if (f3 >= 0.0f) {
                                    f += f3;
                                }
                            } else {
                                i5 += i12;
                            }
                            if (i18 >= i15) {
                            }
                        }
                        i18++;
                        z2 = z3;
                        i17 = i11;
                        i2 = 8;
                    }
                    z = z2;
                    int i23 = i17;
                    if (i5 < i13 || i19 == 0) {
                        i3 = i19;
                        i4 = i20;
                        break;
                    } else {
                        i17 = i23 + 1;
                        z2 = z;
                        i2 = 8;
                    }
                }
                int i24 = ee1Var.g;
                if (z) {
                    i24 = ee1Var2.g;
                }
                float f4 = 0.5f;
                if (i5 > i13) {
                    i24 = z ? i24 + ((int) (((i5 - i13) / 2.0f) + 0.5f)) : i24 - ((int) (((i5 - i13) / 2.0f) + 0.5f));
                }
                if (i3 > 0) {
                    float f5 = i13 - i5;
                    int i25 = (int) ((f5 / i3) + 0.5f);
                    int i26 = 0;
                    int i27 = 0;
                    while (i26 < size) {
                        float f6 = f4;
                        w28 w28Var2 = (w28) arrayList.get(i26);
                        int i28 = i24;
                        or0 or0Var3 = w28Var2.b;
                        int i29 = i3;
                        sh1 sh1Var2 = w28Var2.e;
                        float f7 = f5;
                        int i30 = i25;
                        if (or0Var3.g0 != 8 && w28Var2.d == 3 && !((ee1) sh1Var2).j) {
                            int i31 = f > 0.0f ? (int) (((or0Var3.k0[((w28) this).f] * f7) / f) + f6) : i30;
                            if (((w28) this).f == 0) {
                                i9 = or0Var3.v;
                                i10 = or0Var3.u;
                            } else {
                                i9 = or0Var3.y;
                                i10 = or0Var3.x;
                            }
                            int iMax = Math.max(i10, w28Var2.a == 1 ? Math.min(i31, sh1Var2.m) : i31);
                            if (i9 > 0) {
                                iMax = Math.min(i9, iMax);
                            }
                            if (iMax != i31) {
                                i27++;
                                i31 = iMax;
                            }
                            sh1Var2.d(i31);
                        }
                        i26++;
                        i24 = i28;
                        f4 = f6;
                        i3 = i29;
                        f5 = f7;
                        i25 = i30;
                    }
                    i6 = i24;
                    f2 = f4;
                    int i32 = i3;
                    if (i27 > 0) {
                        i3 = i32 - i27;
                        i5 = 0;
                        for (int i33 = 0; i33 < size; i33++) {
                            w28 w28Var3 = (w28) arrayList.get(i33);
                            if (w28Var3.b.g0 != 8) {
                                if (i33 > 0 && i33 >= i14) {
                                    i5 += w28Var3.h.f;
                                }
                                i5 += ((ee1) w28Var3.e).g;
                                if (i33 < i15 && i33 < i) {
                                    i5 += -w28Var3.i.f;
                                }
                            }
                        }
                    } else {
                        i3 = i32;
                    }
                    i8 = 2;
                    if (this.l == 2 && i27 == 0) {
                        i7 = 0;
                        this.l = 0;
                    } else {
                        i7 = 0;
                    }
                } else {
                    i6 = i24;
                    f2 = 0.5f;
                    i7 = 0;
                    i8 = 2;
                }
                if (i5 > i13) {
                    this.l = i8;
                }
                if (i4 > 0 && i3 == 0 && i14 == i) {
                    this.l = i8;
                }
                int i34 = this.l;
                if (i34 == 1) {
                    int i35 = i4 > 1 ? (i13 - i5) / (i4 - 1) : i4 == 1 ? (i13 - i5) / 2 : i7;
                    if (i3 > 0) {
                        i35 = i7;
                    }
                    int i36 = i6;
                    for (int i37 = i7; i37 < size; i37++) {
                        w28 w28Var4 = (w28) arrayList.get(z ? size - (i37 + 1) : i37);
                        or0 or0Var4 = w28Var4.b;
                        ee1 ee1Var3 = w28Var4.i;
                        ee1 ee1Var4 = w28Var4.h;
                        if (or0Var4.g0 == 8) {
                            ee1Var4.d(i36);
                            ee1Var3.d(i36);
                        } else {
                            if (i37 > 0) {
                                i36 = z ? i36 - i35 : i36 + i35;
                            }
                            if (i37 > 0 && i37 >= i14) {
                                i36 = z ? i36 - ee1Var4.f : i36 + ee1Var4.f;
                            }
                            if (z) {
                                ee1Var3.d(i36);
                            } else {
                                ee1Var4.d(i36);
                            }
                            sh1 sh1Var3 = w28Var4.e;
                            int i38 = ((ee1) sh1Var3).g;
                            if (w28Var4.d == 3 && w28Var4.a == 1) {
                                i38 = sh1Var3.m;
                            }
                            i36 = z ? i36 - i38 : i36 + i38;
                            if (z) {
                                ee1Var4.d(i36);
                            } else {
                                ee1Var3.d(i36);
                            }
                            w28Var4.g = true;
                            if (i37 < i15 && i37 < i) {
                                i36 = z ? i36 - (-ee1Var3.f) : i36 + (-ee1Var3.f);
                            }
                        }
                    }
                    return;
                }
                if (i34 == 0) {
                    int i39 = (i13 - i5) / (i4 + 1);
                    if (i3 > 0) {
                        i39 = i7;
                    }
                    int i40 = i6;
                    for (int i41 = i7; i41 < size; i41++) {
                        w28 w28Var5 = (w28) arrayList.get(z ? size - (i41 + 1) : i41);
                        or0 or0Var5 = w28Var5.b;
                        ee1 ee1Var5 = w28Var5.i;
                        ee1 ee1Var6 = w28Var5.h;
                        if (or0Var5.g0 == 8) {
                            ee1Var6.d(i40);
                            ee1Var5.d(i40);
                        } else {
                            int i42 = z ? i40 - i39 : i40 + i39;
                            if (i41 > 0 && i41 >= i14) {
                                i42 = z ? i42 - ee1Var6.f : i42 + ee1Var6.f;
                            }
                            if (z) {
                                ee1Var5.d(i42);
                            } else {
                                ee1Var6.d(i42);
                            }
                            sh1 sh1Var4 = w28Var5.e;
                            int iMin = ((ee1) sh1Var4).g;
                            if (w28Var5.d == 3 && w28Var5.a == 1) {
                                iMin = Math.min(iMin, sh1Var4.m);
                            }
                            i40 = z ? i42 - iMin : i42 + iMin;
                            if (z) {
                                ee1Var6.d(i40);
                            } else {
                                ee1Var5.d(i40);
                            }
                            if (i41 < i15 && i41 < i) {
                                i40 = z ? i40 - (-ee1Var5.f) : i40 + (-ee1Var5.f);
                            }
                        }
                    }
                    return;
                }
                if (i34 == 2) {
                    int i43 = ((w28) this).f;
                    or0 or0Var6 = ((w28) this).b;
                    float f8 = i43 == 0 ? or0Var6.d0 : or0Var6.e0;
                    if (z) {
                        f8 = 1.0f - f8;
                    }
                    int i44 = (int) (((i13 - i5) * f8) + f2);
                    if (i44 < 0 || i3 > 0) {
                        i44 = i7;
                    }
                    int i45 = z ? i6 - i44 : i6 + i44;
                    for (int i46 = i7; i46 < size; i46++) {
                        w28 w28Var6 = (w28) arrayList.get(z ? size - (i46 + 1) : i46);
                        or0 or0Var7 = w28Var6.b;
                        ee1 ee1Var7 = w28Var6.i;
                        ee1 ee1Var8 = w28Var6.h;
                        if (or0Var7.g0 == 8) {
                            ee1Var8.d(i45);
                            ee1Var7.d(i45);
                        } else {
                            if (i46 > 0 && i46 >= i14) {
                                i45 = z ? i45 - ee1Var8.f : i45 + ee1Var8.f;
                            }
                            if (z) {
                                ee1Var7.d(i45);
                            } else {
                                ee1Var8.d(i45);
                            }
                            sh1 sh1Var5 = w28Var6.e;
                            int i47 = ((ee1) sh1Var5).g;
                            if (w28Var6.d == 3 && w28Var6.a == 1) {
                                i47 = sh1Var5.m;
                            }
                            i45 = z ? i45 - i47 : i45 + i47;
                            if (z) {
                                ee1Var8.d(i45);
                            } else {
                                ee1Var7.d(i45);
                            }
                            if (i46 < i15 && i46 < i) {
                                i45 = z ? i45 - (-ee1Var7.f) : i45 + (-ee1Var7.f);
                            }
                        }
                    }
                }
            }
        }
    }

    public final void d() {
        ArrayList arrayList = this.k;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((w28) it.next()).d();
        }
        int size = arrayList.size();
        if (size < 1) {
            return;
        }
        or0 or0Var = ((w28) arrayList.get(0)).b;
        or0 or0Var2 = ((w28) arrayList.get(size - 1)).b;
        int i = ((w28) this).f;
        ee1 ee1Var = ((w28) this).i;
        ee1 ee1Var2 = ((w28) this).h;
        if (i == 0) {
            sq0 sq0Var = or0Var.I;
            sq0 sq0Var2 = or0Var2.K;
            ee1 ee1VarI = w28.i(sq0Var, 0);
            int iE = sq0Var.e();
            or0 or0VarM = m();
            if (or0VarM != null) {
                iE = or0VarM.I.e();
            }
            if (ee1VarI != null) {
                w28.b(ee1Var2, ee1VarI, iE);
            }
            ee1 ee1VarI2 = w28.i(sq0Var2, 0);
            int iE2 = sq0Var2.e();
            or0 or0VarN = n();
            if (or0VarN != null) {
                iE2 = or0VarN.K.e();
            }
            if (ee1VarI2 != null) {
                w28.b(ee1Var, ee1VarI2, -iE2);
            }
        } else {
            sq0 sq0Var3 = or0Var.J;
            sq0 sq0Var4 = or0Var2.L;
            ee1 ee1VarI3 = w28.i(sq0Var3, 1);
            int iE3 = sq0Var3.e();
            or0 or0VarM2 = m();
            if (or0VarM2 != null) {
                iE3 = or0VarM2.J.e();
            }
            if (ee1VarI3 != null) {
                w28.b(ee1Var2, ee1VarI3, iE3);
            }
            ee1 ee1VarI4 = w28.i(sq0Var4, 1);
            int iE4 = sq0Var4.e();
            or0 or0VarN2 = n();
            if (or0VarN2 != null) {
                iE4 = or0VarN2.L.e();
            }
            if (ee1VarI4 != null) {
                w28.b(ee1Var, ee1VarI4, -iE4);
            }
        }
        ee1Var2.a = this;
        ee1Var.a = this;
    }

    public final void e() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.k;
            if (i >= arrayList.size()) {
                return;
            }
            ((w28) arrayList.get(i)).e();
            i++;
        }
    }

    public final void f() {
        ((w28) this).c = null;
        Iterator it = this.k.iterator();
        while (it.hasNext()) {
            ((w28) it.next()).f();
        }
    }

    public final long j() {
        ArrayList arrayList = this.k;
        int size = arrayList.size();
        long j = 0;
        for (int i = 0; i < size; i++) {
            w28 w28Var = (w28) arrayList.get(i);
            j = ((long) w28Var.i.f) + w28Var.j() + j + ((long) w28Var.h.f);
        }
        return j;
    }

    public final boolean k() {
        ArrayList arrayList = this.k;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (!((w28) arrayList.get(i)).k()) {
                return false;
            }
        }
        return true;
    }

    public final or0 m() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.k;
            if (i >= arrayList.size()) {
                return null;
            }
            or0 or0Var = ((w28) arrayList.get(i)).b;
            if (or0Var.g0 != 8) {
                return or0Var;
            }
            i++;
        }
    }

    public final or0 n() {
        ArrayList arrayList = this.k;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            or0 or0Var = ((w28) arrayList.get(size)).b;
            if (or0Var.g0 != 8) {
                return or0Var;
            }
        }
        return null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ChainRun ");
        sb.append(((w28) this).f == 0 ? "horizontal : " : "vertical : ");
        for (w28 w28Var : this.k) {
            sb.append("<");
            sb.append(w28Var);
            sb.append("> ");
        }
        return sb.toString();
    }
}
