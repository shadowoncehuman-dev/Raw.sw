package defpackage;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class u4 extends r4 {
    public final vo4 c;
    public final /* synthetic */ v4 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u4(v4 v4Var, iw3 iw3Var, vo4 vo4Var) {
        super(iw3Var);
        if (iw3Var == null) {
            l(0);
            throw null;
        }
        this.d = v4Var;
        this.c = vo4Var;
    }

    public static /* synthetic */ void l(int i) {
        String str = (i == 1 || i == 2 || i == 3 || i == 4 || i == 5 || i == 8) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 1 || i == 2 || i == 3 || i == 4 || i == 5 || i == 8) ? 2 : 3];
        switch (i) {
            case 1:
            case 2:
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
            case 4:
            case 5:
            case 8:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor$TypeParameterTypeConstructor";
                break;
            case 6:
                objArr[0] = "type";
                break;
            case 7:
                objArr[0] = "supertypes";
                break;
            case 9:
                objArr[0] = "classifier";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        if (i == 1) {
            objArr[1] = "computeSupertypes";
        } else if (i == 2) {
            objArr[1] = "getParameters";
        } else if (i == 3) {
            objArr[1] = "getDeclarationDescriptor";
        } else if (i == 4) {
            objArr[1] = "getBuiltIns";
        } else if (i == 5) {
            objArr[1] = "getSupertypeLoopChecker";
        } else if (i != 8) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor$TypeParameterTypeConstructor";
        } else {
            objArr[1] = "processSupertypesWithoutCycles";
        }
        switch (i) {
            case 1:
            case 2:
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
            case 4:
            case 5:
            case 8:
                break;
            case 6:
                objArr[2] = "reportSupertypeLoopError";
                break;
            case 7:
                objArr[2] = "processSupertypesWithoutCycles";
                break;
            case 9:
                objArr[2] = "isSameClassifier";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i != 1 && i != 2 && i != 3 && i != 4 && i != 5 && i != 8) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public final li0 a() {
        return this.d;
    }

    public final boolean c() {
        return true;
    }

    public final Collection e() {
        List listK1 = this.d.k1();
        if (listK1 != null) {
            return listK1;
        }
        l(1);
        throw null;
    }

    public final vn3 f() {
        return au1.c(zt1.D, new String[0]);
    }

    public final gn3 g() {
        gn3 gn3VarE = af1.e(this.d);
        if (gn3VarE != null) {
            return gn3VarE;
        }
        l(4);
        throw null;
    }

    public final List getParameters() {
        List list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        l(2);
        throw null;
    }

    public final vo4 h() {
        vo4 vo4Var = this.c;
        if (vo4Var != null) {
            return vo4Var;
        }
        l(5);
        throw null;
    }

    public final boolean j(li0 li0Var) {
        if (!(li0Var instanceof ai7)) {
            return false;
        }
        return o71.B.l(this.d, (ai7) li0Var, true, d1.G);
    }

    public final List k(List list) {
        List listJ1 = this.d.j1(list);
        if (listJ1 != null) {
            return listJ1;
        }
        l(8);
        throw null;
    }

    public final String toString() {
        return this.d.getName().x;
    }
}
