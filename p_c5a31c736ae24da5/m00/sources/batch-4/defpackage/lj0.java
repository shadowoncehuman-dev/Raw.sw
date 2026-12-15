package defpackage;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.os.Trace;
import com.facebook.react.bridge.ReactApplicationContext;
import expo.modules.clipboard.GetImageOptions;
import expo.modules.clipboard.GetStringOptions;
import expo.modules.clipboard.SetImageOptions;
import expo.modules.clipboard.SetStringOptions;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0007B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Llj0;", "Lhf4;", "<init>", "()V", "Lmf4;", "definition", "()Lmf4;", "fj0", "expo-clipboard_release"}, k = 1, mv = {ma5.FLOAT_FIELD_NUMBER, ma5.FLOAT_FIELD_NUMBER, 0}, xi = 48)
public final class lj0 extends hf4 {
    public final z47 a = new z47(new jd(10, this));
    public fj0 b;

    public static final ClipData.Item a(lj0 lj0Var, ClipboardManager clipboardManager) {
        ClipData primaryClip = clipboardManager.getPrimaryClip();
        if (primaryClip != null) {
            if (primaryClip.getItemCount() <= 0) {
                primaryClip = null;
            }
            if (primaryClip != null) {
                return primaryClip.getItemAt(0);
            }
        }
        return null;
    }

    public final ClipboardManager b() throws nj0 {
        Object systemService = c().getSystemService("clipboard");
        ClipboardManager clipboardManager = systemService instanceof ClipboardManager ? (ClipboardManager) systemService : null;
        if (clipboardManager != null) {
            return clipboardManager;
        }
        throw new nj0("'CLIPBOARD_SERVICE' is unavailable on this device", null);
    }

    public final ReactApplicationContext c() {
        ReactApplicationContext reactApplicationContextF = getAppContext().b.f();
        if (reactApplicationContextF != null) {
            return reactApplicationContextF;
        }
        p70.s("React Application Context is null");
        return null;
    }

