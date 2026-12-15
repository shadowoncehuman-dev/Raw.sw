package defpackage;

import io.sentry.a2;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class yd5 extends ld5 {
    public bs7 K;
    public final yd5 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yd5(rd5 rd5Var, cd cdVar, ze4 ze4Var, bf1 bf1Var, boolean z, boolean z2, boolean z3, int i, yd5 yd5Var, dt6 dt6Var) {
        super(ze4Var, bf1Var, rd5Var, cdVar, vi4.g("<set-" + rd5Var.getName() + ">"), z, z2, z3, i, dt6Var);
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
        this.L = yd5Var != null ? yd5Var : this;
    }

    public static bs7 l1(yd5 yd5Var, vn3 vn3Var, cd cdVar) {
        if (vn3Var == null) {
            u0(8);
            throw null;
        }
        if (cdVar != null) {
            return new bs7(yd5Var, null, 0, cdVar, cu6.g, vn3Var, false, false, false, null, dt6.l);
        }
        u0(9);
        throw null;
    }

    public static /* synthetic */ void u0(int i) {
        String str;
        int i2;
        switch (i) {
            case 10:
            case 11:
            case 12:
            case 13:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i) {
            case 10:
            case 11:
            case 12:
            case 13:
                i2 = 2;
                break;
            default:
                i2 = 3;
                break;
        }
        Object[] objArr = new Object[i2];
        switch (i) {
            case 1:
            case 9:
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
                objArr[0] = "parameter";
                break;
            case 7:
                objArr[0] = "setterDescriptor";
                break;
            case 8:
                objArr[0] = "type";
                break;
            case 10:
            case 11:
            case 12:
            case 13:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertySetterDescriptorImpl";
                break;
            default:
                objArr[0] = "correspondingProperty";
                break;
        }
        switch (i) {
            case 10:
                objArr[1] = "getOverriddenDescriptors";
                break;
            case 11:
                objArr[1] = "getValueParameters";
                break;
            case 12:
                objArr[1] = "getReturnType";
                break;
            case 13:
                objArr[1] = "getOriginal";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertySetterDescriptorImpl";
                break;
        }
        switch (i) {
            case 6:
                objArr[2] = "initialize";
                break;
            case 7:
            case 8:
            case 9:
                objArr[2] = "createSetterParameter";
                break;
            case 10:
            case 11:
            case 12:
            case 13:
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i) {
            case 10:
            case 11:
            case 12:
            case 13:
                throw new IllegalStateException(str2);
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    public final Object H(j51 j51Var, Object obj) {
        return j51Var.o(this, obj);
    }

    public final List K() {
        bs7 bs7Var = this.K;
        if (bs7Var == null) {
            a2.f();
            return null;
        }
        List listSingletonList = Collections.singletonList(bs7Var);
        if (listSingletonList != null) {
            return listSingletonList;
        }
        u0(11);
        throw null;
    }

    public final vn3 getReturnType() {
        return af1.e(this).x();
    }

    public final Collection i() {
        return k1(false);
    }

    /* JADX INFO: renamed from: m1, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final yd5 i1() {
        yd5 yd5Var = this.L;
        if (yd5Var != null) {
            return yd5Var;
        }
        u0(13);
        throw null;
    }
}
