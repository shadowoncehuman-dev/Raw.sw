package defpackage;

import android.os.Trace;
import expo.modules.kotlin.jni.JavaScriptObject;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lwu0;", "Lhf4;", "<init>", "()V", "Lmf4;", "definition", "()Lmf4;", "expo-modules-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class wu0 extends hf4 {
    public final mf4 definition() {
        h56 h56Var;
        Object z46Var;
        Object z46Var2;
        Object z46Var3;
        Object z46Var4;
        Object z46Var5;
        String str;
        im imVar;
        j30 j30Var;
        Object z46Var6;
        bv0.u(".ModuleDefinition", "[ExpoModulesCore] ", wu0.class);
        try {
            lf4 lf4Var = new lf4(this, false);
            LinkedHashMap linkedHashMap = ((ru4) lf4Var).d;
            LinkedHashMap linkedHashMap2 = ((ru4) lf4Var).h;
            ih7 ih7Var = ((ru4) lf4Var).a;
            pd5 pd5Var = new pd5("expoModulesCoreVersion");
            kd[] kdVarArr = new kd[0];
            LinkedHashMap linkedHashMap3 = j56.a;
            h56 h56Var2 = (h56) linkedHashMap3.get(Map.class);
            if (h56Var2 != null) {
                h56Var = h56Var2;
            } else {
                x93 x93VarS = un2.s(Map.class);
                if (x93VarS == null) {
                    x93VarS = un2.w(Map.class, null);
                }
                h56Var = new h56(x93VarS);
                linkedHashMap3.put(Map.class, h56Var);
            }
            pd5Var.b = new u47("get", kdVarArr, h56Var, new zp(8));
            linkedHashMap2.put("expoModulesCoreVersion", pd5Var);
            pd5 pd5Var2 = new pd5("cacheDir");
            kd[] kdVarArr2 = new kd[0];
            h56 h56Var3 = (h56) linkedHashMap3.get(String.class);
            if (h56Var3 == null) {
                x93 x93VarS2 = un2.s(String.class);
                if (x93VarS2 == null) {
                    x93VarS2 = un2.w(String.class, null);
                }
                h56 h56Var4 = new h56(x93VarS2);
                linkedHashMap3.put(String.class, h56Var4);
                h56Var3 = h56Var4;
            }
            pd5Var2.b = new u47("get", kdVarArr2, h56Var3, new uu0(this, 3));
            linkedHashMap2.put("cacheDir", pd5Var2);
            pd5 pd5Var3 = new pd5("documentsDir");
            kd[] kdVarArr3 = new kd[0];
            h56 h56Var5 = (h56) linkedHashMap3.get(String.class);
            if (h56Var5 == null) {
                x93 x93VarS3 = un2.s(String.class);
                if (x93VarS3 == null) {
                    x93VarS3 = un2.w(String.class, null);
                }
                h56 h56Var6 = new h56(x93VarS3);
                linkedHashMap3.put(String.class, h56Var6);
                h56Var5 = h56Var6;
            }
            pd5Var3.b = new u47("get", kdVarArr3, h56Var5, new uu0(this, 4));
            linkedHashMap2.put("documentsDir", pd5Var3);
            pd5 pd5Var4 = new pd5("isRunningOnQuest");
            kd[] kdVarArr4 = new kd[0];
            h56 h56Var7 = (h56) linkedHashMap3.get(Boolean.class);
            if (h56Var7 == null) {
                x93 x93VarS4 = un2.s(Boolean.class);
                if (x93VarS4 == null) {
                    x93VarS4 = un2.w(Boolean.class, null);
                }
                h56 h56Var8 = new h56(x93VarS4);
                linkedHashMap3.put(Boolean.class, h56Var8);
                h56Var7 = h56Var8;
            }
            pd5Var4.b = new u47("get", kdVarArr4, h56Var7, new zp(9));
            linkedHashMap2.put("isRunningOnQuest", pd5Var4);
            kd[] kdVarArr5 = new kd[0];
            h56 h56Var9 = (h56) linkedHashMap3.get(Object.class);
            if (h56Var9 == null) {
                x93 x93VarS5 = un2.s(Object.class);
                if (x93VarS5 == null) {
                    x93VarS5 = un2.w(Object.class, null);
                }
                h56 h56Var10 = new h56(x93VarS5);
                linkedHashMap3.put(Object.class, h56Var10);
                h56Var9 = h56Var10;
            }
            linkedHashMap.put("uuidv4", new u47("uuidv4", kdVarArr5, h56Var9, new zp(7)));
            Map map = od.a;
            kd kdVar = (kd) od.a.get(new Pair(iz5.a.b(String.class), Boolean.FALSE));
            if (kdVar == null) {
                try {
                    z46Var = new lh7(q40.H(kz4.i), xp.Y);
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
            kd kdVar2 = kdVar;
            Map map2 = od.a;
            kd kdVar3 = (kd) od.a.get(new Pair(iz5.a.b(String.class), Boolean.FALSE));
            if (kdVar3 == null) {
                try {
                    z46Var2 = new lh7(q40.H(kz4.i), xp.Z);
                } catch (Throwable th2) {
                    z46Var2 = new z46(th2);
                }
                if (z46Var2 instanceof z46) {
                    z46Var2 = null;
                }
                lh7 lh7VarG2 = (lh7) z46Var2;
                if (lh7VarG2 == null) {
                    lh7VarG2 = x78.G(iz5.d(String.class));
                }
                kdVar3 = new kd(lh7VarG2, ih7Var);
            }
            kd[] kdVarArr6 = {kdVar2, kdVar3};
            LinkedHashMap linkedHashMap4 = j56.a;
            h56 h56Var11 = (h56) linkedHashMap4.get(String.class);
            if (h56Var11 == null) {
                x93 x93VarS6 = un2.s(String.class);
                if (x93VarS6 == null) {
                    x93VarS6 = un2.w(String.class, null);
                }
                h56 h56Var12 = new h56(x93VarS6);
                linkedHashMap4.put(String.class, h56Var12);
                h56Var11 = h56Var12;
            }
            linkedHashMap.put("uuidv5", new u47("uuidv5", kdVarArr6, h56Var11, new zp(6)));
            Map map3 = od.a;
            kd kdVar4 = (kd) od.a.get(new Pair(iz5.a.b(String.class), Boolean.FALSE));
            if (kdVar4 == null) {
                try {
                    z46Var3 = new lh7(q40.H(kz4.i), xp.a0);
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
                kdVar4 = new kd(lh7VarG3, ih7Var);
            }
            kd kdVar5 = kdVar4;
            Map map4 = od.a;
            kd kdVar6 = (kd) od.a.get(new Pair(iz5.a.b(String.class), Boolean.TRUE));
            if (kdVar6 == null) {
                try {
                    z46Var4 = new lh7(q40.H(kz4.j), xp.b0);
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
                kdVar6 = new kd(lh7VarG4, ih7Var);
            }
            kd[] kdVarArr7 = {kdVar5, kdVar6};
            LinkedHashMap linkedHashMap5 = j56.a;
            h56 h56Var13 = (h56) linkedHashMap5.get(Map.class);
            if (h56Var13 == null) {
                x93 x93VarS7 = un2.s(Map.class);
                if (x93VarS7 == null) {
                    x93VarS7 = un2.w(Map.class, null);
                }
                h56 h56Var14 = new h56(x93VarS7);
                linkedHashMap5.put(Map.class, h56Var14);
                h56Var13 = h56Var14;
            }
            linkedHashMap.put("getViewConfig", new u47("getViewConfig", kdVarArr7, h56Var13, new uu0(this, 1)));
            String str2 = "reloadAppAsync";
            if (String.class.equals(cd5.class)) {
                imVar = new im("reloadAppAsync", new kd[0], new nd2(this, 2), 0);
            } else {
                Map map5 = od.a;
                kd kdVar7 = (kd) od.a.get(new Pair(iz5.a.b(String.class), Boolean.FALSE));
                if (kdVar7 == null) {
                    try {
                        z46Var5 = new lh7(q40.H(kz4.i), xp.X);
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
                    kdVar7 = new kd(lh7VarG5, ih7Var);
                }
                kd[] kdVarArr8 = {kdVar7};
                uu0 uu0Var = new uu0(this, 0);
                if (Unit.class.equals(Integer.TYPE)) {
                    str = "reloadAppAsync";
                    j30Var = new j30(str, kdVarArr8, uu0Var, false, 3);
                    imVar = j30Var;
                    str2 = str;
                } else {
                    str = "reloadAppAsync";
                    if (Unit.class.equals(Boolean.TYPE)) {
                        j30Var = new j30(str, kdVarArr8, uu0Var, false, 0);
                        imVar = j30Var;
                        str2 = str;
                    } else if (Unit.class.equals(Double.TYPE)) {
                        j30Var = new j30(str, kdVarArr8, uu0Var, false, 1);
                        imVar = j30Var;
                        str2 = str;
                    } else if (Unit.class.equals(Float.TYPE)) {
                        j30Var = new j30(str, kdVarArr8, uu0Var, false, 2);
                        imVar = j30Var;
                        str2 = str;
                    } else if (Unit.class.equals(String.class)) {
                        str2 = str;
                        imVar = new j30(str, kdVarArr8, uu0Var, false, 4);
                    } else {
                        str2 = str;
                        imVar = new im(str2, kdVarArr8, uu0Var, 1);
                    }
                }
            }
            ((ru4) lf4Var).f.put(str2, imVar);
            Map map6 = od.a;
            kd kdVar8 = (kd) od.a.get(new Pair(iz5.a.b(JavaScriptObject.class), Boolean.FALSE));
            if (kdVar8 == null) {
                try {
                    z46Var6 = new lh7(q40.H(kz4.a(JavaScriptObject.class, false, null)), vu0.y);
                } catch (Throwable th6) {
                    z46Var6 = new z46(th6);
                }
                if (z46Var6 instanceof z46) {
                    z46Var6 = null;
                }
                lh7 lh7VarG6 = (lh7) z46Var6;
                if (lh7VarG6 == null) {
                    lh7VarG6 = x78.G(iz5.d(JavaScriptObject.class));
                }
                kdVar8 = new kd(lh7VarG6, ih7Var);
            }
            kd[] kdVarArr9 = {kdVar8};
            LinkedHashMap linkedHashMap6 = j56.a;
            h56 h56Var15 = (h56) linkedHashMap6.get(Unit.class);
            if (h56Var15 == null) {
                x93 x93VarS8 = un2.s(Unit.class);
                if (x93VarS8 == null) {
                    x93VarS8 = un2.w(Unit.class, null);
                }
                h56 h56Var16 = new h56(x93VarS8);
                linkedHashMap6.put(Unit.class, h56Var16);
                h56Var15 = h56Var16;
            }
            linkedHashMap.put("installOnUIRuntime", new u47("installOnUIRuntime", kdVarArr9, h56Var15, new uu0(this, 2)));
            mf4 mf4VarM = lf4Var.m();
            Trace.endSection();
            return mf4VarM;
        } catch (Throwable th7) {
            Trace.endSection();
            throw th7;
        }
    }
}
