package defpackage;

import java.util.HashMap;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class ka3 {
    public static final bf1 a;
    public static final bf1 b;
    public static final bf1 c;
    public static final HashMap d;

    static {
        qb3 qb3Var = qb3.A;
        bf1 bf1Var = new bf1(qb3Var, 9);
        a = bf1Var;
        sb3 sb3Var = sb3.A;
        bf1 bf1Var2 = new bf1(sb3Var, 10);
        b = bf1Var2;
        rb3 rb3Var = rb3.A;
        bf1 bf1Var3 = new bf1(rb3Var, 11);
        c = bf1Var3;
        HashMap map = new HashMap();
        d = map;
        map.put(qb3Var, bf1Var);
        map.put(sb3Var, bf1Var2);
        map.put(rb3Var, bf1Var3);
    }

    public static /* synthetic */ void a(int i) {
        String str = (i == 5 || i == 6) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 5 || i == 6) ? 2 : 3];
        switch (i) {
            case 1:
                objArr[0] = "from";
                break;
            case 2:
                objArr[0] = "first";
                break;
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                objArr[0] = "second";
                break;
            case 4:
                objArr[0] = "visibility";
                break;
            case 5:
            case 6:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities";
                break;
            default:
                objArr[0] = "what";
                break;
        }
        if (i == 5 || i == 6) {
            objArr[1] = "toDescriptorVisibility";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities";
        }
        if (i == 2 || i == 3) {
            objArr[2] = "areInSamePackage";
        } else if (i == 4) {
            objArr[2] = "toDescriptorVisibility";
        } else if (i != 5 && i != 6) {
            objArr[2] = "isVisibleForProtectedAndPackage";
        }
        String str2 = String.format(str, objArr);
        if (i != 5 && i != 6) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public static boolean b(dw5 dw5Var, k51 k51Var, f51 f51Var) {
        k51 k51VarS;
        if (f51Var == null) {
            a(1);
            throw null;
        }
        if (k51Var instanceof fb0) {
            k51VarS = ye1.s((fb0) k51Var);
        } else {
            int i = ye1.a;
            k51VarS = k51Var;
        }
        if (c(k51VarS, f51Var)) {
            return true;
        }
        return cf1.c.a(dw5Var, k51Var, f51Var);
    }

    public static boolean c(k51 k51Var, f51 f51Var) {
        if (k51Var == null) {
            a(2);
            throw null;
        }
        if (f51Var == null) {
            a(3);
            throw null;
        }
        oz4 oz4Var = (oz4) ye1.i(k51Var, oz4.class, false);
        oz4 oz4Var2 = (oz4) ye1.i(f51Var, oz4.class, false);
        return (oz4Var2 == null || oz4Var == null || !((pz4) oz4Var).C.equals(((pz4) oz4Var2).C)) ? false : true;
    }
}
