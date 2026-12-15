package defpackage;

import android.os.Trace;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lqk3;", "Lhf4;", "<init>", "()V", "Lmf4;", "definition", "()Lmf4;", "expo-keep-awake_release"}, k = WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER, mv = {2, 2, 0}, xi = 48)
public final class qk3 extends hf4 {
    public final z47 a = new z47(new jd(28, this));

    public final mf4 definition() {
        Object z46Var;
        lf4 lf4Var;
        Class cls;
        Class cls2;
        Class cls3;
        Class cls4;
        im imVar;
        j30 j30Var;
        Object z46Var2;
        Class cls5;
        String str;
        String str2;
        im imVar2;
        j30 j30Var2;
        tw j30Var3;
        bv0.u(".ModuleDefinition", "[ExpoModulesCore] ", qk3.class);
        try {
            lf4 lf4Var2 = new lf4(this, false);
            LinkedHashMap linkedHashMap = ((ru4) lf4Var2).f;
            ih7 ih7Var = ((ru4) lf4Var2).a;
            lf4Var2.l = "ExpoKeepAwake";
            boolean zEquals = String.class.equals(cd5.class);
            Object obj = null;
            Class cls6 = Float.TYPE;
            Class cls7 = Double.TYPE;
            Class cls8 = Boolean.TYPE;
            Class cls9 = Integer.TYPE;
            if (zEquals) {
                imVar = new im("activate", new kd[0], new ok3(this, 0), 0);
                lf4Var = lf4Var2;
                cls = cls6;
                cls2 = cls7;
                cls4 = cls8;
                cls3 = cls9;
            } else {
                Map map = od.a;
                kd kdVar = (kd) od.a.get(new Pair(iz5.a.b(String.class), Boolean.FALSE));
                if (kdVar == null) {
                    try {
                        z46Var = new lh7(q40.H(kz4.i), w03.T);
                    } catch (Throwable th) {
                        z46Var = new z46(th);
                    }
                    if (z46Var instanceof z46) {
                        z46Var = null;
                    }
                    lh7 lh7VarG = (lh7) z46Var;
                    if (lh7VarG == null) {
                        lh7VarG = x78.G(iz5.d(String.class));
                    }
                    kdVar = new kd(lh7VarG, ih7Var);
                }
                kd[] kdVarArr = {kdVar};
                pk3 pk3Var = new pk3(this, 0);
                if (Unit.class.equals(cls9)) {
                    cls = cls6;
                    lf4Var = lf4Var2;
                    cls4 = cls8;
                    cls2 = cls7;
                    cls3 = cls9;
                    j30Var = new j30("activate", kdVarArr, pk3Var, false, 3);
                    imVar = j30Var;
                } else {
                    lf4Var = lf4Var2;
                    cls = cls6;
                    cls2 = cls7;
                    cls3 = cls9;
                    cls4 = cls8;
                    if (Unit.class.equals(cls4)) {
                        j30Var = new j30("activate", kdVarArr, pk3Var, false, 0);
                        imVar = j30Var;
                    } else if (Unit.class.equals(cls2)) {
                        j30Var = new j30("activate", kdVarArr, pk3Var, false, 1);
                        imVar = j30Var;
                    } else if (Unit.class.equals(cls)) {
                        j30Var = new j30("activate", kdVarArr, pk3Var, false, 2);
                        imVar = j30Var;
                    } else if (Unit.class.equals(String.class)) {
                        j30Var = new j30("activate", kdVarArr, pk3Var, false, 4);
                        imVar = j30Var;
                    } else {
                        imVar = new im("activate", kdVarArr, pk3Var, 1);
                    }
                }
            }
            linkedHashMap.put("activate", imVar);
            if (String.class.equals(cd5.class)) {
                imVar2 = new im("deactivate", new kd[0], new ok3(this, 1), 0);
                str2 = "deactivate";
                cls5 = cls3;
            } else {
                Map map2 = od.a;
                kd kdVar2 = (kd) od.a.get(new Pair(iz5.a.b(String.class), Boolean.FALSE));
                if (kdVar2 == null) {
                    try {
                        z46Var2 = new lh7(q40.H(kz4.i), w03.U);
                    } catch (Throwable th2) {
                        z46Var2 = new z46(th2);
                    }
                    if (!(z46Var2 instanceof z46)) {
                        obj = z46Var2;
                    }
                    lh7 lh7VarG2 = (lh7) obj;
                    if (lh7VarG2 == null) {
                        lh7VarG2 = x78.G(iz5.d(String.class));
                    }
                    kdVar2 = new kd(lh7VarG2, ih7Var);
                }
                kd[] kdVarArr2 = {kdVar2};
                pk3 pk3Var2 = new pk3(this, 1);
                cls5 = cls3;
                if (Unit.class.equals(cls5)) {
                    str = "deactivate";
                    j30Var2 = new j30(str, kdVarArr2, pk3Var2, false, 3);
                    imVar2 = j30Var2;
                    str2 = str;
                } else {
                    str = "deactivate";
                    if (Unit.class.equals(cls4)) {
                        j30Var2 = new j30(str, kdVarArr2, pk3Var2, false, 0);
                        imVar2 = j30Var2;
                        str2 = str;
                    } else if (Unit.class.equals(cls2)) {
                        j30Var2 = new j30(str, kdVarArr2, pk3Var2, false, 1);
                        imVar2 = j30Var2;
                        str2 = str;
                    } else if (Unit.class.equals(cls)) {
                        j30Var2 = new j30(str, kdVarArr2, pk3Var2, false, 2);
                        imVar2 = j30Var2;
                        str2 = str;
                    } else if (Unit.class.equals(String.class)) {
                        str2 = str;
                        imVar2 = new j30(str, kdVarArr2, pk3Var2, false, 4);
                    } else {
                        str2 = str;
                        imVar2 = new im(str2, kdVarArr2, pk3Var2, 1);
                    }
                }
            }
            linkedHashMap.put(str2, imVar2);
            kd[] kdVarArr3 = new kd[0];
            pk3 pk3Var3 = new pk3(this, 2);
            if (Boolean.class.equals(cls5)) {
                j30Var3 = new j30("isActivated", kdVarArr3, pk3Var3, false, 3);
            } else if (Boolean.class.equals(cls4)) {
                j30Var3 = new j30("isActivated", kdVarArr3, pk3Var3, false, 0);
            } else if (Boolean.class.equals(cls2)) {
                j30Var3 = new j30("isActivated", kdVarArr3, pk3Var3, false, 1);
            } else if (Boolean.class.equals(cls)) {
                j30Var3 = new j30("isActivated", kdVarArr3, pk3Var3, false, 2);
            } else {
                j30Var3 = Boolean.class.equals(String.class) ? new j30("isActivated", kdVarArr3, pk3Var3, false, 4) : new im("isActivated", kdVarArr3, pk3Var3, 1);
            }
            linkedHashMap.put("isActivated", j30Var3);
            mf4 mf4VarM = lf4Var.m();
            Trace.endSection();
            return mf4VarM;
        } catch (Throwable th3) {
            Trace.endSection();
            throw th3;
        }
    }
}
