package defpackage;

import expo.modules.webview.DomWebView;
import expo.modules.webview.DomWebViewSource;
import expo.modules.webview.ScrollToParam;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lvk1;", "Lhf4;", "<init>", "()V", "Lmf4;", "definition", "()Lmf4;", "expo-dom-webview_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class vk1 extends hf4 {
    public final mf4 definition() {
        Object objF;
        Object objF2;
        Object objF3;
        Object objF4;
        Object objF5;
        Object objF6;
        Object objF7;
        Object objF8;
        Object objF9;
        Object objF10;
        Object objF11;
        Object objF12;
        Object objF13;
        Object objF14;
        kd kdVar;
        Object objF15;
        tw j30Var;
        Object objF16;
        kd kdVar2;
        Object objF17;
        tw j30Var2;
        tw j30Var3;
        Object objF18;
        xq7.f("[ExpoModulesCore] ".concat(vk1.class + ".ModuleDefinition"));
        try {
            lf4 lf4Var = new lf4(this);
            lf4Var.k("ExpoDomWebViewModule");
            LinkedHashMap linkedHashMapO = lf4Var.o();
            fv1 fv1Var = fv1.y;
            linkedHashMapO.put(fv1Var, new fz(fv1Var, new tu7(22)));
            ih7 ih7VarH = lf4Var.h();
            Map map = od.a;
            kd kdVar3 = (kd) od.a().get(new Pair(iz5.a(Integer.class), Boolean.FALSE));
            Class cls = Integer.TYPE;
            if (kdVar3 == null) {
                try {
                    objF = new lh7(q40.H(kz4.a), vu0.C);
                } catch (Throwable th) {
                    objF = tn2.f(th);
                }
                if (a56.b(objF)) {
                    objF = null;
                }
                lh7 lh7VarG = (lh7) objF;
                if (lh7VarG == null) {
                    lh7VarG = x78.G(iz5.d(cls));
                }
                kdVar3 = new kd(lh7VarG, ih7VarH);
            }
            kd kdVar4 = kdVar3;
            Map map2 = od.a;
            kd kdVar5 = (kd) od.a().get(new Pair(iz5.a(String.class), Boolean.FALSE));
            if (kdVar5 == null) {
                try {
                    objF2 = new lh7(q40.H(kz4.i), vu0.D);
                } catch (Throwable th2) {
                    objF2 = tn2.f(th2);
                }
                if (a56.b(objF2)) {
                    objF2 = null;
                }
                lh7 lh7VarG2 = (lh7) objF2;
                if (lh7VarG2 == null) {
                    lh7VarG2 = x78.G(iz5.d(String.class));
                }
                kdVar5 = new kd(lh7VarG2, ih7VarH);
            }
            lf4Var.f().put("evalJsForWebViewAsync", new im("evalJsForWebViewAsync", new kd[]{kdVar4, kdVar5}, new zp(15), 1));
            nh3 nh3VarA = iz5.a(DomWebView.class);
            try {
                objF3 = new lh7(q40.H(kz4.a(DomWebView.class, false, null)), vu0.E);
            } catch (Throwable th3) {
                objF3 = tn2.f(th3);
            }
            if (a56.b(objF3)) {
                objF3 = null;
            }
            lh7 lh7VarG3 = (lh7) objF3;
            if (lh7VarG3 == null) {
                lh7VarG3 = x78.G(iz5.d(DomWebView.class));
            }
            aq1 aq1Var = new aq1(nh3VarA, lh7VarG3, lf4Var.h());
            ih7 ih7Var = (ih7) aq1Var.d;
            ua1.b(aq1Var);
            aq1Var.h = new jm4(7, new String[]{"onMessage", "onRenderProcessGone"});
            d1 d1Var = d1.I;
            Map map3 = od.a;
            kd kdVar6 = (kd) od.a().get(new Pair(iz5.a(DomWebViewSource.class), Boolean.FALSE));
            if (kdVar6 == null) {
                try {
                    objF4 = new lh7(q40.H(kz4.a(DomWebViewSource.class, false, xk1.a)), vu0.L);
                } catch (Throwable th4) {
                    objF4 = tn2.f(th4);
                }
                if (a56.b(objF4)) {
                    objF4 = null;
                }
                lh7 lh7VarG4 = (lh7) objF4;
                if (lh7VarG4 == null) {
                    lh7VarG4 = x78.G(iz5.d(DomWebViewSource.class));
                }
                kdVar6 = new kd(lh7VarG4, null);
            }
            aq1Var.g().put("source", new zo0("source", kdVar6, d1Var));
            d1 d1Var2 = d1.J;
            Map map4 = od.a;
            kd kdVar7 = (kd) od.a().get(new Pair(iz5.a(String.class), Boolean.FALSE));
            if (kdVar7 == null) {
                try {
                    objF5 = new lh7(q40.H(kz4.i), vu0.M);
                } catch (Throwable th5) {
                    objF5 = tn2.f(th5);
                }
                if (a56.b(objF5)) {
                    objF5 = null;
                }
                lh7 lh7VarG5 = (lh7) objF5;
                if (lh7VarG5 == null) {
                    lh7VarG5 = x78.G(iz5.d(String.class));
                }
                kdVar7 = new kd(lh7VarG5, null);
            }
            aq1Var.g().put("injectedJavaScript", new zo0("injectedJavaScript", kdVar7, d1Var2));
            d1 d1Var3 = d1.K;
            Map map5 = od.a;
            kd kdVar8 = (kd) od.a().get(new Pair(iz5.a(String.class), Boolean.FALSE));
            if (kdVar8 == null) {
                try {
                    objF6 = new lh7(q40.H(kz4.i), vu0.N);
                } catch (Throwable th6) {
                    objF6 = tn2.f(th6);
                }
                if (a56.b(objF6)) {
                    objF6 = null;
                }
                lh7 lh7VarG6 = (lh7) objF6;
                if (lh7VarG6 == null) {
                    lh7VarG6 = x78.G(iz5.d(String.class));
                }
                kdVar8 = new kd(lh7VarG6, null);
            }
            aq1Var.g().put("injectedJavaScriptBeforeContentLoaded", new zo0("injectedJavaScriptBeforeContentLoaded", kdVar8, d1Var3));
            d1 d1Var4 = d1.L;
            Map map6 = od.a;
            kd kdVar9 = (kd) od.a().get(new Pair(iz5.a(String.class), Boolean.FALSE));
            if (kdVar9 == null) {
                try {
                    objF7 = new lh7(q40.H(kz4.i), vu0.O);
                } catch (Throwable th7) {
                    objF7 = tn2.f(th7);
                }
                if (a56.b(objF7)) {
                    objF7 = null;
                }
                lh7 lh7VarG7 = (lh7) objF7;
                if (lh7VarG7 == null) {
                    lh7VarG7 = x78.G(iz5.d(String.class));
                }
                kdVar9 = new kd(lh7VarG7, null);
            }
            aq1Var.g().put("injectedJavaScriptObject", new zo0("injectedJavaScriptObject", kdVar9, d1Var4));
            d1 d1Var5 = d1.M;
            Map map7 = od.a;
            kd kdVar10 = (kd) od.a().get(new Pair(iz5.a(Boolean.class), Boolean.FALSE));
            Class cls2 = Boolean.TYPE;
            if (kdVar10 == null) {
                try {
                    objF8 = new lh7(q40.H(kz4.k), vu0.P);
                } catch (Throwable th8) {
                    objF8 = tn2.f(th8);
                }
                if (a56.b(objF8)) {
                    objF8 = null;
                }
                lh7 lh7VarG8 = (lh7) objF8;
                if (lh7VarG8 == null) {
                    lh7VarG8 = x78.G(iz5.d(cls2));
                }
                kdVar10 = new kd(lh7VarG8, null);
            }
            aq1Var.g().put("webviewDebuggingEnabled", new zo0("webviewDebuggingEnabled", kdVar10, d1Var5));
            d1 d1Var6 = d1.N;
            Map map8 = od.a;
            kd kdVar11 = (kd) od.a().get(new Pair(iz5.a(Boolean.class), Boolean.FALSE));
            if (kdVar11 == null) {
                try {
                    objF9 = new lh7(q40.H(kz4.k), vu0.Q);
                } catch (Throwable th9) {
                    objF9 = tn2.f(th9);
                }
                if (a56.b(objF9)) {
                    objF9 = null;
                }
                lh7 lh7VarG9 = (lh7) objF9;
                if (lh7VarG9 == null) {
                    lh7VarG9 = x78.G(iz5.d(cls2));
                }
                kdVar11 = new kd(lh7VarG9, null);
            }
            aq1Var.g().put("useExpoModulesBridge", new zo0("useExpoModulesBridge", kdVar11, d1Var6));
            d1 d1Var7 = d1.O;
            Map map9 = od.a;
            kd kdVar12 = (kd) od.a().get(new Pair(iz5.a(Boolean.class), Boolean.FALSE));
            if (kdVar12 == null) {
                try {
                    objF10 = new lh7(q40.H(kz4.k), vu0.R);
                } catch (Throwable th10) {
                    objF10 = tn2.f(th10);
                }
                if (a56.b(objF10)) {
                    objF10 = null;
                }
                lh7 lh7VarG10 = (lh7) objF10;
                if (lh7VarG10 == null) {
                    lh7VarG10 = x78.G(iz5.d(cls2));
                }
                kdVar12 = new kd(lh7VarG10, null);
            }
            aq1Var.g().put("mediaPlaybackRequiresUserAction", new zo0("mediaPlaybackRequiresUserAction", kdVar12, d1Var7));
            d1 d1Var8 = d1.P;
            Map map10 = od.a;
            kd kdVar13 = (kd) od.a().get(new Pair(iz5.a(Boolean.class), Boolean.FALSE));
            if (kdVar13 == null) {
                try {
                    objF11 = new lh7(q40.H(kz4.k), vu0.S);
                } catch (Throwable th11) {
                    objF11 = tn2.f(th11);
                }
                if (a56.b(objF11)) {
                    objF11 = null;
                }
                lh7 lh7VarG11 = (lh7) objF11;
                if (lh7VarG11 == null) {
                    lh7VarG11 = x78.G(iz5.d(cls2));
                }
                kdVar13 = new kd(lh7VarG11, null);
            }
            aq1Var.g().put("showsHorizontalScrollIndicator", new zo0("showsHorizontalScrollIndicator", kdVar13, d1Var8));
            d1 d1Var9 = d1.Q;
            Map map11 = od.a;
            kd kdVar14 = (kd) od.a().get(new Pair(iz5.a(Boolean.class), Boolean.FALSE));
            if (kdVar14 == null) {
                try {
                    objF12 = new lh7(q40.H(kz4.k), vu0.T);
                } catch (Throwable th12) {
                    objF12 = tn2.f(th12);
                }
                if (a56.b(objF12)) {
                    objF12 = null;
                }
                lh7 lh7VarG12 = (lh7) objF12;
                if (lh7VarG12 == null) {
                    lh7VarG12 = x78.G(iz5.d(cls2));
                }
                kdVar14 = new kd(lh7VarG12, null);
            }
            aq1Var.g().put("showsVerticalScrollIndicator", new zo0("showsVerticalScrollIndicator", kdVar14, d1Var9));
            d1 d1Var10 = d1.H;
            Map map12 = od.a;
            kd kdVar15 = (kd) od.a().get(new Pair(iz5.a(Boolean.class), Boolean.FALSE));
            if (kdVar15 == null) {
                try {
                    objF13 = new lh7(q40.H(kz4.k), vu0.K);
                } catch (Throwable th13) {
                    objF13 = tn2.f(th13);
                }
                if (a56.b(objF13)) {
                    objF13 = null;
                }
                lh7 lh7VarG13 = (lh7) objF13;
                if (lh7VarG13 == null) {
                    lh7VarG13 = x78.G(iz5.d(cls2));
                }
                kdVar15 = new kd(lh7VarG13, null);
            }
            aq1Var.g().put("nestedScrollEnabled", new zo0("nestedScrollEnabled", kdVar15, d1Var10));
            Map map13 = od.a;
            kd kdVar16 = (kd) od.a().get(new Pair(iz5.a(DomWebView.class), Boolean.FALSE));
            if (kdVar16 != null) {
                kdVar = kdVar16;
            } else {
                try {
                    objF14 = new lh7(q40.H(kz4.a(DomWebView.class, false, null)), vu0.F);
                } catch (Throwable th14) {
                    objF14 = tn2.f(th14);
                }
                if (a56.b(objF14)) {
                    objF14 = null;
                }
                lh7 lh7VarG14 = (lh7) objF14;
                if (lh7VarG14 == null) {
                    lh7VarG14 = x78.G(iz5.d(DomWebView.class));
                }
                kdVar = new kd(lh7VarG14, ih7Var);
            }
            Map map14 = od.a;
            kd kdVar17 = (kd) od.a().get(new Pair(iz5.a(ScrollToParam.class), Boolean.FALSE));
            if (kdVar17 == null) {
                try {
                    objF15 = new lh7(q40.H(kz4.a(ScrollToParam.class, false, ig6.a)), vu0.G);
                } catch (Throwable th15) {
                    objF15 = tn2.f(th15);
                }
                if (a56.b(objF15)) {
                    objF15 = null;
                }
                lh7 lh7VarG15 = (lh7) objF15;
                if (lh7VarG15 == null) {
                    lh7VarG15 = x78.G(iz5.d(ScrollToParam.class));
                }
                kdVar17 = new kd(lh7VarG15, ih7Var);
            }
            kd[] kdVarArr = {kdVar, kdVar17};
            zp zpVar = new zp(16);
            boolean zD = t73.d(Unit.class, cls);
            Class cls3 = Float.TYPE;
            Class cls4 = Double.TYPE;
            if (zD) {
                j30Var = new j30("scrollTo", kdVarArr, zpVar, 3);
            } else if (t73.d(Unit.class, cls2)) {
                j30Var = new j30("scrollTo", kdVarArr, zpVar, 0);
            } else if (t73.d(Unit.class, cls4)) {
                j30Var = new j30("scrollTo", kdVarArr, zpVar, 1);
            } else if (t73.d(Unit.class, cls3)) {
                j30Var = new j30("scrollTo", kdVarArr, zpVar, 2);
            } else {
                j30Var = t73.d(Unit.class, String.class) ? new j30("scrollTo", kdVarArr, zpVar, 4) : new im("scrollTo", kdVarArr, zpVar, 1);
            }
            aq1Var.f().put("scrollTo", j30Var);
            Map map15 = od.a;
            kd kdVar18 = (kd) od.a().get(new Pair(iz5.a(DomWebView.class), Boolean.FALSE));
            if (kdVar18 != null) {
                kdVar2 = kdVar18;
            } else {
                try {
                    objF16 = new lh7(q40.H(kz4.a(DomWebView.class, false, null)), vu0.H);
                } catch (Throwable th16) {
                    objF16 = tn2.f(th16);
                }
                if (a56.b(objF16)) {
                    objF16 = null;
                }
                lh7 lh7VarG16 = (lh7) objF16;
                if (lh7VarG16 == null) {
                    lh7VarG16 = x78.G(iz5.d(DomWebView.class));
                }
                kdVar2 = new kd(lh7VarG16, ih7Var);
            }
            Map map16 = od.a;
            kd kdVar19 = (kd) od.a().get(new Pair(iz5.a(String.class), Boolean.FALSE));
            if (kdVar19 == null) {
                try {
                    objF17 = new lh7(q40.H(kz4.i), vu0.I);
                } catch (Throwable th17) {
                    objF17 = tn2.f(th17);
                }
                if (a56.b(objF17)) {
                    objF17 = null;
                }
                lh7 lh7VarG17 = (lh7) objF17;
                if (lh7VarG17 == null) {
                    lh7VarG17 = x78.G(iz5.d(String.class));
                }
                kdVar19 = new kd(lh7VarG17, ih7Var);
            }
            kd[] kdVarArr2 = {kdVar2, kdVar19};
            zp zpVar2 = new zp(17);
            if (t73.d(Unit.class, cls)) {
                j30Var2 = new j30("injectJavaScript", kdVarArr2, zpVar2, 3);
            } else if (t73.d(Unit.class, cls2)) {
                j30Var2 = new j30("injectJavaScript", kdVarArr2, zpVar2, 0);
            } else if (t73.d(Unit.class, cls4)) {
                j30Var2 = new j30("injectJavaScript", kdVarArr2, zpVar2, 1);
            } else if (t73.d(Unit.class, cls3)) {
                j30Var2 = new j30("injectJavaScript", kdVarArr2, zpVar2, 2);
            } else {
                j30Var2 = t73.d(Unit.class, String.class) ? new j30("injectJavaScript", kdVarArr2, zpVar2, 4) : new im("injectJavaScript", kdVarArr2, zpVar2, 1);
            }
            aq1Var.f().put("injectJavaScript", j30Var2);
            Map map17 = od.a;
            kd kdVar20 = (kd) od.a().get(new Pair(iz5.a(DomWebView.class), Boolean.FALSE));
            if (kdVar20 == null) {
                try {
                    objF18 = new lh7(q40.H(kz4.a(DomWebView.class, false, null)), vu0.J);
                } catch (Throwable th18) {
                    objF18 = tn2.f(th18);
                }
                if (a56.b(objF18)) {
                    objF18 = null;
                }
                lh7 lh7VarG18 = (lh7) objF18;
                if (lh7VarG18 == null) {
                    lh7VarG18 = x78.G(iz5.d(DomWebView.class));
                }
                kdVar20 = new kd(lh7VarG18, null);
            }
            kd[] kdVarArr3 = {kdVar20};
            zp zpVar3 = new zp(18);
            if (t73.d(Unit.class, cls)) {
                j30Var3 = new j30("reload", kdVarArr3, zpVar3, 3);
            } else if (t73.d(Unit.class, cls2)) {
                j30Var3 = new j30("reload", kdVarArr3, zpVar3, 0);
            } else if (t73.d(Unit.class, cls4)) {
                j30Var3 = new j30("reload", kdVarArr3, zpVar3, 1);
            } else if (t73.d(Unit.class, cls3)) {
                j30Var3 = new j30("reload", kdVarArr3, zpVar3, 2);
            } else {
                j30Var3 = t73.d(Unit.class, String.class) ? new j30("reload", kdVarArr3, zpVar3, 4) : new im("reload", kdVarArr3, zpVar3, 1);
            }
            aq1Var.f().put("reload", j30Var3);
            aq1Var.g = new zp(20);
            aq1Var.f = new zp(19);
            lf4Var.q(aq1Var.e());
            mf4 mf4VarM = lf4Var.m();
            xq7.w();
            return mf4VarM;
        } catch (Throwable th19) {
            xq7.w();
            throw th19;
        }
    }
}
