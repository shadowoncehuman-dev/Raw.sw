package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class dc8 {
    public final ArrayList a = new ArrayList();
    public final /* synthetic */ int b;

    public dc8(int i) {
        this.b = i;
    }

    public static tb8 c(fk6 fk6Var, List list) {
        vc8 vc8Var = vc8.y;
        oc8.H("FN", 2, list);
        vb8 vb8VarE = ((ca7) fk6Var.y).e(fk6Var, (vb8) list.get(0));
        vb8 vb8VarE2 = ((ca7) fk6Var.y).e(fk6Var, (vb8) list.get(1));
        if (!(vb8VarE2 instanceof wa8)) {
            p70.s(dr0.i("FN requires an ArrayValue of parameter names found ", vb8VarE2.getClass().getCanonicalName()));
            return null;
        }
        List listL = ((wa8) vb8VarE2).l();
        List arrayList = new ArrayList();
        if (list.size() > 2) {
            arrayList = list.subList(2, list.size());
        }
        return new tb8(vb8VarE.j(), (ArrayList) listL, arrayList, fk6Var);
    }

    public static boolean d(vb8 vb8Var, vb8 vb8Var2) {
        if (vb8Var instanceof nb8) {
            vb8Var = new ac8(vb8Var.j());
        }
        if (vb8Var2 instanceof nb8) {
            vb8Var2 = new ac8(vb8Var2.j());
        }
        if ((vb8Var instanceof ac8) && (vb8Var2 instanceof ac8)) {
            return ((ac8) vb8Var).x.compareTo(((ac8) vb8Var2).x) < 0;
        }
        double dDoubleValue = vb8Var.g().doubleValue();
        double dDoubleValue2 = vb8Var2.g().doubleValue();
        return (Double.isNaN(dDoubleValue) || Double.isNaN(dDoubleValue2) || (dDoubleValue == 0.0d && dDoubleValue2 == 0.0d) || ((dDoubleValue == 0.0d && dDoubleValue2 == 0.0d) || Double.compare(dDoubleValue, dDoubleValue2) >= 0)) ? false : true;
    }

    public static vb8 e(tc8 tc8Var, vb8 vb8Var, vb8 vb8Var2) {
        if (vb8Var instanceof Iterable) {
            return g(tc8Var, ((Iterable) vb8Var).iterator(), vb8Var2);
        }
        p70.s("Non-iterable type in for...of loop.");
        return null;
    }

    public static boolean f(vb8 vb8Var, vb8 vb8Var2) {
        if (vb8Var.getClass().equals(vb8Var2.getClass())) {
            if ((vb8Var instanceof bc8) || (vb8Var instanceof sb8)) {
                return true;
            }
            if (vb8Var instanceof gb8) {
                return (Double.isNaN(vb8Var.g().doubleValue()) || Double.isNaN(vb8Var2.g().doubleValue()) || vb8Var.g().doubleValue() != vb8Var2.g().doubleValue()) ? false : true;
            }
            if (vb8Var instanceof ac8) {
                return vb8Var.j().equals(vb8Var2.j());
            }
            if (vb8Var instanceof ab8) {
                return vb8Var.b().equals(vb8Var2.b());
            }
            return vb8Var == vb8Var2;
        }
        if (((vb8Var instanceof bc8) || (vb8Var instanceof sb8)) && ((vb8Var2 instanceof bc8) || (vb8Var2 instanceof sb8))) {
            return true;
        }
        boolean z = vb8Var instanceof gb8;
        if (z && (vb8Var2 instanceof ac8)) {
            return f(vb8Var, new gb8(vb8Var2.g()));
        }
        boolean z2 = vb8Var instanceof ac8;
        if (z2 && (vb8Var2 instanceof gb8)) {
            return f(new gb8(vb8Var.g()), vb8Var2);
        }
        if (vb8Var instanceof ab8) {
            return f(new gb8(vb8Var.g()), vb8Var2);
        }
        if (vb8Var2 instanceof ab8) {
            return f(vb8Var, new gb8(vb8Var2.g()));
        }
        if ((z2 || z) && (vb8Var2 instanceof nb8)) {
            return f(vb8Var, new ac8(vb8Var2.j()));
        }
        if ((vb8Var instanceof nb8) && ((vb8Var2 instanceof ac8) || (vb8Var2 instanceof gb8))) {
            return f(new ac8(vb8Var.j()), vb8Var2);
        }
        return false;
    }

    public static vb8 g(tc8 tc8Var, Iterator it, vb8 vb8Var) {
        if (it != null) {
            while (it.hasNext()) {
                vb8 vb8VarW = tc8Var.n((vb8) it.next()).W((wa8) vb8Var);
                if (vb8VarW instanceof eb8) {
                    eb8 eb8Var = (eb8) vb8VarW;
                    String str = eb8Var.y;
                    if ("break".equals(str)) {
                        return vb8.p;
                    }
                    if ("return".equals(str)) {
                        return eb8Var;
                    }
                }
            }
        }
        return vb8.p;
    }

    public static boolean h(vb8 vb8Var, vb8 vb8Var2) {
        if (vb8Var instanceof nb8) {
            vb8Var = new ac8(vb8Var.j());
        }
        if (vb8Var2 instanceof nb8) {
            vb8Var2 = new ac8(vb8Var2.j());
        }
        return (((vb8Var instanceof ac8) && (vb8Var2 instanceof ac8)) || !(Double.isNaN(vb8Var.g().doubleValue()) || Double.isNaN(vb8Var2.g().doubleValue()))) && !d(vb8Var2, vb8Var);
    }

    /* JADX WARN: Code duplicated, block: B:400:0x0bb6 */
    /* JADX WARN: Code duplicated, block: B:564:? */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v315 */
    /* JADX WARN: Type inference failed for: r10v320 */
    /* JADX WARN: Type inference failed for: r10v340, types: [wa8] */
    /* JADX WARN: Type inference failed for: r10v347, types: [pb8] */
    /* JADX WARN: Type inference failed for: r10v382 */
    /* JADX WARN: Type inference failed for: r10v383 */
    /* JADX WARN: Type inference failed for: r12v0, types: [fk6, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v54, types: [vb8] */
    public final vb8 a(String str, fk6 fk6Var, ArrayList arrayList) {
        boolean zF;
        boolean zF2;
        vb8 vb8Var;
        vb8 vb8VarW;
        bc8 bc8Var;
        eb8 eb8Var;
        vb8 ac8Var;
        ?? wa8Var;
        String str2;
        int i = 0;
        switch (this.b) {
            case 0:
                vc8 vc8Var = vc8.y;
                switch (oc8.K(str).ordinal()) {
                    case 4:
                        oc8.G("BITWISE_AND", 2, arrayList);
                        return new gb8(Double.valueOf(oc8.M(((ca7) ((fk6) fk6Var).y).e(fk6Var, (vb8) arrayList.get(0)).g().doubleValue()) & oc8.M(((ca7) ((fk6) fk6Var).y).e(fk6Var, (vb8) arrayList.get(1)).g().doubleValue())));
                    case 5:
                        oc8.G("BITWISE_LEFT_SHIFT", 2, arrayList);
                        return new gb8(Double.valueOf(oc8.M(((ca7) ((fk6) fk6Var).y).e(fk6Var, (vb8) arrayList.get(0)).g().doubleValue()) << ((int) (((long) oc8.M(((ca7) ((fk6) fk6Var).y).e(fk6Var, (vb8) arrayList.get(1)).g().doubleValue())) & 31))));
                    case 6:
                        oc8.G("BITWISE_NOT", 1, arrayList);
                        return new gb8(Double.valueOf(~oc8.M(((ca7) ((fk6) fk6Var).y).e(fk6Var, (vb8) arrayList.get(0)).g().doubleValue())));
                    case 7:
                        oc8.G("BITWISE_OR", 2, arrayList);
                        return new gb8(Double.valueOf(oc8.M(((ca7) ((fk6) fk6Var).y).e(fk6Var, (vb8) arrayList.get(0)).g().doubleValue()) | oc8.M(((ca7) ((fk6) fk6Var).y).e(fk6Var, (vb8) arrayList.get(1)).g().doubleValue())));
                    case 8:
                        oc8.G("BITWISE_RIGHT_SHIFT", 2, arrayList);
                        return new gb8(Double.valueOf(oc8.M(((ca7) ((fk6) fk6Var).y).e(fk6Var, (vb8) arrayList.get(0)).g().doubleValue()) >> ((int) (((long) oc8.M(((ca7) ((fk6) fk6Var).y).e(fk6Var, (vb8) arrayList.get(1)).g().doubleValue())) & 31))));
                    case 9:
                        oc8.G("BITWISE_UNSIGNED_RIGHT_SHIFT", 2, arrayList);
                        return new gb8(Double.valueOf((((long) oc8.M(((ca7) ((fk6) fk6Var).y).e(fk6Var, (vb8) arrayList.get(0)).g().doubleValue())) & 4294967295L) >>> ((int) (((long) oc8.M(((ca7) ((fk6) fk6Var).y).e(fk6Var, (vb8) arrayList.get(1)).g().doubleValue())) & 31))));
                    case 10:
                        oc8.G("BITWISE_XOR", 2, arrayList);
                        return new gb8(Double.valueOf(oc8.M(((ca7) ((fk6) fk6Var).y).e(fk6Var, (vb8) arrayList.get(0)).g().doubleValue()) ^ oc8.M(((ca7) ((fk6) fk6Var).y).e(fk6Var, (vb8) arrayList.get(1)).g().doubleValue())));
                    default:
                        b(str);
                        throw null;
                }
            case 1:
                oc8.G(oc8.K(str).name(), 2, arrayList);
                vb8 vb8VarE = ((ca7) ((fk6) fk6Var).y).e(fk6Var, (vb8) arrayList.get(0));
                vb8 vb8VarE2 = ((ca7) ((fk6) fk6Var).y).e(fk6Var, (vb8) arrayList.get(1));
                int iOrdinal = oc8.K(str).ordinal();
                if (iOrdinal != 23) {
                    if (iOrdinal == 48) {
                        zF2 = f(vb8VarE, vb8VarE2);
                    } else if (iOrdinal == 42) {
                        zF = d(vb8VarE, vb8VarE2);
                    } else if (iOrdinal != 43) {
                        switch (iOrdinal) {
                            case 37:
                                zF = d(vb8VarE2, vb8VarE);
                                break;
                            case 38:
                                zF = h(vb8VarE2, vb8VarE);
                                break;
                            case 39:
                                zF = oc8.L(vb8VarE, vb8VarE2);
                                break;
                            case 40:
                                zF2 = oc8.L(vb8VarE, vb8VarE2);
                                break;
                            default:
                                b(str);
                                throw null;
                        }
                    } else {
                        zF = h(vb8VarE, vb8VarE2);
                    }
                    zF = !zF2;
                } else {
                    zF = f(vb8VarE, vb8VarE2);
                }
                return zF ? vb8.u : vb8.v;
            case 2:
                vc8 vc8Var2 = vc8.y;
                int iOrdinal2 = oc8.K(str).ordinal();
                if (iOrdinal2 == 2) {
                    oc8.G("APPLY", 3, arrayList);
                    vb8 vb8Var2 = (vb8) arrayList.get(0);
                    ca7 ca7Var = (ca7) ((fk6) fk6Var).y;
                    ca7 ca7Var2 = (ca7) ((fk6) fk6Var).y;
                    vb8 vb8VarE3 = ca7Var.e(fk6Var, vb8Var2);
                    String strJ = ca7Var2.e(fk6Var, (vb8) arrayList.get(1)).j();
                    vb8 vb8VarE4 = ca7Var2.e(fk6Var, (vb8) arrayList.get(2));
                    if (!(vb8VarE4 instanceof wa8)) {
                        p70.s(dr0.i("Function arguments for Apply are not a list found ", vb8VarE4.getClass().getCanonicalName()));
                        return null;
                    }
                    if (!strJ.isEmpty()) {
                        return vb8VarE3.h(strJ, fk6Var, (ArrayList) ((wa8) vb8VarE4).l());
                    }
                    p70.s("Function name for apply is undefined");
                    return null;
                }
                if (iOrdinal2 == 15) {
                    oc8.G("BREAK", 0, arrayList);
                    return vb8.r;
                }
                if (iOrdinal2 == 25) {
                    return c(fk6Var, arrayList);
                }
                if (iOrdinal2 == 41) {
                    oc8.H("IF", 2, arrayList);
                    vb8 vb8Var3 = (vb8) arrayList.get(0);
                    ca7 ca7Var3 = (ca7) ((fk6) fk6Var).y;
                    ca7 ca7Var4 = (ca7) ((fk6) fk6Var).y;
                    vb8 vb8VarE5 = ca7Var3.e(fk6Var, vb8Var3);
                    vb8 vb8VarE6 = ca7Var4.e(fk6Var, (vb8) arrayList.get(1));
                    vb8 vb8VarE7 = arrayList.size() > 2 ? ca7Var4.e(fk6Var, (vb8) arrayList.get(2)) : null;
                    bc8 bc8Var2 = vb8.p;
                    if (!vb8VarE5.b().booleanValue()) {
                        if (vb8VarE7 != null) {
                            vb8VarW = fk6Var.W((wa8) vb8VarE7);
                        } else {
                            vb8Var = bc8Var2;
                        }
                        if (true != (vb8Var instanceof eb8)) {
                            return bc8Var2;
                        }
                        return vb8Var;
                    }
                    vb8VarW = fk6Var.W((wa8) vb8VarE6);
                    vb8Var = vb8VarW;
                    if (true != (vb8Var instanceof eb8)) {
                        return bc8Var2;
                    }
                    return vb8Var;
                }
                if (iOrdinal2 == 54) {
                    return new wa8(arrayList);
                }
                if (iOrdinal2 == 57) {
                    if (arrayList.isEmpty()) {
                        return vb8.t;
                    }
                    oc8.G("RETURN", 1, arrayList);
                    return new eb8("return", ((ca7) ((fk6) fk6Var).y).e(fk6Var, (vb8) arrayList.get(0)));
                }
                if (iOrdinal2 != 19) {
                    if (iOrdinal2 == 20) {
                        oc8.H("DEFINE_FUNCTION", 2, arrayList);
                        tb8 tb8VarC = c(fk6Var, arrayList);
                        String str3 = ((jb8) tb8VarC).x;
                        if (str3 == null) {
                            fk6Var.Z("", tb8VarC);
                            return tb8VarC;
                        }
                        fk6Var.Z(str3, tb8VarC);
                        return tb8VarC;
                    }
                    if (iOrdinal2 == 60) {
                        oc8.G("SWITCH", 3, arrayList);
                        vb8 vb8Var4 = (vb8) arrayList.get(0);
                        ca7 ca7Var5 = (ca7) ((fk6) fk6Var).y;
                        ca7 ca7Var6 = (ca7) ((fk6) fk6Var).y;
                        vb8 vb8VarE8 = ca7Var5.e(fk6Var, vb8Var4);
                        vb8 vb8VarE9 = ca7Var6.e(fk6Var, (vb8) arrayList.get(1));
                        vb8 vb8VarE10 = ca7Var6.e(fk6Var, (vb8) arrayList.get(2));
                        if (!(vb8VarE9 instanceof wa8)) {
                            p70.s("Malformed SWITCH statement, cases are not a list");
                            return null;
                        }
                        if (!(vb8VarE10 instanceof wa8)) {
                            p70.s("Malformed SWITCH statement, case statements are not a list");
                            return null;
                        }
                        wa8 wa8Var2 = (wa8) vb8VarE9;
                        wa8 wa8Var3 = (wa8) vb8VarE10;
                        boolean z = false;
                        for (int i2 = 0; i2 < wa8Var2.n(); i2++) {
                            if (z || vb8VarE8.equals(ca7Var6.e(fk6Var, wa8Var2.o(i2)))) {
                                vb8 vb8VarE11 = ca7Var6.e(fk6Var, wa8Var3.o(i2));
                                if (vb8VarE11 instanceof eb8) {
                                    return ((eb8) vb8VarE11).y.equals("break") ? vb8.p : vb8VarE11;
                                }
                                z = true;
                            } else {
                                z = false;
                            }
                        }
                        if (wa8Var2.n() + 1 == wa8Var3.n()) {
                            vb8 vb8VarE12 = ca7Var6.e(fk6Var, wa8Var3.o(wa8Var2.n()));
                            if (vb8VarE12 instanceof eb8) {
                                String str4 = ((eb8) vb8VarE12).y;
                                if (str4.equals("return") || str4.equals("continue")) {
                                    return vb8VarE12;
                                }
                            }
                        }
                        return vb8.p;
                    }
                    if (iOrdinal2 == 61) {
                        oc8.G("TERNARY", 3, arrayList);
                        vb8 vb8Var5 = (vb8) arrayList.get(0);
                        ca7 ca7Var7 = (ca7) ((fk6) fk6Var).y;
                        ca7 ca7Var8 = (ca7) ((fk6) fk6Var).y;
                        return ca7Var7.e(fk6Var, vb8Var5).b().booleanValue() ? ca7Var8.e(fk6Var, (vb8) arrayList.get(1)) : ca7Var8.e(fk6Var, (vb8) arrayList.get(2));
                    }
                    switch (iOrdinal2) {
                        case 11:
                            return fk6Var.X().W(new wa8(arrayList));
                        case 12:
                            oc8.G("BREAK", 0, arrayList);
                            return vb8.s;
                        case 13:
                            break;
                        default:
                            b(str);
                            throw null;
                    }
                }
                if (arrayList.isEmpty()) {
                    return vb8.p;
                }
                vb8 vb8VarE13 = ((ca7) ((fk6) fk6Var).y).e(fk6Var, (vb8) arrayList.get(0));
                return vb8VarE13 instanceof wa8 ? fk6Var.W((wa8) vb8VarE13) : vb8.p;
            case 3:
                vc8 vc8Var3 = vc8.y;
                int iOrdinal3 = oc8.K(str).ordinal();
                if (iOrdinal3 == 1) {
                    oc8.G("AND", 2, arrayList);
                    vb8 vb8VarE14 = ((ca7) ((fk6) fk6Var).y).e(fk6Var, (vb8) arrayList.get(0));
                    if (vb8VarE14.b().booleanValue()) {
                        return ((ca7) ((fk6) fk6Var).y).e(fk6Var, (vb8) arrayList.get(1));
                    }
                    return vb8VarE14;
                }
                if (iOrdinal3 == 47) {
                    oc8.G("NOT", 1, arrayList);
                    return new ab8(Boolean.valueOf(!((ca7) ((fk6) fk6Var).y).e(fk6Var, (vb8) arrayList.get(0)).b().booleanValue()));
                }
                if (iOrdinal3 != 50) {
                    b(str);
                    throw null;
                }
                oc8.G("OR", 2, arrayList);
                vb8 vb8VarE15 = ((ca7) ((fk6) fk6Var).y).e(fk6Var, (vb8) arrayList.get(0));
                if (vb8VarE15.b().booleanValue()) {
                    return vb8VarE15;
                }
                return ((ca7) ((fk6) fk6Var).y).e(fk6Var, (vb8) arrayList.get(1));
            case 4:
                vc8 vc8Var4 = vc8.y;
                int iOrdinal4 = oc8.K(str).ordinal();
                if (iOrdinal4 == 65) {
                    oc8.G("WHILE", 4, arrayList);
                    vb8 vb8Var6 = (vb8) arrayList.get(0);
                    vb8 vb8Var7 = (vb8) arrayList.get(1);
                    vb8 vb8Var8 = (vb8) arrayList.get(2);
                    vb8 vb8Var9 = (vb8) arrayList.get(3);
                    ca7 ca7Var9 = (ca7) ((fk6) fk6Var).y;
                    ca7 ca7Var10 = (ca7) ((fk6) fk6Var).y;
                    vb8 vb8VarE16 = ca7Var9.e(fk6Var, vb8Var9);
                    if (ca7Var10.e(fk6Var, vb8Var8).b().booleanValue()) {
                        vb8 vb8VarW2 = fk6Var.W((wa8) vb8VarE16);
                        if (vb8VarW2 instanceof eb8) {
                            eb8 eb8Var2 = (eb8) vb8VarW2;
                            String str5 = eb8Var2.y;
                            if ("break".equals(str5)) {
                                return vb8.p;
                            }
                            if ("return".equals(str5)) {
                                return eb8Var2;
                            }
                        }
                    }
                    while (ca7Var10.e(fk6Var, vb8Var6).b().booleanValue()) {
                        vb8 vb8VarW3 = fk6Var.W((wa8) vb8VarE16);
                        if (vb8VarW3 instanceof eb8) {
                            eb8 eb8Var3 = (eb8) vb8VarW3;
                            String str6 = eb8Var3.y;
                            if ("break".equals(str6)) {
                                return vb8.p;
                            }
                            if ("return".equals(str6)) {
                                return eb8Var3;
                            }
                        }
                        fk6Var.V(vb8Var7);
                    }
                    return vb8.p;
                }
                switch (iOrdinal4) {
                    case 26:
                        oc8.G("FOR_IN", 3, arrayList);
                        if (!(arrayList.get(0) instanceof ac8)) {
                            p70.s("Variable name in FOR_IN must be a string");
                            return null;
                        }
                        String strJ2 = ((vb8) arrayList.get(0)).j();
                        vb8 vb8VarE17 = ((ca7) ((fk6) fk6Var).y).e(fk6Var, (vb8) arrayList.get(1));
                        vb8 vb8VarE18 = ((ca7) ((fk6) fk6Var).y).e(fk6Var, (vb8) arrayList.get(2));
                        Iterator itD = vb8VarE17.d();
                        if (itD != null) {
                            while (itD.hasNext()) {
                                fk6Var.a0(strJ2, (vb8) itD.next());
                                vb8 vb8VarW4 = fk6Var.W((wa8) vb8VarE18);
                                if (vb8VarW4 instanceof eb8) {
                                    eb8Var = (eb8) vb8VarW4;
                                    String str7 = eb8Var.y;
                                    if ("break".equals(str7)) {
                                        bc8Var = vb8.p;
                                    } else if ("return".equals(str7)) {
                                        return eb8Var;
                                    }
                                }
                            }
                            bc8Var = vb8.p;
                        } else {
                            bc8Var = vb8.p;
                        }
                        return bc8Var;
                    case 27:
                        oc8.G("FOR_IN_CONST", 3, arrayList);
                        if (arrayList.get(0) instanceof ac8) {
                            return g(new hv7(fk6Var, ((vb8) arrayList.get(0)).j()), ((ca7) ((fk6) fk6Var).y).e(fk6Var, (vb8) arrayList.get(1)).d(), ((ca7) ((fk6) fk6Var).y).e(fk6Var, (vb8) arrayList.get(2)));
                        }
                        p70.s("Variable name in FOR_IN_CONST must be a string");
                        return null;
                    case 28:
                        oc8.G("FOR_IN_LET", 3, arrayList);
                        if (!(arrayList.get(0) instanceof ac8)) {
                            p70.s("Variable name in FOR_IN_LET must be a string");
                            return null;
                        }
                        String strJ3 = ((vb8) arrayList.get(0)).j();
                        vb8 vb8VarE19 = ((ca7) ((fk6) fk6Var).y).e(fk6Var, (vb8) arrayList.get(1));
                        vb8 vb8VarE20 = ((ca7) ((fk6) fk6Var).y).e(fk6Var, (vb8) arrayList.get(2));
                        Iterator itD2 = vb8VarE19.d();
                        if (itD2 != null) {
                            while (itD2.hasNext()) {
                                vb8 vb8Var10 = (vb8) itD2.next();
                                fk6 fk6VarX = fk6Var.X();
                                fk6VarX.a0(strJ3, vb8Var10);
                                vb8 vb8VarW5 = fk6VarX.W((wa8) vb8VarE20);
                                if (vb8VarW5 instanceof eb8) {
                                    eb8Var = (eb8) vb8VarW5;
                                    String str8 = eb8Var.y;
                                    if ("break".equals(str8)) {
                                        bc8Var = vb8.p;
                                    } else if ("return".equals(str8)) {
                                        return eb8Var;
                                    }
                                }
                            }
                            bc8Var = vb8.p;
                        } else {
                            bc8Var = vb8.p;
                        }
                        return bc8Var;
                    case 29:
                        oc8.G("FOR_LET", 4, arrayList);
                        vb8 vb8Var11 = (vb8) arrayList.get(0);
                        ca7 ca7Var11 = (ca7) ((fk6) fk6Var).y;
                        ca7 ca7Var12 = (ca7) ((fk6) fk6Var).y;
                        vb8 vb8VarE21 = ca7Var11.e(fk6Var, vb8Var11);
                        if (!(vb8VarE21 instanceof wa8)) {
                            p70.s("Initializer variables in FOR_LET must be an ArrayList");
                            return null;
                        }
                        wa8 wa8Var4 = (wa8) vb8VarE21;
                        vb8 vb8Var12 = (vb8) arrayList.get(1);
                        vb8 vb8Var13 = (vb8) arrayList.get(2);
                        vb8 vb8VarE22 = ca7Var12.e(fk6Var, (vb8) arrayList.get(3));
                        fk6 fk6VarX2 = fk6Var.X();
                        for (int i3 = 0; i3 < wa8Var4.n(); i3++) {
                            String strJ4 = wa8Var4.o(i3).j();
                            fk6VarX2.Z(strJ4, fk6Var.b0(strJ4));
                        }
                        while (ca7Var12.e(fk6Var, vb8Var12).b().booleanValue()) {
                            vb8 vb8VarW6 = fk6Var.W((wa8) vb8VarE22);
                            if (vb8VarW6 instanceof eb8) {
                                eb8 eb8Var4 = (eb8) vb8VarW6;
                                String str9 = eb8Var4.y;
                                if ("break".equals(str9)) {
                                    return vb8.p;
                                }
                                if ("return".equals(str9)) {
                                    return eb8Var4;
                                }
                            }
                            fk6 fk6VarX3 = fk6Var.X();
                            for (int i4 = 0; i4 < wa8Var4.n(); i4++) {
                                String strJ5 = wa8Var4.o(i4).j();
                                fk6VarX3.Z(strJ5, fk6VarX2.b0(strJ5));
                            }
                            fk6VarX3.V(vb8Var13);
                            fk6VarX2 = fk6VarX3;
                        }
                        return vb8.p;
                    case 30:
                        oc8.G("FOR_OF", 3, arrayList);
                        if (arrayList.get(0) instanceof ac8) {
                            return e(new dz6(fk6Var, ((vb8) arrayList.get(0)).j()), ((ca7) ((fk6) fk6Var).y).e(fk6Var, (vb8) arrayList.get(1)), ((ca7) ((fk6) fk6Var).y).e(fk6Var, (vb8) arrayList.get(2)));
                        }
                        p70.s("Variable name in FOR_OF must be a string");
                        return null;
                    case 31:
                        oc8.G("FOR_OF_CONST", 3, arrayList);
                        if (arrayList.get(0) instanceof ac8) {
                            return e(new hv7(fk6Var, ((vb8) arrayList.get(0)).j()), ((ca7) ((fk6) fk6Var).y).e(fk6Var, (vb8) arrayList.get(1)), ((ca7) ((fk6) fk6Var).y).e(fk6Var, (vb8) arrayList.get(2)));
                        }
                        p70.s("Variable name in FOR_OF_CONST must be a string");
                        return null;
                    case 32:
                        oc8.G("FOR_OF_LET", 3, arrayList);
                        if (arrayList.get(0) instanceof ac8) {
                            return e(new b57(fk6Var, ((vb8) arrayList.get(0)).j()), ((ca7) ((fk6) fk6Var).y).e(fk6Var, (vb8) arrayList.get(1)), ((ca7) ((fk6) fk6Var).y).e(fk6Var, (vb8) arrayList.get(2)));
                        }
                        p70.s("Variable name in FOR_OF_LET must be a string");
                        return null;
                    default:
                        b(str);
                        throw null;
                }
            case 5:
                vc8 vc8Var5 = vc8.y;
                int iOrdinal5 = oc8.K(str).ordinal();
                if (iOrdinal5 == 0) {
                    oc8.G("ADD", 2, arrayList);
                    vb8 vb8VarE23 = ((ca7) ((fk6) fk6Var).y).e(fk6Var, (vb8) arrayList.get(0));
                    vb8 vb8VarE24 = ((ca7) ((fk6) fk6Var).y).e(fk6Var, (vb8) arrayList.get(1));
                    ac8Var = ((vb8VarE23 instanceof nb8) || (vb8VarE23 instanceof ac8) || (vb8VarE24 instanceof nb8) || (vb8VarE24 instanceof ac8)) ? new ac8(String.valueOf(vb8VarE23.j()).concat(String.valueOf(vb8VarE24.j()))) : new gb8(Double.valueOf(vb8VarE24.g().doubleValue() + vb8VarE23.g().doubleValue()));
                } else if (iOrdinal5 == 21) {
                    oc8.G("DIVIDE", 2, arrayList);
                    ac8Var = new gb8(Double.valueOf(((ca7) ((fk6) fk6Var).y).e(fk6Var, (vb8) arrayList.get(0)).g().doubleValue() / ((ca7) ((fk6) fk6Var).y).e(fk6Var, (vb8) arrayList.get(1)).g().doubleValue()));
                } else {
                    if (iOrdinal5 == 59) {
                        oc8.G("SUBTRACT", 2, arrayList);
                        return new gb8(Double.valueOf(((ca7) ((fk6) fk6Var).y).e(fk6Var, (vb8) arrayList.get(0)).g().doubleValue() + (-((ca7) ((fk6) fk6Var).y).e(fk6Var, (vb8) arrayList.get(1)).g().doubleValue())));
                    }
                    if (iOrdinal5 == 52 || iOrdinal5 == 53) {
                        oc8.G(str, 2, arrayList);
                        vb8 vb8VarE25 = ((ca7) ((fk6) fk6Var).y).e(fk6Var, (vb8) arrayList.get(0));
                        fk6Var.V((vb8) arrayList.get(1));
                        return vb8VarE25;
                    }
                    if (iOrdinal5 == 55 || iOrdinal5 == 56) {
                        oc8.G(str, 1, arrayList);
                        return ((ca7) ((fk6) fk6Var).y).e(fk6Var, (vb8) arrayList.get(0));
                    }
                    switch (iOrdinal5) {
                        case 44:
                            oc8.G("MODULUS", 2, arrayList);
                            ac8Var = new gb8(Double.valueOf(((ca7) ((fk6) fk6Var).y).e(fk6Var, (vb8) arrayList.get(0)).g().doubleValue() % ((ca7) ((fk6) fk6Var).y).e(fk6Var, (vb8) arrayList.get(1)).g().doubleValue()));
                            break;
                        case 45:
                            oc8.G("MULTIPLY", 2, arrayList);
                            return new gb8(Double.valueOf(((ca7) ((fk6) fk6Var).y).e(fk6Var, (vb8) arrayList.get(1)).g().doubleValue() * ((ca7) ((fk6) fk6Var).y).e(fk6Var, (vb8) arrayList.get(0)).g().doubleValue()));
                        case 46:
                            oc8.G("NEGATE", 1, arrayList);
                            return new gb8(Double.valueOf(-((ca7) ((fk6) fk6Var).y).e(fk6Var, (vb8) arrayList.get(0)).g().doubleValue()));
                        default:
                            b(str);
                            throw null;
                    }
                }
                return ac8Var;
            case 6:
                if (str == null || str.isEmpty() || !fk6Var.Y(str)) {
                    p70.s(dr0.i("Command not found: ", str));
                    return null;
                }
                vb8 vb8VarB0 = fk6Var.b0(str);
                if (vb8VarB0 instanceof jb8) {
                    return ((jb8) vb8VarB0).e(fk6Var, arrayList);
                }
                p70.s(dr0.j("Function ", str, " is not defined"));
                return null;
            default:
                vc8 vc8Var6 = vc8.y;
                int iOrdinal6 = oc8.K(str).ordinal();
                if (iOrdinal6 == 3) {
                    oc8.G("ASSIGN", 2, arrayList);
                    vb8 vb8VarE26 = ((ca7) ((fk6) fk6Var).y).e(fk6Var, (vb8) arrayList.get(0));
                    if (!(vb8VarE26 instanceof ac8)) {
                        p70.s(dr0.i("Expected string for assign var. got ", vb8VarE26.getClass().getCanonicalName()));
                        return null;
                    }
                    String str10 = ((ac8) vb8VarE26).x;
                    if (!fk6Var.Y(str10)) {
                        p70.s(dr0.i("Attempting to assign undefined value ", str10));
                        return null;
                    }
                    vb8 vb8VarE27 = ((ca7) ((fk6) fk6Var).y).e(fk6Var, (vb8) arrayList.get(1));
                    fk6Var.Z(str10, vb8VarE27);
                    return vb8VarE27;
                }
                if (iOrdinal6 == 14) {
                    oc8.H("CONST", 2, arrayList);
                    if (arrayList.size() % 2 != 0) {
                        p70.s(pa3.g(arrayList.size(), "CONST requires an even number of arguments, found "));
                        return null;
                    }
                    while (i < arrayList.size() - 1) {
                        vb8 vb8VarE28 = ((ca7) ((fk6) fk6Var).y).e(fk6Var, (vb8) arrayList.get(i));
                        if (!(vb8VarE28 instanceof ac8)) {
                            p70.s(dr0.i("Expected string for const name. got ", vb8VarE28.getClass().getCanonicalName()));
                            return null;
                        }
                        String str11 = ((ac8) vb8VarE28).x;
                        fk6Var.a0(str11, ((ca7) ((fk6) fk6Var).y).e(fk6Var, (vb8) arrayList.get(i + 1)));
                        ((HashMap) ((fk6) fk6Var).A).put(str11, Boolean.TRUE);
                        i += 2;
                    }
                    return vb8.p;
                }
                if (iOrdinal6 == 24) {
                    oc8.H("EXPRESSION_LIST", 1, arrayList);
                    wa8Var = vb8.p;
                    while (i < arrayList.size()) {
                        vb8 vb8VarE29 = ((ca7) ((fk6) fk6Var).y).e(fk6Var, (vb8) arrayList.get(i));
                        if (vb8VarE29 instanceof eb8) {
                            a66.m("ControlValue cannot be in an expression list");
                            return null;
                        }
                        i++;
                        wa8Var = vb8VarE29;
                    }
                } else {
                    if (iOrdinal6 == 33) {
                        oc8.G("GET", 1, arrayList);
                        vb8 vb8VarE30 = ((ca7) ((fk6) fk6Var).y).e(fk6Var, (vb8) arrayList.get(0));
                        if (vb8VarE30 instanceof ac8) {
                            return fk6Var.b0(((ac8) vb8VarE30).x);
                        }
                        p70.s(dr0.i("Expected string for get var. got ", vb8VarE30.getClass().getCanonicalName()));
                        return null;
                    }
                    if (iOrdinal6 == 49) {
                        oc8.G("NULL", 0, arrayList);
                        return vb8.q;
                    }
                    if (iOrdinal6 == 58) {
                        oc8.G("SET_PROPERTY", 3, arrayList);
                        vb8 vb8Var14 = (vb8) arrayList.get(0);
                        ca7 ca7Var13 = (ca7) ((fk6) fk6Var).y;
                        ca7 ca7Var14 = (ca7) ((fk6) fk6Var).y;
                        vb8 vb8VarE31 = ca7Var13.e(fk6Var, vb8Var14);
                        vb8 vb8VarE32 = ca7Var14.e(fk6Var, (vb8) arrayList.get(1));
                        vb8 vb8VarE33 = ca7Var14.e(fk6Var, (vb8) arrayList.get(2));
                        if (vb8VarE31 == vb8.p || vb8VarE31 == vb8.q) {
                            a66.m(pa3.l("Can't set property ", vb8VarE32.j(), " of ", vb8VarE31.j()));
                            return null;
                        }
                        if ((vb8VarE31 instanceof wa8) && (vb8VarE32 instanceof gb8)) {
                            ((wa8) vb8VarE31).r(((gb8) vb8VarE32).x.intValue(), vb8VarE33);
                        } else if (vb8VarE31 instanceof nb8) {
                            ((nb8) vb8VarE31).f(vb8VarE32.j(), vb8VarE33);
                        }
                        return vb8VarE33;
                    }
                    if (iOrdinal6 != 17) {
                        if (iOrdinal6 != 18) {
                            if (iOrdinal6 == 35 || iOrdinal6 == 36) {
                                oc8.G("GET_PROPERTY", 2, arrayList);
                                vb8 vb8VarE34 = ((ca7) ((fk6) fk6Var).y).e(fk6Var, (vb8) arrayList.get(0));
                                vb8 vb8VarE35 = ((ca7) ((fk6) fk6Var).y).e(fk6Var, (vb8) arrayList.get(1));
                                if ((vb8VarE34 instanceof wa8) && oc8.J(vb8VarE35)) {
                                    return ((wa8) vb8VarE34).o(vb8VarE35.g().intValue());
                                }
                                if (vb8VarE34 instanceof nb8) {
                                    return ((nb8) vb8VarE34).a(vb8VarE35.j());
                                }
                                if (vb8VarE34 instanceof ac8) {
                                    if ("length".equals(vb8VarE35.j())) {
                                        return new gb8(Double.valueOf(((ac8) vb8VarE34).x.length()));
                                    }
                                    if (oc8.J(vb8VarE35)) {
                                        double dDoubleValue = vb8VarE35.g().doubleValue();
                                        String str12 = ((ac8) vb8VarE34).x;
                                        if (dDoubleValue < str12.length()) {
                                            return new ac8(String.valueOf(str12.charAt(vb8VarE35.g().intValue())));
                                        }
                                    }
                                }
                                return vb8.p;
                            }
                            switch (iOrdinal6) {
                                case 62:
                                    oc8.G("TYPEOF", 1, arrayList);
                                    vb8 vb8VarE36 = ((ca7) ((fk6) fk6Var).y).e(fk6Var, (vb8) arrayList.get(0));
                                    if (vb8VarE36 instanceof bc8) {
                                        str2 = "undefined";
                                    } else if (vb8VarE36 instanceof ab8) {
                                        str2 = "boolean";
                                    } else if (vb8VarE36 instanceof gb8) {
                                        str2 = "number";
                                    } else if (vb8VarE36 instanceof ac8) {
                                        str2 = "string";
                                    } else if (vb8VarE36 instanceof tb8) {
                                        str2 = "function";
                                    } else {
                                        if ((vb8VarE36 instanceof wb8) || (vb8VarE36 instanceof eb8)) {
                                            jf4.m("Unsupported value type %s in typeof", new Object[]{vb8VarE36});
                                            return null;
                                        }
                                        str2 = "object";
                                    }
                                    return new ac8(str2);
                                case 63:
                                    oc8.G("UNDEFINED", 0, arrayList);
                                    return vb8.p;
                                case 64:
                                    oc8.H("VAR", 1, arrayList);
                                    Iterator it = arrayList.iterator();
                                    while (it.hasNext()) {
                                        vb8 vb8VarE37 = ((ca7) ((fk6) fk6Var).y).e(fk6Var, (vb8) it.next());
                                        if (!(vb8VarE37 instanceof ac8)) {
                                            p70.s(dr0.i("Expected string for var name. got ", vb8VarE37.getClass().getCanonicalName()));
                                            return null;
                                        }
                                        fk6Var.a0(((ac8) vb8VarE37).x, vb8.p);
                                    }
                                    return vb8.p;
                                default:
                                    b(str);
                                    throw null;
                            }
                        }
                        if (arrayList.isEmpty()) {
                            return new pb8();
                        }
                        if (arrayList.size() % 2 != 0) {
                            p70.s(pa3.g(arrayList.size(), "CREATE_OBJECT requires an even number of arguments, found "));
                            return null;
                        }
                        wa8Var = new pb8();
                        while (i < arrayList.size() - 1) {
                            vb8 vb8VarE38 = ((ca7) ((fk6) fk6Var).y).e(fk6Var, (vb8) arrayList.get(i));
                            vb8 vb8VarE39 = ((ca7) ((fk6) fk6Var).y).e(fk6Var, (vb8) arrayList.get(i + 1));
                            if ((vb8VarE38 instanceof eb8) || (vb8VarE39 instanceof eb8)) {
                                a66.m("Failed to evaluate map entry");
                                return null;
                            }
                            wa8Var.f(vb8VarE38.j(), vb8VarE39);
                            i += 2;
                        }
                    } else {
                        if (arrayList.isEmpty()) {
                            return new wa8();
                        }
                        wa8Var = new wa8();
                        Iterator it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            vb8 vb8VarE40 = ((ca7) ((fk6) fk6Var).y).e(fk6Var, (vb8) it2.next());
                            if (vb8VarE40 instanceof eb8) {
                                a66.m("Failed to evaluate array element");
                                return null;
                            }
                            wa8Var.r(i, vb8VarE40);
                            i++;
                        }
                    }
                }
                return wa8Var;
        }
    }

    public final void b(String str) {
        if (!this.a.contains(oc8.K(str))) {
            throw new IllegalArgumentException("Command not supported");
        }
        throw new UnsupportedOperationException("Command not implemented: ".concat(String.valueOf(str)));
    }
}
