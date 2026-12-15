package defpackage;

import java.util.ArrayList;
import java.util.List;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ji7 {
    public static final ji7 b = new ji7(hi7.a);
    public final hi7 a;

    public ji7(hi7 hi7Var) {
        this.a = hi7Var;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0021 */
    /* JADX WARN: Code duplicated, block: B:56:0x00b8 */
    public static /* synthetic */ void a(int i) {
        String str;
        int i2;
        if (i != 1 && i != 2 && i != 8 && i != 34 && i != 37) {
            switch (i) {
                default:
                    switch (i) {
                        default:
                            switch (i) {
                                default:
                                    switch (i) {
                                        case 40:
                                        case 41:
                                        case 42:
                                            break;
                                        default:
                                            str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                                            break;
                                    }
                                case 29:
                                case 30:
                                case 31:
                                case 32:
                                    str = "@NotNull method %s.%s must not return null";
                                    break;
                            }
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                            str = "@NotNull method %s.%s must not return null";
                            break;
                    }
                case 11:
                case 12:
                case 13:
                    str = "@NotNull method %s.%s must not return null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i != 1 && i != 2 && i != 8 && i != 34 && i != 37) {
            switch (i) {
                case 11:
                case 12:
                case 13:
                    i2 = 2;
                    break;
                default:
                    switch (i) {
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                            i2 = 2;
                            break;
                        default:
                            switch (i) {
                                case 29:
                                case 30:
                                case 31:
                                case 32:
                                    i2 = 2;
                                    break;
                                default:
                                    switch (i) {
                                        case 40:
                                        case 41:
                                        case 42:
                                            i2 = 2;
                                            break;
                                        default:
                                            i2 = 3;
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        } else {
            i2 = 2;
        }
        Object[] objArr = new Object[i2];
        switch (i) {
            case 1:
            case 2:
            case 8:
            case 11:
            case 12:
            case 13:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 29:
            case 30:
            case 31:
            case 32:
            case 34:
            case 37:
            case 40:
            case 41:
            case 42:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor";
                break;
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                objArr[0] = "first";
                break;
            case 4:
                objArr[0] = "second";
                break;
            case 5:
                objArr[0] = "substitutionContext";
                break;
            case 6:
                objArr[0] = "context";
                break;
            case 7:
            default:
                objArr[0] = "substitution";
                break;
            case 9:
            case 14:
                objArr[0] = "type";
                break;
            case 10:
            case 15:
                objArr[0] = "howThisTypeIsUsed";
                break;
            case 16:
            case 17:
            case 36:
                objArr[0] = "typeProjection";
                break;
            case 18:
            case 28:
                objArr[0] = "originalProjection";
                break;
            case 26:
                objArr[0] = "originalType";
                break;
            case 27:
                objArr[0] = "substituted";
                break;
            case 33:
                objArr[0] = "annotations";
                break;
            case 35:
            case 38:
                objArr[0] = "typeParameterVariance";
                break;
            case 39:
                objArr[0] = "projectionKind";
                break;
        }
        if (i == 1) {
            objArr[1] = "replaceWithNonApproximatingSubstitution";
        } else if (i == 2) {
            objArr[1] = "replaceWithContravariantApproximatingSubstitution";
        } else if (i == 8) {
            objArr[1] = "getSubstitution";
        } else if (i == 34) {
            objArr[1] = "filterOutUnsafeVariance";
        } else if (i != 37) {
            switch (i) {
                case 11:
                case 12:
                case 13:
                    objArr[1] = "safeSubstitute";
                    break;
                default:
                    switch (i) {
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                            objArr[1] = "unsafeSubstitute";
                            break;
                        default:
                            switch (i) {
                                case 29:
                                case 30:
                                case 31:
                                case 32:
                                    objArr[1] = "projectedTypeForConflictedTypeWithUnsafeVariance";
                                    break;
                                default:
                                    switch (i) {
                                        case 40:
                                        case 41:
                                        case 42:
                                            objArr[1] = "combine";
                                            break;
                                        default:
                                            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor";
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        } else {
            objArr[1] = "combine";
        }
        switch (i) {
            case 1:
            case 2:
            case 8:
            case 11:
            case 12:
            case 13:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 29:
            case 30:
            case 31:
            case 32:
            case 34:
            case 37:
            case 40:
            case 41:
            case 42:
                break;
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
            case 4:
                objArr[2] = "createChainedSubstitutor";
                break;
            case 5:
            case 6:
            default:
                objArr[2] = "create";
                break;
            case 7:
                objArr[2] = "<init>";
                break;
            case 9:
            case 10:
                objArr[2] = "safeSubstitute";
                break;
            case 14:
            case 15:
            case 16:
                objArr[2] = "substitute";
                break;
            case 17:
                objArr[2] = "substituteWithoutApproximation";
                break;
            case 18:
                objArr[2] = "unsafeSubstitute";
                break;
            case 26:
            case 27:
            case 28:
                objArr[2] = "projectedTypeForConflictedTypeWithUnsafeVariance";
                break;
            case 33:
                objArr[2] = "filterOutUnsafeVariance";
                break;
            case 35:
            case 36:
            case 38:
            case 39:
                objArr[2] = "combine";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i != 1 && i != 2 && i != 8 && i != 34 && i != 37) {
            switch (i) {
                case 11:
                case 12:
                case 13:
                    break;
                default:
                    switch (i) {
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                            break;
                        default:
                            switch (i) {
                                case 29:
                                case 30:
                                case 31:
                                case 32:
                                    break;
                                default:
                                    switch (i) {
                                        case 40:
                                        case 41:
                                        case 42:
                                            break;
                                        default:
                                            throw new IllegalArgumentException(str2);
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        }
        throw new IllegalStateException(str2);
    }

    public static fs7 b(fs7 fs7Var, fs7 fs7Var2) {
        if (fs7Var == null) {
            a(38);
            throw null;
        }
        if (fs7Var2 == null) {
            a(39);
            throw null;
        }
        fs7 fs7Var3 = fs7.z;
        if (fs7Var == fs7Var3) {
            if (fs7Var2 != null) {
                return fs7Var2;
            }
            a(40);
            throw null;
        }
        if (fs7Var2 == fs7Var3) {
            if (fs7Var != null) {
                return fs7Var;
            }
            a(41);
            throw null;
        }
        if (fs7Var == fs7Var2) {
            if (fs7Var2 != null) {
                return fs7Var2;
            }
            a(42);
            throw null;
        }
        throw new AssertionError("Variance conflict: type parameter variance '" + fs7Var + "' and projection kind '" + fs7Var2 + "' cannot be combined");
    }

    public static int c(fs7 fs7Var, fs7 fs7Var2) {
        fs7 fs7Var3 = fs7.B;
        fs7 fs7Var4 = fs7.A;
        if (fs7Var == fs7Var4 && fs7Var2 == fs7Var3) {
            return 3;
        }
        return (fs7Var == fs7Var3 && fs7Var2 == fs7Var4) ? 2 : 1;
    }

    public static ji7 d(vn3 vn3Var) {
        if (vn3Var == null) {
            a(6);
            throw null;
        }
        return new ji7(gh7.b.j(vn3Var.L(), vn3Var.z()));
    }

    public static ji7 e(hi7 hi7Var, hi7 hi7Var2) {
        if (hi7Var == null) {
            a(3);
            throw null;
        }
        if (hi7Var2 == null) {
            a(4);
            throw null;
        }
        if (hi7Var.e()) {
            hi7Var = hi7Var2;
        } else if (!hi7Var2.e()) {
            hi7Var = new ji1(hi7Var, hi7Var2);
        }
        return new ji7(hi7Var);
    }

    public static String g(Object obj) {
        try {
            return obj.toString();
        } catch (Throwable th) {
            if (vl8.A(th)) {
                throw th;
            }
            return "[Exception while computing toString(): " + th + "]";
        }
    }

    public final vn3 f(vn3 vn3Var, fs7 fs7Var) {
        if (vn3Var == null) {
            a(9);
            throw null;
        }
        if (this.a.e()) {
            return vn3Var;
        }
        try {
            vn3 vn3VarB = i(new xy6(vn3Var, fs7Var), null, 0).b();
            if (vn3VarB != null) {
                return vn3VarB;
            }
            a(12);
            throw null;
        } catch (ii7 e) {
            return au1.c(zt1.H, new String[]{e.getMessage()});
        }
    }

    public final vn3 h(vn3 vn3Var, fs7 fs7Var) throws ii7 {
        if (vn3Var == null) {
            a(14);
            throw null;
        }
        if (fs7Var == null) {
            a(15);
            throw null;
        }
        hi7 hi7Var = this.a;
        ei7 xy6Var = new xy6(hi7Var.f(vn3Var, fs7Var), fs7Var);
        if (!hi7Var.e()) {
            try {
                xy6Var = i(xy6Var, null, 0);
            } catch (ii7 unused) {
                xy6Var = null;
            }
        }
        if (hi7Var.a() || hi7Var.b()) {
            boolean zB = hi7Var.b();
            if (xy6Var == null) {
                xy6Var = null;
            } else if (!xy6Var.c()) {
                vn3 vn3VarB = xy6Var.b();
                vn3VarB.getClass();
                if (oi7.c(vn3VarB, qc.H, null)) {
                    fs7 fs7VarA = xy6Var.a();
                    fs7VarA.getClass();
                    if (fs7VarA == fs7.B) {
                        xy6Var = new xy6((vn3) t73.a(vn3VarB).b, fs7VarA);
                    } else if (zB) {
                        xy6Var = new xy6((vn3) t73.a(vn3VarB).a, fs7VarA);
                    } else {
                        gd0 gd0Var = new gd0();
                        ji7 ji7Var = new ji7(gd0Var);
                        if (!gd0Var.e()) {
                            try {
                                xy6Var = ji7Var.i(xy6Var, null, 0);
                            } catch (ii7 unused2) {
                                xy6Var = null;
                            }
                        }
                    }
                }
            }
        }
        if (xy6Var == null) {
            return null;
        }
        return xy6Var.b();
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01fe */
    /* JADX WARN: Code duplicated, block: B:105:0x0214 */
    /* JADX WARN: Code duplicated, block: B:107:0x021c */
    /* JADX WARN: Code duplicated, block: B:108:0x021f */
    /* JADX WARN: Code duplicated, block: B:110:0x0222 */
    /* JADX WARN: Code duplicated, block: B:111:0x0225 */
    /* JADX WARN: Code duplicated, block: B:114:0x022a */
    /* JADX WARN: Code duplicated, block: B:116:0x022e */
    /* JADX WARN: Code duplicated, block: B:119:0x0236 */
    /* JADX WARN: Code duplicated, block: B:120:0x0245 */
    /* JADX WARN: Code duplicated, block: B:125:0x0266 */
    /* JADX WARN: Code duplicated, block: B:127:0x028a */
    /* JADX WARN: Code duplicated, block: B:129:0x028d */
    /* JADX WARN: Code duplicated, block: B:132:0x0291 */
    /* JADX WARN: Code duplicated, block: B:134:0x0297 */
    /* JADX WARN: Code duplicated, block: B:140:0x02b0 */
    /* JADX WARN: Code duplicated, block: B:144:0x02be */
    /* JADX WARN: Code duplicated, block: B:159:0x02b1 */
    /* JADX WARN: Code duplicated, block: B:55:0x0130 */
    /* JADX WARN: Code duplicated, block: B:62:0x0141 */
    /* JADX WARN: Code duplicated, block: B:64:0x0151 */
    /* JADX WARN: Code duplicated, block: B:66:0x0157 */
    /* JADX WARN: Code duplicated, block: B:68:0x015a */
    /* JADX WARN: Code duplicated, block: B:70:0x0162 */
    /* JADX WARN: Code duplicated, block: B:74:0x017e */
    /* JADX WARN: Code duplicated, block: B:75:0x0181 */
    /* JADX WARN: Code duplicated, block: B:80:0x018b */
    /* JADX WARN: Code duplicated, block: B:83:0x0192 */
    /* JADX WARN: Code duplicated, block: B:84:0x0193 */
    /* JADX WARN: Code duplicated, block: B:85:0x0195 */
    /* JADX WARN: Code duplicated, block: B:86:0x019e */
    /* JADX WARN: Code duplicated, block: B:89:0x01b4 */
    /* JADX WARN: Code duplicated, block: B:91:0x01be */
    /* JADX WARN: Code duplicated, block: B:94:0x01c7 */
    /* JADX WARN: Code duplicated, block: B:96:0x01e8 */
    /* JADX WARN: Code duplicated, block: B:99:0x01f0 */
    /* JADX WARN: Multi-variable type inference failed */
    public final ei7 i(ei7 ei7Var, ai7 ai7Var, int i) throws ii7 {
        vn3 vn3VarB;
        fs7 fs7VarA;
        ln7 ln7VarD0;
        v0 v0Var;
        bq6 bq6Var;
        fs7 fs7Var;
        List parameters;
        List listZ;
        ArrayList arrayList;
        boolean z;
        vn3 vn3VarT;
        ai7 ai7Var2;
        ei7 ei7Var2;
        ei7 ei7VarI;
        int iY;
        char c;
        ji7 ji7Var;
        n43 n43Var;
        int iC;
        jc jcVarD0;
        uz0 uz0Var;
        vn3 vn3VarI;
        cd cdVarC;
        int iY2;
        ji7 ji7Var2 = this;
        vn3 vn3VarH = null;
        if (ei7Var == null) {
            a(18);
            throw null;
        }
        hi7 hi7Var = ji7Var2.a;
        if (i > 100) {
            jf4.f(g(ei7Var), "; substitution: ", g(hi7Var), "Recursion too deep. Most likely infinite loop while substituting ");
            return null;
        }
        if (!ei7Var.c()) {
            vn3 vn3VarB2 = ei7Var.b();
            if (vn3VarB2 instanceof ri7) {
                ri7 ri7Var = (ri7) vn3VarB2;
                ln7 ln7VarY = ri7Var.y();
                vn3 vn3VarJ = ri7Var.j();
                ei7 ei7VarI2 = ji7Var2.i(new xy6(ln7VarY, ei7Var.a()), ai7Var, i + 1);
                return ei7VarI2.c() ? ei7VarI2 : new xy6(sn2.D(ei7VarI2.b().d0(), ji7Var2.h(vn3VarJ, ei7Var.a())), ei7VarI2.a());
            }
            vn3VarB2.getClass();
            vn3VarB2.d0();
            if (!(vn3VarB2.d0() instanceof fm5)) {
                ei7 ei7VarD = hi7Var.d(vn3VarB2);
                if (ei7VarD == null) {
                    ei7VarD = null;
                } else if (vn3VarB2.getAnnotations().p(uy6.y)) {
                    eh7 eh7VarL = ei7VarD.b().L();
                    if (eh7VarL instanceof fo4) {
                        ei7 ei7Var3 = ((fo4) eh7VarL).a;
                        fs7 fs7VarA2 = ei7Var3.a();
                        if (c(ei7Var.a(), fs7VarA2) == 3) {
                            ei7VarD = new xy6(ei7Var3.b());
                        } else if (ai7Var != null && c(ai7Var.C(), fs7VarA2) == 3) {
                            ei7VarD = new xy6(ei7Var3.b());
                        }
                    }
                }
                fs7 fs7VarA3 = ei7Var.a();
                int i2 = 0;
                if (ei7VarD == null && (vn3VarB2.d0() instanceof ab2)) {
                    jc jcVarD1 = vn3VarB2.d0();
                    uz0 uz0Var2 = jcVarD1 instanceof uz0 ? (uz0) jcVarD1 : null;
                    if (!(uz0Var2 != null ? uz0Var2.q() : false)) {
                        ab2 ab2Var = (ab2) vn3VarB2.d0();
                        bq6 bq6Var2 = ab2Var.z;
                        bq6 bq6Var3 = ab2Var.y;
                        int i3 = i + 1;
                        ei7 ei7VarI3 = ji7Var2.i(new xy6(bq6Var3, fs7VarA3), ai7Var, i3);
                        ei7 ei7VarI4 = ji7Var2.i(new xy6(bq6Var2, fs7VarA3), ai7Var, i3);
                        fs7 fs7VarA4 = ei7VarI3.a();
                        if (ei7VarI3.b() != bq6Var3 || ei7VarI4.b() != bq6Var2) {
                            return new xy6(l70.k(bj2.b(ei7VarI3.b()), bj2.b(ei7VarI4.b())), fs7VarA4);
                        }
                    } else if (!gn3.F(vn3VarB2)) {
                        if (ei7VarD != null) {
                            iC = c(fs7VarA3, ei7VarD.a());
                            if (!(vn3VarB2.L() instanceof hd0)) {
                                iY2 = bv0.y(iC);
                                if (iY2 != 1) {
                                    return new xy6(vn3VarB2.L().g().p(), fs7.B);
                                }
                                if (iY2 == 2) {
                                    throw new ii7("Out-projection in in-position");
                                }
                            }
                            jcVarD0 = vn3VarB2.d0();
                            if (jcVarD0 instanceof uz0) {
                                uz0Var = (uz0) jcVarD0;
                            } else {
                                uz0Var = null;
                            }
                            if (uz0Var != null) {
                                uz0Var = null;
                            } else {
                                uz0Var = null;
                            }
                            if (ei7VarD.c()) {
                                return ei7VarD;
                            }
                            if (uz0Var != null) {
                                vn3VarI = uz0Var.m(ei7VarD.b());
                            } else {
                                vn3VarI = oi7.i(ei7VarD.b(), vn3VarB2.N());
                            }
                            if (!vn3VarB2.getAnnotations().isEmpty()) {
                                cdVarC = hi7Var.c(vn3VarB2.getAnnotations());
                                if (cdVarC != null) {
                                    a(33);
                                    throw null;
                                }
                                if (cdVarC.p(uy6.y)) {
                                    cdVarC = new w82(cdVarC, new c72(22));
                                }
                                vn3VarI = ml6.I(vn3VarI, new ed(new cd[]{vn3VarI.getAnnotations(), cdVarC}));
                            }
                            if (iC == 1) {
                                fs7VarA3 = b(fs7VarA3, ei7VarD.a());
                            }
                            return new xy6(vn3VarI, fs7VarA3);
                        }
                        vn3VarB = ei7Var.b();
                        fs7VarA = ei7Var.a();
                        if (!(vn3VarB.L().a() instanceof ai7)) {
                            ln7VarD0 = vn3VarB.d0();
                            if (ln7VarD0 instanceof v0) {
                                v0Var = (v0) ln7VarD0;
                            } else {
                                v0Var = null;
                            }
                            if (v0Var != null) {
                                bq6Var = v0Var.z;
                            } else {
                                bq6Var = null;
                            }
                            fs7Var = fs7.z;
                            if (bq6Var != null) {
                                if (hi7Var instanceof n43) {
                                    n43Var = (n43) hi7Var;
                                    if (n43Var.d) {
                                        ji7Var = new ji7(new n43(n43Var.b, n43Var.c, false));
                                    } else {
                                        ji7Var = ji7Var2;
                                    }
                                } else {
                                    ji7Var = ji7Var2;
                                }
                                vn3VarH = ji7Var.h(bq6Var, fs7Var);
                            }
                            parameters = vn3VarB.L().getParameters();
                            listZ = vn3VarB.z();
                            arrayList = new ArrayList(parameters.size());
                            z = false;
                            while (i2 < parameters.size()) {
                                ai7Var2 = (ai7) parameters.get(i2);
                                ei7Var2 = (ei7) listZ.get(i2);
                                ei7VarI = ji7Var2.i(ei7Var2, ai7Var2, i + 1);
                                iY = bv0.y(c(ai7Var2.C(), ei7VarI.a()));
                                if (iY != 0) {
                                    if (iY != 1) {
                                        c = 2;
                                        if (iY == 2) {
                                        }
                                    } else {
                                        c = 2;
                                    }
                                    ei7VarI = oi7.k(ai7Var2);
                                } else {
                                    c = 2;
                                    if (ai7Var2.C() != fs7Var) {
                                        ei7VarI = new xy6(ei7VarI.b(), fs7Var);
                                    }
                                }
                                if (ei7VarI != ei7Var2) {
                                    z = true;
                                }
                                arrayList.add(ei7VarI);
                                i2++;
                                ji7Var2 = this;
                            }
                            if (z) {
                                listZ = arrayList;
                            }
                            cd cdVarC2 = hi7Var.c(vn3VarB.getAnnotations());
                            listZ.getClass();
                            cdVarC2.getClass();
                            vn3VarT = bj2.t(vn3VarB, listZ, cdVarC2, 4);
                            if (vn3VarT instanceof bq6) {
                                vn3VarT = pb6.W((bq6) vn3VarT, (bq6) vn3VarH);
                            }
                            return new xy6(vn3VarT, fs7VarA);
                        }
                    }
                } else if (!gn3.F(vn3VarB2) && !a51.n(vn3VarB2)) {
                    if (ei7VarD != null) {
                        iC = c(fs7VarA3, ei7VarD.a());
                        if (!(vn3VarB2.L() instanceof hd0)) {
                            iY2 = bv0.y(iC);
                            if (iY2 != 1) {
                                return new xy6(vn3VarB2.L().g().p(), fs7.B);
                            }
                            if (iY2 == 2) {
                                throw new ii7("Out-projection in in-position");
                            }
                        }
                        jcVarD0 = vn3VarB2.d0();
                        if (jcVarD0 instanceof uz0) {
                            uz0Var = (uz0) jcVarD0;
                        } else {
                            uz0Var = null;
                        }
                        if (uz0Var != null || !uz0Var.q()) {
                            uz0Var = null;
                        }
                        if (ei7VarD.c()) {
                            return ei7VarD;
                        }
                        if (uz0Var != null) {
                            vn3VarI = uz0Var.m(ei7VarD.b());
                        } else {
                            vn3VarI = oi7.i(ei7VarD.b(), vn3VarB2.N());
                        }
                        if (!vn3VarB2.getAnnotations().isEmpty()) {
                            cdVarC = hi7Var.c(vn3VarB2.getAnnotations());
                            if (cdVarC != null) {
                                a(33);
                                throw null;
                            }
                            if (cdVarC.p(uy6.y)) {
                                cdVarC = new w82(cdVarC, new c72(22));
                            }
                            vn3VarI = ml6.I(vn3VarI, new ed(new cd[]{vn3VarI.getAnnotations(), cdVarC}));
                        }
                        if (iC == 1) {
                            fs7VarA3 = b(fs7VarA3, ei7VarD.a());
                        }
                        return new xy6(vn3VarI, fs7VarA3);
                    }
                    vn3VarB = ei7Var.b();
                    fs7VarA = ei7Var.a();
                    if (!(vn3VarB.L().a() instanceof ai7)) {
                        ln7VarD0 = vn3VarB.d0();
                        if (ln7VarD0 instanceof v0) {
                            v0Var = (v0) ln7VarD0;
                        } else {
                            v0Var = null;
                        }
                        if (v0Var != null) {
                            bq6Var = v0Var.z;
                        } else {
                            bq6Var = null;
                        }
                        fs7Var = fs7.z;
                        if (bq6Var != null) {
                            if (hi7Var instanceof n43) {
                                n43Var = (n43) hi7Var;
                                if (n43Var.d) {
                                    ji7Var = ji7Var2;
                                } else {
                                    ji7Var = new ji7(new n43(n43Var.b, n43Var.c, false));
                                }
                            } else {
                                ji7Var = ji7Var2;
                            }
                            vn3VarH = ji7Var.h(bq6Var, fs7Var);
                        }
                        parameters = vn3VarB.L().getParameters();
                        listZ = vn3VarB.z();
                        arrayList = new ArrayList(parameters.size());
                        z = false;
                        while (i2 < parameters.size()) {
                            ai7Var2 = (ai7) parameters.get(i2);
                            ei7Var2 = (ei7) listZ.get(i2);
                            ei7VarI = ji7Var2.i(ei7Var2, ai7Var2, i + 1);
                            iY = bv0.y(c(ai7Var2.C(), ei7VarI.a()));
                            if (iY != 0) {
                                if (iY != 1) {
                                    c = 2;
                                    if (iY == 2) {
                                    }
                                } else {
                                    c = 2;
                                }
                                ei7VarI = oi7.k(ai7Var2);
                            } else {
                                c = 2;
                                if (ai7Var2.C() != fs7Var && !ei7VarI.c()) {
                                    ei7VarI = new xy6(ei7VarI.b(), fs7Var);
                                }
                            }
                            if (ei7VarI != ei7Var2) {
                                z = true;
                            }
                            arrayList.add(ei7VarI);
                            i2++;
                            ji7Var2 = this;
                        }
                        if (z) {
                            listZ = arrayList;
                        }
                        cd cdVarC3 = hi7Var.c(vn3VarB.getAnnotations());
                        listZ.getClass();
                        cdVarC3.getClass();
                        vn3VarT = bj2.t(vn3VarB, listZ, cdVarC3, 4);
                        if ((vn3VarT instanceof bq6) && (vn3VarH instanceof bq6)) {
                            vn3VarT = pb6.W((bq6) vn3VarT, (bq6) vn3VarH);
                        }
                        return new xy6(vn3VarT, fs7VarA);
                    }
                }
            }
        }
        return ei7Var;
    }
}
