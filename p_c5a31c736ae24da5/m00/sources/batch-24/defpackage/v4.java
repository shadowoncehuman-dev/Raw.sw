package defpackage;

import io.github.expo.kolibri.binary.BinaryTag;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class v4 extends i51 implements ai7 {
    public final fs7 C;
    public final boolean D;
    public final int E;
    public final gw3 F;
    public final gw3 G;
    public final iw3 H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v4(iw3 iw3Var, f51 f51Var, cd cdVar, vi4 vi4Var, fs7 fs7Var, boolean z, int i, vo4 vo4Var) {
        super(f51Var, cdVar, vi4Var, dt6.l);
        if (iw3Var == null) {
            u0(0);
            throw null;
        }
        if (f51Var == null) {
            u0(1);
            throw null;
        }
        if (cdVar == null) {
            u0(2);
            throw null;
        }
        if (vi4Var == null) {
            u0(3);
            throw null;
        }
        if (fs7Var == null) {
            u0(4);
            throw null;
        }
        if (vo4Var == null) {
            u0(6);
            throw null;
        }
        this.C = fs7Var;
        this.D = z;
        this.E = i;
        this.F = new gw3(iw3Var, new s4(this, iw3Var, vo4Var));
        this.G = new gw3(iw3Var, new t4(this, 0, vi4Var));
        this.H = iw3Var;
    }

    public static /* synthetic */ void u0(int i) {
        String str;
        int i2;
        switch (i) {
            case BinaryTag.MAP /* 7 */:
            case 8:
            case BinaryTag.BYTE_ARRAY /* 9 */:
            case BinaryTag.EXTERNAL_SCHEMA /* 10 */:
            case 11:
            case 13:
            case 14:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 12:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i) {
            case BinaryTag.MAP /* 7 */:
            case 8:
            case BinaryTag.BYTE_ARRAY /* 9 */:
            case BinaryTag.EXTERNAL_SCHEMA /* 10 */:
            case 11:
            case 13:
            case 14:
                i2 = 2;
                break;
            case 12:
            default:
                i2 = 3;
                break;
        }
        Object[] objArr = new Object[i2];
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
            case BinaryTag.MAP /* 7 */:
            case 8:
            case BinaryTag.BYTE_ARRAY /* 9 */:
            case BinaryTag.EXTERNAL_SCHEMA /* 10 */:
            case 11:
            case 13:
            case 14:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor";
                break;
            case 12:
                objArr[0] = "bounds";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        switch (i) {
            case BinaryTag.MAP /* 7 */:
                objArr[1] = "getVariance";
                break;
            case 8:
                objArr[1] = "getUpperBounds";
                break;
            case BinaryTag.BYTE_ARRAY /* 9 */:
                objArr[1] = "getTypeConstructor";
                break;
            case BinaryTag.EXTERNAL_SCHEMA /* 10 */:
                objArr[1] = "getDefaultType";
                break;
            case 11:
                objArr[1] = "getOriginal";
                break;
            case 12:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor";
                break;
            case 13:
                objArr[1] = "processBoundsWithoutCycles";
                break;
            case 14:
                objArr[1] = "getStorageManager";
                break;
        }
        switch (i) {
            case BinaryTag.MAP /* 7 */:
            case 8:
            case BinaryTag.BYTE_ARRAY /* 9 */:
            case BinaryTag.EXTERNAL_SCHEMA /* 10 */:
            case 11:
            case 13:
            case 14:
                break;
            case 12:
                objArr[2] = "processBoundsWithoutCycles";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i) {
            case BinaryTag.MAP /* 7 */:
            case 8:
            case BinaryTag.BYTE_ARRAY /* 9 */:
            case BinaryTag.EXTERNAL_SCHEMA /* 10 */:
            case 11:
            case 13:
            case 14:
                throw new IllegalStateException(str2);
            case 12:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    public final fs7 C() {
        fs7 fs7Var = this.C;
        if (fs7Var != null) {
            return fs7Var;
        }
        u0(7);
        throw null;
    }

    @Override // defpackage.f51
    public final Object H(j51 j51Var, Object obj) {
        return j51Var.e(this, obj);
    }

    public final iw3 R() {
        iw3 iw3Var = this.H;
        if (iw3Var != null) {
            return iw3Var;
        }
        u0(14);
        throw null;
    }

    public final boolean W() {
        return false;
    }

    public final bq6 Z() {
        bq6 bq6Var = (bq6) this.G.invoke();
        if (bq6Var != null) {
            return bq6Var;
        }
        u0(10);
        throw null;
    }

    public final int getIndex() {
        return this.E;
    }

    public final List getUpperBounds() {
        List listB = ((u4) o()).b();
        if (listB != null) {
            return listB;
        }
        u0(8);
        throw null;
    }

    public abstract List k1();

    public final eh7 o() {
        eh7 eh7Var = (eh7) this.F.invoke();
        if (eh7Var != null) {
            return eh7Var;
        }
        u0(9);
        throw null;
    }

    public final boolean v() {
        return this.D;
    }

    @Override // defpackage.i51, defpackage.g51, defpackage.f51
    public final f51 a() {
        return this;
    }

    @Override // defpackage.i51, defpackage.g51, defpackage.f51
    public final ai7 a() {
        return this;
    }

    @Override // defpackage.i51, defpackage.g51, defpackage.f51
    public final li0 a() {
        return this;
    }

    @Override // defpackage.i51
    /* JADX INFO: renamed from: i1 */
    public final h51 a() {
        return this;
    }

    public List j1(List list) {
        return list;
    }
}
