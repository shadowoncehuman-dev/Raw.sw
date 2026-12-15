package defpackage;

import android.content.res.Resources;
import android.net.Uri;
import android.os.Trace;
import com.facebook.react.bridge.ReactApplicationContext;
import expo.modules.kotlin.services.FilePermissionService;
import java.io.File;
import java.io.InputStream;
import java.net.URI;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lzl;", "Lhf4;", "<init>", "()V", "Lmf4;", "definition", "()Lmf4;", "expo-asset_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class zl extends hf4 {
    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    public static final Object a(zl zlVar, mh mhVar, URI uri, File file, tt0 tt0Var) throws qv1, dl7 {
        wl wlVar;
        if (tt0Var instanceof wl) {
            wlVar = (wl) tt0Var;
            int i = wlVar.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                wlVar.z = i - Integer.MIN_VALUE;
            } else {
                wlVar = new wl(zlVar, tt0Var);
            }
        } else {
            wlVar = new wl(zlVar, tt0Var);
        }
        Object objM = wlVar.x;
        int i2 = wlVar.z;
        if (i2 == 0) {
            tn2.C(objM);
            File parentFile = file.getParentFile();
            if (parentFile == null || !parentFile.exists()) {
                file.mkdirs();
            }
            mhVar.e();
            ReactApplicationContext reactApplicationContextF = zlVar.getAppContext().b.f();
            if (reactApplicationContextF == null) {
                throw new qv1();
            }
            String parent = file.getParent();
            if (parent == null) {
                p70.s("Required value was null.");
                return null;
            }
            if (!FilePermissionService.d(reactApplicationContextF, parent).contains(s42.y)) {
                String string = uri.toString();
                string.getClass();
                throw new dl7("Unable to download asset from url: ".concat(string), null);
            }
            mc1 mc1VarB = qj8.b(mhVar.f, new xl(zlVar, uri, file, null, 0));
            wlVar.z = 1;
            objM = mc1VarB.m(wlVar);
            ov0 ov0Var = ov0.x;
            if (objM == ov0Var) {
                return ov0Var;
            }
        } else {
            if (i2 != 1) {
                a66.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            tn2.C(objM);
        }
        objM.getClass();
        return objM;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    public static final Object b(zl zlVar, URI uri, tt0 tt0Var) throws v12, qv1 {
        yl ylVar;
        String str;
        if (tt0Var instanceof yl) {
            ylVar = (yl) tt0Var;
            int i = ylVar.A;
            if ((i & Integer.MIN_VALUE) != 0) {
                ylVar.A = i - Integer.MIN_VALUE;
            } else {
                ylVar = new yl(zlVar, tt0Var);
            }
        } else {
            ylVar = new yl(zlVar, tt0Var);
        }
        Object objB = ylVar.y;
        int i2 = ylVar.A;
        Integer numValueOf = null;
        if (i2 == 0) {
            tn2.C(objB);
            String string = uri.toString();
            string.getClass();
            if (!m17.j0(string, ":", false)) {
                ReactApplicationContext reactApplicationContextF = zlVar.getAppContext().b.f();
                if (reactApplicationContextF == null) {
                    throw new qv1();
                }
                Resources resources = reactApplicationContextF.getResources();
                String packageName = reactApplicationContextF.getPackageName();
                int identifier = resources.getIdentifier(string, "raw", packageName);
                Integer numValueOf2 = Integer.valueOf(identifier);
                if (identifier == 0) {
                    numValueOf2 = null;
                }
                if (numValueOf2 == null) {
                    int identifier2 = resources.getIdentifier(string, "drawable", packageName);
                    Integer numValueOf3 = Integer.valueOf(identifier2);
                    if (identifier2 != 0) {
                        numValueOf = numValueOf3;
                    }
                } else {
                    numValueOf = numValueOf2;
                }
                if (numValueOf == null) {
                    throw new Resources.NotFoundException(string);
                }
                InputStream inputStreamOpenRawResource = reactApplicationContextF.getResources().openRawResource(numValueOf.intValue());
                inputStreamOpenRawResource.getClass();
                return inputStreamOpenRawResource;
            }
            if (u17.h0(string, "file:///android_res/", false)) {
                ReactApplicationContext reactApplicationContextF2 = zlVar.getAppContext().b.f();
                if (reactApplicationContextF2 == null) {
                    throw new qv1();
                }
                if (!u17.h0(string, "file:///android_res/", false)) {
                    throw new a83("Invalid resource file path: ".concat(string));
                }
                List<String> pathSegments = Uri.parse(string).getPathSegments();
                if (pathSegments.size() < 3) {
                    throw new a83("Invalid resource file path: ".concat(string));
                }
                String str2 = pathSegments.get(1);
                str2.getClass();
                String strJ0 = m17.J0(str2, '-');
                String str3 = pathSegments.get(2);
                str3.getClass();
                int identifier3 = reactApplicationContextF2.getResources().getIdentifier(m17.L0('.', str3, str3), strJ0, reactApplicationContextF2.getPackageName());
                numValueOf = identifier3 != 0 ? Integer.valueOf(identifier3) : null;
                if (numValueOf == null) {
                    throw new Resources.NotFoundException(string);
                }
                InputStream inputStreamOpenRawResource2 = reactApplicationContextF2.getResources().openRawResource(numValueOf.intValue());
                inputStreamOpenRawResource2.getClass();
                return inputStreamOpenRawResource2;
            }
            ylVar.x = string;
            ylVar.A = 1;
            objB = ua1.B(string, ylVar);
            ov0 ov0Var = ov0.x;
            if (objB == ov0Var) {
                return ov0Var;
            }
            str = string;
        } else {
            if (i2 != 1) {
                a66.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str = ylVar.x;
            tn2.C(objB);
        }
        InputStream inputStream = (InputStream) objB;
        if (inputStream != null) {
            return inputStream;
        }
        str.getClass();
        throw new v12("Failed to download asset from url: ".concat(str), null);
    }

    public final mf4 definition() {
        Object z46Var;
        Object z46Var2;
        Object z46Var3;
        bv0.u(".ModuleDefinition", "[ExpoModulesCore] ", zl.class);
        try {
            lf4 lf4Var = new lf4(this, false);
            lf4Var.l = "ExpoAsset";
            em emVarA = lf4Var.a("downloadAsync");
            String str = emVarA.a;
            ih7 ih7Var = emVarA.b;
            Map map = od.a;
            kd kdVar = (kd) od.a.get(new Pair(iz5.a.b(URI.class), Boolean.FALSE));
            if (kdVar == null) {
                try {
                    z46Var = new lh7(q40.H(kz4.a(URI.class, false, null)), nd.Y);
                } catch (Throwable th) {
                    z46Var = new z46(th);
                }
                if (z46Var instanceof z46) {
                    z46Var = null;
                }
                lh7 lh7VarG = (lh7) z46Var;
                if (lh7VarG == null) {
                    lh7VarG = x78.G(iz5.d(URI.class));
                }
                kdVar = new kd(lh7VarG, ih7Var);
            }
            Map map2 = od.a;
            kd kdVar2 = (kd) od.a.get(new Pair(iz5.a.b(String.class), Boolean.TRUE));
            if (kdVar2 == null) {
                try {
                    z46Var2 = new lh7(q40.H(kz4.j), nd.Z);
                } catch (Throwable th2) {
                    z46Var2 = new z46(th2);
                }
                if (z46Var2 instanceof z46) {
                    z46Var2 = null;
                }
                lh7 lh7VarG2 = (lh7) z46Var2;
                if (lh7VarG2 == null) {
                    lh7VarG2 = x78.G(iz5.b(String.class));
                }
                kdVar2 = new kd(lh7VarG2, ih7Var);
            }
            Map map3 = od.a;
            kd kdVar3 = (kd) od.a.get(new Pair(iz5.a.b(String.class), Boolean.FALSE));
            if (kdVar3 == null) {
                try {
                    z46Var3 = new lh7(q40.H(kz4.i), nd.a0);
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
            emVarA.c = new f47(str, new kd[]{kdVar, kdVar2, kdVar3}, new vl(0, null, this));
            mf4 mf4VarM = lf4Var.m();
            Trace.endSection();
            return mf4VarM;
        } catch (Throwable th4) {
            Trace.endSection();
            throw th4;
        }
    }
}
