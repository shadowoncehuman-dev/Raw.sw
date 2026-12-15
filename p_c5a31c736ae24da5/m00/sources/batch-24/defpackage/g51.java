package defpackage;

import io.github.expo.kolibri.binary.BinaryTag;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class g51 extends ko8 implements f51 {
    public final vi4 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g51(cd cdVar, vi4 vi4Var) {
        super(cdVar);
        if (cdVar == null) {
            u0(0);
            throw null;
        }
        if (vi4Var == null) {
            u0(1);
            throw null;
        }
        this.z = vi4Var;
    }

    public static String h1(f51 f51Var) {
        try {
            return se1.e.w(f51Var) + "[" + f51Var.getClass().getSimpleName() + "@" + Integer.toHexString(System.identityHashCode(f51Var)) + "]";
        } catch (Throwable unused) {
            return f51Var.getClass().getSimpleName() + " " + f51Var.getName();
        }
    }

    public static /* synthetic */ void u0(int i) {
        String str = (i == 2 || i == 3 || i == 5 || i == 6) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 2 || i == 3 || i == 5 || i == 6) ? 2 : 3];
        switch (i) {
            case 1:
                objArr[0] = "name";
                break;
            case BinaryTag.INT /* 2 */:
            case BinaryTag.LONG /* 3 */:
            case BinaryTag.DOUBLE /* 5 */:
            case BinaryTag.LIST /* 6 */:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorImpl";
                break;
            case BinaryTag.FLOAT /* 4 */:
                objArr[0] = "descriptor";
                break;
            default:
                objArr[0] = "annotations";
                break;
        }
        if (i == 2) {
            objArr[1] = "getName";
        } else if (i == 3) {
            objArr[1] = "getOriginal";
        } else if (i == 5 || i == 6) {
            objArr[1] = "toString";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorImpl";
        }
        if (i != 2 && i != 3) {
            if (i == 4) {
                objArr[2] = "toString";
            } else if (i != 5 && i != 6) {
                objArr[2] = "<init>";
            }
        }
        String str2 = String.format(str, objArr);
        if (i != 2 && i != 3 && i != 5 && i != 6) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // defpackage.f51
    public final vi4 getName() {
        vi4 vi4Var = this.z;
        if (vi4Var != null) {
            return vi4Var;
        }
        u0(2);
        throw null;
    }

    public String toString() {
        return h1(this);
    }

    public f51 a() {
        return this;
    }
}
