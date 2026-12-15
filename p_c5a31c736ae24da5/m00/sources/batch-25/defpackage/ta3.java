package defpackage;

import java.util.ArrayList;
import kotlin.Pair;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class ta3 extends td5 implements ca3 {
    public final boolean Y;
    public final Pair Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ta3(f51 f51Var, cd cdVar, ze4 ze4Var, bf1 bf1Var, boolean z, vi4 vi4Var, dt6 dt6Var, rd5 rd5Var, int i, boolean z2, Pair pair) {
        super(f51Var, rd5Var, cdVar, ze4Var, bf1Var, z, vi4Var, i, dt6Var, false, false, false, false, false);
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
        if (dt6Var == null) {
            u0(5);
            throw null;
        }
        if (i == 0) {
            u0(6);
            throw null;
        }
        this.Y = z2;
        this.Z = pair;
    }

    public static ta3 r1(f51 f51Var, zo3 zo3Var, bf1 bf1Var, boolean z, vi4 vi4Var, s76 s76Var, boolean z2) {
        if (f51Var == null) {
            u0(7);
            throw null;
        }
        if (vi4Var != null) {
            return new ta3(f51Var, zo3Var, ze4.y, bf1Var, z, vi4Var, s76Var, null, 1, z2, null);
        }
        u0(11);
        throw null;
    }

    public static /* synthetic */ void u0(int i) {
        String str = i != 21 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i != 21 ? 3 : 2];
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
                objArr[0] = "visibility";
                break;
            case 4:
            case 11:
                objArr[0] = "name";
                break;
            case 5:
            case 12:
            case 18:
                objArr[0] = "source";
                break;
            case 6:
            case 16:
                objArr[0] = "kind";
                break;
            case 7:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 13:
                objArr[0] = "newOwner";
                break;
            case 14:
                objArr[0] = "newModality";
                break;
            case 15:
                objArr[0] = "newVisibility";
                break;
            case 17:
                objArr[0] = "newName";
                break;
            case 19:
                objArr[0] = "enhancedValueParameterTypes";
                break;
            case 20:
                objArr[0] = "enhancedReturnType";
                break;
            case 21:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaPropertyDescriptor";
                break;
            case 22:
                objArr[0] = "inType";
                break;
        }
        if (i != 21) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaPropertyDescriptor";
        } else {
            objArr[1] = "enhance";
        }
        switch (i) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
                objArr[2] = "create";
                break;
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
                objArr[2] = "createSubstitutedCopy";
                break;
            case 19:
            case 20:
                objArr[2] = "enhance";
                break;
            case 21:
                break;
            case 22:
                objArr[2] = "setInType";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i == 21) {
            throw new IllegalStateException(str2);
        }
    }

    @Override // defpackage.td5
    public final td5 l1(f51 f51Var, ze4 ze4Var, bf1 bf1Var, rd5 rd5Var, int i, vi4 vi4Var) {
        if (f51Var == null) {
            u0(13);
            throw null;
        }
        if (ze4Var == null) {
            u0(14);
            throw null;
        }
        if (bf1Var == null) {
            u0(15);
            throw null;
        }
        if (i == 0) {
            u0(16);
            throw null;
        }
        if (vi4Var == null) {
            u0(17);
            throw null;
        }
        return new ta3(f51Var, getAnnotations(), ze4Var, bf1Var, this.D, vi4Var, dt6.l, rd5Var, i, this.Y, this.Z);
    }

    @Override // defpackage.td5
    public final Object n(qf1 qf1Var) {
        Pair pair = this.Z;
        if (pair == null || !((qf1) pair.x).equals(qf1Var)) {
            return null;
        }
        return pair.y;
    }

    @Override // defpackage.td5
    public final boolean r() {
        vn3 type = getType();
        if (!this.Y) {
            return false;
        }
        type.getClass();
        if (((!gn3.G(type) && !cn7.a(type)) || oi7.e(type)) && !gn3.H(type)) {
            return false;
        }
        ed edVar = rh7.a;
        nf2 nf2Var = gf3.p;
        nf2Var.getClass();
        return !q58.R(type, nf2Var) || gn3.H(type);
    }

    public final ca3 s0(vn3 vn3Var, ArrayList arrayList, vn3 vn3Var2, Pair pair) {
        vn3 vn3Var3;
        ud5 ud5Var;
        yd5 yd5Var;
        rd5 rd5VarI1 = i1() == this ? null : i1();
        ta3 ta3Var = new ta3(h(), getAnnotations(), p(), getVisibility(), this.D, getName(), e(), rd5VarI1, k(), this.Y, pair);
        ud5 ud5Var2 = this.U;
        if (ud5Var2 != null) {
            ud5 ud5Var3 = new ud5(ta3Var, ud5Var2.getAnnotations(), ud5Var2.p(), ud5Var2.getVisibility(), ud5Var2.C, ud5Var2.D, ud5Var2.G, k(), rd5VarI1 == null ? null : rd5VarI1.b(), ud5Var2.e());
            ud5Var3.J = ud5Var2.J;
            vn3Var3 = vn3Var2;
            ud5Var3.K = vn3Var3;
            ud5Var = ud5Var3;
        } else {
            vn3Var3 = vn3Var2;
            ud5Var = null;
        }
        yd5 yd5Var2 = this.V;
        if (yd5Var2 != null) {
            yd5Var = new yd5(ta3Var, yd5Var2.getAnnotations(), yd5Var2.p(), yd5Var2.getVisibility(), yd5Var2.C, yd5Var2.D, yd5Var2.G, k(), rd5VarI1 == null ? null : rd5VarI1.c(), yd5Var2.e());
            yd5Var.J = yd5Var.J;
            bs7 bs7Var = (bs7) yd5Var2.K().get(0);
            if (bs7Var == null) {
                yd5.u0(6);
                throw null;
            }
            yd5Var.K = bs7Var;
        } else {
            yd5Var = null;
        }
        ta3Var.n1(ud5Var, yd5Var, this.W, this.X);
        pj2 pj2Var = this.F;
        if (pj2Var != null) {
            ta3Var.o1(this.E, pj2Var);
        }
        ta3Var.g0(i());
        ta3Var.q1(vn3Var3, getTypeParameters(), this.R, vn3Var != null ? hl0.z(this, vn3Var, pr2.y) : null, dr1.x);
        return ta3Var;
    }

    public final boolean w() {
        return false;
    }

    @Override // defpackage.td5
    public final void p1(vn3 vn3Var) {
    }
}
