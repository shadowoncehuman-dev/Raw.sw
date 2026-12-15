package defpackage;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ud5 extends ld5 {
    public vn3 K;
    public final ud5 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ud5(rd5 rd5Var, cd cdVar, ze4 ze4Var, bf1 bf1Var, boolean z, boolean z2, boolean z3, int i, ud5 ud5Var, dt6 dt6Var) {
        super(ze4Var, bf1Var, rd5Var, cdVar, vi4.g("<get-" + rd5Var.getName() + ">"), z, z2, z3, i, dt6Var);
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
        if (i == 0) {
            u0(4);
            throw null;
        }
        if (dt6Var == null) {
            u0(5);
            throw null;
        }
        this.L = ud5Var != null ? ud5Var : this;
    }

    public static /* synthetic */ void u0(int i) {
        String str = (i == 6 || i == 7 || i == 8) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 6 || i == 7 || i == 8) ? 2 : 3];
        switch (i) {
            case 1:
                objArr[0] = "annotations";
                break;
            case 2:
                objArr[0] = "modality";
                break;
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                objArr[0] = "visibility";
                break;
            case 4:
                objArr[0] = "kind";
                break;
            case 5:
                objArr[0] = "source";
                break;
            case 6:
            case 7:
            case 8:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyGetterDescriptorImpl";
                break;
            default:
                objArr[0] = "correspondingProperty";
                break;
        }
        if (i == 6) {
            objArr[1] = "getOverriddenDescriptors";
        } else if (i == 7) {
            objArr[1] = "getValueParameters";
        } else if (i != 8) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyGetterDescriptorImpl";
        } else {
            objArr[1] = "getOriginal";
        }
        if (i != 6 && i != 7 && i != 8) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i != 6 && i != 7 && i != 8) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public final Object H(j51 j51Var, Object obj) {
        return j51Var.c(this, obj);
    }

    public final List K() {
        List list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        u0(7);
        throw null;
    }

    public final vn3 getReturnType() {
        return this.K;
    }

    public final Collection i() {
        return k1(true);
    }

    /* JADX INFO: renamed from: l1, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final ud5 i1() {
        ud5 ud5Var = this.L;
        if (ud5Var != null) {
            return ud5Var;
        }
        u0(8);
        throw null;
    }

    public final void m1(vn3 vn3Var) {
        if (vn3Var == null) {
            vn3Var = j1().getType();
        }
        this.K = vn3Var;
    }
}
