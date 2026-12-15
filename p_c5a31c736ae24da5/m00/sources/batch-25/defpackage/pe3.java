package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class pe3 implements sd3, sr1, io0 {
    public final ArrayList a;
    public final sc3 b;
    public final Function1 c;
    public final bd3 d;
    public String e;
    public String f;
    public final /* synthetic */ int g;
    public Object h;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public pe3(sc3 sc3Var, Function1 function1, int i) {
        this(sc3Var, function1, (char) 0);
        this.g = i;
        sc3Var.getClass();
        function1.getClass();
        switch (i) {
            case 1:
                this(sc3Var, function1, (char) 0);
                this.h = new LinkedHashMap();
                break;
            case 2:
                this(sc3Var, function1, (char) 0);
                this.h = new ArrayList();
                break;
            default:
                this.a.add("primitive");
                break;
        }
    }

    @Override // defpackage.io0
    public final sr1 A(ya5 ya5Var, int i) {
        ya5Var.getClass();
        return H(J(ya5Var, i), ya5Var.g(i));
    }

    public final void B(ge3 ge3Var) {
        f(qd3.a, ge3Var);
    }

    @Override // defpackage.sr1
    public final void C(String str) {
        str.getClass();
        String str2 = (String) K();
        str2.getClass();
        L(od3.b(str), str2);
    }

    @Override // defpackage.sr1
    public final io0 D(pj6 pj6Var, int i) {
        pj6Var.getClass();
        return b(pj6Var);
    }

    public final void E(pj6 pj6Var, int i, ek3 ek3Var, Object obj) {
        pj6Var.getClass();
        ek3Var.getClass();
        this.a.add(J(pj6Var, i));
        if (ek3Var.d().isNullable()) {
            f(ek3Var, obj);
        } else if (obj == null) {
            d();
        } else {
            f(ek3Var, obj);
        }
    }

    public final void F(Object obj, double d) {
        String str = (String) obj;
        str.getClass();
        L(od3.a(Double.valueOf(d)), str);
        this.d.getClass();
        if (Math.abs(d) <= Double.MAX_VALUE) {
            return;
        }
        Double dValueOf = Double.valueOf(d);
        String string = I().toString();
        string.getClass();
        throw new td3(pb6.V(dValueOf, str, string));
    }

    public final void G(Object obj, float f) {
        String str = (String) obj;
        str.getClass();
        L(od3.a(Float.valueOf(f)), str);
        this.d.getClass();
        if (Math.abs(f) <= Float.MAX_VALUE) {
            return;
        }
        Float fValueOf = Float.valueOf(f);
        String string = I().toString();
        string.getClass();
        throw new td3(pb6.V(fValueOf, str, string));
    }

    public final sr1 H(Object obj, pj6 pj6Var) {
        String str = (String) obj;
        str.getClass();
        pj6Var.getClass();
        if (z07.a(pj6Var)) {
            return new y2(this, str);
        }
        if (pj6Var.isInline() && pj6Var.equals(od3.a)) {
            return new x2(this, str, pj6Var);
        }
        this.a.add(str);
        return this;
    }

    public md3 I() {
        switch (this.g) {
            case 0:
                md3 md3Var = (md3) this.h;
                if (md3Var != null) {
                    return md3Var;
                }
                p70.s("Primitive element has not been recorded. Is call to .encodeXxx is missing in serializer?");
                return null;
            case 1:
                return new ge3((LinkedHashMap) this.h);
            default:
                return new vc3((ArrayList) this.h);
        }
    }

    public final String J(pj6 pj6Var, int i) {
        String strValueOf;
        pj6Var.getClass();
        int i2 = this.g;
        pj6Var.getClass();
        switch (i2) {
            case 2:
                strValueOf = String.valueOf(i);
                break;
            default:
                sc3 sc3Var = this.b;
                sc3Var.getClass();
                vv.A(sc3Var, pj6Var);
                strValueOf = pj6Var.e(i);
                break;
        }
        strValueOf.getClass();
        return strValueOf;
    }

    public final Object K() {
        ArrayList arrayList = this.a;
        if (arrayList.isEmpty()) {
            throw new zj6("No tag in stack for requested element");
        }
        return arrayList.remove(hl0.K(arrayList));
    }

    public void L(md3 md3Var, String str) {
        int i = this.g;
        str.getClass();
        md3Var.getClass();
        switch (i) {
            case 0:
                if (str != "primitive") {
                    p70.s("This output can only consume primitives with 'primitive' tag");
                } else if (((md3) this.h) != null) {
                    p70.s("Primitive element was already recorded. Does call to .encodeXxx happen more than once?");
                } else {
                    this.h = md3Var;
                    this.c.invoke(md3Var);
                }
                break;
            case 1:
                ((LinkedHashMap) this.h).put(str, md3Var);
                break;
            default:
                ((ArrayList) this.h).add(Integer.parseInt(str), md3Var);
                break;
        }
    }

    @Override // defpackage.io0
    public final void a(pj6 pj6Var) {
        pj6Var.getClass();
        if (!this.a.isEmpty()) {
            K();
        }
        this.c.invoke(I());
    }

    @Override // defpackage.sr1
    public final io0 b(pj6 pj6Var) {
        pe3 pe3Var;
        pj6Var.getClass();
        Function1 i1Var = gl0.K0(this.a) == null ? this.c : new i1(1, this);
        a51 a51VarK = pj6Var.k();
        boolean zD = t73.d(a51VarK, w17.s);
        sc3 sc3Var = this.b;
        if (zD || (a51VarK instanceof b85)) {
            pe3Var = new pe3(sc3Var, i1Var, 2);
        } else if (t73.d(a51VarK, w17.t)) {
            pj6 pj6VarE = f66.e(pj6Var.g(0), sc3Var.b);
            a51 a51VarK2 = pj6VarE.k();
            if (!(a51VarK2 instanceof ab5) && !t73.d(a51VarK2, vj6.s)) {
                throw pb6.b(pj6VarE);
            }
            i1Var.getClass();
            xe3 xe3Var = new xe3(sc3Var, i1Var, 1);
            xe3Var.j = true;
            pe3Var = xe3Var;
        } else {
            pe3Var = new pe3(sc3Var, i1Var, 1);
        }
        String str = this.e;
        if (str != null) {
            if (pe3Var instanceof xe3) {
                xe3 xe3Var2 = (xe3) pe3Var;
                xe3Var2.L(od3.b(str), "key");
                String strA = this.f;
                if (strA == null) {
                    strA = pj6Var.a();
                }
                xe3Var2.L(od3.b(strA), "value");
            } else {
                String strA2 = this.f;
                if (strA2 == null) {
                    strA2 = pj6Var.a();
                }
                pe3Var.L(od3.b(strA2), str);
            }
            this.e = null;
            this.f = null;
        }
        return pe3Var;
    }

    public final sc3 c() {
        return this.b;
    }

    @Override // defpackage.sr1
    public final void d() {
        String str = (String) gl0.K0(this.a);
        if (str == null) {
            this.c.invoke(ce3.INSTANCE);
        } else {
            L(ce3.INSTANCE, str);
        }
    }

    @Override // defpackage.io0
    public final boolean e(pj6 pj6Var) {
        pj6Var.getClass();
        this.d.getClass();
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x006a */
    @Override // defpackage.sr1
    public final void f(ek3 ek3Var, Object obj) {
        String strH;
        ek3Var.getClass();
        Object objK0 = gl0.K0(this.a);
        sc3 sc3Var = this.b;
        if (objK0 == null) {
            pj6 pj6VarE = f66.e(ek3Var.d(), sc3Var.b);
            if ((pj6VarE.k() instanceof ab5) || pj6VarE.k() == vj6.s) {
                new pe3(sc3Var, this.c, 0).f(ek3Var, obj);
                return;
            }
        }
        boolean z = ek3Var instanceof tg6;
        th0 th0Var = sc3Var.a.g;
        if (!z) {
            int iOrdinal = th0Var.ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal == 1) {
                    a51 a51VarK = ek3Var.d().k();
                    if (t73.d(a51VarK, w17.r) || t73.d(a51VarK, w17.u)) {
                        strH = hj7.h(sc3Var, ek3Var.d());
                    }
                } else if (iOrdinal != 2) {
                    c82.b();
                    return;
                }
            }
            strH = null;
        } else if (th0Var != th0.x) {
            strH = hj7.h(sc3Var, ek3Var.d());
        } else {
            strH = null;
        }
        if (z) {
            dr0.q(ek3Var);
            obj.getClass();
            throw null;
        }
        if (strH != null) {
            String strA = ek3Var.d().a();
            this.e = strH;
            this.f = strA;
        }
        ek3Var.a(this, obj);
    }

    @Override // defpackage.sr1
    public final void g(double d) {
        F(K(), d);
    }

    @Override // defpackage.sr1
    public final void h(short s) {
        String str = (String) K();
        str.getClass();
        L(od3.a(Short.valueOf(s)), str);
    }

    @Override // defpackage.io0
    public final void i(pj6 pj6Var, int i, long j) {
        pj6Var.getClass();
        L(od3.a(Long.valueOf(j)), J(pj6Var, i));
    }

    @Override // defpackage.sr1
    public final void j(byte b) {
        String str = (String) K();
        str.getClass();
        L(od3.a(Byte.valueOf(b)), str);
    }

    @Override // defpackage.sr1
    public final void k(boolean z) {
        String str = (String) K();
        str.getClass();
        Boolean boolValueOf = Boolean.valueOf(z);
        x43 x43Var = od3.a;
        L(new zd3(boolValueOf, false, null), str);
    }

    @Override // defpackage.sr1
    public final sr1 l(pj6 pj6Var) {
        pj6Var.getClass();
        if (gl0.K0(this.a) == null) {
            return new pe3(this.b, this.c, 0).l(pj6Var);
        }
        if (this.e != null) {
            this.f = pj6Var.a();
        }
        return H(K(), pj6Var);
    }

    @Override // defpackage.io0
    public final void m(pj6 pj6Var, int i, boolean z) {
        pj6Var.getClass();
        String strJ = J(pj6Var, i);
        Boolean boolValueOf = Boolean.valueOf(z);
        x43 x43Var = od3.a;
        L(new zd3(boolValueOf, false, null), strJ);
    }

    @Override // defpackage.io0
    public final void n(pj6 pj6Var, int i, ek3 ek3Var, Object obj) {
        pj6Var.getClass();
        ek3Var.getClass();
        this.a.add(J(pj6Var, i));
        f(ek3Var, obj);
    }

    @Override // defpackage.sr1
    public final void o(float f) {
        G(K(), f);
    }

    @Override // defpackage.io0
    public final void p(pj6 pj6Var, int i, double d) {
        pj6Var.getClass();
        F(J(pj6Var, i), d);
    }

    @Override // defpackage.io0
    public final void q(ya5 ya5Var, int i, byte b) {
        ya5Var.getClass();
        L(od3.a(Byte.valueOf(b)), J(ya5Var, i));
    }

    @Override // defpackage.sr1
    public final void r(char c) {
        String str = (String) K();
        str.getClass();
        L(od3.b(String.valueOf(c)), str);
    }

    @Override // defpackage.io0
    public final void s(ya5 ya5Var, int i, float f) {
        ya5Var.getClass();
        G(J(ya5Var, i), f);
    }

    @Override // defpackage.io0
    public final void t(ya5 ya5Var, int i, short s) {
        ya5Var.getClass();
        L(od3.a(Short.valueOf(s)), J(ya5Var, i));
    }

    @Override // defpackage.io0
    public final void u(int i, int i2, pj6 pj6Var) {
        pj6Var.getClass();
        L(od3.a(Integer.valueOf(i2)), J(pj6Var, i));
    }

    @Override // defpackage.io0
    public final void v(pj6 pj6Var, int i, String str) {
        pj6Var.getClass();
        str.getClass();
        L(od3.b(str), J(pj6Var, i));
    }

    @Override // defpackage.io0
    public final void w(ya5 ya5Var, int i, char c) {
        ya5Var.getClass();
        L(od3.b(String.valueOf(c)), J(ya5Var, i));
    }

    @Override // defpackage.sr1
    public final void x(int i) {
        String str = (String) K();
        str.getClass();
        L(od3.a(Integer.valueOf(i)), str);
    }

    @Override // defpackage.io0
    public void y(pj6 pj6Var, int i, ek3 ek3Var, Object obj) {
        switch (this.g) {
            case 1:
                pj6Var.getClass();
                ek3Var.getClass();
                if (obj != null || this.d.c) {
                    E(pj6Var, i, ek3Var, obj);
                }
                break;
            default:
                E(pj6Var, i, ek3Var, obj);
                break;
        }
    }

    @Override // defpackage.sr1
    public final void z(long j) {
        String str = (String) K();
        str.getClass();
        L(od3.a(Long.valueOf(j)), str);
    }

    public pe3(sc3 sc3Var, Function1 function1, char c) {
        this.a = new ArrayList();
        this.b = sc3Var;
        this.c = function1;
        this.d = sc3Var.a;
    }
}
