package defpackage;

import android.app.Activity;
import android.os.Build;
import android.os.Trace;
import android.util.Log;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lne6;", "Lhf4;", "<init>", "()V", "Lmf4;", "definition", "()Lmf4;", "expo-screen-capture_release"}, k = 1, mv = {ma5.FLOAT_FIELD_NUMBER, ma5.FLOAT_FIELD_NUMBER, 0}, xi = 48)
public final class ne6 extends hf4 {
    public Activity.ScreenCaptureCallback a;
    public bg6 b;
    public boolean c;

    public static final void a(ne6 ne6Var) {
        try {
            hf4.sendEvent$default(ne6Var, "onScreenshot", null, 2, null);
        } catch (Throwable th) {
            Log.e("ExpoScreenCapture", "Failed to emit event onScreenshot: " + th.getMessage());
        }
    }

    public static final void b(ne6 ne6Var) throws vv1 {
        Activity activityD;
        if (ne6Var.c || Build.VERSION.SDK_INT < 34 || (activityD = ne6Var.getAppContext().d()) == null) {
            return;
        }
        Activity activityD2 = ne6Var.getAppContext().d();
        if (activityD2 == null) {
            throw new vv1();
        }
        Executor executorO = vv3.o(activityD2);
        Activity.ScreenCaptureCallback screenCaptureCallback = ne6Var.a;
        screenCaptureCallback.getClass();
        a44.j(activityD, executorO, screenCaptureCallback);
        ne6Var.c = true;
    }

