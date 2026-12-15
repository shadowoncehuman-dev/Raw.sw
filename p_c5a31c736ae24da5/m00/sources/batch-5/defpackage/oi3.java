package defpackage;

import android.os.Bundle;
import expo.modules.kotlin.jni.JNIUtils;
import expo.modules.kotlin.jni.JavaScriptModuleObject;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class oi3 extends ji3 {
    public final qf4 c;

    public oi3(qf4 qf4Var, ou1 ou1Var, WeakReference weakReference) {
        super(ou1Var, weakReference);
        this.c = qf4Var;
    }

    public final void a(String str) {
        String[] strArr;
        mv1 mv1Var = this.c.c.h;
        if (mv1Var == null || (strArr = mv1Var.a) == null || !zk.R(str, strArr)) {
            p70.q(dr0.j("Unsupported event: ", str, "."));
        }
    }

    public final void b(String str, Map map) throws Exception {
        str.getClass();
        a(str);
        c(str, map != null ? un2.a0(map) : null);
    }

    public final void c(String str, Map map) throws Exception {
        qf4 qf4Var = this.c;
        p76 runtime = qf4Var.a.getRuntime();
        JavaScriptModuleObject javaScriptModuleObject = qf4Var.d ? (JavaScriptModuleObject) qf4Var.e.getValue() : null;
        if (javaScriptModuleObject == null) {
            return;
        }
        try {
            JNIUtils.emitEvent(javaScriptModuleObject, runtime.d(), str, map);
        } catch (Exception e) {
            if (javaScriptModuleObject.a()) {
                throw e;
            }
        }
    }

    public final void e(String str, Bundle bundle) throws Exception {
        LinkedHashMap linkedHashMap;
        str.getClass();
        a(str);
        if (bundle != null) {
            linkedHashMap = new LinkedHashMap();
            for (String str2 : bundle.keySet()) {
                linkedHashMap.put(str2, uo4.h(2, bundle.get(str2)));
            }
        } else {
            linkedHashMap = null;
        }
        c(str, linkedHashMap);
    }
}
