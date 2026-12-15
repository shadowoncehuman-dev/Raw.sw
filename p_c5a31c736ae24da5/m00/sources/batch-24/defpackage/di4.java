package defpackage;

import io.github.expo.kolibri.binary.BinaryTag;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class di4 extends oh0 {
    public final wh0 D;
    public ze4 E;
    public bf1 F;
    public di0 G;
    public ArrayList H;
    public final ArrayList I;
    public final iw3 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public di4(fr1 fr1Var, vi4 vi4Var, iw3 iw3Var) {
        super(iw3Var, fr1Var, vi4Var, dt6.l);
        if (iw3Var == null) {
            u0(4);
            throw null;
        }
        this.I = new ArrayList();
        this.J = iw3Var;
        this.D = wh0.y;
    }

    public static /* synthetic */ void u0(int i) {
        String str;
        int i2;
        switch (i) {
            case BinaryTag.DOUBLE /* 5 */:
            case BinaryTag.MAP /* 7 */:
            case 8:
            case BinaryTag.EXTERNAL_SCHEMA /* 10 */:
            case 11:
            case 13:
            case 15:
            case 17:
            case 18:
            case 19:
                str = "@NotNull method %s.%s must not return null";
                break;
            case BinaryTag.LIST /* 6 */:
            case BinaryTag.BYTE_ARRAY /* 9 */:
            case 12:
            case 14:
            case 16:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i) {
            case BinaryTag.DOUBLE /* 5 */:
            case BinaryTag.MAP /* 7 */:
            case 8:
            case BinaryTag.EXTERNAL_SCHEMA /* 10 */:
            case 11:
            case 13:
            case 15:
            case 17:
            case 18:
            case 19:
                i2 = 2;
                break;
            case BinaryTag.LIST /* 6 */:
            case BinaryTag.BYTE_ARRAY /* 9 */:
            case 12:
            case 14:
            case 16:
            default:
                i2 = 3;
                break;
        }
        Object[] objArr = new Object[i2];
        switch (i) {
            case 1:
                objArr[0] = "kind";
                break;
            case BinaryTag.INT /* 2 */:
                objArr[0] = "name";
                break;
            case BinaryTag.LONG /* 3 */:
                objArr[0] = "source";
                break;
            case BinaryTag.FLOAT /* 4 */:
                objArr[0] = "storageManager";
                break;
            case BinaryTag.DOUBLE /* 5 */:
            case BinaryTag.MAP /* 7 */:
            case 8:
            case BinaryTag.EXTERNAL_SCHEMA /* 10 */:
            case 11:
            case 13:
            case 15:
            case 17:
            case 18:
            case 19:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/MutableClassDescriptor";
                break;
            case BinaryTag.LIST /* 6 */:
                objArr[0] = "modality";
                break;
            case BinaryTag.BYTE_ARRAY /* 9 */:
                objArr[0] = "visibility";
                break;
            case 12:
                objArr[0] = "supertype";
                break;
            case 14:
                objArr[0] = "typeParameters";
                break;
            case 16:
                objArr[0] = "kotlinTypeRefiner";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i) {
            case BinaryTag.DOUBLE /* 5 */:
                objArr[1] = "getAnnotations";
                break;
            case BinaryTag.LIST /* 6 */:
            case BinaryTag.BYTE_ARRAY /* 9 */:
            case 12:
            case 14:
            case 16:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/MutableClassDescriptor";
                break;
            case BinaryTag.MAP /* 7 */:
                objArr[1] = "getModality";
                break;
            case 8:
                objArr[1] = "getKind";
                break;
            case BinaryTag.EXTERNAL_SCHEMA /* 10 */:
                objArr[1] = "getVisibility";
                break;
            case 11:
                objArr[1] = "getTypeConstructor";
                break;
            case 13:
                objArr[1] = "getConstructors";
                break;
            case 15:
                objArr[1] = "getDeclaredTypeParameters";
                break;
            case 17:
                objArr[1] = "getUnsubstitutedMemberScope";
                break;
            case 18:
                objArr[1] = "getStaticScope";
                break;
            case 19:
                objArr[1] = "getSealedSubclasses";
                break;
        }
        switch (i) {
            case BinaryTag.DOUBLE /* 5 */:
            case BinaryTag.MAP /* 7 */:
            case 8:
            case BinaryTag.EXTERNAL_SCHEMA /* 10 */:
            case 11:
            case 13:
            case 15:
            case 17:
            case 18:
            case 19:
                break;
            case BinaryTag.LIST /* 6 */:
                objArr[2] = "setModality";
                break;
            case BinaryTag.BYTE_ARRAY /* 9 */:
                objArr[2] = "setVisibility";
                break;
            case 12:
                objArr[2] = "addSupertype";
                break;
            case 14:
                objArr[2] = "setTypeParameterDescriptors";
                break;
            case 16:
                objArr[2] = "getUnsubstitutedMemberScope";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i) {
            case BinaryTag.DOUBLE /* 5 */:
            case BinaryTag.MAP /* 7 */:
            case 8:
            case BinaryTag.EXTERNAL_SCHEMA /* 10 */:
            case 11:
            case 13:
            case 15:
            case 17:
            case 18:
            case 19:
                throw new IllegalStateException(str2);
            case BinaryTag.LIST /* 6 */:
            case BinaryTag.BYTE_ARRAY /* 9 */:
            case 12:
            case 14:
            case 16:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @Override // defpackage.z94
    public final boolean A() {
        return false;
    }

    @Override // defpackage.mi0
    public final boolean B() {
        return false;
    }

    @Override // defpackage.if4
    public final ja4 L() {
        return ia4.b;
    }

    @Override // defpackage.jc
    public final cd getAnnotations() {
        return pr2.y;
    }

    @Override // defpackage.if4, defpackage.z94, defpackage.k51
    public final bf1 getVisibility() {
        bf1 bf1Var = this.F;
        if (bf1Var != null) {
            return bf1Var;
        }
        u0(10);
        throw null;
    }

    @Override // defpackage.if4
    public final ja4 h0(bo3 bo3Var) {
        return ia4.b;
    }

    @Override // defpackage.if4
    public final jh0 i0() {
        return null;
    }

    @Override // defpackage.if4
    public final boolean isInline() {
        return false;
    }

    @Override // defpackage.if4
    public final Collection j() {
        Set set = Collections.EMPTY_SET;
        if (set != null) {
            return set;
        }
        u0(13);
        throw null;
    }

    @Override // defpackage.if4
    public final qr7 k0() {
        return null;
    }

    @Override // defpackage.z94
    public final boolean m0() {
        return false;
    }

    public final eh7 o() {
        di0 di0Var = this.G;
        if (di0Var != null) {
            return di0Var;
        }
        u0(11);
        throw null;
    }

    @Override // defpackage.if4
    public final boolean o0() {
        return false;
    }

    @Override // defpackage.if4, defpackage.z94
    public final ze4 p() {
        ze4 ze4Var = this.E;
        if (ze4Var != null) {
            return ze4Var;
        }
        u0(7);
        throw null;
    }

    @Override // defpackage.if4, defpackage.mi0
    public final List p0() {
        ArrayList arrayList = this.H;
        if (arrayList != null) {
            return arrayList;
        }
        u0(15);
        throw null;
    }

    @Override // defpackage.if4
    public final wh0 q() {
        wh0 wh0Var = this.D;
        if (wh0Var != null) {
            return wh0Var;
        }
        u0(8);
        throw null;
    }

    @Override // defpackage.if4
    public final boolean q0() {
        return false;
    }

    @Override // defpackage.if4
    public final boolean r0() {
        return false;
    }

    @Override // defpackage.if4
    public final boolean t0() {
        return false;
    }

    public final String toString() {
        return g51.h1(this);
    }
}
