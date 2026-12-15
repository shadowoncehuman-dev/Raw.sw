package defpackage;

import io.github.expo.kolibri.binary.BinaryTag;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class g1 extends if4 {
    public final gw3 A;
    public final vi4 x;
    public final gw3 y;
    public final gw3 z;

    public g1(iw3 iw3Var, vi4 vi4Var) {
        int i = 0;
        if (iw3Var == null) {
            u0(0);
            throw null;
        }
        int i2 = 1;
        if (vi4Var == null) {
            u0(1);
            throw null;
        }
        this.x = vi4Var;
        this.y = new gw3(iw3Var, new f1(this, i));
        this.z = new gw3(iw3Var, new f1(this, i2));
        this.A = new gw3(iw3Var, new f1(this, 2));
    }

    public static /* synthetic */ void u0(int i) {
        String str = (i == 2 || i == 3 || i == 4 || i == 5 || i == 6 || i == 9 || i == 12 || i == 14 || i == 16 || i == 17 || i == 19 || i == 20) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 2 || i == 3 || i == 4 || i == 5 || i == 6 || i == 9 || i == 12 || i == 14 || i == 16 || i == 17 || i == 19 || i == 20) ? 2 : 3];
        switch (i) {
            case 1:
                objArr[0] = "name";
                break;
            case BinaryTag.INT /* 2 */:
            case BinaryTag.LONG /* 3 */:
            case BinaryTag.FLOAT /* 4 */:
            case BinaryTag.DOUBLE /* 5 */:
            case BinaryTag.LIST /* 6 */:
            case BinaryTag.BYTE_ARRAY /* 9 */:
            case 12:
            case 14:
            case 16:
            case 17:
            case 19:
            case 20:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractClassDescriptor";
                break;
            case BinaryTag.MAP /* 7 */:
            case 13:
                objArr[0] = "typeArguments";
                break;
            case 8:
            case 11:
                objArr[0] = "kotlinTypeRefiner";
                break;
            case BinaryTag.EXTERNAL_SCHEMA /* 10 */:
            case 15:
                objArr[0] = "typeSubstitution";
                break;
            case 18:
                objArr[0] = "substitutor";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        if (i == 2) {
            objArr[1] = "getName";
        } else if (i == 3) {
            objArr[1] = "getOriginal";
        } else if (i == 4) {
            objArr[1] = "getUnsubstitutedInnerClassesScope";
        } else if (i == 5) {
            objArr[1] = "getThisAsReceiverParameter";
        } else if (i == 6) {
            objArr[1] = "getContextReceivers";
        } else if (i == 9 || i == 12 || i == 14 || i == 16) {
            objArr[1] = "getMemberScope";
        } else if (i == 17) {
            objArr[1] = "getUnsubstitutedMemberScope";
        } else if (i == 19) {
            objArr[1] = "substitute";
        } else if (i != 20) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractClassDescriptor";
        } else {
            objArr[1] = "getDefaultType";
        }
        switch (i) {
            case BinaryTag.INT /* 2 */:
            case BinaryTag.LONG /* 3 */:
            case BinaryTag.FLOAT /* 4 */:
            case BinaryTag.DOUBLE /* 5 */:
            case BinaryTag.LIST /* 6 */:
            case BinaryTag.BYTE_ARRAY /* 9 */:
            case 12:
            case 14:
            case 16:
            case 17:
            case 19:
            case 20:
                break;
            case BinaryTag.MAP /* 7 */:
            case 8:
            case BinaryTag.EXTERNAL_SCHEMA /* 10 */:
            case 11:
            case 13:
            case 15:
                objArr[2] = "getMemberScope";
                break;
            case 18:
                objArr[2] = "substitute";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i != 2 && i != 3 && i != 4 && i != 5 && i != 6 && i != 9 && i != 12 && i != 14 && i != 16 && i != 17 && i != 19 && i != 20) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // defpackage.f51
    public final Object H(j51 j51Var, Object obj) {
        return j51Var.L(this, obj);
    }

    @Override // defpackage.if4
    public final so3 N() {
        so3 so3Var = (so3) this.A.invoke();
        if (so3Var != null) {
            return so3Var;
        }
        u0(5);
        throw null;
    }

    @Override // defpackage.if4
    public ja4 S() {
        ja4 ja4Var = (ja4) this.z.invoke();
        if (ja4Var != null) {
            return ja4Var;
        }
        u0(4);
        throw null;
    }

    @Override // defpackage.if4
    public final bq6 Z() {
        bq6 bq6Var = (bq6) this.y.invoke();
        if (bq6Var != null) {
            return bq6Var;
        }
        u0(20);
        throw null;
    }

    @Override // defpackage.if4
    public ja4 d0() {
        af1.h(ye1.d(this));
        ja4 ja4VarH0 = h0(bo3.a);
        if (ja4VarH0 != null) {
            return ja4VarH0;
        }
        u0(17);
        throw null;
    }

    @Override // defpackage.f51
    public final vi4 getName() {
        vi4 vi4Var = this.x;
        if (vi4Var != null) {
            return vi4Var;
        }
        u0(2);
        throw null;
    }

    @Override // defpackage.if4
    public List m() {
        List list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        u0(6);
        throw null;
    }

    @Override // defpackage.j27
    /* JADX INFO: renamed from: v0, reason: from bridge method before code generation */
    public if4 d(ji7 ji7Var) {
        if (ji7Var != null) {
            return ji7Var.a.e() ? this : new eq3(this, ji7Var);
        }
        u0(18);
        throw null;
    }

    @Override // defpackage.if4
    public final ja4 y(hi7 hi7Var) {
        af1.h(ye1.d(this));
        ja4 ja4VarZ = z(hi7Var, bo3.a);
        if (ja4VarZ != null) {
            return ja4VarZ;
        }
        u0(16);
        throw null;
    }

    @Override // defpackage.if4
    public ja4 z(hi7 hi7Var, bo3 bo3Var) {
        if (!hi7Var.e()) {
            return new k27(h0(bo3Var), new ji7(hi7Var));
        }
        ja4 ja4VarH0 = h0(bo3Var);
        if (ja4VarH0 != null) {
            return ja4VarH0;
        }
        u0(12);
        throw null;
    }

    @Override // defpackage.if4, defpackage.f51
    public final f51 a() {
        return this;
    }

    @Override // defpackage.if4
    /* JADX INFO: renamed from: J */
    public final if4 a() {
        return this;
    }

    @Override // defpackage.if4, defpackage.f51
    public final li0 a() {
        return this;
    }
}
