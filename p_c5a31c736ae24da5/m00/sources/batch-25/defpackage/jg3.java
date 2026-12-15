package defpackage;

import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public enum jg3 {
    BOOLEAN(db5.C, "boolean", "Z", "java.lang.Boolean"),
    CHAR(db5.D, "char", "C", "java.lang.Character"),
    BYTE(db5.E, "byte", "B", "java.lang.Byte"),
    SHORT(db5.F, "short", "S", "java.lang.Short"),
    INT(db5.G, "int", "I", "java.lang.Integer"),
    FLOAT(db5.H, "float", "F", "java.lang.Float"),
    LONG(db5.I, "long", "J", "java.lang.Long"),
    DOUBLE(db5.J, "double", "D", "java.lang.Double");

    public static final HashMap J = new HashMap();
    public static final EnumMap K = new EnumMap(db5.class);
    public static final HashMap L = new HashMap();
    public static final HashSet M = new HashSet();
    public static final HashMap N = new HashMap();
    public final nf2 A;
    public final db5 x;
    public final String y;
    public final String z;

    static {
        for (jg3 jg3Var : values()) {
            HashMap map = J;
            String str = jg3Var.y;
            String str2 = jg3Var.z;
            map.put(str, jg3Var);
            K.put(jg3Var.c(), jg3Var);
            L.put(str2, jg3Var);
            String strReplace = jg3Var.A.a.a.replace('.', '/');
            M.add(strReplace);
            N.put(strReplace, "(" + str2 + ")L" + strReplace + ";");
        }
    }

    jg3(db5 db5Var, String str, String str2, String str3) {
        if (db5Var == null) {
            a(8);
            throw null;
        }
        this.x = db5Var;
        this.y = str;
        this.z = str2;
        this.A = new nf2(str3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x000c */
    public static /* synthetic */ void a(int i) {
        String str;
        int i2;
        if (i != 4 && i != 6) {
            switch (i) {
                case 12:
                case 13:
                case 14:
                case 15:
                    str = "@NotNull method %s.%s must not return null";
                    break;
                default:
                    str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i != 4 && i != 6) {
            switch (i) {
                case 12:
                case 13:
                case 14:
                case 15:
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
                objArr[0] = "owner";
                break;
            case 2:
                objArr[0] = "methodDescriptor";
                break;
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
            case 9:
                objArr[0] = "name";
                break;
            case 4:
            case 6:
            case 12:
            case 13:
            case 14:
            case 15:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType";
                break;
            case 5:
                objArr[0] = "type";
                break;
            case 7:
            case 10:
                objArr[0] = "desc";
                break;
            case 8:
                objArr[0] = "primitiveType";
                break;
            case 11:
                objArr[0] = "wrapperClassName";
                break;
            default:
                objArr[0] = "internalName";
                break;
        }
        if (i != 4 && i != 6) {
            switch (i) {
                case 12:
                    objArr[1] = "getPrimitiveType";
                    break;
                case 13:
                    objArr[1] = "getJavaKeywordName";
                    break;
                case 14:
                    objArr[1] = "getDesc";
                    break;
                case 15:
                    objArr[1] = "getWrapperFqName";
                    break;
                default:
                    objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType";
                    break;
            }
        } else {
            objArr[1] = "get";
        }
        switch (i) {
            case 1:
            case 2:
                objArr[2] = "isBoxingMethodDescriptor";
                break;
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
            case 5:
                objArr[2] = "get";
                break;
            case 4:
            case 6:
            case 12:
            case 13:
            case 14:
            case 15:
                break;
            case 7:
                objArr[2] = "getByDesc";
                break;
            case 8:
            case 9:
            case 10:
            case 11:
                objArr[2] = "<init>";
                break;
            default:
                objArr[2] = "isWrapperClassInternalName";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i != 4 && i != 6) {
            switch (i) {
                case 12:
                case 13:
                case 14:
                case 15:
                    break;
                default:
                    throw new IllegalArgumentException(str2);
            }
        }
        throw new IllegalStateException(str2);
    }

    public static jg3 b(String str) {
        jg3 jg3Var = (jg3) J.get(str);
        if (jg3Var != null) {
            return jg3Var;
        }
        p70.g("Non-primitive type name passed: ".concat(str));
        return null;
    }

    public final db5 c() {
        db5 db5Var = this.x;
        if (db5Var != null) {
            return db5Var;
        }
        a(12);
        throw null;
    }
}
