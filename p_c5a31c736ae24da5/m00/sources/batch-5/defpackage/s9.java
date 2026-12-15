package defpackage;

import android.app.Activity;
import android.media.MediaDrmException;
import android.os.ParcelFileDescriptor;
import android.util.Base64;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class s9 implements zt0, l26, cs7, x93, bb2, e11, st1, q48, rx, x70, ou4, du0, dw5, ex1, n42, o12 {
    public final /* synthetic */ int x;
    public static final s9 y = new s9(0);
    public static final s9 z = new s9(1);
    public static final s9 A = new s9(2);
    public static final s9 B = new s9(3);
    public static final s9 C = new s9(4);
    public static final s9 D = new s9(5);
    public static final s9 E = new s9(6);
    public static final s9 F = new s9(7);
    public static final s9 G = new s9(8);
    public static final s9 H = new s9(9);
    public static final s9 I = new s9(10);
    public static final s9 J = new s9(11);
    public static final s9 K = new s9(12);
    public static final s9 L = new s9(13);

    public /* synthetic */ s9(int i) {
        this.x = i;
    }

    public static final boolean F(ki0 ki0Var, u56 u56Var) {
        ln7 ln7VarK;
        return ki0Var.E(u56Var) || ((u56Var instanceof kd0) && (ln7VarK = ki0Var.K(ki0Var.k(ki0Var.i((kd0) u56Var)))) != null && ki0Var.E(ki0Var.O(ln7VarK)));
    }

    public static final boolean G(ki0 ki0Var, ch7 ch7Var, u56 u56Var, u56 u56Var2, boolean z2) {
        Set<zn3> setI = ki0Var.I(u56Var);
        if (setI != null && setI.isEmpty()) {
            return false;
        }
        for (zn3 zn3Var : setI) {
            if (t73.d(ki0Var.e0(zn3Var), ki0Var.x(u56Var2))) {
                return true;
            }
            if (z2 && R(z, ch7Var, u56Var2, zn3Var)) {
                return true;
            }
        }
        return false;
    }

    public static List H(ch7 ch7Var, u56 u56Var, fh7 fh7Var) {
        vv vvVarH;
        bh7 bh7Var = bh7.i;
        ki0 ki0Var = ch7Var.c;
        ki0Var.u0(u56Var, fh7Var);
        if (ki0Var.l(fh7Var) || !ki0Var.n(u56Var)) {
            if (!ki0Var.p0(fh7Var)) {
                yr6 yr6Var = new yr6();
                ch7Var.c();
                ArrayDeque arrayDeque = ch7Var.g;
                arrayDeque.getClass();
                as6 as6Var = ch7Var.h;
                as6Var.getClass();
                arrayDeque.push(u56Var);
                while (!arrayDeque.isEmpty()) {
                    u56 u56Var2 = (u56) arrayDeque.pop();
                    u56Var2.getClass();
                    if (as6Var.add(u56Var2)) {
                        u56 u56VarG0 = ki0Var.g0(u56Var2);
                        if (u56VarG0 == null) {
                            u56VarG0 = u56Var2;
                        }
                        if (ki0Var.Y(ki0Var.x(u56VarG0), fh7Var)) {
                            yr6Var.add(u56VarG0);
                            vvVarH = bh7Var;
                        } else {
                            vvVarH = ki0Var.c(u56VarG0) == 0 ? bh7.h : ki0Var.H(u56VarG0);
                        }
                        if (vvVarH.equals(bh7Var)) {
                            vvVarH = null;
                        }
                        if (vvVarH != null) {
                            Iterator it = ki0Var.u(ki0Var.x(u56Var2)).iterator();
                            while (it.hasNext()) {
                                arrayDeque.add(vvVarH.K(ch7Var, (zn3) it.next()));
                            }
                        }
                    }
                }
                ch7Var.a();
                return yr6Var;
            }
            if (ki0Var.Y(ki0Var.x(u56Var), fh7Var)) {
                bq6 bq6VarG0 = ki0Var.g0(u56Var);
                if (bq6VarG0 != null) {
                    u56Var = bq6VarG0;
                }
                return hl0.S(u56Var);
            }
        }
        return dr1.x;
    }

    public static List I(ch7 ch7Var, u56 u56Var, fh7 fh7Var) {
        List listH = H(ch7Var, u56Var, fh7Var);
        ki0 ki0Var = ch7Var.c;
        if (listH.size() >= 2) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listH) {
                yg7 yg7VarV0 = ki0Var.v0((u56) obj);
                int iF = ki0Var.f(yg7VarV0);
                int i = 0;
                while (true) {
                    if (i >= iF) {
                        arrayList.add(obj);
                        break;
                    }
                    ln7 ln7VarK = ki0Var.K(ki0Var.o0(yg7VarV0, i));
                    if ((ln7VarK != null ? ki0Var.d0(ln7VarK) : null) != null) {
                        break;
                    }
                    i++;
                }
            }
            if (!arrayList.isEmpty()) {
                return arrayList;
            }
        }
        return listH;
    }

    /* JADX WARN: Code duplicated, block: B:122:0x01e5 */
    /* JADX WARN: Code duplicated, block: B:148:0x023b */
    /* JADX WARN: Code duplicated, block: B:23:0x0068 */
    /* JADX WARN: Code duplicated, block: B:25:0x0072 */
    /* JADX WARN: Code duplicated, block: B:27:0x007f */
    /* JADX WARN: Code duplicated, block: B:28:0x0081 */
    /* JADX WARN: Code duplicated, block: B:31:0x008b */
    /* JADX WARN: Code duplicated, block: B:324:0x0097 */
    /* JADX WARN: Code duplicated, block: B:325:0x007f */
    /* JADX WARN: Code duplicated, block: B:326:? */
    /* JADX WARN: Code duplicated, block: B:327:0x00cc */
    /* JADX WARN: Code duplicated, block: B:328:0x00df */
    /* JADX WARN: Code duplicated, block: B:329:? */
    /* JADX WARN: Code duplicated, block: B:35:0x009e */
    /* JADX WARN: Code duplicated, block: B:37:0x00a6 */
    /* JADX WARN: Code duplicated, block: B:39:0x00ac */
    /* JADX WARN: Code duplicated, block: B:42:0x00b7 */
    /* JADX WARN: Code duplicated, block: B:45:0x00c1 */
    /* JADX WARN: Code duplicated, block: B:48:0x00cc */
    /* JADX WARN: Code duplicated, block: B:50:0x00d2 */
    /* JADX WARN: Code duplicated, block: B:53:0x00df */
    public static boolean J(ch7 ch7Var, zn3 zn3Var, zn3 zn3Var2) {
        Boolean boolValueOf;
        Boolean bool;
        List<u56> listH;
        bh7 bh7Var;
        boolean z2;
        boolean z3;
        ln7 ln7VarK;
        eh7 eh7VarX;
        eh7 eh7VarX2;
        ai7 ai7VarO;
        Collection collectionU;
        Iterator it;
        Collection collectionU2;
        Iterator it2;
        boolean z4;
        ki0 ki0Var = ch7Var.c;
        ln7 ln7VarD = ch7Var.d(ch7Var.e(zn3Var));
        ln7 ln7VarD2 = ch7Var.d(ch7Var.e(zn3Var2));
        bq6 bq6VarS = ki0Var.s(ln7VarD);
        bq6 bq6VarO = ki0Var.O(ln7VarD2);
        boolean z5 = false;
        boolean z6 = true;
        if (!ki0Var.e(bq6VarS) && !ki0Var.e(bq6VarO)) {
            ki0Var.b0(bq6VarS);
            ki0Var.L(bq6VarS);
            ki0Var.L(bq6VarO);
            kd0 kd0VarK0 = ki0Var.k0(bq6VarO);
            zn3 zn3VarT = kd0VarK0 != null ? ki0Var.t(kd0VarK0) : null;
            s9 s9Var = z;
            if (kd0VarK0 == null || zn3VarT == null) {
                eh7VarX = ki0Var.x(bq6VarO);
                if (ki0Var.h(eh7VarX)) {
                    ki0Var.s0(bq6VarO);
                    collectionU2 = ki0Var.u(eh7VarX);
                    if (collectionU2.isEmpty()) {
                        z4 = true;
                        break;
                    }
                    it2 = collectionU2.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            z4 = true;
                            break;
                        }
                        if (!R(s9Var, ch7Var, bq6VarS, (zn3) it2.next())) {
                            z4 = false;
                            break;
                        }
                    }
                    boolValueOf = Boolean.valueOf(z4);
                } else {
                    eh7VarX2 = ki0Var.x(bq6VarS);
                    if (bq6VarS instanceof kd0) {
                        ai7VarO = O(ki0Var, bq6VarO, bq6VarS);
                        if (ai7VarO == null && ki0Var.N(ai7VarO, ki0Var.x(bq6VarO))) {
                            boolValueOf = Boolean.TRUE;
                        } else {
                            boolValueOf = null;
                        }
                    } else {
                        if (ki0Var.h(eh7VarX2)) {
                            collectionU = ki0Var.u(eh7VarX2);
                            if (collectionU.isEmpty()) {
                                ai7VarO = O(ki0Var, bq6VarO, bq6VarS);
                                if (ai7VarO == null) {
                                }
                            } else {
                                it = collectionU.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        ai7VarO = O(ki0Var, bq6VarO, bq6VarS);
                                        if (ai7VarO == null) {
                                        }
                                    } else if (!(((zn3) it.next()) instanceof kd0)) {
                                    }
                                }
                            }
                        }
                        boolValueOf = null;
                    }
                }
            } else {
                if (ki0Var.s0(bq6VarO)) {
                    zn3VarT = ki0Var.x0(zn3VarT);
                } else if (ki0Var.B(bq6VarO)) {
                    zn3VarT = ki0Var.J(zn3VarT);
                }
                if (R(s9Var, ch7Var, bq6VarS, zn3VarT)) {
                    boolValueOf = Boolean.TRUE;
                } else {
                    eh7VarX = ki0Var.x(bq6VarO);
                    if (ki0Var.h(eh7VarX)) {
                        ki0Var.s0(bq6VarO);
                        collectionU2 = ki0Var.u(eh7VarX);
                        if (collectionU2.isEmpty()) {
                            z4 = true;
                            break;
                        }
                        it2 = collectionU2.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                z4 = true;
                                break;
                            }
                            if (!R(s9Var, ch7Var, bq6VarS, (zn3) it2.next())) {
                                z4 = false;
                                break;
                            }
                        }
                        boolValueOf = Boolean.valueOf(z4);
                    } else {
                        eh7VarX2 = ki0Var.x(bq6VarS);
                        if (bq6VarS instanceof kd0) {
                            ai7VarO = O(ki0Var, bq6VarO, bq6VarS);
                            if (ai7VarO == null) {
                                boolValueOf = null;
                            } else {
                                boolValueOf = null;
                            }
                        } else {
                            if (ki0Var.h(eh7VarX2)) {
                                collectionU = ki0Var.u(eh7VarX2);
                                if (collectionU.isEmpty()) {
                                    ai7VarO = O(ki0Var, bq6VarO, bq6VarS);
                                    if (ai7VarO == null) {
                                    }
                                } else {
                                    it = collectionU.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            ai7VarO = O(ki0Var, bq6VarO, bq6VarS);
                                            if (ai7VarO == null) {
                                            }
                                        } else if (!(((zn3) it.next()) instanceof kd0)) {
                                        }
                                    }
                                }
                            }
                            boolValueOf = null;
                        }
                    }
                }
            }
        } else if (ch7Var.a) {
            boolValueOf = Boolean.TRUE;
        } else if (!ki0Var.s0(bq6VarS) || ki0Var.s0(bq6VarO)) {
            bq6 bq6VarQ = ki0Var.Q(bq6VarS);
            bq6 bq6VarQ2 = ki0Var.Q(bq6VarO);
            bq6VarQ.getClass();
            bq6VarQ2.getClass();
            boolValueOf = Boolean.valueOf(eo7.S(ki0Var, bq6VarQ, bq6VarQ2));
        } else {
            boolValueOf = Boolean.FALSE;
        }
        if (boolValueOf != null) {
            return boolValueOf.booleanValue();
        }
        u56 u56VarS = ki0Var.s(ln7VarD);
        bq6 bq6VarO2 = ki0Var.O(ln7VarD2);
        bh7 bh7Var2 = bh7.i;
        bh7 bh7Var3 = bh7.h;
        if (!ki0Var.s0(bq6VarO2) && !ki0Var.B(u56VarS) && !ki0Var.a0(u56VarS) && ((!(u56VarS instanceof kd0) || !ki0Var.m0((kd0) u56VarS)) && !yh7.v(ch7Var, u56VarS, bh7Var3))) {
            if (ki0Var.B(bq6VarO2) || yh7.v(ch7Var, bq6VarO2, bh7.j) || ki0Var.n(u56VarS)) {
                return false;
            }
            eh7 eh7VarX3 = ki0Var.x(bq6VarO2);
            eh7VarX3.getClass();
            if (!yh7.w(ch7Var, u56VarS, eh7VarX3)) {
                ch7Var.c();
                ArrayDeque arrayDeque = ch7Var.g;
                arrayDeque.getClass();
                as6 as6Var = ch7Var.h;
                as6Var.getClass();
                arrayDeque.push(u56VarS);
                loop0: while (true) {
                    if (arrayDeque.isEmpty()) {
                        ch7Var.a();
                        return false;
                    }
                    u56 u56Var = (u56) arrayDeque.pop();
                    u56Var.getClass();
                    if (as6Var.add(u56Var)) {
                        bh7 bh7Var4 = ki0Var.s0(u56Var) ? bh7Var2 : bh7Var3;
                        if (bh7Var4.equals(bh7Var2)) {
                            bh7Var4 = null;
                        }
                        if (bh7Var4 == null) {
                            continue;
                        } else {
                            Iterator it3 = ki0Var.u(ki0Var.x(u56Var)).iterator();
                            while (it3.hasNext()) {
                                u56 u56VarK = bh7Var4.K(ch7Var, (zn3) it3.next());
                                if (yh7.w(ch7Var, u56VarK, eh7VarX3)) {
                                    ch7Var.a();
                                    break loop0;
                                }
                                arrayDeque.add(u56VarK);
                            }
                        }
                    }
                }
            }
        }
        if (!ki0Var.E(u56VarS) && !ki0Var.E(bq6VarO2)) {
            bool = null;
        } else if (F(ki0Var, u56VarS) && F(ki0Var, bq6VarO2)) {
            bool = Boolean.TRUE;
        } else if (ki0Var.E(u56VarS)) {
            if (G(ki0Var, ch7Var, u56VarS, bq6VarO2, false)) {
                bool = Boolean.TRUE;
            } else {
                bool = null;
            }
        } else if (ki0Var.E(bq6VarO2)) {
            eh7 eh7VarX4 = ki0Var.x(u56VarS);
            if (eh7VarX4 instanceof o73) {
                Collection collectionU3 = ki0Var.u(eh7VarX4);
                if (!collectionU3.isEmpty()) {
                    Iterator it4 = collectionU3.iterator();
                    while (true) {
                        if (it4.hasNext()) {
                            bq6 bq6VarJ0 = ki0Var.j0((zn3) it4.next());
                            if (bq6VarJ0 == null || !ki0Var.E(bq6VarJ0)) {
                            }
                        } else if (!G(ki0Var, ch7Var, bq6VarO2, u56VarS, true)) {
                            bool = null;
                        }
                    }
                } else if (!G(ki0Var, ch7Var, bq6VarO2, u56VarS, true)) {
                    bool = null;
                }
            } else if (!G(ki0Var, ch7Var, bq6VarO2, u56VarS, true)) {
                bool = null;
            }
            bool = Boolean.TRUE;
        } else {
            bool = null;
        }
        if (bool != null) {
            return bool.booleanValue();
        }
        eh7 eh7VarX5 = ki0Var.x(bq6VarO2);
        if ((ki0Var.Y(ki0Var.x(u56VarS), eh7VarX5) && ki0Var.M(eh7VarX5) == 0) || ki0Var.l0(ki0Var.x(bq6VarO2))) {
            return true;
        }
        eh7VarX5.getClass();
        if (ki0Var.n(u56VarS)) {
            listH = I(ch7Var, u56VarS, eh7VarX5);
        } else if (ki0Var.l(eh7VarX5) || ki0Var.f0(eh7VarX5)) {
            yr6<u56> yr6Var = new yr6();
            ch7Var.c();
            ArrayDeque arrayDeque2 = ch7Var.g;
            arrayDeque2.getClass();
            as6 as6Var2 = ch7Var.h;
            as6Var2.getClass();
            arrayDeque2.push(u56VarS);
            while (!arrayDeque2.isEmpty()) {
                u56 u56Var2 = (u56) arrayDeque2.pop();
                u56Var2.getClass();
                if (as6Var2.add(u56Var2)) {
                    if (ki0Var.n(u56Var2)) {
                        yr6Var.add(u56Var2);
                        bh7Var = bh7Var2;
                    } else {
                        bh7Var = bh7Var3;
                    }
                    if (bh7Var.equals(bh7Var2)) {
                        bh7Var = null;
                    }
                    if (bh7Var != null) {
                        Iterator it5 = ki0Var.u(ki0Var.x(u56Var2)).iterator();
                        while (it5.hasNext()) {
                            arrayDeque2.add(bh7Var.K(ch7Var, (zn3) it5.next()));
                        }
                    }
                }
            }
            ch7Var.a();
            ArrayList arrayList = new ArrayList();
            for (u56 u56Var3 : yr6Var) {
                u56Var3.getClass();
                ml0.n0(arrayList, I(ch7Var, u56Var3, eh7VarX5));
            }
            listH = arrayList;
        } else {
            listH = H(ch7Var, u56VarS, eh7VarX5);
        }
        listH.size();
        int i = 10;
        ArrayList<u56> arrayList2 = new ArrayList(il0.j0(listH, 10));
        for (u56 u56Var4 : listH) {
            bq6 bq6VarJ1 = ki0Var.j0(ch7Var.d(u56Var4));
            if (bq6VarJ1 != null) {
                u56Var4 = bq6VarJ1;
            }
            arrayList2.add(u56Var4);
        }
        int size = arrayList2.size();
        if (size == 0) {
            eh7 eh7VarX6 = ki0Var.x(u56VarS);
            if (ki0Var.l(eh7VarX6)) {
                return ki0Var.n0(eh7VarX6);
            }
            if (ki0Var.n0(ki0Var.x(u56VarS))) {
                return true;
            }
            ch7Var.c();
            ArrayDeque arrayDeque3 = ch7Var.g;
            arrayDeque3.getClass();
            as6 as6Var3 = ch7Var.h;
            as6Var3.getClass();
            arrayDeque3.push(u56VarS);
            while (!arrayDeque3.isEmpty()) {
                u56 u56Var5 = (u56) arrayDeque3.pop();
                u56Var5.getClass();
                if (as6Var3.add(u56Var5)) {
                    bh7 bh7Var5 = ki0Var.n(u56Var5) ? bh7Var2 : bh7Var3;
                    if (bh7Var5.equals(bh7Var2)) {
                        bh7Var5 = null;
                    }
                    if (bh7Var5 == null) {
                        continue;
                    } else {
                        Iterator it6 = ki0Var.u(ki0Var.x(u56Var5)).iterator();
                        while (it6.hasNext()) {
                            u56 u56VarK2 = bh7Var5.K(ch7Var, (zn3) it6.next());
                            if (ki0Var.n0(ki0Var.x(u56VarK2))) {
                                ch7Var.a();
                                return true;
                            }
                            arrayDeque3.add(u56VarK2);
                        }
                    }
                }
            }
            ch7Var.a();
            return false;
        }
        if (size == 1) {
            return Q(ch7Var, ki0Var.v0((u56) gl0.A0(arrayList2)), bq6VarO2);
        }
        zj zjVar = new zj(ki0Var.M(eh7VarX5));
        int iM = ki0Var.M(eh7VarX5);
        int i2 = 0;
        boolean z7 = false;
        while (i2 < iM) {
            z7 = (z7 || ki0Var.j(ki0Var.X(eh7VarX5, i2)) != qi7.z) ? z6 : z5;
            if (z7) {
                z2 = z5;
                z3 = z6;
            } else {
                ArrayList arrayList3 = new ArrayList(il0.j0(arrayList2, i));
                for (u56 u56Var6 : arrayList2) {
                    boolean z8 = z5;
                    boolean z9 = z6;
                    ei7 ei7VarP = ki0Var.p(u56Var6, i2);
                    if (ei7VarP != null) {
                        if (ki0Var.C(ei7VarP) != qi7.A) {
                            ei7VarP = null;
                        }
                        if (ei7VarP != null && (ln7VarK = ki0Var.K(ei7VarP)) != null) {
                            arrayList3.add(ln7VarK);
                            z5 = z8;
                            z6 = z9;
                            continue;
                        }
                    }
                    throw new IllegalStateException(("Incorrect type: " + u56Var6 + ", subType: " + u56VarS + ", superType: " + bq6VarO2).toString());
                }
                z2 = z5;
                z3 = z6;
                zjVar.add(ki0Var.U(ki0Var.T(arrayList3)));
            }
            i2++;
            z5 = z2;
            z6 = z3;
            i = 10;
        }
        boolean z10 = z5;
        boolean z11 = z6;
        if (!z7 && Q(ch7Var, zjVar, bq6VarO2)) {
            return z11;
        }
        boolean zQ = z10;
        for (u56 u56Var7 : arrayList2) {
            if (!zQ) {
                zQ = Q(ch7Var, ki0Var.v0(u56Var7), bq6VarO2);
            }
        }
        return zQ;
    }

    public static s71 K(s71 s71Var) {
        s71 s71VarQ;
        try {
            if (s71.Z(s71Var)) {
                s71Var.getClass();
                if (s71Var.J() instanceof t71) {
                    t71 t71Var = (t71) s71Var.J();
                    synchronized (t71Var) {
                        s71VarQ = s71.q(t71Var.A);
                    }
                    s71Var.close();
                    return s71VarQ;
                }
            }
            s71.w(s71Var);
            return null;
        } catch (Throwable th) {
            s71.w(s71Var);
            throw th;
        }
    }

    public static ByteArrayInputStream L(String str) {
        if (!str.startsWith("data:image")) {
            p70.s("Not a valid image data URL.");
            return null;
        }
        int iIndexOf = str.indexOf(44);
        if (iIndexOf == -1) {
            p70.s("Missing comma in data URL.");
            return null;
        }
        if (str.substring(0, iIndexOf).endsWith(";base64")) {
            return new ByteArrayInputStream(Base64.decode(str.substring(iIndexOf + 1), 0));
        }
        p70.s("Not a base64 image data URL.");
        return null;
    }

    public static boolean M(ch7 ch7Var, zn3 zn3Var, zn3 zn3Var2) {
        zn3Var.getClass();
        zn3Var2.getClass();
        ki0 ki0Var = ch7Var.c;
        if (zn3Var == zn3Var2) {
            return true;
        }
        if (P(ki0Var, zn3Var) && P(ki0Var, zn3Var2)) {
            ln7 ln7VarD = ch7Var.d(ch7Var.e(zn3Var));
            ln7 ln7VarD2 = ch7Var.d(ch7Var.e(zn3Var2));
            bq6 bq6VarS = ki0Var.s(ln7VarD);
            if (!ki0Var.Y(ki0Var.e0(ln7VarD), ki0Var.e0(ln7VarD2))) {
                return false;
            }
            if (ki0Var.c(bq6VarS) == 0) {
                return ki0Var.o(ln7VarD) || ki0Var.o(ln7VarD2) || ki0Var.s0(bq6VarS) == ki0Var.s0(ki0Var.s(ln7VarD2));
            }
        }
        s9 s9Var = z;
        return R(s9Var, ch7Var, zn3Var, zn3Var2) && R(s9Var, ch7Var, zn3Var2, zn3Var);
    }

    public static aa1 N(String str) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        httpURLConnection.setRequestMethod("GET");
        httpURLConnection.connect();
        return new aa1(httpURLConnection);
    }

    public static ai7 O(ki0 ki0Var, zn3 zn3Var, zn3 zn3Var2) {
        ln7 ln7VarK;
        int iC = ki0Var.c(zn3Var);
        int i = 0;
        while (true) {
            if (i >= iC) {
                return null;
            }
            ei7 ei7VarQ0 = ki0Var.q0(zn3Var, i);
            ei7 ei7Var = ki0Var.c0(ei7VarQ0) ? null : ei7VarQ0;
            if (ei7Var != null && (ln7VarK = ki0Var.K(ei7Var)) != null) {
                boolean z2 = ki0Var.Z(ki0Var.s(ln7VarK)) && ki0Var.Z(ki0Var.s(zn3Var2));
                if (ln7VarK.equals(zn3Var2) || (z2 && t73.d(ki0Var.e0(ln7VarK), ki0Var.e0(zn3Var2)))) {
                    return ki0Var.X(ki0Var.e0(zn3Var), i);
                }
                ai7 ai7VarO = O(ki0Var, ln7VarK, zn3Var2);
                if (ai7VarO != null) {
                    return ai7VarO;
                }
            }
            i++;
        }
    }

    public static boolean P(ki0 ki0Var, zn3 zn3Var) {
        if (!ki0Var.v(ki0Var.e0(zn3Var))) {
            return false;
        }
        ki0Var.g(zn3Var);
        return (ki0Var.z(zn3Var) || ki0Var.a0(zn3Var) || ki0Var.r0(zn3Var)) ? false : true;
    }

    public static boolean Q(ch7 ch7Var, yg7 yg7Var, u56 u56Var) {
        boolean zR;
        yg7Var.getClass();
        ki0 ki0Var = ch7Var.c;
        eh7 eh7VarX = ki0Var.x(u56Var);
        int iF = ki0Var.f(yg7Var);
        int iM = ki0Var.M(eh7VarX);
        if (iF == iM && iF == ki0Var.c(u56Var)) {
            for (int i = 0; i < iM; i++) {
                ei7 ei7VarQ0 = ki0Var.q0(u56Var, i);
                ln7 ln7VarK = ki0Var.K(ei7VarQ0);
                if (ln7VarK != null) {
                    ei7 ei7VarO0 = ki0Var.o0(yg7Var, i);
                    ki0Var.C(ei7VarO0);
                    ln7 ln7VarK2 = ki0Var.K(ei7VarO0);
                    ln7VarK2.getClass();
                    qi7 qi7VarJ = ki0Var.j(ki0Var.X(eh7VarX, i));
                    qi7 qi7VarC = ki0Var.C(ei7VarQ0);
                    qi7 qi7Var = qi7.A;
                    if (qi7VarJ == qi7Var) {
                        qi7VarJ = qi7VarC;
                    } else if (qi7VarC != qi7Var && qi7VarJ != qi7VarC) {
                        qi7VarJ = null;
                    }
                    if (qi7VarJ == null) {
                        return ch7Var.a;
                    }
                    if (qi7VarJ == qi7Var) {
                        T(ki0Var, ln7VarK2, ln7VarK);
                        T(ki0Var, ln7VarK, ln7VarK2);
                    }
                    int i2 = ch7Var.f;
                    if (i2 > 100) {
                        c82.q(ln7VarK2, "Arguments depth is too high. Some related argument: ");
                        return false;
                    }
                    ch7Var.f = i2 + 1;
                    int iOrdinal = qi7VarJ.ordinal();
                    s9 s9Var = z;
                    if (iOrdinal == 0) {
                        zR = R(s9Var, ch7Var, ln7VarK, ln7VarK2);
                    } else if (iOrdinal == 1) {
                        zR = R(s9Var, ch7Var, ln7VarK2, ln7VarK);
                    } else {
                        if (iOrdinal != 2) {
                            c82.b();
                            return false;
                        }
                        zR = M(ch7Var, ln7VarK2, ln7VarK);
                    }
                    ch7Var.f--;
                    if (!zR) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public static boolean R(s9 s9Var, ch7 ch7Var, zn3 zn3Var, zn3 zn3Var2) {
        zn3Var.getClass();
        zn3Var2.getClass();
        if (zn3Var == zn3Var2) {
            return true;
        }
        if (ch7Var.b(zn3Var, zn3Var2)) {
            return J(ch7Var, zn3Var, zn3Var2);
        }
        return false;
    }

    public static void T(ki0 ki0Var, zn3 zn3Var, zn3 zn3Var2) {
        u56 u56VarJ0 = ki0Var.j0(zn3Var);
        if (u56VarJ0 instanceof kd0) {
            kd0 kd0Var = (kd0) u56VarJ0;
            if (!ki0Var.d(kd0Var) && ki0Var.c0(ki0Var.k(ki0Var.i(kd0Var))) && ki0Var.y(kd0Var) == ed0.x) {
                ki0Var.e0(zn3Var2);
            }
        }
    }

    public int A() {
        return 1;
    }

    public Object A0(se3 se3Var, float f) {
        return Integer.valueOf(Math.round(bf3.d(se3Var) * f));
    }

    public List B(jv2 jv2Var) {
        jv2Var.getClass();
        return dr1.x;
    }

    public boolean D(String str, byte[] bArr) {
        throw new IllegalStateException();
    }

    public void E(Object obj) throws IOException {
        ((ParcelFileDescriptor) obj).close();
    }

    public Object S(Object obj) {
        switch (this.x) {
            case 6:
                yn1 yn1Var = (yn1) obj;
                if (yn1Var != null) {
                    return Double.valueOf(yn1.h(yn1Var.x));
                }
                return null;
            default:
                Pair pair = (Pair) obj;
                if (pair != null) {
                    return un2.S(pair, to4.E);
                }
                return null;
        }
    }

    public Class b() {
        switch (this.x) {
            case 16:
                return InputStream.class;
            default:
                return ParcelFileDescriptor.class;
        }
    }

    public m48 c(Activity activity, ud1 ud1Var) {
        ud1Var.getClass();
        t40.b.getClass();
        return new m48(new r40(s40.a().d(activity)), ud1Var.a(activity));
    }

    public Object create() {
        return new pw3();
    }

    public Map d(byte[] bArr) {
        throw new IllegalStateException();
    }

    public Iterable e(Object obj) {
        int i = tp3.p;
        Collection collectionB = ((if4) obj).o().b();
        collectionB.getClass();
        return new bl(5, ij6.V(new cl(1, collectionB), di3.F));
    }

    public dx1 f() {
        throw new IllegalStateException();
    }

    public void g(if4 if4Var, ArrayList arrayList) {
        throw new IllegalStateException("Incomplete hierarchy for class " + if4Var.getName() + ", unresolved classes " + arrayList);
    }

    public i56 getReturnType() {
        switch (this.x) {
            case 6:
                return i56.z;
            default:
                return i56.C;
        }
    }

    public vn3 getType() {
        throw new IllegalStateException("This method should not be called");
    }

    public boolean h(float f) {
        throw new IllegalStateException("not implemented");
    }

    public Object i(Object obj) {
        o46 o46Var = (o46) obj;
        try {
            v50 v50Var = new v50();
            o46Var.B().U(v50Var);
            return new wv5(o46Var.w(), o46Var.q(), v50Var, 1);
        } finally {
            o46Var.close();
        }
    }

    public boolean isEmpty() {
        return true;
    }

    public gl3 j() {
        throw new IllegalStateException("not implemented");
    }

    public void k(jv2 jv2Var, List list) {
        jv2Var.getClass();
    }

    public Object l(File file) {
        return ParcelFileDescriptor.open(file, 268435456);
    }

    public boolean m(float f) {
        return false;
    }

    public oi2 o(byte[] bArr) {
        throw new IllegalStateException();
    }

    public byte[] p() throws MediaDrmException {
        throw new MediaDrmException("Attempting to open a session using a dummy ExoMediaDrm.");
    }

    public void q(fb0 fb0Var) {
        fb0Var.getClass();
        throw new IllegalStateException("Cannot infer visibility for " + fb0Var);
    }

    public void r(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    public Object t0() {
        return new TreeSet();
    }

    public byte[] u(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    public float v() {
        return 1.0f;
    }

    public void w(byte[] bArr) {
        throw new IllegalStateException();
    }

    public Object x(byte[] bArr) {
        return new ByteArrayInputStream(bArr);
    }

    public cx1 y(byte[] bArr, List list, int i, HashMap map) {
        throw new IllegalStateException();
    }

    public float z() {
        return 0.0f;
    }

    public vn3 z0(sf5 sf5Var, String str, bq6 bq6Var, bq6 bq6Var2) {
        sf5Var.getClass();
        str.getClass();
        bq6Var.getClass();
        bq6Var2.getClass();
        if (str.equals("kotlin.jvm.PlatformType")) {
            return sf5Var.l(ah3.g) ? new fm5(bq6Var, bq6Var2) : l70.k(bq6Var, bq6Var2);
        }
        return au1.c(zt1.J, new String[]{str, bq6Var.toString(), bq6Var2.toString()});
    }

    public void a() {
    }

    public void n(r21 r21Var) {
    }

    public k26 s(wv0 wv0Var) {
        return wv0Var;
    }

    public void t(byte[] bArr) {
    }
}
