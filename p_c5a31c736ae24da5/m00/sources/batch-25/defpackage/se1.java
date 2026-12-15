package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class se1 implements ue1 {
    public static final se1 c;
    public static final se1 d;
    public static final se1 e;
    public final ve1 a;
    public final z47 b = new z47(new o4(7, this));

    static {
        ve1 ve1Var = new ve1();
        ir1 ir1Var = ir1.x;
        ve1Var.d(ir1Var);
        ve1Var.a = true;
        new se1(ve1Var);
        ve1 ve1Var2 = new ve1();
        ve1Var2.j();
        ve1Var2.a = true;
        new se1(ve1Var2);
        ve1 ve1Var3 = new ve1();
        ve1Var3.j();
        ve1Var3.d(ir1Var);
        ve1Var3.a = true;
        new se1(ve1Var3);
        ve1 ve1Var4 = new ve1();
        ve1Var4.j();
        ve1Var4.d(ir1Var);
        ve1Var4.m();
        ve1Var4.a = true;
        new se1(ve1Var4);
        ve1 ve1Var5 = new ve1();
        ve1Var5.d(ir1Var);
        ni0 ni0Var = ni0.c;
        ve1Var5.h(ni0Var);
        q05 q05Var = q05.y;
        ve1Var5.g(q05Var);
        ve1Var5.a = true;
        new se1(ve1Var5);
        ve1 ve1Var6 = new ve1();
        ve1Var6.j();
        ve1Var6.d(ir1Var);
        ve1Var6.h(ni0Var);
        ve1Var6.f();
        ve1Var6.g(q05.z);
        ve1Var6.a();
        ve1Var6.c();
        ve1Var6.m();
        ve1Var6.i();
        ve1Var6.a = true;
        new se1(ve1Var6);
        ve1 ve1Var7 = new ve1();
        ve1Var7.d(te1.y);
        ve1Var7.a = true;
        c = new se1(ve1Var7);
        ve1 ve1Var8 = new ve1();
        ve1Var8.d(te1.z);
        ve1Var8.a = true;
        new se1(ve1Var8);
        ve1 ve1Var9 = new ve1();
        ve1Var9.h(ni0Var);
        ve1Var9.g(q05Var);
        ve1Var9.a = true;
        d = new se1(ve1Var9);
        ve1 ve1Var10 = new ve1();
        ve1Var10.b();
        ve1Var10.h(ni0.b);
        ve1Var10.d(te1.z);
        ve1Var10.a = true;
        e = new se1(ve1Var10);
        ve1 ve1Var11 = new ve1();
        ve1Var11.l();
        ve1Var11.d(te1.z);
        ve1Var11.a = true;
        new se1(ve1Var11);
    }

    public se1(ve1 ve1Var) {
        this.a = ve1Var;
    }

    public static void V(StringBuilder sb) {
        int length = sb.length();
        if (length == 0 || sb.charAt(length - 1) != ' ') {
            sb.append(' ');
        }
    }

    public static boolean h0(vn3 vn3Var) {
        if (!to.w(vn3Var)) {
            return false;
        }
        List listZ = vn3Var.z();
        if (listZ != null && listZ.isEmpty()) {
            return true;
        }
        Iterator it = listZ.iterator();
        while (it.hasNext()) {
            if (((ei7) it.next()).c()) {
                return false;
            }
        }
        return true;
    }

    public static final void n(se1 se1Var, rd5 rd5Var, StringBuilder sb) {
        boolean zR = se1Var.r();
        ve1 ve1Var = se1Var.a;
        if (!zR) {
            p30 p30Var = ve1Var.g;
            wj3[] wj3VarArr = ve1.Y;
            wj3 wj3Var = wj3VarArr[5];
            p30Var.getClass();
            wj3Var.getClass();
            if (!((Boolean) ((bv4) p30Var).a).booleanValue()) {
                List listA0 = rd5Var.a0();
                listA0.getClass();
                se1Var.C(sb, listA0);
                if (se1Var.q().contains(te1.ANNOTATIONS)) {
                    se1Var.y(sb, rd5Var, null);
                    k32 k32VarY = rd5Var.Y();
                    if (k32VarY != null) {
                        se1Var.y(sb, k32VarY, xc.FIELD);
                    }
                    k32 k32VarV = rd5Var.V();
                    if (k32VarV != null) {
                        se1Var.y(sb, k32VarV, xc.PROPERTY_DELEGATE_FIELD);
                    }
                    p30 p30Var2 = ve1Var.H;
                    wj3 wj3Var2 = wj3VarArr[32];
                    p30Var2.getClass();
                    wj3Var2.getClass();
                    if (((md5) ((bv4) p30Var2).a) == md5.y) {
                        ud5 ud5VarB = rd5Var.b();
                        if (ud5VarB != null) {
                            se1Var.y(sb, ud5VarB, xc.PROPERTY_GETTER);
                        }
                        yd5 yd5VarC = rd5Var.c();
                        if (yd5VarC != null) {
                            se1Var.y(sb, yd5VarC, xc.PROPERTY_SETTER);
                            List listK = yd5VarC.K();
                            listK.getClass();
                            bs7 bs7Var = (bs7) gl0.R0(listK);
                            bs7Var.getClass();
                            se1Var.y(sb, bs7Var, xc.SETTER_PARAMETER);
                        }
                    }
                }
                bf1 visibility = rd5Var.getVisibility();
                visibility.getClass();
                se1Var.f0(visibility, sb);
                se1Var.N(sb, se1Var.q().contains(te1.CONST) && rd5Var.r(), "const");
                se1Var.K(rd5Var, sb);
                se1Var.M(rd5Var, sb);
                se1Var.S(rd5Var, sb);
                se1Var.N(sb, se1Var.q().contains(te1.LATEINIT) && rd5Var.b0(), "lateinit");
                se1Var.J(rd5Var, sb);
            }
            se1Var.c0(rd5Var, sb, false);
            List typeParameters = rd5Var.getTypeParameters();
            typeParameters.getClass();
            se1Var.b0(sb, typeParameters, true);
            so3 so3VarU = rd5Var.U();
            if (so3VarU != null) {
                se1Var.y(sb, so3VarU, xc.RECEIVER);
                vn3 type = so3VarU.getType();
                type.getClass();
                sb.append(se1Var.G(type));
                sb.append(".");
            }
        }
        se1Var.P(rd5Var, sb, true);
        sb.append(": ");
        vn3 type2 = rd5Var.getType();
        type2.getClass();
        sb.append(se1Var.W(type2));
        se1Var.U(rd5Var, sb);
        se1Var.H(rd5Var, sb);
        List typeParameters2 = rd5Var.getTypeParameters();
        typeParameters2.getClass();
        se1Var.g0(sb, typeParameters2);
    }

    public static ze4 v(z94 z94Var) {
        boolean z = z94Var instanceof if4;
        ze4 ze4Var = ze4.B;
        wh0 wh0Var = wh0.y;
        ze4 ze4Var2 = ze4.y;
        if (z) {
            return ((if4) z94Var).q() == wh0Var ? ze4Var : ze4Var2;
        }
        f51 f51VarH = z94Var.h();
        if4 if4Var = f51VarH instanceof if4 ? (if4) f51VarH : null;
        if (if4Var == null || !(z94Var instanceof fb0)) {
            return ze4Var2;
        }
        fb0 fb0Var = (fb0) z94Var;
        Collection collectionI = fb0Var.i();
        collectionI.getClass();
        boolean zIsEmpty = collectionI.isEmpty();
        ze4 ze4Var3 = ze4.A;
        if (!zIsEmpty && if4Var.p() != ze4Var2) {
            return ze4Var3;
        }
        if (if4Var.q() != wh0Var || t73.d(fb0Var.getVisibility(), cf1.a)) {
            return ze4Var2;
        }
        return fb0Var.p() == ze4Var ? ze4Var : ze4Var3;
    }

    public final void A(mi0 mi0Var, StringBuilder sb) {
        List listP0 = mi0Var.p0();
        listP0.getClass();
        List parameters = mi0Var.o().getParameters();
        parameters.getClass();
        if (u() && mi0Var.B() && parameters.size() > listP0.size()) {
            sb.append(" /*captured type parameters: ");
            a0(sb, parameters.subList(listP0.size(), parameters.size()));
            sb.append("*/");
        }
    }

    public final String B(pq0 pq0Var) {
        p30 p30Var = this.a.v;
        wj3 wj3Var = ve1.Y[20];
        p30Var.getClass();
        wj3Var.getClass();
        Function1 function1 = (Function1) ((bv4) p30Var).a;
        if (function1 != null) {
            return (String) function1.invoke(pq0Var);
        }
        if (pq0Var instanceof xk) {
            Iterable iterable = (Iterable) ((pq0) ((xk) pq0Var)).a;
            ArrayList arrayList = new ArrayList();
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                String strB = B((pq0) it.next());
                if (strB != null) {
                    arrayList.add(strB);
                }
            }
            return gl0.H0(arrayList, ", ", "{", "}", null, 56);
        }
        if (pq0Var instanceof ad) {
            return m17.z0(x((rc) ((pq0) ((ad) pq0Var)).a, null), "@");
        }
        if (!(pq0Var instanceof yh3)) {
            return pq0Var.toString();
        }
        xh3 xh3Var = (xh3) ((pq0) ((yh3) pq0Var)).a;
        if (xh3Var instanceof vh3) {
            return ((vh3) xh3Var).a + "::class";
        }
        if (!(xh3Var instanceof wh3)) {
            c82.b();
            return null;
        }
        xh0 xh0Var = ((wh3) xh3Var).a;
        String strI = xh0Var.a.a().a.a;
        int i = xh0Var.b;
        for (int i2 = 0; i2 < i; i2++) {
            strI = d37.i('>', "kotlin.Array<", strI);
        }
        return dr0.t(strI, "::class");
    }

    public final void C(StringBuilder sb, List list) {
        if (list.isEmpty()) {
            return;
        }
        sb.append("context(");
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            int i2 = i + 1;
            so3 so3Var = (so3) it.next();
            y(sb, so3Var, xc.RECEIVER);
            vn3 type = so3Var.getType();
            type.getClass();
            sb.append(G(type));
            if (i == list.size() - 1) {
                sb.append(") ");
            } else {
                sb.append(", ");
            }
            i = i2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0051 */
    /* JADX WARN: Code duplicated, block: B:15:0x0053 */
    /* JADX WARN: Code duplicated, block: B:17:0x006b */
    /* JADX WARN: Code duplicated, block: B:18:0x0074 */
    public final void D(StringBuilder sb, bq6 bq6Var) {
        p30 p30Var;
        y(sb, bq6Var, null);
        if (a51.n(bq6Var)) {
            boolean z = bq6Var instanceof xt1;
            ve1 ve1Var = this.a;
            if (z && ((xt1) bq6Var).A.y) {
                p30 p30Var2 = ve1Var.V;
                wj3 wj3Var = ve1.Y[47];
                p30Var2.getClass();
                wj3Var.getClass();
                if (((Boolean) ((bv4) p30Var2).a).booleanValue()) {
                    au1 au1Var = au1.a;
                    if (z) {
                        boolean z2 = ((xt1) bq6Var).A.y;
                    }
                    eh7 eh7VarL = bq6Var.L();
                    eh7VarL.getClass();
                    sb.append(E(((yt1) eh7VarL).b[0]));
                } else {
                    if (z) {
                        p30Var = ve1Var.X;
                        wj3 wj3Var2 = ve1.Y[49];
                        p30Var.getClass();
                        wj3Var2.getClass();
                        if (((Boolean) ((bv4) p30Var).a).booleanValue()) {
                            sb.append(bq6Var.L().toString());
                        } else {
                            sb.append(((xt1) bq6Var).E);
                        }
                    } else {
                        sb.append(bq6Var.L().toString());
                    }
                    sb.append(X(bq6Var.z()));
                }
            } else {
                if (z) {
                    p30Var = ve1Var.X;
                    wj3 wj3Var3 = ve1.Y[49];
                    p30Var.getClass();
                    wj3Var3.getClass();
                    if (((Boolean) ((bv4) p30Var).a).booleanValue()) {
                        sb.append(((xt1) bq6Var).E);
                    } else {
                        sb.append(bq6Var.L().toString());
                    }
                } else {
                    sb.append(bq6Var.L().toString());
                }
                sb.append(X(bq6Var.z()));
            }
        } else {
            eh7 eh7VarL2 = bq6Var.L();
            li0 li0VarA = bq6Var.L().a();
            aw4 aw4VarC = ua1.c(bq6Var, li0VarA instanceof mi0 ? (mi0) li0VarA : null, 0);
            if (aw4VarC == null) {
                sb.append(Y(eh7VarL2));
                sb.append(X(bq6Var.z()));
            } else {
                T(sb, aw4VarC);
            }
        }
        if (bq6Var.N()) {
            sb.append("?");
        }
        if (bq6Var instanceof sc1) {
            sb.append(" & Any");
        }
    }

    public final String E(String str) {
        int iOrdinal = s().ordinal();
        if (iOrdinal == 0) {
            return str;
        }
        if (iOrdinal == 1) {
            return dr0.j("<font color=red><b>", str, "</b></font>");
        }
        c82.b();
        return null;
    }

    public final String F(String str, String str2, gn3 gn3Var) {
        str.getClass();
        str2.getClass();
        if (x78.H(str, str2)) {
            return u17.h0(str2, "(", false) ? dr0.j("(", str, ")!") : str.concat("!");
        }
        String strK0 = m17.K0(p().b(gn3Var.j(uy6.C), this), "Collection");
        String strZ = x78.z(str, strK0.concat("Mutable"), str2, strK0, strK0.concat("(Mutable)"));
        if (strZ != null) {
            return strZ;
        }
        String strZ2 = x78.z(str, strK0.concat("MutableMap.MutableEntry"), str2, strK0.concat("Map.Entry"), strK0.concat("(Mutable)Map.(Mutable)Entry"));
        if (strZ2 != null) {
            return strZ2;
        }
        String strK1 = m17.K0(p().b(gn3Var.k("Array"), this), "Array");
        String strZ3 = x78.z(str, strK1.concat(o("Array<")), str2, strK1.concat(o("Array<out ")), strK1.concat(o("Array<(out) ")));
        if (strZ3 != null) {
            return strZ3;
        }
        return "(" + str + ".." + str2 + ')';
    }

    public final String G(vn3 vn3Var) {
        String strW = W(vn3Var);
        return ((!h0(vn3Var) || oi7.e(vn3Var)) && !(vn3Var instanceof sc1)) ? strW : d37.i(')', "(", strW);
    }

    public final void H(ds7 ds7Var, StringBuilder sb) {
        pq0 pq0VarG;
        String strB;
        p30 p30Var = this.a.u;
        wj3 wj3Var = ve1.Y[19];
        p30Var.getClass();
        wj3Var.getClass();
        if (!((Boolean) ((bv4) p30Var).a).booleanValue() || (pq0VarG = ds7Var.G()) == null || (strB = B(pq0VarG)) == null) {
            return;
        }
        sb.append(" = ");
        sb.append(o(strB));
    }

    public final String I(String str) {
        int iOrdinal = s().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 1) {
                c82.b();
                return null;
            }
            p30 p30Var = this.a.W;
            wj3 wj3Var = ve1.Y[48];
            p30Var.getClass();
            wj3Var.getClass();
            if (!((Boolean) ((bv4) p30Var).a).booleanValue()) {
                return dr0.j("<b>", str, "</b>");
            }
        }
        return str;
    }

    public final void J(fb0 fb0Var, StringBuilder sb) {
        String str;
        if (q().contains(te1.MEMBER_KIND) && u() && fb0Var.k() != 1) {
            sb.append("/*");
            int iK = fb0Var.k();
            if (iK == 1) {
                str = "DECLARATION";
            } else if (iK == 2) {
                str = "FAKE_OVERRIDE";
            } else if (iK == 3) {
                str = "DELEGATION";
            } else {
                if (iK != 4) {
                    throw null;
                }
                str = "SYNTHESIZED";
            }
            sb.append(u53.G(str));
            sb.append("*/ ");
        }
    }

    public final void K(z94 z94Var, StringBuilder sb) {
        N(sb, z94Var.isExternal(), "external");
        boolean z = false;
        N(sb, q().contains(te1.EXPECT) && z94Var.A(), "expect");
        if (q().contains(te1.ACTUAL) && z94Var.m0()) {
            z = true;
        }
        N(sb, z, "actual");
    }

    public final void L(ze4 ze4Var, StringBuilder sb, ze4 ze4Var2) {
        p30 p30Var = this.a.p;
        wj3 wj3Var = ve1.Y[14];
        p30Var.getClass();
        wj3Var.getClass();
        if (((Boolean) ((bv4) p30Var).a).booleanValue() || ze4Var != ze4Var2) {
            N(sb, q().contains(te1.MODALITY), u53.G(ze4Var.name()));
        }
    }

    public final void M(fb0 fb0Var, StringBuilder sb) {
        if (ye1.r(fb0Var) && fb0Var.p() == ze4.y) {
            return;
        }
        p30 p30Var = this.a.B;
        wj3 wj3Var = ve1.Y[26];
        p30Var.getClass();
        wj3Var.getClass();
        if (((vy4) ((bv4) p30Var).a) == vy4.x && fb0Var.p() == ze4.A && !fb0Var.i().isEmpty()) {
            return;
        }
        ze4 ze4VarP = fb0Var.p();
        ze4VarP.getClass();
        L(ze4VarP, sb, v(fb0Var));
    }

    public final void N(StringBuilder sb, boolean z, String str) {
        if (z) {
            sb.append(I(str));
            sb.append(" ");
        }
    }

    public final String O(vi4 vi4Var, boolean z) {
        String strO = o(x78.x(vi4Var));
        p30 p30Var = this.a.W;
        wj3 wj3Var = ve1.Y[48];
        p30Var.getClass();
        wj3Var.getClass();
        return (((Boolean) ((bv4) p30Var).a).booleanValue() && s() == u16.y && z) ? dr0.j("<b>", strO, "</b>") : strO;
    }

    public final void P(f51 f51Var, StringBuilder sb, boolean z) {
        vi4 name = f51Var.getName();
        name.getClass();
        sb.append(O(name, z));
    }

    public final void Q(StringBuilder sb, vn3 vn3Var) {
        ln7 ln7VarD0 = vn3Var.d0();
        v0 v0Var = ln7VarD0 instanceof v0 ? (v0) ln7VarD0 : null;
        if (v0Var == null) {
            R(sb, vn3Var);
            return;
        }
        bq6 bq6Var = v0Var.z;
        bq6 bq6Var2 = v0Var.y;
        ve1 ve1Var = this.a;
        p30 p30Var = ve1Var.R;
        wj3[] wj3VarArr = ve1.Y;
        wj3 wj3Var = wj3VarArr[42];
        p30Var.getClass();
        wj3Var.getClass();
        boolean zBooleanValue = ((Boolean) ((bv4) p30Var).a).booleanValue();
        s16 s16Var = u16.y;
        if (zBooleanValue) {
            R(sb, bq6Var2);
            p30 p30Var2 = ve1Var.S;
            wj3 wj3Var2 = wj3VarArr[43];
            p30Var2.getClass();
            wj3Var2.getClass();
            if (((Boolean) ((bv4) p30Var2).a).booleanValue()) {
                if (s() == s16Var) {
                    sb.append("<font color=\"808080\"><i>");
                }
                sb.append(" /* ");
                sb.append("from: ");
                R(sb, bq6Var);
                sb.append(" */");
                if (s() == s16Var) {
                    sb.append("</i></font>");
                    return;
                }
                return;
            }
            return;
        }
        R(sb, bq6Var);
        p30 p30Var3 = ve1Var.Q;
        wj3 wj3Var3 = wj3VarArr[41];
        p30Var3.getClass();
        wj3Var3.getClass();
        if (((Boolean) ((bv4) p30Var3).a).booleanValue()) {
            if (s() == s16Var) {
                sb.append("<font color=\"808080\"><i>");
            }
            sb.append(" /* ");
            sb.append("= ");
            R(sb, bq6Var2);
            sb.append(" */");
            if (s() == s16Var) {
                sb.append("</i></font>");
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:90:0x019b */
    public final void R(StringBuilder sb, vn3 vn3Var) {
        vi4 vi4VarG;
        String strO;
        boolean z;
        ve1 ve1Var = this.a;
        if ((vn3Var instanceof gq3) && ve1Var.o()) {
            gw3 gw3Var = ((gq3) vn3Var).A;
            if (((fw3) gw3Var).z == hw3.x || ((fw3) gw3Var).z == hw3.y) {
                sb.append("<Not computed yet>");
                return;
            }
        }
        ln7 ln7VarD0 = vn3Var.d0();
        if (ln7VarD0 instanceof ab2) {
            sb.append(((ab2) ln7VarD0).q0(this, this));
            return;
        }
        if (!(ln7VarD0 instanceof bq6)) {
            c82.b();
            return;
        }
        bq6 bq6Var = (bq6) ln7VarD0;
        if (bq6Var.equals(oi7.b) || bq6Var.L() == oi7.a.y) {
            sb.append("???");
            return;
        }
        eh7 eh7VarL = bq6Var.L();
        if ((eh7VarL instanceof yt1) && ((yt1) eh7VarL).a == zt1.G) {
            p30 p30Var = ve1Var.t;
            wj3 wj3Var = ve1.Y[18];
            p30Var.getClass();
            wj3Var.getClass();
            if (!((Boolean) ((bv4) p30Var).a).booleanValue()) {
                sb.append("???");
                return;
            }
            eh7 eh7VarL2 = bq6Var.L();
            eh7VarL2.getClass();
            sb.append(E(((yt1) eh7VarL2).b[0]));
            return;
        }
        if (a51.n(bq6Var)) {
            D(sb, bq6Var);
            return;
        }
        if (!h0(bq6Var)) {
            D(sb, bq6Var);
            return;
        }
        int length = sb.length();
        ((se1) this.b.getValue()).y(sb, bq6Var, null);
        boolean z2 = sb.length() != length;
        vn3 vn3VarS = to.s(bq6Var);
        List listO = to.o(bq6Var);
        li0 li0VarA = bq6Var.L().a();
        boolean zD = t73.d(li0VarA != null ? to.p(li0VarA) : null, cl2.c);
        boolean zN = bq6Var.N();
        boolean z3 = zN || (z2 && vn3VarS != null);
        if (z3) {
            if (zD) {
                sb.insert(length, '(');
            } else {
                if (z2) {
                    f66.u(m17.t0(sb));
                    if (sb.charAt(sb.length() - 2) != ')') {
                        sb.insert(sb.length() - 1, "()");
                    }
                }
                sb.append("(");
            }
        }
        N(sb, zD, "suspend");
        if (!listO.isEmpty()) {
            sb.append("context(");
            Iterator it = listO.subList(0, listO.size() - 1).iterator();
            while (it.hasNext()) {
                Q(sb, (vn3) it.next());
                sb.append(", ");
            }
            Q(sb, (vn3) gl0.J0(listO));
            sb.append(") ");
        }
        if (vn3VarS != null) {
            if (!h0(vn3VarS) || vn3VarS.N()) {
                li0 li0VarA2 = vn3VarS.L().a();
                if (t73.d(li0VarA2 != null ? to.p(li0VarA2) : null, cl2.c) || !vn3VarS.getAnnotations().isEmpty() || (vn3VarS instanceof sc1)) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = true;
            }
            if (z) {
                sb.append("(");
            }
            Q(sb, vn3VarS);
            if (z) {
                sb.append(")");
            }
            sb.append(".");
        }
        sb.append("(");
        if (!to.w(bq6Var) || bq6Var.getAnnotations().w(uy6.p) == null || bq6Var.z().size() > 1) {
            int i = 0;
            for (ei7 ei7Var : to.v(bq6Var)) {
                int i2 = i + 1;
                if (i > 0) {
                    sb.append(", ");
                }
                p30 p30Var2 = ve1Var.U;
                wj3 wj3Var2 = ve1.Y[45];
                p30Var2.getClass();
                wj3Var2.getClass();
                if (((Boolean) ((bv4) p30Var2).a).booleanValue()) {
                    vn3 vn3VarB = ei7Var.b();
                    vn3VarB.getClass();
                    vi4VarG = to.g(vn3VarB);
                } else {
                    vi4VarG = null;
                }
                if (vi4VarG != null) {
                    sb.append(O(vi4VarG, false));
                    sb.append(": ");
                }
                ei7Var.getClass();
                StringBuilder sb2 = new StringBuilder();
                gl0.G0(hl0.S(ei7Var), sb2, ", ", null, null, new re1(this, 0), 60);
                sb.append(sb2.toString());
                i = i2;
            }
        } else {
            sb.append("???");
        }
        sb.append(") ");
        int iOrdinal = s().ordinal();
        if (iOrdinal == 0) {
            strO = o("->");
        } else {
            if (iOrdinal != 1) {
                c82.b();
                return;
            }
            strO = "&rarr;";
        }
        sb.append(strO);
        sb.append(" ");
        to.w(bq6Var);
        vn3 vn3VarB2 = ((ei7) gl0.J0(bq6Var.z())).b();
        vn3VarB2.getClass();
        Q(sb, vn3VarB2);
        if (z3) {
            sb.append(")");
        }
        if (zN) {
            sb.append("?");
        }
    }

    public final void S(fb0 fb0Var, StringBuilder sb) {
        if (q().contains(te1.OVERRIDE) && !fb0Var.i().isEmpty()) {
            p30 p30Var = this.a.B;
            wj3 wj3Var = ve1.Y[26];
            p30Var.getClass();
            wj3Var.getClass();
            if (((vy4) ((bv4) p30Var).a) != vy4.y) {
                N(sb, true, "override");
                if (u()) {
                    sb.append("/*");
                    sb.append(fb0Var.i().size());
                    sb.append("*/ ");
                }
            }
        }
    }

    public final void T(StringBuilder sb, aw4 aw4Var) {
        aw4 aw4Var2 = (aw4) aw4Var.z;
        mi0 mi0Var = (mi0) aw4Var.x;
        if (aw4Var2 != null) {
            T(sb, aw4Var2);
            sb.append('.');
            vi4 name = mi0Var.getName();
            name.getClass();
            sb.append(O(name, false));
        } else {
            eh7 eh7VarO = mi0Var.o();
            eh7VarO.getClass();
            sb.append(Y(eh7VarO));
        }
        sb.append(X((List) aw4Var.y));
    }

    public final void U(fb0 fb0Var, StringBuilder sb) {
        so3 so3VarU;
        p30 p30Var = this.a.F;
        wj3 wj3Var = ve1.Y[30];
        p30Var.getClass();
        wj3Var.getClass();
        if (((Boolean) ((bv4) p30Var).a).booleanValue() && (so3VarU = fb0Var.U()) != null) {
            sb.append(" on ");
            vn3 type = so3VarU.getType();
            type.getClass();
            sb.append(W(type));
        }
    }

    public final String W(vn3 vn3Var) {
        vn3Var.getClass();
        StringBuilder sb = new StringBuilder();
        p30 p30Var = this.a.y;
        wj3 wj3Var = ve1.Y[23];
        p30Var.getClass();
        wj3Var.getClass();
        Q(sb, (vn3) ((Function1) ((bv4) p30Var).a).invoke(vn3Var));
        return sb.toString();
    }

    public final String X(List list) {
        list.getClass();
        if (list.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(o("<"));
        gl0.G0(list, sb, ", ", null, null, new re1(this, 0), 60);
        sb.append(o(">"));
        return sb.toString();
    }

    public final String Y(eh7 eh7Var) {
        eh7Var.getClass();
        li0 li0VarA = eh7Var.a();
        if ((li0VarA instanceof ai7) || (li0VarA instanceof if4) || (li0VarA instanceof bg1)) {
            li0VarA.getClass();
            return au1.f(li0VarA) ? li0VarA.o().toString() : p().b(li0VarA, this);
        }
        if (li0VarA == null) {
            return eh7Var instanceof o73 ? ((o73) eh7Var).f(qc.N) : eh7Var.toString();
        }
        jf4.q(li0VarA.getClass(), "Unexpected classifier: ");
        return null;
    }

    public final void Z(ai7 ai7Var, StringBuilder sb, boolean z) {
        if (z) {
            sb.append(o("<"));
        }
        if (u()) {
            sb.append("/*");
            sb.append(ai7Var.getIndex());
            sb.append("*/ ");
        }
        N(sb, ai7Var.v(), "reified");
        String str = ai7Var.C().x;
        boolean z2 = true;
        N(sb, str.length() > 0, str);
        y(sb, ai7Var, null);
        P(ai7Var, sb, z);
        int size = ai7Var.getUpperBounds().size();
        if ((size > 1 && !z) || size == 1) {
            vn3 vn3Var = (vn3) ai7Var.getUpperBounds().iterator().next();
            if (vn3Var == null) {
                gn3.a(141);
                throw null;
            }
            if (!gn3.y(vn3Var) || !vn3Var.N()) {
                sb.append(" : ");
                sb.append(W(vn3Var));
            }
        } else if (z) {
            for (vn3 vn3Var2 : ai7Var.getUpperBounds()) {
                if (vn3Var2 == null) {
                    gn3.a(141);
                    throw null;
                }
                if (!gn3.y(vn3Var2) || !vn3Var2.N()) {
                    if (z2) {
                        sb.append(" : ");
                    } else {
                        sb.append(" & ");
                    }
                    sb.append(W(vn3Var2));
                    z2 = false;
                }
            }
        }
        if (z) {
            sb.append(o(">"));
        }
    }

    @Override // defpackage.ue1
    public final void a() {
        this.a.a();
    }

    public final void a0(StringBuilder sb, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Z((ai7) it.next(), sb, false);
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
    }

    @Override // defpackage.ue1
    public final void b() {
        this.a.b();
    }

    public final void b0(StringBuilder sb, List list, boolean z) {
        p30 p30Var = this.a.w;
        wj3 wj3Var = ve1.Y[21];
        p30Var.getClass();
        wj3Var.getClass();
        if (((Boolean) ((bv4) p30Var).a).booleanValue() || list.isEmpty()) {
            return;
        }
        sb.append(o("<"));
        a0(sb, list);
        sb.append(o(">"));
        if (z) {
            sb.append(" ");
        }
    }

    @Override // defpackage.ue1
    public final void c() {
        this.a.c();
    }

    public final void c0(ds7 ds7Var, StringBuilder sb, boolean z) {
        if (z || !(ds7Var instanceof bs7)) {
            sb.append(I(ds7Var.T() ? "var" : "val"));
            sb.append(" ");
        }
    }

    @Override // defpackage.ue1
    public final void d(Set set) {
        set.getClass();
        this.a.d(set);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0066 */
    public final void d0(bs7 bs7Var, boolean z, StringBuilder sb, boolean z2) {
        boolean z3;
        if (z2) {
            sb.append(I("value-parameter"));
            sb.append(" ");
        }
        if (u()) {
            sb.append("/*");
            sb.append(bs7Var.D);
            sb.append("*/ ");
        }
        y(sb, bs7Var, null);
        N(sb, bs7Var.F, "crossinline");
        N(sb, bs7Var.G, "noinline");
        ve1 ve1Var = this.a;
        p30 p30Var = ve1Var.r;
        wj3[] wj3VarArr = ve1.Y;
        wj3 wj3Var = wj3VarArr[16];
        p30Var.getClass();
        wj3Var.getClass();
        if (((Boolean) ((bv4) p30Var).a).booleanValue()) {
            db0 db0VarL1 = bs7Var.l1();
            jh0 jh0Var = db0VarL1 instanceof jh0 ? (jh0) db0VarL1 : null;
            if (jh0Var == null || !jh0Var.b0) {
                z3 = false;
            } else {
                z3 = true;
            }
        } else {
            z3 = false;
        }
        if (z3) {
            p30 p30Var2 = ve1Var.s;
            wj3 wj3Var2 = wj3VarArr[17];
            p30Var2.getClass();
            wj3Var2.getClass();
            N(sb, ((Boolean) ((bv4) p30Var2).a).booleanValue(), "actual");
        }
        vn3 type = bs7Var.getType();
        type.getClass();
        vn3 vn3Var = bs7Var.H;
        vn3 vn3Var2 = vn3Var == null ? type : vn3Var;
        N(sb, vn3Var != null, "vararg");
        if (z3 || (z2 && !r())) {
            c0(bs7Var, sb, z3);
        }
        if (z) {
            P(bs7Var, sb, z2);
            sb.append(": ");
        }
        sb.append(W(vn3Var2));
        H(bs7Var, sb);
        if (u() && vn3Var != null) {
            sb.append(" /*");
            sb.append(W(type));
            sb.append("*/");
        }
        p30 p30Var3 = ve1Var.z;
        wj3 wj3Var3 = wj3VarArr[24];
        p30Var3.getClass();
        wj3Var3.getClass();
        if (((Function1) ((bv4) p30Var3).a) != null) {
            if (ve1Var.o() ? bs7Var.k1() : af1.a(bs7Var)) {
                StringBuilder sb2 = new StringBuilder(" = ");
                p30 p30Var4 = ve1Var.z;
                wj3 wj3Var4 = wj3VarArr[24];
                p30Var4.getClass();
                wj3Var4.getClass();
                Function1 function1 = (Function1) ((bv4) p30Var4).a;
                function1.getClass();
                sb2.append((String) function1.invoke(bs7Var));
                sb.append(sb2.toString());
            }
        }
    }

    @Override // defpackage.ue1
    public final void e(LinkedHashSet linkedHashSet) {
        this.a.e(linkedHashSet);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0029 */
    public final void e0(StringBuilder sb, List list, boolean z) {
        boolean z2;
        p30 p30Var = this.a.E;
        wj3 wj3Var = ve1.Y[29];
        p30Var.getClass();
        wj3Var.getClass();
        int iOrdinal = ((q05) ((bv4) p30Var).a).ordinal();
        if (iOrdinal == 0) {
            z2 = true;
        } else {
            if (iOrdinal != 1) {
                if (iOrdinal != 2) {
                    c82.b();
                    return;
                }
            } else if (!z) {
                z2 = true;
            }
            z2 = false;
        }
        int size = list.size();
        t().getClass();
        sb.getClass();
        sb.append("(");
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            int i2 = i + 1;
            bs7 bs7Var = (bs7) it.next();
            t().getClass();
            bs7Var.getClass();
            d0(bs7Var, z2, sb, false);
            t().getClass();
            if (i != size - 1) {
                sb.append(", ");
            }
            i = i2;
        }
        t().getClass();
        sb.append(")");
    }

    @Override // defpackage.ue1
    public final void f() {
        this.a.f();
    }

    public final boolean f0(bf1 bf1Var, StringBuilder sb) {
        if (!q().contains(te1.VISIBILITY)) {
            return false;
        }
        ve1 ve1Var = this.a;
        p30 p30Var = ve1Var.n;
        wj3[] wj3VarArr = ve1.Y;
        wj3 wj3Var = wj3VarArr[12];
        p30Var.getClass();
        wj3Var.getClass();
        if (((Boolean) ((bv4) p30Var).a).booleanValue()) {
            bf1Var = cf1.f(bf1Var.a.l());
        }
        p30 p30Var2 = ve1Var.o;
        wj3 wj3Var2 = wj3VarArr[13];
        p30Var2.getClass();
        wj3Var2.getClass();
        if (!((Boolean) ((bv4) p30Var2).a).booleanValue() && t73.d(bf1Var, cf1.j)) {
            return false;
        }
        sb.append(I(bf1Var.a.d()));
        sb.append(" ");
        return true;
    }

    @Override // defpackage.ue1
    public final void g(q05 q05Var) {
        this.a.g(q05Var);
    }

    public final void g0(StringBuilder sb, List list) {
        p30 p30Var = this.a.w;
        wj3 wj3Var = ve1.Y[21];
        p30Var.getClass();
        wj3Var.getClass();
        if (((Boolean) ((bv4) p30Var).a).booleanValue()) {
            return;
        }
        ArrayList arrayList = new ArrayList(0);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ai7 ai7Var = (ai7) it.next();
            List upperBounds = ai7Var.getUpperBounds();
            upperBounds.getClass();
            for (vn3 vn3Var : gl0.x0(1, upperBounds)) {
                StringBuilder sb2 = new StringBuilder();
                vi4 name = ai7Var.getName();
                name.getClass();
                sb2.append(O(name, false));
                sb2.append(" : ");
                vn3Var.getClass();
                sb2.append(W(vn3Var));
                arrayList.add(sb2.toString());
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        sb.append(" ");
        sb.append(I("where"));
        sb.append(" ");
        gl0.G0(arrayList, sb, ", ", null, null, null, 124);
    }

    @Override // defpackage.ue1
    public final void h(ni0 ni0Var) {
        this.a.h(ni0Var);
    }

    @Override // defpackage.ue1
    public final void i() {
        this.a.i();
    }

    @Override // defpackage.ue1
    public final void j() {
        this.a.j();
    }

    @Override // defpackage.ue1
    public final Set k() {
        return this.a.k();
    }

    @Override // defpackage.ue1
    public final void l() {
        this.a.l();
    }

    @Override // defpackage.ue1
    public final void m() {
        this.a.m();
    }

    public final String o(String str) {
        return s().a(str);
    }

    public final ni0 p() {
        p30 p30Var = this.a.b;
        ve1.Y[0].getClass();
        return (ni0) ((bv4) p30Var).a;
    }

    public final Set q() {
        p30 p30Var = this.a.e;
        wj3 wj3Var = ve1.Y[3];
        p30Var.getClass();
        wj3Var.getClass();
        return (Set) ((bv4) p30Var).a;
    }

    public final boolean r() {
        p30 p30Var = this.a.f;
        wj3 wj3Var = ve1.Y[4];
        p30Var.getClass();
        wj3Var.getClass();
        return ((Boolean) ((bv4) p30Var).a).booleanValue();
    }

    public final u16 s() {
        p30 p30Var = this.a.D;
        wj3 wj3Var = ve1.Y[28];
        p30Var.getClass();
        wj3Var.getClass();
        return (u16) ((bv4) p30Var).a;
    }

    public final qe1 t() {
        p30 p30Var = this.a.C;
        wj3 wj3Var = ve1.Y[27];
        p30Var.getClass();
        wj3Var.getClass();
        return (qe1) ((bv4) p30Var).a;
    }

    public final boolean u() {
        p30 p30Var = this.a.j;
        wj3 wj3Var = ve1.Y[8];
        p30Var.getClass();
        wj3Var.getClass();
        return ((Boolean) ((bv4) p30Var).a).booleanValue();
    }

    public final String w(f51 f51Var) {
        f51 f51VarH;
        String str;
        f51Var.getClass();
        StringBuilder sb = new StringBuilder();
        f51Var.H(new no2(this), sb);
        ve1 ve1Var = this.a;
        p30 p30Var = ve1Var.c;
        wj3[] wj3VarArr = ve1.Y;
        wj3VarArr[1].getClass();
        if (((Boolean) ((bv4) p30Var).a).booleanValue() && !(f51Var instanceof oz4) && !(f51Var instanceof yp3) && (f51VarH = f51Var.h()) != null && !(f51VarH instanceof nf4)) {
            sb.append(" ");
            int iOrdinal = s().ordinal();
            if (iOrdinal == 0) {
                str = "defined in";
            } else {
                if (iOrdinal != 1) {
                    c82.b();
                    return null;
                }
                str = "<i>defined in</i>";
            }
            sb.append(str);
            sb.append(" ");
            of2 of2VarG = ye1.g(f51VarH);
            of2VarG.getClass();
            sb.append(of2VarG.c() ? "root package" : o(x78.y(of2.e(of2VarG))));
            p30 p30Var2 = ve1Var.d;
            wj3VarArr[2].getClass();
            if (((Boolean) ((bv4) p30Var2).a).booleanValue() && (f51VarH instanceof oz4) && (f51Var instanceof h51)) {
                ((h51) f51Var).e().getClass();
            }
        }
        return sb.toString();
    }

    public final String x(rc rcVar, xc xcVar) {
        jh0 jh0VarI0;
        List listK;
        rcVar.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append('@');
        if (xcVar != null) {
            sb.append(xcVar.x + ':');
        }
        vn3 type = rcVar.getType();
        sb.append(W(type));
        ve1 ve1Var = this.a;
        if (ve1Var.n().x) {
            Map mapG = rcVar.g();
            p30 p30Var = ve1Var.I;
            wj3 wj3Var = ve1.Y[33];
            p30Var.getClass();
            wj3Var.getClass();
            List list = null;
            if4 if4VarD = ((Boolean) ((bv4) p30Var).a).booleanValue() ? af1.d(rcVar) : null;
            if (if4VarD != null && (jh0VarI0 = if4VarD.i0()) != null && (listK = jh0VarI0.K()) != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : listK) {
                    if (((bs7) obj).k1()) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(il0.j0(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((bs7) it.next()).getName());
                }
                list = arrayList2;
            }
            if (list == null) {
                list = dr1.x;
            }
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : list) {
                if (!mapG.containsKey((vi4) obj2)) {
                    arrayList3.add(obj2);
                }
            }
            ArrayList arrayList4 = new ArrayList(il0.j0(arrayList3, 10));
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                arrayList4.add(((vi4) it2.next()).b() + " = ...");
            }
            Set<Map.Entry> setEntrySet = mapG.entrySet();
            ArrayList arrayList5 = new ArrayList(il0.j0(setEntrySet, 10));
            for (Map.Entry entry : setEntrySet) {
                vi4 vi4Var = (vi4) entry.getKey();
                pq0 pq0Var = (pq0) entry.getValue();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(vi4Var.b());
                sb2.append(" = ");
                sb2.append(!list.contains(vi4Var) ? B(pq0Var) : "...");
                arrayList5.add(sb2.toString());
            }
            List listV0 = gl0.V0(gl0.N0(arrayList4, arrayList5));
            if (ve1Var.n().y || !listV0.isEmpty()) {
                gl0.G0(listV0, sb, ", ", "(", ")", null, 112);
            }
        }
        if (u() && (a51.n(type) || (type.L().a() instanceof pp4))) {
            sb.append(" /* annotation class not found */");
        }
        return sb.toString();
    }

    public final void y(StringBuilder sb, jc jcVar, xc xcVar) {
        Set setK;
        if (q().contains(te1.ANNOTATIONS)) {
            boolean z = jcVar instanceof vn3;
            ve1 ve1Var = this.a;
            if (z) {
                setK = ve1Var.k();
            } else {
                p30 p30Var = ve1Var.K;
                wj3 wj3Var = ve1.Y[35];
                p30Var.getClass();
                wj3Var.getClass();
                setK = (Set) ((bv4) p30Var).a;
            }
            p30 p30Var2 = ve1Var.M;
            wj3 wj3Var2 = ve1.Y[37];
            p30Var2.getClass();
            wj3Var2.getClass();
            Function1 function1 = (Function1) ((bv4) p30Var2).a;
            for (rc rcVar : jcVar.getAnnotations()) {
                if (!gl0.w0(setK, rcVar.f()) && !t73.d(rcVar.f(), uy6.r) && (function1 == null || ((Boolean) function1.invoke(rcVar)).booleanValue())) {
                    sb.append(x(rcVar, xcVar));
                    p30 p30Var3 = ve1Var.J;
                    wj3 wj3Var3 = ve1.Y[34];
                    p30Var3.getClass();
                    wj3Var3.getClass();
                    if (((Boolean) ((bv4) p30Var3).a).booleanValue()) {
                        sb.append('\n');
                    } else {
                        sb.append(" ");
                    }
                }
            }
        }
    }
}
