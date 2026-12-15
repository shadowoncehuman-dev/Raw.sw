package defpackage;

import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class i85 {
    public final int a;
    public final pj2 b;
    public final ReentrantLock c = new ReentrantLock();
    public int d;
    public boolean e;
    public final dq0[] f;
    public final xi6 g;
    public final zg0 h;

    public i85(int i, pj2 pj2Var) {
        this.a = i;
        this.b = pj2Var;
        this.f = new dq0[i];
        int i2 = yi6.a;
        this.g = new xi6(i);
        zg0 zg0Var = new zg0();
        if (i < 1) {
            p70.s("capacity must be >= 1");
            throw null;
        }
        if (i > 1073741824) {
            p70.s("capacity must be <= 2^30");
            throw null;
        }
        i = Integer.bitCount(i) != 1 ? Integer.highestOneBit(i - 1) << 1 : i;
        zg0Var.d = i - 1;
        zg0Var.c = new Object[i];
        this.h = zg0Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015 */
    public final Object a(tt0 tt0Var) {
        f85 f85Var;
        zg0 zg0Var = this.h;
        if (tt0Var instanceof f85) {
            f85Var = (f85) tt0Var;
            int i = f85Var.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                f85Var.z = i - Integer.MIN_VALUE;
            } else {
                f85Var = new f85(this, tt0Var);
            }
        } else {
            f85Var = new f85(this, tt0Var);
        }
        Object obj = f85Var.x;
        int i2 = f85Var.z;
        xi6 xi6Var = this.g;
        if (i2 == 0) {
            tn2.C(obj);
            f85Var.z = 1;
            Object objA = xi6Var.a(f85Var);
            ov0 ov0Var = ov0.x;
            if (objA == ov0Var) {
                return ov0Var;
            }
        } else {
            if (i2 != 1) {
                a66.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            tn2.C(obj);
        }
        try {
            ReentrantLock reentrantLock = this.c;
            reentrantLock.lock();
            try {
                if (this.e) {
                    v05.b0(21, "Connection pool is closed");
                    throw null;
                }
                if (zg0Var.a == zg0Var.b && this.d < this.a) {
                    dq0 dq0Var = new dq0((w76) this.b.invoke());
                    dq0[] dq0VarArr = this.f;
                    int i3 = this.d;
                    this.d = i3 + 1;
                    dq0VarArr[i3] = dq0Var;
                    zg0Var.b(dq0Var);
                }
                int i4 = zg0Var.a;
                if (i4 == zg0Var.b) {
                    throw new ArrayIndexOutOfBoundsException();
                }
                Object[] objArr = (Object[]) zg0Var.c;
                Object obj2 = objArr[i4];
                objArr[i4] = null;
                zg0Var.a = (i4 + 1) & zg0Var.d;
                dq0 dq0Var2 = (dq0) obj2;
                reentrantLock.unlock();
                return dq0Var2;
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        } catch (Throwable th2) {
            xi6Var.c();
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0054 */
    /* JADX WARN: Code duplicated, block: B:23:0x0056 */
    /* JADX WARN: Code duplicated, block: B:26:0x006b */
    /* JADX WARN: Code duplicated, block: B:33:0x007d */
    /* JADX WARN: Code duplicated, block: B:41:0x0093 */
    /* JADX WARN: Code duplicated, block: B:44:0x0099 */
    /* JADX WARN: Code duplicated, block: B:45:0x009b */
    /* JADX WARN: Code duplicated, block: B:47:0x009f */
    /* JADX WARN: Code duplicated, block: B:49:0x00a2 */
    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0076 -> B:32:0x0078). Please report as a decompilation issue!!! */
    /*  JADX ERROR: oOooOO00oo0 in pass: RegionMakerVisitor
        ooo0oOOo0o0Oo.oOooOO00oo0: Regions count limit reached at block B:33:0x007d
        	at Oo00oo0OoO0o00.O00oOoOoO0oo.o0o0oOO0O00O00o(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:52)
        	at Oo00oo0OoO0o00.O00oOoOoO0oo.o00O0Oo0o0O(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:9)
        */
    public final java.lang.Object b(long r9, tp0 r11, tt0 r12) {
        /*
            r8 = this;
            boolean r0 = r12 instanceof defpackage.g85
            if (r0 == 0) goto L13
            r0 = r12
            g85 r0 = (defpackage.g85) r0
            int r1 = r0.C
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.C = r1
            goto L18
        L13:
            g85 r0 = new g85
            r0.<init>(r8, r12)
        L18:
            java.lang.Object r12 = r0.A
            int r1 = r0.C
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L35
            if (r1 != r2) goto L2f
            long r9 = r0.x
            yx5 r11 = r0.z
            pj2 r1 = r0.y
            tn2.C(r12)     // Catch: java.lang.Throwable -> L2c
            goto L78
        L2c:
            r12 = move-exception
            goto L8a
        L2f:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            a66.m(r8)
            return r3
        L35:
            tn2.C(r12)
        L38:
            yx5 r12 = new yx5
            r12.<init>()
            xl r1 = new xl     // Catch: java.lang.Throwable -> L88
            r4 = 13
            r1.<init>(r12, r8, r3, r4)     // Catch: java.lang.Throwable -> L88
            r0.y = r11     // Catch: java.lang.Throwable -> L88
            r0.z = r12     // Catch: java.lang.Throwable -> L88
            r0.x = r9     // Catch: java.lang.Throwable -> L88
            r0.C = r2     // Catch: java.lang.Throwable -> L88
            int r4 = yn1.A     // Catch: java.lang.Throwable -> L88
            r4 = 0
            int r6 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r6 <= 0) goto L56
            r6 = r2
            goto L57
        L56:
            r6 = 0
        L57:
            if (r6 != r2) goto L6b
            bo1 r4 = bo1.y     // Catch: java.lang.Throwable -> L88
            r5 = 999999(0xf423f, double:4.94065E-318)
            long r4 = ak4.D(r5, r4)     // Catch: java.lang.Throwable -> L88
            long r4 = yn1.g(r9, r4)     // Catch: java.lang.Throwable -> L88
            long r4 = yn1.d(r4)     // Catch: java.lang.Throwable -> L88
            goto L6d
        L6b:
            if (r6 != 0) goto L7d
        L6d:
            java.lang.Object r1 = f66.F(r4, r1, r0)     // Catch: java.lang.Throwable -> L88
            ov0 r4 = ov0.x
            if (r1 != r4) goto L76
            return r4
        L76:
            r1 = r11
            r11 = r12
        L78:
            r12 = r11
            r11 = r1
            r1 = r0
            r0 = r3
            goto L8f
        L7d:
            dp4 r1 = new dp4     // Catch: java.lang.Throwable -> L88
            r1.<init>()     // Catch: java.lang.Throwable -> L88
            throw r1     // Catch: java.lang.Throwable -> L88
        L83:
            r7 = r1
            r1 = r11
            r11 = r12
            r12 = r7
            goto L8a
        L88:
            r1 = move-exception
            goto L83
        L8a:
            r7 = r12
            r12 = r11
            r11 = r1
            r1 = r0
            r0 = r7
        L8f:
            boolean r4 = r0 instanceof ob7     // Catch: java.lang.Throwable -> L97
            if (r4 == 0) goto L99
            r11.invoke()     // Catch: java.lang.Throwable -> L97
            goto La0
        L97:
            r9 = move-exception
            goto La3
        L99:
            if (r0 != 0) goto La2
            java.lang.Object r12 = r12.x     // Catch: java.lang.Throwable -> L97
            if (r12 == 0) goto La0
            return r12
        La0:
            r0 = r1
            goto L38
        La2:
            throw r0     // Catch: java.lang.Throwable -> L97
        La3:
            java.lang.Object r10 = r12.x
            dq0 r10 = (dq0) r10
            if (r10 == 0) goto Lac
            r8.e(r10)
        Lac:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i85.b(long, tp0, tt0):java.lang.Object");
    }

    public final void c() {
        ReentrantLock reentrantLock = this.c;
        reentrantLock.lock();
        try {
            this.e = true;
            for (dq0 dq0Var : this.f) {
                if (dq0Var != null) {
                    dq0Var.close();
                }
            }
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final void d(StringBuilder sb) {
        zg0 zg0Var = this.h;
        ReentrantLock reentrantLock = this.c;
        reentrantLock.lock();
        try {
            ms3 ms3VarB = hl0.B();
            int i = (zg0Var.b - zg0Var.a) & zg0Var.d;
            for (int i2 = 0; i2 < i; i2++) {
                if (i2 >= 0) {
                    int i3 = zg0Var.b;
                    int i4 = zg0Var.a;
                    int i5 = zg0Var.d;
                    if (i2 < ((i3 - i4) & i5)) {
                        Object obj = ((Object[]) zg0Var.c)[(i4 + i2) & i5];
                        obj.getClass();
                        ms3VarB.add(obj);
                    }
                }
                throw new ArrayIndexOutOfBoundsException();
            }
            ms3 ms3VarI = hl0.i(ms3VarB);
            sb.append('\t' + toString() + " (");
            sb.append("capacity=" + this.a + ", ");
            StringBuilder sb2 = new StringBuilder();
            sb2.append("permits=");
            xi6 xi6Var = this.g;
            xi6Var.getClass();
            sb2.append(Math.max(wi6.D.get(xi6Var), 0));
            sb2.append(", ");
            sb.append(sb2.toString());
            sb.append("queue=(size=" + ms3VarI.a() + ")[" + gl0.H0(ms3VarI, null, null, null, null, 63) + ']');
            sb.append(")");
            sb.append('\n');
            dq0[] dq0VarArr = this.f;
            int length = dq0VarArr.length;
            int i6 = 0;
            for (int i7 = 0; i7 < length; i7++) {
                dq0 dq0Var = dq0VarArr[i7];
                i6++;
                StringBuilder sb3 = new StringBuilder();
                sb3.append("\t\t[");
                sb3.append(i6);
                sb3.append("] - ");
                sb3.append(dq0Var != null ? dq0Var.x.toString() : null);
                sb.append(sb3.toString());
                sb.append('\n');
                if (dq0Var != null) {
                    dq0Var.p(sb);
                }
            }
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final void e(dq0 dq0Var) {
        dq0Var.getClass();
        ReentrantLock reentrantLock = this.c;
        reentrantLock.lock();
        try {
            this.h.b(dq0Var);
            reentrantLock.unlock();
            this.g.c();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
