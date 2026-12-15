package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class ld5 extends i51 implements tk2 {
    public boolean C;
    public final boolean D;
    public final ze4 E;
    public final rd5 F;
    public final boolean G;
    public final int H;
    public bf1 I;
    public tk2 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ld5(ze4 ze4Var, bf1 bf1Var, rd5 rd5Var, cd cdVar, vi4 vi4Var, boolean z, boolean z2, boolean z3, int i, dt6 dt6Var) {
        super(rd5Var.h(), cdVar, vi4Var, dt6Var);
        if (ze4Var == null) {
            u0(0);
            throw null;
        }
        if (bf1Var == null) {
            u0(1);
            throw null;
        }
        if (cdVar == null) {
            u0(3);
            throw null;
        }
        if (dt6Var == null) {
            u0(5);
            throw null;
        }
        this.J = null;
        this.E = ze4Var;
        this.I = bf1Var;
        this.F = rd5Var;
        this.C = z;
        this.D = z2;
        this.G = z3;
        this.H = i;
    }

    public static /* synthetic */ void u0(int i) {
        String str;
        int i2;
        switch (i) {
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 7:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i) {
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                i2 = 2;
                break;
            case 7:
            default:
                i2 = 3;
                break;
        }
        Object[] objArr = new Object[i2];
        switch (i) {
            case 1:
                objArr[0] = "visibility";
                break;
            case 2:
                objArr[0] = "correspondingProperty";
                break;
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                objArr[0] = "annotations";
                break;
            case 4:
                objArr[0] = "name";
                break;
            case 5:
                objArr[0] = "source";
                break;
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyAccessorDescriptorImpl";
                break;
            case 7:
                objArr[0] = "substitutor";
                break;
            case 16:
                objArr[0] = "overriddenDescriptors";
                break;
            default:
                objArr[0] = "modality";
                break;
        }
        switch (i) {
            case 6:
                objArr[1] = "getKind";
                break;
            case 7:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyAccessorDescriptorImpl";
                break;
            case 8:
                objArr[1] = "substitute";
                break;
            case 9:
                objArr[1] = "getTypeParameters";
                break;
            case 10:
                objArr[1] = "getModality";
                break;
            case 11:
                objArr[1] = "getVisibility";
                break;
            case 12:
                objArr[1] = "getCorrespondingVariable";
                break;
            case 13:
                objArr[1] = "getCorrespondingProperty";
                break;
            case 14:
                objArr[1] = "getContextReceiverParameters";
                break;
            case 15:
                objArr[1] = "getOverriddenDescriptors";
                break;
        }
        switch (i) {
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                break;
            case 7:
                objArr[2] = "substitute";
                break;
            case 16:
                objArr[2] = "setOverriddenDescriptors";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i) {
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                throw new IllegalStateException(str2);
            case 7:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    public final boolean A() {
        return false;
    }

    public final boolean E() {
        return false;
    }

    public final tk2 P() {
        return this.J;
    }

    public final so3 Q() {
        return j1().Q();
    }

    public final so3 U() {
        return j1().U();
    }

    public final fb0 X(if4 if4Var, ze4 ze4Var, bf1 bf1Var) {
        throw new UnsupportedOperationException("Accessors must be copied by the corresponding property");
    }

    public final List a0() {
        List listA0 = j1().a0();
        if (listA0 != null) {
            return listA0;
        }
        u0(14);
        throw null;
    }

    /* JADX INFO: renamed from: d, reason: collision with other method in class */
    public final tk2 m20d(ji7 ji7Var) {
        if (ji7Var != null) {
            return this;
        }
        u0(7);
        throw null;
    }

    public final boolean f0() {
        return false;
    }

    public final void g0(Collection collection) {
        if (collection != null) {
            return;
        }
        u0(16);
        throw null;
    }

    public final List getTypeParameters() {
        List list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        u0(9);
        throw null;
    }

    public final bf1 getVisibility() {
        bf1 bf1Var = this.I;
        if (bf1Var != null) {
            return bf1Var;
        }
        u0(11);
        throw null;
    }

    public final boolean isExternal() {
        return this.D;
    }

    public final boolean isInfix() {
        return false;
    }

    public final boolean isInline() {
        return this.G;
    }

    public final boolean isOperator() {
        return false;
    }

    public final boolean isSuspend() {
        return false;
    }

    public final boolean j0() {
        return false;
    }

    public final rd5 j1() {
        rd5 rd5Var = this.F;
        if (rd5Var != null) {
            return rd5Var;
        }
        u0(13);
        throw null;
    }

    public final int k() {
        int i = this.H;
        if (i != 0) {
            return i;
        }
        u0(6);
        throw null;
    }

    public final ArrayList k1(boolean z) {
        ArrayList arrayList = new ArrayList(0);
        for (rd5 rd5Var : j1().i()) {
            g51 g51VarB = z ? rd5Var.b() : rd5Var.c();
            if (g51VarB != null) {
                arrayList.add(g51VarB);
            }
        }
        return arrayList;
    }

    public final boolean m0() {
        return false;
    }

    public final Object n(qf1 qf1Var) {
        return null;
    }

    public final ze4 p() {
        ze4 ze4Var = this.E;
        if (ze4Var != null) {
            return ze4Var;
        }
        u0(10);
        throw null;
    }

    public final boolean w() {
        return false;
    }

    public final /* bridge */ /* synthetic */ h51 d(ji7 ji7Var) {
        m20d(ji7Var);
        return this;
    }
}
