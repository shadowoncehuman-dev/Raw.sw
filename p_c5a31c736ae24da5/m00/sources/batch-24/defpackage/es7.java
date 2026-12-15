package defpackage;

import io.github.expo.kolibri.binary.BinaryTag;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class es7 extends i51 implements ds7 {
    public vn3 C;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public es7(f51 f51Var, cd cdVar, vi4 vi4Var, vn3 vn3Var, dt6 dt6Var) {
        super(f51Var, cdVar, vi4Var, dt6Var);
        if (f51Var == null) {
            u0(0);
            throw null;
        }
        if (cdVar == null) {
            u0(1);
            throw null;
        }
        if (vi4Var == null) {
            u0(2);
            throw null;
        }
        if (dt6Var == null) {
            u0(3);
            throw null;
        }
        this.C = vn3Var;
    }

    public static /* synthetic */ void u0(int i) {
        String str;
        int i2;
        switch (i) {
            case BinaryTag.FLOAT /* 4 */:
            case BinaryTag.DOUBLE /* 5 */:
            case BinaryTag.LIST /* 6 */:
            case BinaryTag.MAP /* 7 */:
            case 8:
            case BinaryTag.BYTE_ARRAY /* 9 */:
            case BinaryTag.EXTERNAL_SCHEMA /* 10 */:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i) {
            case BinaryTag.FLOAT /* 4 */:
            case BinaryTag.DOUBLE /* 5 */:
            case BinaryTag.LIST /* 6 */:
            case BinaryTag.MAP /* 7 */:
            case 8:
            case BinaryTag.BYTE_ARRAY /* 9 */:
            case BinaryTag.EXTERNAL_SCHEMA /* 10 */:
                i2 = 2;
                break;
            default:
                i2 = 3;
                break;
        }
        Object[] objArr = new Object[i2];
        switch (i) {
            case 1:
                objArr[0] = "annotations";
                break;
            case BinaryTag.INT /* 2 */:
                objArr[0] = "name";
                break;
            case BinaryTag.LONG /* 3 */:
                objArr[0] = "source";
                break;
            case BinaryTag.FLOAT /* 4 */:
            case BinaryTag.DOUBLE /* 5 */:
            case BinaryTag.LIST /* 6 */:
            case BinaryTag.MAP /* 7 */:
            case 8:
            case BinaryTag.BYTE_ARRAY /* 9 */:
            case BinaryTag.EXTERNAL_SCHEMA /* 10 */:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/VariableDescriptorImpl";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i) {
            case BinaryTag.FLOAT /* 4 */:
                objArr[1] = "getType";
                break;
            case BinaryTag.DOUBLE /* 5 */:
                objArr[1] = "getOriginal";
                break;
            case BinaryTag.LIST /* 6 */:
                objArr[1] = "getValueParameters";
                break;
            case BinaryTag.MAP /* 7 */:
                objArr[1] = "getOverriddenDescriptors";
                break;
            case 8:
                objArr[1] = "getTypeParameters";
                break;
            case BinaryTag.BYTE_ARRAY /* 9 */:
                objArr[1] = "getContextReceiverParameters";
                break;
            case BinaryTag.EXTERNAL_SCHEMA /* 10 */:
                objArr[1] = "getReturnType";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/VariableDescriptorImpl";
                break;
        }
        switch (i) {
            case BinaryTag.FLOAT /* 4 */:
            case BinaryTag.DOUBLE /* 5 */:
            case BinaryTag.LIST /* 6 */:
            case BinaryTag.MAP /* 7 */:
            case 8:
            case BinaryTag.BYTE_ARRAY /* 9 */:
            case BinaryTag.EXTERNAL_SCHEMA /* 10 */:
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i) {
            case BinaryTag.FLOAT /* 4 */:
            case BinaryTag.DOUBLE /* 5 */:
            case BinaryTag.LIST /* 6 */:
            case BinaryTag.MAP /* 7 */:
            case 8:
            case BinaryTag.BYTE_ARRAY /* 9 */:
            case BinaryTag.EXTERNAL_SCHEMA /* 10 */:
                throw new IllegalStateException(str2);
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @Override // defpackage.db0
    public final List K() {
        List list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        u0(6);
        throw null;
    }

    @Override // defpackage.db0
    public so3 Q() {
        return null;
    }

    @Override // defpackage.db0
    public so3 U() {
        return null;
    }

    @Override // defpackage.db0
    public vn3 getReturnType() {
        vn3 type = getType();
        if (type != null) {
            return type;
        }
        u0(10);
        throw null;
    }

    @Override // defpackage.dw5, defpackage.rr7
    public final vn3 getType() {
        vn3 vn3Var = this.C;
        if (vn3Var != null) {
            return vn3Var;
        }
        u0(4);
        throw null;
    }

    @Override // defpackage.db0
    public List getTypeParameters() {
        List list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        u0(8);
        throw null;
    }

    @Override // defpackage.db0
    public boolean w() {
        return false;
    }
}
