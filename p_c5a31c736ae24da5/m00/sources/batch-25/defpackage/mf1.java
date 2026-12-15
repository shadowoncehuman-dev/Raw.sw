package defpackage;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class mf1 extends h1 {
    public final /* synthetic */ int c = 1;
    public final gw3 d;
    public final /* synthetic */ g1 e;

    /* JADX WARN: Illegal instructions before constructor call */
    public mf1(nf1 nf1Var) {
        this.e = nf1Var;
        yh yhVar = nf1Var.I;
        super((iw3) ((df1) yhVar.a).a);
        iw3 iw3Var = (iw3) ((df1) yhVar.a).a;
        hf1 hf1Var = new hf1(nf1Var, 6);
        iw3Var.getClass();
        this.d = new gw3(iw3Var, hf1Var);
    }

    public final li0 a() {
        int i = this.c;
        g1 g1Var = this.e;
        switch (i) {
            case 0:
                return (nf1) g1Var;
            default:
                return (bp3) g1Var;
        }
    }

    public final boolean c() {
        switch (this.c) {
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x0243 */
    /* JADX WARN: Code duplicated, block: B:105:0x0255 */
    /* JADX WARN: Code duplicated, block: B:107:0x0258 */
    /* JADX WARN: Code duplicated, block: B:109:0x025d */
    /* JADX WARN: Code duplicated, block: B:112:0x0266 */
    /* JADX WARN: Code duplicated, block: B:115:0x027f */
    /* JADX WARN: Code duplicated, block: B:119:0x029d */
    /* JADX WARN: Code duplicated, block: B:120:0x02a2 */
    /* JADX WARN: Code duplicated, block: B:160:0x0086 */
    /* JADX WARN: Code duplicated, block: B:17:0x0086 */
    /* JADX WARN: Code duplicated, block: B:44:0x00da */
    /* JADX WARN: Code duplicated, block: B:59:0x010f */
    /* JADX WARN: Code duplicated, block: B:85:0x01ce */
    /* JADX WARN: Code duplicated, block: B:88:0x020e */
    /* JADX WARN: Code duplicated, block: B:91:0x021c */
    /* JADX WARN: Code duplicated, block: B:94:0x0225 */
    /* JADX WARN: Code duplicated, block: B:95:0x022a */
    /* JADX WARN: Instruction removed from duplicated block: B:17:0x0086, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v10, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v12, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r4v27 */
    public final Collection e() throws ii7 {
        String strB;
        nf2 nf2VarA;
        ?? arrayList;
        String str;
        nf2 nf2Var;
        nf2 nf2Var2;
        ArrayList arrayList2;
        bq6 bq6VarF;
        fs7 fs7Var;
        if4 if4Var;
        vn3 vn3VarH;
        ArrayList arrayList3;
        vn3 vn3Var;
        vn3 vn3VarS;
        eh7 eh7VarL;
        eh7 eh7VarL2;
        int i = this.c;
        g1 g1Var = this.e;
        switch (i) {
            case 0:
                nf1 nf1Var = (nf1) g1Var;
                ke5 ke5Var = nf1Var.B;
                yh yhVar = nf1Var.I;
                List listJ = l70.J(ke5Var, (ki7) yhVar.d);
                ArrayList arrayList4 = new ArrayList(il0.j0(listJ, 10));
                Iterator it = listJ.iterator();
                while (it.hasNext()) {
                    arrayList4.add(((oc7) yhVar.h).g((sf5) it.next()));
                }
                ArrayList arrayListN0 = gl0.N0(arrayList4, ((s8) ((df1) yhVar.a).n).h(nf1Var));
                ArrayList<pp4> arrayList5 = new ArrayList();
                Iterator it2 = arrayListN0.iterator();
                while (it2.hasNext()) {
                    li0 li0VarA = ((vn3) it2.next()).L().a();
                    pp4 pp4Var = li0VarA instanceof pp4 ? (pp4) li0VarA : null;
                    if (pp4Var != null) {
                        arrayList5.add(pp4Var);
                    }
                }
                if (!arrayList5.isEmpty()) {
                    st1 st1Var = (st1) ((df1) yhVar.a).h;
                    ArrayList arrayList6 = new ArrayList(il0.j0(arrayList5, 10));
                    for (pp4 pp4Var2 : arrayList5) {
                        uh0 uh0VarF = af1.f(pp4Var2);
                        if (uh0VarF == null || (nf2VarA = uh0VarF.a()) == null || (strB = nf2VarA.a.a) == null) {
                            strB = pp4Var2.getName().b();
                            strB.getClass();
                        }
                        arrayList6.add(strB);
                    }
                    st1Var.g(nf1Var, arrayList6);
                }
                return gl0.b1(arrayListN0);
            default:
                bp3 bp3Var = (bp3) g1Var;
                fk6 fk6Var = bp3Var.G;
                Class cls = bp3Var.E.a;
                boolean zD = t73.d(cls, Object.class);
                dr1 dr1Var = dr1.x;
                if (zD) {
                    arrayList = dr1Var;
                } else {
                    o90 o90Var = new o90(2);
                    ArrayList arrayList7 = o90Var.b;
                    Type genericSuperclass = cls.getGenericSuperclass();
                    o90Var.b(genericSuperclass != null ? genericSuperclass : Object.class);
                    o90Var.d(cls.getGenericInterfaces());
                    List listT = hl0.T(arrayList7.toArray(new Type[arrayList7.size()]));
                    arrayList = new ArrayList(il0.j0(listT, 10));
                    Iterator it3 = listT.iterator();
                    while (it3.hasNext()) {
                        arrayList.add(new oy5((Type) it3.next()));
                    }
                }
                ArrayList arrayList8 = new ArrayList(arrayList.size());
                ArrayList<zy5> arrayList9 = new ArrayList(0);
                zo3 zo3Var = bp3Var.R;
                nf2 nf2Var3 = gf3.n;
                nf2Var3.getClass();
                rc rcVarW = zo3Var.w(nf2Var3);
                if (rcVarW != null) {
                    Object objS0 = gl0.S0(rcVarW.g().values());
                    i17 i17Var = objS0 instanceof i17 ? (i17) objS0 : null;
                    if (i17Var != null && (str = (String) ((pq0) i17Var).a) != null) {
                        kz6 kz6Var = kz6.x;
                        int i2 = 0;
                        while (true) {
                            int length = str.length();
                            kz6 kz6Var2 = kz6.z;
                            if (i2 < length) {
                                char cCharAt = str.charAt(i2);
                                int iOrdinal = kz6Var.ordinal();
                                if (iOrdinal == 0) {
                                    if (!Character.isJavaIdentifierStart(cCharAt)) {
                                        kz6Var = kz6.y;
                                        i2++;
                                    }
                                } else if (iOrdinal != 1) {
                                    if (iOrdinal != 2) {
                                        c82.b();
                                        return null;
                                    }
                                    if (!Character.isJavaIdentifierStart(cCharAt)) {
                                        kz6Var = kz6.y;
                                        i2++;
                                    }
                                } else {
                                    if (cCharAt == '.') {
                                        kz6Var = kz6Var2;
                                    } else if (!Character.isJavaIdentifierPart(cCharAt)) {
                                    }
                                    i2++;
                                }
                            } else {
                                nf2Var = kz6Var != kz6Var2 ? new nf2(str) : null;
                            }
                        }
                    }
                }
                if (nf2Var == null || nf2Var.a.c() || !nf2Var.c(vy6.k)) {
                    nf2Var = null;
                }
                fs7 fs7Var2 = fs7.z;
                if (nf2Var == null) {
                    LinkedHashMap linkedHashMap = d22.a;
                    nf2Var2 = (nf2) d22.b.get(af1.g(bp3Var));
                    if (nf2Var2 == null) {
                        bq6VarF = null;
                    }
                    for (oy5 oy5Var : arrayList) {
                        vn3 vn3VarU = ((t58) fk6Var.A).U(oy5Var, ak4.x(mi7.x, false, null, 7));
                        ra4 ra4Var = ((ua3) fk6Var.x).r;
                        ra4Var.getClass();
                        fs7 fs7Var3 = fs7Var2;
                        vn3Var = vn3VarU;
                        vn3VarS = ra4Var.s(new ip6((jc) null, false, fk6Var, vc.TYPE_USE, true), vn3Var, dr1Var, null, false);
                        if (vn3VarS != null) {
                            vn3Var = vn3VarS;
                        }
                        if (vn3Var.L().a() instanceof pp4) {
                            arrayList9.add(oy5Var);
                        }
                        eh7VarL = vn3Var.L();
                        if (bq6VarF != null) {
                            eh7VarL2 = bq6VarF.L();
                        } else {
                            eh7VarL2 = null;
                        }
                        if (!t73.d(eh7VarL, eh7VarL2) && !gn3.y(vn3Var)) {
                            arrayList8.add(vn3Var);
                        }
                        fs7Var2 = fs7Var3;
                    }
                    fs7Var = fs7Var2;
                    if4Var = bp3Var.F;
                    if (if4Var != null) {
                        vn3VarH = new ji7(q58.C(if4Var, bp3Var)).h(if4Var.Z(), fs7Var);
                    } else {
                        vn3VarH = null;
                    }
                    if (vn3VarH != null) {
                        arrayList8.add(vn3VarH);
                    }
                    if (bq6VarF != null) {
                        arrayList8.add(bq6VarF);
                    }
                    if (!arrayList9.isEmpty()) {
                        st1 st1Var2 = ((ua3) fk6Var.x).f;
                        arrayList3 = new ArrayList(il0.j0(arrayList9, 10));
                        for (zy5 zy5Var : arrayList9) {
                            zy5Var.getClass();
                            arrayList3.add(((oy5) zy5Var).a.toString());
                        }
                        st1Var2.g(bp3Var, arrayList3);
                    }
                    return !arrayList8.isEmpty() ? gl0.b1(arrayList8) : hl0.S(((ua3) fk6Var.x).o.g().e());
                }
                nf2Var2 = nf2Var;
                nf4 nf4Var = ((ua3) fk6Var.x).o;
                int i3 = af1.a;
                nf4Var.getClass();
                of2 of2Var = nf2Var2.a;
                of2Var.c();
                li0 li0VarE = nf4Var.e0(nf2Var2.b()).E.e(of2Var.f(), qo4.E);
                if4 if4Var2 = li0VarE instanceof if4 ? (if4) li0VarE : null;
                if (if4Var2 == null) {
                    bq6VarF = null;
                } else {
                    int size = if4Var2.o().getParameters().size();
                    List parameters = bp3Var.M.getParameters();
                    parameters.getClass();
                    int size2 = parameters.size();
                    if (size2 == size) {
                        arrayList2 = new ArrayList(il0.j0(parameters, 10));
                        Iterator it4 = parameters.iterator();
                        while (it4.hasNext()) {
                            arrayList2.add(new xy6(((ai7) it4.next()).Z(), fs7Var2));
                        }
                    } else if (size2 == 1 && size > 1 && nf2Var == null) {
                        xy6 xy6Var = new xy6(((ai7) gl0.R0(parameters)).Z(), fs7Var2);
                        l63 l63Var = new l63(1, size, 1);
                        ArrayList arrayList10 = new ArrayList(il0.j0(l63Var, 10));
                        Iterator it5 = l63Var.iterator();
                        while (true) {
                            k63 k63Var = (k63) it5;
                            if (k63Var.z) {
                                k63Var.nextInt();
                                arrayList10.add(xy6Var);
                            } else {
                                arrayList2 = arrayList10;
                            }
                        }
                    } else {
                        bq6VarF = null;
                    }
                    zg7.y.getClass();
                    bq6VarF = l70.F(zg7.z, if4Var2, arrayList2);
                }
                while (r16.hasNext()) {
                    vn3 vn3VarU2 = ((t58) fk6Var.A).U(oy5Var, ak4.x(mi7.x, false, null, 7));
                    ra4 ra4Var2 = ((ua3) fk6Var.x).r;
                    ra4Var2.getClass();
                    fs7 fs7Var4 = fs7Var2;
                    vn3Var = vn3VarU2;
                    vn3VarS = ra4Var2.s(new ip6((jc) null, false, fk6Var, vc.TYPE_USE, true), vn3Var, dr1Var, null, false);
                    if (vn3VarS != null) {
                        vn3Var = vn3VarS;
                    }
                    if (vn3Var.L().a() instanceof pp4) {
                        arrayList9.add(oy5Var);
                    }
                    eh7VarL = vn3Var.L();
                    if (bq6VarF != null) {
                        eh7VarL2 = bq6VarF.L();
                    } else {
                        eh7VarL2 = null;
                    }
                    if (!t73.d(eh7VarL, eh7VarL2)) {
                        arrayList8.add(vn3Var);
                    }
                    fs7Var2 = fs7Var4;
                }
                fs7Var = fs7Var2;
                if4Var = bp3Var.F;
                if (if4Var != null) {
                    vn3VarH = new ji7(q58.C(if4Var, bp3Var)).h(if4Var.Z(), fs7Var);
                } else {
                    vn3VarH = null;
                }
                if (vn3VarH != null) {
                    arrayList8.add(vn3VarH);
                }
                if (bq6VarF != null) {
                    arrayList8.add(bq6VarF);
                }
                if (!arrayList9.isEmpty()) {
                    st1 st1Var3 = ((ua3) fk6Var.x).f;
                    arrayList3 = new ArrayList(il0.j0(arrayList9, 10));
                    while (r2.hasNext()) {
                        zy5Var.getClass();
                        arrayList3.add(((oy5) zy5Var).a.toString());
                    }
                    st1Var3.g(bp3Var, arrayList3);
                }
                if (!arrayList8.isEmpty()) {
                }
        }
    }

    public final List getParameters() {
        switch (this.c) {
            case 0:
                break;
        }
        return (List) this.d.invoke();
    }

    public final vo4 h() {
        switch (this.c) {
            case 0:
                return vo4.J;
            default:
                return ((ua3) ((bp3) this.e).G.x).m;
        }
    }

    public final if4 m() {
        int i = this.c;
        g1 g1Var = this.e;
        switch (i) {
            case 0:
                return (nf1) g1Var;
            default:
                return (bp3) g1Var;
        }
    }

    public final String toString() {
        int i = this.c;
        g1 g1Var = this.e;
        switch (i) {
            case 0:
                String str = ((nf1) g1Var).getName().x;
                str.getClass();
                return str;
            default:
                String strB = ((bp3) g1Var).getName().b();
                strB.getClass();
                return strB;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public mf1(bp3 bp3Var) {
        this.e = bp3Var;
        fk6 fk6Var = bp3Var.G;
        super(((ua3) fk6Var.x).a);
        iw3 iw3Var = ((ua3) fk6Var.x).a;
        ap3 ap3Var = new ap3(bp3Var, 2);
        iw3Var.getClass();
        this.d = new gw3(iw3Var, ap3Var);
    }
}
