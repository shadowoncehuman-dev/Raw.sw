package defpackage;

import android.app.Activity;
import android.net.Uri;
import com.facebook.react.bridge.ReactApplicationContext;
import expo.modules.kotlin.jni.JavaScriptObject;
import expo.modules.kotlin.jni.WorkletRuntimeInstaller;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class uu0 implements Function1 {
    public final /* synthetic */ int x;
    public final /* synthetic */ wu0 y;

    public /* synthetic */ uu0(wu0 wu0Var, int i) {
        this.x = i;
        this.y = wu0Var;
    }

    public final Object invoke(Object obj) throws qv1 {
        tn5 reactDelegate;
        int i = this.x;
        LinkedHashMap linkedHashMap = null;
        wu0 wu0Var = this.y;
        switch (i) {
            case 0:
                Object[] objArr = (Object[]) obj;
                objArr.getClass();
                Activity activityI = wu0Var.getAppContext().i();
                qm5 qm5Var = activityI instanceof qm5 ? (qm5) activityI : null;
                if (qm5Var != null && (reactDelegate = qm5Var.W.getReactDelegate()) != null) {
                    reactDelegate.d();
                }
                return Unit.INSTANCE;
            case 1:
                Object[] objArr2 = (Object[]) obj;
                objArr2.getClass();
                Object obj2 = objArr2[0];
                String str = (String) objArr2[1];
                qf4 qf4VarB = wu0Var.getAppContext().i.b((String) obj2);
                if (qf4VarB == null) {
                    return null;
                }
                Map map = qf4VarB.c.c;
                if (str == null) {
                    str = "DEFAULT_MODULE_VIEW";
                }
                xw7 xw7Var = (xw7) map.get(str);
                if (xw7Var == null) {
                    return null;
                }
                Set setKeySet = xw7Var.c.keySet();
                int iQ = y14.Q(il0.j0(setKeySet, 10));
                if (iQ < 16) {
                    iQ = 16;
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(iQ);
                for (Object obj3 : setKeySet) {
                    linkedHashMap2.put(obj3, Boolean.TRUE);
                }
                jm4 jm4Var = xw7Var.f;
                if (jm4Var != null) {
                    String[] strArr = (String[]) jm4Var.y;
                    int iQ2 = y14.Q(strArr.length);
                    linkedHashMap = new LinkedHashMap(iQ2 >= 16 ? iQ2 : 16);
                    for (String str2 : strArr) {
                        linkedHashMap.put(qj8.t(str2), y14.R(new Pair("registrationName", str2)));
                    }
                }
                return x14.U(new Pair[]{new Pair("validAttributes", linkedHashMap2), new Pair("directEventTypes", linkedHashMap)});
            case 2:
                Object[] objArr3 = (Object[]) obj;
                objArr3.getClass();
                JavaScriptObject javaScriptObject = (JavaScriptObject) objArr3[0];
                if (!k68.a()) {
                    a66.m("Couldn't install Expo Modules on the worklets UI runtime because the worklets integration isn't available. Make sure `react-native-worklets` is installed and rebuild the app.");
                    return null;
                }
                long jResolveUIRuntimePointer = WorkletRuntimeInstaller.resolveUIRuntimePointer(javaScriptObject);
                if (jResolveUIRuntimePointer != 0) {
                    qj8.z(new zq(wu0Var, jResolveUIRuntimePointer, null));
                    return Unit.INSTANCE;
                }
                a66.m("Couldn't resolve the worklets UI runtime from the provided holder. Make sure `react-native-worklets` is installed and rebuild the app.");
                return null;
            case 3:
                ((Object[]) obj).getClass();
                ReactApplicationContext reactApplicationContextF = wu0Var.getAppContext().b.f();
                if (reactApplicationContextF == null) {
                    throw new qv1();
                }
                return Uri.fromFile(reactApplicationContextF.getCacheDir()) + "/";
            default:
                ((Object[]) obj).getClass();
                ReactApplicationContext reactApplicationContextF2 = wu0Var.getAppContext().b.f();
                if (reactApplicationContextF2 == null) {
                    throw new qv1();
                }
                return Uri.fromFile(reactApplicationContextF2.getFilesDir()) + "/";
        }
    }
}
