package defpackage;

import android.app.Activity;
import android.os.Trace;
import expo.modules.screenorientation.enums.OrientationAttr;
import expo.modules.screenorientation.enums.OrientationLock;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lef6;", "Lhf4;", "Lar3;", "<init>", "()V", "Lmf4;", "definition", "()Lmf4;", "expo-screen-orientation_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ef6 extends hf4 implements ar3 {
    public Integer a;

    public final Activity a() throws vv1 {
        Activity activityD = getAppContext().d();
        if (activityD != null) {
            return activityD;
        }
        throw new vv1();
    }

    public final mf4 definition() {
        lf4 lf4Var;
        Object obj;
        Class cls;
        LinkedHashMap linkedHashMap;
        Class cls2;
        Class cls3;
        Object obj2;
        Class cls4;
        Class cls5;
        Object obj3;
        im imVar;
        j30 j30Var;
        Object z46Var;
        Object obj4;
        Object z46Var2;
        Class cls6;
        String str;
        String str2;
        im imVar2;
        j30 j30Var2;
        String str3;
        im imVar3;
        j30 j30Var3;
        String str4;
        im imVar4;
        j30 j30Var4;
        String str5;
        im imVar5;
        j30 j30Var5;
        Object z46Var3;
        String str6;
        String str7;
        im imVar6;
        j30 j30Var6;
        bv0.u(".ModuleDefinition", "[ExpoModulesCore] ", ef6.class);
        try {
            lf4 lf4Var2 = new lf4(this, false);
            LinkedHashMap linkedHashMap2 = ((ru4) lf4Var2).f;
            LinkedHashMap linkedHashMap3 = lf4Var2.n;
            ih7 ih7Var = ((ru4) lf4Var2).a;
            lf4Var2.l = "ExpoScreenOrientation";
            lf4Var2.b(new String[]{"expoDidUpdateDimensions"});
            boolean zEquals = OrientationLock.class.equals(cd5.class);
            Class cls7 = Integer.TYPE;
            Class cls8 = Float.TYPE;
            Class cls9 = Double.TYPE;
            Class cls10 = Boolean.TYPE;
            if (zEquals) {
                lf4Var = lf4Var2;
                imVar = new im("lockAsync", new kd[0], new bf6(this, 0), 0);
                obj = OrientationLock.class;
                cls = cls9;
                linkedHashMap = linkedHashMap3;
                cls2 = cls8;
                cls3 = Integer.class;
                obj2 = Unit.class;
                cls4 = cls7;
                cls5 = cls10;
                obj3 = String.class;
            } else {
                lf4Var = lf4Var2;
                Map map = od.a;
                kd kdVar = (kd) od.a.get(new Pair(iz5.a.b(OrientationLock.class), Boolean.FALSE));
                if (kdVar == null) {
                    try {
                        z46Var = new lh7(q40.H(kz4.a(OrientationLock.class, false, null)), ld4.K);
                    } catch (Throwable th) {
                        z46Var = new z46(th);
                    }
                    if (z46Var instanceof z46) {
                        z46Var = null;
                    }
                    lh7 lh7VarG = (lh7) z46Var;
                    if (lh7VarG == null) {
                        lh7VarG = x78.G(iz5.d(OrientationLock.class));
                    }
                    kdVar = new kd(lh7VarG, ih7Var);
                }
                kd[] kdVarArr = {kdVar};
                cf6 cf6Var = new cf6(this, 0);
                if (Unit.class.equals(cls7)) {
                    cls3 = Integer.class;
                    cls5 = cls10;
                    obj = OrientationLock.class;
                    cls = cls9;
                    linkedHashMap = linkedHashMap3;
                    cls2 = cls8;
                    obj2 = Unit.class;
                    cls4 = cls7;
                    obj3 = String.class;
                    j30Var = new j30("lockAsync", kdVarArr, cf6Var, false, 3);
                    imVar = j30Var;
                } else {
                    obj = OrientationLock.class;
                    cls = cls9;
                    linkedHashMap = linkedHashMap3;
                    cls2 = cls8;
                    cls3 = Integer.class;
                    obj2 = Unit.class;
                    cls4 = cls7;
                    cls5 = cls10;
                    obj3 = String.class;
                    if (obj2.equals(cls5)) {
                        j30Var = new j30("lockAsync", kdVarArr, cf6Var, false, 0);
                        imVar = j30Var;
                    } else if (obj2.equals(cls)) {
                        j30Var = new j30("lockAsync", kdVarArr, cf6Var, false, 1);
                        imVar = j30Var;
                    } else if (obj2.equals(cls2)) {
                        j30Var = new j30("lockAsync", kdVarArr, cf6Var, false, 2);
                        imVar = j30Var;
                    } else if (obj2.equals(obj3)) {
                        j30Var = new j30("lockAsync", kdVarArr, cf6Var, false, 4);
                        imVar = j30Var;
                    } else {
                        imVar = new im("lockAsync", kdVarArr, cf6Var, 1);
                    }
                }
            }
            linkedHashMap2.put("lockAsync", imVar);
            if (OrientationAttr.class.equals(cd5.class)) {
                imVar2 = new im("lockPlatformAsync", new kd[0], new bf6(this, 1), 0);
                str2 = "lockPlatformAsync";
                cls6 = cls4;
                obj4 = null;
            } else {
                Map map2 = od.a;
                kd kdVar2 = (kd) od.a.get(new Pair(iz5.a.b(OrientationAttr.class), Boolean.FALSE));
                if (kdVar2 != null) {
                    obj4 = null;
                } else {
                    obj4 = null;
                    try {
                        z46Var2 = new lh7(q40.H(kz4.a(OrientationAttr.class, false, null)), ld4.L);
                    } catch (Throwable th2) {
                        z46Var2 = new z46(th2);
                    }
                    if (z46Var2 instanceof z46) {
                        z46Var2 = null;
                    }
                    lh7 lh7VarG2 = (lh7) z46Var2;
                    if (lh7VarG2 == null) {
                        lh7VarG2 = x78.G(iz5.d(OrientationAttr.class));
                    }
                    kdVar2 = new kd(lh7VarG2, ih7Var);
                }
                kd[] kdVarArr2 = {kdVar2};
                cf6 cf6Var2 = new cf6(this, 1);
                cls6 = cls4;
                if (obj2.equals(cls6)) {
                    str = "lockPlatformAsync";
                    j30Var2 = new j30(str, kdVarArr2, cf6Var2, false, 3);
                    imVar2 = j30Var2;
                    str2 = str;
                } else {
                    str = "lockPlatformAsync";
                    if (obj2.equals(cls5)) {
                        j30Var2 = new j30(str, kdVarArr2, cf6Var2, false, 0);
                        imVar2 = j30Var2;
                        str2 = str;
                    } else if (obj2.equals(cls)) {
                        j30Var2 = new j30(str, kdVarArr2, cf6Var2, false, 1);
                        imVar2 = j30Var2;
                        str2 = str;
                    } else if (obj2.equals(cls2)) {
                        j30Var2 = new j30(str, kdVarArr2, cf6Var2, false, 2);
                        imVar2 = j30Var2;
                        str2 = str;
                    } else if (obj2.equals(obj3)) {
                        str2 = str;
                        imVar2 = new j30(str, kdVarArr2, cf6Var2, false, 4);
                    } else {
                        str2 = str;
                        imVar2 = new im(str2, kdVarArr2, cf6Var2, 1);
                    }
                }
            }
            linkedHashMap2.put(str2, imVar2);
            kd[] kdVarArr3 = new kd[0];
            cf6 cf6Var3 = new cf6(this, 2);
            Class cls11 = cls3;
            if (cls11.equals(cls6)) {
                j30Var3 = new j30("getOrientationAsync", kdVarArr3, cf6Var3, false, 3);
                imVar3 = j30Var3;
                str3 = "getOrientationAsync";
            } else if (cls11.equals(cls5)) {
                j30Var3 = new j30("getOrientationAsync", kdVarArr3, cf6Var3, false, 0);
                imVar3 = j30Var3;
                str3 = "getOrientationAsync";
            } else if (cls11.equals(cls)) {
                j30Var3 = new j30("getOrientationAsync", kdVarArr3, cf6Var3, false, 1);
                imVar3 = j30Var3;
                str3 = "getOrientationAsync";
            } else if (cls11.equals(cls2)) {
                j30Var3 = new j30("getOrientationAsync", kdVarArr3, cf6Var3, false, 2);
                imVar3 = j30Var3;
                str3 = "getOrientationAsync";
            } else if (cls11.equals(obj3)) {
                j30 j30Var7 = new j30("getOrientationAsync", kdVarArr3, cf6Var3, false, 4);
                str3 = "getOrientationAsync";
                imVar3 = j30Var7;
            } else {
                str3 = "getOrientationAsync";
                imVar3 = new im(str3, kdVarArr3, cf6Var3, 1);
            }
            linkedHashMap2.put(str3, imVar3);
            kd[] kdVarArr4 = new kd[0];
            cf6 cf6Var4 = new cf6(this, 3);
            Object obj5 = obj;
            if (obj5.equals(cls6)) {
                j30Var4 = new j30("getOrientationLockAsync", kdVarArr4, cf6Var4, false, 3);
                imVar4 = j30Var4;
                str4 = "getOrientationLockAsync";
            } else if (obj5.equals(cls5)) {
                j30Var4 = new j30("getOrientationLockAsync", kdVarArr4, cf6Var4, false, 0);
                imVar4 = j30Var4;
                str4 = "getOrientationLockAsync";
            } else if (obj5.equals(cls)) {
                j30Var4 = new j30("getOrientationLockAsync", kdVarArr4, cf6Var4, false, 1);
                imVar4 = j30Var4;
                str4 = "getOrientationLockAsync";
            } else if (obj5.equals(cls2)) {
                j30Var4 = new j30("getOrientationLockAsync", kdVarArr4, cf6Var4, false, 2);
                imVar4 = j30Var4;
                str4 = "getOrientationLockAsync";
            } else if (obj5.equals(obj3)) {
                j30 j30Var8 = new j30("getOrientationLockAsync", kdVarArr4, cf6Var4, false, 4);
                str4 = "getOrientationLockAsync";
                imVar4 = j30Var8;
            } else {
                str4 = "getOrientationLockAsync";
                imVar4 = new im(str4, kdVarArr4, cf6Var4, 1);
            }
            linkedHashMap2.put(str4, imVar4);
            kd[] kdVarArr5 = new kd[0];
            cf6 cf6Var5 = new cf6(this, 4);
            if (cls11.equals(cls6)) {
                j30Var5 = new j30("getPlatformOrientationLockAsync", kdVarArr5, cf6Var5, false, 3);
                imVar5 = j30Var5;
                str5 = "getPlatformOrientationLockAsync";
            } else if (cls11.equals(cls5)) {
                j30Var5 = new j30("getPlatformOrientationLockAsync", kdVarArr5, cf6Var5, false, 0);
                imVar5 = j30Var5;
                str5 = "getPlatformOrientationLockAsync";
            } else if (cls11.equals(cls)) {
                j30Var5 = new j30("getPlatformOrientationLockAsync", kdVarArr5, cf6Var5, false, 1);
                imVar5 = j30Var5;
                str5 = "getPlatformOrientationLockAsync";
            } else if (cls11.equals(cls2)) {
                j30Var5 = new j30("getPlatformOrientationLockAsync", kdVarArr5, cf6Var5, false, 2);
                imVar5 = j30Var5;
                str5 = "getPlatformOrientationLockAsync";
            } else if (cls11.equals(obj3)) {
                j30 j30Var9 = new j30("getPlatformOrientationLockAsync", kdVarArr5, cf6Var5, false, 4);
                str5 = "getPlatformOrientationLockAsync";
                imVar5 = j30Var9;
            } else {
                str5 = "getPlatformOrientationLockAsync";
                imVar5 = new im(str5, kdVarArr5, cf6Var5, 1);
            }
            linkedHashMap2.put(str5, imVar5);
            if (cls11.equals(cd5.class)) {
                imVar6 = new im("supportsOrientationLockAsync", new kd[0], new ru7(12), 0);
                str7 = "supportsOrientationLockAsync";
            } else {
                Map map3 = od.a;
                kd kdVar3 = (kd) od.a.get(new Pair(iz5.a.b(cls11), Boolean.FALSE));
                if (kdVar3 == null) {
                    try {
                        z46Var3 = new lh7(q40.H(kz4.a), ld4.J);
                    } catch (Throwable th3) {
                        z46Var3 = new z46(th3);
                    }
                    if (z46Var3 instanceof z46) {
                        z46Var3 = obj4;
                    }
                    lh7 lh7VarG3 = (lh7) z46Var3;
                    if (lh7VarG3 == null) {
                        lh7VarG3 = x78.G(iz5.d(cls6));
                    }
                    kdVar3 = new kd(lh7VarG3, ih7Var);
                }
                kd[] kdVarArr6 = {kdVar3};
                c72 c72Var = new c72(17);
                if (Boolean.class.equals(cls6)) {
                    str6 = "supportsOrientationLockAsync";
                    j30Var6 = new j30(str6, kdVarArr6, c72Var, false, 3);
                    imVar6 = j30Var6;
                    str7 = str6;
                } else {
                    str6 = "supportsOrientationLockAsync";
                    if (Boolean.class.equals(cls5)) {
                        j30Var6 = new j30(str6, kdVarArr6, c72Var, false, 0);
                        imVar6 = j30Var6;
                        str7 = str6;
                    } else if (Boolean.class.equals(cls)) {
                        j30Var6 = new j30(str6, kdVarArr6, c72Var, false, 1);
                        imVar6 = j30Var6;
                        str7 = str6;
                    } else if (Boolean.class.equals(cls2)) {
                        j30Var6 = new j30(str6, kdVarArr6, c72Var, false, 2);
                        imVar6 = j30Var6;
                        str7 = str6;
                    } else if (Boolean.class.equals(obj3)) {
                        str7 = str6;
                        imVar6 = new j30(str6, kdVarArr6, c72Var, false, 4);
                    } else {
                        str7 = str6;
                        imVar6 = new im(str7, kdVarArr6, c72Var, 1);
                    }
                }
            }
            linkedHashMap2.put(str7, imVar6);
            fv1 fv1Var = fv1.x;
            LinkedHashMap linkedHashMap4 = linkedHashMap;
            linkedHashMap4.put(fv1Var, new fz(fv1Var, new df6(this, 0)));
            fv1 fv1Var2 = fv1.y;
            linkedHashMap4.put(fv1Var2, new fz(fv1Var2, new df6(this, 1)));
            mf4 mf4VarM = lf4Var.m();
            Trace.endSection();
            return mf4VarM;
        } catch (Throwable th4) {
            Trace.endSection();
            throw th4;
        }
    }

    public final void onHostResume() {
        Integer numValueOf = this.a;
        if (numValueOf == null) {
            Activity activityD = getAppContext().d();
            numValueOf = activityD != null ? Integer.valueOf(activityD.getRequestedOrientation()) : null;
        }
        this.a = numValueOf;
    }

    public final void onHostDestroy() {
    }

    public final void onHostPause() {
    }
}
