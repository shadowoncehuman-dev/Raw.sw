package defpackage;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.JavaScriptModuleRegistry;
import com.facebook.react.bridge.WritableNativeArray;
import com.facebook.react.runtime.ReactHostImpl;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class j50 implements InvocationHandler {
    public final ReactHostImpl a;
    public final Class b;

    public j50(ReactHostImpl reactHostImpl, Class cls) {
        reactHostImpl.getClass();
        this.a = reactHostImpl;
        this.b = cls;
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        obj.getClass();
        method.getClass();
        WritableNativeArray writableNativeArrayFromJavaArgs = objArr != null ? Arguments.fromJavaArgs(objArr) : null;
        String jSModuleName = JavaScriptModuleRegistry.Companion.getJSModuleName(this.b);
        String name = method.getName();
        name.getClass();
        this.a.a(jSModuleName, name, writableNativeArrayFromJavaArgs);
        return null;
    }
}
