package defpackage;

import android.os.Trace;
import com.facebook.imageutils.JfifUtil;
import com.facebook.react.bridge.ReactApplicationContext;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0002\u0007\bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lbh1;", "Lhf4;", "<init>", "()V", "Lmf4;", "definition", "()Lmf4;", "yg1", "lp1", "expo-device_release"}, k = 1, mv = {2, 2, JfifUtil.MARKER_ESCAPE_BYTE}, xi = 48)
public final class bh1 extends hf4 {
    public final ReactApplicationContext a() {
        ReactApplicationContext reactApplicationContextF = getAppContext().b.f();
        if (reactApplicationContextF != null) {
            return reactApplicationContextF;
        }
        of7.o();
        return null;
    }

    @Override // defpackage.hf4
    public final mf4 definition() {
        String str;
        im imVar;
        j30 j30Var;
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
        String str6;
        im imVar6;
        j30 j30Var6;
        Object z46Var;
        String str7;
        String str8;
        im imVar7;
        j30 j30Var7;
        Class cls = Integer.TYPE;
        bv0.u(".ModuleDefinition", "[ExpoModulesCore] ", bh1.class);
        try {
            lf4 lf4Var = new lf4(this, false);
            LinkedHashMap linkedHashMap = ((ru4) lf4Var).f;
            LinkedHashMap linkedHashMap2 = ((ru4) lf4Var).i;
            lf4Var.l = "ExpoDevice";
            oq0 oq0Var = new oq0("isDevice");
            oq0Var.b = new tu7(16);
            linkedHashMap2.put("isDevice", oq0Var);
            oq0 oq0Var2 = new oq0("brand");
            oq0Var2.b = new tu7(17);
            linkedHashMap2.put("brand", oq0Var2);
            oq0 oq0Var3 = new oq0("manufacturer");
            oq0Var3.b = new tu7(18);
            linkedHashMap2.put("manufacturer", oq0Var3);
            oq0 oq0Var4 = new oq0("modelName");
            oq0Var4.b = new tu7(19);
            linkedHashMap2.put("modelName", oq0Var4);
            oq0 oq0Var5 = new oq0("designName");
            oq0Var5.b = new tu7(20);
            linkedHashMap2.put("designName", oq0Var5);
            oq0 oq0Var6 = new oq0("productName");
            oq0Var6.b = new tu7(21);
            linkedHashMap2.put("productName", oq0Var6);
            oq0 oq0Var7 = new oq0("deviceYearClass");
            oq0Var7.b = new ah1(this, 1);
            linkedHashMap2.put("deviceYearClass", oq0Var7);
            oq0 oq0Var8 = new oq0("totalMemory");
            oq0Var8.b = new ah1(this, 2);
            linkedHashMap2.put("totalMemory", oq0Var8);
            oq0 oq0Var9 = new oq0("deviceType");
            oq0Var9.b = new ah1(this, 3);
            linkedHashMap2.put("deviceType", oq0Var9);
            oq0 oq0Var10 = new oq0("supportedCpuArchitectures");
            oq0Var10.b = new tu7(9);
            linkedHashMap2.put("supportedCpuArchitectures", oq0Var10);
            oq0 oq0Var11 = new oq0("osName");
            oq0Var11.b = new tu7(10, this);
            linkedHashMap2.put("osName", oq0Var11);
            oq0 oq0Var12 = new oq0("osVersion");
            oq0Var12.b = new tu7(11);
            linkedHashMap2.put("osVersion", oq0Var12);
            oq0 oq0Var13 = new oq0("osBuildId");
            oq0Var13.b = new tu7(12);
            linkedHashMap2.put("osBuildId", oq0Var13);
            oq0 oq0Var14 = new oq0("osInternalBuildId");
            oq0Var14.b = new tu7(13);
            linkedHashMap2.put("osInternalBuildId", oq0Var14);
            oq0 oq0Var15 = new oq0("osBuildFingerprint");
            oq0Var15.b = new tu7(14);
            linkedHashMap2.put("osBuildFingerprint", oq0Var15);
            oq0 oq0Var16 = new oq0("platformApiLevel");
            oq0Var16.b = new tu7(15);
            linkedHashMap2.put("platformApiLevel", oq0Var16);
            oq0 oq0Var17 = new oq0("deviceName");
            oq0Var17.b = new ah1(this, 0);
            linkedHashMap2.put("deviceName", oq0Var17);
            kd[] kdVarArr = new kd[0];
            zg1 zg1Var = new zg1(this, 0);
            boolean zEquals = Integer.class.equals(cls);
            Class cls2 = Float.TYPE;
            Class cls3 = Double.TYPE;
            Class cls4 = Boolean.TYPE;
            if (zEquals) {
                j30Var = new j30("getDeviceTypeAsync", kdVarArr, zg1Var, false, 3);
                imVar = j30Var;
                str = "getDeviceTypeAsync";
            } else if (Integer.class.equals(cls4)) {
                j30Var = new j30("getDeviceTypeAsync", kdVarArr, zg1Var, false, 0);
                imVar = j30Var;
                str = "getDeviceTypeAsync";
            } else if (Integer.class.equals(cls3)) {
                j30Var = new j30("getDeviceTypeAsync", kdVarArr, zg1Var, false, 1);
                imVar = j30Var;
                str = "getDeviceTypeAsync";
            } else if (Integer.class.equals(cls2)) {
                j30Var = new j30("getDeviceTypeAsync", kdVarArr, zg1Var, false, 2);
                imVar = j30Var;
                str = "getDeviceTypeAsync";
            } else if (Integer.class.equals(String.class)) {
                j30 j30Var8 = new j30("getDeviceTypeAsync", kdVarArr, zg1Var, false, 4);
                str = "getDeviceTypeAsync";
                imVar = j30Var8;
            } else {
                str = "getDeviceTypeAsync";
                imVar = new im(str, kdVarArr, zg1Var, 1);
            }
            linkedHashMap.put(str, imVar);
            kd[] kdVarArr2 = new kd[0];
            zp zpVar = new zp(12);
            if (Double.class.equals(cls)) {
                j30Var2 = new j30("getUptimeAsync", kdVarArr2, zpVar, false, 3);
                imVar2 = j30Var2;
                str2 = "getUptimeAsync";
            } else if (Double.class.equals(cls4)) {
                j30Var2 = new j30("getUptimeAsync", kdVarArr2, zpVar, false, 0);
                imVar2 = j30Var2;
                str2 = "getUptimeAsync";
            } else if (Double.class.equals(cls3)) {
                j30Var2 = new j30("getUptimeAsync", kdVarArr2, zpVar, false, 1);
                imVar2 = j30Var2;
                str2 = "getUptimeAsync";
            } else if (Double.class.equals(cls2)) {
                j30Var2 = new j30("getUptimeAsync", kdVarArr2, zpVar, false, 2);
                imVar2 = j30Var2;
                str2 = "getUptimeAsync";
            } else if (Double.class.equals(String.class)) {
                j30 j30Var9 = new j30("getUptimeAsync", kdVarArr2, zpVar, false, 4);
                str2 = "getUptimeAsync";
                imVar2 = j30Var9;
            } else {
                str2 = "getUptimeAsync";
                imVar2 = new im(str2, kdVarArr2, zpVar, 1);
            }
            linkedHashMap.put(str2, imVar2);
            kd[] kdVarArr3 = new kd[0];
            zp zpVar2 = new zp(13);
            if (Double.class.equals(cls)) {
                j30Var3 = new j30("getMaxMemoryAsync", kdVarArr3, zpVar2, false, 3);
                imVar3 = j30Var3;
                str3 = "getMaxMemoryAsync";
            } else if (Double.class.equals(cls4)) {
                j30Var3 = new j30("getMaxMemoryAsync", kdVarArr3, zpVar2, false, 0);
                imVar3 = j30Var3;
                str3 = "getMaxMemoryAsync";
            } else if (Double.class.equals(cls3)) {
                j30Var3 = new j30("getMaxMemoryAsync", kdVarArr3, zpVar2, false, 1);
                imVar3 = j30Var3;
                str3 = "getMaxMemoryAsync";
            } else if (Double.class.equals(cls2)) {
                j30Var3 = new j30("getMaxMemoryAsync", kdVarArr3, zpVar2, false, 2);
                imVar3 = j30Var3;
                str3 = "getMaxMemoryAsync";
            } else if (Double.class.equals(String.class)) {
                str3 = "getMaxMemoryAsync";
                imVar3 = new j30("getMaxMemoryAsync", kdVarArr3, zpVar2, false, 4);
            } else {
                str3 = "getMaxMemoryAsync";
                imVar3 = new im(str3, kdVarArr3, zpVar2, 1);
            }
            linkedHashMap.put(str3, imVar3);
            kd[] kdVarArr4 = new kd[0];
            zp zpVar3 = new zp(14);
            if (Boolean.class.equals(cls)) {
                j30Var4 = new j30("isRootedExperimentalAsync", kdVarArr4, zpVar3, false, 3);
                imVar4 = j30Var4;
                str4 = "isRootedExperimentalAsync";
            } else if (Boolean.class.equals(cls4)) {
                j30Var4 = new j30("isRootedExperimentalAsync", kdVarArr4, zpVar3, false, 0);
                imVar4 = j30Var4;
                str4 = "isRootedExperimentalAsync";
            } else if (Boolean.class.equals(cls3)) {
                j30Var4 = new j30("isRootedExperimentalAsync", kdVarArr4, zpVar3, false, 1);
                imVar4 = j30Var4;
                str4 = "isRootedExperimentalAsync";
            } else if (Boolean.class.equals(cls2)) {
                j30Var4 = new j30("isRootedExperimentalAsync", kdVarArr4, zpVar3, false, 2);
                imVar4 = j30Var4;
                str4 = "isRootedExperimentalAsync";
            } else if (Boolean.class.equals(String.class)) {
                j30 j30Var10 = new j30("isRootedExperimentalAsync", kdVarArr4, zpVar3, false, 4);
                str4 = "isRootedExperimentalAsync";
                imVar4 = j30Var10;
            } else {
                str4 = "isRootedExperimentalAsync";
                imVar4 = new im(str4, kdVarArr4, zpVar3, 1);
            }
            linkedHashMap.put(str4, imVar4);
            kd[] kdVarArr5 = new kd[0];
            zg1 zg1Var2 = new zg1(this, 1);
            if (Boolean.class.equals(cls)) {
                j30Var5 = new j30("isSideLoadingEnabledAsync", kdVarArr5, zg1Var2, false, 3);
                imVar5 = j30Var5;
                str5 = "isSideLoadingEnabledAsync";
            } else if (Boolean.class.equals(cls4)) {
                j30Var5 = new j30("isSideLoadingEnabledAsync", kdVarArr5, zg1Var2, false, 0);
                imVar5 = j30Var5;
                str5 = "isSideLoadingEnabledAsync";
            } else if (Boolean.class.equals(cls3)) {
                j30Var5 = new j30("isSideLoadingEnabledAsync", kdVarArr5, zg1Var2, false, 1);
                imVar5 = j30Var5;
                str5 = "isSideLoadingEnabledAsync";
            } else if (Boolean.class.equals(cls2)) {
                j30Var5 = new j30("isSideLoadingEnabledAsync", kdVarArr5, zg1Var2, false, 2);
                imVar5 = j30Var5;
                str5 = "isSideLoadingEnabledAsync";
            } else if (Boolean.class.equals(String.class)) {
                j30 j30Var11 = new j30("isSideLoadingEnabledAsync", kdVarArr5, zg1Var2, false, 4);
                str5 = "isSideLoadingEnabledAsync";
                imVar5 = j30Var11;
            } else {
                str5 = "isSideLoadingEnabledAsync";
                imVar5 = new im(str5, kdVarArr5, zg1Var2, 1);
            }
            linkedHashMap.put(str5, imVar5);
            kd[] kdVarArr6 = new kd[0];
            zg1 zg1Var3 = new zg1(this, 2);
            if (List.class.equals(cls)) {
                j30Var6 = new j30("getPlatformFeaturesAsync", kdVarArr6, zg1Var3, false, 3);
                imVar6 = j30Var6;
                str6 = "getPlatformFeaturesAsync";
            } else if (List.class.equals(cls4)) {
                j30Var6 = new j30("getPlatformFeaturesAsync", kdVarArr6, zg1Var3, false, 0);
                imVar6 = j30Var6;
                str6 = "getPlatformFeaturesAsync";
            } else if (List.class.equals(cls3)) {
                j30Var6 = new j30("getPlatformFeaturesAsync", kdVarArr6, zg1Var3, false, 1);
                imVar6 = j30Var6;
                str6 = "getPlatformFeaturesAsync";
            } else if (List.class.equals(cls2)) {
                j30Var6 = new j30("getPlatformFeaturesAsync", kdVarArr6, zg1Var3, false, 2);
                imVar6 = j30Var6;
                str6 = "getPlatformFeaturesAsync";
            } else if (List.class.equals(String.class)) {
                j30 j30Var12 = new j30("getPlatformFeaturesAsync", kdVarArr6, zg1Var3, false, 4);
                str6 = "getPlatformFeaturesAsync";
                imVar6 = j30Var12;
            } else {
                str6 = "getPlatformFeaturesAsync";
                imVar6 = new im(str6, kdVarArr6, zg1Var3, 1);
            }
            linkedHashMap.put(str6, imVar6);
            if (String.class.equals(cd5.class)) {
                imVar7 = new im("hasPlatformFeatureAsync", new kd[0], new nd2(this, 3), 0);
                str8 = "hasPlatformFeatureAsync";
            } else {
                ih7 ih7Var = ((ru4) lf4Var).a;
                Map map = od.a;
                kd kdVar = (kd) od.a.get(new Pair(iz5.a.b(String.class), Boolean.FALSE));
                if (kdVar == null) {
                    try {
                        z46Var = new lh7(q40.H(kz4.i), vu0.B);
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
                kd[] kdVarArr7 = {kdVar};
                zg1 zg1Var4 = new zg1(this, 3);
                if (Boolean.class.equals(cls)) {
                    str7 = "hasPlatformFeatureAsync";
                    j30Var7 = new j30(str7, kdVarArr7, zg1Var4, false, 3);
                    imVar7 = j30Var7;
                    str8 = str7;
                } else {
                    str7 = "hasPlatformFeatureAsync";
                    if (Boolean.class.equals(cls4)) {
                        j30Var7 = new j30(str7, kdVarArr7, zg1Var4, false, 0);
                        imVar7 = j30Var7;
                        str8 = str7;
                    } else if (Boolean.class.equals(cls3)) {
                        j30Var7 = new j30(str7, kdVarArr7, zg1Var4, false, 1);
                        imVar7 = j30Var7;
                        str8 = str7;
                    } else if (Boolean.class.equals(cls2)) {
                        j30Var7 = new j30(str7, kdVarArr7, zg1Var4, false, 2);
                        imVar7 = j30Var7;
                        str8 = str7;
                    } else if (Boolean.class.equals(String.class)) {
                        str8 = str7;
                        imVar7 = new j30(str7, kdVarArr7, zg1Var4, false, 4);
                    } else {
                        str8 = str7;
                        imVar7 = new im(str8, kdVarArr7, zg1Var4, 1);
                    }
                }
            }
            linkedHashMap.put(str8, imVar7);
            mf4 mf4VarM = lf4Var.m();
            Trace.endSection();
            return mf4VarM;
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }
}
