package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class td5 extends es7 implements rd5 {
    public final boolean D;
    public fw3 E;
    public pj2 F;
    public final ze4 G;
    public bf1 H;
    public Collection I;
    public final rd5 J;
    public final int K;
    public final boolean L;
    public final boolean M;
    public final boolean N;
    public final boolean O;
    public final boolean P;
    public List Q;
    public so3 R;
    public so3 S;
    public ArrayList T;
    public ud5 U;
    public yd5 V;
    public k32 W;
    public k32 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public td5(f51 f51Var, rd5 rd5Var, cd cdVar, ze4 ze4Var, bf1 bf1Var, boolean z, vi4 vi4Var, int i, dt6 dt6Var, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        super(f51Var, cdVar, vi4Var, null, dt6Var);
        if (f51Var == null) {
            u0(0);
            throw null;
        }
        if (cdVar == null) {
            u0(1);
            throw null;
        }
        if (ze4Var == null) {
            u0(2);
            throw null;
        }
        if (bf1Var == null) {
            u0(3);
            throw null;
        }
        if (vi4Var == null) {
            u0(4);
            throw null;
        }
        if (i == 0) {
            u0(5);
            throw null;
        }
        if (dt6Var == null) {
            u0(6);
            throw null;
        }
        this.D = z;
        this.I = null;
        this.Q = Collections.EMPTY_LIST;
        this.G = ze4Var;
        this.H = bf1Var;
        this.J = rd5Var == null ? this : rd5Var;
        this.K = i;
        this.L = z2;
        this.M = z3;
        this.N = z4;
        this.O = z5;
        this.P = z6;
    }

    public static td5 k1(f51 f51Var, ze4 ze4Var, bf1 bf1Var, boolean z, vi4 vi4Var, int i, dt6 dt6Var) {
        bd bdVar = pr2.y;
        if (f51Var == null) {
            u0(7);
            throw null;
        }
        if (bf1Var == null) {
            u0(10);
            throw null;
        }
        if (vi4Var == null) {
            u0(11);
            throw null;
        }
        if (i == 0) {
            u0(12);
            throw null;
        }
        if (dt6Var != null) {
            return new td5(f51Var, null, bdVar, ze4Var, bf1Var, z, vi4Var, i, dt6Var, false, false, false, false, false);
        }
        u0(13);
        throw null;
    }

    public static tk2 m1(ji7 ji7Var, ld5 ld5Var) {
        if (ld5Var == null) {
            u0(31);
            throw null;
        }
        tk2 tk2Var = ld5Var.J;
        if (tk2Var != null) {
            return tk2Var.d(ji7Var);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001a */
    public static /* synthetic */ void u0(int i) {
        String str;
        int i2;
        if (i != 28 && i != 38 && i != 39 && i != 41 && i != 42) {
            switch (i) {
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                    str = "@NotNull method %s.%s must not return null";
                    break;
                default:
                    str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i != 28 && i != 38 && i != 39 && i != 41 && i != 42) {
            switch (i) {
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                    i2 = 2;
                    break;
                default:
                    i2 = 3;
                    break;
            }
        } else {
            i2 = 2;
        }
        Object[] objArr = new Object[i2];
        switch (i) {
            case 1:
            case 8:
                objArr[0] = "annotations";
                break;
            case 2:
            case 9:
                objArr[0] = "modality";
                break;
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
            case 10:
            case 20:
                objArr[0] = "visibility";
                break;
            case 4:
            case 11:
                objArr[0] = "name";
                break;
            case 5:
            case 12:
            case 35:
                objArr[0] = "kind";
                break;
            case 6:
            case 13:
            case 37:
                objArr[0] = "source";
                break;
            case 7:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 14:
                objArr[0] = "inType";
                break;
            case 15:
            case 17:
                objArr[0] = "outType";
                break;
            case 16:
            case 18:
                objArr[0] = "typeParameters";
                break;
            case 19:
                objArr[0] = "contextReceiverParameters";
                break;
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 28:
            case 38:
            case 39:
            case 41:
            case 42:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl";
                break;
            case 27:
                objArr[0] = "originalSubstitutor";
                break;
            case 29:
                objArr[0] = "copyConfiguration";
                break;
            case 30:
                objArr[0] = "substitutor";
                break;
            case 31:
                objArr[0] = "accessorDescriptor";
                break;
            case 32:
                objArr[0] = "newOwner";
                break;
            case 33:
                objArr[0] = "newModality";
                break;
            case 34:
                objArr[0] = "newVisibility";
                break;
            case 36:
                objArr[0] = "newName";
                break;
            case 40:
                objArr[0] = "overriddenDescriptors";
                break;
        }
        if (i == 28) {
            objArr[1] = "getSourceToUseForCopy";
        } else if (i == 38) {
            objArr[1] = "getOriginal";
        } else if (i == 39) {
            objArr[1] = "getKind";
        } else if (i == 41) {
            objArr[1] = "getOverriddenDescriptors";
        } else if (i != 42) {
            switch (i) {
                case 21:
                    objArr[1] = "getTypeParameters";
                    break;
                case 22:
                    objArr[1] = "getContextReceiverParameters";
                    break;
                case 23:
                    objArr[1] = "getReturnType";
                    break;
                case 24:
                    objArr[1] = "getModality";
                    break;
                case 25:
                    objArr[1] = "getVisibility";
                    break;
                case 26:
                    objArr[1] = "getAccessors";
                    break;
                default:
                    objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl";
                    break;
            }
        } else {
            objArr[1] = "copy";
        }
        switch (i) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
                objArr[2] = "create";
                break;
            case 14:
                objArr[2] = "setInType";
                break;
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                objArr[2] = "setType";
                break;
            case 20:
                objArr[2] = "setVisibility";
                break;
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 28:
            case 38:
            case 39:
            case 41:
            case 42:
                break;
            case 27:
                objArr[2] = "substitute";
                break;
            case 29:
                objArr[2] = "doSubstitute";
                break;
            case 30:
            case 31:
                objArr[2] = "getSubstitutedInitialSignatureDescriptor";
                break;
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
                objArr[2] = "createSubstitutedCopy";
                break;
            case 40:
                objArr[2] = "setOverriddenDescriptors";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i != 28 && i != 38 && i != 39 && i != 41 && i != 42) {
            switch (i) {
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                    break;
                default:
                    throw new IllegalArgumentException(str2);
            }
        }
        throw new IllegalStateException(str2);
    }

    public final boolean A() {
        return this.N;
    }

    @Override // defpackage.rd5
    public final boolean D() {
        return this.P;
    }

    public final pq0 G() {
        fw3 fw3Var = this.E;
        if (fw3Var != null) {
            return (pq0) fw3Var.invoke();
        }
        return null;
    }

    public final Object H(j51 j51Var, Object obj) {
        return j51Var.G(this, obj);
    }

    public final so3 Q() {
        return this.R;
    }

    public final boolean T() {
        return this.D;
    }

    public final so3 U() {
        return this.S;
    }

    @Override // defpackage.rd5
    public final k32 V() {
        return this.X;
    }

    @Override // defpackage.rd5
    public final k32 Y() {
        return this.W;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [rd5] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    @Override // defpackage.rd5
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final rd5 i1() {
        rd5 rd5Var = this.J;
        ?? I1 = this;
        if (rd5Var != this) {
            I1 = rd5Var.i1();
        }
        if (I1 != 0) {
            return I1;
        }
        u0(38);
        throw null;
    }

    public final List a0() {
        List list = this.Q;
        if (list != null) {
            return list;
        }
        u0(22);
        throw null;
    }

    @Override // defpackage.rd5
    public final ud5 b() {
        return this.U;
    }

    public final boolean b0() {
        return this.L;
    }

    @Override // defpackage.rd5
    public final yd5 c() {
        return this.V;
    }

    @Override // defpackage.rd5
    public final rd5 d(ji7 ji7Var) {
        if (ji7Var == null) {
            u0(27);
            throw null;
        }
        hi7 hi7Var = ji7Var.a;
        if (hi7Var.e()) {
            return this;
        }
        sd5 sd5Var = new sd5(this);
        sd5Var.f = hi7Var;
        sd5Var.d = i1();
        return sd5Var.b();
    }

    public final void g0(Collection collection) {
        if (collection != null) {
            this.I = collection;
        } else {
            u0(40);
            throw null;
        }
    }

    public final vn3 getReturnType() {
        vn3 type = getType();
        if (type != null) {
            return type;
        }
        u0(23);
        throw null;
    }

    public final List getTypeParameters() {
        ArrayList arrayList = this.T;
        if (arrayList != null) {
            return arrayList;
        }
        p70.r(this, "typeParameters == null for ");
        return null;
    }

    public final bf1 getVisibility() {
        bf1 bf1Var = this.H;
        if (bf1Var != null) {
            return bf1Var;
        }
        u0(25);
        throw null;
    }

    public final Collection i() {
        Collection collection = this.I;
        if (collection == null) {
            collection = Collections.EMPTY_LIST;
        }
        if (collection != null) {
            return collection;
        }
        u0(41);
        throw null;
    }

    public boolean isExternal() {
        return this.O;
    }

    /* JADX INFO: renamed from: j1, reason: from bridge method before code generation */
    public final td5 X(f51 f51Var, ze4 ze4Var, bf1 bf1Var) throws ii7 {
        sd5 sd5Var = new sd5(this);
        if (f51Var == null) {
            sd5.a(0);
            throw null;
        }
        sd5Var.a = f51Var;
        sd5Var.d = null;
        sd5Var.b = ze4Var;
        if (bf1Var == null) {
            sd5.a(8);
            throw null;
        }
        sd5Var.c = bf1Var;
        sd5Var.e = 2;
        sd5Var.g = false;
        td5 td5VarB = sd5Var.b();
        if (td5VarB != null) {
            return td5VarB;
        }
        u0(42);
        throw null;
    }

    public final int k() {
        int i = this.K;
        if (i != 0) {
            return i;
        }
        u0(39);
        throw null;
    }

    @Override // defpackage.rd5
    public final ArrayList l() {
        ArrayList arrayList = new ArrayList(2);
        ud5 ud5Var = this.U;
        if (ud5Var != null) {
            arrayList.add(ud5Var);
        }
        yd5 yd5Var = this.V;
        if (yd5Var != null) {
            arrayList.add(yd5Var);
        }
        return arrayList;
    }

    public td5 l1(f51 f51Var, ze4 ze4Var, bf1 bf1Var, rd5 rd5Var, int i, vi4 vi4Var) {
        if (f51Var == null) {
            u0(32);
            throw null;
        }
        if (ze4Var == null) {
            u0(33);
            throw null;
        }
        if (bf1Var == null) {
            u0(34);
            throw null;
        }
        if (i == 0) {
            u0(35);
            throw null;
        }
        if (vi4Var == null) {
            u0(36);
            throw null;
        }
        return new td5(f51Var, rd5Var, getAnnotations(), ze4Var, bf1Var, this.D, vi4Var, i, dt6.l, this.L, r(), this.N, isExternal(), this.P);
    }

    public final boolean m0() {
        return false;
    }

    public Object n(qf1 qf1Var) {
        return null;
    }

    public final void n1(ud5 ud5Var, yd5 yd5Var, k32 k32Var, k32 k32Var2) {
        this.U = ud5Var;
        this.V = yd5Var;
        this.W = k32Var;
        this.X = k32Var2;
    }

    public final void o1(fw3 fw3Var, pj2 pj2Var) {
        if (pj2Var == null) {
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "compileTimeInitializerFactory", "kotlin/reflect/jvm/internal/impl/descriptors/impl/VariableDescriptorWithInitializerImpl", "setCompileTimeInitializer"));
        }
        this.F = pj2Var;
        if (fw3Var == null) {
            fw3Var = (fw3) pj2Var.invoke();
        }
        this.E = fw3Var;
    }

    public final ze4 p() {
        ze4 ze4Var = this.G;
        if (ze4Var != null) {
            return ze4Var;
        }
        u0(24);
        throw null;
    }

    public final void q1(vn3 vn3Var, List list, so3 so3Var, so3 so3Var2, List list2) {
        if (vn3Var == null) {
            u0(17);
            throw null;
        }
        if (list == null) {
            u0(18);
            throw null;
        }
        if (list2 == null) {
            u0(19);
            throw null;
        }
        ((es7) this).C = vn3Var;
        this.T = new ArrayList(list);
        this.S = so3Var2;
        this.R = so3Var;
        this.Q = list2;
    }

    public boolean r() {
        return this.M;
    }

    public void p1(vn3 vn3Var) {
    }
}
