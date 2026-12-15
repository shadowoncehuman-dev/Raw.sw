package defpackage;

import android.content.Context;
import android.view.View;
import com.facebook.react.bridge.ReactContext;
import expo.modules.adapters.react.NativeModulesProxy;
import expo.modules.kotlin.exception.CodedException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class xw7 {
    public final l82 a;
    public final Class b;
    public final Map c;
    public final String d;
    public final Function1 e;
    public final jm4 f;
    public final Function1 g;
    public final List h;
    public final List i;

    public xw7(l82 l82Var, Class cls, LinkedHashMap linkedHashMap, String str, Function1 function1, jm4 jm4Var, Function1 function2, List list) {
        linkedHashMap.getClass();
        str.getClass();
        this.a = l82Var;
        this.b = cls;
        this.c = linkedHashMap;
        this.d = str;
        this.e = function1;
        this.f = jm4Var;
        this.g = function2;
        this.h = list;
        this.i = gl0.b1(linkedHashMap.keySet());
    }

    public static void a(View view, CodedException codedException) {
        NativeModulesProxy nativeModulesProxyO;
        lx3 lx3VarF;
        view.getClass();
        Context context = view.getContext();
        ReactContext reactContext = context instanceof ReactContext ? (ReactContext) context : null;
        if (reactContext == null || (nativeModulesProxyO = ak4.o(reactContext)) == null || (lx3VarF = nativeModulesProxyO.getKotlinInteropModuleRegistry().a.f()) == null) {
            return;
        }
        lx3VarF.b(ix3.D, String.valueOf(codedException.getMessage()), codedException);
    }
}
