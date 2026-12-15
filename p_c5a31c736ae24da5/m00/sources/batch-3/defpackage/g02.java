package defpackage;

import android.graphics.Color;
import android.os.Trace;
import android.util.TypedValue;
import com.facebook.react.bridge.ReactApplicationContext;
import expo.modules.notifications.R;
import expo.modules.notifications.service.NotificationsService;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lg02;", "Lhf4;", "<init>", "()V", "Lmf4;", "definition", "()Lmf4;", "expo-router_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
public final class g02 extends hf4 {
    public static final Map a = x14.U(new Pair[]{new Pair("primary", Integer.valueOf(R.attr.colorPrimary)), new Pair("onprimary", Integer.valueOf(R.attr.colorOnPrimary)), new Pair("primarycontainer", Integer.valueOf(R.attr.colorPrimaryContainer)), new Pair("onprimarycontainer", Integer.valueOf(R.attr.colorOnPrimaryContainer)), new Pair("primaryinverse", Integer.valueOf(R.attr.colorPrimaryInverse)), new Pair("primaryfixed", Integer.valueOf(R.attr.colorPrimaryFixed)), new Pair("primaryfixeddim", Integer.valueOf(R.attr.colorPrimaryFixedDim)), new Pair("onprimaryfixed", Integer.valueOf(R.attr.colorOnPrimaryFixed)), new Pair("onprimaryfixedvariant", Integer.valueOf(R.attr.colorOnPrimaryFixedVariant)), new Pair("secondary", Integer.valueOf(R.attr.colorSecondary)), new Pair("onsecondary", Integer.valueOf(R.attr.colorOnSecondary)), new Pair("secondarycontainer", Integer.valueOf(R.attr.colorSecondaryContainer)), new Pair("onsecondarycontainer", Integer.valueOf(R.attr.colorOnSecondaryContainer)), new Pair("secondaryfixed", Integer.valueOf(R.attr.colorSecondaryFixed)), new Pair("secondaryfixeddim", Integer.valueOf(R.attr.colorSecondaryFixedDim)), new Pair("onsecondaryfixed", Integer.valueOf(R.attr.colorOnSecondaryFixed)), new Pair("onsecondaryfixedvariant", Integer.valueOf(R.attr.colorOnSecondaryFixedVariant)), new Pair("tertiary", Integer.valueOf(R.attr.colorTertiary)), new Pair("ontertiary", Integer.valueOf(R.attr.colorOnTertiary)), new Pair("tertiarycontainer", Integer.valueOf(R.attr.colorTertiaryContainer)), new Pair("ontertiarycontainer", Integer.valueOf(R.attr.colorOnTertiaryContainer)), new Pair("tertiaryfixed", Integer.valueOf(R.attr.colorTertiaryFixed)), new Pair("tertiaryfixeddim", Integer.valueOf(R.attr.colorTertiaryFixedDim)), new Pair("ontertiaryfixed", Integer.valueOf(R.attr.colorOnTertiaryFixed)), new Pair("ontertiaryfixedvariant", Integer.valueOf(R.attr.colorOnTertiaryFixedVariant)), new Pair("error", Integer.valueOf(R.attr.colorError)), new Pair("onerror", Integer.valueOf(R.attr.colorOnError)), new Pair("errorcontainer", Integer.valueOf(R.attr.colorErrorContainer)), new Pair("onerrorcontainer", Integer.valueOf(R.attr.colorOnErrorContainer)), new Pair("outline", Integer.valueOf(R.attr.colorOutline)), new Pair("outlinevariant", Integer.valueOf(R.attr.colorOutlineVariant)), new Pair("background", Integer.valueOf(android.R.attr.colorBackground)), new Pair("onbackground", Integer.valueOf(R.attr.colorOnBackground)), new Pair("surface", Integer.valueOf(R.attr.colorSurface)), new Pair("onsurface", Integer.valueOf(R.attr.colorOnSurface)), new Pair("surfacevariant", Integer.valueOf(R.attr.colorSurfaceVariant)), new Pair("onsurfacevariant", Integer.valueOf(R.attr.colorOnSurfaceVariant)), new Pair("surfaceinverse", Integer.valueOf(R.attr.colorSurfaceInverse)), new Pair("onsurfaceinverse", Integer.valueOf(R.attr.colorOnSurfaceInverse)), new Pair("surfacebright", Integer.valueOf(R.attr.colorSurfaceBright)), new Pair("surfacedim", Integer.valueOf(R.attr.colorSurfaceDim)), new Pair("surfacecontainer", Integer.valueOf(R.attr.colorSurfaceContainer)), new Pair("surfacecontainerlow", Integer.valueOf(R.attr.colorSurfaceContainerLow)), new Pair("surfacecontainerlowest", Integer.valueOf(R.attr.colorSurfaceContainerLowest)), new Pair("surfacecontainerhigh", Integer.valueOf(R.attr.colorSurfaceContainerHigh)), new Pair("surfacecontainerhighest", Integer.valueOf(R.attr.colorSurfaceContainerHighest))});

