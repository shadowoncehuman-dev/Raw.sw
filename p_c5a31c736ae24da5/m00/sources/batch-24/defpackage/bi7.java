package defpackage;

import io.github.expo.kolibri.binary.BinaryTag;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class bi7 extends v4 {
    public final ArrayList I;
    public boolean J;

    /* JADX WARN: Illegal instructions before constructor call */
    public bi7(f51 f51Var, cd cdVar, boolean z, fs7 fs7Var, vi4 vi4Var, int i, iw3 iw3Var) {
        vo4 vo4Var = vo4.J;
        if (f51Var == null) {
            u0(19);
            throw null;
        }
        if (cdVar == null) {
            u0(20);
            throw null;
        }
        if (fs7Var == null) {
            u0(21);
            throw null;
        }
        if (vi4Var == null) {
            u0(22);
            throw null;
        }
        if (iw3Var == null) {
            u0(25);
            throw null;
        }
        super(iw3Var, f51Var, cdVar, vi4Var, fs7Var, z, i, vo4Var);
        this.I = new ArrayList(1);
        this.J = false;
    }

    public static bi7 l1(f51 f51Var, cd cdVar, boolean z, fs7 fs7Var, vi4 vi4Var, int i, iw3 iw3Var) {
        if (f51Var == null) {
            u0(6);
            throw null;
        }
        if (cdVar == null) {
            u0(7);
            throw null;
        }
        if (fs7Var == null) {
            u0(8);
            throw null;
        }
        if (vi4Var == null) {
            u0(9);
            throw null;
        }
        if (iw3Var != null) {
            return new bi7(f51Var, cdVar, z, fs7Var, vi4Var, i, iw3Var);
        }
        u0(11);
        throw null;
    }

    public static bi7 m1(g1 g1Var, fs7 fs7Var, vi4 vi4Var, int i, iw3 iw3Var) {
        bd bdVar = pr2.y;
        if (iw3Var == null) {
            u0(4);
            throw null;
        }
        bi7 bi7VarL1 = l1(g1Var, bdVar, false, fs7Var, vi4Var, i, iw3Var);
        bq6 bq6VarN = af1.e(g1Var).n();
        if (bi7VarL1.J) {
            a66.m("Type parameter descriptor is already initialized: ".concat(bi7VarL1.n1()));
            return null;
        }
        if (!a51.n(bq6VarN)) {
            bi7VarL1.I.add(bq6VarN);
        }
        if (bi7VarL1.J) {
            a66.m("Type parameter descriptor is already initialized: ".concat(bi7VarL1.n1()));
            return null;
        }
        bi7VarL1.J = true;
        return bi7VarL1;
    }

    public static /* synthetic */ void u0(int i) {
        String str = (i == 5 || i == 28) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 5 || i == 28) ? 2 : 3];
        switch (i) {
            case 1:
            case BinaryTag.MAP /* 7 */:
            case 13:
            case 20:
                objArr[0] = "annotations";
                break;
            case BinaryTag.INT /* 2 */:
            case 8:
            case 14:
            case 21:
                objArr[0] = "variance";
                break;
            case BinaryTag.LONG /* 3 */:
            case BinaryTag.BYTE_ARRAY /* 9 */:
            case 15:
            case 22:
                objArr[0] = "name";
                break;
            case BinaryTag.FLOAT /* 4 */:
            case 11:
            case 18:
            case 25:
                objArr[0] = "storageManager";
                break;
            case BinaryTag.DOUBLE /* 5 */:
            case 28:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeParameterDescriptorImpl";
                break;
            case BinaryTag.LIST /* 6 */:
            case 12:
            case 19:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case BinaryTag.EXTERNAL_SCHEMA /* 10 */:
            case 16:
            case 23:
                objArr[0] = "source";
                break;
            case 17:
                objArr[0] = "supertypeLoopsResolver";
                break;
            case 24:
                objArr[0] = "supertypeLoopsChecker";
                break;
            case 26:
                objArr[0] = "bound";
                break;
            case 27:
                objArr[0] = "type";
                break;
        }
        if (i == 5) {
            objArr[1] = "createWithDefaultBound";
        } else if (i != 28) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeParameterDescriptorImpl";
        } else {
            objArr[1] = "resolveUpperBounds";
        }
        switch (i) {
            case BinaryTag.DOUBLE /* 5 */:
            case 28:
                break;
            case BinaryTag.LIST /* 6 */:
            case BinaryTag.MAP /* 7 */:
            case 8:
            case BinaryTag.BYTE_ARRAY /* 9 */:
            case BinaryTag.EXTERNAL_SCHEMA /* 10 */:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
                objArr[2] = "createForFurtherModification";
                break;
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
                objArr[2] = "<init>";
                break;
            case 26:
                objArr[2] = "addUpperBound";
                break;
            case 27:
                objArr[2] = "reportSupertypeLoopError";
                break;
            default:
                objArr[2] = "createWithDefaultBound";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i != 5 && i != 28) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // defpackage.v4
    public final List k1() {
        if (!this.J) {
            a66.m("Type parameter descriptor is not initialized: ".concat(n1()));
            return null;
        }
        ArrayList arrayList = this.I;
        if (arrayList != null) {
            return arrayList;
        }
        u0(28);
        throw null;
    }

    public final String n1() {
        return getName() + " declared in " + ye1.g(h());
    }
}
