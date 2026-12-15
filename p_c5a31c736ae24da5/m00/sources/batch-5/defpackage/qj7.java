package defpackage;

import android.os.Trace;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactMarker;
import com.facebook.react.bridge.ReactMarkerConstants;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.uimanager.ViewManager;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class qj7 {
    public static LinkedHashMap a(List list, Map map, Map map2) {
        list.getClass();
        ReactMarker.logMarker(ReactMarkerConstants.CREATE_UI_MANAGER_MODULE_CONSTANTS_START);
        new ArrayList().add("Lazy: " + Boolean.FALSE.toString());
        Trace.beginSection(xq7.V("CreateUIManagerConstants"));
        try {
            if (!yh7.B(map)) {
                map = null;
            }
            if (!yh7.B(map2)) {
                map2 = null;
            }
            return j93.x(list, map, map2);
        } finally {
            Trace.endSection();
            ReactMarker.logMarker(ReactMarkerConstants.CREATE_UI_MANAGER_MODULE_CONSTANTS_END);
        }
    }

    public static WritableNativeMap b(ViewManager viewManager, Map map) {
        viewManager.getClass();
        map.getClass();
        ArrayList arrayList = new ArrayList();
        String name = viewManager.getName();
        name.getClass();
        arrayList.add("ViewManager: " + name.toString());
        arrayList.add("Lazy: " + Boolean.TRUE.toString());
        Trace.beginSection(xq7.V("UIManagerModule.getConstantsForViewManager".concat("")));
        try {
            if (!yh7.B(map)) {
                map = null;
            }
            return Arguments.makeNativeMap(j93.y(viewManager, null, map));
        } finally {
            Trace.endSection();
        }
    }
}
