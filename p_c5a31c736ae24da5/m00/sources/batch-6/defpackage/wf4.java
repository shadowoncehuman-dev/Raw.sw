package defpackage;

import android.os.Trace;
import com.facebook.react.bridge.ReactApplicationContext;
import expo.modules.adapters.react.FabricComponentsRegistry;
import expo.modules.adapters.react.ModuleRegistryReadyNotifier;
import expo.modules.adapters.react.NativeModulesProxy;
import expo.modules.adapters.react.ReactAdapterPackage;
import expo.modules.kotlin.ExpoBridgeModule;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class wf4 implements cs5 {
    public be1 a;
    public ReactAdapterPackage b;
    public NativeModulesProxy c;
    public ArrayList d;
    public FabricComponentsRegistry e;

    public final synchronized NativeModulesProxy a(ReactApplicationContext reactApplicationContext, uf4 uf4Var) {
        try {
            NativeModulesProxy nativeModulesProxy = this.c;
            if (nativeModulesProxy != null && nativeModulesProxy.getReactContext() != reactApplicationContext) {
                this.c = null;
            }
            if (this.c == null) {
                NativeModulesProxy nativeModulesProxy2 = new NativeModulesProxy(reactApplicationContext, uf4Var != null ? uf4Var : this.a.k(reactApplicationContext));
                this.c = nativeModulesProxy2;
                kn3 kotlinInteropModuleRegistry = nativeModulesProxy2.getKotlinInteropModuleRegistry();
                NativeModulesProxy nativeModulesProxy3 = this.c;
                kotlinInteropModuleRegistry.getClass();
                nativeModulesProxy3.getClass();
                kotlinInteropModuleRegistry.a.k = new WeakReference(nativeModulesProxy3);
            }
            if (uf4Var != null && uf4Var != this.c.getModuleRegistry()) {
                lx3 lx3Var = su0.a;
                lx3Var.getClass();
                lx3Var.b(ix3.D, "❌ NativeModuleProxy was configured with a different instance of the modules registry.", null);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.c;
    }

    public final List createNativeModules(ReactApplicationContext reactApplicationContext) {
        NativeModulesProxy nativeModulesProxyA = a(reactApplicationContext, null);
        uf4 moduleRegistry = nativeModulesProxyA.getModuleRegistry();
        for (c73 c73Var : this.b.createInternalModules(reactApplicationContext)) {
            moduleRegistry.getClass();
            Iterator it = c73Var.c().iterator();
            while (it.hasNext()) {
                moduleRegistry.a.put((Class) it.next(), c73Var);
            }
        }
        ArrayList arrayList = new ArrayList(2);
        NativeModulesProxy nativeModulesProxyA2 = a(reactApplicationContext, moduleRegistry);
        arrayList.add(nativeModulesProxyA2);
        arrayList.add(new ModuleRegistryReadyNotifier(moduleRegistry));
        Iterator it2 = ((is5) moduleRegistry.a.get(is5.class)).a.iterator();
        while (it2.hasNext()) {
            arrayList.addAll(((cs5) it2.next()).createNativeModules(reactApplicationContext));
        }
        arrayList.add(new ExpoBridgeModule(reactApplicationContext, new WeakReference(nativeModulesProxyA2)));
        if (this.d == null) {
            return arrayList;
        }
        kn3 kotlinInteropModuleRegistry = nativeModulesProxyA.getKotlinInteropModuleRegistry();
        ArrayList<kx7> arrayList2 = this.d;
        kotlinInteropModuleRegistry.getClass();
        arrayList2.getClass();
        Trace.beginSection(xq7.V("[ExpoModulesCore] KotlinInteropModuleRegistry.updateModuleHoldersInViewDelegates"));
        try {
            for (kx7 kx7Var : arrayList2) {
                qf4 qf4VarB = kotlinInteropModuleRegistry.a.i.b(kx7Var.a.c());
                if (qf4VarB == null) {
                    throw new IllegalArgumentException(("Cannot update the module holder for " + kx7Var.a.c() + ".").toString());
                }
                kx7Var.a = qf4VarB;
            }
            Trace.endSection();
            return arrayList;
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    public final List createViewManagers(ReactApplicationContext reactApplicationContext) {
        be1 be1Var = this.a;
        HashSet hashSet = (HashSet) be1Var.z;
        if (hashSet == null) {
            be1Var.z = new HashSet();
            for (nz4 nz4Var : (List) be1Var.y) {
                if (nz4Var instanceof cs5) {
                    ((HashSet) be1Var.z).addAll(((cs5) nz4Var).createViewManagers(reactApplicationContext));
                }
            }
            hashSet = (HashSet) be1Var.z;
        }
        ArrayList arrayList = new ArrayList(hashSet);
        NativeModulesProxy nativeModulesProxyA = a(reactApplicationContext, null);
        Objects.requireNonNull(nativeModulesProxyA);
        kn3 kotlinInteropModuleRegistry = nativeModulesProxyA.getKotlinInteropModuleRegistry();
        kotlinInteropModuleRegistry.getClass();
        Trace.beginSection(xq7.V("[ExpoModulesCore] KotlinInteropModuleRegistry.exportViewManagerDelegates"));
        try {
            tf4<qf4> tf4Var = kotlinInteropModuleRegistry.a.i;
            ArrayList arrayList2 = new ArrayList();
            for (qf4 qf4Var : tf4Var) {
                Map map = qf4Var.c.c;
                ArrayList arrayList3 = new ArrayList(map.size());
                for (Map.Entry entry : map.entrySet()) {
                    arrayList3.add(new kx7(qf4Var, (xw7) entry.getValue(), t73.d((String) entry.getKey(), "DEFAULT_MODULE_VIEW") ? qf4Var.c() : null));
                }
                ml0.n0(arrayList2, arrayList3);
            }
            Trace.endSection();
            this.d = arrayList2;
            arrayList.addAll((List) arrayList2.stream().map(new vf4()).collect(Collectors.toList()));
            this.e = new FabricComponentsRegistry(arrayList2);
            return arrayList;
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }
}
