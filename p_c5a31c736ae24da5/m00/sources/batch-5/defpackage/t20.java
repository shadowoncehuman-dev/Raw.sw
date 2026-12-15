package defpackage;

import android.os.Trace;
import expo.modules.blur.ExpoBlurTargetView;
import expo.modules.blur.ExpoBlurView;
import expo.modules.blur.enums.BlurMethod;
import expo.modules.blur.enums.TintStyle;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lt20;", "Lhf4;", "<init>", "()V", "Lmf4;", "definition", "()Lmf4;", "expo-blur_release"}, k = WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER, mv = {2, 2, 0}, xi = 48)
public final class t20 extends hf4 {
    public final mf4 definition() {
        Object z46Var;
        Object z46Var2;
        Object z46Var3;
        Object z46Var4;
        Object z46Var5;
        Object z46Var6;
        Object z46Var7;
        Object z46Var8;
        bv0.u(".ModuleDefinition", "[ExpoModulesCore] ", t20.class);
        try {
            lf4 lf4Var = new lf4(this, false);
            ih7 ih7Var = ((ru4) lf4Var).a;
            lf4Var.l = "ExpoBlur";
            nh3 nh3VarB = iz5.a.b(ExpoBlurView.class);
            Object obj = null;
            try {
                z46Var = new lh7(q40.H(kz4.a(ExpoBlurView.class, false, null)), xp.B);
            } catch (Throwable th) {
                z46Var = new z46(th);
            }
            if (z46Var instanceof z46) {
                z46Var = null;
            }
            lh7 lh7VarG = (lh7) z46Var;
            if (lh7VarG == null) {
                lh7VarG = x78.G(iz5.d(ExpoBlurView.class));
            }
            aq1 aq1Var = new aq1(nh3VarB, lh7VarG, ih7Var);
            Object obj2 = aq1Var.e;
            ua1.b(aq1Var);
            aq1Var.c = "ExpoBlurView";
            d1 d1Var = d1.A;
            Map map = od.a;
            kd kdVar = (kd) od.a.get(new Pair(iz5.a.b(Integer.class), Boolean.TRUE));
            if (kdVar == null) {
                try {
                    z46Var2 = new lh7(q40.H(kz4.b), xp.D);
                } catch (Throwable th2) {
                    z46Var2 = new z46(th2);
                }
                if (z46Var2 instanceof z46) {
                    z46Var2 = null;
                }
                lh7 lh7VarG2 = (lh7) z46Var2;
                if (lh7VarG2 == null) {
                    lh7VarG2 = x78.G(iz5.b(Integer.class));
                }
                kdVar = new kd(lh7VarG2, null);
            }
            ((LinkedHashMap) obj2).put("blurTargetId", new zo0("blurTargetId", kdVar, d1Var));
            d1 d1Var2 = d1.B;
            Map map2 = od.a;
            kd kdVar2 = (kd) od.a.get(new Pair(iz5.a.b(Float.class), Boolean.FALSE));
            Class cls = Float.TYPE;
            if (kdVar2 == null) {
                try {
                    z46Var3 = new lh7(q40.H(kz4.e), xp.E);
                } catch (Throwable th3) {
                    z46Var3 = new z46(th3);
                }
                if (z46Var3 instanceof z46) {
                    z46Var3 = null;
                }
                lh7 lh7VarG3 = (lh7) z46Var3;
                if (lh7VarG3 == null) {
                    lh7VarG3 = x78.G(iz5.d(cls));
                }
                kdVar2 = new kd(lh7VarG3, null);
            }
            ((LinkedHashMap) obj2).put("intensity", new zo0("intensity", kdVar2, d1Var2));
            d1 d1Var3 = d1.C;
            Map map3 = od.a;
            kd kdVar3 = (kd) od.a.get(new Pair(iz5.a.b(TintStyle.class), Boolean.FALSE));
            if (kdVar3 == null) {
                try {
                    z46Var8 = new lh7(q40.H(kz4.a(TintStyle.class, false, null)), xp.F);
                } catch (Throwable th4) {
                    z46Var8 = new z46(th4);
                }
                if (z46Var8 instanceof z46) {
                    z46Var8 = null;
                }
                lh7 lh7VarG4 = (lh7) z46Var8;
                if (lh7VarG4 == null) {
                    lh7VarG4 = x78.G(iz5.d(TintStyle.class));
                }
                kdVar3 = new kd(lh7VarG4, null);
            }
            ((LinkedHashMap) obj2).put("tint", new zo0("tint", kdVar3, d1Var3));
            d1 d1Var4 = d1.D;
            Map map4 = od.a;
            kd kdVar4 = (kd) od.a.get(new Pair(iz5.a.b(Float.class), Boolean.FALSE));
            if (kdVar4 == null) {
                try {
                    z46Var4 = new lh7(q40.H(kz4.e), xp.G);
                } catch (Throwable th5) {
                    z46Var4 = new z46(th5);
                }
                if (z46Var4 instanceof z46) {
                    z46Var4 = null;
                }
                lh7 lh7VarG5 = (lh7) z46Var4;
                if (lh7VarG5 == null) {
                    lh7VarG5 = x78.G(iz5.d(cls));
                }
                kdVar4 = new kd(lh7VarG5, null);
            }
            ((LinkedHashMap) obj2).put("blurReductionFactor", new zo0("blurReductionFactor", kdVar4, d1Var4));
            d1 d1Var5 = d1.E;
            Map map5 = od.a;
            kd kdVar5 = (kd) od.a.get(new Pair(iz5.a.b(float[].class), Boolean.TRUE));
            if (kdVar5 == null) {
                try {
                    z46Var7 = new lh7(q40.H(kz4.a(float[].class, true, null)), xp.H);
                } catch (Throwable th6) {
                    z46Var7 = new z46(th6);
                }
                if (z46Var7 instanceof z46) {
                    z46Var7 = null;
                }
                lh7 lh7VarG6 = (lh7) z46Var7;
                if (lh7VarG6 == null) {
                    lh7VarG6 = x78.G(iz5.b(float[].class));
                }
                kdVar5 = new kd(lh7VarG6, null);
            }
            ((LinkedHashMap) obj2).put("borderRadii", new zo0("borderRadii", kdVar5, d1Var5));
            d1 d1Var6 = d1.F;
            Map map6 = od.a;
            kd kdVar6 = (kd) od.a.get(new Pair(iz5.a.b(BlurMethod.class), Boolean.FALSE));
            if (kdVar6 == null) {
                try {
                    z46Var6 = new lh7(q40.H(kz4.a(BlurMethod.class, false, null)), xp.I);
                } catch (Throwable th7) {
                    z46Var6 = new z46(th7);
                }
                if (z46Var6 instanceof z46) {
                    z46Var6 = null;
                }
                lh7 lh7VarG7 = (lh7) z46Var6;
                if (lh7VarG7 == null) {
                    lh7VarG7 = x78.G(iz5.d(BlurMethod.class));
                }
                kdVar6 = new kd(lh7VarG7, null);
            }
            ((LinkedHashMap) obj2).put("blurMethod", new zo0("blurMethod", kdVar6, d1Var6));
            aq1Var.g = new zp(4);
            lf4Var.q(aq1Var.e());
            nh3 nh3VarB2 = iz5.a.b(ExpoBlurTargetView.class);
            try {
                z46Var5 = new lh7(q40.H(kz4.a(ExpoBlurTargetView.class, false, null)), xp.C);
            } catch (Throwable th8) {
                z46Var5 = new z46(th8);
            }
            if (!(z46Var5 instanceof z46)) {
                obj = z46Var5;
            }
            lh7 lh7VarG8 = (lh7) obj;
            if (lh7VarG8 == null) {
                lh7VarG8 = x78.G(iz5.d(ExpoBlurTargetView.class));
            }
            aq1 aq1Var2 = new aq1(nh3VarB2, lh7VarG8, ih7Var);
            ua1.b(aq1Var2);
            aq1Var2.c = "ExpoBlurTargetView";
            lf4Var.q(aq1Var2.e());
            mf4 mf4VarM = lf4Var.m();
            Trace.endSection();
            return mf4VarM;
        } catch (Throwable th9) {
            Trace.endSection();
            throw th9;
        }
    }
}
