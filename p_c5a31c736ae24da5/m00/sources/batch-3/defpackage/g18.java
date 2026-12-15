package defpackage;

import android.os.Bundle;
import android.os.Trace;
import expo.modules.notifications.service.NotificationsService;
import expo.modules.webbrowser.OpenBrowserOptions;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lg18;", "Lhf4;", "<init>", "()V", "Lmf4;", "definition", "()Lmf4;", "expo-web-browser_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
public final class g18 extends hf4 {
    public j18 a;
    public mz0 b;

    public static final String a(g18 g18Var, String str) throws yo4 {
        try {
            if (str == null || str.length() <= 0) {
                str = null;
            }
            if (str == null) {
                str = g18Var.c().t(null);
            }
            if (str != null) {
                String str2 = str.length() > 0 ? str : null;
                if (str2 != null) {
                    return str2;
                }
            }
            throw new yo4();
        } catch (tz4 unused) {
            throw new yo4();
        }
    }

    public final mz0 b() {
        mz0 mz0Var = this.b;
        if (mz0Var != null) {
            return mz0Var;
        }
        t73.J("connectionHelper");
        throw null;
    }

    public final j18 c() {
        j18 j18Var = this.a;
        if (j18Var != null) {
            return j18Var;
        }
        t73.J("customTabsResolver");
        throw null;
    }

