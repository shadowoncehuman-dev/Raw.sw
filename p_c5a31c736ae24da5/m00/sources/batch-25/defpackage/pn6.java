package defpackage;

import java.util.Arrays;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class pn6 extends j4 implements mn6, ub2, sb2, hl2 {
    public final int A;
    public final c60 B;
    public Object[] C;
    public long D;
    public long E;
    public int F;
    public int G;

    public pn6(int i, c60 c60Var) {
        this.A = i;
        this.B = c60Var;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x007f */
    /* JADX WARN: Code duplicated, block: B:39:0x0092 */
    /* JADX WARN: Code duplicated, block: B:57:0x0090 */
    /* JADX WARN: Code duplicated, block: B:61:? */
    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v4, types: [ub2] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r4v1, types: [j4] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v4, types: [pn6] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r9v0, types: [ub2] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v2, types: [k4] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [qn6] */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8, types: [qn6] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x00ac -> B:16:0x0032). Please report as a decompilation issue!!! */
    /*  JADX ERROR: oOooOO00oo0 in pass: RegionMakerVisitor
        ooo0oOOo0o0Oo.oOooOO00oo0: Regions count limit reached at block B:35:0x007f
        	at Oo00oo0OoO0o00.O00oOoOoO0oo.o0o0oOO0O00O00o(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:52)
        	at Oo00oo0OoO0o00.O00oOoOoO0oo.o00O0Oo0o0O(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:9)
        */
    public static void j(defpackage.pn6 r8, ub2 r9, rt0 r10) {
        /*
            boolean r0 = r10 instanceof defpackage.on6
            if (r0 == 0) goto L13
            r0 = r10
            on6 r0 = (defpackage.on6) r0
            int r1 = r0.D
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.D = r1
            goto L18
        L13:
            on6 r0 = new on6
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.B
            int r1 = r0.D
            r2 = 3
            r3 = 2
            if (r1 == 0) goto L5a
            r8 = 1
            if (r1 == r8) goto L4b
            if (r1 == r3) goto L3f
            if (r1 != r2) goto L39
            wb3 r8 = r0.A
            qn6 r9 = r0.z
            ub2 r1 = r0.y
            pn6 r4 = r0.x
            tn2.C(r10)     // Catch: java.lang.Throwable -> L36
        L32:
            r10 = r1
            r1 = r8
            r8 = r4
            goto L72
        L36:
            r8 = move-exception
            goto Lb2
        L39:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            a66.m(r8)
            return
        L3f:
            wb3 r8 = r0.A
            qn6 r9 = r0.z
            ub2 r1 = r0.y
            pn6 r4 = r0.x
            tn2.C(r10)     // Catch: java.lang.Throwable -> L36
            goto L75
        L4b:
            qn6 r9 = r0.z
            ub2 r8 = r0.y
            pn6 r1 = r0.x
            tn2.C(r10)     // Catch: java.lang.Throwable -> L57
            r10 = r8
            r8 = r1
            goto L66
        L57:
            r8 = move-exception
            r4 = r1
            goto Lb2
        L5a:
            tn2.C(r10)
            k4 r10 = r8.c()
            qn6 r10 = (defpackage.qn6) r10
            r7 = r10
            r10 = r9
            r9 = r7
        L66:
            fv0 r1 = r0.getContext()     // Catch: java.lang.Throwable -> Laf
            so4 r4 = so4.G     // Catch: java.lang.Throwable -> Laf
            dv0 r1 = r1.get(r4)     // Catch: java.lang.Throwable -> Laf
            wb3 r1 = (wb3) r1     // Catch: java.lang.Throwable -> Laf
        L72:
            r4 = r8
            r8 = r1
            r1 = r10
        L75:
            java.lang.Object r10 = r4.q(r9)     // Catch: java.lang.Throwable -> L36
            ic3 r5 = pb6.j     // Catch: java.lang.Throwable -> L36
            ov0 r6 = defpackage.ov0.x
            if (r10 != r5) goto L90
            r0.x = r4     // Catch: java.lang.Throwable -> L36
            r0.y = r1     // Catch: java.lang.Throwable -> L36
            r0.z = r9     // Catch: java.lang.Throwable -> L36
            r0.A = r8     // Catch: java.lang.Throwable -> L36
            r0.D = r3     // Catch: java.lang.Throwable -> L36
            java.lang.Object r10 = r4.h(r9, r0)     // Catch: java.lang.Throwable -> L36
            if (r10 != r6) goto L75
            goto Lae
        L90:
            if (r8 == 0) goto L9e
            boolean r5 = r8.e()     // Catch: java.lang.Throwable -> L36
            if (r5 == 0) goto L99
            goto L9e
        L99:
            java.util.concurrent.CancellationException r8 = r8.B()     // Catch: java.lang.Throwable -> L36
            throw r8     // Catch: java.lang.Throwable -> L36
        L9e:
            r0.x = r4     // Catch: java.lang.Throwable -> L36
            r0.y = r1     // Catch: java.lang.Throwable -> L36
            r0.z = r9     // Catch: java.lang.Throwable -> L36
            r0.A = r8     // Catch: java.lang.Throwable -> L36
            r0.D = r2     // Catch: java.lang.Throwable -> L36
            java.lang.Object r10 = r1.d(r10, r0)     // Catch: java.lang.Throwable -> L36
            if (r10 != r6) goto L32
        Lae:
            return
        Laf:
            r10 = move-exception
            r4 = r8
            r8 = r10
        Lb2:
            r4.g(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pn6.j(pn6, ub2, rt0):void");
    }

    public final sb2 a(fv0 fv0Var, int i, c60 c60Var) {
        return pb6.o(this, fv0Var, i, c60Var);
    }

    public final Object b(ub2 ub2Var, rt0 rt0Var) {
        j(this, ub2Var, rt0Var);
        return ov0.x;
    }

    public final Object d(Object obj, rt0 rt0Var) throws Throwable {
        Throwable th;
        boolean z;
        Throwable th2;
        pn6 pn6Var;
        Throwable th3;
        rt0[] rt0VarArrL;
        nn6 nn6Var;
        rt0[] rt0VarArrL2 = l70.a;
        synchronized (this) {
            try {
                if (o(obj)) {
                    try {
                        rt0VarArrL2 = l(rt0VarArrL2);
                        z = true;
                    } catch (Throwable th4) {
                        th = th4;
                        throw th;
                    }
                } else {
                    z = false;
                }
                for (rt0 rt0Var2 : rt0VarArrL2) {
                    if (rt0Var2 != null) {
                        rt0Var2.resumeWith(Unit.INSTANCE);
                    }
                }
                if (z) {
                    return Unit.INSTANCE;
                }
                xc0 xc0Var = new xc0(1, ej2.u(rt0Var));
                xc0Var.u();
                rt0[] rt0VarArrL3 = l70.a;
                synchronized (this) {
                    try {
                        if (o(obj)) {
                            try {
                                xc0Var.resumeWith(Unit.INSTANCE);
                                rt0VarArrL = l(rt0VarArrL3);
                                nn6Var = null;
                                pn6Var = this;
                            } catch (Throwable th5) {
                                th3 = th5;
                                pn6Var = this;
                                throw th3;
                            }
                        } else {
                            try {
                                pn6Var = this;
                                try {
                                    nn6 nn6Var2 = new nn6(pn6Var, m() + ((long) (this.F + this.G)), obj, xc0Var);
                                    pn6Var.k(nn6Var2);
                                    pn6Var.G++;
                                    if (pn6Var.A == 0) {
                                        rt0VarArrL3 = pn6Var.l(rt0VarArrL3);
                                    }
                                    rt0VarArrL = rt0VarArrL3;
                                    nn6Var = nn6Var2;
                                } catch (Throwable th6) {
                                    th2 = th6;
                                    th3 = th2;
                                    throw th3;
                                }
                            } catch (Throwable th7) {
                                pn6Var = this;
                                th3 = th7;
                                throw th3;
                            }
                        }
                        if (nn6Var != null) {
                            xc0Var.x(new pc0(2, nn6Var));
                        }
                        for (rt0 rt0Var3 : rt0VarArrL) {
                            if (rt0Var3 != null) {
                                rt0Var3.resumeWith(Unit.INSTANCE);
                            }
                        }
                        Object objS = xc0Var.s();
                        ov0 ov0Var = ov0.x;
                        if (objS != ov0Var) {
                            objS = Unit.INSTANCE;
                        }
                        return objS == ov0Var ? objS : Unit.INSTANCE;
                    } catch (Throwable th8) {
                        th2 = th8;
                        pn6Var = this;
                    }
                }
            } catch (Throwable th9) {
                th = th9;
            }
        }
    }

    @Override // defpackage.j4
    public final k4 e() {
        qn6 qn6Var = new qn6();
        qn6Var.a = -1L;
        return qn6Var;
    }

    @Override // defpackage.j4
    public final k4[] f() {
        return new qn6[2];
    }

    public final Object h(qn6 qn6Var, on6 on6Var) {
        xc0 xc0Var = new xc0(1, ej2.u(on6Var));
        xc0Var.u();
        synchronized (this) {
            try {
                if (p(qn6Var) < 0) {
                    qn6Var.b = xc0Var;
                } else {
                    xc0Var.resumeWith(Unit.INSTANCE);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Object objS = xc0Var.s();
        return objS == ov0.x ? objS : Unit.INSTANCE;
    }

    public final void i() {
        if (this.A != 0 || this.G > 1) {
            Object[] objArr = this.C;
            objArr.getClass();
            while (this.G > 0) {
                long jM = m();
                int i = this.F;
                int i2 = this.G;
                if (objArr[((int) ((jM + ((long) (i + i2))) - 1)) & (objArr.length - 1)] != pb6.j) {
                    return;
                }
                this.G = i2 - 1;
                pb6.f(objArr, m() + ((long) (this.F + this.G)), null);
            }
        }
    }

    public final void k(Object obj) {
        int i = this.F + this.G;
        Object[] objArrN = this.C;
        if (objArrN == null) {
            objArrN = n(null, 0, 2);
        } else if (i >= objArrN.length) {
            objArrN = n(objArrN, i, objArrN.length * 2);
        }
        pb6.f(objArrN, m() + ((long) i), obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [rt0[]] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r6v3 */
    public final rt0[] l(rt0[] rt0VarArr) {
        k4[] k4VarArr;
        qn6 qn6Var;
        xc0 xc0Var;
        int length = rt0VarArr.length;
        if (this.y != 0 && (k4VarArr = this.x) != null) {
            int length2 = k4VarArr.length;
            int i = 0;
            rt0VarArr = rt0VarArr;
            while (i < length2) {
                k4 k4Var = k4VarArr[i];
                if (k4Var != null && (xc0Var = (qn6Var = (qn6) k4Var).b) != null && p(qn6Var) >= 0) {
                    int length3 = rt0VarArr.length;
                    rt0VarArr = rt0VarArr;
                    if (length >= length3) {
                        rt0VarArr = Arrays.copyOf((Object[]) rt0VarArr, Math.max(2, rt0VarArr.length * 2));
                    }
                    ((rt0[]) rt0VarArr)[length] = xc0Var;
                    qn6Var.b = null;
                    length++;
                }
                i++;
                rt0VarArr = rt0VarArr;
            }
        }
        return (rt0[]) rt0VarArr;
    }

    public final long m() {
        return Math.min(this.E, this.D);
    }

    public final Object[] n(Object[] objArr, int i, int i2) {
        if (i2 <= 0) {
            a66.m("Buffer size overflow");
            return null;
        }
        Object[] objArr2 = new Object[i2];
        this.C = objArr2;
        if (objArr != null) {
            long jM = m();
            for (int i3 = 0; i3 < i; i3++) {
                long j = ((long) i3) + jM;
                pb6.f(objArr2, j, objArr[((int) j) & (objArr.length - 1)]);
            }
        }
        return objArr2;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0029 */
    /* JADX WARN: Code duplicated, block: B:19:0x0035 */
    /* JADX WARN: Code duplicated, block: B:21:0x0053 */
    /* JADX WARN: Code duplicated, block: B:24:0x005b */
    /* JADX WARN: Code duplicated, block: B:30:0x0066 */
    /* JADX WARN: Code duplicated, block: B:32:0x006a */
    /* JADX WARN: Code duplicated, block: B:41:0x008d */
    /* JADX WARN: Code duplicated, block: B:45:0x007a */
    public final boolean o(Object obj) {
        int i;
        long jM;
        long j;
        long jM2;
        k4[] k4VarArr;
        long j2;
        if (this.y != 0) {
            int i2 = this.F;
            int i3 = this.A;
            if (i2 >= i3 && this.E <= this.D) {
                int iOrdinal = this.B.ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal == 1) {
                        k(obj);
                        i = this.F + 1;
                        this.F = i;
                        if (i > i3) {
                            Object[] objArr = this.C;
                            objArr.getClass();
                            pb6.f(objArr, m(), null);
                            this.F--;
                            jM2 = m() + 1;
                            if (this.D < jM2) {
                                this.D = jM2;
                            }
                            if (this.E < jM2) {
                                if (this.y != 0) {
                                    for (k4 k4Var : k4VarArr) {
                                        if (k4Var != null) {
                                            qn6 qn6Var = (qn6) k4Var;
                                            j2 = qn6Var.a;
                                            if (j2 < 0) {
                                            }
                                        }
                                    }
                                }
                                this.E = jM2;
                            }
                        }
                        jM = m() + ((long) this.F);
                        j = this.D;
                        if (((int) (jM - j)) > 0) {
                            r(j + 1, this.E, m() + ((long) this.F), m() + ((long) this.F) + ((long) this.G));
                        }
                    } else if (iOrdinal != 2) {
                        c82.b();
                    }
                }
                return false;
            }
            k(obj);
            i = this.F + 1;
            this.F = i;
            if (i > i3) {
                Object[] objArr2 = this.C;
                objArr2.getClass();
                pb6.f(objArr2, m(), null);
                this.F--;
                jM2 = m() + 1;
                if (this.D < jM2) {
                    this.D = jM2;
                }
                if (this.E < jM2) {
                    if (this.y != 0 && (k4VarArr = this.x) != null) {
                        while (i < r3) {
                            if (k4Var != null) {
                                qn6 qn6Var2 = (qn6) k4Var;
                                j2 = qn6Var2.a;
                                if (j2 < 0 && j2 < jM2) {
                                    qn6Var2.a = jM2;
                                }
                            }
                        }
                    }
                    this.E = jM2;
                }
            }
            jM = m() + ((long) this.F);
            j = this.D;
            if (((int) (jM - j)) > 0) {
                r(j + 1, this.E, m() + ((long) this.F), m() + ((long) this.F) + ((long) this.G));
            }
        }
        return true;
    }

    public final long p(qn6 qn6Var) {
        long j = qn6Var.a;
        if (j >= m() + ((long) this.F) && (this.A > 0 || j > m() || this.G == 0)) {
            return -1L;
        }
        return j;
    }

    public final Object q(qn6 qn6Var) {
        Object obj;
        rt0[] rt0VarArrS = l70.a;
        synchronized (this) {
            try {
                long jP = p(qn6Var);
                if (jP < 0) {
                    obj = pb6.j;
                } else {
                    long j = qn6Var.a;
                    Object[] objArr = this.C;
                    objArr.getClass();
                    Object obj2 = objArr[((int) jP) & (objArr.length - 1)];
                    if (obj2 instanceof nn6) {
                        obj2 = ((nn6) obj2).z;
                    }
                    qn6Var.a = jP + 1;
                    Object obj3 = obj2;
                    rt0VarArrS = s(j);
                    obj = obj3;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        for (rt0 rt0Var : rt0VarArrS) {
            if (rt0Var != null) {
                rt0Var.resumeWith(Unit.INSTANCE);
            }
        }
        return obj;
    }

    public final void r(long j, long j2, long j3, long j4) {
        long jMin = Math.min(j2, j);
        for (long jM = m(); jM < jMin; jM++) {
            Object[] objArr = this.C;
            objArr.getClass();
            pb6.f(objArr, jM, null);
        }
        this.D = j;
        this.E = j2;
        this.F = (int) (j3 - jMin);
        this.G = (int) (j4 - j3);
    }

    public final rt0[] s(long j) {
        long j2;
        rt0[] rt0VarArr;
        rt0[] rt0VarArr2;
        k4[] k4VarArr;
        ic3 ic3Var = pb6.j;
        rt0[] rt0VarArr3 = l70.a;
        if (j <= this.E) {
            long jM = m();
            long j3 = ((long) this.F) + jM;
            int i = this.A;
            if (i == 0 && this.G > 0) {
                j3++;
            }
            if (this.y != 0 && (k4VarArr = this.x) != null) {
                for (k4 k4Var : k4VarArr) {
                    if (k4Var != null) {
                        long j4 = ((qn6) k4Var).a;
                        if (j4 >= 0 && j4 < j3) {
                            j3 = j4;
                        }
                    }
                }
            }
            if (j3 > this.E) {
                long jM2 = m() + ((long) this.F);
                int i2 = this.y;
                int iMin = this.G;
                if (i2 > 0) {
                    iMin = Math.min(iMin, i - ((int) (jM2 - j3)));
                }
                long j5 = ((long) this.G) + jM2;
                if (iMin > 0) {
                    rt0[] rt0VarArr4 = new rt0[iMin];
                    Object[] objArr = this.C;
                    objArr.getClass();
                    long j6 = jM2;
                    int i3 = 0;
                    while (true) {
                        if (jM2 >= j5) {
                            rt0VarArr2 = rt0VarArr4;
                            j2 = jM;
                            jM2 = j6;
                            break;
                        }
                        rt0VarArr2 = rt0VarArr4;
                        Object obj = objArr[(objArr.length - 1) & ((int) jM2)];
                        if (obj != ic3Var) {
                            obj.getClass();
                            nn6 nn6Var = (nn6) obj;
                            int i4 = i3 + 1;
                            j2 = jM;
                            rt0VarArr2[i3] = nn6Var.A;
                            pb6.f(objArr, jM2, ic3Var);
                            long j7 = j6;
                            pb6.f(objArr, j7, nn6Var.z);
                            long j8 = j7 + 1;
                            if (i4 >= iMin) {
                                jM2 = j8;
                                break;
                            }
                            j6 = j8;
                            i3 = i4;
                        } else {
                            j2 = jM;
                        }
                        jM2++;
                        rt0VarArr4 = rt0VarArr2;
                        jM = j2;
                    }
                    rt0VarArr = rt0VarArr2;
                } else {
                    j2 = jM;
                    rt0VarArr = rt0VarArr3;
                }
                int i5 = (int) (jM2 - j2);
                long j9 = this.y == 0 ? jM2 : j3;
                long jMax = Math.max(this.D, jM2 - ((long) Math.min(0, i5)));
                if (i == 0 && jMax < j5) {
                    Object[] objArr2 = this.C;
                    objArr2.getClass();
                    if (t73.d(objArr2[((int) jMax) & (objArr2.length - 1)], ic3Var)) {
                        jM2++;
                        jMax++;
                    }
                }
                r(jMax, j9, jM2, j5);
                i();
                return rt0VarArr.length == 0 ? rt0VarArr : l(rt0VarArr);
            }
        }
        return rt0VarArr3;
    }
}
