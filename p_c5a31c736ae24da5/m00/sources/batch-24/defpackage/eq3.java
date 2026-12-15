package defpackage;

import io.github.expo.kolibri.binary.BinaryTag;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class eq3 extends if4 {
    public ArrayList A;
    public ArrayList B;
    public di0 C;
    public final if4 x;
    public final ji7 y;
    public ji7 z;

    public eq3(if4 if4Var, ji7 ji7Var) {
        this.x = if4Var;
        this.y = ji7Var;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0051 */
    /* JADX WARN: Code duplicated, block: B:35:0x0056 */
    /* JADX WARN: Code duplicated, block: B:36:0x005b */
    public static /* synthetic */ void u0(int i) {
        String str = (i == 2 || i == 3 || i == 5 || i == 6 || i == 8 || i == 10 || i == 13 || i == 23) ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[(i == 2 || i == 3 || i == 5 || i == 6 || i == 8 || i == 10 || i == 13 || i == 23) ? 3 : 2];
        if (i == 2) {
            objArr[0] = "typeArguments";
        } else if (i == 3) {
            objArr[0] = "kotlinTypeRefiner";
        } else if (i == 5) {
            objArr[0] = "typeSubstitution";
        } else if (i == 6) {
            objArr[0] = "kotlinTypeRefiner";
        } else if (i == 8) {
            objArr[0] = "typeArguments";
        } else if (i == 10) {
            objArr[0] = "typeSubstitution";
        } else if (i == 13) {
            objArr[0] = "kotlinTypeRefiner";
        } else if (i != 23) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/LazySubstitutingClassDescriptor";
        } else {
            objArr[0] = "substitutor";
        }
        switch (i) {
            case BinaryTag.INT /* 2 */:
            case BinaryTag.LONG /* 3 */:
            case BinaryTag.DOUBLE /* 5 */:
            case BinaryTag.LIST /* 6 */:
            case 8:
            case BinaryTag.EXTERNAL_SCHEMA /* 10 */:
            case 13:
            case 23:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/LazySubstitutingClassDescriptor";
                break;
            case BinaryTag.FLOAT /* 4 */:
            case BinaryTag.MAP /* 7 */:
            case BinaryTag.BYTE_ARRAY /* 9 */:
            case 11:
                objArr[1] = "getMemberScope";
                break;
            case 12:
            case 14:
                objArr[1] = "getUnsubstitutedMemberScope";
                break;
            case 15:
                objArr[1] = "getStaticScope";
                break;
            case 16:
                objArr[1] = "getDefaultType";
                break;
            case 17:
                objArr[1] = "getContextReceivers";
                break;
            case 18:
                objArr[1] = "getConstructors";
                break;
            case 19:
                objArr[1] = "getAnnotations";
                break;
            case 20:
                objArr[1] = "getName";
                break;
            case 21:
                objArr[1] = "getOriginal";
                break;
            case 22:
                objArr[1] = "getContainingDeclaration";
                break;
            case 24:
                objArr[1] = "substitute";
                break;
            case 25:
                objArr[1] = "getKind";
                break;
            case 26:
                objArr[1] = "getModality";
                break;
            case 27:
                objArr[1] = "getVisibility";
                break;
            case 28:
                objArr[1] = "getUnsubstitutedInnerClassesScope";
                break;
            case 29:
                objArr[1] = "getSource";
                break;
            case 30:
                objArr[1] = "getDeclaredTypeParameters";
                break;
            case 31:
                objArr[1] = "getSealedSubclasses";
                break;
            default:
                objArr[1] = "getTypeConstructor";
                break;
        }
        if (i == 2 || i == 3 || i == 5 || i == 6 || i == 8 || i == 10) {
            objArr[2] = "getMemberScope";
        } else if (i == 13) {
            objArr[2] = "getUnsubstitutedMemberScope";
        } else if (i == 23) {
            objArr[2] = "substitute";
        }
        String str2 = String.format(str, objArr);
        if (i != 2 && i != 3 && i != 5 && i != 6 && i != 8 && i != 10 && i != 13 && i != 23) {
            throw new IllegalStateException(str2);
        }
        throw new IllegalArgumentException(str2);
    }

    @Override // defpackage.z94
    public final boolean A() {
        return this.x.A();
    }

    @Override // defpackage.mi0
    public final boolean B() {
        return this.x.B();
    }

    @Override // defpackage.f51
    public final Object H(j51 j51Var, Object obj) {
        return j51Var.L(this, obj);
    }

    @Override // defpackage.if4
    /* JADX INFO: renamed from: J */
    public final if4 a() {
        if4 if4VarA = this.x.a();
        if (if4VarA != null) {
            return if4VarA;
        }
        u0(21);
        throw null;
    }

    @Override // defpackage.if4
    public final ja4 L() {
        ja4 ja4VarL = this.x.L();
        if (ja4VarL != null) {
            return ja4VarL;
        }
        u0(15);
        throw null;
    }

    @Override // defpackage.if4
    public final so3 N() {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.if4
    public final ja4 S() {
        ja4 ja4VarS = this.x.S();
        if (ja4VarS != null) {
            return ja4VarS;
        }
        u0(28);
        throw null;
    }

    @Override // defpackage.if4
    public final bq6 Z() {
        zg7 zg7VarV;
        List listD = oi7.d(o().getParameters());
        cd annotations = getAnnotations();
        if (annotations.isEmpty()) {
            zg7.y.getClass();
            zg7VarV = zg7.z;
        } else {
            b57 b57Var = zg7.y;
            List listS = hl0.S(new fd(annotations));
            b57Var.getClass();
            zg7VarV = b57.v(listS);
        }
        return l70.H(d0(), zg7VarV, o(), listD, false);
    }

    @Override // defpackage.j27
    public final h51 d(ji7 ji7Var) {
        if (ji7Var != null) {
            hi7 hi7Var = ji7Var.a;
            return hi7Var.e() ? this : new eq3(this, ji7.e(hi7Var, v0().a));
        }
        u0(23);
        throw null;
    }

    @Override // defpackage.if4
    public final ja4 d0() {
        af1.h(ye1.d(this.x));
        return h0(bo3.a);
    }

    @Override // defpackage.h51
    public final dt6 e() {
        return dt6.l;
    }

    @Override // defpackage.jc
    public final cd getAnnotations() {
        cd annotations = this.x.getAnnotations();
        if (annotations != null) {
            return annotations;
        }
        u0(19);
        throw null;
    }

    @Override // defpackage.f51
    public final vi4 getName() {
        vi4 name = this.x.getName();
        if (name != null) {
            return name;
        }
        u0(20);
        throw null;
    }

    @Override // defpackage.if4, defpackage.z94, defpackage.k51
    public final bf1 getVisibility() {
        bf1 visibility = this.x.getVisibility();
        if (visibility != null) {
            return visibility;
        }
        u0(27);
        throw null;
    }

    @Override // defpackage.f51
    public final f51 h() {
        f51 f51VarH = this.x.h();
        if (f51VarH != null) {
            return f51VarH;
        }
        u0(22);
        throw null;
    }

    @Override // defpackage.if4
    public final ja4 h0(bo3 bo3Var) {
        ja4 ja4VarH0 = this.x.h0(bo3Var);
        if (!this.y.a.e()) {
            return new k27(ja4VarH0, v0());
        }
        if (ja4VarH0 != null) {
            return ja4VarH0;
        }
        u0(14);
        throw null;
    }

    @Override // defpackage.if4
    public final jh0 i0() {
        return this.x.i0();
    }

    @Override // defpackage.z94
    public final boolean isExternal() {
        return this.x.isExternal();
    }

    @Override // defpackage.if4
    public final boolean isInline() {
        return this.x.isInline();
    }

    @Override // defpackage.if4
    public final Collection j() {
        Collection<jh0> collectionJ = this.x.j();
        ArrayList arrayList = new ArrayList(collectionJ.size());
        for (jh0 jh0Var : collectionJ) {
            jh0Var.getClass();
            uk2 uk2VarP1 = jh0Var.p1(ji7.b);
            uk2VarP1.B = jh0Var.a();
            uk2VarP1.C(jh0Var.p());
            uk2VarP1.u(jh0Var.getVisibility());
            uk2VarP1.f(jh0Var.k());
            uk2VarP1.J = false;
            arrayList.add(((jh0) uk2VarP1.U.m1(uk2VarP1)).d(v0()));
        }
        return arrayList;
    }

    @Override // defpackage.if4
    public final qr7 k0() {
        qr7 qr7VarK0 = this.x.k0();
        if (qr7VarK0 == null) {
            return null;
        }
        boolean z = qr7VarK0 instanceof z43;
        fs7 fs7Var = fs7.z;
        ji7 ji7Var = this.y;
        if (z) {
            z43 z43Var = (z43) qr7VarK0;
            vi4 vi4Var = z43Var.a;
            bq6 bq6Var = (bq6) z43Var.b;
            if (bq6Var != null && !ji7Var.a.e()) {
                bq6Var = (bq6) v0().h(bq6Var, fs7Var);
            }
            return new z43(vi4Var, bq6Var);
        }
        if (!(qr7VarK0 instanceof jh4)) {
            c82.b();
            return null;
        }
        ArrayList<Pair> arrayList = ((jh4) qr7VarK0).a;
        ArrayList arrayList2 = new ArrayList(il0.j0(arrayList, 10));
        for (Pair pair : arrayList) {
            vi4 vi4Var2 = (vi4) pair.x;
            bq6 bq6Var2 = (bq6) ((u56) pair.y);
            if (bq6Var2 != null && !ji7Var.a.e()) {
                bq6Var2 = (bq6) v0().h(bq6Var2, fs7Var);
            }
            arrayList2.add(new Pair(vi4Var2, bq6Var2));
        }
        return new jh4(arrayList2);
    }

    @Override // defpackage.if4
    public final List m() {
        List list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        u0(17);
        throw null;
    }

    @Override // defpackage.z94
    public final boolean m0() {
        return this.x.m0();
    }

    public final eh7 o() {
        eh7 eh7VarO = this.x.o();
        if (this.y.a.e()) {
            if (eh7VarO != null) {
                return eh7VarO;
            }
            u0(0);
            throw null;
        }
        if (this.C == null) {
            ji7 ji7VarV0 = v0();
            Collection collectionB = eh7VarO.b();
            ArrayList arrayList = new ArrayList(collectionB.size());
            Iterator it = collectionB.iterator();
            while (it.hasNext()) {
                arrayList.add(ji7VarV0.h((vn3) it.next(), fs7.z));
            }
            this.C = new di0(this, this.A, arrayList, iw3.e);
        }
        di0 di0Var = this.C;
        if (di0Var != null) {
            return di0Var;
        }
        u0(1);
        throw null;
    }

    @Override // defpackage.if4
    public final boolean o0() {
        return this.x.o0();
    }

    @Override // defpackage.if4, defpackage.z94
    public final ze4 p() {
        ze4 ze4VarP = this.x.p();
        if (ze4VarP != null) {
            return ze4VarP;
        }
        u0(26);
        throw null;
    }

    @Override // defpackage.if4, defpackage.mi0
    public final List p0() {
        v0();
        ArrayList arrayList = this.B;
        if (arrayList != null) {
            return arrayList;
        }
        u0(30);
        throw null;
    }

    @Override // defpackage.if4
    public final wh0 q() {
        wh0 wh0VarQ = this.x.q();
        if (wh0VarQ != null) {
            return wh0VarQ;
        }
        u0(25);
        throw null;
    }

    @Override // defpackage.if4
    public final boolean q0() {
        return this.x.q0();
    }

    @Override // defpackage.if4
    public final boolean r0() {
        return this.x.r0();
    }

    @Override // defpackage.if4
    public final boolean t0() {
        return this.x.t0();
    }

    public final ji7 v0() {
        if (this.z == null) {
            ji7 ji7Var = this.y;
            if (ji7Var.a.e()) {
                this.z = ji7Var;
            } else {
                List parameters = this.x.o().getParameters();
                ArrayList arrayList = new ArrayList(parameters.size());
                this.A = arrayList;
                this.z = vv.G(parameters, ji7Var.a, this, arrayList);
                ArrayList arrayList2 = this.A;
                arrayList2.getClass();
                ArrayList arrayList3 = new ArrayList();
                for (Object obj : arrayList2) {
                    if (!((ai7) obj).W()) {
                        arrayList3.add(obj);
                    }
                }
                this.B = arrayList3;
            }
        }
        return this.z;
    }

    @Override // defpackage.if4
    public final ja4 y(hi7 hi7Var) {
        af1.h(ye1.d(this));
        return z(hi7Var, bo3.a);
    }

    @Override // defpackage.if4
    public final ja4 z(hi7 hi7Var, bo3 bo3Var) {
        ja4 ja4VarZ = this.x.z(hi7Var, bo3Var);
        if (!this.y.a.e()) {
            return new k27(ja4VarZ, v0());
        }
        if (ja4VarZ != null) {
            return ja4VarZ;
        }
        u0(7);
        throw null;
    }
}
