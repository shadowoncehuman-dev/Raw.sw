package defpackage;

import android.os.Trace;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.NativeMap;
import com.facebook.react.bridge.ReactMarker;
import com.facebook.react.bridge.ReactMarkerConstants;
import com.facebook.react.runtime.ReactInstance;
import com.facebook.react.uimanager.UIConstantsProviderBinding;
import com.facebook.react.uimanager.ViewManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class tp5 implements UIConstantsProviderBinding.ConstantsForViewManagerProvider, UIConstantsProviderBinding.ConstantsProvider {
    public final /* synthetic */ ReactInstance a;
    public final /* synthetic */ HashMap b;

    public /* synthetic */ tp5(ReactInstance reactInstance, HashMap map) {
        this.a = reactInstance;
        this.b = map;
    }

    public NativeMap getConstants() {
        HashMap map = this.b;
        int i = ReactInstance.h;
        r57 r57Var = this.a.d;
        ArrayList arrayList = new ArrayList(((HashMap) r57Var.x()).values());
        ReactMarker.logMarker(ReactMarkerConstants.CREATE_UI_MANAGER_MODULE_CONSTANTS_START);
        new ArrayList().add("Lazy: " + Boolean.FALSE.toString());
        Trace.beginSection(xq7.V("CreateUIManagerConstants"));
        try {
            LinkedHashMap linkedHashMapX = j93.x(arrayList, null, map);
            Trace.endSection();
            ReactMarker.logMarker(ReactMarkerConstants.CREATE_UI_MANAGER_MODULE_CONSTANTS_END);
            HashSet hashSetZ = r57Var.z();
            if (!hashSetZ.isEmpty()) {
                linkedHashMapX.put("ViewManagerNames", new ArrayList(hashSetZ));
                linkedHashMapX.put("LazyViewManagersEnabled", Boolean.TRUE);
            }
            return Arguments.makeNativeMap(linkedHashMapX);
        } catch (Throwable th) {
            Trace.endSection();
            ReactMarker.logMarker(ReactMarkerConstants.CREATE_UI_MANAGER_MODULE_CONSTANTS_END);
            throw th;
        }
    }

    public NativeMap getConstantsForViewManager(String str) {
        HashMap map = this.b;
        int i = ReactInstance.h;
        str.getClass();
        ViewManager viewManagerG = this.a.d.G(str);
        if (viewManagerG == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        String name = viewManagerG.getName();
        name.getClass();
        arrayList.add("ViewManager: " + name.toString());
        arrayList.add("Lazy: " + Boolean.TRUE.toString());
        Trace.beginSection(xq7.V("ReactInstance.getConstantsForViewManager".concat("")));
        try {
            return Arguments.makeNativeMap(j93.y(viewManagerG, null, map));
        } finally {
            Trace.endSection();
        }
    }
}
