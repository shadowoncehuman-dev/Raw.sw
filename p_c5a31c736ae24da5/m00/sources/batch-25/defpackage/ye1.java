package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class ye1 {
    public static final /* synthetic */ int a = 0;

    static {
        new nf2("kotlin.jvm.JvmName");
    }

    public static /* synthetic */ void a(int i) {
        String str;
        int i2;
        switch (i) {
            case 4:
            case 7:
            case 9:
            case 10:
            case 12:
            case 22:
            case 40:
            case 42:
            case 43:
            case 47:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 59:
            case 61:
            case 62:
            case 64:
            case 71:
            case 75:
            case 82:
            case 83:
            case 85:
            case 88:
            case 93:
            case 95:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i) {
            case 4:
            case 7:
            case 9:
            case 10:
            case 12:
            case 22:
            case 40:
            case 42:
            case 43:
            case 47:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 59:
            case 61:
            case 62:
            case 64:
            case 71:
            case 75:
            case 82:
            case 83:
            case 85:
            case 88:
            case 93:
            case 95:
                i2 = 2;
                break;
            default:
                i2 = 3;
                break;
        }
        Object[] objArr = new Object[i2];
        switch (i) {
            case 1:
            case 2:
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
            case 5:
            case 6:
            case 8:
            case 11:
            case 13:
            case 14:
            case 15:
            case 21:
            case 23:
            case 24:
            case 34:
            case 35:
            case 36:
            case 57:
            case 58:
            case 60:
            case 63:
            case 81:
            case 94:
                objArr[0] = "descriptor";
                break;
            case 4:
            case 7:
            case 9:
            case 10:
            case 12:
            case 22:
            case 40:
            case 42:
            case 43:
            case 47:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 59:
            case 61:
            case 62:
            case 64:
            case 71:
            case 75:
            case 82:
            case 83:
            case 85:
            case 88:
            case 93:
            case 95:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorUtils";
                break;
            case 16:
                objArr[0] = "first";
                break;
            case 17:
                objArr[0] = "second";
                break;
            case 18:
            case 19:
                objArr[0] = "aClass";
                break;
            case 20:
                objArr[0] = "kotlinType";
                break;
            case 25:
                objArr[0] = "declarationDescriptor";
                break;
            case 26:
            case 28:
                objArr[0] = "subClass";
                break;
            case 27:
            case 29:
            case 33:
                objArr[0] = "superClass";
                break;
            case 30:
            case 32:
            case 45:
            case 66:
                objArr[0] = "type";
                break;
            case 31:
                objArr[0] = "other";
                break;
            case 37:
                objArr[0] = "classKind";
                break;
            case 38:
            case 39:
            case 41:
            case 44:
            case 48:
            case 54:
            case 67:
            case 68:
            case 69:
            case 76:
            case 77:
                objArr[0] = "classDescriptor";
                break;
            case 46:
                objArr[0] = "typeConstructor";
                break;
            case 55:
                objArr[0] = "innerClassName";
                break;
            case 56:
                objArr[0] = "location";
                break;
            case 65:
                objArr[0] = "variable";
                break;
            case 70:
                objArr[0] = "f";
                break;
            case 72:
                objArr[0] = "current";
                break;
            case 73:
                objArr[0] = "result";
                break;
            case 74:
                objArr[0] = "memberDescriptor";
                break;
            case 78:
            case 79:
            case 80:
                objArr[0] = "annotated";
                break;
            case 84:
            case 86:
            case 89:
            case 91:
                objArr[0] = "scope";
                break;
            case 87:
            case 90:
            case 92:
                objArr[0] = "name";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i) {
            case 4:
                objArr[1] = "getFqNameSafe";
                break;
            case 7:
                objArr[1] = "getFqNameUnsafe";
                break;
            case 9:
            case 10:
                objArr[1] = "getFqNameFromTopLevelClass";
                break;
            case 12:
                objArr[1] = "getClassIdForNonLocalClass";
                break;
            case 22:
                objArr[1] = "getContainingModule";
                break;
            case 40:
                objArr[1] = "getSuperclassDescriptors";
                break;
            case 42:
            case 43:
                objArr[1] = "getSuperClassType";
                break;
            case 47:
                objArr[1] = "getClassDescriptorForTypeConstructor";
                break;
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
                objArr[1] = "getDefaultConstructorVisibility";
                break;
            case 59:
                objArr[1] = "unwrapFakeOverride";
                break;
            case 61:
            case 62:
                objArr[1] = "unwrapSubstitutionOverride";
                break;
            case 64:
                objArr[1] = "unwrapFakeOverrideToAnyDeclaration";
                break;
            case 71:
                objArr[1] = "getAllOverriddenDescriptors";
                break;
            case 75:
                objArr[1] = "getAllOverriddenDeclarations";
                break;
            case 82:
            case 83:
                objArr[1] = "getContainingSourceFile";
                break;
            case 85:
                objArr[1] = "getAllDescriptors";
                break;
            case 88:
                objArr[1] = "getFunctionByName";
                break;
            case 93:
                objArr[1] = "getPropertyByName";
                break;
            case 95:
                objArr[1] = "getDirectMember";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorUtils";
                break;
        }
        switch (i) {
            case 1:
                objArr[2] = "isLocal";
                break;
            case 2:
                objArr[2] = "getFqName";
                break;
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                objArr[2] = "getFqNameSafe";
                break;
            case 4:
            case 7:
            case 9:
            case 10:
            case 12:
            case 22:
            case 40:
            case 42:
            case 43:
            case 47:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 59:
            case 61:
            case 62:
            case 64:
            case 71:
            case 75:
            case 82:
            case 83:
            case 85:
            case 88:
            case 93:
            case 95:
                break;
            case 5:
                objArr[2] = "getFqNameSafeIfPossible";
                break;
            case 6:
                objArr[2] = "getFqNameUnsafe";
                break;
            case 8:
                objArr[2] = "getFqNameFromTopLevelClass";
                break;
            case 11:
                objArr[2] = "getClassIdForNonLocalClass";
                break;
            case 13:
                objArr[2] = "isExtension";
                break;
            case 14:
                objArr[2] = "isOverride";
                break;
            case 15:
                objArr[2] = "isStaticDeclaration";
                break;
            case 16:
            case 17:
                objArr[2] = "areInSameModule";
                break;
            case 18:
            case 19:
                objArr[2] = "getParentOfType";
                break;
            case 20:
            case 23:
                objArr[2] = "getContainingModuleOrNull";
                break;
            case 21:
                objArr[2] = "getContainingModule";
                break;
            case 24:
                objArr[2] = "getContainingClass";
                break;
            case 25:
                objArr[2] = "isAncestor";
                break;
            case 26:
            case 27:
                objArr[2] = "isDirectSubclass";
                break;
            case 28:
            case 29:
                objArr[2] = "isSubclass";
                break;
            case 30:
            case 31:
                objArr[2] = "isSameClass";
                break;
            case 32:
            case 33:
                objArr[2] = "isSubtypeOfClass";
                break;
            case 34:
                objArr[2] = "isAnonymousObject";
                break;
            case 35:
                objArr[2] = "isAnonymousFunction";
                break;
            case 36:
                objArr[2] = "isEnumEntry";
                break;
            case 37:
                objArr[2] = "isKindOf";
                break;
            case 38:
                objArr[2] = "hasAbstractMembers";
                break;
            case 39:
                objArr[2] = "getSuperclassDescriptors";
                break;
            case 41:
                objArr[2] = "getSuperClassType";
                break;
            case 44:
                objArr[2] = "getSuperClassDescriptor";
                break;
            case 45:
                objArr[2] = "getClassDescriptorForType";
                break;
            case 46:
                objArr[2] = "getClassDescriptorForTypeConstructor";
                break;
            case 48:
                objArr[2] = "getDefaultConstructorVisibility";
                break;
            case 54:
            case 55:
            case 56:
                objArr[2] = "getInnerClassByName";
                break;
            case 57:
                objArr[2] = "isStaticNestedClass";
                break;
            case 58:
                objArr[2] = "unwrapFakeOverride";
                break;
            case 60:
                objArr[2] = "unwrapSubstitutionOverride";
                break;
            case 63:
                objArr[2] = "unwrapFakeOverrideToAnyDeclaration";
                break;
            case 65:
            case 66:
                objArr[2] = "shouldRecordInitializerForProperty";
                break;
            case 67:
                objArr[2] = "classCanHaveAbstractFakeOverride";
                break;
            case 68:
                objArr[2] = "classCanHaveAbstractDeclaration";
                break;
            case 69:
                objArr[2] = "classCanHaveOpenMembers";
                break;
            case 70:
                objArr[2] = "getAllOverriddenDescriptors";
                break;
            case 72:
            case 73:
                objArr[2] = "collectAllOverriddenDescriptors";
                break;
            case 74:
                objArr[2] = "getAllOverriddenDeclarations";
                break;
            case 76:
                objArr[2] = "isSingletonOrAnonymousObject";
                break;
            case 77:
                objArr[2] = "canHaveDeclaredConstructors";
                break;
            case 78:
                objArr[2] = "getJvmName";
                break;
            case 79:
                objArr[2] = "findJvmNameAnnotation";
                break;
            case 80:
                objArr[2] = "hasJvmNameAnnotation";
                break;
            case 81:
                objArr[2] = "getContainingSourceFile";
                break;
            case 84:
                objArr[2] = "getAllDescriptors";
                break;
            case 86:
            case 87:
                objArr[2] = "getFunctionByName";
                break;
            case 89:
            case 90:
                objArr[2] = "getFunctionByNameOrNull";
                break;
            case 91:
            case 92:
                objArr[2] = "getPropertyByName";
                break;
            case 94:
                objArr[2] = "getDirectMember";
                break;
            default:
                objArr[2] = "getDispatchReceiverParameterIfNeeded";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i) {
            case 4:
            case 7:
            case 9:
            case 10:
            case 12:
            case 22:
            case 40:
            case 42:
            case 43:
            case 47:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 59:
            case 61:
            case 62:
            case 64:
            case 71:
            case 75:
            case 82:
            case 83:
            case 85:
            case 88:
            case 93:
            case 95:
                throw new IllegalStateException(str2);
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    public static void b(db0 db0Var, LinkedHashSet linkedHashSet) {
        if (db0Var == null) {
            a(72);
            throw null;
        }
        if (linkedHashSet.contains(db0Var)) {
            return;
        }
        Iterator it = db0Var.a().i().iterator();
        while (it.hasNext()) {
            db0 db0VarA = ((db0) it.next()).a();
            b(db0VarA, linkedHashSet);
            linkedHashSet.add(db0VarA);
        }
    }

    public static if4 c(vn3 vn3Var) {
        if (vn3Var == null) {
            a(45);
            throw null;
        }
        eh7 eh7VarL = vn3Var.L();
        if (eh7VarL == null) {
            a(46);
            throw null;
        }
        if4 if4Var = (if4) eh7VarL.a();
        if (if4Var != null) {
            return if4Var;
        }
        a(47);
        throw null;
    }

    public static nf4 d(f51 f51Var) {
        if (f51Var == null) {
            a(21);
            throw null;
        }
        nf4 nf4VarE = e(f51Var);
        if (nf4VarE != null) {
            return nf4VarE;
        }
        a(22);
        throw null;
    }

    public static nf4 e(f51 f51Var) {
        if (f51Var == null) {
            a(23);
            throw null;
        }
        while (f51Var != null) {
            if (f51Var instanceof nf4) {
                return (nf4) f51Var;
            }
            if (f51Var instanceof yp3) {
                return ((yp3) f51Var).A;
            }
            f51Var = f51Var.h();
        }
        return null;
    }

    public static to4 f(f51 f51Var) {
        to4 to4Var = to4.I;
        if (f51Var == null) {
            a(81);
            throw null;
        }
        if (f51Var instanceof yd5) {
            f51Var = ((yd5) f51Var).j1();
        }
        if (f51Var instanceof h51) {
            ((h51) f51Var).e().getClass();
        }
        return to4Var;
    }

    public static of2 g(f51 f51Var) {
        if (f51Var != null) {
            nf2 nf2VarH = h(f51Var);
            return nf2VarH != null ? nf2VarH.a : g(f51Var.h()).a(f51Var.getName());
        }
        a(2);
        throw null;
    }

    public static nf2 h(f51 f51Var) {
        if (f51Var == null) {
            a(5);
            throw null;
        }
        if ((f51Var instanceof nf4) || au1.f(f51Var)) {
            return nf2.c;
        }
        if (f51Var instanceof yp3) {
            return ((yp3) f51Var).B;
        }
        if (f51Var instanceof oz4) {
            return ((pz4) ((oz4) f51Var)).C;
        }
        return null;
    }

    public static f51 i(f51 f51Var, Class cls, boolean z) {
        if (f51Var == null) {
            return null;
        }
        if (z) {
            f51Var = f51Var.h();
        }
        while (f51Var != null) {
            if (cls.isInstance(f51Var)) {
                return f51Var;
            }
            f51Var = f51Var.h();
        }
        return null;
    }

    public static if4 j(if4 if4Var) {
        if (if4Var == null) {
            a(44);
            throw null;
        }
        Iterator it = if4Var.o().b().iterator();
        while (it.hasNext()) {
            if4 if4VarC = c((vn3) it.next());
            if (if4VarC.q() != wh0.y) {
                return if4VarC;
            }
        }
        return null;
    }

    public static boolean k(f51 f51Var) {
        return m(f51Var, wh0.x) && f51Var.getName().equals(cu6.a);
    }

    public static boolean l(f51 f51Var) {
        return m(f51Var, wh0.C) && ((if4) f51Var).o0();
    }

    public static boolean m(f51 f51Var, wh0 wh0Var) {
        return (f51Var instanceof if4) && ((if4) f51Var).q() == wh0Var;
    }

    public static boolean n(f51 f51Var) {
        if (f51Var == null) {
            a(1);
            throw null;
        }
        while (f51Var != null) {
            if (k(f51Var) || ((f51Var instanceof k51) && ((k51) f51Var).getVisibility() == cf1.f)) {
                return true;
            }
            f51Var = f51Var.h();
        }
        return false;
    }

    public static boolean o(vn3 vn3Var, f51 f51Var) {
        if (vn3Var == null) {
            a(30);
            throw null;
        }
        if (f51Var == null) {
            a(31);
            throw null;
        }
        li0 li0VarA = vn3Var.L().a();
        if (li0VarA == null) {
            return false;
        }
        f51 f51VarA = li0VarA.a();
        return (f51VarA instanceof li0) && (f51Var instanceof li0) && ((li0) f51Var).o().equals(((li0) f51VarA).o());
    }

    public static boolean p(f51 f51Var) {
        return (m(f51Var, wh0.x) || m(f51Var, wh0.y)) && ((if4) f51Var).p() == ze4.z;
    }

    public static boolean q(vn3 vn3Var, f51 f51Var) {
        if (vn3Var == null) {
            a(32);
            throw null;
        }
        if (f51Var == null) {
            a(33);
            throw null;
        }
        if (o(vn3Var, f51Var)) {
            return true;
        }
        Iterator it = vn3Var.L().b().iterator();
        while (it.hasNext()) {
            if (q((vn3) it.next(), f51Var)) {
                return true;
            }
        }
        return false;
    }

    public static boolean r(f51 f51Var) {
        return f51Var != null && (f51Var.h() instanceof oz4);
    }

    public static fb0 s(fb0 fb0Var) {
        if (fb0Var == null) {
            a(58);
            throw null;
        }
        while (fb0Var.k() == 2) {
            Collection collectionI = fb0Var.i();
            if (collectionI.isEmpty()) {
                p70.r(fb0Var, "Fake override should have at least one overridden descriptor: ");
                return null;
            }
            fb0Var = (fb0) collectionI.iterator().next();
        }
        return fb0Var;
    }
}
