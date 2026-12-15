package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class nf1 extends g1 implements f51 {
    public final ke5 B;
    public final g00 C;
    public final dt6 D;
    public final uh0 E;
    public final ze4 F;
    public final bf1 G;
    public final wh0 H;
    public final yh I;
    public final ka4 J;
    public final mf1 K;
    public final zd6 L;
    public final fk6 M;
    public final f51 N;
    public final fw3 O;
    public final gw3 P;
    public final fw3 Q;
    public final hg5 R;
    public final cd S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public nf1(yh yhVar, ke5 ke5Var, wi4 wi4Var, g00 g00Var, dt6 dt6Var) {
        wh0 wh0Var;
        fk6 fk6Var;
        super((iw3) ((df1) yhVar.a).a, yh7.n(wi4Var, ke5Var.B).f());
        yhVar.getClass();
        ke5Var.getClass();
        wi4Var.getClass();
        dt6Var.getClass();
        this.B = ke5Var;
        this.C = g00Var;
        this.D = dt6Var;
        this.E = yh7.n(wi4Var, ke5Var.B);
        this.F = vo4.m((cf5) ya2.e.c(ke5Var.A));
        this.G = q40.k((gg5) ya2.d.c(ke5Var.A));
        je5 je5Var = (je5) ya2.f.c(ke5Var.A);
        int i = je5Var == null ? -1 : ng5.b[je5Var.ordinal()];
        wh0 wh0Var2 = wh0.z;
        wh0 wh0Var3 = wh0.x;
        switch (i) {
            case 1:
            default:
                wh0Var = wh0Var3;
                break;
            case 2:
                wh0Var3 = wh0.y;
                wh0Var = wh0Var3;
                break;
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                wh0Var = wh0Var2;
                break;
            case 4:
                wh0Var3 = wh0.A;
                wh0Var = wh0Var3;
                break;
            case 5:
                wh0Var3 = wh0.B;
                wh0Var = wh0Var3;
                break;
            case 6:
            case 7:
                wh0Var3 = wh0.C;
                wh0Var = wh0Var3;
                break;
        }
        this.H = wh0Var;
        List list = ke5Var.D;
        list.getClass();
        yf5 yf5Var = ke5Var.c0;
        yf5Var.getClass();
        ki7 ki7Var = new ki7(yf5Var);
        et7 et7Var = et7.b;
        fg5 fg5Var = ke5Var.e0;
        fg5Var.getClass();
        yh yhVarA = yhVar.a(this, list, wi4Var, ki7Var, l70.f(fg5Var), g00Var);
        df1 df1Var = (df1) yhVarA.a;
        iw3 iw3Var = (iw3) df1Var.a;
        this.I = yhVarA;
        boolean zBooleanValue = ya2.m.c(ke5Var.A).booleanValue();
        this.J = wh0Var == wh0Var2 ? new f07(iw3Var, this, zBooleanValue || t73.d(((ss1) df1Var.s).i(), Boolean.TRUE)) : ia4.b;
        this.K = new mf1(this);
        ph4 ph4Var = zd6.d;
        ((ko4) ((jo4) df1Var.q)).getClass();
        d70 d70Var = new d70(1, this, lf1.class, "<init>", "<init>(Lorg/jetbrains/kotlin/serialization/deserialization/descriptors/DeserializedClassDescriptor;Lorg/jetbrains/kotlin/types/checker/KotlinTypeRefiner;)V", 0, 5);
        ph4Var.getClass();
        iw3Var.getClass();
        this.L = new zd6(this, iw3Var, d70Var);
        int i2 = 4;
        if (wh0Var == wh0Var2) {
            fk6Var = new fk6();
            fk6Var.A = this;
            List list2 = this.B.Q;
            list2.getClass();
            int iQ = y14.Q(il0.j0(list2, 10));
            LinkedHashMap linkedHashMap = new LinkedHashMap(iQ < 16 ? 16 : iQ);
            for (Object obj : list2) {
                linkedHashMap.put(yh7.u((wi4) this.I.b, ((ve5) obj).A), obj);
            }
            fk6Var.x = linkedHashMap;
            nf1 nf1Var = (nf1) fk6Var.A;
            fk6Var.y = ((iw3) ((df1) nf1Var.I.a).a).c(new l4(fk6Var, i2, nf1Var));
            iw3 iw3Var2 = (iw3) ((df1) ((nf1) fk6Var.A).I.a).a;
            o4 o4Var = new o4(8, fk6Var);
            iw3Var2.getClass();
            fk6Var.z = new gw3(iw3Var2, o4Var);
        } else {
            fk6Var = null;
        }
        this.M = fk6Var;
        f51 f51Var = (f51) yhVar.c;
        this.N = f51Var;
        this.O = new fw3(iw3Var, new hf1(this, 0));
        this.P = new gw3(iw3Var, new hf1(this, 1));
        new fw3(iw3Var, new hf1(this, 2));
        iw3Var.a(new hf1(this, 3));
        this.Q = new fw3(iw3Var, new hf1(this, 4));
        wi4 wi4Var2 = (wi4) yhVarA.b;
        ki7 ki7Var2 = (ki7) yhVarA.d;
        nf1 nf1Var2 = f51Var instanceof nf1 ? (nf1) f51Var : null;
        this.R = new hg5(ke5Var, wi4Var2, ki7Var2, dt6Var, nf1Var2 != null ? nf1Var2.R : null);
        this.S = !ya2.c.c(ke5Var.A).booleanValue() ? pr2.y : new hp4(iw3Var, new hf1(this, 5));
    }

    public final boolean A() {
        return ya2.j.c(this.B.A).booleanValue();
    }

    public final boolean B() {
        return ya2.g.c(this.B.A).booleanValue();
    }

    public final ja4 L() {
        return this.J;
    }

    public final dt6 e() {
        return this.D;
    }

    public final cd getAnnotations() {
        return this.S;
    }

    public final bf1 getVisibility() {
        return this.G;
    }

    public final f51 h() {
        return this.N;
    }

    public final ja4 h0(bo3 bo3Var) {
        zd6 zd6Var = this.L;
        g1 g1Var = zd6Var.a;
        int i = af1.a;
        ye1.d(g1Var).getClass();
        return (ja4) qj8.n(zd6Var.c, zd6.e[0]);
    }

    public final jh0 i0() {
        return (jh0) this.O.invoke();
    }

    public final boolean isExternal() {
        return ya2.i.c(this.B.A).booleanValue();
    }

    public final boolean isInline() {
        if (!ya2.k.c(this.B.A).booleanValue()) {
            return false;
        }
        g00 g00Var = this.C;
        int i = g00Var.b;
        if (i >= 1) {
            if (i > 1) {
                return false;
            }
            int i2 = g00Var.c;
            if (i2 >= 4 && (i2 > 4 || g00Var.d > 1)) {
                return false;
            }
        }
        return true;
    }

    public final Collection j() {
        return (Collection) this.P.invoke();
    }

    public final qr7 k0() {
        return (qr7) this.Q.invoke();
    }

    public final List m() {
        yh yhVar = this.I;
        List listB = l70.b(this.B, (ki7) yhVar.d);
        ArrayList arrayList = new ArrayList(il0.j0(listB, 10));
        Iterator it = listB.iterator();
        while (it.hasNext()) {
            arrayList.add(new so3(N(), new kt0(this, ((oc7) yhVar.h).g((sf5) it.next()), (vi4) null), pr2.y));
        }
        return arrayList;
    }

    public final boolean m0() {
        return false;
    }

    public final eh7 o() {
        return this.K;
    }

    public final boolean o0() {
        return ya2.f.c(this.B.A) == je5.COMPANION_OBJECT;
    }

    public final ze4 p() {
        return this.F;
    }

    public final List p0() {
        return gl0.b1(((Map) ((oc7) this.I.h).h).values());
    }

    public final wh0 q() {
        return this.H;
    }

    public final boolean q0() {
        return ya2.h.c(this.B.A).booleanValue();
    }

    public final boolean r0() {
        return ya2.l.c(this.B.A).booleanValue();
    }

    public final boolean t0() {
        return ya2.k.c(this.B.A).booleanValue() && this.C.a(1, 4, 2);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("deserialized ");
        sb.append(A() ? "expect " : "");
        sb.append("class ");
        sb.append(getName());
        return sb.toString();
    }

    public final lf1 w0() {
        ((ko4) ((jo4) ((df1) this.I.a).q)).getClass();
        zd6 zd6Var = this.L;
        zd6Var.getClass();
        g1 g1Var = zd6Var.a;
        int i = af1.a;
        ye1.d(g1Var).getClass();
        return (lf1) ((ja4) qj8.n(zd6Var.c, zd6.e[0]));
    }

    public final bq6 x0(vi4 vi4Var) {
        Iterator it = w0().f(vi4Var, qo4.D).iterator();
        boolean z = false;
        Object obj = null;
        while (true) {
            if (!it.hasNext()) {
                if (!z) {
                    break;
                }
                break;
            }
            Object next = it.next();
            if (((rd5) next).U() == null) {
                if (!z) {
                    z = true;
                    obj = next;
                }
            }
            obj = null;
            break;
        }
        rd5 rd5Var = (rd5) obj;
        return (bq6) (rd5Var != null ? rd5Var.getType() : null);
    }
}
