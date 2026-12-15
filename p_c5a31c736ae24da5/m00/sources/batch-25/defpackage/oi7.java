package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class oi7 {
    public static final xt1 a = au1.c(zt1.I, new String[0]);
    public static final xt1 b = au1.c(zt1.F, new String[0]);
    public static final ni7 c = new ni7("NO_EXPECTED_TYPE");
    public static final ni7 d = new ni7("UNIT_EXPECTED_TYPE");

    /* JADX WARN: Code duplicated, block: B:17:0x0035 */
    /* JADX WARN: Code duplicated, block: B:75:0x010b */
    /* JADX WARN: Code duplicated, block: B:82:0x0120 */
    public static /* synthetic */ void a(int i) {
        String str;
        int i2;
        if (i != 4 && i != 9 && i != 11 && i != 15 && i != 17 && i != 19 && i != 26 && i != 35 && i != 48 && i != 53 && i != 6 && i != 7) {
            switch (i) {
                case 56:
                case 57:
                case 58:
                case 59:
                    str = "@NotNull method %s.%s must not return null";
                    break;
                default:
                    str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i != 4 && i != 9 && i != 11 && i != 15 && i != 17 && i != 19 && i != 26 && i != 35 && i != 48 && i != 53 && i != 6 && i != 7) {
            switch (i) {
                case 56:
                case 57:
                case 58:
                case 59:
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
            case 4:
            case 6:
            case 7:
            case 9:
            case 11:
            case 15:
            case 17:
            case 19:
            case 26:
            case 35:
            case 48:
            case 53:
            case 56:
            case 57:
            case 58:
            case 59:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/TypeUtils";
                break;
            case 5:
            case 8:
            case 10:
            case 18:
            case 23:
            case 25:
            case 27:
            case 28:
            case 29:
            case 30:
            case 38:
            case 40:
            default:
                objArr[0] = "type";
                break;
            case 12:
                objArr[0] = "typeConstructor";
                break;
            case 13:
                objArr[0] = "unsubstitutedMemberScope";
                break;
            case 14:
                objArr[0] = "refinedTypeFactory";
                break;
            case 16:
                objArr[0] = "parameters";
                break;
            case 20:
                objArr[0] = "subType";
                break;
            case 21:
                objArr[0] = "superType";
                break;
            case 22:
                objArr[0] = "substitutor";
                break;
            case 24:
                objArr[0] = "result";
                break;
            case 31:
            case 33:
                objArr[0] = "clazz";
                break;
            case 32:
                objArr[0] = "typeArguments";
                break;
            case 34:
                objArr[0] = "projections";
                break;
            case 36:
                objArr[0] = "a";
                break;
            case 37:
                objArr[0] = "b";
                break;
            case 39:
                objArr[0] = "typeParameters";
                break;
            case 41:
                objArr[0] = "typeParameterConstructors";
                break;
            case 42:
                objArr[0] = "specialType";
                break;
            case 43:
            case 44:
                objArr[0] = "isSpecialType";
                break;
            case 45:
            case 46:
                objArr[0] = "parameterDescriptor";
                break;
            case 47:
            case 51:
                objArr[0] = "numberValueTypeConstructor";
                break;
            case 49:
            case 50:
                objArr[0] = "supertypes";
                break;
            case 52:
            case 55:
                objArr[0] = "expectedType";
                break;
            case 54:
                objArr[0] = "literalTypeConstructor";
                break;
        }
        if (i == 4) {
            objArr[1] = "makeNullableAsSpecified";
        } else if (i == 9) {
            objArr[1] = "makeNullableIfNeeded";
        } else if (i == 11 || i == 15) {
            objArr[1] = "makeUnsubstitutedType";
        } else if (i == 17) {
            objArr[1] = "getDefaultTypeProjections";
        } else if (i == 19) {
            objArr[1] = "getImmediateSupertypes";
        } else if (i == 26) {
            objArr[1] = "getAllSupertypes";
        } else if (i == 35) {
            objArr[1] = "substituteProjectionsForParameters";
        } else if (i == 48) {
            objArr[1] = "getDefaultPrimitiveNumberType";
        } else if (i != 53) {
            if (i != 6 && i != 7) {
                switch (i) {
                    case 56:
                    case 57:
                    case 58:
                    case 59:
                        objArr[1] = "getPrimitiveNumberType";
                        break;
                    default:
                        objArr[1] = "kotlin/reflect/jvm/internal/impl/types/TypeUtils";
                        break;
                }
            } else {
                objArr[1] = "makeNullableIfNeeded";
            }
        } else {
            objArr[1] = "getPrimitiveNumberType";
        }
        switch (i) {
            case 1:
                objArr[2] = "makeNullable";
                break;
            case 2:
                objArr[2] = "makeNotNullable";
                break;
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                objArr[2] = "makeNullableAsSpecified";
                break;
            case 4:
            case 6:
            case 7:
            case 9:
            case 11:
            case 15:
            case 17:
            case 19:
            case 26:
            case 35:
            case 48:
            case 53:
            case 56:
            case 57:
            case 58:
            case 59:
                break;
            case 5:
            case 8:
                objArr[2] = "makeNullableIfNeeded";
                break;
            case 10:
                objArr[2] = "canHaveSubtypes";
                break;
            case 12:
            case 13:
            case 14:
                objArr[2] = "makeUnsubstitutedType";
                break;
            case 16:
                objArr[2] = "getDefaultTypeProjections";
                break;
            case 18:
                objArr[2] = "getImmediateSupertypes";
                break;
            case 20:
            case 21:
            case 22:
                objArr[2] = "createSubstitutedSupertype";
                break;
            case 23:
            case 24:
                objArr[2] = "collectAllSupertypes";
                break;
            case 25:
                objArr[2] = "getAllSupertypes";
                break;
            case 27:
                objArr[2] = "isNullableType";
                break;
            case 28:
                objArr[2] = "acceptsNullable";
                break;
            case 29:
                objArr[2] = "hasNullableSuperType";
                break;
            case 30:
                objArr[2] = "getClassDescriptor";
                break;
            case 31:
            case 32:
                objArr[2] = "substituteParameters";
                break;
            case 33:
            case 34:
                objArr[2] = "substituteProjectionsForParameters";
                break;
            case 36:
            case 37:
                objArr[2] = "equalTypes";
                break;
            case 38:
            case 39:
                objArr[2] = "dependsOnTypeParameters";
                break;
            case 40:
            case 41:
                objArr[2] = "dependsOnTypeConstructors";
                break;
            case 42:
            case 43:
            case 44:
                objArr[2] = "contains";
                break;
            case 45:
            case 46:
                objArr[2] = "makeStarProjection";
                break;
            case 47:
            case 49:
                objArr[2] = "getDefaultPrimitiveNumberType";
                break;
            case 50:
                objArr[2] = "findByFqName";
                break;
            case 51:
            case 52:
            case 54:
            case 55:
                objArr[2] = "getPrimitiveNumberType";
                break;
            case 60:
                objArr[2] = "isTypeParameter";
                break;
            case 61:
                objArr[2] = "isReifiedTypeParameter";
                break;
            case 62:
                objArr[2] = "isNonReifiedTypeParameter";
                break;
            case 63:
                objArr[2] = "getTypeParameterDescriptorOrNull";
                break;
            default:
                objArr[2] = "noExpectedType";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i != 4 && i != 9 && i != 11 && i != 15 && i != 17 && i != 19 && i != 26 && i != 35 && i != 48 && i != 53 && i != 6 && i != 7) {
            switch (i) {
                case 56:
                case 57:
                case 58:
                case 59:
                    break;
                default:
                    throw new IllegalArgumentException(str2);
            }
        }
        throw new IllegalStateException(str2);
    }

    public static boolean b(vn3 vn3Var) {
        if (vn3Var == null) {
            a(28);
            throw null;
        }
        if (vn3Var.N()) {
            return true;
        }
        return (vn3Var.d0() instanceof ab2) && b(((ab2) vn3Var.d0()).z);
    }

    public static boolean c(vn3 vn3Var, Function1 function1, as6 as6Var) {
        if (vn3Var == null) {
            return false;
        }
        ln7 ln7VarD0 = vn3Var.d0();
        if (m(vn3Var)) {
            return ((Boolean) function1.invoke(ln7VarD0)).booleanValue();
        }
        if (as6Var != null && as6Var.contains(vn3Var)) {
            return false;
        }
        if (((Boolean) function1.invoke(ln7VarD0)).booleanValue()) {
            return true;
        }
        if (as6Var == null) {
            int i = as6.z;
            as6Var = qx4.g();
        }
        as6Var.add(vn3Var);
        ab2 ab2Var = ln7VarD0 instanceof ab2 ? (ab2) ln7VarD0 : null;
        if (ab2Var != null && (c(ab2Var.y, function1, as6Var) || c(ab2Var.z, function1, as6Var))) {
            return true;
        }
        if ((ln7VarD0 instanceof sc1) && c(((sc1) ln7VarD0).y, function1, as6Var)) {
            return true;
        }
        eh7 eh7VarL = vn3Var.L();
        if (eh7VarL instanceof o73) {
            Iterator it = ((o73) eh7VarL).b.iterator();
            while (it.hasNext()) {
                if (c((vn3) it.next(), function1, as6Var)) {
                    return true;
                }
            }
            return false;
        }
        for (ei7 ei7Var : vn3Var.z()) {
            if (!ei7Var.c() && c(ei7Var.b(), function1, as6Var)) {
                return true;
            }
        }
        return false;
    }

    public static List d(List list) {
        if (list == null) {
            a(16);
            throw null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new xy6(((ai7) it.next()).Z()));
        }
        return gl0.b1(arrayList);
    }

    public static boolean e(vn3 vn3Var) throws ii7 {
        if (vn3Var == null) {
            a(27);
            throw null;
        }
        if (!vn3Var.N() && (!(vn3Var.d0() instanceof ab2) || !e(((ab2) vn3Var.d0()).z))) {
            if (!(vn3Var.d0() instanceof sc1)) {
                if (f(vn3Var)) {
                    if (!(vn3Var.L().a() instanceof if4)) {
                        ji7 ji7VarD = ji7.d(vn3Var);
                        Collection<vn3> collectionB = vn3Var.L().b();
                        ArrayList arrayList = new ArrayList(collectionB.size());
                        for (vn3 vn3Var2 : collectionB) {
                            if (vn3Var2 == null) {
                                a(21);
                                throw null;
                            }
                            vn3 vn3VarH = ji7VarD.h(vn3Var2, fs7.z);
                            vn3 vn3VarI = vn3VarH != null ? i(vn3VarH, vn3Var.N()) : null;
                            if (vn3VarI != null) {
                                arrayList.add(vn3VarI);
                            }
                        }
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            if (e((vn3) it.next())) {
                                return true;
                            }
                        }
                    }
                    return false;
                }
                eh7 eh7VarL = vn3Var.L();
                if (eh7VarL instanceof o73) {
                    Iterator it2 = ((o73) eh7VarL).b.iterator();
                    while (it2.hasNext()) {
                        if (e((vn3) it2.next())) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public static boolean f(vn3 vn3Var) {
        if (vn3Var == null) {
            a(60);
            throw null;
        }
        if ((vn3Var.L().a() instanceof ai7 ? (ai7) vn3Var.L().a() : null) != null) {
            return true;
        }
        vn3Var.L();
        return false;
    }

    public static ln7 g(vn3 vn3Var) {
        if (vn3Var != null) {
            return h(vn3Var, true);
        }
        a(1);
        throw null;
    }

    public static ln7 h(vn3 vn3Var, boolean z) {
        if (vn3Var == null) {
            a(3);
            throw null;
        }
        ln7 ln7VarH0 = vn3Var.d0().h0(z);
        if (ln7VarH0 != null) {
            return ln7VarH0;
        }
        a(4);
        throw null;
    }

    public static vn3 i(vn3 vn3Var, boolean z) {
        if (vn3Var != null) {
            return z ? h(vn3Var, true) : vn3Var;
        }
        a(8);
        throw null;
    }

    public static bq6 j(bq6 bq6Var, boolean z) {
        if (bq6Var == null) {
            a(5);
            throw null;
        }
        if (!z) {
            return bq6Var;
        }
        bq6 bq6VarO0 = bq6Var.o0(true);
        if (bq6VarO0 != null) {
            return bq6VarO0;
        }
        a(6);
        throw null;
    }

    public static xy6 k(ai7 ai7Var) {
        if (ai7Var != null) {
            return new xy6(ai7Var);
        }
        a(45);
        throw null;
    }

    public static ei7 l(ai7 ai7Var, ib3 ib3Var) {
        if (ai7Var != null) {
            return ib3Var.a == mi7.x ? new xy6(lq7.K(ai7Var)) : new xy6(ai7Var);
        }
        a(46);
        throw null;
    }

    public static boolean m(vn3 vn3Var) {
        if (vn3Var != null) {
            return vn3Var == c || vn3Var == d;
        }
        a(0);
        throw null;
    }
}
