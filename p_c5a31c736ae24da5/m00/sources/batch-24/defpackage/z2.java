package defpackage;

import io.github.expo.kolibri.binary.BinaryTag;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class z2 extends v4 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z2(iw3 iw3Var, f51 f51Var, cd cdVar, vi4 vi4Var, fs7 fs7Var, boolean z, int i, vo4 vo4Var) {
        super(iw3Var, f51Var, cdVar, vi4Var, fs7Var, z, i, vo4Var);
        if (iw3Var == null) {
            u0(0);
            throw null;
        }
        if (f51Var == null) {
            u0(1);
            throw null;
        }
        if (vo4Var != null) {
        } else {
            u0(6);
            throw null;
        }
    }

    public static /* synthetic */ void u0(int i) {
        Object[] objArr = new Object[3];
        switch (i) {
            case 1:
                objArr[0] = "containingDeclaration";
                break;
            case BinaryTag.INT /* 2 */:
                objArr[0] = "annotations";
                break;
            case BinaryTag.LONG /* 3 */:
                objArr[0] = "name";
                break;
            case BinaryTag.FLOAT /* 4 */:
                objArr[0] = "variance";
                break;
            case BinaryTag.DOUBLE /* 5 */:
                objArr[0] = "source";
                break;
            case BinaryTag.LIST /* 6 */:
                objArr[0] = "supertypeLoopChecker";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractLazyTypeParameterDescriptor";
        objArr[2] = "<init>";
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    @Override // defpackage.g51
    public final String toString() {
        String str = "";
        String str2 = this.D ? "reified " : "";
        if (C() != fs7.z) {
            str = C() + " ";
        }
        return str2 + str + getName();
    }
}
