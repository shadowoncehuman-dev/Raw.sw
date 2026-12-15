package defpackage;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ws1 extends oh0 {
    public final di0 D;
    public final vs1 E;
    public final rp4 F;
    public final cd G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ws1(iw3 iw3Var, if4 if4Var, bq6 bq6Var, vi4 vi4Var, rp4 rp4Var, cd cdVar, dt6 dt6Var) {
        super(iw3Var, if4Var, vi4Var, dt6Var);
        if (iw3Var == null) {
            u0(6);
            throw null;
        }
        if (if4Var == null) {
            u0(7);
            throw null;
        }
        if (bq6Var == null) {
            u0(8);
            throw null;
        }
        if (vi4Var == null) {
            u0(9);
            throw null;
        }
        if (rp4Var == null) {
            u0(10);
            throw null;
        }
        this.G = cdVar;
        this.D = new di0(this, Collections.EMPTY_LIST, Collections.singleton(bq6Var), iw3Var);
        this.E = new vs1(this, iw3Var);
        this.F = rp4Var;
    }

    public static /* synthetic */ void u0(int i) {
        String str;
        int i2;
        switch (i) {
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i) {
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                i2 = 2;
                break;
            default:
                i2 = 3;
                break;
        }
        Object[] objArr = new Object[i2];
        switch (i) {
            case 1:
                objArr[0] = "enumClass";
                break;
            case 2:
            case 9:
                objArr[0] = "name";
                break;
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
            case 10:
                objArr[0] = "enumMemberNames";
                break;
            case 4:
            case 11:
                objArr[0] = "annotations";
                break;
            case 5:
            case 12:
                objArr[0] = "source";
                break;
            case 6:
            default:
                objArr[0] = "storageManager";
                break;
            case 7:
                objArr[0] = "containingClass";
                break;
            case 8:
                objArr[0] = "supertype";
                break;
            case 13:
                objArr[0] = "kotlinTypeRefiner";
                break;
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor";
                break;
        }
        switch (i) {
            case 14:
                objArr[1] = "getUnsubstitutedMemberScope";
                break;
            case 15:
                objArr[1] = "getStaticScope";
                break;
            case 16:
                objArr[1] = "getConstructors";
                break;
            case 17:
                objArr[1] = "getTypeConstructor";
                break;
            case 18:
                objArr[1] = "getKind";
                break;
            case 19:
                objArr[1] = "getModality";
                break;
            case 20:
                objArr[1] = "getVisibility";
                break;
            case 21:
                objArr[1] = "getAnnotations";
                break;
            case 22:
                objArr[1] = "getDeclaredTypeParameters";
                break;
            case 23:
                objArr[1] = "getSealedSubclasses";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor";
                break;
        }
        switch (i) {
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
                objArr[2] = "<init>";
                break;
            case 13:
                objArr[2] = "getUnsubstitutedMemberScope";
                break;
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                break;
            default:
                objArr[2] = "create";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i) {
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                throw new IllegalStateException(str2);
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    public static ws1 w0(iw3 iw3Var, if4 if4Var, vi4 vi4Var, gw3 gw3Var, cd cdVar, dt6 dt6Var) {
        if (iw3Var == null) {
            u0(0);
            throw null;
        }
        if (if4Var == null) {
            u0(1);
            throw null;
        }
        if (vi4Var == null) {
            u0(2);
            throw null;
        }
        if (gw3Var != null) {
            return new ws1(iw3Var, if4Var, if4Var.Z(), vi4Var, gw3Var, cdVar, dt6Var);
        }
        u0(3);
        throw null;
    }

    public final boolean A() {
        return false;
    }

    public final boolean B() {
        return false;
    }

    public final ja4 L() {
        return ia4.b;
    }

    public final cd getAnnotations() {
        cd cdVar = this.G;
        if (cdVar != null) {
            return cdVar;
        }
        u0(21);
        throw null;
    }

    public final bf1 getVisibility() {
        bf1 bf1Var = cf1.e;
        if (bf1Var != null) {
            return bf1Var;
        }
        u0(20);
        throw null;
    }

    public final ja4 h0(bo3 bo3Var) {
        vs1 vs1Var = this.E;
        if (vs1Var != null) {
            return vs1Var;
        }
        u0(14);
        throw null;
    }

    public final jh0 i0() {
        return null;
    }

    public final boolean isInline() {
        return false;
    }

    public final Collection j() {
        List list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        u0(16);
        throw null;
    }

    public final qr7 k0() {
        return null;
    }

    public final boolean m0() {
        return false;
    }

    public final eh7 o() {
        di0 di0Var = this.D;
        if (di0Var != null) {
            return di0Var;
        }
        u0(17);
        throw null;
    }

    public final boolean o0() {
        return false;
    }

    public final ze4 p() {
        return ze4.y;
    }

    public final List p0() {
        List list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        u0(22);
        throw null;
    }

    public final wh0 q() {
        return wh0.A;
    }

    public final boolean q0() {
        return false;
    }

    public final boolean r0() {
        return false;
    }

    public final boolean t0() {
        return false;
    }

    public final String toString() {
        return "enum entry " + getName();
    }
}
