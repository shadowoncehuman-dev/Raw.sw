package defpackage;

import com.facebook.imageutils.JfifUtil;
import com.facebook.imageutils.TiffUtil;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class c41 implements g31 {
    public int C;
    public ny6 D;
    public final fk6 F;
    public final z47 G;
    public final z47 H;
    public final r57 I;
    public final i52 x;
    public final rr5 y;
    public final nv0 z;
    public final q31 A = new q31(1, new xl(5, null, this));
    public final ni4 B = new ni4();
    public final k66 E = new k66(10);

    public c41(i52 i52Var, List list, rr5 rr5Var, nv0 nv0Var) {
        this.x = i52Var;
        this.y = rr5Var;
        this.z = nv0Var;
        fk6 fk6Var = new fk6();
        fk6Var.A = this;
        fk6Var.x = new ni4();
        fk6Var.y = ua1.a();
        fk6Var.z = gl0.b1(list);
        this.F = fk6Var;
        this.G = new z47(new l31(this, 1));
        this.H = new z47(new l31(this, 0));
        this.I = new r57(nv0Var, new z31(0, this), new ii(16, null, this));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    public static final Object a(c41 c41Var, tt0 tt0Var) {
        r31 r31Var;
        ni4 ni4Var;
        if (tt0Var instanceof r31) {
            r31Var = (r31) tt0Var;
            int i = r31Var.B;
            if ((i & Integer.MIN_VALUE) != 0) {
                r31Var.B = i - Integer.MIN_VALUE;
            } else {
                r31Var = new r31(c41Var, tt0Var);
            }
        } else {
            r31Var = new r31(c41Var, tt0Var);
        }
        Object obj = r31Var.z;
        int i2 = r31Var.B;
        if (i2 == 0) {
            tn2.C(obj);
            ni4Var = c41Var.B;
            r31Var.x = c41Var;
            r31Var.y = ni4Var;
            r31Var.B = 1;
            Object objE = ni4Var.e(r31Var);
            ov0 ov0Var = ov0.x;
            if (objE == ov0Var) {
                return ov0Var;
            }
        } else {
            if (i2 != 1) {
                a66.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ni4 ni4Var2 = r31Var.y;
            c41 c41Var2 = r31Var.x;
            tn2.C(obj);
            ni4Var = ni4Var2;
            c41Var = c41Var2;
        }
        try {
            int i3 = c41Var.C - 1;
            c41Var.C = i3;
            if (i3 == 0) {
                ny6 ny6Var = c41Var.D;
                if (ny6Var != null) {
                    ny6Var.i(null);
                }
                c41Var.D = null;
            }
            return Unit.INSTANCE;
        } finally {
            ni4Var.i(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:63:0x00e5 */
    /* JADX WARN: Code duplicated, block: B:64:0x00e9 */
    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00c0, code lost:
    
        if (r12 == r8) goto L51;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v19 */
    /* JADX WARN: Type inference failed for: r10v2, types: [hc3, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v20 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object b(defpackage.c41 r10, nc4 r11, tt0 r12) {
        /*
            Method dump skipped, instruction units count: 248
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c41.b(c41, nc4, tt0):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    public static final Object c(c41 c41Var, tt0 tt0Var) {
        t31 t31Var;
        ni4 ni4Var;
        if (tt0Var instanceof t31) {
            t31Var = (t31) tt0Var;
            int i = t31Var.B;
            if ((i & Integer.MIN_VALUE) != 0) {
                t31Var.B = i - Integer.MIN_VALUE;
            } else {
                t31Var = new t31(c41Var, tt0Var);
            }
        } else {
            t31Var = new t31(c41Var, tt0Var);
        }
        Object obj = t31Var.z;
        int i2 = t31Var.B;
        if (i2 == 0) {
            tn2.C(obj);
            ni4Var = c41Var.B;
            t31Var.x = c41Var;
            t31Var.y = ni4Var;
            t31Var.B = 1;
            Object objE = ni4Var.e(t31Var);
            ov0 ov0Var = ov0.x;
            if (objE == ov0Var) {
                return ov0Var;
            }
        } else {
            if (i2 != 1) {
                a66.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ni4 ni4Var2 = t31Var.y;
            c41 c41Var2 = t31Var.x;
            tn2.C(obj);
            ni4Var = ni4Var2;
            c41Var = c41Var2;
        }
        try {
            int i3 = c41Var.C + 1;
            c41Var.C = i3;
            if (i3 == 1) {
                c41Var.D = qj8.q(c41Var.z, null, null, new m31(c41Var, null, 1), 3);
            }
            return Unit.INSTANCE;
        } finally {
            ni4Var.i(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00c2 */
    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    public static final Object d(c41 c41Var, boolean z, rt0 rt0Var) {
        v31 v31Var;
        c41 c41Var2;
        mz6 mz6Var;
        c41 c41Var3;
        Pair pair;
        mz6 mz6Var2;
        if (rt0Var instanceof v31) {
            v31Var = (v31) rt0Var;
            int i = v31Var.C;
            if ((i & Integer.MIN_VALUE) != 0) {
                v31Var.C = i - Integer.MIN_VALUE;
            } else {
                v31Var = new v31(c41Var, rt0Var);
            }
        } else {
            v31Var = new v31(c41Var, rt0Var);
        }
        Object objC = v31Var.A;
        int i2 = v31Var.C;
        ov0 ov0Var = ov0.x;
        if (i2 == 0) {
            tn2.C(objC);
            mz6 mz6VarQ = c41Var.E.q();
            if (mz6VarQ instanceof zk7) {
                a66.m("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                return null;
            }
            mq6 mq6VarF = c41Var.f();
            v31Var.x = c41Var;
            v31Var.y = mz6VarQ;
            v31Var.z = z;
            v31Var.C = 1;
            Integer numA = mq6VarF.a();
            if (numA != ov0Var) {
                c41Var2 = c41Var;
                mz6Var = mz6VarQ;
                objC = numA;
            }
            return ov0Var;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                c41Var3 = v31Var.x;
                tn2.C(objC);
                pair = (Pair) objC;
                mz6Var2 = (mz6) pair.x;
                if (((Boolean) pair.y).booleanValue()) {
                    c41Var3.E.v(mz6Var2);
                }
                return mz6Var2;
            }
            if (i2 != 3) {
                a66.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            c41Var3 = v31Var.x;
            tn2.C(objC);
            pair = (Pair) objC;
            mz6Var2 = (mz6) pair.x;
            if (((Boolean) pair.y).booleanValue()) {
                c41Var3.E.v(mz6Var2);
            }
            return mz6Var2;
        }
        z = v31Var.z;
        mz6Var = v31Var.y;
        c41Var2 = v31Var.x;
        tn2.C(objC);
        int iIntValue = ((Number) objC).intValue();
        boolean z2 = mz6Var instanceof b21;
        int i3 = z2 ? mz6Var.a : -1;
        if (z2 && iIntValue == i3) {
            return mz6Var;
        }
        if (z) {
            mq6 mq6VarF2 = c41Var2.f();
            w31 w31Var = new w31(c41Var2, null);
            v31Var.x = c41Var2;
            v31Var.y = null;
            v31Var.C = 2;
            objC = mq6VarF2.b(w31Var, v31Var);
            if (objC != ov0Var) {
                c41Var3 = c41Var2;
                pair = (Pair) objC;
                mz6Var2 = (mz6) pair.x;
                if (((Boolean) pair.y).booleanValue()) {
                    c41Var3.E.v(mz6Var2);
                }
                return mz6Var2;
            }
        } else {
            mq6 mq6VarF3 = c41Var2.f();
            x31 x31Var = new x31(c41Var2, i3, null, 0);
            v31Var.x = c41Var2;
            v31Var.y = null;
            v31Var.C = 3;
            objC = mq6VarF3.c(x31Var, v31Var);
            if (objC != ov0Var) {
                c41Var3 = c41Var2;
                pair = (Pair) objC;
                mz6Var2 = (mz6) pair.x;
                if (((Boolean) pair.y).booleanValue()) {
                    c41Var3.E.v(mz6Var2);
                }
                return mz6Var2;
            }
        }
        return ov0Var;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00a4 */
    /* JADX WARN: Code duplicated, block: B:42:0x00a9 */
    /* JADX WARN: Code duplicated, block: B:46:0x00c1 */
    /* JADX WARN: Code duplicated, block: B:54:0x0101 */
    /* JADX WARN: Code duplicated, block: B:60:0x0125 */
    /* JADX WARN: Code duplicated, block: B:64:0x0145 */
    /* JADX WARN: Code duplicated, block: B:65:0x014d */
    /* JADX WARN: Code duplicated, block: B:68:0x015d */
    /* JADX WARN: Code duplicated, block: B:71:0x0165 */
    /* JADX WARN: Code duplicated, block: B:8:0x0014 */
    public static final Object e(c41 c41Var, boolean z, tt0 tt0Var) throws sv0 {
        y31 y31Var;
        sv0 e;
        yx5 yx5Var;
        Object objInvoke;
        c41 c41Var2;
        boolean z2;
        yx5 yx5Var2;
        yx5 yx5Var3;
        sv0 sv0Var;
        wx5 wx5Var;
        Throwable th;
        sv0 sv0Var2;
        fy0 fy0Var;
        Object objB;
        yx5 yx5Var4;
        wx5 wx5Var2;
        int iHashCode;
        Integer numA;
        c41 c41Var3;
        int i;
        Object obj;
        if (tt0Var instanceof y31) {
            y31Var = (y31) tt0Var;
            int i2 = y31Var.F;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                y31Var.F = i2 - Integer.MIN_VALUE;
            } else {
                y31Var = new y31(c41Var, tt0Var);
            }
        } else {
            y31Var = new y31(c41Var, tt0Var);
        }
        y31 y31Var2 = y31Var;
        Object objA = y31Var2.D;
        int i3 = y31Var2.F;
        Object b21Var = ov0.x;
        try {
            try {
                switch (i3) {
                    case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                        tn2.C(objA);
                        if (z) {
                            y31Var2.x = c41Var;
                            y31Var2.B = z;
                            y31Var2.F = 1;
                            objA = c41Var.h(y31Var2);
                            if (objA != b21Var) {
                                if (objA != null) {
                                    iHashCode = objA.hashCode();
                                } else {
                                    iHashCode = 0;
                                }
                                mq6 mq6VarF = c41Var.f();
                                y31Var2.x = c41Var;
                                y31Var2.y = objA;
                                y31Var2.B = z;
                                y31Var2.C = iHashCode;
                                y31Var2.F = 2;
                                numA = mq6VarF.a();
                                if (numA != b21Var) {
                                    c41Var3 = c41Var;
                                    i = iHashCode;
                                    obj = objA;
                                    objA = numA;
                                    return new b21(i, ((Number) objA).intValue(), obj);
                                }
                            }
                        } else {
                            mq6 mq6VarF2 = c41Var.f();
                            y31Var2.x = c41Var;
                            y31Var2.B = z;
                            y31Var2.F = 3;
                            objA = mq6VarF2.a();
                            if (objA != b21Var) {
                                int iIntValue = ((Number) objA).intValue();
                                mq6 mq6VarF3 = c41Var.f();
                                x31 x31Var = new x31(c41Var, iIntValue, null, 1);
                                y31Var2.x = c41Var;
                                y31Var2.B = z;
                                y31Var2.F = 4;
                                objA = mq6VarF3.c(x31Var, y31Var2);
                                if (objA == b21Var) {
                                }
                                return (b21) objA;
                            }
                        }
                        return b21Var;
                    case 1:
                        z = y31Var2.B;
                        c41Var = (c41) y31Var2.x;
                        tn2.C(objA);
                        if (objA != null) {
                            iHashCode = objA.hashCode();
                        } else {
                            iHashCode = 0;
                        }
                        mq6 mq6VarF4 = c41Var.f();
                        y31Var2.x = c41Var;
                        y31Var2.y = objA;
                        y31Var2.B = z;
                        y31Var2.C = iHashCode;
                        y31Var2.F = 2;
                        numA = mq6VarF4.a();
                        if (numA != b21Var) {
                            c41Var3 = c41Var;
                            i = iHashCode;
                            obj = objA;
                            objA = numA;
                            return new b21(i, ((Number) objA).intValue(), obj);
                        }
                        return b21Var;
                    case 2:
                        i = y31Var2.C;
                        z = y31Var2.B;
                        obj = y31Var2.y;
                        c41Var3 = (c41) y31Var2.x;
                        tn2.C(objA);
                        return new b21(i, ((Number) objA).intValue(), obj);
                    case TiffUtil.TIFF_TYPE_SHORT /* 3 */:
                        z = y31Var2.B;
                        c41Var = (c41) y31Var2.x;
                        tn2.C(objA);
                        int iIntValue2 = ((Number) objA).intValue();
                        mq6 mq6VarF5 = c41Var.f();
                        x31 x31Var2 = new x31(c41Var, iIntValue2, null, 1);
                        y31Var2.x = c41Var;
                        y31Var2.B = z;
                        y31Var2.F = 4;
                        objA = mq6VarF5.c(x31Var2, y31Var2);
                        if (objA == b21Var) {
                            return b21Var;
                        }
                        return (b21) objA;
                    case 4:
                        boolean z3 = y31Var2.B;
                        tn2.C(objA);
                        return (b21) objA;
                    case 5:
                        z2 = y31Var2.B;
                        yx5Var2 = y31Var2.A;
                        yx5 yx5Var5 = (yx5) y31Var2.z;
                        sv0 sv0Var3 = (sv0) y31Var2.y;
                        c41 c41Var4 = (c41) y31Var2.x;
                        tn2.C(objA);
                        c41Var2 = c41Var4;
                        yx5Var3 = yx5Var5;
                        sv0Var = sv0Var3;
                        yx5Var2.x = objA;
                        wx5Var = new wx5();
                        try {
                            fy0Var = new fy0(yx5Var3, c41Var2, wx5Var, null, 1);
                            y31Var2.x = sv0Var;
                            y31Var2.y = yx5Var3;
                            y31Var2.z = wx5Var;
                            y31Var2.A = null;
                            y31Var2.F = 6;
                            if (z2) {
                                c41Var2.getClass();
                                objB = fy0Var.invoke(y31Var2);
                            } else {
                                objB = c41Var2.f().b(new m21(1, null, fy0Var), y31Var2);
                            }
                            if (objB != b21Var) {
                                yx5Var4 = yx5Var3;
                                wx5Var2 = wx5Var;
                                Object obj2 = yx5Var4.x;
                                b21Var = new b21(obj2 != null ? obj2.hashCode() : 0, wx5Var2.x, obj2);
                            }
                            return b21Var;
                        } catch (Throwable th2) {
                            th = th2;
                            sv0Var2 = sv0Var;
                            hl0.d(sv0Var2, th);
                            throw sv0Var2;
                        }
                    case 6:
                        wx5Var2 = (wx5) y31Var2.z;
                        yx5Var4 = (yx5) y31Var2.y;
                        sv0Var2 = (sv0) y31Var2.x;
                        try {
                            tn2.C(objA);
                            Object obj3 = yx5Var4.x;
                            b21Var = new b21(obj3 != null ? obj3.hashCode() : 0, wx5Var2.x, obj3);
                            return b21Var;
                        } catch (Throwable th3) {
                            th = th3;
                            hl0.d(sv0Var2, th);
                            throw sv0Var2;
                        }
                    default:
                        a66.m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                }
            } catch (sv0 e2) {
                e = e2;
                c41Var = c41Var3;
                yx5Var = new yx5();
                rr5 rr5Var = c41Var.y;
                y31Var2.x = c41Var;
                y31Var2.y = e;
                y31Var2.z = yx5Var;
                y31Var2.A = yx5Var;
                y31Var2.B = z;
                y31Var2.F = 5;
                objInvoke = ((fa3) rr5Var.y).invoke(e);
                if (objInvoke != b21Var) {
                    c41Var2 = c41Var;
                    z2 = z;
                    yx5Var2 = yx5Var;
                    yx5Var3 = yx5Var2;
                    sv0Var = e;
                    objA = objInvoke;
                    yx5Var2.x = objA;
                    wx5Var = new wx5();
                    try {
                        fy0Var = new fy0(yx5Var3, c41Var2, wx5Var, null, 1);
                        y31Var2.x = sv0Var;
                        y31Var2.y = yx5Var3;
                        y31Var2.z = wx5Var;
                        y31Var2.A = null;
                        y31Var2.F = 6;
                        if (z2) {
                            c41Var2.getClass();
                            objB = fy0Var.invoke(y31Var2);
                        } else {
                            objB = c41Var2.f().b(new m21(1, null, fy0Var), y31Var2);
                        }
                        if (objB != b21Var) {
                            yx5Var4 = yx5Var3;
                            wx5Var2 = wx5Var;
                            Object obj4 = yx5Var4.x;
                            b21Var = new b21(obj4 != null ? obj4.hashCode() : 0, wx5Var2.x, obj4);
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        sv0Var2 = sv0Var;
                        hl0.d(sv0Var2, th);
                        throw sv0Var2;
                    }
                }
            }
        } catch (sv0 e3) {
            e = e3;
            yx5Var = new yx5();
            rr5 rr5Var2 = c41Var.y;
            y31Var2.x = c41Var;
            y31Var2.y = e;
            y31Var2.z = yx5Var;
            y31Var2.A = yx5Var;
            y31Var2.B = z;
            y31Var2.F = 5;
            objInvoke = ((fa3) rr5Var2.y).invoke(e);
            if (objInvoke != b21Var) {
                c41Var2 = c41Var;
                z2 = z;
                yx5Var2 = yx5Var;
                yx5Var3 = yx5Var2;
                sv0Var = e;
                objA = objInvoke;
                yx5Var2.x = objA;
                wx5Var = new wx5();
                try {
                    fy0Var = new fy0(yx5Var3, c41Var2, wx5Var, null, 1);
                    y31Var2.x = sv0Var;
                    y31Var2.y = yx5Var3;
                    y31Var2.z = wx5Var;
                    y31Var2.A = null;
                    y31Var2.F = 6;
                    if (z2) {
                        c41Var2.getClass();
                        objB = fy0Var.invoke(y31Var2);
                    } else {
                        objB = c41Var2.f().b(new m21(1, null, fy0Var), y31Var2);
                    }
                    if (objB != b21Var) {
                        yx5Var4 = yx5Var3;
                        wx5Var2 = wx5Var;
                        Object obj5 = yx5Var4.x;
                        b21Var = new b21(obj5 != null ? obj5.hashCode() : 0, wx5Var2.x, obj5);
                    }
                } catch (Throwable th5) {
                    th = th5;
                    sv0Var2 = sv0Var;
                    hl0.d(sv0Var2, th);
                    throw sv0Var2;
                }
            }
        }
    }

    public final mq6 f() {
        return (mq6) this.H.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0061, code lost:
    
        if (r1.R(r0) == r4) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object g(tt0 r7) throws java.lang.Throwable {
        /*
            r6 = this;
            boolean r0 = r7 instanceof u31
            if (r0 == 0) goto L13
            r0 = r7
            u31 r0 = (u31) r0
            int r1 = r0.B
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.B = r1
            goto L18
        L13:
            u31 r0 = new u31
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.z
            int r1 = r0.B
            r2 = 2
            r3 = 1
            ov0 r4 = ov0.x
            if (r1 == 0) goto L3d
            if (r1 == r3) goto L37
            if (r1 != r2) goto L30
            int r6 = r0.y
            c41 r0 = r0.x
            tn2.C(r7)     // Catch: java.lang.Throwable -> L2e
            goto L64
        L2e:
            r7 = move-exception
            goto L6c
        L30:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.a66.m(r6)
            r6 = 0
            return r6
        L37:
            c41 r6 = r0.x
            tn2.C(r7)
            goto L4f
        L3d:
            tn2.C(r7)
            mq6 r7 = r6.f()
            r0.x = r6
            r0.B = r3
            java.lang.Integer r7 = r7.a()
            if (r7 != r4) goto L4f
            goto L63
        L4f:
            java.lang.Number r7 = (java.lang.Number) r7
            int r7 = r7.intValue()
            fk6 r1 = r6.F     // Catch: java.lang.Throwable -> L67
            r0.x = r6     // Catch: java.lang.Throwable -> L67
            r0.y = r7     // Catch: java.lang.Throwable -> L67
            r0.B = r2     // Catch: java.lang.Throwable -> L67
            java.lang.Object r6 = r1.R(r0)     // Catch: java.lang.Throwable -> L67
            if (r6 != r4) goto L64
        L63:
            return r4
        L64:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L67:
            r0 = move-exception
            r5 = r0
            r0 = r6
            r6 = r7
            r7 = r5
        L6c:
            k66 r0 = r0.E
            zu5 r1 = new zu5
            r1.<init>(r7, r6)
            r0.v(r1)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c41.g(tt0):java.lang.Object");
    }

    @Override // defpackage.g31
    public final sb2 getData() {
        return this.A;
    }

    public final Object h(tt0 tt0Var) {
        return ((l52) this.G.getValue()).a(new n31(3, null), tt0Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    public final Object i(Object obj, boolean z, tt0 tt0Var) {
        a41 a41Var;
        wx5 wx5Var;
        if (tt0Var instanceof a41) {
            a41Var = (a41) tt0Var;
            int i = a41Var.A;
            if ((i & Integer.MIN_VALUE) != 0) {
                a41Var.A = i - Integer.MIN_VALUE;
            } else {
                a41Var = new a41(this, tt0Var);
            }
        } else {
            a41Var = new a41(this, tt0Var);
        }
        Object obj2 = a41Var.y;
        int i2 = a41Var.A;
        if (i2 == 0) {
            tn2.C(obj2);
            wx5 wx5Var2 = new wx5();
            l52 l52Var = (l52) this.G.getValue();
            b41 b41Var = new b41(wx5Var2, this, obj, z, null);
            a41Var.x = wx5Var2;
            a41Var.A = 1;
            Object objB = l52Var.b(b41Var, a41Var);
            ov0 ov0Var = ov0.x;
            if (objB == ov0Var) {
                return ov0Var;
            }
            wx5Var = wx5Var2;
        } else {
            if (i2 != 1) {
                a66.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            wx5Var = a41Var.x;
            tn2.C(obj2);
        }
        return new Integer(wx5Var.x);
    }

    @Override // defpackage.g31
    public final Object x(Function2 function2, i47 i47Var) {
        up7 up7Var = (up7) i47Var.getContext().get(uo4.G);
        if (up7Var != null) {
            up7Var.a(this);
        }
        return qj8.F(new up7(up7Var, this), new xl(this, function2, null, 6), i47Var);
    }
}
