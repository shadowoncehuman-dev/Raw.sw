package defpackage;

import android.util.Log;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class mo4 extends oy {
    static {
        if (t78.z) {
            return;
        }
        try {
            Log.i("NitroMmkvOnLoad", "Loading NitroMmkv C++ library...");
            System.loadLibrary("NitroMmkv");
            Log.i("NitroMmkvOnLoad", "Successfully loaded NitroMmkv C++ library!");
            t78.z = true;
        } catch (Error e) {
            Log.e("NitroMmkvOnLoad", "Failed to load NitroMmkv C++ library! Is it properly installed and linked? Is the name correct? (see `CMakeLists.txt`, at `add_library(...)`)", e);
            throw e;
        }
    }

    public final NativeModule getModule(String str, ReactApplicationContext reactApplicationContext) {
        return null;
    }

    public final jq5 getReactModuleInfoProvider() {
        return new v41(3);
    }
}
