package defpackage;

import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Trace;
import android.util.Log;
import com.facebook.react.bridge.ReactApplicationContext;
import expo.modules.font.FontFaceRecord;
import expo.modules.kotlin.exception.CodedException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Luc2;", "Lhf4;", "<init>", "()V", "Lmf4;", "definition", "()Lmf4;", "expo-font_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class uc2 extends hf4 {
    public static final List a(yx5 yx5Var, uc2 uc2Var) throws IOException {
        List list = (List) yx5Var.x;
        if (list == null) {
            ReactApplicationContext reactApplicationContextF = uc2Var.getAppContext().b.f();
            list = null;
            if (reactApplicationContextF != null) {
                AssetManager assets = reactApplicationContextF.getAssets();
                Pattern patternCompile = Pattern.compile("^(.+?)(_bold|_italic|_bold_italic)?\\.(ttf|otf)$");
                patternCompile.getClass();
                Set setF1 = gl0.f1(ko5.e.b.keySet());
                String[] list2 = assets.list("fonts/");
                if (list2 != null) {
                    ArrayList arrayList = new ArrayList();
                    for (String str : list2) {
                        str.getClass();
                        Matcher matcher = patternCompile.matcher(str);
                        matcher.getClass();
                        n21 n21Var = !matcher.find(0) ? null : new n21(matcher, str);
                        String str2 = n21Var != null ? (String) ((g24) n21Var.u()).get(1) : null;
                        if (str2 != null) {
                            arrayList.add(str2);
                        }
                    }
                    list = arrayList;
                }
                if (list == null) {
                    list = dr1.x;
                }
                Set setE1 = gl0.e1(setF1);
                ml0.n0(setE1, list);
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : setE1) {
                    if (!m17.s0((String) obj)) {
                        arrayList2.add(obj);
                    }
                }
                yx5Var.x = arrayList2;
                return arrayList2;
            }
            of7.o();
        }
        return list;
    }

    public final Typeface b(String str, String str2) throws CodedException {
        ByteBuffer byteBufferD;
        ReactApplicationContext reactApplicationContextF = getAppContext().b.f();
        Typeface typefaceE = null;
        if (reactApplicationContextF == null) {
            of7.o();
            return null;
        }
        md2 md2VarR = uo4.r(str2, str, reactApplicationContextF);
        if (Build.VERSION.SDK_INT >= 29 && (byteBufferD = md2VarR.d()) != null) {
            try {
                typefaceE = q40.e(byteBufferD);
            } catch (IOException e) {
                Log.w("ExpoFontLoader", "Couldn't build the weights of '" + str + "' from its `wght` axis, so `fontWeight` won't apply to it — it renders at the font's default weight throughout. Load a separate static font file for each weight you need.", e);
            } catch (RuntimeException e2) {
                Log.e("ExpoFontLoader", "expo-font couldn't build the weights of '" + str + "' because of an internal error, so `fontWeight` won't apply to it. Please report this at https://github.com/expo/expo/issues.", e2);
            }
        }
        return typefaceE == null ? md2VarR.b() : typefaceE;
    }

    public final mf4 definition() {
        h56 h56Var;
        Object z46Var;
        Object z46Var2;
        String str;
        im imVar;
        j30 j30Var;
        Object z46Var3;
        Throwable th;
        Class cls;
        Object z46Var4;
        String str2;
        im imVar2;
        j30 j30Var2;
        Class cls2 = Integer.TYPE;
        bv0.u(".ModuleDefinition", "[ExpoModulesCore] ", getClass());
        try {
            lf4 lf4Var = new lf4(this, false);
            LinkedHashMap linkedHashMap = ((ru4) lf4Var).f;
            ih7 ih7Var = ((ru4) lf4Var).a;
            yx5 yx5Var = new yx5();
            lf4Var.l = "ExpoFontLoader";
            kd[] kdVarArr = new kd[0];
            LinkedHashMap linkedHashMap2 = j56.a;
            h56 h56Var2 = (h56) linkedHashMap2.get(Object.class);
            if (h56Var2 != null) {
                h56Var = h56Var2;
            } else {
                x93 x93VarS = un2.s(Object.class);
                if (x93VarS == null) {
                    x93VarS = un2.w(Object.class, null);
                }
                h56Var = new h56(x93VarS);
                linkedHashMap2.put(Object.class, h56Var);
            }
            ((ru4) lf4Var).d.put("getLoadedFonts", new u47("getLoadedFonts", kdVarArr, h56Var, new tc2(yx5Var, this)));
            Map map = od.a;
            kd kdVar = (kd) od.a.get(new Pair(iz5.a.b(String.class), Boolean.FALSE));
            if (kdVar == null) {
                try {
                    z46Var = new lh7(q40.H(kz4.i), b72.S);
                } catch (Throwable th2) {
                    z46Var = new z46(th2);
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
                    z46Var2 = new lh7(q40.H(kz4.i), b72.T);
                } catch (Throwable th3) {
                    z46Var2 = new z46(th3);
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
            kd[] kdVarArr2 = {kdVar2, kdVar3};
            tc2 tc2Var = new tc2(this, yx5Var, 0);
            boolean zEquals = Unit.class.equals(cls2);
            Class cls3 = Float.TYPE;
            Class cls4 = Double.TYPE;
            Class cls5 = Boolean.TYPE;
            if (zEquals) {
                j30Var = new j30("loadAsync", kdVarArr2, tc2Var, false, 3);
                imVar = j30Var;
                str = "loadAsync";
            } else if (Unit.class.equals(cls5)) {
                j30Var = new j30("loadAsync", kdVarArr2, tc2Var, false, 0);
                imVar = j30Var;
                str = "loadAsync";
            } else if (Unit.class.equals(cls4)) {
                j30Var = new j30("loadAsync", kdVarArr2, tc2Var, false, 1);
                imVar = j30Var;
                str = "loadAsync";
            } else if (Unit.class.equals(cls3)) {
                j30Var = new j30("loadAsync", kdVarArr2, tc2Var, false, 2);
                imVar = j30Var;
                str = "loadAsync";
            } else if (Unit.class.equals(String.class)) {
                str = "loadAsync";
                imVar = new j30("loadAsync", kdVarArr2, tc2Var, false, 4);
            } else {
                str = "loadAsync";
                imVar = new im(str, kdVarArr2, tc2Var, 1);
            }
            linkedHashMap.put(str, imVar);
            Map map3 = od.a;
            kd kdVar4 = (kd) od.a.get(new Pair(iz5.a.b(String.class), Boolean.FALSE));
            if (kdVar4 == null) {
                try {
                    z46Var3 = new lh7(q40.H(kz4.i), b72.U);
                } catch (Throwable th4) {
                    z46Var3 = new z46(th4);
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
            kd kdVar6 = (kd) od.a.get(new Pair(iz5.a.b(List.class), Boolean.FALSE));
            if (kdVar6 == null) {
                try {
                    cls = FontFaceRecord.class;
                    try {
                        z46Var4 = new lh7(q40.H(kz4.b(List.class, false, Arrays.asList(kz4.a(cls, false, sc2.a)))), b72.V);
                    } catch (Throwable th5) {
                        th = th5;
                        z46Var4 = new z46(th);
                    }
                } catch (Throwable th6) {
                    th = th6;
                    cls = FontFaceRecord.class;
                }
                if (z46Var4 instanceof z46) {
                    z46Var4 = null;
                }
                lh7 lh7VarG4 = (lh7) z46Var4;
                if (lh7VarG4 == null) {
                    lk3 lk3Var = lk3.c;
                    lh7VarG4 = x78.G(iz5.e(List.class, ek8.s(iz5.d(cls))));
                }
                kdVar6 = new kd(lh7VarG4, ih7Var);
            }
            kd[] kdVarArr3 = {kdVar5, kdVar6};
            tc2 tc2Var2 = new tc2(this, yx5Var, 1);
            if (Unit.class.equals(cls2)) {
                j30Var2 = new j30("loadFontFamilyAsync", kdVarArr3, tc2Var2, false, 3);
                imVar2 = j30Var2;
                str2 = "loadFontFamilyAsync";
            } else if (Unit.class.equals(cls5)) {
                j30Var2 = new j30("loadFontFamilyAsync", kdVarArr3, tc2Var2, false, 0);
                imVar2 = j30Var2;
                str2 = "loadFontFamilyAsync";
            } else if (Unit.class.equals(cls4)) {
                j30Var2 = new j30("loadFontFamilyAsync", kdVarArr3, tc2Var2, false, 1);
                imVar2 = j30Var2;
                str2 = "loadFontFamilyAsync";
            } else if (Unit.class.equals(cls3)) {
                j30Var2 = new j30("loadFontFamilyAsync", kdVarArr3, tc2Var2, false, 2);
                imVar2 = j30Var2;
                str2 = "loadFontFamilyAsync";
            } else if (Unit.class.equals(String.class)) {
                str2 = "loadFontFamilyAsync";
                imVar2 = new j30("loadFontFamilyAsync", kdVarArr3, tc2Var2, false, 4);
            } else {
                str2 = "loadFontFamilyAsync";
                imVar2 = new im(str2, kdVarArr3, tc2Var2, 1);
            }
            linkedHashMap.put(str2, imVar2);
            mf4 mf4VarM = lf4Var.m();
            Trace.endSection();
            return mf4VarM;
        } catch (Throwable th7) {
            Trace.endSection();
            throw th7;
        }
    }
}