    public final mf4 definition() {
        Object z46Var;
        Class cls;
        Class cls2;
        Class cls3;
        Class cls4;
        im imVar;
        j30 j30Var;
        Object z46Var2;
        Object z46Var3;
        String str;
        im imVar2;
        j30 j30Var2;
        String str2;
        im imVar3;
        j30 j30Var3;
        Object z46Var4;
        Object z46Var5;
        String str3;
        im imVar4;
        j30 j30Var4;
        Object z46Var6;
        bv0.u(".ModuleDefinition", "[ExpoModulesCore] ", lj0.class);
        try {
            lf4 lf4Var = new lf4(this, false);
            LinkedHashMap linkedHashMap = lf4Var.f;
            LinkedHashMap linkedHashMap2 = lf4Var.n;
            ih7 ih7Var = lf4Var.a;
            lf4Var.l = "ExpoClipboard";
            String str4 = "getStringAsync";
            boolean zEquals = GetStringOptions.class.equals(cd5.class);
            Class cls5 = Integer.TYPE;
            Class cls6 = Float.TYPE;
            Class cls7 = Double.TYPE;
            Class cls8 = Boolean.TYPE;
            if (zEquals) {
                imVar = new im(str4, new kd[0], new nd2(this, 1), 0);
                cls2 = GetImageOptions.class;
                cls3 = cls5;
                cls = cls6;
                cls4 = cls7;
            } else {
                Map map = od.a;
                kd kdVar = (kd) od.a.get(new Pair(iz5.a.b(GetStringOptions.class), Boolean.FALSE));
                if (kdVar == null) {
                    try {
                        z46Var = new lh7(q40.H(kz4.a(GetStringOptions.class, false, ym2.a)), xp.R);
                    } catch (Throwable th) {
                        z46Var = new z46(th);
                    }
                    if (z46Var instanceof z46) {
                        z46Var = null;
                    }
                    lh7 lh7VarG = (lh7) z46Var;
                    if (lh7VarG == null) {
                        lh7VarG = x78.G(iz5.d(GetStringOptions.class));
                    }
                    kdVar = new kd(lh7VarG, ih7Var);
                }
                kd[] kdVarArr = {kdVar};
                ij0 ij0Var = new ij0(this, 0);
                if (String.class.equals(cls5)) {
                    cls = cls6;
                    cls2 = GetImageOptions.class;
                    cls3 = cls5;
                    cls4 = cls7;
                    j30Var = new j30(str4, kdVarArr, ij0Var, false, 3);
                    imVar = j30Var;
                } else {
                    cls = cls6;
                    cls2 = GetImageOptions.class;
                    cls3 = cls5;
                    cls4 = cls7;
                    if (String.class.equals(cls8)) {
                        j30Var = new j30(str4, kdVarArr, ij0Var, false, 0);
                        imVar = j30Var;
                    } else if (String.class.equals(cls4)) {
                        j30Var = new j30(str4, kdVarArr, ij0Var, false, 1);
                        imVar = j30Var;
                    } else if (String.class.equals(cls)) {
                        j30Var = new j30(str4, kdVarArr, ij0Var, false, 2);
                        imVar = j30Var;
                    } else if (String.class.equals(String.class)) {
                        j30Var = new j30(str4, kdVarArr, ij0Var, false, 4);
                        imVar = j30Var;
                    } else {
                        imVar = new im(str4, kdVarArr, ij0Var, 1);
                    }
                }
            }
            linkedHashMap.put("getStringAsync", imVar);
            String str5 = "setStringAsync";
            Map map2 = od.a;
            kd kdVar2 = (kd) od.a.get(new Pair(iz5.a.b(String.class), Boolean.FALSE));
            if (kdVar2 == null) {
                try {
                    z46Var2 = new lh7(q40.H(kz4.i), xp.S);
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
            kd kdVar3 = kdVar2;
            Map map3 = od.a;
            kd kdVar4 = (kd) od.a.get(new Pair(iz5.a.b(SetStringOptions.class), Boolean.FALSE));
            if (kdVar4 == null) {
                try {
                    z46Var3 = new lh7(q40.H(kz4.a(SetStringOptions.class, false, hl6.a)), xp.T);
                } catch (Throwable th3) {
                    z46Var3 = new z46(th3);
                }
                if (z46Var3 instanceof z46) {
                    z46Var3 = null;
                }
                lh7 lh7VarG3 = (lh7) z46Var3;
                if (lh7VarG3 == null) {
                    lh7VarG3 = x78.G(iz5.d(SetStringOptions.class));
                }
                kdVar4 = new kd(lh7VarG3, ih7Var);
            }
            kd[] kdVarArr2 = {kdVar3, kdVar4};
            ij0 ij0Var2 = new ij0(this, 1);
            if (Boolean.class.equals(cls3)) {
                j30Var2 = new j30(str5, kdVarArr2, ij0Var2, false, 3);
                imVar2 = j30Var2;
                str = "setStringAsync";
            } else if (Boolean.class.equals(cls8)) {
                j30Var2 = new j30(str5, kdVarArr2, ij0Var2, false, 0);
                imVar2 = j30Var2;
                str = "setStringAsync";
            } else if (Boolean.class.equals(cls4)) {
                j30Var2 = new j30(str5, kdVarArr2, ij0Var2, false, 1);
                imVar2 = j30Var2;
                str = "setStringAsync";
            } else if (Boolean.class.equals(cls)) {
                j30Var2 = new j30(str5, kdVarArr2, ij0Var2, false, 2);
                imVar2 = j30Var2;
                str = "setStringAsync";
            } else if (Boolean.class.equals(String.class)) {
                str = "setStringAsync";
                imVar2 = new j30(str5, kdVarArr2, ij0Var2, false, 4);
            } else {
                str = "setStringAsync";
                imVar2 = new im(str, kdVarArr2, ij0Var2, 1);
            }
            linkedHashMap.put(str, imVar2);
            String str6 = "hasStringAsync";
            kd[] kdVarArr3 = new kd[0];
            ij0 ij0Var3 = new ij0(this, 2);
            if (Boolean.class.equals(cls3)) {
                j30Var3 = new j30(str6, kdVarArr3, ij0Var3, false, 3);
                imVar3 = j30Var3;
                str2 = "hasStringAsync";
            } else if (Boolean.class.equals(cls8)) {
                j30Var3 = new j30(str6, kdVarArr3, ij0Var3, false, 0);
                imVar3 = j30Var3;
                str2 = "hasStringAsync";
            } else if (Boolean.class.equals(cls4)) {
                j30Var3 = new j30(str6, kdVarArr3, ij0Var3, false, 1);
                imVar3 = j30Var3;
                str2 = "hasStringAsync";
            } else if (Boolean.class.equals(cls)) {
                j30Var3 = new j30(str6, kdVarArr3, ij0Var3, false, 2);
                imVar3 = j30Var3;
                str2 = "hasStringAsync";
            } else if (Boolean.class.equals(String.class)) {
                j30 j30Var5 = new j30(str6, kdVarArr3, ij0Var3, false, 4);
                str2 = "hasStringAsync";
                imVar3 = j30Var5;
            } else {
                str2 = "hasStringAsync";
                imVar3 = new im(str2, kdVarArr3, ij0Var3, 1);
            }
            linkedHashMap.put(str2, imVar3);
            em emVarA = lf4Var.a("getImageAsync");
            String str7 = emVarA.a;
            ih7 ih7Var2 = emVarA.b;
            Map map4 = od.a;
            Class cls9 = cls2;
            kd kdVar5 = (kd) od.a.get(new Pair(iz5.a.b(cls9), Boolean.FALSE));
            if (kdVar5 == null) {
                try {
                    z46Var4 = new lh7(q40.H(kz4.a(cls9, false, tm2.a)), xp.U);
                } catch (Throwable th4) {
                    z46Var4 = new z46(th4);
                }
                if (z46Var4 instanceof z46) {
                    z46Var4 = null;
                }
                lh7 lh7VarG4 = (lh7) z46Var4;
                if (lh7VarG4 == null) {
                    lh7VarG4 = x78.G(iz5.d(cls9));
                }
                kdVar5 = new kd(lh7VarG4, ih7Var2);
            }
            emVarA.c = new f47(str7, new kd[]{kdVar5}, new vl(1, null, this));
            em emVarA2 = lf4Var.a("setImageAsync");
            String str8 = emVarA2.a;
            ih7 ih7Var3 = emVarA2.b;
            Map map5 = od.a;
            kd kdVar6 = (kd) od.a.get(new Pair(iz5.a.b(String.class), Boolean.FALSE));
            if (kdVar6 == null) {
                try {
                    z46Var5 = new lh7(q40.H(kz4.i), xp.V);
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
                kdVar6 = new kd(lh7VarG5, ih7Var3);
            }
            kd kdVar7 = kdVar6;
            Map map6 = od.a;
            kd kdVar8 = (kd) od.a.get(new Pair(iz5.a.b(SetImageOptions.class), Boolean.FALSE));
            if (kdVar8 == null) {
                try {
                    z46Var6 = new lh7(q40.H(kz4.a(SetImageOptions.class, false, null)), xp.W);
                } catch (Throwable th6) {
                    z46Var6 = new z46(th6);
                }
                if (z46Var6 instanceof z46) {
                    z46Var6 = null;
                }
                lh7 lh7VarG6 = (lh7) z46Var6;
                if (lh7VarG6 == null) {
                    lh7VarG6 = x78.G(iz5.d(SetImageOptions.class));
                }
                kdVar8 = new kd(lh7VarG6, ih7Var3);
            }
            emVarA2.c = new f47(str8, new kd[]{kdVar7, kdVar8}, new jj0(0, null, this));
            String str9 = "hasImageAsync";
            kd[] kdVarArr4 = new kd[0];
            int i = 3;
            ij0 ij0Var4 = new ij0(this, i);
            if (Boolean.class.equals(cls3)) {
                j30Var4 = new j30(str9, kdVarArr4, ij0Var4, false, 3);
                imVar4 = j30Var4;
                str3 = "hasImageAsync";
            } else if (Boolean.class.equals(cls8)) {
                j30Var4 = new j30(str9, kdVarArr4, ij0Var4, false, 0);
                imVar4 = j30Var4;
                str3 = "hasImageAsync";
            } else if (Boolean.class.equals(cls4)) {
                j30Var4 = new j30(str9, kdVarArr4, ij0Var4, false, 1);
                imVar4 = j30Var4;
                str3 = "hasImageAsync";
            } else if (Boolean.class.equals(cls)) {
                j30Var4 = new j30(str9, kdVarArr4, ij0Var4, false, 2);
                imVar4 = j30Var4;
                str3 = "hasImageAsync";
            } else if (Boolean.class.equals(String.class)) {
                j30 j30Var6 = new j30(str9, kdVarArr4, ij0Var4, false, 4);
                str3 = "hasImageAsync";
                imVar4 = j30Var6;
            } else {
                str3 = "hasImageAsync";
                imVar4 = new im(str3, kdVarArr4, ij0Var4, 1);
            }
            linkedHashMap.put(str3, imVar4);
            lf4Var.b("onClipboardChanged");
            fv1 fv1Var = fv1.x;
            linkedHashMap2.put(fv1Var, new fz(fv1Var, new kj0(this, 2)));
            fv1 fv1Var2 = fv1.y;
            linkedHashMap2.put(fv1Var2, new fz(fv1Var2, new kj0(this, i)));
            fv1 fv1Var3 = fv1.A;
            linkedHashMap2.put(fv1Var3, new fz(fv1Var3, new kj0(this, 0)));
            fv1 fv1Var4 = fv1.z;
            linkedHashMap2.put(fv1Var4, new fz(fv1Var4, new kj0(this, 1)));
            mf4 mf4VarM = lf4Var.m();
            Trace.endSection();
            return mf4VarM;
        } catch (Throwable th7) {
            Trace.endSection();
            throw th7;
        }
    }
}
