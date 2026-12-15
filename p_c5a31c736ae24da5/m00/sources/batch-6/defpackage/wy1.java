package defpackage;

import com.facebook.react.bridge.ReactApplicationContext;
import expo.modules.fetch.NativeRequest;
import expo.modules.fetch.NativeRequestInit;
import expo.modules.fetch.NativeResponse;
import java.net.URL;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lwy1;", "Lhf4;", "<init>", "()V", "Lmf4;", "definition", "()Lmf4;", "expo_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class wy1 extends hf4 {
    public static final /* synthetic */ int e = 0;
    public final z47 a = new z47(new qy1(this, 0));
    public final z47 b = new z47(new qy1(this, 1));
    public final z47 c = new z47(new qy1(this, 2));
    public final z47 d = new z47(new qy1(this, 3));

    public final ReactApplicationContext a() {
        ReactApplicationContext reactApplicationContextF = getAppContext().b.f();
        if (reactApplicationContextF == null) {
            reactApplicationContextF = null;
        }
        if (reactApplicationContextF != null) {
            return reactApplicationContextF;
        }
        of7.o();
        return null;
    }

    public final mf4 definition() {
        im j30Var;
        im imVar;
        Object objF;
        Object objF2;
        kd kdVar;
        im imVar2;
        Object objF3;
        Object objF4;
        kd kdVar2;
        Object objF5;
        tw j30Var2;
        Class cls;
        Object objF6;
        kd kdVar3;
        Object objF7;
        kd kdVar4;
        Object objF8;
        kd kdVar5;
        Throwable th;
        Class cls2;
        Object objF9;
        kd kdVar6;
        im j30Var3;
        im imVar3;
        Object objF10;
        Object objF11;
        Object objF12;
        Object objF13;
        Object objF14;
        xq7.f("[ExpoModulesCore] ".concat(wy1.class + ".ModuleDefinition"));
        try {
            lf4 lf4Var = new lf4(this);
            lf4Var.k("ExpoFetchModule");
            LinkedHashMap linkedHashMapO = lf4Var.o();
            fv1 fv1Var = fv1.x;
            linkedHashMapO.put(fv1Var, new fz(fv1Var, new uy1(this, 0)));
            boolean zD = t73.d(byte[].class, cd5.class);
            Class cls3 = Float.TYPE;
            Class cls4 = Double.TYPE;
            Class cls5 = Boolean.TYPE;
            Class cls6 = Integer.TYPE;
            if (zD) {
                imVar = new im("unstable_createBlobData", new kd[0], new sy1(this, 0), 0);
            } else {
                ih7 ih7VarH = lf4Var.h();
                Map map = od.a;
                kd kdVar7 = (kd) od.a().get(new Pair(iz5.a(byte[].class), Boolean.FALSE));
                if (kdVar7 == null) {
                    try {
                        objF = new lh7(q40.H(kz4.a(byte[].class, false, null)), vu0.V);
                    } catch (Throwable th2) {
                        objF = tn2.f(th2);
                    }
                    if (a56.b(objF)) {
                        objF = null;
                    }
                    lh7 lh7VarG = (lh7) objF;
                    if (lh7VarG == null) {
                        lh7VarG = x78.G(iz5.d(byte[].class));
                    }
                    kdVar7 = new kd(lh7VarG, ih7VarH);
                }
                kd[] kdVarArr = {kdVar7};
                ty1 ty1Var = new ty1(this, 0);
                if (t73.d(String.class, cls6)) {
                    j30Var = new j30("unstable_createBlobData", kdVarArr, ty1Var, 3);
                } else if (t73.d(String.class, cls5)) {
                    j30Var = new j30("unstable_createBlobData", kdVarArr, ty1Var, 0);
                } else if (t73.d(String.class, cls4)) {
                    j30Var = new j30("unstable_createBlobData", kdVarArr, ty1Var, 1);
                } else if (t73.d(String.class, cls3)) {
                    j30Var = new j30("unstable_createBlobData", kdVarArr, ty1Var, 2);
                } else {
                    j30Var = t73.d(String.class, String.class) ? new j30("unstable_createBlobData", kdVarArr, ty1Var, 4) : new im("unstable_createBlobData", kdVarArr, ty1Var, 1);
                }
                imVar = j30Var;
            }
            lf4Var.f().put("unstable_createBlobData", imVar);
            LinkedHashMap linkedHashMapO2 = lf4Var.o();
            fv1 fv1Var2 = fv1.y;
            linkedHashMapO2.put(fv1Var2, new fz(fv1Var2, new uy1(this, 1)));
            nh3 nh3VarA = iz5.a(NativeResponse.class);
            hf4 hf4VarP = lf4Var.p();
            if (hf4VarP == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            mh appContext = hf4VarP.getAppContext();
            String simpleName = yh7.q(nh3VarA).getSimpleName();
            Map map2 = od.a;
            kd kdVar8 = (kd) od.a().get(new Pair(iz5.a(NativeResponse.class), Boolean.FALSE));
            if (kdVar8 != null) {
                kdVar = kdVar8;
            } else {
                try {
                    objF2 = new lh7(q40.H(kz4.a(NativeResponse.class, false, null)), vu0.W);
                } catch (Throwable th3) {
                    objF2 = tn2.f(th3);
                }
                if (a56.b(objF2)) {
                    objF2 = null;
                }
                lh7 lh7VarG2 = (lh7) objF2;
                if (lh7VarG2 == null) {
                    lh7VarG2 = x78.G(iz5.d(NativeResponse.class));
                }
                kdVar = new kd(lh7VarG2, null);
            }
            ih0 ih0Var = new ih0(appContext, simpleName, nh3VarA, kdVar, lf4Var.h());
            kd[] kdVarArr2 = new kd[0];
            h56 h56Var = (h56) j56.a().get(Object.class);
            if (h56Var == null) {
                x93 x93VarS = un2.s(Object.class);
                if (x93VarS == null) {
                    x93VarS = un2.w(Object.class, null);
                }
                h56 h56Var2 = new h56(x93VarS);
                j56.a().put(Object.class, h56Var2);
                h56Var = h56Var2;
            }
            ih0Var.n(new u47("constructor", kdVarArr2, h56Var, new ty1(this, 1)));
            if (t73.d(NativeResponse.class, cd5.class)) {
                imVar2 = new im("startStreaming", new kd[0], new ru7(8), 0);
            } else {
                ih7 ih7VarH2 = ih0Var.h();
                Map map3 = od.a;
                kd kdVar9 = (kd) od.a().get(new Pair(iz5.a(NativeResponse.class), Boolean.FALSE));
                if (kdVar9 == null) {
                    try {
                        objF3 = new lh7(q40.H(kz4.a(NativeResponse.class, false, null)), vu0.Y);
                    } catch (Throwable th4) {
                        objF3 = tn2.f(th4);
                    }
                    if (a56.b(objF3)) {
                        objF3 = null;
                    }
                    lh7 lh7VarG3 = (lh7) objF3;
                    if (lh7VarG3 == null) {
                        lh7VarG3 = x78.G(iz5.d(NativeResponse.class));
                    }
                    kdVar9 = new kd(lh7VarG3, ih7VarH2);
                }
                imVar2 = new im("startStreaming", new kd[]{kdVar9}, new zp(21), 1);
            }
            ih0Var.f().put("startStreaming", imVar2);
            ih7 ih7VarH3 = ih0Var.h();
            Map map4 = od.a;
            kd kdVar10 = (kd) od.a().get(new Pair(iz5.a(NativeResponse.class), Boolean.FALSE));
            if (kdVar10 != null) {
                kdVar2 = kdVar10;
            } else {
                try {
                    objF4 = new lh7(q40.H(kz4.a(NativeResponse.class, false, null)), vu0.Z);
                } catch (Throwable th5) {
                    objF4 = tn2.f(th5);
                }
                if (a56.b(objF4)) {
                    objF4 = null;
                }
                lh7 lh7VarG4 = (lh7) objF4;
                if (lh7VarG4 == null) {
                    lh7VarG4 = x78.G(iz5.d(NativeResponse.class));
                }
                kdVar2 = new kd(lh7VarG4, ih7VarH3);
            }
            Map map5 = od.a;
            kd kdVar11 = (kd) od.a().get(new Pair(iz5.a(String.class), Boolean.FALSE));
            if (kdVar11 == null) {
                try {
                    objF5 = new lh7(q40.H(kz4.i), vu0.a0);
                } catch (Throwable th6) {
                    objF5 = tn2.f(th6);
                }
                if (a56.b(objF5)) {
                    objF5 = null;
                }
                lh7 lh7VarG5 = (lh7) objF5;
                if (lh7VarG5 == null) {
                    lh7VarG5 = x78.G(iz5.d(String.class));
                }
                kdVar11 = new kd(lh7VarG5, ih7VarH3);
            }
            kd[] kdVarArr3 = {kdVar2, kdVar11};
            zp zpVar = new zp(22);
            if (t73.d(Unit.class, cls6)) {
                j30Var2 = new j30("cancelStreaming", kdVarArr3, zpVar, 3);
            } else if (t73.d(Unit.class, cls5)) {
                j30Var2 = new j30("cancelStreaming", kdVarArr3, zpVar, 0);
            } else if (t73.d(Unit.class, cls4)) {
                j30Var2 = new j30("cancelStreaming", kdVarArr3, zpVar, 1);
            } else if (t73.d(Unit.class, cls3)) {
                j30Var2 = new j30("cancelStreaming", kdVarArr3, zpVar, 2);
            } else {
                j30Var2 = t73.d(Unit.class, String.class) ? new j30("cancelStreaming", kdVarArr3, zpVar, 4) : new im("cancelStreaming", kdVarArr3, zpVar, 1);
            }
            ih0Var.f().put("cancelStreaming", j30Var2);
            qd5 qd5Var = new qd5(ih0Var.m().a(), "bodyUsed");
            kd[] kdVarArr4 = {new kd(qd5Var.c())};
            h56 h56Var3 = (h56) j56.a().get(Boolean.class);
            if (h56Var3 == null) {
                x93 x93VarS2 = un2.s(Boolean.class);
                if (x93VarS2 == null) {
                    x93VarS2 = un2.w(Boolean.class, null);
                }
                h56 h56Var4 = new h56(x93VarS2);
                j56.a().put(Boolean.class, h56Var4);
                h56Var3 = h56Var4;
            }
            u47 u47Var = new u47("get", kdVarArr4, h56Var3, new zp(23));
            u47Var.f(qd5Var.c());
            u47Var.e();
            qd5Var.a(u47Var);
            ih0Var.i().put("bodyUsed", qd5Var);
            qd5 qd5Var2 = new qd5(ih0Var.m().a(), "_rawHeaders");
            kd[] kdVarArr5 = {new kd(qd5Var2.c())};
            h56 h56Var5 = (h56) j56.a().get(List.class);
            if (h56Var5 == null) {
                x93 x93VarS3 = un2.s(List.class);
                if (x93VarS3 == null) {
                    x93VarS3 = un2.w(List.class, null);
                }
                h56 h56Var6 = new h56(x93VarS3);
                j56.a().put(List.class, h56Var6);
                h56Var5 = h56Var6;
            }
            u47 u47Var2 = new u47("get", kdVarArr5, h56Var5, new zp(24));
            u47Var2.f(qd5Var2.c());
            u47Var2.e();
            qd5Var2.a(u47Var2);
            ih0Var.i().put("_rawHeaders", qd5Var2);
            qd5 qd5Var3 = new qd5(ih0Var.m().a(), "status");
            kd[] kdVarArr6 = {new kd(qd5Var3.c())};
            h56 h56Var7 = (h56) j56.a().get(Integer.class);
            if (h56Var7 == null) {
                x93 x93VarS4 = un2.s(Integer.class);
                if (x93VarS4 == null) {
                    x93VarS4 = un2.w(Integer.class, null);
                }
                h56 h56Var8 = new h56(x93VarS4);
                j56.a().put(Integer.class, h56Var8);
                h56Var7 = h56Var8;
            }
            u47 u47Var3 = new u47("get", kdVarArr6, h56Var7, new zp(25));
            u47Var3.f(qd5Var3.c());
            u47Var3.e();
            qd5Var3.a(u47Var3);
            ih0Var.i().put("status", qd5Var3);
            qd5 qd5Var4 = new qd5(ih0Var.m().a(), "statusText");
            kd[] kdVarArr7 = {new kd(qd5Var4.c())};
            h56 h56Var9 = (h56) j56.a().get(String.class);
            if (h56Var9 == null) {
                x93 x93VarS5 = un2.s(String.class);
                if (x93VarS5 == null) {
                    x93VarS5 = un2.w(String.class, null);
                }
                h56 h56Var10 = new h56(x93VarS5);
                j56.a().put(String.class, h56Var10);
                h56Var9 = h56Var10;
            }
            u47 u47Var4 = new u47("get", kdVarArr7, h56Var9, new zp(26));
            u47Var4.f(qd5Var4.c());
            u47Var4.e();
            qd5Var4.a(u47Var4);
            ih0Var.i().put("statusText", qd5Var4);
            qd5 qd5Var5 = new qd5(ih0Var.m().a(), "url");
            kd[] kdVarArr8 = {new kd(qd5Var5.c())};
            h56 h56Var11 = (h56) j56.a().get(String.class);
            if (h56Var11 == null) {
                x93 x93VarS6 = un2.s(String.class);
                if (x93VarS6 == null) {
                    x93VarS6 = un2.w(String.class, null);
                }
                h56 h56Var12 = new h56(x93VarS6);
                j56.a().put(String.class, h56Var12);
                h56Var11 = h56Var12;
            }
            u47 u47Var5 = new u47("get", kdVarArr8, h56Var11, new zp(27));
            u47Var5.f(qd5Var5.c());
            u47Var5.e();
            qd5Var5.a(u47Var5);
            ih0Var.i().put("url", qd5Var5);
            qd5 qd5Var6 = new qd5(ih0Var.m().a(), "redirected");
            kd[] kdVarArr9 = {new kd(qd5Var6.c())};
            h56 h56Var13 = (h56) j56.a().get(Boolean.class);
            if (h56Var13 == null) {
                x93 x93VarS7 = un2.s(Boolean.class);
                if (x93VarS7 == null) {
                    x93VarS7 = un2.w(Boolean.class, null);
                }
                h56 h56Var14 = new h56(x93VarS7);
                j56.a().put(Boolean.class, h56Var14);
                h56Var13 = h56Var14;
            }
            u47 u47Var6 = new u47("get", kdVarArr9, h56Var13, new zp(28));
            u47Var6.f(qd5Var6.c());
            u47Var6.e();
            qd5Var6.a(u47Var6);
            ih0Var.i().put("redirected", qd5Var6);
            ih7 ih7VarH4 = ih0Var.h();
            Map map6 = od.a;
            kd kdVar12 = (kd) od.a().get(new Pair(iz5.a(NativeResponse.class), Boolean.FALSE));
            if (kdVar12 == null) {
                try {
                    objF14 = new lh7(q40.H(kz4.a(NativeResponse.class, false, null)), vu0.b0);
                } catch (Throwable th7) {
                    objF14 = tn2.f(th7);
                }
                if (a56.b(objF14)) {
                    objF14 = null;
                }
                lh7 lh7VarG6 = (lh7) objF14;
                if (lh7VarG6 == null) {
                    lh7VarG6 = x78.G(iz5.d(NativeResponse.class));
                }
                kdVar12 = new kd(lh7VarG6, ih7VarH4);
            }
            ih0Var.f().put("arrayBuffer", new im("arrayBuffer", new kd[]{kdVar12}, new ru7(9), 0));
            ih7 ih7VarH5 = ih0Var.h();
            Map map7 = od.a;
            kd kdVar13 = (kd) od.a().get(new Pair(iz5.a(NativeResponse.class), Boolean.FALSE));
            if (kdVar13 == null) {
                try {
                    objF13 = new lh7(q40.H(kz4.a(NativeResponse.class, false, null)), vy1.y);
                } catch (Throwable th8) {
                    objF13 = tn2.f(th8);
                }
                if (a56.b(objF13)) {
                    objF13 = null;
                }
                lh7 lh7VarG7 = (lh7) objF13;
                if (lh7VarG7 == null) {
                    lh7VarG7 = x78.G(iz5.d(NativeResponse.class));
                }
                kdVar13 = new kd(lh7VarG7, ih7VarH5);
            }
            ih0Var.f().put("text", new im("text", new kd[]{kdVar13}, new ru7(10), 0));
            lf4Var.n().add(ih0Var.l());
            nh3 nh3VarA2 = iz5.a(NativeRequest.class);
            hf4 hf4VarP2 = lf4Var.p();
            if (hf4VarP2 == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            mh appContext2 = hf4VarP2.getAppContext();
            String simpleName2 = yh7.q(nh3VarA2).getSimpleName();
            Map map8 = od.a;
            kd kdVar14 = (kd) od.a().get(new Pair(iz5.a(NativeRequest.class), Boolean.FALSE));
            if (kdVar14 != null) {
                kdVar3 = kdVar14;
                cls = NativeRequest.class;
            } else {
                cls = NativeRequest.class;
                try {
                    objF6 = new lh7(q40.H(kz4.a(cls, false, null)), vu0.X);
                } catch (Throwable th9) {
                    objF6 = tn2.f(th9);
                }
                if (a56.b(objF6)) {
                    objF6 = null;
                }
                lh7 lh7VarG8 = (lh7) objF6;
                if (lh7VarG8 == null) {
                    lh7VarG8 = x78.G(iz5.d(cls));
                }
                kdVar3 = new kd(lh7VarG8, null);
            }
            ih0 ih0Var2 = new ih0(appContext2, simpleName2, nh3VarA2, kdVar3, lf4Var.h());
            ih7 ih7VarH6 = ih0Var2.h();
            Map map9 = od.a;
            kd kdVar15 = (kd) od.a().get(new Pair(iz5.a(NativeResponse.class), Boolean.FALSE));
            if (kdVar15 == null) {
                try {
                    objF12 = new lh7(q40.H(kz4.a(NativeResponse.class, false, null)), vy1.E);
                } catch (Throwable th10) {
                    objF12 = tn2.f(th10);
                }
                if (a56.b(objF12)) {
                    objF12 = null;
                }
                lh7 lh7VarG9 = (lh7) objF12;
                if (lh7VarG9 == null) {
                    lh7VarG9 = x78.G(iz5.d(NativeResponse.class));
                }
                kdVar15 = new kd(lh7VarG9, ih7VarH6);
            }
            kd[] kdVarArr10 = {kdVar15};
            h56 h56Var15 = (h56) j56.a().get(Object.class);
            if (h56Var15 == null) {
                x93 x93VarS8 = un2.s(Object.class);
                if (x93VarS8 == null) {
                    x93VarS8 = un2.w(Object.class, null);
                }
                h56 h56Var16 = new h56(x93VarS8);
                j56.a().put(Object.class, h56Var16);
                h56Var15 = h56Var16;
            }
            ih0Var2.n(new u47("constructor", kdVarArr10, h56Var15, new ty1(this, 2)));
            ih7 ih7VarH7 = ih0Var2.h();
            Map map10 = od.a;
            kd kdVar16 = (kd) od.a().get(new Pair(iz5.a(cls), Boolean.FALSE));
            if (kdVar16 != null) {
                kdVar4 = kdVar16;
            } else {
                try {
                    objF7 = new lh7(q40.H(kz4.a(cls, false, null)), vy1.A);
                } catch (Throwable th11) {
                    objF7 = tn2.f(th11);
                }
                if (a56.b(objF7)) {
                    objF7 = null;
                }
                lh7 lh7VarG10 = (lh7) objF7;
                if (lh7VarG10 == null) {
                    lh7VarG10 = x78.G(iz5.d(cls));
                }
                kdVar4 = new kd(lh7VarG10, ih7VarH7);
            }
            Map map11 = od.a;
            kd kdVar17 = (kd) od.a().get(new Pair(iz5.a(URL.class), Boolean.FALSE));
            if (kdVar17 != null) {
                kdVar5 = kdVar17;
            } else {
                try {
                    objF8 = new lh7(q40.H(kz4.a(URL.class, false, null)), vy1.B);
                } catch (Throwable th12) {
                    objF8 = tn2.f(th12);
                }
                if (a56.b(objF8)) {
                    objF8 = null;
                }
                lh7 lh7VarG11 = (lh7) objF8;
                if (lh7VarG11 == null) {
                    lh7VarG11 = x78.G(iz5.d(URL.class));
                }
                kdVar5 = new kd(lh7VarG11, ih7VarH7);
            }
            Map map12 = od.a;
            kd kdVar18 = (kd) od.a().get(new Pair(iz5.a(NativeRequestInit.class), Boolean.FALSE));
            if (kdVar18 != null) {
                kdVar6 = kdVar18;
            } else {
                try {
                    cls2 = NativeRequestInit.class;
                    try {
                        objF9 = new lh7(q40.H(kz4.a(cls2, false, hk4.a)), vy1.C);
                    } catch (Throwable th13) {
                        th = th13;
                        objF9 = tn2.f(th);
                    }
                } catch (Throwable th14) {
                    th = th14;
                    cls2 = NativeRequestInit.class;
                }
                if (a56.b(objF9)) {
                    objF9 = null;
                }
                lh7 lh7VarG12 = (lh7) objF9;
                if (lh7VarG12 == null) {
                    lh7VarG12 = x78.G(iz5.d(cls2));
                }
                kdVar6 = new kd(lh7VarG12, ih7VarH7);
            }
            Map map13 = od.a;
            kd kdVar19 = (kd) od.a().get(new Pair(iz5.a(byte[].class), Boolean.TRUE));
            if (kdVar19 == null) {
                try {
                    objF11 = new lh7(q40.H(kz4.a(byte[].class, true, null)), vy1.D);
                } catch (Throwable th15) {
                    objF11 = tn2.f(th15);
                }
                if (a56.b(objF11)) {
                    objF11 = null;
                }
                lh7 lh7VarG13 = (lh7) objF11;
                if (lh7VarG13 == null) {
                    lh7VarG13 = x78.G(iz5.b(byte[].class));
                }
                kdVar19 = new kd(lh7VarG13, ih7VarH7);
            }
            ih0Var2.f().put("start", new im("start", new kd[]{kdVar4, kdVar5, kdVar6, kdVar19}, new sy1(this, 1), 0));
            if (t73.d(cls, cd5.class)) {
                imVar3 = new im("cancel", new kd[0], new ru7(11), 0);
            } else {
                ih7 ih7VarH8 = ih0Var2.h();
                Map map14 = od.a;
                kd kdVar20 = (kd) od.a().get(new Pair(iz5.a(cls), Boolean.FALSE));
                if (kdVar20 == null) {
                    try {
                        objF10 = new lh7(q40.H(kz4.a(cls, false, null)), vy1.z);
                    } catch (Throwable th16) {
                        objF10 = tn2.f(th16);
                    }
                    lh7 lh7VarG14 = (lh7) (a56.b(objF10) ? null : objF10);
                    if (lh7VarG14 == null) {
                        lh7VarG14 = x78.G(iz5.d(cls));
                    }
                    kdVar20 = new kd(lh7VarG14, ih7VarH8);
                }
                kd[] kdVarArr11 = {kdVar20};
                zp zpVar2 = new zp(29);
                if (t73.d(Unit.class, cls6)) {
                    j30Var3 = new j30("cancel", kdVarArr11, zpVar2, 3);
                } else if (t73.d(Unit.class, cls5)) {
                    j30Var3 = new j30("cancel", kdVarArr11, zpVar2, 0);
                } else if (t73.d(Unit.class, cls4)) {
                    j30Var3 = new j30("cancel", kdVarArr11, zpVar2, 1);
                } else if (t73.d(Unit.class, cls3)) {
                    j30Var3 = new j30("cancel", kdVarArr11, zpVar2, 2);
                } else {
                    j30Var3 = t73.d(Unit.class, String.class) ? new j30("cancel", kdVarArr11, zpVar2, 4) : new im("cancel", kdVarArr11, zpVar2, 1);
                }
                imVar3 = j30Var3;
            }
            ih0Var2.f().put("cancel", imVar3);
            lf4Var.n().add(ih0Var2.l());
            mf4 mf4VarM = lf4Var.m();
            xq7.w();
            return mf4VarM;
        } catch (Throwable th17) {
            xq7.w();
            throw th17;
        }
    }
}
