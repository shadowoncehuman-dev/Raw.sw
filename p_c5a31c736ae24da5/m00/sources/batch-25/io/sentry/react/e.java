package io.sentry.react;

import com.facebook.react.bridge.ReadableMap;
import io.sentry.e1;
import io.sentry.h4;
import io.sentry.r5;
import io.sentry.t4;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class e implements h4 {
    public final /* synthetic */ int x;
    public final /* synthetic */ ReadableMap y;

    public /* synthetic */ e(int i, ReadableMap readableMap) {
        this.x = i;
        this.y = readableMap;
    }

    public final void l(e1 e1Var) {
        io.sentry.g gVar;
        io.sentry.d dVar;
        int i = this.x;
        ReadableMap readableMap = this.y;
        switch (i) {
            case 0:
                b bVar = h.r;
                try {
                    HashMap mapC = c.c(readableMap);
                    Object obj = mapC.get("timestamp");
                    if (obj instanceof Number) {
                        mapC.put("timestamp", io.sentry.config.a.v(new Date((long) (((Number) obj).doubleValue() * 1000.0d)).getTime()));
                    }
                    gVar = io.sentry.f.b(new io.sentry.util.i(mapC), bVar);
                    if (gVar.F == null) {
                        gVar.F = r5.INFO;
                    }
                    if (gVar.E == null) {
                        gVar.E = "react-native";
                    }
                } catch (Exception e) {
                    bVar.m(r5.ERROR, "Failed to deserialize breadcrumb from map.", e);
                    gVar = new io.sentry.g();
                    gVar.E = "react-native";
                }
                e1Var.o(gVar);
                String string = null;
                String string2 = readableMap.hasKey("category") ? readableMap.getString("category") : null;
                if (string2 != null && "navigation".equals(string2)) {
                    ReadableMap map = readableMap.hasKey("data") ? readableMap.getMap("data") : null;
                    if (map != null) {
                        try {
                            if (map.hasKey("to")) {
                                string = map.getString("to");
                            }
                            break;
                        } catch (Throwable unused) {
                        }
                    }
                }
                if (string != null) {
                    e1Var.E(string);
                }
                break;
            default:
                HashMap hashMap = readableMap.toHashMap();
                if (hashMap == null) {
                    dVar = new io.sentry.d(new ConcurrentHashMap());
                } else {
                    io.sentry.d dVar2 = new io.sentry.d(new ConcurrentHashMap(hashMap.size()));
                    for (Map.Entry entry : hashMap.entrySet()) {
                        String str = (String) entry.getKey();
                        if (str != null) {
                            ((ConcurrentHashMap) dVar2.x).put(str, new t4(entry.getValue(), str));
                        }
                    }
                    dVar = dVar2;
                }
                e1Var.D(dVar);
                break;
        }
    }
}
