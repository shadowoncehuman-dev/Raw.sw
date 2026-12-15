package defpackage;

import io.github.expo.kolibri.binary.BinaryTag;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class bf1 {
    public final lr7 a;
    public final /* synthetic */ int b;

    public bf1(lr7 lr7Var, int i) {
        this.b = i;
        lr7Var.getClass();
        this.a = lr7Var;
    }

    /* JADX WARN: Code duplicated, block: B:129:0x0226 */
    /* JADX WARN: Code duplicated, block: B:130:0x0228 */
    /* JADX WARN: Code duplicated, block: B:132:0x022b */
    /* JADX WARN: Code duplicated, block: B:141:0x0257 */
    /* JADX WARN: Code duplicated, block: B:151:0x0255 */
    /* JADX WARN: Code duplicated, block: B:152:0x022f */
    /* JADX WARN: Code duplicated, block: B:166:? */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [f51] */
    /* JADX WARN: Type inference failed for: r11v0, types: [f51, k51] */
    /* JADX WARN: Type inference failed for: r11v1, types: [f51] */
    /* JADX WARN: Type inference failed for: r11v2, types: [f51] */
    /* JADX WARN: Type inference failed for: r11v3, types: [f51] */
    /* JADX WARN: Type inference failed for: r9v7 */
    public final boolean a(dw5 dw5Var, k51 k51Var, f51 f51Var) {
        f51 f51VarI;
        if4 if4Var;
        switch (this.b) {
            case BinaryTag.BOOLEAN /* 0 */:
                if (f51Var == null) {
                    throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "from", "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$1", "isVisible"));
                }
                if (ye1.r(k51Var) && ye1.f(f51Var) != to4.I) {
                    return cf1.d(k51Var, f51Var);
                }
                if (k51Var instanceof as0) {
                    ((as0) k51Var).h();
                }
                while (k51Var != 0) {
                    k51Var = k51Var.h();
                    if (((k51Var instanceof if4) && !ye1.l(k51Var)) || (k51Var instanceof oz4)) {
                        if (k51Var == 0) {
                            return false;
                        }
                        while (f51Var != null) {
                            if (k51Var != f51Var) {
                                if (!(f51Var instanceof oz4)) {
                                    f51Var = f51Var.h();
                                } else if ((k51Var instanceof oz4) || !((pz4) ((oz4) k51Var)).C.equals(((pz4) ((oz4) f51Var)).C) || !ye1.d(f51Var).equals(ye1.d(k51Var))) {
                                    return false;
                                }
                            }
                            return true;
                        }
                        return false;
                    }
                }
                if (k51Var == 0) {
                    return false;
                }
                while (f51Var != null) {
                    if (k51Var != f51Var) {
                        if (!(f51Var instanceof oz4)) {
                            return k51Var instanceof oz4 ? false : false;
                        }
                        f51Var = f51Var.h();
                    }
                    return true;
                }
                return false;
            case 1:
                if (f51Var == null) {
                    throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "from", "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$2", "isVisible"));
                }
                if (!cf1.a.a(dw5Var, k51Var, f51Var)) {
                    return false;
                }
                if (dw5Var == cf1.l) {
                    return true;
                }
                if (dw5Var == cf1.k || (f51VarI = ye1.i(k51Var, if4.class, true)) == null || !(dw5Var instanceof v33)) {
                    return false;
                }
                return ((v33) dw5Var).x.a().equals(f51VarI.a());
            case BinaryTag.INT /* 2 */:
                if (f51Var == null) {
                    throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "from", "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$3", "isVisible"));
                }
                if4 if4Var2 = (if4) ye1.i(k51Var, if4.class, true);
                if4 if4Var3 = (if4) ye1.i(f51Var, if4.class, false);
                if (if4Var3 == null) {
                    return false;
                }
                if (if4Var2 == null || !ye1.l(if4Var2) || (if4Var = (if4) ye1.i(if4Var2, if4.class, true)) == null || !ye1.q(if4Var3.Z(), if4Var.a())) {
                    ?? S = k51Var instanceof fb0 ? ye1.s((fb0) k51Var) : k51Var;
                    if4 if4Var4 = (if4) ye1.i(S, if4.class, true);
                    if (if4Var4 == null) {
                        return false;
                    }
                    if (ye1.q(if4Var3.Z(), if4Var4.a()) && dw5Var != cf1.m) {
                        if ((S instanceof fb0) && !(S instanceof as0) && dw5Var != cf1.l) {
                            if (dw5Var != cf1.k && dw5Var != null) {
                                vn3 type = dw5Var.getType();
                                if (!ye1.q(type, if4Var3)) {
                                    type.d0();
                                }
                            }
                        }
                    }
                    return a(dw5Var, k51Var, if4Var3.h());
                }
                return true;
            case BinaryTag.LONG /* 3 */:
                if (f51Var == null) {
                    throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "from", "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$4", "isVisible"));
                }
                if (!ye1.d(f51Var).x(ye1.d(k51Var))) {
                    return false;
                }
                cf1.n.getClass();
                return true;
            case BinaryTag.FLOAT /* 4 */:
                if (f51Var != null) {
                    return true;
                }
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "from", "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$5", "isVisible"));
            case BinaryTag.DOUBLE /* 5 */:
                if (f51Var == null) {
                    throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "from", "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$6", "isVisible"));
                }
                throw new IllegalStateException("This method shouldn't be invoked for LOCAL visibility");
            case BinaryTag.LIST /* 6 */:
                if (f51Var == null) {
                    throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "from", "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$7", "isVisible"));
                }
                throw new IllegalStateException("Visibility is unknown yet");
            case BinaryTag.MAP /* 7 */:
                if (f51Var != null) {
                    return false;
                }
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "from", "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$8", "isVisible"));
            case 8:
                if (f51Var != null) {
                    return false;
                }
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "from", "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$9", "isVisible"));
            case BinaryTag.BYTE_ARRAY /* 9 */:
                if (f51Var != null) {
                    return ka3.c(k51Var, f51Var);
                }
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "from", "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities$1", "isVisible"));
            case BinaryTag.EXTERNAL_SCHEMA /* 10 */:
                if (f51Var != null) {
                    return ka3.b(dw5Var, k51Var, f51Var);
                }
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "from", "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities$2", "isVisible"));
            default:
                if (f51Var != null) {
                    return ka3.b(dw5Var, k51Var, f51Var);
                }
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "from", "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities$3", "isVisible"));
        }
    }

    public final String toString() {
        return this.a.d();
    }
}
