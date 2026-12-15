package defpackage;

import io.sentry.a2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.ServiceLoader;
import kotlin.jvm.functions.Function1;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class xy4 {
    public static final List b = gl0.b1(ServiceLoader.load(w02.class, w02.class.getClassLoader()));
    public static final xy4 c;
    public static final ra4 d;
    public final wn3 a;

    static {
        ra4 ra4Var = new ra4(2);
        d = ra4Var;
        c = new xy4(ra4Var);
    }

    public xy4(wn3 wn3Var) {
        if (wn3Var != null) {
            this.a = wn3Var;
        } else {
            a(5);
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x01a5 */
    /* JADX WARN: Code duplicated, block: B:17:0x0035 */
    public static /* synthetic */ void a(int i) {
        String str;
        int i2;
        if (i != 11 && i != 12 && i != 16 && i != 21 && i != 93 && i != 96 && i != 101 && i != 42 && i != 43) {
            switch (i) {
                default:
                    switch (i) {
                        default:
                            switch (i) {
                                default:
                                    switch (i) {
                                        case 88:
                                        case 89:
                                        case 90:
                                            break;
                                        default:
                                            str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                                            break;
                                    }
                                case 78:
                                case 79:
                                case 80:
                                case 81:
                                case 82:
                                    str = "@NotNull method %s.%s must not return null";
                                    break;
                            }
                        case 30:
                        case 31:
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                            str = "@NotNull method %s.%s must not return null";
                            break;
                    }
                case 24:
                case 25:
                case 26:
                case 27:
                    str = "@NotNull method %s.%s must not return null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i != 11 && i != 12 && i != 16 && i != 21 && i != 93 && i != 96 && i != 101 && i != 42 && i != 43) {
            switch (i) {
                case 24:
                case 25:
                case 26:
                case 27:
                    i2 = 2;
                    break;
                default:
                    switch (i) {
                        case 30:
                        case 31:
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                            i2 = 2;
                            break;
                        default:
                            switch (i) {
                                case 78:
                                case 79:
                                case 80:
                                case 81:
                                case 82:
                                    i2 = 2;
                                    break;
                                default:
                                    switch (i) {
                                        case 88:
                                        case 89:
                                        case 90:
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
            case 7:
                objArr[0] = "kotlinTypePreparator";
                break;
            case 2:
                objArr[0] = "customSubtype";
                break;
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
            case 6:
            default:
                objArr[0] = "kotlinTypeRefiner";
                break;
            case 4:
                objArr[0] = "equalityAxioms";
                break;
            case 5:
                objArr[0] = "axioms";
                break;
            case 8:
            case 9:
                objArr[0] = "candidateSet";
                break;
            case 10:
                objArr[0] = "transformFirst";
                break;
            case 11:
            case 12:
            case 16:
            case 21:
            case 24:
            case 25:
            case 26:
            case 27:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 42:
            case 43:
            case 78:
            case 79:
            case 80:
            case 81:
            case 82:
            case 88:
            case 89:
            case 90:
            case 93:
            case 96:
            case 101:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil";
                break;
            case 13:
                objArr[0] = "f";
                break;
            case 14:
                objArr[0] = "g";
                break;
            case 15:
            case 17:
                objArr[0] = "descriptor";
                break;
            case 18:
                objArr[0] = "result";
                break;
            case 19:
            case 22:
            case 28:
            case 38:
                objArr[0] = "superDescriptor";
                break;
            case 20:
            case 23:
            case 29:
            case 39:
                objArr[0] = "subDescriptor";
                break;
            case 40:
                objArr[0] = "firstParameters";
                break;
            case 41:
                objArr[0] = "secondParameters";
                break;
            case 44:
                objArr[0] = "typeInSuper";
                break;
            case 45:
                objArr[0] = "typeInSub";
                break;
            case 46:
            case 49:
            case 75:
                objArr[0] = "typeCheckerState";
                break;
            case 47:
                objArr[0] = "superTypeParameter";
                break;
            case 48:
                objArr[0] = "subTypeParameter";
                break;
            case 50:
                objArr[0] = "name";
                break;
            case 51:
                objArr[0] = "membersFromSupertypes";
                break;
            case 52:
                objArr[0] = "membersFromCurrent";
                break;
            case 53:
            case 59:
            case 62:
            case 84:
            case 87:
            case 94:
                objArr[0] = "current";
                break;
            case 54:
            case 60:
            case 64:
            case 85:
            case 104:
                objArr[0] = "strategy";
                break;
            case 55:
                objArr[0] = "overriding";
                break;
            case 56:
                objArr[0] = "fromSuper";
                break;
            case 57:
                objArr[0] = "fromCurrent";
                break;
            case 58:
                objArr[0] = "descriptorsFromSuper";
                break;
            case 61:
            case 63:
                objArr[0] = "notOverridden";
                break;
            case 65:
            case 67:
            case 71:
                objArr[0] = "a";
                break;
            case 66:
            case 68:
            case 73:
                objArr[0] = "b";
                break;
            case 69:
                objArr[0] = "candidate";
                break;
            case 70:
            case 86:
            case 91:
            case 107:
                objArr[0] = "descriptors";
                break;
            case 72:
                objArr[0] = "aReturnType";
                break;
            case 74:
                objArr[0] = "bReturnType";
                break;
            case 76:
            case 83:
                objArr[0] = "overridables";
                break;
            case 77:
            case 99:
                objArr[0] = "descriptorByHandle";
                break;
            case 92:
                objArr[0] = "classModality";
                break;
            case 95:
                objArr[0] = "toFilter";
                break;
            case 97:
            case 102:
                objArr[0] = "overrider";
                break;
            case 98:
            case 103:
                objArr[0] = "extractFrom";
                break;
            case 100:
                objArr[0] = "onConflict";
                break;
            case 105:
            case 106:
                objArr[0] = "memberDescriptor";
                break;
        }
        if (i == 11 || i == 12) {
            objArr[1] = "filterOverrides";
        } else if (i == 16) {
            objArr[1] = "getOverriddenDeclarations";
        } else if (i == 21) {
            objArr[1] = "isOverridableBy";
        } else if (i == 93) {
            objArr[1] = "getMinimalModality";
        } else if (i == 96) {
            objArr[1] = "filterVisibleFakeOverrides";
        } else if (i == 101) {
            objArr[1] = "extractMembersOverridableInBothWays";
        } else if (i != 42 && i != 43) {
            switch (i) {
                case 24:
                case 25:
                case 26:
                case 27:
                    objArr[1] = "isOverridableBy";
                    break;
                default:
                    switch (i) {
                        case 30:
                        case 31:
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                            objArr[1] = "isOverridableByWithoutExternalConditions";
                            break;
                        default:
                            switch (i) {
                                case 78:
                                case 79:
                                case 80:
                                case 81:
                                case 82:
                                    objArr[1] = "selectMostSpecificMember";
                                    break;
                                default:
                                    switch (i) {
                                        case 88:
                                        case 89:
                                        case 90:
                                            objArr[1] = "determineModalityForFakeOverride";
                                            break;
                                        default:
                                            objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil";
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        } else {
            objArr[1] = "createTypeCheckerState";
        }
        switch (i) {
            case 1:
            case 2:
                objArr[2] = "createWithTypePreparatorAndCustomSubtype";
                break;
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
            case 4:
                objArr[2] = "create";
                break;
            case 5:
            case 6:
            case 7:
                objArr[2] = "<init>";
                break;
            case 8:
                objArr[2] = "filterOutOverridden";
                break;
            case 9:
            case 10:
                objArr[2] = "filterOverrides";
                break;
            case 11:
            case 12:
            case 16:
            case 21:
            case 24:
            case 25:
            case 26:
            case 27:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 42:
            case 43:
            case 78:
            case 79:
            case 80:
            case 81:
            case 82:
            case 88:
            case 89:
            case 90:
            case 93:
            case 96:
            case 101:
                break;
            case 13:
            case 14:
                objArr[2] = "overrides";
                break;
            case 15:
                objArr[2] = "getOverriddenDeclarations";
                break;
            case 17:
            case 18:
                objArr[2] = "collectOverriddenDeclarations";
                break;
            case 19:
            case 20:
            case 22:
            case 23:
                objArr[2] = "isOverridableBy";
                break;
            case 28:
            case 29:
                objArr[2] = "isOverridableByWithoutExternalConditions";
                break;
            case 38:
            case 39:
                objArr[2] = "getBasicOverridabilityProblem";
                break;
            case 40:
            case 41:
                objArr[2] = "createTypeCheckerState";
                break;
            case 44:
            case 45:
            case 46:
                objArr[2] = "areTypesEquivalent";
                break;
            case 47:
            case 48:
            case 49:
                objArr[2] = "areTypeParametersEquivalent";
                break;
            case 50:
            case 51:
            case 52:
            case 53:
            case 54:
                objArr[2] = "generateOverridesInFunctionGroup";
                break;
            case 55:
            case 56:
                objArr[2] = "isVisibleForOverride";
                break;
            case 57:
            case 58:
            case 59:
            case 60:
                objArr[2] = "extractAndBindOverridesForMember";
                break;
            case 61:
                objArr[2] = "allHasSameContainingDeclaration";
                break;
            case 62:
            case 63:
            case 64:
                objArr[2] = "createAndBindFakeOverrides";
                break;
            case 65:
            case 66:
                objArr[2] = "isMoreSpecific";
                break;
            case 67:
            case 68:
                objArr[2] = "isVisibilityMoreSpecific";
                break;
            case 69:
            case 70:
                objArr[2] = "isMoreSpecificThenAllOf";
                break;
            case 71:
            case 72:
            case 73:
            case 74:
            case 75:
                objArr[2] = "isReturnTypeMoreSpecific";
                break;
            case 76:
            case 77:
                objArr[2] = "selectMostSpecificMember";
                break;
            case 83:
            case 84:
            case 85:
                objArr[2] = "createAndBindFakeOverride";
                break;
            case 86:
            case 87:
                objArr[2] = "determineModalityForFakeOverride";
                break;
            case 91:
            case 92:
                objArr[2] = "getMinimalModality";
                break;
            case 94:
            case 95:
                objArr[2] = "filterVisibleFakeOverrides";
                break;
            case 97:
            case 98:
            case 99:
            case 100:
            case 102:
            case 103:
            case 104:
                objArr[2] = "extractMembersOverridableInBothWays";
                break;
            case 105:
                objArr[2] = "resolveUnknownVisibilityForMember";
                break;
            case 106:
                objArr[2] = "computeVisibilityToInherit";
                break;
            case 107:
                objArr[2] = "findMaxVisibility";
                break;
            default:
                objArr[2] = "createWithTypeRefiner";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i != 11 && i != 12 && i != 16 && i != 21 && i != 93 && i != 96 && i != 101 && i != 42 && i != 43) {
            switch (i) {
                case 24:
                case 25:
                case 26:
                case 27:
                    break;
                default:
                    switch (i) {
                        case 30:
                        case 31:
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                            break;
                        default:
                            switch (i) {
                                case 78:
                                case 79:
                                case 80:
                                case 81:
                                case 82:
                                    break;
                                default:
                                    switch (i) {
                                        case 88:
                                        case 89:
                                        case 90:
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

    public static boolean b(vn3 vn3Var, vn3 vn3Var2, ch7 ch7Var) {
        if (vn3Var == null) {
            a(44);
            throw null;
        }
        if (vn3Var2 == null) {
            a(45);
            throw null;
        }
        if (a51.n(vn3Var) && a51.n(vn3Var2)) {
            return true;
        }
        return s9.M(ch7Var, vn3Var.d0(), vn3Var2.d0());
    }

    public static void c(fb0 fb0Var, LinkedHashSet linkedHashSet) {
        if (fb0Var == null) {
            a(17);
            throw null;
        }
        if (fb0Var.k() != 2) {
            linkedHashSet.add(fb0Var);
        } else {
            if (fb0Var.i().isEmpty()) {
                p70.r(fb0Var, "No overridden descriptors found for (fake override) ");
                return;
            }
            Iterator it = fb0Var.i().iterator();
            while (it.hasNext()) {
                c((fb0) it.next(), linkedHashSet);
            }
        }
    }

    public static ArrayList d(db0 db0Var) {
        so3 so3VarU = db0Var.U();
        ArrayList arrayList = new ArrayList();
        if (so3VarU != null) {
            arrayList.add(so3VarU.getType());
        }
        Iterator it = db0Var.K().iterator();
        while (it.hasNext()) {
            arrayList.add(((bs7) it.next()).getType());
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0043 */
    public static void e(Collection collection, if4 if4Var, qj8 qj8Var) {
        ze4 ze4VarP;
        ze4 ze4Var;
        boolean z;
        if (collection == null) {
            a(83);
            throw null;
        }
        if (if4Var == null) {
            a(84);
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = collection.iterator();
        while (true) {
            boolean z2 = false;
            if (!it.hasNext()) {
                boolean zIsEmpty = arrayList.isEmpty();
                if (!zIsEmpty) {
                    collection = arrayList;
                }
                Iterator it2 = collection.iterator();
                boolean z3 = false;
                boolean z4 = false;
                while (true) {
                    if (!it2.hasNext()) {
                        boolean zA = if4Var.A();
                        ze4 ze4Var2 = ze4.B;
                        if (zA && if4Var.p() != ze4Var2 && if4Var.p() != ze4.z) {
                            z2 = true;
                        }
                        if (z3 && !z4) {
                            ze4Var = ze4.A;
                            break;
                        }
                        if (z3 || !z4) {
                            HashSet<fb0> hashSet = new HashSet();
                            for (fb0 fb0Var : collection) {
                                if (fb0Var == null) {
                                    a(15);
                                    throw null;
                                }
                                LinkedHashSet linkedHashSet = new LinkedHashSet();
                                c(fb0Var, linkedHashSet);
                                hashSet.addAll(linkedHashSet);
                            }
                            if (!hashSet.isEmpty()) {
                                f51 f51Var = (f51) hashSet.iterator().next();
                                int i = af1.a;
                                f51Var.getClass();
                                nf4 nf4VarD = ye1.d(f51Var);
                                nf4VarD.getClass();
                                if (nf4VarD.n0(x78.b) != null) {
                                    q80.b();
                                    return;
                                }
                            }
                            if (hashSet.size() > 1) {
                                LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                                for (Object obj : hashSet) {
                                    Iterator it3 = linkedHashSet2.iterator();
                                    while (true) {
                                        if (!it3.hasNext()) {
                                            linkedHashSet2.add(obj);
                                            break;
                                        }
                                        db0 db0Var = (db0) obj;
                                        db0 db0Var2 = (db0) it3.next();
                                        if (!q(db0Var, db0Var2)) {
                                            if (q(db0Var2, db0Var)) {
                                                break;
                                            }
                                        } else {
                                            it3.remove();
                                        }
                                    }
                                }
                                hashSet = linkedHashSet2;
                            }
                            ze4 ze4VarP2 = if4Var.p();
                            if (ze4VarP2 == null) {
                                a(92);
                                throw null;
                            }
                            ze4VarP = ze4Var2;
                            for (fb0 fb0Var2 : hashSet) {
                                ze4 ze4VarP3 = (z2 && fb0Var2.p() == ze4Var2) ? ze4VarP2 : fb0Var2.p();
                                if (ze4VarP3.compareTo(ze4VarP) < 0) {
                                    ze4VarP = ze4VarP3;
                                }
                            }
                        } else {
                            ze4VarP = z2 ? if4Var.p() : ze4Var2;
                            if (ze4VarP == null) {
                                a(90);
                                throw null;
                            }
                        }
                        ze4Var = ze4VarP;
                        break;
                    }
                    fb0 fb0Var3 = (fb0) it2.next();
                    int iOrdinal = fb0Var3.p().ordinal();
                    if (iOrdinal == 0) {
                        ze4Var = ze4.y;
                        break;
                    } else if (iOrdinal == 1) {
                        p70.r(fb0Var3, "Member cannot have SEALED modality: ");
                        return;
                    } else if (iOrdinal == 2) {
                        z3 = true;
                    } else if (iOrdinal == 3) {
                        z4 = true;
                    }
                }
                fb0 fb0VarX = ((fb0) s(collection, new c72(14))).X(if4Var, ze4Var, zIsEmpty ? cf1.h : cf1.g);
                qj8Var.A(fb0VarX, collection);
                qj8Var.a(fb0VarX);
                return;
            }
            Object next = it.next();
            fb0 fb0Var4 = (fb0) next;
            if (!cf1.e(fb0Var4.getVisibility())) {
                if (fb0Var4 == null) {
                    cf1.a(2);
                    throw null;
                }
                if (if4Var == null) {
                    cf1.a(3);
                    throw null;
                }
                z = cf1.c(cf1.l, fb0Var4, if4Var) == null;
            }
            if (z) {
                arrayList.add(next);
            }
        }
    }

    public static ArrayList g(Object obj, LinkedList linkedList, Function1 function1, Function1 function2) {
        if (obj == null) {
            a(97);
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(obj);
        db0 db0Var = (db0) function1.invoke(obj);
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            db0 db0Var2 = (db0) function1.invoke(next);
            if (obj == next) {
                it.remove();
            } else {
                int iJ = j(db0Var, db0Var2);
                if (iJ == 1) {
                    arrayList.add(next);
                    it.remove();
                } else if (iJ == 3) {
                    function2.invoke(next);
                    it.remove();
                }
            }
        }
        return arrayList;
    }

    public static wy4 i(db0 db0Var, db0 db0Var2) {
        boolean z;
        wy4 wy4VarC;
        if (db0Var == null) {
            a(38);
            throw null;
        }
        if (db0Var2 == null) {
            a(39);
            throw null;
        }
        boolean z2 = db0Var instanceof tk2;
        if ((z2 && !(db0Var2 instanceof tk2)) || (((z = db0Var instanceof rd5)) && !(db0Var2 instanceof rd5))) {
            return wy4.c("Member kind mismatch");
        }
        if (!z2 && !z) {
            c82.k(db0Var, "This type of CallableDescriptor cannot be checked for overridability: ");
            return null;
        }
        if (!db0Var.getName().equals(db0Var2.getName())) {
            return wy4.c("Name mismatch");
        }
        if ((db0Var.U() == null) != (db0Var2.U() == null)) {
            wy4VarC = wy4.c("Receiver presence mismatch");
        } else {
            wy4VarC = db0Var.K().size() != db0Var2.K().size() ? wy4.c("Value parameter number mismatch") : null;
        }
        if (wy4VarC != null) {
            return wy4VarC;
        }
        return null;
    }

    public static int j(db0 db0Var, db0 db0Var2) {
        xy4 xy4Var = c;
        int iB = xy4Var.l(db0Var2, db0Var, null).b();
        int iB2 = xy4Var.m(db0Var, db0Var2, null, false).b();
        if (iB == 1 && iB2 == 1) {
            return 1;
        }
        return (iB == 3 || iB2 == 3) ? 3 : 2;
    }

    public static boolean k(db0 db0Var, db0 db0Var2) {
        if (db0Var == null) {
            a(65);
            throw null;
        }
        if (db0Var2 == null) {
            a(66);
            throw null;
        }
        vn3 returnType = db0Var.getReturnType();
        vn3 returnType2 = db0Var2.getReturnType();
        if (p(db0Var, db0Var2)) {
            ch7 ch7VarF = c.f(db0Var.getTypeParameters(), db0Var2.getTypeParameters());
            if (db0Var instanceof tk2) {
                return o(db0Var, returnType, db0Var2, returnType2, ch7VarF);
            }
            if (!(db0Var instanceof rd5)) {
                a2.i(db0Var.getClass(), "Unexpected callable: ");
                return false;
            }
            rd5 rd5Var = (rd5) db0Var;
            rd5 rd5Var2 = (rd5) db0Var2;
            yd5 yd5VarC = rd5Var.c();
            yd5 yd5VarC2 = rd5Var2.c();
            if ((yd5VarC == null || yd5VarC2 == null) ? true : p(yd5VarC, yd5VarC2)) {
                if (rd5Var.T() && rd5Var2.T()) {
                    return s9.M(ch7VarF, returnType.d0(), returnType2.d0());
                }
                if ((rd5Var.T() || !rd5Var2.T()) && o(db0Var, returnType, db0Var2, returnType2, ch7VarF)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean o(db0 db0Var, vn3 vn3Var, db0 db0Var2, vn3 vn3Var2, ch7 ch7Var) {
        if (db0Var == null) {
            a(71);
            throw null;
        }
        if (vn3Var == null) {
            a(72);
            throw null;
        }
        if (db0Var2 == null) {
            a(73);
            throw null;
        }
        if (vn3Var2 == null) {
            a(74);
            throw null;
        }
        ln7 ln7VarD0 = vn3Var.d0();
        ln7 ln7VarD1 = vn3Var2.d0();
        if (ln7VarD0 == ln7VarD1) {
            return true;
        }
        if (ch7Var.b(ln7VarD0, ln7VarD1)) {
            return s9.J(ch7Var, ln7VarD0, ln7VarD1);
        }
        return false;
    }

    public static boolean p(db0 db0Var, db0 db0Var2) {
        if (db0Var == null) {
            a(67);
            throw null;
        }
        if (db0Var2 != null) {
            Integer numB = cf1.b(db0Var.getVisibility(), db0Var2.getVisibility());
            return numB == null || numB.intValue() >= 0;
        }
        a(68);
        throw null;
    }

    public static boolean q(db0 db0Var, db0 db0Var2) {
        o71 o71Var = o71.B;
        if (db0Var == null) {
            a(13);
            throw null;
        }
        if (db0Var2 == null) {
            a(14);
            throw null;
        }
        if (!db0Var.equals(db0Var2) && o71Var.k(db0Var.a(), db0Var2.a(), false)) {
            return true;
        }
        db0 db0VarA = db0Var2.a();
        int i = ye1.a;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ye1.b(db0Var.a(), linkedHashSet);
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            if (o71Var.k(db0VarA, (db0) it.next(), false)) {
                return true;
            }
        }
        return false;
    }

    public static void r(fb0 fb0Var, Function1 function1) {
        bf1 bf1Var;
        bf1 bf1VarF;
        bf1 bf1Var2;
        if (fb0Var == null) {
            a(105);
            throw null;
        }
        for (fb0 fb0Var2 : fb0Var.i()) {
            if (fb0Var2.getVisibility() == cf1.g) {
                r(fb0Var2, function1);
            }
        }
        if (fb0Var.getVisibility() != cf1.g) {
            return;
        }
        Collection<fb0> collectionI = fb0Var.i();
        if (collectionI == null) {
            a(107);
            throw null;
        }
        if (!collectionI.isEmpty()) {
            Iterator it = collectionI.iterator();
            loop3: while (true) {
                bf1Var = null;
                while (true) {
                    if (!it.hasNext()) {
                        break loop3;
                    }
                    bf1 visibility = ((fb0) it.next()).getVisibility();
                    if (bf1Var != null) {
                        Integer numB = cf1.b(visibility, bf1Var);
                        if (numB != null) {
                            if (numB.intValue() > 0) {
                            }
                        }
                    }
                    bf1Var = visibility;
                }
            }
            if (bf1Var == null) {
                bf1VarF = null;
                break;
            }
            Iterator it2 = collectionI.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    bf1VarF = bf1Var;
                    break;
                }
                Integer numB2 = cf1.b(bf1Var, ((fb0) it2.next()).getVisibility());
                if (numB2 == null || numB2.intValue() < 0) {
                    bf1VarF = null;
                    break;
                }
            }
        } else {
            bf1VarF = cf1.j;
        }
        if (bf1VarF == null) {
            bf1VarF = null;
            break;
        }
        if (fb0Var.k() == 2) {
            for (fb0 fb0Var3 : collectionI) {
                if (fb0Var3.p() != ze4.B && !fb0Var3.getVisibility().equals(bf1VarF)) {
                    bf1VarF = null;
                    break;
                }
            }
        } else {
            bf1VarF = cf1.f(bf1VarF.a.l());
        }
        if (bf1VarF == null) {
            if (function1 != null) {
                function1.invoke(fb0Var);
            }
            bf1Var2 = cf1.e;
        } else {
            bf1Var2 = bf1VarF;
        }
        if (fb0Var instanceof td5) {
            td5 td5Var = (td5) fb0Var;
            if (bf1Var2 == null) {
                td5.u0(20);
                throw null;
            }
            td5Var.H = bf1Var2;
            Iterator it3 = ((rd5) fb0Var).l().iterator();
            while (it3.hasNext()) {
                r((ld5) it3.next(), bf1VarF == null ? null : function1);
            }
            return;
        }
        if (fb0Var instanceof vk2) {
            vk2 vk2Var = (vk2) fb0Var;
            if (bf1Var2 != null) {
                vk2Var.J = bf1Var2;
                return;
            } else {
                vk2.u0(10);
                throw null;
            }
        }
        ld5 ld5Var = (ld5) fb0Var;
        ld5Var.I = bf1Var2;
        if (bf1Var2 != ld5Var.j1().getVisibility()) {
            ld5Var.C = false;
        }
    }

    public static Object s(Collection collection, Function1 function1) {
        Object next;
        vn3 returnType;
        if (collection.size() == 1) {
            Object objA0 = gl0.A0(collection);
            if (objA0 != null) {
                return objA0;
            }
            a(78);
            throw null;
        }
        ArrayList arrayList = new ArrayList(2);
        ArrayList arrayList2 = new ArrayList(il0.j0(collection, 10));
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList2.add(function1.invoke(it.next()));
        }
        Object objA1 = gl0.A0(collection);
        db0 db0Var = (db0) function1.invoke(objA1);
        for (Object obj : collection) {
            db0 db0Var2 = (db0) function1.invoke(obj);
            if (db0Var2 == null) {
                a(69);
                throw null;
            }
            Iterator it2 = arrayList2.iterator();
            do {
                if (!it2.hasNext()) {
                    arrayList.add(obj);
                    break;
                }
            } while (k(db0Var2, (db0) it2.next()));
            if (k(db0Var2, db0Var) && !k(db0Var, db0Var2)) {
                objA1 = obj;
            }
        }
        if (arrayList.isEmpty()) {
            if (objA1 != null) {
                return objA1;
            }
            a(79);
            throw null;
        }
        if (arrayList.size() == 1) {
            Object objA2 = gl0.A0(arrayList);
            if (objA2 != null) {
                return objA2;
            }
            a(80);
            throw null;
        }
        Iterator it3 = arrayList.iterator();
        do {
            if (!it3.hasNext()) {
                next = null;
                break;
            }
            next = it3.next();
            returnType = ((db0) function1.invoke(next)).getReturnType();
            returnType.getClass();
        } while (returnType.d0() instanceof ab2);
        if (next != null) {
            return next;
        }
        Object objA3 = gl0.A0(arrayList);
        if (objA3 != null) {
            return objA3;
        }
        a(82);
        throw null;
    }

    public final ch7 f(List list, List list2) {
        if (list == null) {
            a(40);
            throw null;
        }
        if (list2 == null) {
            a(41);
            throw null;
        }
        boolean zIsEmpty = list.isEmpty();
        wn3 wn3Var = this.a;
        if (zIsEmpty) {
            return new ba5(null, wn3Var).P0();
        }
        HashMap map = new HashMap();
        for (int i = 0; i < list.size(); i++) {
            map.put(((ai7) list.get(i)).o(), ((ai7) list2.get(i)).o());
        }
        return new ba5(map, wn3Var).P0();
    }

    public final void h(vi4 vi4Var, Collection collection, Collection collection2, if4 if4Var, qj8 qj8Var) {
        Integer numB;
        if (vi4Var == null) {
            a(50);
            throw null;
        }
        if (collection == null) {
            a(51);
            throw null;
        }
        if (collection2 == null) {
            a(52);
            throw null;
        }
        if (if4Var == null) {
            a(53);
            throw null;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(collection);
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            fb0 fb0Var = (fb0) it.next();
            if (fb0Var == null) {
                a(57);
                throw null;
            }
            ArrayList arrayList = new ArrayList(collection.size());
            int i = as6.z;
            as6 as6VarG = qx4.g();
            Iterator it2 = collection.iterator();
            while (it2.hasNext()) {
                fb0 fb0Var2 = (fb0) it2.next();
                int iB = l(fb0Var2, fb0Var, if4Var).b();
                boolean z = !cf1.e(fb0Var2.getVisibility()) && cf1.c(cf1.l, fb0Var2, fb0Var) == null;
                int iY = bv0.y(iB);
                if (iY == 0) {
                    if (z) {
                        as6VarG.add(fb0Var2);
                    }
                    arrayList.add(fb0Var2);
                } else if (iY == 2) {
                    if (z) {
                        qj8Var.g(fb0Var2, fb0Var);
                    }
                    arrayList.add(fb0Var2);
                }
            }
            qj8Var.A(fb0Var, as6VarG);
            linkedHashSet.removeAll(arrayList);
        }
        if (linkedHashSet.size() >= 2) {
            f51 f51VarH = ((fb0) linkedHashSet.iterator().next()).h();
            if (!linkedHashSet.isEmpty()) {
                Iterator it3 = linkedHashSet.iterator();
                while (it3.hasNext()) {
                    if (((fb0) it3.next()).h() != f51VarH) {
                        LinkedList<fb0> linkedList = new LinkedList(linkedHashSet);
                        while (!linkedList.isEmpty()) {
                            linkedList.isEmpty();
                            fb0 fb0Var3 = null;
                            for (fb0 fb0Var4 : linkedList) {
                                if (fb0Var3 == null || ((numB = cf1.b(fb0Var3.getVisibility(), fb0Var4.getVisibility())) != null && numB.intValue() < 0)) {
                                    fb0Var3 = fb0Var4;
                                }
                            }
                            fb0Var3.getClass();
                            e(g(fb0Var3, linkedList, new c72(15), new l4(qj8Var, 11, fb0Var3)), if4Var, qj8Var);
                        }
                        return;
                    }
                }
            }
        }
        Iterator it4 = linkedHashSet.iterator();
        while (it4.hasNext()) {
            e(Collections.singleton((fb0) it4.next()), if4Var, qj8Var);
        }
    }

    public final wy4 l(db0 db0Var, db0 db0Var2, if4 if4Var) {
        if (db0Var == null) {
            a(19);
            throw null;
        }
        if (db0Var2 != null) {
            return m(db0Var, db0Var2, if4Var, false);
        }
        a(20);
        throw null;
    }

    public final wy4 m(db0 db0Var, db0 db0Var2, if4 if4Var, boolean z) {
        if (db0Var == null) {
            a(22);
            throw null;
        }
        if (db0Var2 == null) {
            a(23);
            throw null;
        }
        wy4 wy4VarN = n(db0Var, db0Var2, z);
        boolean z2 = wy4VarN.b() == 1;
        List<w02> list = b;
        for (w02 w02Var : list) {
            if (w02Var.a() != 1 && (!z2 || w02Var.a() != 2)) {
                int iY = bv0.y(w02Var.b(db0Var, db0Var2, if4Var));
                if (iY == 0) {
                    z2 = true;
                } else if (iY == 1) {
                    return wy4.c("External condition");
                }
            }
        }
        if (!z2) {
            return wy4VarN;
        }
        for (w02 w02Var2 : list) {
            if (w02Var2.a() == 1) {
                int iY2 = bv0.y(w02Var2.b(db0Var, db0Var2, if4Var));
                if (iY2 == 0) {
                    a66.n(w02Var2.getClass().getName(), " condition. It's not supposed to end with success", "Contract violation in ");
                    return null;
                }
                if (iY2 == 1) {
                    return wy4.c("External condition");
                }
            }
        }
        wy4 wy4Var = wy4.c;
        if (wy4Var != null) {
            return wy4Var;
        }
        wy4.a(0);
        throw null;
    }

    public final wy4 n(db0 db0Var, db0 db0Var2, boolean z) {
        if (db0Var == null) {
            a(28);
            throw null;
        }
        if (db0Var2 == null) {
            a(29);
            throw null;
        }
        wy4 wy4VarI = i(db0Var, db0Var2);
        if (wy4VarI != null) {
            return wy4VarI;
        }
        ArrayList arrayListD = d(db0Var);
        ArrayList arrayListD2 = d(db0Var2);
        List typeParameters = db0Var.getTypeParameters();
        List typeParameters2 = db0Var2.getTypeParameters();
        if (typeParameters.size() != typeParameters2.size()) {
            for (int i = 0; i < arrayListD.size(); i++) {
                if (!xn3.a.a((vn3) arrayListD.get(i), (vn3) arrayListD2.get(i))) {
                    return wy4.c("Type parameter number mismatch");
                }
            }
            return new wy4(3, "Type parameter number mismatch");
        }
        ch7 ch7VarF = f(typeParameters, typeParameters2);
        for (int i2 = 0; i2 < typeParameters.size(); i2++) {
            ai7 ai7Var = (ai7) typeParameters.get(i2);
            ai7 ai7Var2 = (ai7) typeParameters2.get(i2);
            if (ai7Var == null) {
                a(47);
                throw null;
            }
            if (ai7Var2 == null) {
                a(48);
                throw null;
            }
            List<vn3> upperBounds = ai7Var.getUpperBounds();
            ArrayList arrayList = new ArrayList(ai7Var2.getUpperBounds());
            if (upperBounds.size() == arrayList.size()) {
                for (vn3 vn3Var : upperBounds) {
                    ListIterator listIterator = arrayList.listIterator();
                    do {
                        if (listIterator.hasNext()) {
                        }
                    } while (!b(vn3Var, (vn3) listIterator.next(), ch7VarF));
                    listIterator.remove();
                }
            }
            return wy4.c("Type parameter bounds mismatch");
        }
        for (int i3 = 0; i3 < arrayListD.size(); i3++) {
            if (!b((vn3) arrayListD.get(i3), (vn3) arrayListD2.get(i3), ch7VarF)) {
                return wy4.c("Value parameter type mismatch");
            }
        }
        if ((db0Var instanceof tk2) && (db0Var2 instanceof tk2) && ((tk2) db0Var).isSuspend() != ((tk2) db0Var2).isSuspend()) {
            return new wy4(3, "Incompatible suspendability");
        }
        if (z) {
            vn3 returnType = db0Var.getReturnType();
            vn3 returnType2 = db0Var2.getReturnType();
            if (returnType != null && returnType2 != null && (!a51.n(returnType2) || !a51.n(returnType))) {
                ln7 ln7VarD0 = returnType2.d0();
                ln7 ln7VarD1 = returnType.d0();
                if (!(ln7VarD0 == ln7VarD1 ? true : s9.J(ch7VarF, ln7VarD0, ln7VarD1))) {
                    return new wy4(3, "Return type mismatch");
                }
            }
        }
        wy4 wy4Var = wy4.c;
        if (wy4Var != null) {
            return wy4Var;
        }
        wy4.a(0);
        throw null;
    }
}
