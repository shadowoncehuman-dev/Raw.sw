package defpackage;

import android.os.Trace;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Ltr3;", "Lhf4;", "<init>", "()V", "Lmf4;", "definition", "()Lmf4;", "expo-linear-gradient_release"}, k = WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER, mv = {2, 2, 0}, xi = 48)
public final class tr3 extends hf4 {
    public final mf4 definition() {
        Object z46Var;
        Object z46Var2;
        Object z46Var3;
        Object z46Var4;
        Object z46Var5;
        Object z46Var6;
        Object z46Var7;
        bv0.u(".ModuleDefinition", "[ExpoModulesCore] ", tr3.class);
        try {
            lf4 lf4Var = new lf4(this, false);
            lf4Var.l = "ExpoLinearGradient";
            nh3 nh3VarB = iz5.a.b(ur3.class);
            try {
                z46Var = new lh7(q40.H(kz4.a(ur3.class, false, null)), w03.V);
            } catch (Throwable th) {
                z46Var = new z46(th);
            }
            if (z46Var instanceof z46) {
                z46Var = null;
            }
            lh7 lh7VarG = (lh7) z46Var;
            if (lh7VarG == null) {
                lh7VarG = x78.G(iz5.d(ur3.class));
            }
            aq1 aq1Var = new aq1(nh3VarB, lh7VarG, ((ru4) lf4Var).a);
            Object obj = aq1Var.e;
            ua1.b(aq1Var);
            zy1 zy1Var = zy1.H;
            Map map = od.a;
            kd kdVar = (kd) od.a.get(new Pair(iz5.a.b(int[].class), Boolean.FALSE));
            if (kdVar == null) {
                try {
                    z46Var2 = new lh7(q40.H(kz4.a(int[].class, false, null)), w03.W);
                } catch (Throwable th2) {
                    z46Var2 = new z46(th2);
                }
                if (z46Var2 instanceof z46) {
                    z46Var2 = null;
                }
                lh7 lh7VarG2 = (lh7) z46Var2;
                if (lh7VarG2 == null) {
                    lh7VarG2 = x78.G(iz5.d(int[].class));
                }
                kdVar = new kd(lh7VarG2, null);
            }
            ((LinkedHashMap) obj).put("colors", new zo0("colors", kdVar, zy1Var));
            zy1 zy1Var2 = zy1.I;
            Map map2 = od.a;
            kd kdVar2 = (kd) od.a.get(new Pair(iz5.a.b(float[].class), Boolean.TRUE));
            if (kdVar2 == null) {
                try {
                    z46Var3 = new lh7(q40.H(kz4.a(float[].class, true, null)), w03.X);
                } catch (Throwable th3) {
                    z46Var3 = new z46(th3);
                }
                if (z46Var3 instanceof z46) {
                    z46Var3 = null;
                }
                lh7 lh7VarG3 = (lh7) z46Var3;
                if (lh7VarG3 == null) {
                    lh7VarG3 = x78.G(iz5.b(float[].class));
                }
                kdVar2 = new kd(lh7VarG3, null);
            }
            ((LinkedHashMap) obj).put("locations", new zo0("locations", kdVar2, zy1Var2));
            zy1 zy1Var3 = zy1.J;
            Map map3 = od.a;
            kd kdVar3 = (kd) od.a.get(new Pair(iz5.a.b(Pair.class), Boolean.TRUE));
            Class cls = Float.TYPE;
            if (kdVar3 == null) {
                try {
                    fz4 fz4Var = kz4.e;
                    z46Var4 = new lh7(q40.H(kz4.b(Pair.class, true, Arrays.asList(fz4Var, fz4Var))), w03.Y);
                } catch (Throwable th4) {
                    z46Var4 = new z46(th4);
                }
                if (z46Var4 instanceof z46) {
                    z46Var4 = null;
                }
                lh7 lh7VarG4 = (lh7) z46Var4;
                if (lh7VarG4 == null) {
                    lk3 lk3Var = lk3.c;
                    lh7VarG4 = x78.G(iz5.c(Pair.class, ek8.s(iz5.d(cls)), ek8.s(iz5.d(cls))));
                }
                kdVar3 = new kd(lh7VarG4, null);
            }
            ((LinkedHashMap) obj).put("startPoint", new zo0("startPoint", kdVar3, zy1Var3));
            zy1 zy1Var4 = zy1.K;
            Map map4 = od.a;
            kd kdVar4 = (kd) od.a.get(new Pair(iz5.a.b(Pair.class), Boolean.TRUE));
            if (kdVar4 == null) {
                try {
                    fz4 fz4Var2 = kz4.e;
                    z46Var5 = new lh7(q40.H(kz4.b(Pair.class, true, Arrays.asList(fz4Var2, fz4Var2))), w03.Z);
                } catch (Throwable th5) {
                    z46Var5 = new z46(th5);
                }
                if (z46Var5 instanceof z46) {
                    z46Var5 = null;
                }
                lh7 lh7VarG5 = (lh7) z46Var5;
                if (lh7VarG5 == null) {
                    lk3 lk3Var2 = lk3.c;
                    lh7VarG5 = x78.G(iz5.c(Pair.class, ek8.s(iz5.d(cls)), ek8.s(iz5.d(cls))));
                }
                kdVar4 = new kd(lh7VarG5, null);
            }
            ((LinkedHashMap) obj).put("endPoint", new zo0("endPoint", kdVar4, zy1Var4));
            zy1 zy1Var5 = zy1.L;
            Map map5 = od.a;
            kd kdVar5 = (kd) od.a.get(new Pair(iz5.a.b(float[].class), Boolean.TRUE));
            if (kdVar5 == null) {
                try {
                    z46Var6 = new lh7(q40.H(kz4.a(float[].class, true, null)), w03.a0);
                } catch (Throwable th6) {
                    z46Var6 = new z46(th6);
                }
                if (z46Var6 instanceof z46) {
                    z46Var6 = null;
                }
                lh7 lh7VarG6 = (lh7) z46Var6;
                if (lh7VarG6 == null) {
                    lh7VarG6 = x78.G(iz5.b(float[].class));
                }
                kdVar5 = new kd(lh7VarG6, null);
            }
            ((LinkedHashMap) obj).put("borderRadii", new zo0("borderRadii", kdVar5, zy1Var5));
            zy1 zy1Var6 = zy1.M;
            Map map6 = od.a;
            kd kdVar6 = (kd) od.a.get(new Pair(iz5.a.b(Boolean.class), Boolean.TRUE));
            if (kdVar6 == null) {
                try {
                    z46Var7 = new lh7(q40.H(kz4.l), w03.b0);
                } catch (Throwable th7) {
                    z46Var7 = new z46(th7);
                }
                if (z46Var7 instanceof z46) {
                    z46Var7 = null;
                }
                lh7 lh7VarG7 = (lh7) z46Var7;
                if (lh7VarG7 == null) {
                    lh7VarG7 = x78.G(iz5.b(Boolean.class));
                }
                kdVar6 = new kd(lh7VarG7, null);
            }
            ((LinkedHashMap) obj).put("dither", new zo0("dither", kdVar6, zy1Var6));
            lf4Var.q(aq1Var.e());
            mf4 mf4VarM = lf4Var.m();
            Trace.endSection();
            return mf4VarM;
        } catch (Throwable th8) {
            Trace.endSection();
            throw th8;
        }
    }
}