    public final mf4 definition() {
        Object z46Var;
        Class cls;
        Object obj;
        im j30Var;
        im imVar;
        Object z46Var2;
        String str;
        String str2;
        im imVar2;
        j30 j30Var2;
        Object z46Var3;
        Object z46Var4;
        String str3;
        im imVar3;
        j30 j30Var3;
        String str4;
        im imVar4;
        j30 j30Var4;
        Object z46Var5;
        Object z46Var6;
        String str5;
        im imVar5;
        j30 j30Var5;
        bv0.u(".ModuleDefinition", "[ExpoModulesCore] ", g18.class);
        try {
            lf4 lf4Var = new lf4(this, false);
            LinkedHashMap linkedHashMap = ((ru4) lf4Var).f;
            ih7 ih7Var = ((ru4) lf4Var).a;
            LinkedHashMap linkedHashMap2 = lf4Var.n;
            lf4Var.l = "ExpoWebBrowser";
            fv1 fv1Var = fv1.x;
            linkedHashMap2.put(fv1Var, new fz(fv1Var, new f18(this, 1)));
            fv1 fv1Var2 = fv1.B;
            linkedHashMap2.put(fv1Var2, new fz(fv1Var2, new f18(this, 0)));
            boolean zEquals = String.class.equals(cd5.class);
            Class cls2 = Integer.TYPE;
            Class cls3 = Float.TYPE;
            Class cls4 = Double.TYPE;
            Class cls5 = Boolean.TYPE;
            Object obj2 = null;
            if (zEquals) {
                imVar = new im("warmUpAsync", new kd[0], new e18(this, 0), 0);
                cls = cls5;
                obj = Bundle.class;
            } else {
                Map map = od.a;
                kd kdVar = (kd) od.a.get(new Pair(iz5.a.b(String.class), Boolean.TRUE));
                if (kdVar == null) {
                    try {
                        z46Var = new lh7(q40.H(kz4.j), tu7.D);
                    } catch (Throwable th) {
                        z46Var = new z46(th);
                    }
                    if (z46Var instanceof z46) {
                        z46Var = null;
                    }
                    lh7 lh7VarG = (lh7) z46Var;
                    if (lh7VarG == null) {
                        lh7VarG = x78.G(iz5.b(String.class));
                    }
                    kdVar = new kd(lh7VarG, ih7Var);
                }
                kd[] kdVarArr = {kdVar};
                d18 d18Var = new d18(this, 2);
                if (Bundle.class.equals(cls2)) {
                    cls = cls5;
                    obj = Bundle.class;
                    j30Var = new j30("warmUpAsync", kdVarArr, d18Var, false, 3);
                } else {
                    cls = cls5;
                    obj = Bundle.class;
                    if (obj.equals(cls)) {
                        j30Var = new j30("warmUpAsync", kdVarArr, d18Var, false, 0);
                    } else if (obj.equals(cls4)) {
                        j30Var = new j30("warmUpAsync", kdVarArr, d18Var, false, 1);
                    } else if (obj.equals(cls3)) {
                        j30Var = new j30("warmUpAsync", kdVarArr, d18Var, false, 2);
                    } else {
                        j30Var = obj.equals(String.class) ? new j30("warmUpAsync", kdVarArr, d18Var, false, 4) : new im("warmUpAsync", kdVarArr, d18Var, 1);
                    }
                }
                imVar = j30Var;
            }
            linkedHashMap.put("warmUpAsync", imVar);
            if (String.class.equals(cd5.class)) {
                imVar2 = new im("coolDownAsync", new kd[0], new e18(this, 1), 0);
                str2 = "coolDownAsync";
            } else {
                Map map2 = od.a;
                kd kdVar2 = (kd) od.a.get(new Pair(iz5.a.b(String.class), Boolean.TRUE));
                if (kdVar2 == null) {
                    try {
                        z46Var2 = new lh7(q40.H(kz4.j), tu7.E);
                    } catch (Throwable th2) {
                        z46Var2 = new z46(th2);
                    }
                    if (z46Var2 instanceof z46) {
                        z46Var2 = null;
                    }
                    lh7 lh7VarG2 = (lh7) z46Var2;
                    if (lh7VarG2 == null) {
                        lh7VarG2 = x78.G(iz5.b(String.class));
                    }
                    kdVar2 = new kd(lh7VarG2, ih7Var);
                }
                kd[] kdVarArr2 = {kdVar2};
                d18 d18Var2 = new d18(this, 3);
                if (obj.equals(cls2)) {
                    str = "coolDownAsync";
                    j30Var2 = new j30(str, kdVarArr2, d18Var2, false, 3);
                    imVar2 = j30Var2;
                    str2 = str;
                } else {
                    str = "coolDownAsync";
                    if (obj.equals(cls)) {
                        j30Var2 = new j30(str, kdVarArr2, d18Var2, false, 0);
                        imVar2 = j30Var2;
                        str2 = str;
                    } else if (obj.equals(cls4)) {
                        j30Var2 = new j30(str, kdVarArr2, d18Var2, false, 1);
                        imVar2 = j30Var2;
                        str2 = str;
                    } else if (obj.equals(cls3)) {
                        j30Var2 = new j30(str, kdVarArr2, d18Var2, false, 2);
                        imVar2 = j30Var2;
                        str2 = str;
                    } else if (obj.equals(String.class)) {
                        str2 = str;
                        imVar2 = new j30(str, kdVarArr2, d18Var2, false, 4);
                    } else {
                        str2 = str;
                        imVar2 = new im(str2, kdVarArr2, d18Var2, 1);
                    }
                }
            }
            linkedHashMap.put(str2, imVar2);
            Map map3 = od.a;
            kd kdVar3 = (kd) od.a.get(new Pair(iz5.a.b(String.class), Boolean.FALSE));
            if (kdVar3 == null) {
                try {
                    z46Var3 = new lh7(q40.H(kz4.i), tu7.F);
                } catch (Throwable th3) {
                    z46Var3 = new z46(th3);
                }
                if (z46Var3 instanceof z46) {
                    z46Var3 = null;
                }
                lh7 lh7VarG3 = (lh7) z46Var3;
                if (lh7VarG3 == null) {
                    lh7VarG3 = x78.G(iz5.d(String.class));
                }
                kdVar3 = new kd(lh7VarG3, ih7Var);
            }
            kd kdVar4 = kdVar3;
            Map map4 = od.a;
            kd kdVar5 = (kd) od.a.get(new Pair(iz5.a.b(String.class), Boolean.TRUE));
            if (kdVar5 == null) {
                try {
                    z46Var4 = new lh7(q40.H(kz4.j), tu7.G);
                } catch (Throwable th4) {
                    z46Var4 = new z46(th4);
                }
                if (z46Var4 instanceof z46) {
                    z46Var4 = null;
                }
                lh7 lh7VarG4 = (lh7) z46Var4;
                if (lh7VarG4 == null) {
                    lh7VarG4 = x78.G(iz5.b(String.class));
                }
                kdVar5 = new kd(lh7VarG4, ih7Var);
            }
            kd[] kdVarArr3 = {kdVar4, kdVar5};
            d18 d18Var3 = new d18(this, 4);
            if (obj.equals(cls2)) {
                j30Var3 = new j30("mayInitWithUrlAsync", kdVarArr3, d18Var3, false, 3);
                imVar3 = j30Var3;
                str3 = "mayInitWithUrlAsync";
            } else if (obj.equals(cls)) {
                j30Var3 = new j30("mayInitWithUrlAsync", kdVarArr3, d18Var3, false, 0);
                imVar3 = j30Var3;
                str3 = "mayInitWithUrlAsync";
            } else if (obj.equals(cls4)) {
                j30Var3 = new j30("mayInitWithUrlAsync", kdVarArr3, d18Var3, false, 1);
                imVar3 = j30Var3;
                str3 = "mayInitWithUrlAsync";
            } else if (obj.equals(cls3)) {
                j30Var3 = new j30("mayInitWithUrlAsync", kdVarArr3, d18Var3, false, 2);
                imVar3 = j30Var3;
                str3 = "mayInitWithUrlAsync";
            } else if (obj.equals(String.class)) {
                str3 = "mayInitWithUrlAsync";
                imVar3 = new j30("mayInitWithUrlAsync", kdVarArr3, d18Var3, false, 4);
            } else {
                str3 = "mayInitWithUrlAsync";
                imVar3 = new im(str3, kdVarArr3, d18Var3, 1);
            }
            linkedHashMap.put(str3, imVar3);
            kd[] kdVarArr4 = new kd[0];
            d18 d18Var4 = new d18(this, 0);
            if (obj.equals(cls2)) {
                j30Var4 = new j30("getCustomTabsSupportingBrowsersAsync", kdVarArr4, d18Var4, false, 3);
                imVar4 = j30Var4;
                str4 = "getCustomTabsSupportingBrowsersAsync";
            } else if (obj.equals(cls)) {
                j30Var4 = new j30("getCustomTabsSupportingBrowsersAsync", kdVarArr4, d18Var4, false, 0);
                imVar4 = j30Var4;
                str4 = "getCustomTabsSupportingBrowsersAsync";
            } else if (obj.equals(cls4)) {
                j30Var4 = new j30("getCustomTabsSupportingBrowsersAsync", kdVarArr4, d18Var4, false, 1);
                imVar4 = j30Var4;
                str4 = "getCustomTabsSupportingBrowsersAsync";
            } else if (obj.equals(cls3)) {
                j30Var4 = new j30("getCustomTabsSupportingBrowsersAsync", kdVarArr4, d18Var4, false, 2);
                imVar4 = j30Var4;
                str4 = "getCustomTabsSupportingBrowsersAsync";
            } else if (obj.equals(String.class)) {
                j30 j30Var6 = new j30("getCustomTabsSupportingBrowsersAsync", kdVarArr4, d18Var4, false, 4);
                str4 = "getCustomTabsSupportingBrowsersAsync";
                imVar4 = j30Var6;
            } else {
                str4 = "getCustomTabsSupportingBrowsersAsync";
                imVar4 = new im(str4, kdVarArr4, d18Var4, 1);
            }
            linkedHashMap.put(str4, imVar4);
            Map map5 = od.a;
            kd kdVar6 = (kd) od.a.get(new Pair(iz5.a.b(String.class), Boolean.FALSE));
            if (kdVar6 == null) {
                try {
                    z46Var5 = new lh7(q40.H(kz4.i), tu7.B);
                } catch (Throwable th5) {
                    z46Var5 = new z46(th5);
                }
                if (z46Var5 instanceof z46) {
                    z46Var5 = null;
                }
                lh7 lh7VarG5 = (lh7) z46Var5;
                if (lh7VarG5 == null) {
                    lh7VarG5 = x78.G(iz5.d(String.class));
                }
                kdVar6 = new kd(lh7VarG5, ih7Var);
            }
            kd kdVar7 = kdVar6;
            Map map6 = od.a;
            kd kdVar8 = (kd) od.a.get(new Pair(iz5.a.b(OpenBrowserOptions.class), Boolean.FALSE));
            if (kdVar8 == null) {
                try {
                    z46Var6 = new lh7(q40.H(kz4.a(OpenBrowserOptions.class, false, ox4.a)), tu7.C);
                } catch (Throwable th6) {
                    z46Var6 = new z46(th6);
                }
                if (!(z46Var6 instanceof z46)) {
                    obj2 = z46Var6;
                }
                lh7 lh7VarG6 = (lh7) obj2;
                if (lh7VarG6 == null) {
                    lh7VarG6 = x78.G(iz5.d(OpenBrowserOptions.class));
                }
                kdVar8 = new kd(lh7VarG6, ih7Var);
            }
            kd[] kdVarArr5 = {kdVar7, kdVar8};
            d18 d18Var5 = new d18(this, 1);
            if (obj.equals(cls2)) {
                j30Var5 = new j30("openBrowserAsync", kdVarArr5, d18Var5, false, 3);
                imVar5 = j30Var5;
                str5 = "openBrowserAsync";
            } else if (obj.equals(cls)) {
                j30Var5 = new j30("openBrowserAsync", kdVarArr5, d18Var5, false, 0);
                imVar5 = j30Var5;
                str5 = "openBrowserAsync";
            } else if (obj.equals(cls4)) {
                j30Var5 = new j30("openBrowserAsync", kdVarArr5, d18Var5, false, 1);
                imVar5 = j30Var5;
                str5 = "openBrowserAsync";
            } else if (obj.equals(cls3)) {
                j30Var5 = new j30("openBrowserAsync", kdVarArr5, d18Var5, false, 2);
                imVar5 = j30Var5;
                str5 = "openBrowserAsync";
            } else if (obj.equals(String.class)) {
                str5 = "openBrowserAsync";
                imVar5 = new j30("openBrowserAsync", kdVarArr5, d18Var5, false, 4);
            } else {
                str5 = "openBrowserAsync";
                imVar5 = new im(str5, kdVarArr5, d18Var5, 1);
            }
            linkedHashMap.put(str5, imVar5);
            mf4 mf4VarM = lf4Var.m();
            Trace.endSection();
            return mf4VarM;
        } catch (Throwable th7) {
            Trace.endSection();
            throw th7;
        }
    }
}
