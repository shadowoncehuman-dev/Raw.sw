package defpackage;

import android.os.Trace;
import com.facebook.react.bridge.JavaScriptContextHolder;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.RuntimeExecutor;
import expo.modules.kotlin.jni.JSIContext;
import expo.modules.kotlin.jni.MainRuntimeInstaller;
import io.github.expo.modules.v2.Module;
import io.github.expo.modules.v2.modules.ModuleRegistry;
import io.github.expo.modules.v2.react.ExpoModulesV2React;
import io.github.expo.modules.v2.react.ReactRuntime;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class kn3 {
    public final mh a;

    public kn3(yf4 yf4Var, uf4 uf4Var, WeakReference weakReference) {
        uf4Var.getClass();
        this.a = new mh(yf4Var, uf4Var, weakReference);
    }

    public final void a() {
        JavaScriptContextHolder javaScriptContextHolder;
        mh mhVar = this.a;
        r04 r04Var = mhVar.b;
        synchronized (r04Var) {
            if (r04Var.c != null) {
                su0.a.b(ix3.Warn, "⚠️ JSI interop was already installed", null);
            } else {
                Trace.beginSection(xq7.V("[ExpoModulesCore] ".concat(r04Var + ".install")));
                try {
                    ReactApplicationContext reactApplicationContext = (ReactApplicationContext) r04Var.a.get();
                    if (reactApplicationContext != null && (javaScriptContextHolder = reactApplicationContext.getJavaScriptContextHolder()) != null) {
                        long j = javaScriptContextHolder.get();
                        Long lValueOf = Long.valueOf(j);
                        if (j == 0) {
                            lValueOf = null;
                        }
                        if (lValueOf == null) {
                            su0.a.a("❌ Cannot install JSI interop - JS runtime pointer is null");
                        } else {
                            long jLongValue = lValueOf.longValue();
                            MainRuntimeInstaller mainRuntimeInstaller = new MainRuntimeInstaller(r04Var);
                            RuntimeExecutor runtimeExecutor = reactApplicationContext.getCatalystInstance().getRuntimeExecutor();
                            runtimeExecutor.getClass();
                            JSIContext jSIContextA = mainRuntimeInstaller.a(jLongValue, runtimeExecutor);
                            jSIContextA.getClass();
                            r04Var.c = jSIContextA;
                            su0.a.b(ix3.Info, "✅ JSI interop was installed", null);
                        }
                    }
                } catch (Throwable th) {
                    try {
                        lx3 lx3Var = su0.a;
                        lx3Var.getClass();
                        lx3Var.b(ix3.Error, "❌ Cannot install JSI interop: " + th, th);
                    } catch (Throwable th2) {
                        Trace.endSection();
                        throw th2;
                    }
                }
                Trace.endSection();
            }
        }
        ReactApplicationContext reactApplicationContextF = mhVar.b.f();
        if (reactApplicationContextF != null) {
            synchronized (yz1.a) {
                if (yz1.b != null) {
                    su0.a.b(ix3.Warn, "⚠️ Expo Modules v2 was already installed", null);
                    return;
                }
                try {
                    List listA = yz1.a();
                    if (listA.isEmpty()) {
                        return;
                    }
                    try {
                        ExpoModulesV2React.INSTANCE.ensureLoaded();
                        ReactRuntime reactRuntimeAttach$default = ReactRuntime.Companion.attach$default(ReactRuntime.Companion, reactApplicationContextF, null, null, 6, null);
                        try {
                            ModuleRegistry moduleRegistry = reactRuntimeAttach$default.getModuleRegistry();
                            Iterator it = listA.iterator();
                            while (it.hasNext()) {
                                moduleRegistry.register((Module) it.next());
                            }
                            yz1.b = reactRuntimeAttach$default;
                            su0.a.b(ix3.Info, "✅ Expo Modules v2 installed " + listA.size() + " module(s) on globalThis.expo.modules", null);
                        } catch (Throwable th3) {
                            reactRuntimeAttach$default.close();
                            throw th3;
                        }
                    } catch (Throwable th4) {
                        lx3 lx3Var2 = su0.a;
                        lx3Var2.getClass();
                        lx3Var2.b(ix3.Error, "❌ Cannot install Expo Modules v2: " + th4, th4);
                    }
                } catch (Throwable th5) {
                    lx3 lx3Var3 = su0.a;
                    lx3Var3.getClass();
                    lx3Var3.b(ix3.Error, "❌ Cannot collect Expo Modules v2 modules: " + th5, th5);
                }
            }
        }
    }
}
