package defpackage;

import io.github.expo.kolibri.binary.BinaryTag;
import io.github.expo.kolibri.binary.StringScratchKt;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class gn3 {
    public static final vi4 e = vi4.g("<built-ins module>");
    public of4 a;
    public final gw3 b;
    public final dw3 c;
    public final iw3 d;

    public gn3(iw3 iw3Var) {
        this.d = iw3Var;
        iw3Var.a(new en3(this, 0));
        this.b = new gw3(iw3Var, new en3(this, 1));
        this.c = iw3Var.b(new yc(this, 1));
    }

    public static boolean A(f51 f51Var) {
        if (f51Var != null) {
            return ye1.i(f51Var, f70.class, false) != null;
        }
        a(9);
        throw null;
    }

    public static boolean B(vn3 vn3Var, of2 of2Var) {
        if (vn3Var == null) {
            a(97);
            throw null;
        }
        if (of2Var != null) {
            return I(vn3Var.L(), of2Var);
        }
        a(98);
        throw null;
    }

    public static boolean C(vn3 vn3Var, of2 of2Var) {
        if (of2Var != null) {
            return B(vn3Var, of2Var) && !vn3Var.N();
        }
        a(135);
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean D(i51 i51Var) {
        if (i51Var.a().getAnnotations().p(uy6.m)) {
            return true;
        }
        if (!(i51Var instanceof rd5)) {
            return false;
        }
        rd5 rd5Var = (rd5) i51Var;
        boolean zT = rd5Var.T();
        ud5 ud5VarB = rd5Var.b();
        yd5 yd5VarC = rd5Var.c();
        if (ud5VarB == null || !D(ud5VarB)) {
            return false;
        }
        if (zT) {
            return yd5VarC != null && D(yd5VarC);
        }
        return true;
    }

    public static boolean E(vn3 vn3Var, of2 of2Var) {
        if (vn3Var == null) {
            a(105);
            throw null;
        }
        if (of2Var != null) {
            return !vn3Var.N() && B(vn3Var, of2Var);
        }
        a(106);
        throw null;
    }

    public static boolean F(vn3 vn3Var) {
        if (vn3Var == null) {
            a(136);
            throw null;
        }
        if (vn3Var != null) {
            return B(vn3Var, uy6.b) && !oi7.e(vn3Var);
        }
        a(138);
        throw null;
    }

    public static boolean G(vn3 vn3Var) {
        if (vn3Var.N()) {
            return false;
        }
        li0 li0VarA = vn3Var.L().a();
        return (li0VarA instanceof if4) && u((if4) li0VarA) != null;
    }

    public static boolean H(vn3 vn3Var) {
        return E(vn3Var, uy6.f);
    }

    public static boolean I(eh7 eh7Var, of2 of2Var) {
        if (eh7Var == null) {
            a(101);
            throw null;
        }
        if (of2Var != null) {
            li0 li0VarA = eh7Var.a();
            return (li0VarA instanceof if4) && b((if4) li0VarA, of2Var);
        }
        a(102);
        throw null;
    }

    public static boolean J(li0 li0Var) {
        if (li0Var == null) {
            a(10);
            throw null;
        }
        for (f51 f51VarH = li0Var; f51VarH != null; f51VarH = f51VarH.h()) {
            if (f51VarH instanceof oz4) {
                return ((pz4) ((oz4) f51VarH)).C.c(vy6.k);
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0035 */
    public static /* synthetic */ void a(int i) {
        String str;
        int i2;
        if (i != 11 && i != 13 && i != 15 && i != 69 && i != 74 && i != 81 && i != 84 && i != 86 && i != 87) {
            switch (i) {
                default:
                    switch (i) {
                        default:
                            switch (i) {
                                default:
                                    switch (i) {
                                        case 55:
                                        case 56:
                                        case 57:
                                        case 58:
                                        case 59:
                                        case 60:
                                        case 61:
                                        case 62:
                                        case yh7.c /* 63 */:
                                        case 64:
                                        case 65:
                                        case 66:
                                        case 67:
                                            break;
                                        default:
                                            str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                                            break;
                                    }
                                case 48:
                                case 49:
                                case 50:
                                case 51:
                                case 52:
                                case 53:
                                    str = "@NotNull method %s.%s must not return null";
                                    break;
                            }
                        case 18:
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                        case 26:
                        case 27:
                        case 28:
                        case 29:
                        case 30:
                        case 31:
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                        case 38:
                        case 39:
                        case 40:
                        case 41:
                        case 42:
                        case 43:
                        case 44:
                        case 45:
                        case 46:
                            str = "@NotNull method %s.%s must not return null";
                            break;
                    }
                case BinaryTag.LONG /* 3 */:
                case BinaryTag.FLOAT /* 4 */:
                case BinaryTag.DOUBLE /* 5 */:
                case BinaryTag.LIST /* 6 */:
                case BinaryTag.MAP /* 7 */:
                case 8:
                    str = "@NotNull method %s.%s must not return null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i != 11 && i != 13 && i != 15 && i != 69 && i != 74 && i != 81 && i != 84 && i != 86 && i != 87) {
            switch (i) {
                case BinaryTag.LONG /* 3 */:
                case BinaryTag.FLOAT /* 4 */:
                case BinaryTag.DOUBLE /* 5 */:
                case BinaryTag.LIST /* 6 */:
                case BinaryTag.MAP /* 7 */:
                case 8:
                    i2 = 2;
                    break;
                default:
                    switch (i) {
                        case 18:
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                        case 26:
                        case 27:
                        case 28:
                        case 29:
                        case 30:
                        case 31:
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                        case 38:
                        case 39:
                        case 40:
                        case 41:
                        case 42:
                        case 43:
                        case 44:
                        case 45:
                        case 46:
                            i2 = 2;
                            break;
                        default:
                            switch (i) {
                                case 48:
                                case 49:
                                case 50:
                                case 51:
                                case 52:
                                case 53:
                                    i2 = 2;
                                    break;
                                default:
                                    switch (i) {
                                        case 55:
                                        case 56:
                                        case 57:
                                        case 58:
                                        case 59:
                                        case 60:
                                        case 61:
                                        case 62:
                                        case yh7.c /* 63 */:
                                        case 64:
                                        case 65:
                                        case 66:
                                        case 67:
                                            i2 = 2;
                                            break;
                                        default:
                                            i2 = 3;
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        } else {
            i2 = 2;
        }
        Object[] objArr = new Object[i2];
        switch (i) {
            case 1:
            case 72:
                objArr[0] = "module";
                break;
            case BinaryTag.INT /* 2 */:
                objArr[0] = "computation";
                break;
            case BinaryTag.LONG /* 3 */:
            case BinaryTag.FLOAT /* 4 */:
            case BinaryTag.DOUBLE /* 5 */:
            case BinaryTag.LIST /* 6 */:
            case BinaryTag.MAP /* 7 */:
            case 8:
            case 11:
            case 13:
            case 15:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 48:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case yh7.c /* 63 */:
            case 64:
            case 65:
            case 66:
            case 67:
            case 69:
            case 74:
            case 81:
            case 84:
            case 86:
            case 87:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns";
                break;
            case BinaryTag.BYTE_ARRAY /* 9 */:
            case BinaryTag.EXTERNAL_SCHEMA /* 10 */:
            case 76:
            case 77:
            case 89:
            case 96:
            case 103:
            case 107:
            case 108:
            case 143:
            case 146:
            case 147:
            case 149:
            case 157:
            case 158:
            case 159:
                objArr[0] = "descriptor";
                break;
            case 12:
            case 98:
            case 100:
            case 102:
            case 104:
            case 106:
            case 135:
                objArr[0] = "fqName";
                break;
            case 14:
                objArr[0] = "simpleName";
                break;
            case 16:
            case 17:
            case 54:
            case 88:
            case 90:
            case 91:
            case 92:
            case 93:
            case 94:
            case 95:
            case 97:
            case 99:
            case 105:
            case 109:
            case 110:
            case 111:
            case 113:
            case 114:
            case 115:
            case 116:
            case 117:
            case 118:
            case 119:
            case 120:
            case 121:
            case 122:
            case 123:
            case 124:
            case 125:
            case 126:
            case 127:
            case StringScratchKt.STRING_SCRATCH_MIN_CAPACITY /* 128 */:
            case 129:
            case 130:
            case 131:
            case 132:
            case 133:
            case 134:
            case 136:
            case 137:
            case 138:
            case 139:
            case 140:
            case 141:
            case 142:
            case 144:
            case 145:
            case 148:
            case 150:
            case 151:
            case 152:
            case 153:
            case 154:
            case 155:
            case 156:
            case 161:
                objArr[0] = "type";
                break;
            case 47:
                objArr[0] = "classSimpleName";
                break;
            case 68:
            case 70:
                objArr[0] = "arrayType";
                break;
            case 71:
                objArr[0] = "notNullArrayType";
                break;
            case 73:
                objArr[0] = "primitiveType";
                break;
            case 75:
                objArr[0] = "kotlinType";
                break;
            case 78:
            case 82:
                objArr[0] = "projectionType";
                break;
            case 79:
            case 83:
            case 85:
                objArr[0] = "argument";
                break;
            case 80:
                objArr[0] = "annotations";
                break;
            case 101:
                objArr[0] = "typeConstructor";
                break;
            case 112:
                objArr[0] = "classDescriptor";
                break;
            case 160:
                objArr[0] = "declarationDescriptor";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        if (i == 11) {
            objArr[1] = "getBuiltInsPackageScope";
        } else if (i == 13) {
            objArr[1] = "getBuiltInClassByFqName";
        } else if (i == 15) {
            objArr[1] = "getBuiltInClassByName";
        } else if (i == 69) {
            objArr[1] = "getArrayElementType";
        } else if (i == 74) {
            objArr[1] = "getPrimitiveArrayKotlinType";
        } else if (i == 81 || i == 84) {
            objArr[1] = "getArrayType";
        } else if (i == 86) {
            objArr[1] = "getEnumType";
        } else if (i != 87) {
            switch (i) {
                case BinaryTag.LONG /* 3 */:
                    objArr[1] = "getAdditionalClassPartsProvider";
                    break;
                case BinaryTag.FLOAT /* 4 */:
                    objArr[1] = "getPlatformDependentDeclarationFilter";
                    break;
                case BinaryTag.DOUBLE /* 5 */:
                    objArr[1] = "getClassDescriptorFactories";
                    break;
                case BinaryTag.LIST /* 6 */:
                    objArr[1] = "getStorageManager";
                    break;
                case BinaryTag.MAP /* 7 */:
                    objArr[1] = "getBuiltInsModule";
                    break;
                case 8:
                    objArr[1] = "getBuiltInPackagesImportedByDefault";
                    break;
                default:
                    switch (i) {
                        case 18:
                            objArr[1] = "getSuspendFunction";
                            break;
                        case 19:
                            objArr[1] = "getKFunction";
                            break;
                        case 20:
                            objArr[1] = "getKSuspendFunction";
                            break;
                        case 21:
                            objArr[1] = "getKClass";
                            break;
                        case 22:
                            objArr[1] = "getKType";
                            break;
                        case 23:
                            objArr[1] = "getKCallable";
                            break;
                        case 24:
                            objArr[1] = "getKProperty";
                            break;
                        case 25:
                            objArr[1] = "getKProperty0";
                            break;
                        case 26:
                            objArr[1] = "getKProperty1";
                            break;
                        case 27:
                            objArr[1] = "getKProperty2";
                            break;
                        case 28:
                            objArr[1] = "getKMutableProperty0";
                            break;
                        case 29:
                            objArr[1] = "getKMutableProperty1";
                            break;
                        case 30:
                            objArr[1] = "getKMutableProperty2";
                            break;
                        case 31:
                            objArr[1] = "getIterator";
                            break;
                        case 32:
                            objArr[1] = "getIterable";
                            break;
                        case 33:
                            objArr[1] = "getMutableIterable";
                            break;
                        case 34:
                            objArr[1] = "getMutableIterator";
                            break;
                        case 35:
                            objArr[1] = "getCollection";
                            break;
                        case 36:
                            objArr[1] = "getMutableCollection";
                            break;
                        case 37:
                            objArr[1] = "getList";
                            break;
                        case 38:
                            objArr[1] = "getMutableList";
                            break;
                        case 39:
                            objArr[1] = "getSet";
                            break;
                        case 40:
                            objArr[1] = "getMutableSet";
                            break;
                        case 41:
                            objArr[1] = "getMap";
                            break;
                        case 42:
                            objArr[1] = "getMutableMap";
                            break;
                        case 43:
                            objArr[1] = "getMapEntry";
                            break;
                        case 44:
                            objArr[1] = "getMutableMapEntry";
                            break;
                        case 45:
                            objArr[1] = "getListIterator";
                            break;
                        case 46:
                            objArr[1] = "getMutableListIterator";
                            break;
                        default:
                            switch (i) {
                                case 48:
                                    objArr[1] = "getBuiltInTypeByClassName";
                                    break;
                                case 49:
                                    objArr[1] = "getNothingType";
                                    break;
                                case 50:
                                    objArr[1] = "getNullableNothingType";
                                    break;
                                case 51:
                                    objArr[1] = "getAnyType";
                                    break;
                                case 52:
                                    objArr[1] = "getNullableAnyType";
                                    break;
                                case 53:
                                    objArr[1] = "getDefaultBound";
                                    break;
                                default:
                                    switch (i) {
                                        case 55:
                                            objArr[1] = "getPrimitiveKotlinType";
                                            break;
                                        case 56:
                                            objArr[1] = "getNumberType";
                                            break;
                                        case 57:
                                            objArr[1] = "getByteType";
                                            break;
                                        case 58:
                                            objArr[1] = "getShortType";
                                            break;
                                        case 59:
                                            objArr[1] = "getIntType";
                                            break;
                                        case 60:
                                            objArr[1] = "getLongType";
                                            break;
                                        case 61:
                                            objArr[1] = "getFloatType";
                                            break;
                                        case 62:
                                            objArr[1] = "getDoubleType";
                                            break;
                                        case yh7.c /* 63 */:
                                            objArr[1] = "getCharType";
                                            break;
                                        case 64:
                                            objArr[1] = "getBooleanType";
                                            break;
                                        case 65:
                                            objArr[1] = "getUnitType";
                                            break;
                                        case 66:
                                            objArr[1] = "getStringType";
                                            break;
                                        case 67:
                                            objArr[1] = "getIterableType";
                                            break;
                                        default:
                                            objArr[1] = "kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns";
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        } else {
            objArr[1] = "getAnnotationType";
        }
        switch (i) {
            case 1:
                objArr[2] = "setBuiltInsModule";
                break;
            case BinaryTag.INT /* 2 */:
                objArr[2] = "setPostponedBuiltinsModuleComputation";
                break;
            case BinaryTag.LONG /* 3 */:
            case BinaryTag.FLOAT /* 4 */:
            case BinaryTag.DOUBLE /* 5 */:
            case BinaryTag.LIST /* 6 */:
            case BinaryTag.MAP /* 7 */:
            case 8:
            case 11:
            case 13:
            case 15:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 48:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case yh7.c /* 63 */:
            case 64:
            case 65:
            case 66:
            case 67:
            case 69:
            case 74:
            case 81:
            case 84:
            case 86:
            case 87:
                break;
            case BinaryTag.BYTE_ARRAY /* 9 */:
                objArr[2] = "isBuiltIn";
                break;
            case BinaryTag.EXTERNAL_SCHEMA /* 10 */:
                objArr[2] = "isUnderKotlinPackage";
                break;
            case 12:
                objArr[2] = "getBuiltInClassByFqName";
                break;
            case 14:
                objArr[2] = "getBuiltInClassByName";
                break;
            case 16:
                objArr[2] = "getPrimitiveClassDescriptor";
                break;
            case 17:
                objArr[2] = "getPrimitiveArrayClassDescriptor";
                break;
            case 47:
                objArr[2] = "getBuiltInTypeByClassName";
                break;
            case 54:
                objArr[2] = "getPrimitiveKotlinType";
                break;
            case 68:
                objArr[2] = "getArrayElementType";
                break;
            case 70:
                objArr[2] = "getArrayElementTypeOrNull";
                break;
            case 71:
            case 72:
                objArr[2] = "getElementTypeForUnsignedArray";
                break;
            case 73:
                objArr[2] = "getPrimitiveArrayKotlinType";
                break;
            case 75:
                objArr[2] = "getPrimitiveArrayKotlinTypeByPrimitiveKotlinType";
                break;
            case 76:
            case 93:
                objArr[2] = "getPrimitiveType";
                break;
            case 77:
                objArr[2] = "getPrimitiveArrayType";
                break;
            case 78:
            case 79:
            case 80:
            case 82:
            case 83:
                objArr[2] = "getArrayType";
                break;
            case 85:
                objArr[2] = "getEnumType";
                break;
            case 88:
                objArr[2] = "isArray";
                break;
            case 89:
            case 90:
                objArr[2] = "isArrayOrPrimitiveArray";
                break;
            case 91:
                objArr[2] = "isPrimitiveArray";
                break;
            case 92:
                objArr[2] = "getPrimitiveArrayElementType";
                break;
            case 94:
                objArr[2] = "isPrimitiveType";
                break;
            case 95:
                objArr[2] = "isPrimitiveTypeOrNullablePrimitiveType";
                break;
            case 96:
                objArr[2] = "isPrimitiveClass";
                break;
            case 97:
            case 98:
            case 99:
            case 100:
                objArr[2] = "isConstructedFromGivenClass";
                break;
            case 101:
            case 102:
                objArr[2] = "isTypeConstructorForGivenClass";
                break;
            case 103:
            case 104:
                objArr[2] = "classFqNameEquals";
                break;
            case 105:
            case 106:
                objArr[2] = "isNotNullConstructedFromGivenClass";
                break;
            case 107:
                objArr[2] = "isSpecialClassWithNoSupertypes";
                break;
            case 108:
            case 109:
                objArr[2] = "isAny";
                break;
            case 110:
            case 112:
                objArr[2] = "isBoolean";
                break;
            case 111:
                objArr[2] = "isBooleanOrNullableBoolean";
                break;
            case 113:
                objArr[2] = "isNumber";
                break;
            case 114:
                objArr[2] = "isChar";
                break;
            case 115:
                objArr[2] = "isCharOrNullableChar";
                break;
            case 116:
                objArr[2] = "isInt";
                break;
            case 117:
                objArr[2] = "isByte";
                break;
            case 118:
                objArr[2] = "isLong";
                break;
            case 119:
                objArr[2] = "isLongOrNullableLong";
                break;
            case 120:
                objArr[2] = "isShort";
                break;
            case 121:
                objArr[2] = "isFloat";
                break;
            case 122:
                objArr[2] = "isFloatOrNullableFloat";
                break;
            case 123:
                objArr[2] = "isDouble";
                break;
            case 124:
                objArr[2] = "isUByte";
                break;
            case 125:
                objArr[2] = "isUShort";
                break;
            case 126:
                objArr[2] = "isUInt";
                break;
            case 127:
                objArr[2] = "isULong";
                break;
            case StringScratchKt.STRING_SCRATCH_MIN_CAPACITY /* 128 */:
                objArr[2] = "isUByteArray";
                break;
            case 129:
                objArr[2] = "isUShortArray";
                break;
            case 130:
                objArr[2] = "isUIntArray";
                break;
            case 131:
                objArr[2] = "isULongArray";
                break;
            case 132:
                objArr[2] = "isUnsignedArrayType";
                break;
            case 133:
                objArr[2] = "isDoubleOrNullableDouble";
                break;
            case 134:
            case 135:
                objArr[2] = "isConstructedFromGivenClassAndNotNullable";
                break;
            case 136:
                objArr[2] = "isNothing";
                break;
            case 137:
                objArr[2] = "isNullableNothing";
                break;
            case 138:
                objArr[2] = "isNothingOrNullableNothing";
                break;
            case 139:
                objArr[2] = "isAnyOrNullableAny";
                break;
            case 140:
                objArr[2] = "isNullableAny";
                break;
            case 141:
                objArr[2] = "isDefaultBound";
                break;
            case 142:
                objArr[2] = "isUnit";
                break;
            case 143:
                objArr[2] = "mayReturnNonUnitValue";
                break;
            case 144:
                objArr[2] = "isUnitOrNullableUnit";
                break;
            case 145:
                objArr[2] = "isBooleanOrSubtype";
                break;
            case 146:
                objArr[2] = "isMemberOfAny";
                break;
            case 147:
            case 148:
                objArr[2] = "isEnum";
                break;
            case 149:
            case 150:
                objArr[2] = "isComparable";
                break;
            case 151:
                objArr[2] = "isCollectionOrNullableCollection";
                break;
            case 152:
                objArr[2] = "isListOrNullableList";
                break;
            case 153:
                objArr[2] = "isSetOrNullableSet";
                break;
            case 154:
                objArr[2] = "isMapOrNullableMap";
                break;
            case 155:
                objArr[2] = "isIterableOrNullableIterable";
                break;
            case 156:
                objArr[2] = "isThrowableOrNullableThrowable";
                break;
            case 157:
                objArr[2] = "isThrowable";
                break;
            case 158:
                objArr[2] = "isKClass";
                break;
            case 159:
                objArr[2] = "isNonPrimitiveArray";
                break;
            case 160:
                objArr[2] = "isDeprecated";
                break;
            case 161:
                objArr[2] = "isNotNullOrNullableFunctionSupertype";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i != 11 && i != 13 && i != 15 && i != 69 && i != 74 && i != 81 && i != 84 && i != 86 && i != 87) {
            switch (i) {
                case BinaryTag.LONG /* 3 */:
                case BinaryTag.FLOAT /* 4 */:
                case BinaryTag.DOUBLE /* 5 */:
                case BinaryTag.LIST /* 6 */:
                case BinaryTag.MAP /* 7 */:
                case 8:
                    break;
                default:
                    switch (i) {
                        case 18:
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                        case 26:
                        case 27:
                        case 28:
                        case 29:
                        case 30:
                        case 31:
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                        case 38:
                        case 39:
                        case 40:
                        case 41:
                        case 42:
                        case 43:
                        case 44:
                        case 45:
                        case 46:
                            break;
                        default:
                            switch (i) {
                                case 48:
                                case 49:
                                case 50:
                                case 51:
                                case 52:
                                case 53:
                                    break;
                                default:
                                    switch (i) {
                                        case 55:
                                        case 56:
                                        case 57:
                                        case 58:
                                        case 59:
                                        case 60:
                                        case 61:
                                        case 62:
                                        case yh7.c /* 63 */:
                                        case 64:
                                        case 65:
                                        case 66:
                                        case 67:
                                            break;
                                        default:
                                            throw new IllegalArgumentException(str2);
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        }
        throw new IllegalStateException(str2);
    }

    public static boolean b(if4 if4Var, of2 of2Var) {
        if (if4Var == null) {
            a(103);
            throw null;
        }
        if (of2Var != null) {
            return if4Var.getName().equals(of2Var.f()) && of2Var.equals(ye1.g(if4Var));
        }
        a(104);
        throw null;
    }

    public static db5 s(li0 li0Var) {
        if (li0Var == null) {
            a(77);
            throw null;
        }
        if (uy6.e0.contains(li0Var.getName())) {
            return (db5) uy6.g0.get(ye1.g(li0Var));
        }
        return null;
    }

    public static db5 u(if4 if4Var) {
        if (uy6.d0.contains(if4Var.getName())) {
            return (db5) uy6.f0.get(ye1.g(if4Var));
        }
        return null;
    }

    public static boolean y(vn3 vn3Var) {
        if (vn3Var != null) {
            return B(vn3Var, uy6.a);
        }
        a(139);
        throw null;
    }

    public static boolean z(vn3 vn3Var) {
        if (vn3Var != null) {
            return B(vn3Var, uy6.g);
        }
        a(88);
        throw null;
    }

    public final void c() {
        vi4 vi4Var = e;
        vi4Var.getClass();
        iw3 iw3Var = this.d;
        of4 of4Var = new of4(vi4Var, iw3Var, this, 48);
        this.a = of4Var;
        c70.a.getClass();
        c70 c70Var = (c70) b70.b.getValue();
        of4 of4Var2 = this.a;
        Iterable iterableM = m();
        m45 m45VarQ = q();
        s8 s8VarD = d();
        e70 e70Var = (e70) c70Var;
        e70Var.getClass();
        of4Var2.getClass();
        iterableM.getClass();
        m45VarQ.getClass();
        s8VarD.getClass();
        Set<nf2> set = vy6.r;
        d70 d70Var = new d70(1, e70Var.b, h70.class, "loadResource", "loadResource(Ljava/lang/String;)Ljava/io/InputStream;", 0, 0);
        set.getClass();
        ArrayList arrayList = new ArrayList();
        for (nf2 nf2Var : set) {
            z60.m.getClass();
            InputStream inputStream = (InputStream) d70Var.invoke(z60.a(nf2Var));
            f70 f70VarK = inputStream != null ? ek8.k(nf2Var, iw3Var, of4Var2, inputStream) : null;
            if (f70VarK != null) {
                arrayList.add(f70VarK);
            }
        }
        qz4 qz4Var = new qz4(arrayList);
        r57 r57Var = new r57(iw3Var, of4Var2);
        pm4 pm4Var = new pm4(10, qz4Var);
        z60 z60Var = z60.m;
        df1 df1Var = new df1(iw3Var, of4Var2, pm4Var, new d74(of4Var2, r57Var, z60Var), qz4Var, iterableM, r57Var, s8VarD, m45VarQ, z60Var.a, null, new kl4(iw3Var), 851968);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((f70) it.next()).k1(df1Var);
        }
        of4Var.F = qz4Var;
        of4 of4Var3 = this.a;
        of4Var3.getClass();
        of4Var3.E = new z98(24, zk.x0(new of4[]{of4Var3}));
    }

    public s8 d() {
        return v60.z;
    }

    public final bq6 e() {
        bq6 bq6VarZ = k("Any").Z();
        if (bq6VarZ != null) {
            return bq6VarZ;
        }
        a(51);
        throw null;
    }

    public final vn3 f(vn3 vn3Var) {
        if (vn3Var == null) {
            a(68);
            throw null;
        }
        vn3 vn3VarG = g(vn3Var);
        if (vn3VarG != null) {
            return vn3VarG;
        }
        p70.r(vn3Var, "not array: ");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005b */
    public final vn3 g(vn3 vn3Var) {
        uh0 uh0VarF;
        uh0 uh0Var;
        if4 if4VarS;
        bq6 bq6VarZ;
        if (vn3Var == null) {
            a(70);
            throw null;
        }
        if (!z(vn3Var)) {
            ln7 ln7VarH = oi7.h(vn3Var, false);
            vn3 vn3Var2 = (vn3) ((fn3) this.b.invoke()).b.get(ln7VarH);
            if (vn3Var2 != null) {
                return vn3Var2;
            }
            int i = ye1.a;
            li0 li0VarA = ln7VarH.L().a();
            nf4 nf4VarE = li0VarA == null ? null : ye1.e(li0VarA);
            if (nf4VarE != null) {
                li0 li0VarA2 = ln7VarH.L().a();
                if (li0VarA2 == null) {
                    bq6VarZ = null;
                } else {
                    Set set = cn7.a;
                    vi4 name = li0VarA2.getName();
                    name.getClass();
                    if (!cn7.d.contains(name) || (uh0VarF = af1.f(li0VarA2)) == null || (uh0Var = (uh0) cn7.b.get(uh0VarF)) == null || (if4VarS = qx4.s(nf4VarE, uh0Var)) == null) {
                        bq6VarZ = null;
                    } else {
                        bq6VarZ = if4VarS.Z();
                    }
                }
                if (bq6VarZ != null) {
                    return bq6VarZ;
                }
            }
        } else if (vn3Var.z().size() == 1) {
            return ((ei7) vn3Var.z().get(0)).b();
        }
        return null;
    }

    public final bq6 h(ln7 ln7Var) {
        if (ln7Var != null) {
            return i(fs7.z, ln7Var, pr2.y);
        }
        a(83);
        throw null;
    }

    public final bq6 i(fs7 fs7Var, vn3 vn3Var, cd cdVar) {
        if (vn3Var != null) {
            return l70.F(hl0.d0(cdVar), k("Array"), Collections.singletonList(new xy6(vn3Var, fs7Var)));
        }
        a(79);
        throw null;
    }

    public final if4 j(nf2 nf2Var) {
        if (nf2Var == null) {
            a(12);
            throw null;
        }
        if4 if4VarB = x78.B(l(), nf2Var);
        if (if4VarB != null) {
            return if4VarB;
        }
        a(13);
        throw null;
    }

    public final if4 k(String str) {
        if (str != null) {
            return (if4) this.c.invoke(vi4.e(str));
        }
        a(14);
        throw null;
    }

    public final of4 l() {
        this.a.getClass();
        of4 of4Var = this.a;
        if (of4Var != null) {
            return of4Var;
        }
        a(7);
        throw null;
    }

    public Iterable m() {
        List listSingletonList = Collections.singletonList(new y60(this.d, l()));
        if (listSingletonList != null) {
            return listSingletonList;
        }
        a(5);
        throw null;
    }

    public final bq6 n() {
        bq6 bq6VarP = p();
        if (bq6VarP != null) {
            return bq6VarP;
        }
        a(53);
        throw null;
    }

    public final bq6 o() {
        bq6 bq6VarZ = k("Nothing").Z();
        if (bq6VarZ != null) {
            return bq6VarZ;
        }
        a(49);
        throw null;
    }

    public final bq6 p() {
        bq6 bq6VarH0 = e().h0(true);
        if (bq6VarH0 != null) {
            return bq6VarH0;
        }
        a(52);
        throw null;
    }

    public m45 q() {
        return so4.I;
    }

    public final bq6 r(db5 db5Var) {
        if (db5Var == null) {
            a(73);
            throw null;
        }
        bq6 bq6Var = (bq6) ((fn3) this.b.invoke()).a.get(db5Var);
        if (bq6Var != null) {
            return bq6Var;
        }
        a(74);
        throw null;
    }

    public final bq6 t(db5 db5Var) {
        if (db5Var == null) {
            a(54);
            throw null;
        }
        bq6 bq6VarZ = k(db5Var.x.b()).Z();
        if (bq6VarZ != null) {
            return bq6VarZ;
        }
        a(55);
        throw null;
    }

    public final bq6 v() {
        bq6 bq6VarZ = k("String").Z();
        if (bq6VarZ != null) {
            return bq6VarZ;
        }
        a(66);
        throw null;
    }

    public final if4 w(int i) {
        return j(vy6.f.a(vi4.e(cl2.c.b + i)));
    }

    public final bq6 x() {
        bq6 bq6VarZ = k("Unit").Z();
        if (bq6VarZ != null) {
            return bq6VarZ;
        }
        a(65);
        throw null;
    }
}
