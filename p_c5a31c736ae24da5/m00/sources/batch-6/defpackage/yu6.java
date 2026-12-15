package defpackage;

import android.os.Trace;
import expo.modules.splashscreen.SplashScreenOptions;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lyu6;", "Lhf4;", "<init>", "()V", "Lmf4;", "definition", "()Lmf4;", "expo-splash-screen_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class yu6 extends hf4 {
    public boolean a;

    public final mf4 definition() {
        Class cls;
        Object obj;
        int i;
        Object obj2;
        Class cls2;
        tw imVar;
        String str;
        im imVar2;
        j30 j30Var;
        Object z46Var;
        bv0.u(".ModuleDefinition", "[ExpoModulesCore] ", yu6.class);
        try {
            lf4 lf4Var = new lf4(this, false);
            LinkedHashMap linkedHashMap = ((ru4) lf4Var).d;
            LinkedHashMap linkedHashMap2 = ((ru4) lf4Var).f;
            lf4Var.l = "ExpoSplashScreen";
            kd[] kdVarArr = new kd[0];
            xu6 xu6Var = new xu6(this, 0);
            Class cls3 = Integer.TYPE;
            boolean zEquals = Boolean.class.equals(cls3);
            Class cls4 = Float.TYPE;
            Class cls5 = Double.TYPE;
            Class cls6 = Boolean.TYPE;
            if (zEquals) {
                obj = String.class;
                cls = Object.class;
                i = 1;
                imVar = new j30("preventAutoHideAsync", kdVarArr, xu6Var, false, 3);
                cls2 = cls5;
                obj2 = obj;
            } else {
                cls = Object.class;
                obj = String.class;
                i = 1;
                if (Boolean.class.equals(cls6)) {
                    imVar = new j30("preventAutoHideAsync", kdVarArr, xu6Var, false, 0);
                    cls2 = cls5;
                    obj2 = obj;
                } else if (Boolean.class.equals(cls5)) {
                    cls5 = cls5;
                    imVar = new j30("preventAutoHideAsync", kdVarArr, xu6Var, false, 1);
                    cls2 = cls5;
                    obj2 = obj;
                } else {
                    cls5 = cls5;
                    if (Boolean.class.equals(cls4)) {
                        imVar = new j30("preventAutoHideAsync", kdVarArr, xu6Var, false, 2);
                        cls2 = cls5;
                        obj2 = obj;
                    } else if (Boolean.class.equals(obj)) {
                        cls2 = cls5;
                        obj2 = obj;
                        imVar = new j30("preventAutoHideAsync", kdVarArr, xu6Var, false, 4);
                    } else {
                        obj2 = obj;
                        cls2 = cls5;
                        imVar = new im("preventAutoHideAsync", kdVarArr, xu6Var, 1);
                    }
                }
            }
            linkedHashMap2.put("preventAutoHideAsync", imVar);
            kd[] kdVarArr2 = new kd[0];
            c72 c72Var = new c72(19);
            if (Unit.class.equals(cls3)) {
                j30Var = new j30("internalPreventAutoHideAsync", kdVarArr2, c72Var, false, 3);
                imVar2 = j30Var;
                str = "internalPreventAutoHideAsync";
            } else if (Unit.class.equals(cls6)) {
                j30Var = new j30("internalPreventAutoHideAsync", kdVarArr2, c72Var, false, 0);
                imVar2 = j30Var;
                str = "internalPreventAutoHideAsync";
            } else if (Unit.class.equals(cls2)) {
                j30Var = new j30("internalPreventAutoHideAsync", kdVarArr2, c72Var, false, 1);
                imVar2 = j30Var;
                str = "internalPreventAutoHideAsync";
            } else if (Unit.class.equals(cls4)) {
                j30Var = new j30("internalPreventAutoHideAsync", kdVarArr2, c72Var, false, 2);
                imVar2 = j30Var;
                str = "internalPreventAutoHideAsync";
            } else if (Unit.class.equals(obj2)) {
                str = "internalPreventAutoHideAsync";
                imVar2 = new j30("internalPreventAutoHideAsync", kdVarArr2, c72Var, false, 4);
            } else {
                str = "internalPreventAutoHideAsync";
                imVar2 = new im(str, kdVarArr2, c72Var, i);
            }
            linkedHashMap2.put(str, imVar2);
            ih7 ih7Var = ((ru4) lf4Var).a;
            Map map = od.a;
            kd kdVar = (kd) od.a.get(new Pair(iz5.a.b(SplashScreenOptions.class), Boolean.FALSE));
            if (kdVar == null) {
                try {
                    z46Var = new lh7(q40.H(kz4.a(SplashScreenOptions.class, false, zu6.a)), iu6.A);
                } catch (Throwable th) {
                    z46Var = new z46(th);
                }
                if (z46Var instanceof z46) {
                    z46Var = null;
                }
                lh7 lh7VarG = (lh7) z46Var;
                if (lh7VarG == null) {
                    lh7VarG = x78.G(iz5.d(SplashScreenOptions.class));
                }
                kdVar = new kd(lh7VarG, ih7Var);
            }
            kd[] kdVarArr3 = {kdVar};
            LinkedHashMap linkedHashMap3 = j56.a;
            h56 h56Var = (h56) linkedHashMap3.get(wb3.class);
            if (h56Var == null) {
                x93 x93VarS = un2.s(wb3.class);
                if (x93VarS == null) {
                    x93VarS = un2.w(wb3.class, null);
                }
                h56 h56Var2 = new h56(x93VarS);
                linkedHashMap3.put(wb3.class, h56Var2);
                h56Var = h56Var2;
            }
            linkedHashMap.put("setOptions", new u47("setOptions", kdVarArr3, h56Var, new xu6(this, 2)));
            kd[] kdVarArr4 = new kd[0];
            Class cls7 = cls;
            h56 h56Var3 = (h56) linkedHashMap3.get(cls7);
            if (h56Var3 == null) {
                x93 x93VarS2 = un2.s(cls7);
                if (x93VarS2 == null) {
                    x93VarS2 = un2.w(cls7, null);
                }
                h56 h56Var4 = new h56(x93VarS2);
                linkedHashMap3.put(cls7, h56Var4);
                h56Var3 = h56Var4;
            }
            linkedHashMap.put("hide", new u47("hide", kdVarArr4, h56Var3, new c72(21)));
            linkedHashMap2.put("hideAsync", new im("hideAsync", new kd[0], new c72(20), i));
            linkedHashMap2.put("internalMaybeHideAsync", new im("internalMaybeHideAsync", new kd[0], new xu6(this, i), i));
            LinkedHashMap linkedHashMap4 = lf4Var.n;
            fv1 fv1Var = fv1.y;
            linkedHashMap4.put(fv1Var, new fz(fv1Var, new tu7(29)));
            mf4 mf4VarM = lf4Var.m();
            Trace.endSection();
            return mf4VarM;
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }
}
