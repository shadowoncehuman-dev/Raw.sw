package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class h1 extends r4 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h1(iw3 iw3Var) {
        super(iw3Var);
        if (iw3Var != null) {
        } else {
            l(0);
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x002f */
    public static /* synthetic */ void l(int i) {
        String str = (i == 1 || i == 3 || i == 4) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 1 || i == 3 || i == 4) ? 2 : 3];
        if (i == 1) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/types/AbstractClassTypeConstructor";
        } else if (i == 2) {
            objArr[0] = "classifier";
        } else if (i == 3 || i == 4) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/types/AbstractClassTypeConstructor";
        } else {
            objArr[0] = "storageManager";
        }
        if (i == 1) {
            objArr[1] = "getBuiltIns";
        } else if (i == 3 || i == 4) {
            objArr[1] = "getAdditionalNeighboursInSupertypeGraph";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/AbstractClassTypeConstructor";
        }
        if (i != 1) {
            if (i == 2) {
                objArr[2] = "isSameClassifier";
            } else if (i != 3 && i != 4) {
                objArr[2] = "<init>";
            }
        }
        String str2 = String.format(str, objArr);
        if (i != 1 && i != 3 && i != 4) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // defpackage.r4
    public final vn3 f() {
        if4 if4VarA = a();
        if (if4VarA == null) {
            gn3.a(107);
            throw null;
        }
        vi4 vi4Var = gn3.e;
        if (gn3.b(if4VarA, uy6.a) || gn3.b(if4VarA, uy6.b)) {
            return null;
        }
        return g().e();
    }

    @Override // defpackage.eh7
    public final gn3 g() {
        gn3 gn3VarE = af1.e(a());
        if (gn3VarE != null) {
            return gn3VarE;
        }
        l(1);
        throw null;
    }

    @Override // defpackage.r4
    public final boolean j(li0 li0Var) {
        boolean z;
        if (li0Var instanceof if4) {
            if4 if4VarA = a();
            if4VarA.getClass();
            if (!t73.d(if4VarA.getName(), li0Var.getName())) {
                z = false;
                break;
            }
            f51 f51VarH = if4VarA.h();
            f51 f51VarH2 = li0Var.h();
            while (true) {
                if (f51VarH != null && f51VarH2 != null) {
                    if (!(f51VarH instanceof nf4)) {
                        if (!(f51VarH2 instanceof nf4)) {
                            if (f51VarH instanceof oz4) {
                                if (!(f51VarH2 instanceof oz4) || !t73.d(((pz4) ((oz4) f51VarH)).C, ((pz4) ((oz4) f51VarH2)).C)) {
                                    break;
                                }
                            } else if (!(f51VarH2 instanceof oz4) && t73.d(f51VarH.getName(), f51VarH2.getName())) {
                                f51VarH = f51VarH.h();
                                f51VarH2 = f51VarH2.h();
                            }
                        }
                        z = false;
                        break;
                    }
                    z = f51VarH2 instanceof nf4;
                    break;
                }
                z = true;
                break;
            }
            if (z) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.eh7
    /* JADX INFO: renamed from: m, reason: from bridge method before code generation */
    public abstract if4 a();
}
