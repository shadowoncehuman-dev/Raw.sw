package defpackage;

import io.github.expo.kolibri.binary.BinaryTag;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class i51 extends g51 implements h51 {
    public final f51 A;
    public final dt6 B;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i51(f51 f51Var, cd cdVar, vi4 vi4Var, dt6 dt6Var) {
        super(cdVar, vi4Var);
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
        this.A = f51Var;
        this.B = dt6Var;
    }

    public static /* synthetic */ void u0(int i) {
        String str = (i == 4 || i == 5 || i == 6) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 4 || i == 5 || i == 6) ? 2 : 3];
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
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorNonRootImpl";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        if (i == 4) {
            objArr[1] = "getOriginal";
        } else if (i == 5) {
            objArr[1] = "getContainingDeclaration";
        } else if (i != 6) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorNonRootImpl";
        } else {
            objArr[1] = "getSource";
        }
        if (i != 4 && i != 5 && i != 6) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i != 4 && i != 5 && i != 6) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public dt6 e() {
        dt6 dt6Var = this.B;
        if (dt6Var != null) {
            return dt6Var;
        }
        u0(6);
        throw null;
    }

    public f51 h() {
        f51 f51Var = this.A;
        if (f51Var != null) {
            return f51Var;
        }
        u0(5);
        throw null;
    }

    @Override // defpackage.g51, defpackage.f51
    /* JADX INFO: renamed from: i1, reason: from bridge method before code generation */
    public h51 a() {
        return this;
    }
}
