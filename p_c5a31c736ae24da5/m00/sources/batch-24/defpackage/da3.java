package defpackage;

import io.github.expo.kolibri.binary.BinaryTag;
import java.util.ArrayList;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class da3 extends jh0 implements ca3 {
    public Boolean c0;
    public Boolean d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public da3(if4 if4Var, da3 da3Var, cd cdVar, boolean z, int i, dt6 dt6Var) {
        super(if4Var, da3Var, cdVar, z, i, dt6Var);
        if (if4Var == null) {
            u0(0);
            throw null;
        }
        if (cdVar == null) {
            u0(1);
            throw null;
        }
        if (i == 0) {
            u0(2);
            throw null;
        }
        if (dt6Var == null) {
            u0(3);
            throw null;
        }
        this.c0 = null;
        this.d0 = null;
    }

    public static da3 A1(if4 if4Var, cd cdVar, boolean z, s76 s76Var) {
        if (if4Var != null) {
            return new da3(if4Var, null, cdVar, z, 1, s76Var);
        }
        u0(4);
        throw null;
    }

    public static /* synthetic */ void u0(int i) {
        String str = (i == 11 || i == 18) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 11 || i == 18) ? 2 : 3];
        switch (i) {
            case 1:
            case BinaryTag.DOUBLE /* 5 */:
            case BinaryTag.BYTE_ARRAY /* 9 */:
            case 15:
                objArr[0] = "annotations";
                break;
            case BinaryTag.INT /* 2 */:
            case 8:
            case 13:
                objArr[0] = "kind";
                break;
            case BinaryTag.LONG /* 3 */:
            case BinaryTag.LIST /* 6 */:
            case BinaryTag.EXTERNAL_SCHEMA /* 10 */:
                objArr[0] = "source";
                break;
            case BinaryTag.FLOAT /* 4 */:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case BinaryTag.MAP /* 7 */:
            case 12:
                objArr[0] = "newOwner";
                break;
            case 11:
            case 18:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaClassConstructorDescriptor";
                break;
            case 14:
                objArr[0] = "sourceElement";
                break;
            case 16:
                objArr[0] = "enhancedValueParameterTypes";
                break;
            case 17:
                objArr[0] = "enhancedReturnType";
                break;
        }
        if (i == 11) {
            objArr[1] = "createSubstitutedCopy";
        } else if (i != 18) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaClassConstructorDescriptor";
        } else {
            objArr[1] = "enhance";
        }
        switch (i) {
            case BinaryTag.FLOAT /* 4 */:
            case BinaryTag.DOUBLE /* 5 */:
            case BinaryTag.LIST /* 6 */:
                objArr[2] = "createJavaConstructor";
                break;
            case BinaryTag.MAP /* 7 */:
            case 8:
            case BinaryTag.BYTE_ARRAY /* 9 */:
            case BinaryTag.EXTERNAL_SCHEMA /* 10 */:
                objArr[2] = "createSubstitutedCopy";
                break;
            case 11:
            case 18:
                break;
            case 12:
            case 13:
            case 14:
            case 15:
                objArr[2] = "createDescriptor";
                break;
            case 16:
            case 17:
                objArr[2] = "enhance";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i != 11 && i != 18) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public final da3 B1(f51 f51Var, tk2 tk2Var, int i, cd cdVar, dt6 dt6Var) {
        if (f51Var == null) {
            u0(7);
            throw null;
        }
        if (i == 0) {
            u0(8);
            throw null;
        }
        if (cdVar == null) {
            u0(9);
            throw null;
        }
        if (dt6Var == null) {
            u0(10);
            throw null;
        }
        if (i != 1 && i != 4) {
            StringBuilder sb = new StringBuilder("Attempt at creating a constructor that is not a declaration: \ncopy from: ");
            sb.append(this);
            sb.append("\nnewOwner: ");
            sb.append(f51Var);
            String strZ = bv0.z(i);
            sb.append("\nkind: ");
            sb.append(strZ);
            throw new IllegalStateException(sb.toString());
        }
        if4 if4Var = (if4) f51Var;
        da3 da3Var = (da3) tk2Var;
        if (i == 0) {
            u0(13);
            throw null;
        }
        da3 da3Var2 = new da3(if4Var, da3Var, cdVar, this.b0, i, dt6Var);
        Boolean bool = this.c0;
        bool.getClass();
        da3Var2.c0 = bool;
        Boolean bool2 = this.d0;
        bool2.getClass();
        da3Var2.d0 = bool2;
        return da3Var2;
    }

    @Override // defpackage.jh0, defpackage.vk2
    public final /* bridge */ /* synthetic */ vk2 l1(int i, cd cdVar, f51 f51Var, tk2 tk2Var, vi4 vi4Var, dt6 dt6Var) {
        return B1(f51Var, tk2Var, i, cdVar, dt6Var);
    }

    @Override // defpackage.vk2
    public final void r1(boolean z) {
        this.c0 = Boolean.valueOf(z);
    }

    public final ca3 s0(vn3 vn3Var, ArrayList arrayList, vn3 vn3Var2, Pair pair) {
        da3 da3VarB1 = B1(h(), null, k(), getAnnotations(), e());
        da3VarB1.o1(vn3Var == null ? null : hl0.z(da3VarB1, vn3Var, pr2.y), this.H, dr1.x, getTypeParameters(), oc8.j(arrayList, K(), da3VarB1), vn3Var2, p(), getVisibility());
        if (pair != null) {
            da3VarB1.q1((qf1) pair.x, pair.y);
        }
        return da3VarB1;
    }

    @Override // defpackage.vk2
    public final void s1(boolean z) {
        this.d0 = Boolean.valueOf(z);
    }

    @Override // defpackage.jh0
    /* JADX INFO: renamed from: u1 */
    public final /* bridge */ /* synthetic */ jh0 l1(int i, cd cdVar, f51 f51Var, tk2 tk2Var, vi4 vi4Var, dt6 dt6Var) {
        return B1(f51Var, tk2Var, i, cdVar, dt6Var);
    }

    @Override // defpackage.vk2, defpackage.db0
    public final boolean w() {
        return this.d0.booleanValue();
    }
}
