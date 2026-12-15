package defpackage;

import java.util.LinkedHashMap;
import java.util.List;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class uk2 implements sk2 {
    public bf1 A;
    public tk2 B;
    public int C;
    public List D;
    public final List E;
    public so3 F;
    public so3 G;
    public vn3 H;
    public vi4 I;
    public boolean J;
    public boolean K;
    public boolean L;
    public boolean M;
    public boolean N;
    public dr1 O;
    public cd P;
    public boolean Q;
    public final LinkedHashMap R;
    public Boolean S;
    public boolean T;
    public final /* synthetic */ vk2 U;
    public hi7 x;
    public f51 y;
    public ze4 z;

    public uk2(vk2 vk2Var, hi7 hi7Var, f51 f51Var, ze4 ze4Var, bf1 bf1Var, int i, List list, List list2, so3 so3Var, vn3 vn3Var) {
        if (hi7Var == null) {
            b(0);
            throw null;
        }
        if (f51Var == null) {
            b(1);
            throw null;
        }
        if (ze4Var == null) {
            b(2);
            throw null;
        }
        if (bf1Var == null) {
            b(3);
            throw null;
        }
        if (i == 0) {
            b(4);
            throw null;
        }
        if (list == null) {
            b(5);
            throw null;
        }
        if (list2 == null) {
            b(6);
            throw null;
        }
        if (vn3Var == null) {
            b(7);
            throw null;
        }
        this.U = vk2Var;
        this.B = null;
        this.G = vk2Var.H;
        this.J = true;
        this.K = false;
        this.L = false;
        this.M = false;
        this.N = vk2Var.Q;
        this.O = null;
        this.P = null;
        this.Q = vk2Var.R;
        this.R = new LinkedHashMap();
        this.S = null;
        this.T = false;
        this.x = hi7Var;
        this.y = f51Var;
        this.z = ze4Var;
        this.A = bf1Var;
        this.C = i;
        this.D = list;
        this.E = list2;
        this.F = so3Var;
        this.H = vn3Var;
        this.I = null;
    }

    public static /* synthetic */ void b(int i) {
        String str;
        int i2;
        switch (i) {
            case 9:
            case 11:
            case 13:
            case 15:
            case 16:
            case 18:
            case 20:
            case 22:
            case 24:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 36:
            case 38:
            case 40:
            case 41:
            case 42:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 10:
            case 12:
            case 14:
            case 17:
            case 19:
            case 21:
            case 23:
            case 25:
            case 35:
            case 37:
            case 39:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i) {
            case 9:
            case 11:
            case 13:
            case 15:
            case 16:
            case 18:
            case 20:
            case 22:
            case 24:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 36:
            case 38:
            case 40:
            case 41:
            case 42:
                i2 = 2;
                break;
            case 10:
            case 12:
            case 14:
            case 17:
            case 19:
            case 21:
            case 23:
            case 25:
            case 35:
            case 37:
            case 39:
            default:
                i2 = 3;
                break;
        }
        Object[] objArr = new Object[i2];
        switch (i) {
            case 1:
                objArr[0] = "newOwner";
                break;
            case 2:
                objArr[0] = "newModality";
                break;
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                objArr[0] = "newVisibility";
                break;
            case 4:
            case 14:
                objArr[0] = "kind";
                break;
            case 5:
                objArr[0] = "newValueParameterDescriptors";
                break;
            case 6:
                objArr[0] = "newContextReceiverParameters";
                break;
            case 7:
                objArr[0] = "newReturnType";
                break;
            case 8:
                objArr[0] = "owner";
                break;
            case 9:
            case 11:
            case 13:
            case 15:
            case 16:
            case 18:
            case 20:
            case 22:
            case 24:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 36:
            case 38:
            case 40:
            case 41:
            case 42:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl$CopyConfiguration";
                break;
            case 10:
                objArr[0] = "modality";
                break;
            case 12:
                objArr[0] = "visibility";
                break;
            case 17:
                objArr[0] = "name";
                break;
            case 19:
            case 21:
                objArr[0] = "parameters";
                break;
            case 23:
                objArr[0] = "type";
                break;
            case 25:
                objArr[0] = "contextReceiverParameters";
                break;
            case 35:
                objArr[0] = "additionalAnnotations";
                break;
            case 37:
            default:
                objArr[0] = "substitution";
                break;
            case 39:
                objArr[0] = "userDataKey";
                break;
        }
        switch (i) {
            case 9:
                objArr[1] = "setOwner";
                break;
            case 10:
            case 12:
            case 14:
            case 17:
            case 19:
            case 21:
            case 23:
            case 25:
            case 35:
            case 37:
            case 39:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl$CopyConfiguration";
                break;
            case 11:
                objArr[1] = "setModality";
                break;
            case 13:
                objArr[1] = "setVisibility";
                break;
            case 15:
                objArr[1] = "setKind";
                break;
            case 16:
                objArr[1] = "setCopyOverrides";
                break;
            case 18:
                objArr[1] = "setName";
                break;
            case 20:
                objArr[1] = "setValueParameters";
                break;
            case 22:
                objArr[1] = "setTypeParameters";
                break;
            case 24:
                objArr[1] = "setReturnType";
                break;
            case 26:
                objArr[1] = "setContextReceiverParameters";
                break;
            case 27:
                objArr[1] = "setExtensionReceiverParameter";
                break;
            case 28:
                objArr[1] = "setDispatchReceiverParameter";
                break;
            case 29:
                objArr[1] = "setOriginal";
                break;
            case 30:
                objArr[1] = "setSignatureChange";
                break;
            case 31:
                objArr[1] = "setPreserveSourceElement";
                break;
            case 32:
                objArr[1] = "setDropOriginalInContainingParts";
                break;
            case 33:
                objArr[1] = "setHiddenToOvercomeSignatureClash";
                break;
            case 34:
                objArr[1] = "setHiddenForResolutionEverywhereBesideSupercalls";
                break;
            case 36:
                objArr[1] = "setAdditionalAnnotations";
                break;
            case 38:
                objArr[1] = "setSubstitution";
                break;
            case 40:
                objArr[1] = "putUserData";
                break;
            case 41:
                objArr[1] = "getSubstitution";
                break;
            case 42:
                objArr[1] = "setJustForTypeSubstitution";
                break;
        }
        switch (i) {
            case 8:
                objArr[2] = "setOwner";
                break;
            case 9:
            case 11:
            case 13:
            case 15:
            case 16:
            case 18:
            case 20:
            case 22:
            case 24:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 36:
            case 38:
            case 40:
            case 41:
            case 42:
                break;
            case 10:
                objArr[2] = "setModality";
                break;
            case 12:
                objArr[2] = "setVisibility";
                break;
            case 14:
                objArr[2] = "setKind";
                break;
            case 17:
                objArr[2] = "setName";
                break;
            case 19:
                objArr[2] = "setValueParameters";
                break;
            case 21:
                objArr[2] = "setTypeParameters";
                break;
            case 23:
                objArr[2] = "setReturnType";
                break;
            case 25:
                objArr[2] = "setContextReceiverParameters";
                break;
            case 35:
                objArr[2] = "setAdditionalAnnotations";
                break;
            case 37:
                objArr[2] = "setSubstitution";
                break;
            case 39:
                objArr[2] = "putUserData";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i) {
            case 9:
            case 11:
            case 13:
            case 15:
            case 16:
            case 18:
            case 20:
            case 22:
            case 24:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 36:
            case 38:
            case 40:
            case 41:
            case 42:
                throw new IllegalStateException(str2);
            case 10:
            case 12:
            case 14:
            case 17:
            case 19:
            case 21:
            case 23:
            case 25:
            case 35:
            case 37:
            case 39:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    public final sk2 C(ze4 ze4Var) {
        if (ze4Var != null) {
            this.z = ze4Var;
            return this;
        }
        b(10);
        throw null;
    }

    public final sk2 D() {
        this.O = dr1.x;
        return this;
    }

    public final sk2 F(vn3 vn3Var) {
        if (vn3Var != null) {
            this.H = vn3Var;
            return this;
        }
        b(23);
        throw null;
    }

    public final sk2 J() {
        this.N = true;
        return this;
    }

    public final sk2 K(f51 f51Var) {
        if (f51Var != null) {
            this.y = f51Var;
            return this;
        }
        b(8);
        throw null;
    }

    public final sk2 N(vi4 vi4Var) {
        if (vi4Var != null) {
            this.I = vi4Var;
            return this;
        }
        b(17);
        throw null;
    }

    public final sk2 P() {
        this.K = true;
        return this;
    }

    public final sk2 a(List list) {
        this.D = list;
        return this;
    }

    public final tk2 build() {
        return this.U.m1(this);
    }

    public final sk2 f(int i) {
        if (i != 0) {
            this.C = i;
            return this;
        }
        b(14);
        throw null;
    }

    public final sk2 i(so3 so3Var) {
        this.G = so3Var;
        return this;
    }

    public final sk2 m() {
        this.L = true;
        return this;
    }

    public final sk2 p() {
        this.R.put(qa3.e0, Boolean.TRUE);
        return this;
    }

    public final sk2 q() {
        this.Q = true;
        return this;
    }

    public final sk2 r(cd cdVar) {
        if (cdVar != null) {
            this.P = cdVar;
            return this;
        }
        b(35);
        throw null;
    }

    public final sk2 u(bf1 bf1Var) {
        if (bf1Var != null) {
            this.A = bf1Var;
            return this;
        }
        b(12);
        throw null;
    }

    public final sk2 v() {
        this.J = false;
        return this;
    }
}
