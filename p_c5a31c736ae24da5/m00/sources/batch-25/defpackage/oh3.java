package defpackage;

import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class oh3 implements pj2 {
    public final /* synthetic */ int x;
    public final uh3 y;

    public oh3(uh3 uh3Var, rh3 rh3Var) {
        this.x = 7;
        this.y = uh3Var;
    }

    public final Object invoke() {
        if4 if4VarS;
        int i = this.x;
        fi3 fi3Var = fi3.x;
        fi3 fi3Var2 = fi3.y;
        uh3 uh3Var = this.y;
        switch (i) {
            case 0:
                return new rh3(uh3Var);
            case 1:
                return uh3Var.s(uh3Var.d().Z().I(), fi3Var);
            case 2:
                ja4 ja4VarL = uh3Var.d().L();
                ja4VarL.getClass();
                return uh3Var.s(ja4VarL, fi3Var);
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                return uh3Var.s(uh3Var.d().Z().I(), fi3Var2);
            case 4:
                ja4 ja4VarL2 = uh3Var.d().L();
                ja4VarL2.getClass();
                return uh3Var.s(ja4VarL2, fi3Var2);
            case 5:
                HashSet hashSet = uh3.A;
                uh0 uh0VarA = uh3Var.A();
                Class cls = uh3Var.y;
                gz5 gz5Var = ((ei3) ((rh3) uh3Var.z.getValue())).a;
                wj3 wj3Var = ei3.b[0];
                Object objInvoke = gz5Var.invoke();
                objInvoke.getClass();
                r76 r76Var = (r76) objInvoke;
                df1 df1Var = r76Var.a;
                nf4 nf4Var = (nf4) df1Var.b;
                if (uh0VarA.c && cls.isAnnotationPresent(Metadata.class)) {
                    sh0 sh0Var = (sh0) df1Var.t;
                    Set set = sh0.c;
                    if4VarS = sh0Var.a(uh0VarA, null);
                } else {
                    if4VarS = qx4.s(nf4Var, uh0VarA);
                }
                if (if4VarS != null) {
                    return if4VarS;
                }
                if (cls.isSynthetic()) {
                    return uh3.z(uh0VarA, r76Var);
                }
                dz5 dz5VarH = qj8.h(cls);
                hn3 hn3Var = dz5VarH != null ? (hn3) dz5VarH.b.c : null;
                switch (hn3Var != null ? sh3.a[hn3Var.ordinal()] : -1) {
                    case -1:
                    case 6:
                        a66.b(cls, " (kind = ", hn3Var, "Unresolved class: ");
                        return null;
                    case 0:
                    default:
                        c82.b();
                        return null;
                    case 1:
                    case 2:
                    case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                    case 4:
                        return uh3.z(uh0VarA, r76Var);
                    case 5:
                        a66.b(cls, " (kind = ", hn3Var, "Unknown class: ");
                        return null;
                }
            case 6:
                Annotation[] annotations = uh3Var.y.getAnnotations();
                annotations.getClass();
                ArrayList arrayList = new ArrayList();
                for (Annotation annotation : annotations) {
                    if (!uh3.A.contains(yh7.q(yh7.m(annotation)).getName())) {
                        arrayList.add(annotation);
                    }
                }
                return uq7.l(arrayList);
            case 7:
                Class cls2 = uh3Var.y;
                if (cls2.isAnonymousClass()) {
                    return null;
                }
                uh0 uh0VarA2 = uh3Var.A();
                if (!uh0VarA2.c) {
                    String strB = uh0VarA2.f().b();
                    strB.getClass();
                    return strB;
                }
                String simpleName = cls2.getSimpleName();
                Method enclosingMethod = cls2.getEnclosingMethod();
                if (enclosingMethod != null) {
                    return m17.G0(simpleName, enclosingMethod.getName() + '$', simpleName);
                }
                Constructor<?> enclosingConstructor = cls2.getEnclosingConstructor();
                if (enclosingConstructor == null) {
                    int iP0 = m17.p0(simpleName, '$', 0, 6);
                    return iP0 == -1 ? simpleName : simpleName.substring(iP0 + 1, simpleName.length());
                }
                return m17.G0(simpleName, enclosingConstructor.getName() + '$', simpleName);
            case 8:
                if (uh3Var.y.isAnonymousClass()) {
                    return null;
                }
                uh0 uh0VarA3 = uh3Var.A();
                if (uh0VarA3.c) {
                    return null;
                }
                return uh0VarA3.a().a.a;
            default:
                Collection collectionP = uh3Var.p();
                ArrayList arrayList2 = new ArrayList(il0.j0(collectionP, 10));
                Iterator it = collectionP.iterator();
                while (it.hasNext()) {
                    arrayList2.add(new mi3(uh3Var, (as0) it.next()));
                }
                return arrayList2;
        }
    }

    public /* synthetic */ oh3(uh3 uh3Var, int i) {
        this.x = i;
        this.y = uh3Var;
    }
}
