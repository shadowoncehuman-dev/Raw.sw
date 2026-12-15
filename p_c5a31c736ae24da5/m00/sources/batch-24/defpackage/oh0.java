package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class oh0 extends g1 {
    public final f51 B;
    public final dt6 C;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oh0(iw3 iw3Var, f51 f51Var, vi4 vi4Var, dt6 dt6Var) {
        super(iw3Var, vi4Var);
        if (iw3Var == null) {
            u0(0);
            throw null;
        }
        if (f51Var == null) {
            u0(1);
            throw null;
        }
        if (vi4Var == null) {
            u0(2);
            throw null;
        }
        this.B = f51Var;
        this.C = dt6Var;
    }

    public static /* synthetic */ void u0(int i) {
        String str = (i == 4 || i == 5) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 4 || i == 5) ? 2 : 3];
        if (i == 1) {
            objArr[0] = "containingDeclaration";
        } else if (i == 2) {
            objArr[0] = "name";
        } else if (i == 3) {
            objArr[0] = "source";
        } else if (i == 4 || i == 5) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorBase";
        } else {
            objArr[0] = "storageManager";
        }
        if (i == 4) {
            objArr[1] = "getContainingDeclaration";
        } else if (i != 5) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorBase";
        } else {
            objArr[1] = "getSource";
        }
        if (i != 4 && i != 5) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i != 4 && i != 5) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // defpackage.h51
    public final dt6 e() {
        dt6 dt6Var = this.C;
        if (dt6Var != null) {
            return dt6Var;
        }
        u0(5);
        throw null;
    }

    @Override // defpackage.f51
    public final f51 h() {
        f51 f51Var = this.B;
        if (f51Var != null) {
            return f51Var;
        }
        u0(4);
        throw null;
    }

    @Override // defpackage.z94
    public boolean isExternal() {
        return false;
    }
}
