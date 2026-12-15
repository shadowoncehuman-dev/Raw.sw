package defpackage;

import io.github.expo.kolibri.binary.BinaryTag;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class jh0 extends vk2 implements as0 {
    public final boolean b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jh0(if4 if4Var, as0 as0Var, cd cdVar, boolean z, int i, dt6 dt6Var) {
        super(i, cdVar, if4Var, as0Var, cu6.e, dt6Var);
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
        this.b0 = z;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x000e */
    public static /* synthetic */ void u0(int i) {
        String str;
        int i2;
        if (i != 21 && i != 27) {
            switch (i) {
                case 15:
                case 16:
                case 17:
                case 18:
                case 19:
                    str = "@NotNull method %s.%s must not return null";
                    break;
                default:
                    str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i != 21 && i != 27) {
            switch (i) {
                case 15:
                case 16:
                case 17:
                case 18:
                case 19:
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
            case BinaryTag.DOUBLE /* 5 */:
            case 8:
            case 25:
                objArr[0] = "annotations";
                break;
            case BinaryTag.INT /* 2 */:
            case 24:
                objArr[0] = "kind";
                break;
            case BinaryTag.LONG /* 3 */:
            case BinaryTag.LIST /* 6 */:
            case BinaryTag.BYTE_ARRAY /* 9 */:
            case 26:
                objArr[0] = "source";
                break;
            case BinaryTag.FLOAT /* 4 */:
            case BinaryTag.MAP /* 7 */:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case BinaryTag.EXTERNAL_SCHEMA /* 10 */:
            case 13:
                objArr[0] = "unsubstitutedValueParameters";
                break;
            case 11:
            case 14:
                objArr[0] = "visibility";
                break;
            case 12:
                objArr[0] = "typeParameterDescriptors";
                break;
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 21:
            case 27:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassConstructorDescriptorImpl";
                break;
            case 20:
                objArr[0] = "originalSubstitutor";
                break;
            case 22:
                objArr[0] = "overriddenDescriptors";
                break;
            case 23:
                objArr[0] = "newOwner";
                break;
        }
        if (i == 21) {
            objArr[1] = "getOverriddenDescriptors";
        } else if (i != 27) {
            switch (i) {
                case 15:
                case 16:
                    objArr[1] = "calculateContextReceiverParameters";
                    break;
                case 17:
                    objArr[1] = "getContainingDeclaration";
                    break;
                case 18:
                    objArr[1] = "getConstructedClass";
                    break;
                case 19:
                    objArr[1] = "getOriginal";
                    break;
                default:
                    objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassConstructorDescriptorImpl";
                    break;
            }
        } else {
            objArr[1] = "copy";
        }
        switch (i) {
            case BinaryTag.FLOAT /* 4 */:
            case BinaryTag.DOUBLE /* 5 */:
            case BinaryTag.LIST /* 6 */:
                objArr[2] = "create";
                break;
            case BinaryTag.MAP /* 7 */:
            case 8:
            case BinaryTag.BYTE_ARRAY /* 9 */:
                objArr[2] = "createSynthesized";
                break;
            case BinaryTag.EXTERNAL_SCHEMA /* 10 */:
            case 11:
            case 12:
            case 13:
            case 14:
                objArr[2] = "initialize";
                break;
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 21:
            case 27:
                break;
            case 20:
                objArr[2] = "substitute";
                break;
            case 22:
                objArr[2] = "setOverriddenDescriptors";
                break;
            case 23:
            case 24:
            case 25:
            case 26:
                objArr[2] = "createSubstitutedCopy";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i != 21 && i != 27) {
            switch (i) {
                case 15:
                case 16:
                case 17:
                case 18:
                case 19:
                    break;
                default:
                    throw new IllegalArgumentException(str2);
            }
        }
        throw new IllegalStateException(str2);
    }

    @Override // defpackage.vk2, defpackage.f51
    public final Object H(j51 j51Var, Object obj) {
        return j51Var.R(this, obj);
    }

    @Override // defpackage.vk2, defpackage.fb0
    public final fb0 X(if4 if4Var, ze4 ze4Var, bf1 bf1Var) {
        return (jh0) j1(if4Var, ze4Var, bf1Var);
    }

    @Override // defpackage.vk2, defpackage.fb0
    public final void g0(Collection collection) {
        if (collection != null) {
            return;
        }
        u0(22);
        throw null;
    }

    @Override // defpackage.vk2, defpackage.fb0, defpackage.db0
    public final Collection i() {
        Set set = Collections.EMPTY_SET;
        if (set != null) {
            return set;
        }
        u0(21);
        throw null;
    }

    @Override // defpackage.as0
    public final boolean s() {
        return this.b0;
    }

    @Override // defpackage.as0
    public final if4 t() {
        if4 if4VarH = h();
        if (if4VarH != null) {
            return if4VarH;
        }
        u0(18);
        throw null;
    }

    @Override // defpackage.vk2
    /* JADX INFO: renamed from: u1, reason: from bridge method before code generation */
    public jh0 l1(int i, cd cdVar, f51 f51Var, tk2 tk2Var, vi4 vi4Var, dt6 dt6Var) {
        if (f51Var == null) {
            u0(23);
            throw null;
        }
        if (i == 0) {
            u0(24);
            throw null;
        }
        if (cdVar == null) {
            u0(25);
            throw null;
        }
        if (i == 1 || i == 4) {
            return new jh0((if4) f51Var, this, cdVar, this.b0, 1, dt6Var);
        }
        StringBuilder sb = new StringBuilder("Attempt at creating a constructor that is not a declaration: \ncopy from: ");
        sb.append(this);
        sb.append("\nnewOwner: ");
        sb.append(f51Var);
        String strZ = bv0.z(i);
        sb.append("\nkind: ");
        sb.append(strZ);
        throw new IllegalStateException(sb.toString());
    }

    @Override // defpackage.i51, defpackage.f51
    /* JADX INFO: renamed from: v1, reason: from bridge method before code generation */
    public final if4 h() {
        if4 if4Var = (if4) super.h();
        if (if4Var != null) {
            return if4Var;
        }
        u0(17);
        throw null;
    }

    @Override // defpackage.i51
    /* JADX INFO: renamed from: w1, reason: merged with bridge method [inline-methods] */
    public final jh0 a() {
        jh0 jh0Var = (jh0) super.a();
        if (jh0Var != null) {
            return jh0Var;
        }
        u0(19);
        throw null;
    }

    public final void x1(List list, bf1 bf1Var) {
        if (list == null) {
            u0(13);
            throw null;
        }
        if (bf1Var != null) {
            y1(list, bf1Var, h().p0());
        } else {
            u0(14);
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0021 */
    public final void y1(List list, bf1 bf1Var, List list2) {
        so3 so3VarN;
        List listM;
        if (list == null) {
            u0(10);
            throw null;
        }
        if (bf1Var == null) {
            u0(11);
            throw null;
        }
        if (list2 == null) {
            u0(12);
            throw null;
        }
        if4 if4VarH = h();
        if (if4VarH.B()) {
            f51 f51VarH = if4VarH.h();
            if (f51VarH instanceof if4) {
                so3VarN = ((if4) f51VarH).N();
            } else {
                so3VarN = null;
            }
        } else {
            so3VarN = null;
        }
        if4 if4VarH2 = h();
        if (if4VarH2.m().isEmpty()) {
            listM = Collections.EMPTY_LIST;
            if (listM == null) {
                u0(16);
                throw null;
            }
        } else {
            listM = if4VarH2.m();
            if (listM == null) {
                u0(15);
                throw null;
            }
        }
        o1(null, so3VarN, listM, list2, list, null, ze4.y, bf1Var);
    }

    @Override // defpackage.vk2, defpackage.tk2, defpackage.j27
    /* JADX INFO: renamed from: z1, reason: from bridge method before code generation */
    public final jh0 d(ji7 ji7Var) {
        if (ji7Var != null) {
            return (jh0) super.d(ji7Var);
        }
        u0(20);
        throw null;
    }
}
