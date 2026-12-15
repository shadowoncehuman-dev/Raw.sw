package io.sentry.react;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class m extends io.sentry.android.replay.b {
    public static String b(Object obj) {
        if (!(obj instanceof List)) {
            return null;
        }
        List list = (List) obj;
        if (list.isEmpty()) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (int iMin = Math.min(3, list.size() - 1); iMin >= 0; iMin--) {
            Object obj2 = list.get(iMin);
            if (!(obj2 instanceof Map)) {
                return null;
            }
            Map map = (Map) obj2;
            Object obj3 = map.get("name");
            Object obj4 = map.get("label");
            boolean z = obj4 instanceof String;
            if (!(obj3 instanceof String) && !z) {
                return null;
            }
            if (z) {
                sb.append(obj4);
            } else {
                sb.append(obj3);
            }
            Object obj5 = map.get("element");
            Object obj6 = map.get("file");
            boolean z2 = obj5 instanceof String;
            boolean z3 = obj6 instanceof String;
            if (z2 && z3) {
                sb.append('(');
                sb.append(obj5);
                sb.append(", ");
                sb.append(obj6);
                sb.append(')');
            } else if (z2) {
                sb.append('(');
                sb.append(obj5);
                sb.append(')');
            } else if (z3) {
                sb.append('(');
                sb.append(obj6);
                sb.append(')');
            }
            if (iMin > 0) {
                sb.append(" > ");
            }
        }
        return sb.toString();
    }

    public static void c(io.sentry.rrweb.a aVar, io.sentry.g gVar) {
        aVar.E = gVar.F;
        Map mapB = gVar.b();
        aVar.F = mapB == null ? null : new ConcurrentHashMap(mapB);
        aVar.y = gVar.c().getTime();
        aVar.A = gVar.c().getTime() / 1000.0d;
        aVar.B = "default";
    }

    public final io.sentry.rrweb.b a(io.sentry.g gVar) {
        HashMap map;
        HashMap map2;
        int iIntValue;
        String str = gVar.D;
        if (str != null && !"sentry.event".equals(str) && !"sentry.transaction".equals(gVar.D) && !"http".equals(gVar.D)) {
            if ("touch".equals(gVar.D)) {
                io.sentry.rrweb.a aVar = new io.sentry.rrweb.a();
                aVar.C = "ui.tap";
                aVar.D = b(gVar.C.get("path"));
                c(aVar, gVar);
                return aVar;
            }
            if ("ui.multiClick".equals(gVar.D)) {
                if (gVar.C.get("path") instanceof List) {
                    io.sentry.rrweb.a aVar2 = new io.sentry.rrweb.a();
                    aVar2.C = "ui.multiClick";
                    aVar2.D = b(gVar.C.get("path"));
                    c(aVar2, gVar);
                    return aVar2;
                }
            } else {
                if ("navigation".equals(gVar.D)) {
                    io.sentry.rrweb.a aVar3 = new io.sentry.rrweb.a();
                    aVar3.C = gVar.D;
                    c(aVar3, gVar);
                    return aVar3;
                }
                if ("xhr".equals(gVar.D)) {
                    Double dValueOf = gVar.C.get("start_timestamp") instanceof Number ? Double.valueOf(((Number) gVar.C.get("start_timestamp")).doubleValue()) : null;
                    Double dValueOf2 = gVar.C.get("end_timestamp") instanceof Number ? Double.valueOf(((Number) gVar.C.get("end_timestamp")).doubleValue()) : null;
                    String str2 = gVar.C.get("url") instanceof String ? (String) gVar.C.get("url") : null;
                    if (dValueOf != null && dValueOf2 != null && str2 != null) {
                        HashMap map3 = new HashMap();
                        if (gVar.C.get("method") instanceof String) {
                            map3.put("method", gVar.C.get("method"));
                        }
                        if ((gVar.C.get("status_code") instanceof Number) && (iIntValue = ((Number) gVar.C.get("status_code")).intValue()) > 0) {
                            map3.put("statusCode", Integer.valueOf(iIntValue));
                        }
                        if (gVar.C.get("request_body_size") instanceof Number) {
                            map3.put("requestBodySize", Double.valueOf(((Number) gVar.C.get("request_body_size")).doubleValue()));
                        }
                        if (gVar.C.get("response_body_size") instanceof Number) {
                            map3.put("responseBodySize", Double.valueOf(((Number) gVar.C.get("response_body_size")).doubleValue()));
                        }
                        Object obj = gVar.C.get("request");
                        if (obj instanceof Map) {
                            HashMap map4 = new HashMap((Map) obj);
                            map4.remove("_meta");
                            map = map4;
                        } else {
                            map = new HashMap();
                        }
                        if (!map.isEmpty()) {
                            map3.put("request", map);
                        }
                        Object obj2 = gVar.C.get("response");
                        if (obj2 instanceof Map) {
                            HashMap map5 = new HashMap((Map) obj2);
                            map5.remove("_meta");
                            map2 = map5;
                        } else {
                            map2 = new HashMap();
                        }
                        if (!map2.isEmpty()) {
                            map3.put("response", map2);
                        }
                        io.sentry.rrweb.l lVar = new io.sentry.rrweb.l();
                        lVar.A = "resource.http";
                        lVar.C = dValueOf.doubleValue() / 1000.0d;
                        lVar.D = dValueOf2.doubleValue() / 1000.0d;
                        lVar.B = str2;
                        lVar.E = new ConcurrentHashMap(map3);
                        return lVar;
                    }
                } else {
                    io.sentry.rrweb.b bVarA = super.a(gVar);
                    if (!(bVarA instanceof io.sentry.rrweb.a) || !"navigation".equals(((io.sentry.rrweb.a) bVarA).C)) {
                        return bVarA;
                    }
                }
            }
        }
        return null;
    }
}
