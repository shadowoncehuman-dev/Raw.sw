package defpackage;

import android.os.Trace;
import com.facebook.react.bridge.ReactApplicationContext;
import expo.modules.notifications.service.NotificationsService;
import expo.modules.observe.BundleDefaults;
import expo.modules.observe.Config;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lfv4;", "Lhf4;", "<init>", "()V", "Lmf4;", "definition", "()Lmf4;", "expo-observe_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
public final class fv4 extends hf4 {
    public zu4 a;
    public wi b;
    public Map c = er1.x;

    public static final ReactApplicationContext a(fv4 fv4Var) {
        ReactApplicationContext reactApplicationContextF = fv4Var.getAppContext().b.f();
        if (reactApplicationContextF != null) {
            return reactApplicationContextF;
        }
        of7.o();
        return null;
    }

    public final mf4 definition() {
        Object z46Var;
        Object z46Var2;
        bv0.u(".ModuleDefinition", "[ExpoModulesCore] ", fv4.class);
        try {
            lf4 lf4Var = new lf4(this, false);
            LinkedHashMap linkedHashMap = ((ru4) lf4Var).d;
            ih7 ih7Var = ((ru4) lf4Var).a;
            LinkedHashMap linkedHashMap2 = lf4Var.n;
            lf4Var.l = "ExpoObserve";
            lf4Var.b(new String[]{"configure"});
            fv1 fv1Var = fv1.x;
            linkedHashMap2.put(fv1Var, new fz(fv1Var, new cv4(this, 2)));
            fv1 fv1Var2 = fv1.A;
            linkedHashMap2.put(fv1Var2, new fz(fv1Var2, new cv4(this, 1)));
            oq0 oq0Var = new oq0("clientId");
            oq0Var.b = new cv4(this, 0);
            ((ru4) lf4Var).i.put("clientId", oq0Var);
            em emVarA = lf4Var.a("dispatchEvents");
            emVarA.c = new f47(emVarA.a, new kd[0], new dv4(null, this));
            Map map = od.a;
            kd kdVar = (kd) od.a.get(new Pair(iz5.a.b(Config.class), Boolean.FALSE));
            if (kdVar == null) {
                try {
                    z46Var = new lh7(q40.H(kz4.a(Config.class, false, gp0.a)), ld4.F);
                } catch (Throwable th) {
                    z46Var = new z46(th);
                }
                if (z46Var instanceof z46) {
                    z46Var = null;
                }
                lh7 lh7VarG = (lh7) z46Var;
                if (lh7VarG == null) {
                    lh7VarG = x78.G(iz5.d(Config.class));
                }
                kdVar = new kd(lh7VarG, ih7Var);
            }
            kd[] kdVarArr = {kdVar};
            LinkedHashMap linkedHashMap3 = j56.a;
            h56 h56Var = (h56) linkedHashMap3.get(Unit.class);
            if (h56Var == null) {
                x93 x93VarS = un2.s(Unit.class);
                if (x93VarS == null) {
                    x93VarS = un2.w(Unit.class, null);
                }
                h56 h56Var2 = new h56(x93VarS);
                linkedHashMap3.put(Unit.class, h56Var2);
                h56Var = h56Var2;
            }
            linkedHashMap.put("configure", new u47("configure", kdVarArr, h56Var, new ev4(this, 0)));
            kd[] kdVarArr2 = new kd[0];
            h56 h56Var3 = (h56) linkedHashMap3.get(Object.class);
            if (h56Var3 == null) {
                x93 x93VarS2 = un2.s(Object.class);
                if (x93VarS2 == null) {
                    x93VarS2 = un2.w(Object.class, null);
                }
                h56 h56Var4 = new h56(x93VarS2);
                linkedHashMap3.put(Object.class, h56Var4);
                h56Var3 = h56Var4;
            }
            linkedHashMap.put("getIntegrations", new u47("getIntegrations", kdVarArr2, h56Var3, new ev4(this, 2)));
            Map map2 = od.a;
            kd kdVar2 = (kd) od.a.get(new Pair(iz5.a.b(BundleDefaults.class), Boolean.FALSE));
            if (kdVar2 == null) {
                try {
                    z46Var2 = new lh7(q40.H(kz4.a(BundleDefaults.class, false, m70.a)), ld4.G);
                } catch (Throwable th2) {
                    z46Var2 = new z46(th2);
                }
                if (z46Var2 instanceof z46) {
                    z46Var2 = null;
                }
                lh7 lh7VarG2 = (lh7) z46Var2;
                if (lh7VarG2 == null) {
                    lh7VarG2 = x78.G(iz5.d(BundleDefaults.class));
                }
                kdVar2 = new kd(lh7VarG2, ih7Var);
            }
            kd[] kdVarArr3 = {kdVar2};
            LinkedHashMap linkedHashMap4 = j56.a;
            h56 h56Var5 = (h56) linkedHashMap4.get(Unit.class);
            if (h56Var5 == null) {
                x93 x93VarS3 = un2.s(Unit.class);
                if (x93VarS3 == null) {
                    x93VarS3 = un2.w(Unit.class, null);
                }
                h56 h56Var6 = new h56(x93VarS3);
                linkedHashMap4.put(Unit.class, h56Var6);
                h56Var5 = h56Var6;
            }
            linkedHashMap.put("setBundleDefaults", new u47("setBundleDefaults", kdVarArr3, h56Var5, new ev4(this, 1)));
            mf4 mf4VarM = lf4Var.m();
            Trace.endSection();
            return mf4VarM;
        } catch (Throwable th3) {
            Trace.endSection();
            throw th3;
        }
    }
}