    public final String a(int i, String str) {
        ReactApplicationContext reactApplicationContextF = getAppContext().b.f();
        if (reactApplicationContextF == null) {
            of7.o();
            return null;
        }
        ot0 ot0Var = new ot0(reactApplicationContextF, i);
        String lowerCase = str.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        Integer num = (Integer) a.get(lowerCase);
        if (num != null) {
            TypedValue typedValueZ = oc8.z(ot0Var, num.intValue());
            Integer numValueOf = typedValueZ != null ? Integer.valueOf(qj8.w(ot0Var, typedValueZ)) : null;
            if (numValueOf != null) {
                int iIntValue = numValueOf.intValue();
                return String.format("#%02x%02x%02x", Arrays.copyOf(new Object[]{Integer.valueOf(Color.red(iIntValue)), Integer.valueOf(Color.green(iIntValue)), Integer.valueOf(Color.blue(iIntValue))}, 3));
            }
        }
        return null;
    }

    public final String b() {
        ReactApplicationContext reactApplicationContextF = getAppContext().b.f();
        if (reactApplicationContextF != null) {
            int i = reactApplicationContextF.getResources().getConfiguration().uiMode & 48;
            return (i == 16 || i != 32) ? "light" : "dark";
        }
        of7.o();
        return null;
    }

    public final mf4 definition() {
        Object z46Var;
        Object z46Var2;
        Object z46Var3;
        Object z46Var4;
        bv0.u(".ModuleDefinition", "[ExpoModulesCore] ", g02.class);
        try {
            lf4 lf4Var = new lf4(this, false);
            LinkedHashMap linkedHashMap = ((ru4) lf4Var).d;
            ih7 ih7Var = ((ru4) lf4Var).a;
            lf4Var.l = "ExpoRouter";
            Map map = od.a;
            kd kdVar = (kd) od.a.get(new Pair(iz5.a.b(String.class), Boolean.FALSE));
            if (kdVar == null) {
                try {
                    z46Var = new lh7(q40.H(kz4.i), iz1.M);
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
            Map map2 = od.a;
            kd kdVar2 = (kd) od.a.get(new Pair(iz5.a.b(String.class), Boolean.FALSE));
            if (kdVar2 == null) {
                try {
                    z46Var2 = new lh7(q40.H(kz4.i), iz1.N);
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
                kdVar2 = new kd(lh7VarG2, ih7Var);
            }
            kd[] kdVarArr = {kdVar, kdVar2};
            LinkedHashMap linkedHashMap2 = j56.a;
            h56 h56Var = (h56) linkedHashMap2.get(String.class);
            if (h56Var == null) {
                x93 x93VarS = un2.s(String.class);
                if (x93VarS == null) {
                    x93VarS = un2.w(String.class, null);
                }
                h56 h56Var2 = new h56(x93VarS);
                linkedHashMap2.put(String.class, h56Var2);
                h56Var = h56Var2;
            }
            linkedHashMap.put("Material3Color", new u47("Material3Color", kdVarArr, h56Var, new f02(this, 0)));
            Map map3 = od.a;
            kd kdVar3 = (kd) od.a.get(new Pair(iz5.a.b(String.class), Boolean.FALSE));
            if (kdVar3 == null) {
                try {
                    z46Var3 = new lh7(q40.H(kz4.i), iz1.O);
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
                kdVar3 = new kd(lh7VarG3, ih7Var);
            }
            Map map4 = od.a;
            kd kdVar4 = (kd) od.a.get(new Pair(iz5.a.b(String.class), Boolean.FALSE));
            if (kdVar4 == null) {
                try {
                    z46Var4 = new lh7(q40.H(kz4.i), iz1.P);
                } catch (Throwable th4) {
                    z46Var4 = new z46(th4);
                }
                if (z46Var4 instanceof z46) {
                    z46Var4 = null;
                }
                lh7 lh7VarG4 = (lh7) z46Var4;
                if (lh7VarG4 == null) {
                    lh7VarG4 = x78.G(iz5.d(String.class));
                }
                kdVar4 = new kd(lh7VarG4, ih7Var);
            }
            kd[] kdVarArr2 = {kdVar3, kdVar4};
            LinkedHashMap linkedHashMap3 = j56.a;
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
            linkedHashMap.put("Material3DynamicColor", new u47("Material3DynamicColor", kdVarArr2, h56Var3, new f02(this, 1)));
            mf4 mf4VarM = lf4Var.m();
            Trace.endSection();
            return mf4VarM;
        } catch (Throwable th5) {
            Trace.endSection();
            throw th5;
        }
    }
}