    public final mf4 definition() {
        lf4 lf4Var;
        Class cls;
        LinkedHashMap linkedHashMap;
        Object obj;
        Class cls2;
        Class cls3;
        im imVar;
        j30 j30Var;
        Object z46Var;
        String str;
        String str2;
        im imVar2;
        j30 j30Var2;
        Object z46Var2;
        tw j30Var3;
        String str3;
        im imVar3;
        j30 j30Var4;
        bv0.u(".ModuleDefinition", "[ExpoModulesCore] ", ne6.class);
        try {
            int i = 0;
            lf4 lf4Var2 = new lf4(this, false);
            LinkedHashMap linkedHashMap2 = lf4Var2.f;
            ih7 ih7Var = lf4Var2.a;
            LinkedHashMap linkedHashMap3 = lf4Var2.n;
            lf4Var2.l = "ExpoScreenCapture";
            lf4Var2.b("onScreenshot");
            fv1 fv1Var = fv1.x;
            linkedHashMap3.put(fv1Var, new fz(fv1Var, new ke6(this, 3)));
            String str4 = "getPermissionsAsync";
            boolean zEquals = cd5.class.equals(cd5.class);
            Class cls4 = Integer.TYPE;
            Class cls5 = Float.TYPE;
            Class cls6 = Double.TYPE;
            Class cls7 = Boolean.TYPE;
            if (zEquals) {
                lf4Var = lf4Var2;
                imVar = new im(str4, new kd[0], new le6(this, 0), i);
                linkedHashMap = linkedHashMap3;
                obj = String.class;
                cls2 = cls5;
                cls = cls6;
                cls3 = cls7;
            } else {
                lf4Var = lf4Var2;
                Map map = od.a;
                kd kdVar = (kd) od.a.get(new Pair(iz5.a.b(cd5.class), Boolean.FALSE));
                if (kdVar == null) {
                    try {
                        z46Var = new lh7(q40.H(kz4.a(cd5.class, false, null)), ld4.H);
                    } catch (Throwable th) {
                        z46Var = new z46(th);
                    }
                    if (z46Var instanceof z46) {
                        z46Var = null;
                    }
                    lh7 lh7VarG = (lh7) z46Var;
                    if (lh7VarG == null) {
                        lh7VarG = x78.G(iz5.d(cd5.class));
                    }
                    kdVar = new kd(lh7VarG, ih7Var);
                }
                kd[] kdVarArr = {kdVar};
                me6 me6Var = new me6(this, 0);
                if (Unit.class.equals(cls4)) {
                    obj = String.class;
                    cls = cls6;
                    linkedHashMap = linkedHashMap3;
                    cls2 = cls5;
                    cls3 = cls7;
                    j30Var = new j30(str4, kdVarArr, me6Var, false, 3);
                    imVar = j30Var;
                } else {
                    cls = cls6;
                    linkedHashMap = linkedHashMap3;
                    obj = String.class;
                    cls2 = cls5;
                    cls3 = cls7;
                    if (Unit.class.equals(cls3)) {
                        j30Var = new j30(str4, kdVarArr, me6Var, false, 0);
                        imVar = j30Var;
                    } else if (Unit.class.equals(cls)) {
                        j30Var = new j30(str4, kdVarArr, me6Var, false, 1);
                        imVar = j30Var;
                    } else if (Unit.class.equals(cls2)) {
                        j30Var = new j30(str4, kdVarArr, me6Var, false, 2);
                        imVar = j30Var;
                    } else if (Unit.class.equals(obj)) {
                        j30Var = new j30(str4, kdVarArr, me6Var, false, 4);
                        imVar = j30Var;
                    } else {
                        imVar = new im(str4, kdVarArr, me6Var, 1);
                    }
                }
            }
            linkedHashMap2.put("getPermissionsAsync", imVar);
            String str5 = "requestPermissionsAsync";
            if (cd5.class.equals(cd5.class)) {
                imVar2 = new im(str5, new kd[0], new le6(this, 1), 0);
                str2 = "requestPermissionsAsync";
            } else {
                Map map2 = od.a;
                kd kdVar2 = (kd) od.a.get(new Pair(iz5.a.b(cd5.class), Boolean.FALSE));
                if (kdVar2 == null) {
                    Object obj2 = null;
                    try {
                        z46Var2 = new lh7(q40.H(kz4.a(cd5.class, false, null)), ld4.I);
                    } catch (Throwable th2) {
                        z46Var2 = new z46(th2);
                    }
                    if (!(z46Var2 instanceof z46)) {
                        obj2 = z46Var2;
                    }
                    lh7 lh7VarG2 = (lh7) obj2;
                    if (lh7VarG2 == null) {
                        lh7VarG2 = x78.G(iz5.d(cd5.class));
                    }
                    kdVar2 = new kd(lh7VarG2, ih7Var);
                }
                kd[] kdVarArr2 = {kdVar2};
                me6 me6Var2 = new me6(this, 1);
                if (Unit.class.equals(cls4)) {
                    str = "requestPermissionsAsync";
                    j30Var2 = new j30(str, kdVarArr2, me6Var2, false, 3);
                    imVar2 = j30Var2;
                    str2 = str;
                } else {
                    str = "requestPermissionsAsync";
                    if (Unit.class.equals(cls3)) {
                        j30Var2 = new j30(str, kdVarArr2, me6Var2, false, 0);
                        imVar2 = j30Var2;
                        str2 = str;
                    } else if (Unit.class.equals(cls)) {
                        j30Var2 = new j30(str, kdVarArr2, me6Var2, false, 1);
                        imVar2 = j30Var2;
                        str2 = str;
                    } else if (Unit.class.equals(cls2)) {
                        j30Var2 = new j30(str, kdVarArr2, me6Var2, false, 2);
                        imVar2 = j30Var2;
                        str2 = str;
                    } else if (Unit.class.equals(obj)) {
                        str2 = str;
                        imVar2 = new j30(str, kdVarArr2, me6Var2, false, 4);
                    } else {
                        str2 = str;
                        imVar2 = new im(str2, kdVarArr2, me6Var2, 1);
                    }
                }
            }
            linkedHashMap2.put(str2, imVar2);
            String str6 = "preventScreenCapture";
            kd[] kdVarArr3 = new kd[0];
            int i2 = 2;
            me6 me6Var3 = new me6(this, 2);
            if (Unit.class.equals(cls4)) {
                j30Var3 = new j30(str6, kdVarArr3, me6Var3, false, 3);
            } else if (Unit.class.equals(cls3)) {
                j30Var3 = new j30(str6, kdVarArr3, me6Var3, false, 0);
            } else if (Unit.class.equals(cls)) {
                j30Var3 = new j30(str6, kdVarArr3, me6Var3, false, 1);
            } else if (Unit.class.equals(cls2)) {
                j30Var3 = new j30(str6, kdVarArr3, me6Var3, false, 2);
            } else {
                j30Var3 = Unit.class.equals(obj) ? new j30(str6, kdVarArr3, me6Var3, false, 4) : new im(str6, kdVarArr3, me6Var3, 1);
            }
            linkedHashMap2.put("preventScreenCapture", j30Var3);
            rh5 rh5Var = rh5.x;
            j30Var3.g = rh5Var;
            String str7 = "allowScreenCapture";
            kd[] kdVarArr4 = new kd[0];
            me6 me6Var4 = new me6(this, 3);
            if (Unit.class.equals(cls4)) {
                j30Var4 = new j30(str7, kdVarArr4, me6Var4, false, 3);
                imVar3 = j30Var4;
                str3 = "allowScreenCapture";
            } else if (Unit.class.equals(cls3)) {
                j30Var4 = new j30(str7, kdVarArr4, me6Var4, false, 0);
                imVar3 = j30Var4;
                str3 = "allowScreenCapture";
            } else if (Unit.class.equals(cls)) {
                j30Var4 = new j30(str7, kdVarArr4, me6Var4, false, 1);
                imVar3 = j30Var4;
                str3 = "allowScreenCapture";
            } else if (Unit.class.equals(cls2)) {
                j30Var4 = new j30(str7, kdVarArr4, me6Var4, false, 2);
                imVar3 = j30Var4;
                str3 = "allowScreenCapture";
            } else if (Unit.class.equals(obj)) {
                str3 = "allowScreenCapture";
                imVar3 = new j30(str7, kdVarArr4, me6Var4, false, 4);
            } else {
                str3 = "allowScreenCapture";
                imVar3 = new im(str3, kdVarArr4, me6Var4, 1);
            }
            linkedHashMap2.put(str3, imVar3);
            ((tw) imVar3).g = rh5Var;
            fv1 fv1Var2 = fv1.z;
            LinkedHashMap linkedHashMap4 = linkedHashMap;
            linkedHashMap4.put(fv1Var2, new fz(fv1Var2, new ke6(this, i2)));
            fv1 fv1Var3 = fv1.A;
            linkedHashMap4.put(fv1Var3, new fz(fv1Var3, new ke6(this, 1)));
            fv1 fv1Var4 = fv1.y;
            linkedHashMap4.put(fv1Var4, new fz(fv1Var4, new ke6(this, 4)));
            mf4 mf4VarM = lf4Var.m();
            Trace.endSection();
            return mf4VarM;
        } catch (Throwable th3) {
            Trace.endSection();
            throw th3;
        }
    }
}
