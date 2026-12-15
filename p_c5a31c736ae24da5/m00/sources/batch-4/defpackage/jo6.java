package defpackage;

import android.net.Uri;
import android.os.Trace;
import com.facebook.react.bridge.ReactApplicationContext;
import expo.modules.kotlin.services.FilePermissionService;
import expo.modules.sharing.SharingOptions;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Ljo6;", "Lhf4;", "<init>", "()V", "Lmf4;", "definition", "()Lmf4;", "expo-sharing_release"}, k = 1, mv = {ma5.FLOAT_FIELD_NUMBER, ma5.FLOAT_FIELD_NUMBER, 0}, xi = 48)
public final class jo6 extends hf4 {
    public cd5 a;

    public static final File a(jo6 jo6Var, String str) {
        if (str == null) {
            throw new a83("URL to share cannot be null.");
        }
        Uri uri = Uri.parse(str);
        if (!"file".equals(uri.getScheme())) {
            throw new a83(dr0.j("Only local file URLs are supported (expected scheme to be 'file', got '", uri.getScheme(), "'."));
        }
        String path = uri.getPath();
        if (path == null) {
            throw new a83("Path component of the URL to share cannot be null.");
        }
        jo6Var.getAppContext().e();
        if (FilePermissionService.d(jo6Var.b(), path).contains(s42.x)) {
            return new File(path);
        }
        throw new a83("Not allowed to read file under given URL.");
    }

    public final ReactApplicationContext b() {
        ReactApplicationContext reactApplicationContextF = getAppContext().b.f();
        if (reactApplicationContextF != null) {
            return reactApplicationContextF;
        }
        of7.o();
        return null;
    }

    public final mf4 definition() {
        Object z46Var;
        Object z46Var2;
        bv0.u(".ModuleDefinition", "[ExpoModulesCore] ", jo6.class);
        try {
            lf4 lf4Var = new lf4(this, false);
            LinkedHashMap linkedHashMap = lf4Var.d;
            LinkedHashMap linkedHashMap2 = lf4Var.f;
            lf4Var.l = "ExpoSharing";
            ih7 ih7Var = lf4Var.a;
            Map map = od.a;
            kd kdVar = (kd) od.a.get(new Pair(iz5.a.b(String.class), Boolean.TRUE));
            if (kdVar == null) {
                try {
                    z46Var = new lh7(q40.H(kz4.j), ld4.Y);
                } catch (Throwable th) {
                    z46Var = new z46(th);
                }
                if (z46Var instanceof z46) {
                    z46Var = null;
                }
                lh7 lh7VarG = (lh7) z46Var;
                if (lh7VarG == null) {
                    lh7VarG = x78.G(iz5.b(String.class));
                }
                kdVar = new kd(lh7VarG, ih7Var);
            }
            Map map2 = od.a;
            kd kdVar2 = (kd) od.a.get(new Pair(iz5.a.b(SharingOptions.class), Boolean.FALSE));
            if (kdVar2 == null) {
                try {
                    z46Var2 = new lh7(q40.H(kz4.a(SharingOptions.class, false, ko6.a)), ld4.Z);
                } catch (Throwable th2) {
                    z46Var2 = new z46(th2);
                }
                if (z46Var2 instanceof z46) {
                    z46Var2 = null;
                }
                lh7 lh7VarG2 = (lh7) z46Var2;
                if (lh7VarG2 == null) {
                    lh7VarG2 = x78.G(iz5.d(SharingOptions.class));
                }
                kdVar2 = new kd(lh7VarG2, ih7Var);
            }
            linkedHashMap2.put("shareAsync", new im("shareAsync", new kd[]{kdVar, kdVar2}, new ho6(this, 0), 0));
            kd[] kdVarArr = new kd[0];
            LinkedHashMap linkedHashMap3 = j56.a;
            h56 h56Var = (h56) linkedHashMap3.get(Object.class);
            if (h56Var == null) {
                x93 x93VarS = un2.s(Object.class);
                if (x93VarS == null) {
                    x93VarS = un2.w(Object.class, null);
                }
                h56 h56Var2 = new h56(x93VarS);
                linkedHashMap3.put(Object.class, h56Var2);
                h56Var = h56Var2;
            }
            linkedHashMap.put("getSharedPayloads", new u47("getSharedPayloads", kdVarArr, h56Var, new io6(this, 1)));
            linkedHashMap2.put("getResolvedSharedPayloadsAsync", new im("getResolvedSharedPayloadsAsync", new kd[0], new io6(this, 0), 1));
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
            linkedHashMap.put("clearSharedPayloads", new u47("clearSharedPayloads", kdVarArr2, h56Var3, new c72(18)));
            lf4Var.n.put(fv1.D, new xu1(new ho6(this, 1)));
            mf4 mf4VarM = lf4Var.m();
            Trace.endSection();
            return mf4VarM;
        } catch (Throwable th3) {
            Trace.endSection();
            throw th3;
        }
    }
}
