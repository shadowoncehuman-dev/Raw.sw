package expo.modules.adapters.react;

import android.os.Trace;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableArray;
import defpackage.dr0;
import expo.modules.kotlin.exception.CodedException;
import expo.modules.kotlin.exception.UnexpectedException;
import expo.modules.kotlin.jni.JNIDeallocator;
import expo.modules.kotlin.jni.JSHeapAccessExecutor;
import io.github.expo.modules.v2.react.ReactRuntime;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class NativeModulesProxy extends ReactContextBaseJavaModule {
    private static final String EXPORTED_METHODS_KEY = "exportedMethods";
    private static final String MODULES_CONSTANTS_KEY = "modulesConstants";
    private static final String NAME = "NativeUnimoduleProxy";
    private static final String UNDEFINED_METHOD_ERROR = "E_UNDEFINED_METHOD";
    private static final String VIEW_MANAGERS_METADATA_KEY = "viewManagersMetadata";
    private Map<String, Object> cachedConstants;
    private kn3 mKotlinInteropModuleRegistry;
    private uf4 mModuleRegistry;

    public NativeModulesProxy(ReactApplicationContext reactApplicationContext, uf4 uf4Var) {
        super(reactApplicationContext);
        this.mModuleRegistry = uf4Var;
        yf4 yf4Var = (yf4) uz1.a.getValue();
        Objects.requireNonNull(yf4Var);
        this.mKotlinInteropModuleRegistry = new kn3(yf4Var, uf4Var, new WeakReference(reactApplicationContext));
    }

    @ReactMethod
    public void callMethod(String str, String str2, ReadableArray readableArray, Promise promise) {
        kn3 kn3Var = this.mKotlinInteropModuleRegistry;
        kn3Var.getClass();
        str.getClass();
        tf4 tf4Var = kn3Var.a.i;
        tf4Var.getClass();
        if (!tf4Var.y.containsKey(str)) {
            promise.reject(UNDEFINED_METHOD_ERROR, dr0.k("Method ", str2, " of Java module ", str, " is undefined."));
            return;
        }
        kn3 kn3Var2 = this.mKotlinInteropModuleRegistry;
        ij3 ij3Var = new ij3(promise);
        kn3Var2.getClass();
        str2.getClass();
        readableArray.getClass();
        try {
            qf4 qf4VarB = kn3Var2.a.i.b(str);
            if (qf4VarB != null) {
                Object[] array = readableArray.toArrayList().toArray();
                array.getClass();
                qf4VarB.b(str2, array, ij3Var);
            } else {
                throw new IllegalArgumentException(("Trying to call '" + str2 + "' on the non-existing module '" + str + "'").toString());
            }
        } catch (CodedException e) {
            ij3Var.g(e);
        } catch (Throwable th) {
            ij3Var.g(new UnexpectedException(th));
        }
    }

    public Map<String, Object> getConstants() {
        Map<String, Object> map = this.cachedConstants;
        if (map != null) {
            return map;
        }
        uf4 uf4Var = this.mModuleRegistry;
        synchronized (uf4Var) {
            if (!uf4Var.c) {
                uf4Var.a();
                uf4Var.c = true;
            }
        }
        kn3 kotlinInteropModuleRegistry = getKotlinInteropModuleRegistry();
        kotlinInteropModuleRegistry.a();
        mh mhVar = kotlinInteropModuleRegistry.a;
        mhVar.getClass();
        Trace.beginSection(xq7.V("[ExpoModulesCore] AppContext.onCreate"));
        try {
            mhVar.i.f();
            Trace.endSection();
            HashMap map2 = new HashMap(3);
            map2.put(MODULES_CONSTANTS_KEY, new HashMap());
            map2.put(EXPORTED_METHODS_KEY, new HashMap());
            kn3 kn3Var = this.mKotlinInteropModuleRegistry;
            kn3Var.getClass();
            Trace.beginSection(xq7.V("[ExpoModulesCore] KotlinInteropModuleRegistry.viewManagersMetadata"));
            try {
                tf4<qf4> tf4Var = kn3Var.a.i;
                ArrayList arrayList = new ArrayList();
                for (qf4 qf4Var : tf4Var) {
                    Map map3 = qf4Var.c.c;
                    ArrayList arrayList2 = new ArrayList(map3.size());
                    for (Map.Entry entry : map3.entrySet()) {
                        String str = (String) entry.getKey();
                        xw7 xw7Var = (xw7) entry.getValue();
                        arrayList2.add(new Pair(t73.d(str, "DEFAULT_MODULE_VIEW") ? qf4Var.c() : qf4Var.c() + "_" + str, y14.R(new Pair("propsNames", xw7Var.i))));
                    }
                    ml0.n0(arrayList, arrayList2);
                }
                Map mapA0 = x14.a0(arrayList);
                Trace.endSection();
                map2.put(VIEW_MANAGERS_METADATA_KEY, mapA0);
                su0.a.b(ix3.B, "✅ Constants were exported", null);
                this.cachedConstants = map2;
                return map2;
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    public kn3 getKotlinInteropModuleRegistry() {
        return this.mKotlinInteropModuleRegistry;
    }

    public uf4 getModuleRegistry() {
        return this.mModuleRegistry;
    }

    public String getName() {
        return NAME;
    }

    public ReactApplicationContext getReactContext() {
        return getReactApplicationContext();
    }

    public void invalidate() {
        JSHeapAccessExecutor jSHeapAccessExecutor;
        super.invalidate();
        uf4 uf4Var = this.mModuleRegistry;
        uf4Var.getClass();
        ArrayList arrayList = new ArrayList(uf4Var.a.values());
        Iterator it = uf4Var.b.iterator();
        while (it.hasNext()) {
            c73 c73Var = (c73) ((WeakReference) it.next()).get();
            if (c73Var != null) {
                arrayList.add(c73Var);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ((c73) it2.next()).a();
        }
        mh mhVar = this.mKotlinInteropModuleRegistry.a;
        mhVar.getClass();
        Trace.beginSection(xq7.V("[ExpoModulesCore] AppContext.onDestroy"));
        try {
            ReactApplicationContext reactApplicationContextF = mhVar.b.f();
            if (reactApplicationContextF != null) {
                reactApplicationContextF.removeLifecycleEventListener(mhVar.d);
                reactApplicationContextF.removeActivityEventListener(mhVar.d);
            }
            tf4 tf4Var = mhVar.i;
            tf4Var.d(fv1.y);
            tf4Var.y.clear();
            lx3 lx3Var = su0.a;
            ix3 ix3Var = ix3.B;
            lx3Var.b(ix3Var, "✅ ModuleRegistry was destroyed", null);
            zj4.j(mhVar.g, new mt0());
            zj4.j(mhVar.h, new mt0());
            zj4.j(mhVar.f, new mt0());
            synchronized (yz1.a) {
                try {
                    ReactRuntime reactRuntime = yz1.b;
                    if (reactRuntime != null) {
                        reactRuntime.close();
                    }
                    yz1.b = null;
                } catch (Throwable th) {
                    throw th;
                }
            }
            r04 r04Var = mhVar.b;
            JNIDeallocator jNIDeallocator = r04Var.e;
            try {
                if ((r04Var.c != null) && (jSHeapAccessExecutor = r04Var.d().getJSHeapAccessExecutor()) != null) {
                    jSHeapAccessExecutor.invalidate();
                }
                jNIDeallocator.e();
                if (mhVar.c.b()) {
                    ((i68) mhVar.c.getValue()).e.e();
                }
                lx3Var.b(ix3Var, "✅ AppContext was destroyed", null);
                Trace.endSection();
                lx3Var.b(ix3Var, "✅ KotlinInteropModuleRegistry was destroyed", null);
            } catch (Throwable th2) {
                jNIDeallocator.e();
                throw th2;
            }
        } catch (Throwable th3) {
            Trace.endSection();
            throw th3;
        }
    }

    public NativeModulesProxy(ReactApplicationContext reactApplicationContext, uf4 uf4Var, yf4 yf4Var) {
        super(reactApplicationContext);
        this.mModuleRegistry = uf4Var;
        Objects.requireNonNull(yf4Var);
        this.mKotlinInteropModuleRegistry = new kn3(yf4Var, uf4Var, new WeakReference(reactApplicationContext));
    }
}
