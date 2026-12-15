package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Pair;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class de1 {
    public boolean a;
    public boolean b;
    public Object c;
    public Object d;
    public List e;
    public Object f;
    public Object g;
    public Object h;

    public static final void a(de1 de1Var, w76 w76Var) throws Throwable {
        Object z46Var;
        kx kxVar = (kx) de1Var.d;
        h41 h41Var = (h41) de1Var.c;
        c66 c66Var = h41Var.g;
        c66 c66Var2 = c66.z;
        if (c66Var == c66Var2) {
            v05.K(w76Var, "PRAGMA journal_mode = WAL");
        } else {
            v05.K(w76Var, "PRAGMA journal_mode = TRUNCATE");
        }
        if (h41Var.g == c66Var2) {
            v05.K(w76Var, "PRAGMA synchronous = NORMAL");
        } else {
            v05.K(w76Var, "PRAGMA synchronous = FULL");
        }
        f(w76Var);
        j86 j86VarB0 = w76Var.B0("PRAGMA user_version");
        try {
            j86VarB0.v0();
            int i = (int) j86VarB0.getLong(0);
            j93.e(j86VarB0, null);
            int i2 = kxVar.a;
            if (i != i2) {
                v05.K(w76Var, "BEGIN EXCLUSIVE TRANSACTION");
                try {
                    if (i == 0) {
                        de1Var.j(w76Var);
                    } else {
                        de1Var.k(w76Var, i, i2);
                    }
                    v05.K(w76Var, "PRAGMA user_version = " + i2);
                    z46Var = Unit.INSTANCE;
                } catch (Throwable th) {
                    z46Var = new z46(th);
                }
                if (!(z46Var instanceof z46)) {
                    v05.K(w76Var, "END TRANSACTION");
                }
                Throwable thA = a56.a(z46Var);
                if (thA != null) {
                    v05.K(w76Var, "ROLLBACK TRANSACTION");
                    throw thA;
                }
            }
            de1Var.l(w76Var);
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                j93.e(j86VarB0, th2);
                throw th3;
            }
        }
    }

    public static void f(w76 w76Var) {
        j86 j86VarB0 = w76Var.B0("PRAGMA busy_timeout");
        try {
            j86VarB0.v0();
            long j = j86VarB0.getLong(0);
            j93.e(j86VarB0, null);
            if (j < 3000) {
                v05.K(w76Var, "PRAGMA busy_timeout = 3000");
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                j93.e(j86VarB0, th);
                throw th2;
            }
        }
    }

    public void b(ee1 ee1Var, int i, ArrayList arrayList, n76 n76Var) {
        w28 w28Var = ee1Var.d;
        n76 n76Var2 = w28Var.c;
        ee1 ee1Var2 = w28Var.i;
        ee1 ee1Var3 = w28Var.h;
        if (n76Var2 == null) {
            pr0 pr0Var = (pr0) this.c;
            if (w28Var == ((or0) pr0Var).d || w28Var == ((or0) pr0Var).e) {
                return;
            }
            if (n76Var == null) {
                n76Var = new n76();
                n76Var.a = null;
                n76Var.b = new ArrayList();
                n76Var.a = w28Var;
                arrayList.add(n76Var);
            }
            w28Var.c = n76Var;
            n76Var.b.add(w28Var);
            for (yd1 yd1Var : ee1Var3.k) {
                if (yd1Var instanceof ee1) {
                    b((ee1) yd1Var, i, arrayList, n76Var);
                }
            }
            for (yd1 yd1Var2 : ee1Var2.k) {
                if (yd1Var2 instanceof ee1) {
                    b((ee1) yd1Var2, i, arrayList, n76Var);
                }
            }
            if (i == 1 && (w28Var instanceof jt7)) {
                for (yd1 yd1Var3 : ((jt7) w28Var).k.k) {
                    if (yd1Var3 instanceof ee1) {
                        b((ee1) yd1Var3, i, arrayList, n76Var);
                    }
                }
            }
            Iterator it = ee1Var3.l.iterator();
            while (it.hasNext()) {
                b((ee1) it.next(), i, arrayList, n76Var);
            }
            Iterator it2 = ee1Var2.l.iterator();
            while (it2.hasNext()) {
                b((ee1) it2.next(), i, arrayList, n76Var);
            }
            if (i == 1 && (w28Var instanceof jt7)) {
                Iterator it3 = ((jt7) w28Var).k.l.iterator();
                while (it3.hasNext()) {
                    b((ee1) it3.next(), i, arrayList, n76Var);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01b2 */
    /* JADX WARN: Code duplicated, block: B:102:0x01be */
    /* JADX WARN: Code duplicated, block: B:105:0x01cb */
    /* JADX WARN: Code duplicated, block: B:114:0x021a */
    /* JADX WARN: Code duplicated, block: B:123:0x025d */
    /* JADX WARN: Code duplicated, block: B:146:0x0303 */
    /* JADX WARN: Code duplicated, block: B:149:0x0315 */
    /* JADX WARN: Code duplicated, block: B:150:0x0328 */
    /* JADX WARN: Code duplicated, block: B:156:0x00bc */
    /* JADX WARN: Code duplicated, block: B:157:0x02f8 */
    /* JADX WARN: Code duplicated, block: B:158:0x00bc */
    /* JADX WARN: Code duplicated, block: B:159:0x00d7 */
    /* JADX WARN: Code duplicated, block: B:160:0x0118 */
    /* JADX WARN: Code duplicated, block: B:165:0x01b0 */
    /* JADX WARN: Code duplicated, block: B:166:0x01fc */
    /* JADX WARN: Code duplicated, block: B:167:0x0226 */
    /* JADX WARN: Code duplicated, block: B:169:0x0268 */
    /* JADX WARN: Code duplicated, block: B:171:0x0293 */
    /* JADX WARN: Code duplicated, block: B:180:0x028c */
    /* JADX WARN: Code duplicated, block: B:182:0x0253 */
    /* JADX WARN: Code duplicated, block: B:184:0x0216 */
    /* JADX WARN: Code duplicated, block: B:186:0x0211 */
    /* JADX WARN: Code duplicated, block: B:187:0x01f6 */
    /* JADX WARN: Code duplicated, block: B:188:0x019d */
    /* JADX WARN: Code duplicated, block: B:190:0x016b */
    /* JADX WARN: Code duplicated, block: B:192:0x0130 */
    /* JADX WARN: Code duplicated, block: B:194:0x012c */
    /* JADX WARN: Code duplicated, block: B:195:0x0113 */
    /* JADX WARN: Code duplicated, block: B:197:0x00c2 */
    /* JADX WARN: Code duplicated, block: B:199:0x000a */
    /* JADX WARN: Code duplicated, block: B:57:0x00b3 */
    /* JADX WARN: Code duplicated, block: B:59:0x00b6 */
    /* JADX WARN: Code duplicated, block: B:61:0x00b9 */
    /* JADX WARN: Code duplicated, block: B:66:0x00c7 */
    /* JADX WARN: Code duplicated, block: B:73:0x00d9 */
    /* JADX WARN: Code duplicated, block: B:95:0x01a2 */
    /* JADX WARN: Code duplicated, block: B:96:0x01a4 */
    public void c(pr0 pr0Var) {
        int i;
        int iQ;
        int iK;
        int iK2;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        float f;
        int i14;
        int i15;
        ArrayList<or0> arrayList = pr0Var.q0;
        int[] iArr = ((or0) pr0Var).p0;
        for (or0 or0Var : arrayList) {
            int[] iArr2 = or0Var.p0;
            sq0[] sq0VarArr = or0Var.Q;
            sq0 sq0Var = or0Var.L;
            sq0 sq0Var2 = or0Var.J;
            sq0 sq0Var3 = or0Var.K;
            sq0 sq0Var4 = or0Var.I;
            int i16 = iArr2[0];
            int i17 = iArr2[1];
            if (or0Var.g0 == 8) {
                or0Var.a = true;
            } else {
                float f2 = or0Var.w;
                if (f2 < 1.0f && i16 == 3) {
                    or0Var.r = 2;
                }
                float f3 = or0Var.z;
                if (f3 < 1.0f && i17 == 3) {
                    or0Var.s = 2;
                }
                if (or0Var.W > 0.0f) {
                    if (i16 == 3 && (i17 == 2 || i17 == 1)) {
                        or0Var.r = 3;
                    } else if (i17 == 3 && (i16 == 2 || i16 == 1)) {
                        or0Var.s = 3;
                    } else if (i16 == 3 && i17 == 3) {
                        if (or0Var.r == 0) {
                            or0Var.r = 3;
                        }
                        if (or0Var.s == 0) {
                            or0Var.s = 3;
                        }
                    }
                }
                if (i16 == 3 && or0Var.r == 1 && (sq0Var4.f == null || sq0Var3.f == null)) {
                    i16 = 2;
                }
                if (i17 == 3 && or0Var.s == 1 && (sq0Var2.f == null || sq0Var.f == null)) {
                    i17 = 2;
                }
                ut2 ut2Var = or0Var.d;
                ((w28) ut2Var).d = i16;
                int i18 = or0Var.r;
                ((w28) ut2Var).a = i18;
                jt7 jt7Var = or0Var.e;
                ((w28) jt7Var).d = i17;
                int i19 = or0Var.s;
                ((w28) jt7Var).a = i19;
                if (i16 == 4 || i16 == 1) {
                    if (i17 == 4) {
                        if (i17 != 1) {
                            i3 = 2;
                            if (i17 != 2) {
                                if (i16 != 3) {
                                    i4 = i17;
                                    i5 = 1;
                                } else if (i17 == i3 && i17 != 1) {
                                    i4 = i17;
                                    i6 = 3;
                                    i5 = 1;
                                    if (i4 != i6) {
                                        i4 = i4;
                                        i7 = 1;
                                        i16 = i16;
                                    } else if (i16 == i3 && i16 != i5) {
                                        i8 = i6;
                                        i4 = i4;
                                        i3 = i3;
                                        i7 = 1;
                                        i16 = i16;
                                        if (i16 != i8 && i4 == i8) {
                                            if (i18 == i7 || i19 == i7) {
                                                h(i3, 0, i3, 0, or0Var);
                                                ((w28) or0Var.d).e.m = or0Var.q();
                                                ((w28) or0Var.e).e.m = or0Var.k();
                                            } else if (i19 == 2 && i18 == 2 && iArr[0] == i5 && iArr[i7] == i5) {
                                                h(i5, (int) ((f2 * pr0Var.q()) + 0.5f), i5, (int) ((f3 * pr0Var.k()) + 0.5f), or0Var);
                                                ((w28) or0Var.d).e.d(or0Var.q());
                                                ((w28) or0Var.e).e.d(or0Var.k());
                                                or0Var.a = true;
                                            }
                                        }
                                    } else if (i19 == i6) {
                                        if (i16 == i3) {
                                            h(i3, 0, i3, 0, or0Var);
                                        }
                                        int iQ2 = or0Var.q();
                                        f = or0Var.W;
                                        if (or0Var.X == -1) {
                                            f = 1.0f / f;
                                        }
                                        h(i5, iQ2, i5, (int) ((iQ2 * f) + 0.5f), or0Var);
                                        ((w28) or0Var.d).e.d(or0Var.q());
                                        ((w28) or0Var.e).e.d(or0Var.k());
                                        or0Var.a = true;
                                    } else {
                                        i9 = i4;
                                        i10 = i5;
                                        i11 = i3;
                                        if (i19 == 1) {
                                            h(i16, 0, i11, 0, or0Var);
                                            ((w28) or0Var.e).e.m = or0Var.k();
                                        } else {
                                            i12 = i16;
                                            if (i19 == 2) {
                                                i13 = iArr[1];
                                                if (i13 != i10 || i13 == 4) {
                                                    h(i12, or0Var.q(), i10, (int) ((f3 * pr0Var.k()) + 0.5f), or0Var);
                                                    ((w28) or0Var.d).e.d(or0Var.q());
                                                    ((w28) or0Var.e).e.d(or0Var.k());
                                                    or0Var.a = true;
                                                } else {
                                                    i7 = 1;
                                                }
                                            } else if (sq0VarArr[2].f != null || sq0VarArr[3].f == null) {
                                                h(i11, 0, i9, 0, or0Var);
                                                ((w28) or0Var.d).e.d(or0Var.q());
                                                ((w28) or0Var.e).e.d(or0Var.k());
                                                or0Var.a = true;
                                            } else {
                                                i7 = 1;
                                            }
                                        }
                                    }
                                    i8 = 3;
                                    if (i16 != i8) {
                                    }
                                } else if (i18 == 3) {
                                    if (i17 == i3) {
                                        h(i3, 0, i3, 0, or0Var);
                                    }
                                    int iK3 = or0Var.k();
                                    h(1, (int) ((iK3 * or0Var.W) + 0.5f), 1, iK3, or0Var);
                                    ((w28) or0Var.d).e.d(or0Var.q());
                                    ((w28) or0Var.e).e.d(or0Var.k());
                                    or0Var.a = true;
                                } else {
                                    i14 = i3;
                                    if (i18 == 1) {
                                        h(i14, 0, i17, 0, or0Var);
                                        ((w28) or0Var.d).e.m = or0Var.q();
                                    } else {
                                        i3 = i14;
                                        if (i18 == 2) {
                                            i15 = iArr[0];
                                            if (i15 != 1 || i15 == 4) {
                                                h(1, (int) ((f2 * pr0Var.q()) + 0.5f), i17, or0Var.k(), or0Var);
                                                ((w28) or0Var.d).e.d(or0Var.q());
                                                ((w28) or0Var.e).e.d(or0Var.k());
                                                or0Var.a = true;
                                            } else {
                                                i5 = 1;
                                                i4 = i17;
                                            }
                                        } else {
                                            i5 = 1;
                                            i4 = i17;
                                            if (sq0VarArr[0].f != null || sq0VarArr[1].f == null) {
                                                h(i3, 0, i4, 0, or0Var);
                                                ((w28) or0Var.d).e.d(or0Var.q());
                                                ((w28) or0Var.e).e.d(or0Var.k());
                                                or0Var.a = true;
                                            }
                                        }
                                    }
                                }
                                i6 = 3;
                                if (i4 != i6) {
                                    if (i16 == i3) {
                                    }
                                    if (i19 == i6) {
                                        if (i16 == i3) {
                                            h(i3, 0, i3, 0, or0Var);
                                        }
                                        int iQ3 = or0Var.q();
                                        f = or0Var.W;
                                        if (or0Var.X == -1) {
                                            f = 1.0f / f;
                                        }
                                        h(i5, iQ3, i5, (int) ((iQ3 * f) + 0.5f), or0Var);
                                        ((w28) or0Var.d).e.d(or0Var.q());
                                        ((w28) or0Var.e).e.d(or0Var.k());
                                        or0Var.a = true;
                                    } else {
                                        i9 = i4;
                                        i10 = i5;
                                        i11 = i3;
                                        if (i19 == 1) {
                                            h(i16, 0, i11, 0, or0Var);
                                            ((w28) or0Var.e).e.m = or0Var.k();
                                        } else {
                                            i12 = i16;
                                            if (i19 == 2) {
                                                i13 = iArr[1];
                                                if (i13 != i10) {
                                                }
                                                h(i12, or0Var.q(), i10, (int) ((f3 * pr0Var.k()) + 0.5f), or0Var);
                                                ((w28) or0Var.d).e.d(or0Var.q());
                                                ((w28) or0Var.e).e.d(or0Var.k());
                                                or0Var.a = true;
                                            } else {
                                                if (sq0VarArr[2].f != null) {
                                                }
                                                h(i11, 0, i9, 0, or0Var);
                                                ((w28) or0Var.d).e.d(or0Var.q());
                                                ((w28) or0Var.e).e.d(or0Var.k());
                                                or0Var.a = true;
                                            }
                                        }
                                    }
                                } else {
                                    i4 = i4;
                                    i7 = 1;
                                    i16 = i16;
                                }
                                i8 = 3;
                                if (i16 != i8) {
                                }
                            }
                        } else {
                            i = 1;
                        }
                        iQ = or0Var.q();
                        if (i16 == 4) {
                            iQ = (pr0Var.q() - sq0Var4.g) - sq0Var3.g;
                            i16 = i;
                        }
                        iK = or0Var.k();
                        if (i17 == 4) {
                            iK2 = (pr0Var.k() - sq0Var2.g) - sq0Var.g;
                            i2 = i;
                        } else {
                            iK2 = iK;
                            i2 = i17;
                        }
                        h(i16, iQ, i2, iK2, or0Var);
                        ((w28) or0Var.d).e.d(or0Var.q());
                        ((w28) or0Var.e).e.d(or0Var.k());
                        or0Var.a = true;
                    }
                    i = 1;
                    iQ = or0Var.q();
                    if (i16 == 4) {
                        iQ = (pr0Var.q() - sq0Var4.g) - sq0Var3.g;
                        i16 = i;
                    }
                    iK = or0Var.k();
                    if (i17 == 4) {
                        iK2 = (pr0Var.k() - sq0Var2.g) - sq0Var.g;
                        i2 = i;
                    } else {
                        iK2 = iK;
                        i2 = i17;
                    }
                    h(i16, iQ, i2, iK2, or0Var);
                    ((w28) or0Var.d).e.d(or0Var.q());
                    ((w28) or0Var.e).e.d(or0Var.k());
                    or0Var.a = true;
                } else {
                    i3 = 2;
                    if (i16 == 2) {
                        if (i17 == 4) {
                            if (i17 != 1) {
                                i3 = 2;
                                if (i17 != 2) {
                                }
                            } else {
                                i = 1;
                            }
                            iQ = or0Var.q();
                            if (i16 == 4) {
                                iQ = (pr0Var.q() - sq0Var4.g) - sq0Var3.g;
                                i16 = i;
                            }
                            iK = or0Var.k();
                            if (i17 == 4) {
                                iK2 = (pr0Var.k() - sq0Var2.g) - sq0Var.g;
                                i2 = i;
                            } else {
                                iK2 = iK;
                                i2 = i17;
                            }
                            h(i16, iQ, i2, iK2, or0Var);
                            ((w28) or0Var.d).e.d(or0Var.q());
                            ((w28) or0Var.e).e.d(or0Var.k());
                            or0Var.a = true;
                        }
                        i = 1;
                        iQ = or0Var.q();
                        if (i16 == 4) {
                            iQ = (pr0Var.q() - sq0Var4.g) - sq0Var3.g;
                            i16 = i;
                        }
                        iK = or0Var.k();
                        if (i17 == 4) {
                            iK2 = (pr0Var.k() - sq0Var2.g) - sq0Var.g;
                            i2 = i;
                        } else {
                            iK2 = iK;
                            i2 = i17;
                        }
                        h(i16, iQ, i2, iK2, or0Var);
                        ((w28) or0Var.d).e.d(or0Var.q());
                        ((w28) or0Var.e).e.d(or0Var.k());
                        or0Var.a = true;
                    }
                    if (i16 != 3) {
                        if (i17 == i3) {
                        }
                        if (i18 == 3) {
                            if (i17 == i3) {
                                h(i3, 0, i3, 0, or0Var);
                            }
                            int iK4 = or0Var.k();
                            h(1, (int) ((iK4 * or0Var.W) + 0.5f), 1, iK4, or0Var);
                            ((w28) or0Var.d).e.d(or0Var.q());
                            ((w28) or0Var.e).e.d(or0Var.k());
                            or0Var.a = true;
                        } else {
                            i14 = i3;
                            if (i18 == 1) {
                                h(i14, 0, i17, 0, or0Var);
                                ((w28) or0Var.d).e.m = or0Var.q();
                            } else {
                                i3 = i14;
                                if (i18 == 2) {
                                    i15 = iArr[0];
                                    if (i15 != 1) {
                                    }
                                    h(1, (int) ((f2 * pr0Var.q()) + 0.5f), i17, or0Var.k(), or0Var);
                                    ((w28) or0Var.d).e.d(or0Var.q());
                                    ((w28) or0Var.e).e.d(or0Var.k());
                                    or0Var.a = true;
                                } else {
                                    i5 = 1;
                                    i4 = i17;
                                    if (sq0VarArr[0].f != null) {
                                    }
                                    h(i3, 0, i4, 0, or0Var);
                                    ((w28) or0Var.d).e.d(or0Var.q());
                                    ((w28) or0Var.e).e.d(or0Var.k());
                                    or0Var.a = true;
                                }
                            }
                        }
                    } else {
                        i4 = i17;
                        i5 = 1;
                    }
                    i6 = 3;
                    if (i4 != i6) {
                        if (i16 == i3) {
                        }
                        if (i19 == i6) {
                            if (i16 == i3) {
                                h(i3, 0, i3, 0, or0Var);
                            }
                            int iQ4 = or0Var.q();
                            f = or0Var.W;
                            if (or0Var.X == -1) {
                                f = 1.0f / f;
                            }
                            h(i5, iQ4, i5, (int) ((iQ4 * f) + 0.5f), or0Var);
                            ((w28) or0Var.d).e.d(or0Var.q());
                            ((w28) or0Var.e).e.d(or0Var.k());
                            or0Var.a = true;
                        } else {
                            i9 = i4;
                            i10 = i5;
                            i11 = i3;
                            if (i19 == 1) {
                                h(i16, 0, i11, 0, or0Var);
                                ((w28) or0Var.e).e.m = or0Var.k();
                            } else {
                                i12 = i16;
                                if (i19 == 2) {
                                    i13 = iArr[1];
                                    if (i13 != i10) {
                                    }
                                    h(i12, or0Var.q(), i10, (int) ((f3 * pr0Var.k()) + 0.5f), or0Var);
                                    ((w28) or0Var.d).e.d(or0Var.q());
                                    ((w28) or0Var.e).e.d(or0Var.k());
                                    or0Var.a = true;
                                } else {
                                    if (sq0VarArr[2].f != null) {
                                    }
                                    h(i11, 0, i9, 0, or0Var);
                                    ((w28) or0Var.d).e.d(or0Var.q());
                                    ((w28) or0Var.e).e.d(or0Var.k());
                                    or0Var.a = true;
                                }
                            }
                        }
                    } else {
                        i4 = i4;
                        i7 = 1;
                        i16 = i16;
                    }
                    i8 = 3;
                    if (i16 != i8) {
                    }
                }
            }
        }
    }

    public void d() {
        pr0 pr0Var = (pr0) this.c;
        ArrayList arrayList = (ArrayList) this.f;
        ArrayList<w28> arrayList2 = (ArrayList) this.e;
        arrayList2.clear();
        pr0 pr0Var2 = (pr0) this.d;
        ((or0) pr0Var2).d.f();
        ((or0) pr0Var2).e.f();
        arrayList2.add(((or0) pr0Var2).d);
        arrayList2.add(((or0) pr0Var2).e);
        HashSet hashSet = null;
        for (or0 or0Var : pr0Var2.q0) {
            if (or0Var instanceof zp2) {
                aq2 aq2Var = new aq2(or0Var);
                or0Var.d.f();
                or0Var.e.f();
                ((w28) aq2Var).f = ((zp2) or0Var).u0;
                arrayList2.add(aq2Var);
            } else {
                if (or0Var.x()) {
                    if (or0Var.b == null) {
                        or0Var.b = new je0(or0Var, 0);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(or0Var.b);
                } else {
                    arrayList2.add(or0Var.d);
                }
                if (or0Var.y()) {
                    if (or0Var.c == null) {
                        or0Var.c = new je0(or0Var, 1);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(or0Var.c);
                } else {
                    arrayList2.add(or0Var.e);
                }
                if (or0Var instanceof zr2) {
                    arrayList2.add(new yr2(or0Var));
                }
            }
        }
        if (hashSet != null) {
            arrayList2.addAll(hashSet);
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            ((w28) it.next()).f();
        }
        for (w28 w28Var : arrayList2) {
            if (w28Var.b != pr0Var2) {
                w28Var.d();
            }
        }
        arrayList.clear();
        g(((or0) pr0Var).d, 0, arrayList);
        g(((or0) pr0Var).e, 1, arrayList);
        this.a = false;
    }

    public int e(pr0 pr0Var, int i) {
        ArrayList arrayList;
        int i2;
        long j;
        float f;
        long j2;
        ArrayList arrayList2 = (ArrayList) this.f;
        int size = arrayList2.size();
        long j3 = 0;
        int i3 = 0;
        long jMax = 0;
        while (i3 < size) {
            w28 w28Var = ((n76) arrayList2.get(i3)).a;
            if (!(w28Var instanceof je0) ? !(i != 0 ? (w28Var instanceof jt7) : (w28Var instanceof ut2)) : ((w28) ((je0) w28Var)).f != i) {
                ee1 ee1Var = (i == 0 ? ((or0) pr0Var).d : ((or0) pr0Var).e).h;
                ee1 ee1Var2 = (i == 0 ? ((or0) pr0Var).d : ((or0) pr0Var).e).i;
                ee1 ee1Var3 = w28Var.h;
                ee1 ee1Var4 = w28Var.i;
                boolean zContains = ee1Var3.l.contains(ee1Var);
                boolean zContains2 = ee1Var4.l.contains(ee1Var2);
                long j4 = w28Var.j();
                if (zContains && zContains2) {
                    long jB = n76.b(ee1Var3, j3);
                    arrayList = arrayList2;
                    long jA = n76.a(ee1Var4, j3);
                    long j5 = jB - j4;
                    int i4 = ee1Var4.f;
                    i2 = i3;
                    if (j5 >= (-i4)) {
                        j5 += (long) i4;
                    }
                    long j6 = ee1Var3.f;
                    long j7 = ((-jA) - j4) - j6;
                    if (j7 >= j6) {
                        j7 -= j6;
                    }
                    or0 or0Var = w28Var.b;
                    if (i == 0) {
                        f = or0Var.d0;
                    } else if (i == 1) {
                        f = or0Var.e0;
                    } else {
                        or0Var.getClass();
                        f = -1.0f;
                    }
                    if (f > 0.0f) {
                        j2 = (long) ((j5 / (1.0f - f)) + (j7 / f));
                    } else {
                        j2 = 0;
                    }
                    float f2 = j2;
                    j = (((long) ee1Var3.f) + ((((long) ((f2 * f) + 0.5f)) + j4) + ((long) dr0.a(1.0f, f, f2, 0.5f)))) - ((long) ee1Var4.f);
                } else {
                    arrayList = arrayList2;
                    i2 = i3;
                    if (zContains) {
                        j = Math.max(n76.b(ee1Var3, ee1Var3.f), ((long) ee1Var3.f) + j4);
                    } else if (zContains2) {
                        j = Math.max(-n76.a(ee1Var4, ee1Var4.f), ((long) (-ee1Var4.f)) + j4);
                    } else {
                        j = (w28Var.j() + ((long) ee1Var3.f)) - ((long) ee1Var4.f);
                    }
                }
            } else {
                arrayList = arrayList2;
                j = j3;
                i2 = i3;
            }
            jMax = Math.max(jMax, j);
            i3 = i2 + 1;
            arrayList2 = arrayList;
            j3 = 0;
        }
        return (int) jMax;
    }

    public void g(w28 w28Var, int i, ArrayList arrayList) {
        ee1 ee1Var = w28Var.h;
        ee1 ee1Var2 = w28Var.i;
        for (yd1 yd1Var : ee1Var.k) {
            if (yd1Var instanceof ee1) {
                b((ee1) yd1Var, i, arrayList, null);
            } else if (yd1Var instanceof w28) {
                b(((w28) yd1Var).h, i, arrayList, null);
            }
        }
        for (yd1 yd1Var2 : ee1Var2.k) {
            if (yd1Var2 instanceof ee1) {
                b((ee1) yd1Var2, i, arrayList, null);
            } else if (yd1Var2 instanceof w28) {
                b(((w28) yd1Var2).i, i, arrayList, null);
            }
        }
        if (i == 1) {
            for (yd1 yd1Var3 : ((jt7) w28Var).k.k) {
                if (yd1Var3 instanceof ee1) {
                    b((ee1) yd1Var3, i, arrayList, null);
                }
            }
        }
    }

    public void h(int i, int i2, int i3, int i4, or0 or0Var) {
        gz gzVar = (gz) this.h;
        gzVar.a = i;
        gzVar.b = i3;
        gzVar.c = i2;
        gzVar.d = i4;
        ((yc5) this.g).d(or0Var, gzVar);
        or0Var.O(gzVar.e);
        or0Var.L(gzVar.f);
        or0Var.E = gzVar.h;
        or0Var.I(gzVar.g);
    }

    public void i() {
        de1 de1Var;
        dz dzVar;
        for (or0 or0Var : ((pr0) this.c).q0) {
            if (!or0Var.a) {
                int[] iArr = or0Var.p0;
                boolean z = false;
                int i = iArr[0];
                int i2 = iArr[1];
                int i3 = or0Var.r;
                int i4 = or0Var.s;
                boolean z2 = i == 2 || (i == 3 && i3 == 1);
                if (i2 == 2 || (i2 == 3 && i4 == 1)) {
                    z = true;
                }
                sh1 sh1Var = ((w28) or0Var.d).e;
                boolean z3 = sh1Var.j;
                sh1 sh1Var2 = ((w28) or0Var.e).e;
                boolean z4 = sh1Var2.j;
                boolean z5 = z2;
                if (z3 && z4) {
                    de1Var = this;
                    de1Var.h(1, sh1Var.g, 1, sh1Var2.g, or0Var);
                    or0Var.a = true;
                } else if (z3 && z) {
                    de1Var = this;
                    de1Var.h(1, sh1Var.g, 2, sh1Var2.g, or0Var);
                    jt7 jt7Var = or0Var.e;
                    if (i2 == 3) {
                        ((w28) jt7Var).e.m = or0Var.k();
                    } else {
                        ((w28) jt7Var).e.d(or0Var.k());
                        or0Var.a = true;
                    }
                } else {
                    de1Var = this;
                    if (z4 && z5) {
                        de1Var.h(2, sh1Var.g, 1, sh1Var2.g, or0Var);
                        ut2 ut2Var = or0Var.d;
                        if (i == 3) {
                            ((w28) ut2Var).e.m = or0Var.q();
                        } else {
                            ((w28) ut2Var).e.d(or0Var.q());
                            or0Var.a = true;
                        }
                    }
                }
                if (or0Var.a && (dzVar = or0Var.e.l) != null) {
                    dzVar.d(or0Var.a0);
                }
                this = de1Var;
            }
        }
    }

    public void j(w76 w76Var) {
        kx kxVar = (kx) this.d;
        w76Var.getClass();
        j86 j86VarB0 = w76Var.B0("SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'");
        try {
            boolean z = false;
            if (j86VarB0.v0() && j86VarB0.getLong(0) == 0) {
                z = true;
            }
            j93.e(j86VarB0, null);
            kxVar.e(w76Var);
            if (!z) {
                y8 y8VarZ = kxVar.z(w76Var);
                if (!y8VarZ.b) {
                    jf4.q(y8VarZ.c, "Pre-packaged database has an invalid schema: ");
                    return;
                }
            }
            v05.K(w76Var, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            v05.K(w76Var, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '" + ((String) kxVar.b) + "')");
            kxVar.v(w76Var);
            Iterator it = this.e.iterator();
            while (it.hasNext()) {
                ((oi0) it.next()).getClass();
                if (w76Var instanceof t37) {
                    ((t37) w76Var).x.getClass();
                }
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                j93.e(j86VarB0, th);
                throw th2;
            }
        }
    }

    public void k(w76 w76Var, int i, int i2) {
        kx kxVar = (kx) this.d;
        w76Var.getClass();
        h41 h41Var = (h41) this.c;
        List<ge4> listL = ak4.l(h41Var.d, i, i2);
        if (listL != null) {
            kxVar.y(w76Var);
            for (ge4 ge4Var : listL) {
                ge4Var.getClass();
                if (!(w76Var instanceof t37)) {
                    throw new qp4("Migration functionality with a provided SQLiteDriver requires overriding the migrate(SQLiteConnection) function.");
                }
                ge4Var.a(((t37) w76Var).x);
            }
            y8 y8VarZ = kxVar.z(w76Var);
            if (!y8VarZ.b) {
                jf4.q(y8VarZ.c, "Migration didn't properly handle: ");
                return;
            }
            kxVar.x(w76Var);
            v05.K(w76Var, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            v05.K(w76Var, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '" + ((String) kxVar.b) + "')");
            return;
        }
        if (ak4.s(h41Var, i, i2)) {
            throw new IllegalStateException(("A migration from " + i + " to " + i2 + " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* functions.").toString());
        }
        if (h41Var.s) {
            j86 j86VarB0 = w76Var.B0("SELECT name, type FROM sqlite_master WHERE type = 'table' OR type = 'view'");
            try {
                ms3 ms3VarB = hl0.B();
                while (j86VarB0.v0()) {
                    String strD0 = j86VarB0.d0(0);
                    if (!u17.h0(strD0, "sqlite_", false) && !strD0.equals("android_metadata")) {
                        ms3VarB.add(new Pair(strD0, Boolean.valueOf(t73.d(j86VarB0.d0(1), "view"))));
                    }
                }
                ms3 ms3VarI = hl0.i(ms3VarB);
                j93.e(j86VarB0, null);
                ListIterator listIterator = ms3VarI.listIterator(0);
                while (true) {
                    ks3 ks3Var = (ks3) listIterator;
                    if (!ks3Var.hasNext()) {
                        break;
                    }
                    Pair pair = (Pair) ks3Var.next();
                    String str = (String) pair.x;
                    if (((Boolean) pair.y).booleanValue()) {
                        v05.K(w76Var, "DROP VIEW IF EXISTS `" + str + '`');
                    } else {
                        v05.K(w76Var, "DROP TABLE IF EXISTS `" + str + '`');
                    }
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    j93.e(j86VarB0, th);
                    throw th2;
                }
            }
        } else {
            kxVar.g(w76Var);
        }
        Iterator it = this.e.iterator();
        while (it.hasNext()) {
            ((oi0) it.next()).getClass();
            if (w76Var instanceof t37) {
                ((t37) w76Var).x.getClass();
            }
        }
        kxVar.e(w76Var);
    }

    public void l(w76 w76Var) throws Throwable {
        Object z46Var;
        w76Var.getClass();
        kx kxVar = (kx) this.d;
        j86 j86VarB0 = w76Var.B0("SELECT 1 FROM sqlite_master WHERE type = 'table' AND name = 'room_master_table'");
        try {
            boolean z = j86VarB0.v0() && j86VarB0.getLong(0) != 0;
            j93.e(j86VarB0, null);
            if (z) {
                j86 j86VarB1 = w76Var.B0("SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1");
                try {
                    String strD0 = j86VarB1.v0() ? j86VarB1.d0(0) : null;
                    j93.e(j86VarB1, null);
                    if (!((String) kxVar.b).equals(strD0) && !((String) kxVar.c).equals(strD0)) {
                        throw new IllegalStateException(("Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number. Expected identity hash: " + ((String) kxVar.b) + ", found: " + strD0).toString());
                    }
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        j93.e(j86VarB1, th);
                        throw th2;
                    }
                }
            } else {
                v05.K(w76Var, "BEGIN EXCLUSIVE TRANSACTION");
                try {
                    y8 y8VarZ = kxVar.z(w76Var);
                    if (!y8VarZ.b) {
                        throw new IllegalStateException(("Pre-packaged database has an invalid schema: " + y8VarZ.c).toString());
                    }
                    kxVar.x(w76Var);
                    v05.K(w76Var, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                    v05.K(w76Var, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '" + ((String) kxVar.b) + "')");
                    z46Var = Unit.INSTANCE;
                    if (!(z46Var instanceof z46)) {
                        v05.K(w76Var, "END TRANSACTION");
                    }
                    Throwable thA = a56.a(z46Var);
                    if (thA != null) {
                        v05.K(w76Var, "ROLLBACK TRANSACTION");
                        throw thA;
                    }
                } catch (Throwable th3) {
                    z46Var = new z46(th3);
                }
            }
            kxVar.w(w76Var);
            for (oi0 oi0Var : this.e) {
                oi0Var.getClass();
                if (w76Var instanceof t37) {
                    oi0Var.a(((t37) w76Var).x);
                }
            }
            this.a = true;
        } catch (Throwable th4) {
            try {
                throw th4;
            } catch (Throwable th5) {
                j93.e(j86VarB0, th4);
                throw th5;
            }
        }
    }
}
