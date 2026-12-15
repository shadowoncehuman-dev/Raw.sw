package expo.modules.adapters.react;

import com.facebook.react.bridge.BaseJavaModule;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class ModuleRegistryReadyNotifier extends BaseJavaModule {
    private uf4 mModuleRegistry;

    public ModuleRegistryReadyNotifier(uf4 uf4Var) {
        this.mModuleRegistry = uf4Var;
    }

    public String getName() {
        return "ModuleRegistryReadyNotifier";
    }

    public void initialize() {
        uf4 uf4Var = this.mModuleRegistry;
        synchronized (uf4Var) {
            if (!uf4Var.c) {
                uf4Var.a();
                uf4Var.c = true;
            }
        }
    }
}
