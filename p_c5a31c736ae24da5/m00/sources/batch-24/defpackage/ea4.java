package defpackage;

import io.github.expo.kolibri.binary.BinaryTag;
import io.github.expo.modules.v2.types.CppType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ea4 {
    public final yh a;
    public final ba5 b;

    public ea4(yh yhVar) {
        this.a = yhVar;
        df1 df1Var = (df1) yhVar.a;
        this.b = new ba5((nf4) df1Var.b, (r57) df1Var.l);
    }

    public final jg5 a(f51 f51Var) {
        if (f51Var instanceof oz4) {
            nf2 nf2Var = ((pz4) ((oz4) f51Var)).C;
            yh yhVar = this.a;
            return new ig5(nf2Var, (wi4) yhVar.b, (ki7) yhVar.d, (pf1) yhVar.g);
        }
        if (f51Var instanceof nf1) {
            return ((nf1) f51Var).R;
        }
        return null;
    }

    public final cd b(ul2 ul2Var, int i, int i2) {
        return !ya2.c.d(i).booleanValue() ? pr2.y : new hp4((iw3) ((df1) this.a.a).a, new ba4(this, ul2Var, i2, 0));
    }

    public final cd c(if5 if5Var, boolean z) {
        return !ya2.c.d(if5Var.A).booleanValue() ? pr2.y : new hp4((iw3) ((df1) this.a.a).a, new ca4(this, z, if5Var));
    }

    public final gf1 d(ne5 ne5Var, boolean z) {
        bf1 bf1Var;
        yh yhVar = this.a;
        f51 f51Var = (f51) yhVar.c;
        f51Var.getClass();
        if4 if4Var = (if4) f51Var;
        gf1 gf1Var = new gf1(if4Var, null, b(ne5Var, ne5Var.A, 1), z, 1, ne5Var, (wi4) yhVar.b, (ki7) yhVar.d, (et7) yhVar.e, (pf1) yhVar.g, null);
        ea4 ea4Var = (ea4) yh.b(yhVar, gf1Var, dr1.x).i;
        List list = ne5Var.B;
        list.getClass();
        List listG = ea4Var.g(list, ne5Var, 1);
        gg5 gg5Var = (gg5) ya2.d.c(ne5Var.A);
        switch (gg5Var == null ? -1 : og5.b[gg5Var.ordinal()]) {
            case 1:
                bf1Var = cf1.d;
                bf1Var.getClass();
                break;
            case BinaryTag.INT /* 2 */:
                bf1Var = cf1.a;
                bf1Var.getClass();
                break;
            case BinaryTag.LONG /* 3 */:
                bf1Var = cf1.b;
                bf1Var.getClass();
                break;
            case BinaryTag.FLOAT /* 4 */:
                bf1Var = cf1.c;
                bf1Var.getClass();
                break;
            case BinaryTag.DOUBLE /* 5 */:
                bf1Var = cf1.e;
                bf1Var.getClass();
                break;
            case BinaryTag.LIST /* 6 */:
                bf1Var = cf1.f;
                bf1Var.getClass();
                break;
            default:
                bf1Var = cf1.a;
                bf1Var.getClass();
                break;
        }
        gf1Var.x1(listG, bf1Var);
        gf1Var.t1(if4Var.Z());
        gf1Var.P = if4Var.A();
        gf1Var.T = !ya2.o.d(ne5Var.A).booleanValue();
        return gf1Var;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x009c */
    public final ag1 e(af5 af5Var) {
        int i;
        int i2;
        vn3 vn3VarG;
        bd bdVar = pr2.y;
        yh yhVar = this.a;
        wi4 wi4Var = (wi4) yhVar.b;
        ki7 ki7Var = (ki7) yhVar.d;
        af5Var.getClass();
        if ((af5Var.z & 1) == 1) {
            i = af5Var.A;
        } else {
            int i3 = af5Var.B;
            i = ((i3 >> 8) << 6) + (i3 & 63);
        }
        int i4 = i;
        cd cdVarB = b(af5Var, i4, 1);
        int i5 = af5Var.z;
        cd ef1Var = ((i5 & 32) == 32 || (i5 & 64) == 64) ? new ef1((iw3) ((df1) yhVar.a).a, new ba4(this, af5Var, 1, 1)) : bdVar;
        et7 et7Var = af1.g((f51) yhVar.c).a(yh7.u(wi4Var, af5Var.C)).equals(g47.a) ? et7.b : (et7) yhVar.e;
        f51 f51Var = (f51) yhVar.c;
        vi4 vi4VarU = yh7.u(wi4Var, af5Var.C);
        bf5 bf5Var = (bf5) ya2.p.c(i4);
        int i6 = bf5Var == null ? -1 : og5.a[bf5Var.ordinal()];
        if (i6 != 1) {
            int i7 = 2;
            if (i6 != 2) {
                i7 = 3;
                if (i6 != 3) {
                    i7 = 4;
                    if (i6 != 4) {
                        i2 = 1;
                    }
                }
            }
            i2 = i7;
        } else {
            i2 = 1;
        }
        cd cdVar = ef1Var;
        ag1 ag1Var = new ag1(f51Var, null, cdVarB, vi4VarU, i2, af5Var, (wi4) yhVar.b, ki7Var, et7Var, (pf1) yhVar.g, null);
        List list = af5Var.F;
        list.getClass();
        yh yhVarB = yh.b(yhVar, ag1Var, list);
        oc7 oc7Var = (oc7) yhVarB.h;
        sf5 sf5VarW = l70.w(af5Var, ki7Var);
        so3 so3VarZ = (sf5VarW == null || (vn3VarG = oc7Var.g(sf5VarW)) == null) ? null : hl0.z(ag1Var, vn3VarG, cdVar);
        f51 f51Var2 = (f51) yhVar.c;
        if4 if4Var = f51Var2 instanceof if4 ? (if4) f51Var2 : null;
        so3 so3VarN = if4Var != null ? if4Var.N() : null;
        List listC = l70.c(af5Var, ki7Var);
        ArrayList arrayList = new ArrayList();
        int i8 = 0;
        for (Object obj : listC) {
            int i9 = i8 + 1;
            if (i8 < 0) {
                hl0.c0();
                throw null;
            }
            so3 so3VarT = hl0.t(ag1Var, oc7Var.g((sf5) obj), null, bdVar, i8);
            if (so3VarT != null) {
                arrayList.add(so3VarT);
            }
            i8 = i9;
        }
        List listB1 = gl0.b1(((Map) oc7Var.h).values());
        ea4 ea4Var = (ea4) yhVarB.i;
        List list2 = af5Var.M;
        list2.getClass();
        ag1Var.x1(so3VarZ, so3VarN, arrayList, listB1, ea4Var.g(list2, af5Var, 1), oc7Var.g(l70.C(af5Var, ki7Var)), vo4.m((cf5) ya2.e.c(i4)), q40.k((gg5) ya2.d.c(i4)), er1.x);
        ag1Var.K = ya2.q.d(i4).booleanValue();
        ag1Var.L = ya2.r.d(i4).booleanValue();
        ag1Var.M = ya2.u.d(i4).booleanValue();
        ag1Var.N = ya2.s.d(i4).booleanValue();
        ag1Var.O = ya2.t.d(i4).booleanValue();
        ag1Var.S = ya2.v.d(i4).booleanValue();
        ag1Var.P = ya2.w.d(i4).booleanValue();
        ag1Var.T = !ya2.x.d(i4).booleanValue();
        ((wo4) ((df1) yhVar.a).m).getClass();
        return ag1Var;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0346 */
    /* JADX WARN: Code duplicated, block: B:102:0x0349 */
    /* JADX WARN: Code duplicated, block: B:103:0x034e */
    /* JADX WARN: Code duplicated, block: B:106:0x0353 */
    /* JADX WARN: Code duplicated, block: B:111:0x01fa */
    /* JADX WARN: Code duplicated, block: B:39:0x014f */
    /* JADX WARN: Code duplicated, block: B:45:0x0174 */
    /* JADX WARN: Code duplicated, block: B:48:0x0196 */
    /* JADX WARN: Code duplicated, block: B:49:0x0199 */
    /* JADX WARN: Code duplicated, block: B:51:0x019c */
    /* JADX WARN: Code duplicated, block: B:52:0x01a4 */
    /* JADX WARN: Code duplicated, block: B:58:0x01b9 */
    /* JADX WARN: Code duplicated, block: B:62:0x01d4 */
    /* JADX WARN: Code duplicated, block: B:64:0x01dc */
    /* JADX WARN: Code duplicated, block: B:69:0x022d */
    /* JADX WARN: Code duplicated, block: B:71:0x0234 */
    /* JADX WARN: Code duplicated, block: B:72:0x0237 */
    /* JADX WARN: Code duplicated, block: B:75:0x025c */
    /* JADX WARN: Code duplicated, block: B:76:0x0282 */
    /* JADX WARN: Code duplicated, block: B:78:0x0292 */
    /* JADX WARN: Code duplicated, block: B:81:0x02a1 */
    /* JADX WARN: Code duplicated, block: B:83:0x02a8 */
    /* JADX WARN: Code duplicated, block: B:86:0x02cf */
    /* JADX WARN: Code duplicated, block: B:88:0x0312 */
    /* JADX WARN: Code duplicated, block: B:89:0x0316 */
    /* JADX WARN: Code duplicated, block: B:91:0x031a */
    /* JADX WARN: Code duplicated, block: B:92:0x0322 */
    /* JADX WARN: Code duplicated, block: B:95:0x0330 */
    /* JADX WARN: Code duplicated, block: B:96:0x033a */
    /* JADX WARN: Code duplicated, block: B:99:0x0343 */
    public final zf1 f(if5 if5Var, boolean z) {
        int i;
        cd cdVarB;
        zf1 zf1Var;
        int i2;
        yh yhVarB;
        oc7 oc7Var;
        boolean zBooleanValue;
        int i3;
        boolean z2;
        ea4 ea4Var;
        cd ef1Var;
        f51 f51Var;
        if4 if4Var;
        so3 so3VarN;
        sf5 sf5VarX;
        so3 so3VarZ;
        ArrayList arrayList;
        Iterator it;
        int i4;
        ea4 ea4Var2;
        int i5;
        boolean z3;
        wa2 wa2Var;
        wa2 wa2Var2;
        int iB;
        ck4 ck4Var;
        zf1 zf1Var2;
        ud5 ud5VarU;
        zf1 zf1Var3;
        yd5 yd5VarV;
        boolean z4;
        f51 f51Var2;
        if4 if4Var2;
        wh0 wh0VarQ;
        boolean zBooleanValue2;
        boolean zBooleanValue3;
        boolean zBooleanValue4;
        cd cdVarB2;
        yd5 yd5Var;
        bs7 bs7Var;
        int i6;
        boolean zBooleanValue5;
        boolean zBooleanValue6;
        boolean zBooleanValue7;
        cd cdVarB3;
        Object next;
        int i7;
        vn3 vn3VarG;
        int i8;
        bd bdVar = pr2.y;
        yh yhVar = this.a;
        wi4 wi4Var = (wi4) yhVar.b;
        ki7 ki7Var = (ki7) yhVar.d;
        if5Var.getClass();
        if ((if5Var.z & 1) == 1) {
            i = if5Var.A;
        } else {
            int i9 = if5Var.B;
            i = ((i9 >> 8) << 6) + (i9 & 63);
        }
        if (z) {
            List<he5> list = if5Var.R;
            list.getClass();
            ArrayList arrayList2 = new ArrayList(il0.j0(list, 10));
            for (he5 he5Var : list) {
                he5Var.getClass();
                arrayList2.add(this.b.A0(he5Var, wi4Var));
            }
            cdVarB = arrayList2.isEmpty() ? bdVar : new ed(0, arrayList2);
        } else {
            cdVarB = null;
        }
        f51 f51Var3 = (f51) yhVar.c;
        int i10 = 2;
        if (cdVarB == null) {
            cdVarB = b(if5Var, i, 2);
        }
        ze4 ze4VarM = vo4.m((cf5) ya2.e.c(i));
        bf1 bf1VarK = q40.k((gg5) ya2.d.c(i));
        boolean zBooleanValue8 = ya2.y.d(i).booleanValue();
        vi4 vi4VarU = yh7.u(wi4Var, if5Var.C);
        bf5 bf5Var = (bf5) ya2.p.c(i);
        int i11 = bf5Var == null ? -1 : og5.a[bf5Var.ordinal()];
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 != 3) {
                    i10 = 4;
                    if (i11 != 4) {
                    }
                } else {
                    i10 = 3;
                }
            }
            i2 = i;
            zf1Var = new zf1(f51Var3, null, cdVarB, ze4VarM, bf1VarK, zBooleanValue8, vi4VarU, i10, ya2.C.d(i).booleanValue(), ya2.B.d(i).booleanValue(), ya2.E.d(i).booleanValue(), ya2.F.d(i).booleanValue(), ya2.G.d(i).booleanValue(), if5Var, (wi4) yhVar.b, ki7Var, (et7) yhVar.e, (pf1) yhVar.g);
            List list2 = if5Var.F;
            list2.getClass();
            yhVarB = yh.b(yhVar, zf1Var, list2);
            oc7Var = (oc7) yhVarB.h;
            zBooleanValue = ya2.z.d(i2).booleanValue();
            if (zBooleanValue) {
                i8 = if5Var.z;
                if ((i8 & 32) == 32 || (i8 & 64) == 64) {
                    i3 = 3;
                    z2 = true;
                    ea4Var = this;
                    ef1Var = new ef1((iw3) ((df1) yhVar.a).a, new ba4(ea4Var, if5Var, 3, 1));
                } else {
                    i3 = 3;
                    z2 = true;
                    ea4Var = this;
                    ef1Var = bdVar;
                }
            } else {
                i3 = 3;
                z2 = true;
                ea4Var = this;
                ef1Var = bdVar;
            }
            vn3 vn3VarG2 = oc7Var.g(l70.D(if5Var, ki7Var));
            List listB1 = gl0.b1(((Map) oc7Var.h).values());
            f51Var = (f51) yhVar.c;
            if (f51Var instanceof if4) {
                if4Var = (if4) f51Var;
            } else {
                if4Var = null;
            }
            if (if4Var != null) {
                so3VarN = if4Var.N();
            } else {
                so3VarN = null;
            }
            sf5VarX = l70.x(if5Var, ki7Var);
            if (sf5VarX != null || (vn3VarG = oc7Var.g(sf5VarX)) == null) {
                so3VarZ = null;
            } else {
                so3VarZ = hl0.z(zf1Var, vn3VarG, ef1Var);
            }
            List listD = l70.d(if5Var, ki7Var);
            arrayList = new ArrayList(il0.j0(listD, 10));
            it = listD.iterator();
            i4 = 0;
            while (it.hasNext()) {
                next = it.next();
                i7 = i4 + 1;
                if (i4 >= 0) {
                    hl0.c0();
                    throw null;
                }
                arrayList.add(hl0.t(zf1Var, oc7Var.g((sf5) next), null, bdVar, i4));
                it = it;
                i4 = i7;
                i3 = 3;
                oc7Var = oc7Var;
            }
            ea4Var2 = ea4Var;
            i5 = i3;
            z3 = z2;
            zf1Var.q1(vn3VarG2, listB1, so3VarN, so3VarZ, arrayList);
            boolean zBooleanValue9 = ya2.c.d(i2).booleanValue();
            wa2Var = ya2.d;
            gg5 gg5Var = (gg5) wa2Var.c(i2);
            wa2Var2 = ya2.e;
            iB = ya2.b(zBooleanValue9, gg5Var, (cf5) wa2Var2.c(i2));
            ck4Var = dt6.l;
            if (zBooleanValue) {
                if ((if5Var.z & CppType.NULLABLE) == 256) {
                    i6 = if5Var.N;
                } else {
                    i6 = iB;
                }
                zBooleanValue5 = ya2.K.d(i6).booleanValue();
                zBooleanValue6 = ya2.L.d(i6).booleanValue();
                zBooleanValue7 = ya2.M.d(i6).booleanValue();
                cdVarB3 = ea4Var2.b(if5Var, i6, i5);
                if (zBooleanValue5) {
                    ud5 ud5Var = new ud5(zf1Var, cdVarB3, vo4.m((cf5) wa2Var2.c(i6)), q40.k((gg5) wa2Var.c(i6)), !zBooleanValue5, zBooleanValue6, zBooleanValue7, zf1Var.k(), null, ck4Var);
                    zf1Var2 = zf1Var;
                    ud5VarU = ud5Var;
                } else {
                    zf1Var2 = zf1Var;
                    ud5VarU = hl0.u(zf1Var2, cdVarB3);
                }
                ud5VarU.m1(zf1Var2.getReturnType());
            } else {
                zf1Var2 = zf1Var;
                ud5VarU = null;
            }
            if (ya2.A.d(i2).booleanValue()) {
                if ((if5Var.z & CppType.USES_BUFFER) == 512) {
                    iB = if5Var.O;
                }
                zBooleanValue2 = ya2.K.d(iB).booleanValue();
                zBooleanValue3 = ya2.L.d(iB).booleanValue();
                zBooleanValue4 = ya2.M.d(iB).booleanValue();
                cdVarB2 = ea4Var2.b(if5Var, iB, 4);
                if (zBooleanValue2) {
                    zf1 zf1Var4 = zf1Var2;
                    yd5Var = new yd5(zf1Var4, cdVarB2, vo4.m((cf5) wa2Var2.c(iB)), q40.k((gg5) wa2Var.c(iB)), !zBooleanValue2, zBooleanValue3, zBooleanValue4, zf1Var2.k(), null, ck4Var);
                    zf1Var3 = zf1Var4;
                    bs7Var = (bs7) gl0.R0(((ea4) yh.b(yhVarB, yd5Var, dr1.x).i).g(hl0.S(if5Var.M), if5Var, 4));
                    if (bs7Var != null) {
                        yd5.u0(6);
                        throw null;
                    }
                    yd5Var.K = bs7Var;
                    yd5VarV = yd5Var;
                } else {
                    zf1Var3 = zf1Var2;
                    yd5VarV = hl0.v(zf1Var3, cdVarB2);
                }
            } else {
                zf1Var3 = zf1Var2;
                yd5VarV = null;
            }
            if (ya2.D.d(i2).booleanValue()) {
                z4 = false;
                zf1Var3.o1(null, new aa4(ea4Var2, if5Var, zf1Var3, 0));
            } else {
                z4 = false;
            }
            f51Var2 = (f51) yhVar.c;
            if (f51Var2 instanceof if4) {
                if4Var2 = (if4) f51Var2;
            } else {
                if4Var2 = null;
            }
            if (if4Var2 != null) {
                wh0VarQ = if4Var2.q();
            } else {
                wh0VarQ = null;
            }
            if (wh0VarQ == wh0.B) {
                zf1Var3.o1(null, new aa4(ea4Var2, if5Var, zf1Var3, z3 ? 1 : 0));
            }
            zf1Var3.n1(ud5VarU, yd5VarV, new k32(ea4Var2.c(if5Var, z4)), new k32(ea4Var2.c(if5Var, z3)));
            return zf1Var3;
        }
        i10 = 1;
        i2 = i;
        zf1Var = new zf1(f51Var3, null, cdVarB, ze4VarM, bf1VarK, zBooleanValue8, vi4VarU, i10, ya2.C.d(i).booleanValue(), ya2.B.d(i).booleanValue(), ya2.E.d(i).booleanValue(), ya2.F.d(i).booleanValue(), ya2.G.d(i).booleanValue(), if5Var, (wi4) yhVar.b, ki7Var, (et7) yhVar.e, (pf1) yhVar.g);
        List list3 = if5Var.F;
        list3.getClass();
        yhVarB = yh.b(yhVar, zf1Var, list3);
        oc7Var = (oc7) yhVarB.h;
        zBooleanValue = ya2.z.d(i2).booleanValue();
        if (zBooleanValue) {
            i8 = if5Var.z;
            if ((i8 & 32) == 32) {
                i3 = 3;
                z2 = true;
                ea4Var = this;
                ef1Var = bdVar;
            }
            i3 = 3;
            z2 = true;
            ea4Var = this;
            ef1Var = new ef1((iw3) ((df1) yhVar.a).a, new ba4(ea4Var, if5Var, 3, 1));
        } else {
            i3 = 3;
            z2 = true;
            ea4Var = this;
            ef1Var = bdVar;
        }
        vn3 vn3VarG3 = oc7Var.g(l70.D(if5Var, ki7Var));
        List listB2 = gl0.b1(((Map) oc7Var.h).values());
        f51Var = (f51) yhVar.c;
        if (f51Var instanceof if4) {
            if4Var = (if4) f51Var;
        } else {
            if4Var = null;
        }
        if (if4Var != null) {
            so3VarN = if4Var.N();
        } else {
            so3VarN = null;
        }
        sf5VarX = l70.x(if5Var, ki7Var);
        if (sf5VarX != null) {
            so3VarZ = null;
        } else {
            so3VarZ = null;
        }
        List listD2 = l70.d(if5Var, ki7Var);
        arrayList = new ArrayList(il0.j0(listD2, 10));
        it = listD2.iterator();
        i4 = 0;
        while (it.hasNext()) {
            next = it.next();
            i7 = i4 + 1;
            if (i4 >= 0) {
                hl0.c0();
                throw null;
            }
            arrayList.add(hl0.t(zf1Var, oc7Var.g((sf5) next), null, bdVar, i4));
            it = it;
            i4 = i7;
            i3 = 3;
            oc7Var = oc7Var;
        }
        ea4Var2 = ea4Var;
        i5 = i3;
        z3 = z2;
        zf1Var.q1(vn3VarG3, listB2, so3VarN, so3VarZ, arrayList);
        boolean zBooleanValue10 = ya2.c.d(i2).booleanValue();
        wa2Var = ya2.d;
        gg5 gg5Var2 = (gg5) wa2Var.c(i2);
        wa2Var2 = ya2.e;
        iB = ya2.b(zBooleanValue10, gg5Var2, (cf5) wa2Var2.c(i2));
        ck4Var = dt6.l;
        if (zBooleanValue) {
            if ((if5Var.z & CppType.NULLABLE) == 256) {
                i6 = if5Var.N;
            } else {
                i6 = iB;
            }
            zBooleanValue5 = ya2.K.d(i6).booleanValue();
            zBooleanValue6 = ya2.L.d(i6).booleanValue();
            zBooleanValue7 = ya2.M.d(i6).booleanValue();
            cdVarB3 = ea4Var2.b(if5Var, i6, i5);
            if (zBooleanValue5) {
                ud5 ud5Var2 = new ud5(zf1Var, cdVarB3, vo4.m((cf5) wa2Var2.c(i6)), q40.k((gg5) wa2Var.c(i6)), !zBooleanValue5, zBooleanValue6, zBooleanValue7, zf1Var.k(), null, ck4Var);
                zf1Var2 = zf1Var;
                ud5VarU = ud5Var2;
            } else {
                zf1Var2 = zf1Var;
                ud5VarU = hl0.u(zf1Var2, cdVarB3);
            }
            ud5VarU.m1(zf1Var2.getReturnType());
        } else {
            zf1Var2 = zf1Var;
            ud5VarU = null;
        }
        if (ya2.A.d(i2).booleanValue()) {
            if ((if5Var.z & CppType.USES_BUFFER) == 512) {
                iB = if5Var.O;
            }
            zBooleanValue2 = ya2.K.d(iB).booleanValue();
            zBooleanValue3 = ya2.L.d(iB).booleanValue();
            zBooleanValue4 = ya2.M.d(iB).booleanValue();
            cdVarB2 = ea4Var2.b(if5Var, iB, 4);
            if (zBooleanValue2) {
                zf1 zf1Var5 = zf1Var2;
                yd5Var = new yd5(zf1Var5, cdVarB2, vo4.m((cf5) wa2Var2.c(iB)), q40.k((gg5) wa2Var.c(iB)), !zBooleanValue2, zBooleanValue3, zBooleanValue4, zf1Var2.k(), null, ck4Var);
                zf1Var3 = zf1Var5;
                bs7Var = (bs7) gl0.R0(((ea4) yh.b(yhVarB, yd5Var, dr1.x).i).g(hl0.S(if5Var.M), if5Var, 4));
                if (bs7Var != null) {
                    yd5.u0(6);
                    throw null;
                }
                yd5Var.K = bs7Var;
                yd5VarV = yd5Var;
            } else {
                zf1Var3 = zf1Var2;
                yd5VarV = hl0.v(zf1Var3, cdVarB2);
            }
        } else {
            zf1Var3 = zf1Var2;
            yd5VarV = null;
        }
        if (ya2.D.d(i2).booleanValue()) {
            z4 = false;
            zf1Var3.o1(null, new aa4(ea4Var2, if5Var, zf1Var3, 0));
        } else {
            z4 = false;
        }
        f51Var2 = (f51) yhVar.c;
        if (f51Var2 instanceof if4) {
            if4Var2 = (if4) f51Var2;
        } else {
            if4Var2 = null;
        }
        if (if4Var2 != null) {
            wh0VarQ = if4Var2.q();
        } else {
            wh0VarQ = null;
        }
        if (wh0VarQ == wh0.B) {
            zf1Var3.o1(null, new aa4(ea4Var2, if5Var, zf1Var3, z3 ? 1 : 0));
        }
        zf1Var3.n1(ud5VarU, yd5VarV, new k32(ea4Var2.c(if5Var, z4)), new k32(ea4Var2.c(if5Var, z3)));
        return zf1Var3;
    }

    public final List g(List list, ul2 ul2Var, int i) {
        int i2;
        cd hp4Var;
        ea4 ea4Var = this;
        yh yhVar = ea4Var.a;
        ki7 ki7Var = (ki7) yhVar.d;
        oc7 oc7Var = (oc7) yhVar.h;
        f51 f51Var = (f51) yhVar.c;
        f51Var.getClass();
        db0 db0Var = (db0) f51Var;
        f51 f51VarH = db0Var.h();
        f51VarH.getClass();
        jg5 jg5VarA = ea4Var.a(f51VarH);
        ArrayList arrayList = new ArrayList(il0.j0(list, 10));
        int i3 = 0;
        for (Object obj : list) {
            int i4 = i3 + 1;
            vn3 vn3VarG = null;
            if (i3 < 0) {
                hl0.c0();
                throw null;
            }
            ag5 ag5Var = (ag5) obj;
            int i5 = (ag5Var.z & 1) == 1 ? ag5Var.A : 0;
            if (jg5VarA == null || !ya2.c.d(i5).booleanValue()) {
                i2 = i3;
                hp4Var = pr2.y;
            } else {
                i2 = i3;
                hp4Var = new hp4((iw3) ((df1) yhVar.a).a, new da4(ea4Var, jg5VarA, ul2Var, i, i2, ag5Var));
            }
            vi4 vi4VarU = yh7.u((wi4) yhVar.b, ag5Var.B);
            vn3 vn3VarG2 = oc7Var.g(l70.N(ag5Var, ki7Var));
            boolean zBooleanValue = ya2.H.d(i5).booleanValue();
            boolean zBooleanValue2 = ya2.I.d(i5).booleanValue();
            boolean zBooleanValue3 = ya2.J.d(i5).booleanValue();
            int i6 = ag5Var.z;
            sf5 sf5VarB = (i6 & 16) == 16 ? ag5Var.E : (i6 & 32) == 32 ? ki7Var.b(ag5Var.F) : null;
            if (sf5VarB != null) {
                vn3VarG = oc7Var.g(sf5VarB);
            }
            ArrayList arrayList2 = arrayList;
            arrayList2.add(new bs7(db0Var, null, i2, hp4Var, vi4VarU, vn3VarG2, zBooleanValue, zBooleanValue2, zBooleanValue3, vn3VarG, dt6.l));
            arrayList = arrayList2;
            i3 = i4;
            ea4Var = this;
        }
        return gl0.b1(arrayList);
    }
}
