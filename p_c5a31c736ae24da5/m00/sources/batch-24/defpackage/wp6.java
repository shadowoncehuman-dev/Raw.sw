package defpackage;

import io.github.expo.kolibri.binary.BinaryTag;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class wp6 extends vk2 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wp6(f51 f51Var, wp6 wp6Var, cd cdVar, vi4 vi4Var, int i, dt6 dt6Var) {
        super(i, cdVar, f51Var, wp6Var, vi4Var, dt6Var);
        if (f51Var == null) {
            u0(0);
            throw null;
        }
        if (cdVar == null) {
            u0(1);
            throw null;
        }
        if (vi4Var == null) {
            u0(2);
            throw null;
        }
        if (i == 0) {
            u0(3);
            throw null;
        }
        if (dt6Var != null) {
        } else {
            u0(4);
            throw null;
        }
    }

    public static /* synthetic */ void u0(int i) {
        String str = (i == 13 || i == 18 || i == 23 || i == 24 || i == 29 || i == 30) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 13 || i == 18 || i == 23 || i == 24 || i == 29 || i == 30) ? 2 : 3];
        switch (i) {
            case 1:
            case BinaryTag.LIST /* 6 */:
            case 27:
                objArr[0] = "annotations";
                break;
            case BinaryTag.INT /* 2 */:
            case BinaryTag.MAP /* 7 */:
                objArr[0] = "name";
                break;
            case BinaryTag.LONG /* 3 */:
            case 8:
            case 26:
                objArr[0] = "kind";
                break;
            case BinaryTag.FLOAT /* 4 */:
            case BinaryTag.BYTE_ARRAY /* 9 */:
            case 28:
                objArr[0] = "source";
                break;
            case BinaryTag.DOUBLE /* 5 */:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case BinaryTag.EXTERNAL_SCHEMA /* 10 */:
            case 15:
            case 20:
                objArr[0] = "typeParameters";
                break;
            case 11:
            case 16:
            case 21:
                objArr[0] = "unsubstitutedValueParameters";
                break;
            case 12:
            case 17:
            case 22:
                objArr[0] = "visibility";
                break;
            case 13:
            case 18:
            case 23:
            case 24:
            case 29:
            case 30:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/SimpleFunctionDescriptorImpl";
                break;
            case 14:
            case 19:
                objArr[0] = "contextReceiverParameters";
                break;
            case 25:
                objArr[0] = "newOwner";
                break;
        }
        if (i == 13 || i == 18 || i == 23) {
            objArr[1] = "initialize";
        } else if (i == 24) {
            objArr[1] = "getOriginal";
        } else if (i == 29) {
            objArr[1] = "copy";
        } else if (i != 30) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/SimpleFunctionDescriptorImpl";
        } else {
            objArr[1] = "newCopyBuilder";
        }
        switch (i) {
            case BinaryTag.DOUBLE /* 5 */:
            case BinaryTag.LIST /* 6 */:
            case BinaryTag.MAP /* 7 */:
            case 8:
            case BinaryTag.BYTE_ARRAY /* 9 */:
                objArr[2] = "create";
                break;
            case BinaryTag.EXTERNAL_SCHEMA /* 10 */:
            case 11:
            case 12:
            case 14:
            case 15:
            case 16:
            case 17:
            case 19:
            case 20:
            case 21:
            case 22:
                objArr[2] = "initialize";
                break;
            case 13:
            case 18:
            case 23:
            case 24:
            case 29:
            case 30:
                break;
            case 25:
            case 26:
            case 27:
            case 28:
                objArr[2] = "createSubstitutedCopy";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i != 13 && i != 18 && i != 23 && i != 24 && i != 29 && i != 30) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public static wp6 u1(if4 if4Var, vi4 vi4Var, int i, dt6 dt6Var) {
        bd bdVar = pr2.y;
        if (if4Var == null) {
            u0(5);
            throw null;
        }
        if (vi4Var == null) {
            u0(7);
            throw null;
        }
        if (i == 0) {
            u0(8);
            throw null;
        }
        if (dt6Var != null) {
            return new wp6(if4Var, null, bdVar, vi4Var, i, dt6Var);
        }
        u0(9);
        throw null;
    }

    @Override // defpackage.vk2, defpackage.tk2
    public sk2 l0() {
        return p1(ji7.b);
    }

    @Override // defpackage.vk2
    public vk2 l1(int i, cd cdVar, f51 f51Var, tk2 tk2Var, vi4 vi4Var, dt6 dt6Var) {
        if (f51Var == null) {
            u0(25);
            throw null;
        }
        if (i == 0) {
            u0(26);
            throw null;
        }
        if (cdVar == null) {
            u0(27);
            throw null;
        }
        wp6 wp6Var = (wp6) tk2Var;
        if (vi4Var == null) {
            vi4Var = getName();
        }
        return new wp6(f51Var, wp6Var, cdVar, vi4Var, i, dt6Var);
    }

    @Override // defpackage.i51
    /* JADX INFO: renamed from: v1, reason: merged with bridge method [inline-methods] */
    public final wp6 a() {
        wp6 wp6Var = (wp6) super.a();
        if (wp6Var != null) {
            return wp6Var;
        }
        u0(24);
        throw null;
    }

    @Override // defpackage.vk2
    /* JADX INFO: renamed from: w1, reason: merged with bridge method [inline-methods] */
    public final wp6 o1(so3 so3Var, so3 so3Var2, List list, List list2, List list3, vn3 vn3Var, ze4 ze4Var, bf1 bf1Var) {
        if (list == null) {
            u0(14);
            throw null;
        }
        if (list2 == null) {
            u0(15);
            throw null;
        }
        if (list3 == null) {
            u0(16);
            throw null;
        }
        if (bf1Var != null) {
            return x1(so3Var, so3Var2, list, list2, list3, vn3Var, ze4Var, bf1Var, null);
        }
        u0(17);
        throw null;
    }

    public wp6 x1(so3 so3Var, so3 so3Var2, List list, List list2, List list3, vn3 vn3Var, ze4 ze4Var, bf1 bf1Var, Map map) {
        if (list == null) {
            u0(19);
            throw null;
        }
        if (list2 == null) {
            u0(20);
            throw null;
        }
        if (list3 == null) {
            u0(21);
            throw null;
        }
        if (bf1Var == null) {
            u0(22);
            throw null;
        }
        super.o1(so3Var, so3Var2, list, list2, list3, vn3Var, ze4Var, bf1Var);
        if (map != null && !map.isEmpty()) {
            this.a0 = new LinkedHashMap(map);
        }
        return this;
    }
}
