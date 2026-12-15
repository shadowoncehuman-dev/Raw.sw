package defpackage;

import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class t76 {
    public static final uh0 a;

    static {
        nf2 nf2Var = new nf2("java.lang.Void");
        a = new uh0(nf2Var.b(), nf2Var.a.f());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static cg3 a(tk2 tk2Var) {
        String strO = f66.o(tk2Var);
        if (strO == null) {
            if (tk2Var instanceof ud5) {
                String strB = af1.i(tk2Var).getName().b();
                strB.getClass();
                strO = ff3.a(strB);
            } else if (tk2Var instanceof yd5) {
                String strB2 = af1.i(tk2Var).getName().b();
                strB2.getClass();
                strO = "set".concat(ff3.b(strB2) ? strB2.substring(2) : u53.f(strB2));
            } else {
                strO = ((g51) tk2Var).getName().b();
                strO.getClass();
            }
        }
        return new cg3(new eg3(strO, zj4.l(tk2Var, 1)));
    }

    public static xq7 b(rd5 rd5Var) {
        rd5Var.getClass();
        rd5 rd5VarI1 = ((rd5) ye1.s(rd5Var)).m16a();
        rd5VarI1.getClass();
        if (rd5VarI1 instanceof zf1) {
            zf1 zf1Var = (zf1) rd5VarI1;
            if5 if5Var = zf1Var.Y;
            wl2 wl2Var = ah3.d;
            wl2Var.getClass();
            ug3 ug3Var = (ug3) x78.o(if5Var, wl2Var);
            if (ug3Var != null) {
                return new ng3(rd5VarI1, if5Var, ug3Var, zf1Var.Z, zf1Var.a0);
            }
        } else if (rd5VarI1 instanceof ta3) {
            ta3 ta3Var = (ta3) rd5VarI1;
            dt6 dt6VarE = ta3Var.e();
            s76 s76Var = dt6VarE instanceof s76 ? (s76) dt6VarE : null;
            qy5 qy5Var = s76Var != null ? s76Var.x : null;
            if (qy5Var instanceof sy5) {
                return new lg3(((sy5) qy5Var).a);
            }
            if (!(qy5Var instanceof vy5)) {
                a66.b(rd5VarI1, " (source = ", qy5Var, "Incorrect resolution sequence for Java field ");
                return null;
            }
            Method method = ((vy5) qy5Var).a;
            yd5 yd5Var = ta3Var.V;
            dt6 dt6VarE2 = yd5Var != null ? yd5Var.e() : null;
            s76 s76Var2 = dt6VarE2 instanceof s76 ? (s76) dt6VarE2 : null;
            qy5 qy5Var2 = s76Var2 != null ? s76Var2.x : null;
            vy5 vy5Var = qy5Var2 instanceof vy5 ? (vy5) qy5Var2 : null;
            return new mg3(method, vy5Var != null ? vy5Var.a : null);
        }
        ud5 ud5VarB = rd5VarI1.b();
        ud5VarB.getClass();
        cg3 cg3VarA = a(ud5VarB);
        yd5 yd5VarC = rd5VarI1.c();
        return new og3(cg3VarA, yd5VarC != null ? a(yd5VarC) : null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static hj7 c(tk2 tk2Var) {
        Method method;
        tk2Var.getClass();
        tk2 tk2VarA = ((tk2) ye1.s(tk2Var)).a();
        tk2VarA.getClass();
        if (!(tk2VarA instanceof ff1)) {
            if (tk2VarA instanceof qa3) {
                dt6 dt6VarE = ((qa3) tk2VarA).e();
                s76 s76Var = dt6VarE instanceof s76 ? (s76) dt6VarE : null;
                qy5 qy5Var = s76Var != null ? s76Var.x : null;
                vy5 vy5Var = qy5Var instanceof vy5 ? (vy5) qy5Var : null;
                if (vy5Var != null && (method = vy5Var.a) != null) {
                    return new ag3(method);
                }
                c82.t(tk2VarA, "Incorrect resolution sequence for Java method ");
                return null;
            }
            if (tk2VarA instanceof da3) {
                dt6 dt6VarE2 = ((da3) tk2VarA).e();
                s76 s76Var2 = dt6VarE2 instanceof s76 ? (s76) dt6VarE2 : null;
                qy5 qy5Var2 = s76Var2 != null ? s76Var2.x : null;
                if (qy5Var2 instanceof py5) {
                    return new zf3(((py5) qy5Var2).a);
                }
                if (qy5Var2 instanceof my5) {
                    Class cls = ((my5) qy5Var2).a;
                    if (cls.isAnnotation()) {
                        return new yf3(cls);
                    }
                }
                a66.b(tk2VarA, " (", qy5Var2, "Incorrect resolution sequence for Java constructor ");
                return null;
            }
            g51 g51Var = (g51) tk2VarA;
            if ((g51Var.getName().equals(vy6.c) && hl0.Q(tk2VarA)) || ((g51Var.getName().equals(vy6.a) && hl0.Q(tk2VarA)) || (t73.d(g51Var.getName(), xj0.e) && tk2VarA.K().isEmpty()))) {
                return a(tk2VarA);
            }
            StringBuilder sb = new StringBuilder("Unknown origin of ");
            sb.append(tk2VarA);
            Object obj = tk2VarA.getClass();
            sb.append(" (");
            sb.append(obj);
            sb.append(')');
            throw new rn3(sb.toString());
        }
        sf1 sf1Var = (sf1) tk2VarA;
        s3 s3VarU = sf1Var.u();
        if (s3VarU instanceof af5) {
            q02 q02Var = bh3.a;
            eg3 eg3VarC = bh3.c((af5) s3VarU, sf1Var.M(), sf1Var.F());
            if (eg3VarC != null) {
                return new cg3(eg3VarC);
            }
        }
        if (s3VarU instanceof ne5) {
            q02 q02Var2 = bh3.a;
            eg3 eg3VarA = bh3.a((ne5) s3VarU, sf1Var.M(), sf1Var.F());
            if (eg3VarA != null) {
                String str = eg3VarA.e;
                String str2 = eg3VarA.f;
                f51 f51VarH = tk2Var.h();
                f51VarH.getClass();
                if (a53.b(f51VarH)) {
                    return new cg3(eg3VarA);
                }
                f51 f51VarH2 = tk2Var.h();
                f51VarH2.getClass();
                if (!a53.c(f51VarH2)) {
                    return new bg3(eg3VarA);
                }
                as0 as0Var = (as0) tk2Var;
                if (as0Var.s()) {
                    if (!t73.d(str, "constructor-impl") || !u17.a0(str2, ")V", false)) {
                        jf4.o(eg3VarA, "Invalid signature: ");
                        return null;
                    }
                } else {
                    if (!t73.d(str, "constructor-impl")) {
                        jf4.o(eg3VarA, "Invalid signature: ");
                        return null;
                    }
                    if4 if4VarT = as0Var.t();
                    if4VarT.getClass();
                    uh0 uh0VarF = af1.f(if4VarT);
                    uh0VarF.getClass();
                    String strB = yh0.b(uh0VarF.b());
                    if (u17.a0(str2, ")V", false)) {
                        String strConcat = m17.A0(str2, "V").concat(strB);
                        str.getClass();
                        eg3VarA = new eg3(str, strConcat);
                    } else if (!u17.a0(str2, strB, false)) {
                        jf4.o(eg3VarA, "Invalid signature: ");
                        return null;
                    }
                }
                return new cg3(eg3VarA);
            }
        }
        return a(tk2VarA);
    }
}
