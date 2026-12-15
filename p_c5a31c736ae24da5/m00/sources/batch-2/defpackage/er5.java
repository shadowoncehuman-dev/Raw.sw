package defpackage;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.razorpay.rn.RazorpayModuleImpl;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class er5 {
    public static final HashMap d = new HashMap();
    public final DeviceEventManagerModule.RCTDeviceEventEmitter a;
    public String b = "base64";
    public OutputStream c = null;

    public er5(ReactApplicationContext reactApplicationContext) {
        this.a = (DeviceEventManagerModule.RCTDeviceEventEmitter) reactApplicationContext.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class);
    }

    public static File d(String str) throws IOException {
        File canonicalFile = new File(str).getCanonicalFile();
        File parentFile = canonicalFile.getParentFile();
        if (parentFile == null) {
            c82.l(dr0.i("Invalid output path: ", str));
            return null;
        }
        if (!parentFile.exists() && !parentFile.mkdirs() && !parentFile.exists()) {
            c82.l(dr0.j("Failed to create parent directory of '", str, "'"));
            return null;
        }
        if (canonicalFile.exists() && canonicalFile.isDirectory()) {
            c82.l(dr0.j("Expecting a file but '", str, "' is a directory"));
            return null;
        }
        if (canonicalFile.exists() || canonicalFile.createNewFile() || canonicalFile.exists()) {
            return canonicalFile;
        }
        c82.l(dr0.j("File '", str, "' does not exist and could not be created"));
        return null;
    }

    public final void a(String str, WritableArray writableArray) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("event", "data");
        writableMapCreateMap.putArray("detail", writableArray);
        writableMapCreateMap.putString("streamId", str);
        this.a.emit("ReactNativeBlobUtilFilesystem", writableMapCreateMap);
    }

    public final void b(String str, String str2, String str3) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("event", str2);
        writableMapCreateMap.putString("detail", str3);
        writableMapCreateMap.putString("streamId", str);
        this.a.emit("ReactNativeBlobUtilFilesystem", writableMapCreateMap);
    }

    public final void c(String str, String str2, String str3) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("event", "error");
        writableMapCreateMap.putString(RazorpayModuleImpl.MAP_KEY_ERROR_CODE, str2);
        writableMapCreateMap.putString("detail", str3);
        writableMapCreateMap.putString("streamId", str);
        this.a.emit("ReactNativeBlobUtilFilesystem", writableMapCreateMap);
    }
}
