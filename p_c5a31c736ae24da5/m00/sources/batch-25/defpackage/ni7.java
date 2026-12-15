package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ni7 extends jd1 {
    public final String y;

    public ni7(String str) {
        this.y = str;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0030 */
    public static /* synthetic */ void v0(int i) {
        String str = (i == 1 || i == 4) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 1 || i == 4) ? 2 : 3];
        if (i == 1) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/types/TypeUtils$SpecialType";
        } else if (i == 2) {
            objArr[0] = "delegate";
        } else if (i == 3) {
            objArr[0] = "kotlinTypeRefiner";
        } else if (i != 4) {
            objArr[0] = "newAttributes";
        } else {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/types/TypeUtils$SpecialType";
        }
        if (i == 1) {
            objArr[1] = "toString";
        } else if (i != 4) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/TypeUtils$SpecialType";
        } else {
            objArr[1] = "refine";
        }
        if (i != 1) {
            if (i == 2) {
                objArr[2] = "replaceDelegate";
            } else if (i == 3) {
                objArr[2] = "refine";
            } else if (i != 4) {
                objArr[2] = "replaceAttributes";
            }
        }
        String str2 = String.format(str, objArr);
        if (i != 1 && i != 4) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public final vn3 S(bo3 bo3Var) {
        if (bo3Var != null) {
            return this;
        }
        v0(3);
        throw null;
    }

    public final /* bridge */ /* synthetic */ ln7 h0(boolean z) {
        o0(z);
        throw null;
    }

    public final ln7 i0(bo3 bo3Var) {
        if (bo3Var != null) {
            return this;
        }
        v0(3);
        throw null;
    }

    public final /* bridge */ /* synthetic */ ln7 k0(zg7 zg7Var) {
        q0(zg7Var);
        throw null;
    }

    public final bq6 o0(boolean z) {
        throw new IllegalStateException(this.y);
    }

    public final bq6 q0(zg7 zg7Var) {
        if (zg7Var != null) {
            throw new IllegalStateException(this.y);
        }
        v0(0);
        throw null;
    }

    public final bq6 r0() {
        throw new IllegalStateException(this.y);
    }

    public final bq6 t0(bo3 bo3Var) {
        if (bo3Var != null) {
            return this;
        }
        v0(3);
        throw null;
    }

    public final String toString() {
        return this.y;
    }

    public final jd1 u0(bq6 bq6Var) {
        throw new IllegalStateException(this.y);
    }
}
