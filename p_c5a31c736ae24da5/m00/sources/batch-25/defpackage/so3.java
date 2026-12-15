package defpackage;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class so3 extends g51 implements f05 {
    public final /* synthetic */ int A = 1;
    public final f51 B;
    public final dw5 C;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public so3(f51 f51Var, ko8 ko8Var, cd cdVar, vi4 vi4Var) {
        super(cdVar, vi4Var);
        if (f51Var == null) {
            v0(3);
            throw null;
        }
        if (cdVar == null) {
            v0(5);
            throw null;
        }
        if (vi4Var == null) {
            v0(6);
            throw null;
        }
        this.B = f51Var;
        this.C = ko8Var;
    }

    public static /* synthetic */ void i1(int i) {
        String str;
        int i2;
        switch (i) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                i2 = 2;
                break;
            default:
                i2 = 3;
                break;
        }
        Object[] objArr = new Object[i2];
        switch (i) {
            case 2:
                objArr[0] = "name";
                break;
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                objArr[0] = "substitutor";
                break;
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractReceiverParameterDescriptor";
                break;
            default:
                objArr[0] = "annotations";
                break;
        }
        switch (i) {
            case 4:
                objArr[1] = "getContextReceiverParameters";
                break;
            case 5:
                objArr[1] = "getTypeParameters";
                break;
            case 6:
                objArr[1] = "getType";
                break;
            case 7:
                objArr[1] = "getValueParameters";
                break;
            case 8:
                objArr[1] = "getOverriddenDescriptors";
                break;
            case 9:
                objArr[1] = "getVisibility";
                break;
            case 10:
                objArr[1] = "getOriginal";
                break;
            case 11:
                objArr[1] = "getSource";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractReceiverParameterDescriptor";
                break;
        }
        switch (i) {
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                objArr[2] = "substitute";
                break;
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                throw new IllegalStateException(str2);
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    public static /* synthetic */ void u0(int i) {
        String str = (i == 1 || i == 2) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 1 || i == 2) ? 2 : 3];
        if (i == 1 || i == 2) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/LazyClassReceiverParameterDescriptor";
        } else if (i != 3) {
            objArr[0] = "descriptor";
        } else {
            objArr[0] = "newOwner";
        }
        if (i == 1) {
            objArr[1] = "getValue";
        } else if (i != 2) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/LazyClassReceiverParameterDescriptor";
        } else {
            objArr[1] = "getContainingDeclaration";
        }
        if (i != 1 && i != 2) {
            if (i != 3) {
                objArr[2] = "<init>";
            } else {
                objArr[2] = "copy";
            }
        }
        String str2 = String.format(str, objArr);
        if (i != 1 && i != 2) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public static /* synthetic */ void v0(int i) {
        String str = (i == 7 || i == 8) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 7 || i == 8) ? 2 : 3];
        switch (i) {
            case 1:
            case 4:
                objArr[0] = "value";
                break;
            case 2:
            case 5:
                objArr[0] = "annotations";
                break;
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 6:
                objArr[0] = "name";
                break;
            case 7:
            case 8:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ReceiverParameterDescriptorImpl";
                break;
            case 9:
                objArr[0] = "newOwner";
                break;
            case 10:
                objArr[0] = "outType";
                break;
        }
        if (i == 7) {
            objArr[1] = "getValue";
        } else if (i != 8) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ReceiverParameterDescriptorImpl";
        } else {
            objArr[1] = "getContainingDeclaration";
        }
        switch (i) {
            case 7:
            case 8:
                break;
            case 9:
                objArr[2] = "copy";
                break;
            case 10:
                objArr[2] = "setOutType";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i != 7 && i != 8) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public final Object H(j51 j51Var, Object obj) {
        return j51Var.h(this, obj);
    }

    public final List K() {
        List list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        i1(7);
        throw null;
    }

    public final so3 Q() {
        return null;
    }

    public final so3 U() {
        return null;
    }

    public final dt6 e() {
        return dt6.l;
    }

    public final vn3 getReturnType() {
        return getType();
    }

    public final vn3 getType() {
        vn3 type = j1().getType();
        if (type != null) {
            return type;
        }
        i1(6);
        throw null;
    }

    public final List getTypeParameters() {
        List list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        i1(5);
        throw null;
    }

    public final bf1 getVisibility() {
        bf1 bf1Var = cf1.f;
        if (bf1Var != null) {
            return bf1Var;
        }
        i1(9);
        throw null;
    }

    public final f51 h() {
        int i = this.A;
        f51 f51Var = this.B;
        switch (i) {
            case 0:
                if4 if4Var = (if4) f51Var;
                if (if4Var != null) {
                    return if4Var;
                }
                u0(2);
                throw null;
            default:
                if (f51Var != null) {
                    return f51Var;
                }
                v0(8);
                throw null;
        }
    }

    public final Collection i() {
        Set set = Collections.EMPTY_SET;
        if (set != null) {
            return set;
        }
        i1(8);
        throw null;
    }

    public final dw5 j1() {
        int i = this.A;
        dw5 dw5Var = this.C;
        switch (i) {
            case 0:
                v33 v33Var = (v33) dw5Var;
                if (v33Var != null) {
                    return v33Var;
                }
                u0(1);
                throw null;
            default:
                ko8 ko8Var = (ko8) dw5Var;
                if (ko8Var != null) {
                    return ko8Var;
                }
                v0(7);
                throw null;
        }
    }

    /* JADX INFO: renamed from: k1, reason: from bridge method before code generation */
    public final so3 d(ji7 ji7Var) {
        if (ji7Var == null) {
            i1(3);
            throw null;
        }
        if (!ji7Var.a.e()) {
            vn3 vn3VarH = h() instanceof if4 ? ji7Var.h(getType(), fs7.B) : ji7Var.h(getType(), fs7.z);
            if (vn3VarH == null) {
                return null;
            }
            if (vn3VarH != getType()) {
                return new so3(h(), new te7(vn3VarH), getAnnotations());
            }
        }
        return this;
    }

    public String toString() {
        switch (this.A) {
            case 0:
                return "class " + ((if4) this.B).getName() + "::this";
            default:
                return super.toString();
        }
    }

    public final boolean w() {
        return false;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public final f51 m23a() {
        return this;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public so3(f51 f51Var, ko8 ko8Var, cd cdVar) {
        this(f51Var, ko8Var, cdVar, cu6.d);
        if (f51Var == null) {
            v0(0);
            throw null;
        }
        if (cdVar != null) {
        } else {
            v0(2);
            throw null;
        }
    }

    public so3(if4 if4Var) {
        super(pr2.y, cu6.d);
        this.B = if4Var;
        this.C = new v33(if4Var);
    }

    public final db0 a() {
        return this;
    }
}
