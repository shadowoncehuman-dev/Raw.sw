package io.sentry.android.replay;

import defpackage.fq3;
import defpackage.hj2;
import io.sentry.r5;
import io.sentry.y3;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class b implements y3 {
    public static final Lazy c = ej2.A(fq3.z, a.y);
    public static final HashSet d;
    public String a;
    public final Map b = Collections.synchronizedMap(new hj2());

    static {
        HashSet hashSet = new HashSet();
        hashSet.add("status_code");
        hashSet.add("method");
        hashSet.add("response_content_length");
        hashSet.add("request_content_length");
        hashSet.add("http.response_content_length");
        hashSet.add("http.request_content_length");
        d = hashSet;
    }

    /* JADX WARN: Code duplicated, block: B:87:0x0260 */
    @Override // io.sentry.y3
    public io.sentry.rrweb.b a(io.sentry.g gVar) {
        String str;
        r5 r5Var;
        Object obj;
        String strH0;
        double dLongValue;
        double dLongValue2;
        String string;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (t73.d(gVar.D, "http")) {
            Object obj2 = gVar.b().get("url");
            String str2 = obj2 instanceof String ? (String) obj2 : null;
            if (str2 == null || str2.length() == 0) {
                return null;
            }
            Map mapB = gVar.b();
            mapB.getClass();
            if (!mapB.containsKey("http.start_timestamp")) {
                return null;
            }
            Map mapB2 = gVar.b();
            mapB2.getClass();
            if (!mapB2.containsKey("http.end_timestamp")) {
                return null;
            }
            Object obj3 = gVar.b().get("http.start_timestamp");
            Object obj4 = gVar.b().get("http.end_timestamp");
            io.sentry.rrweb.l lVar = new io.sentry.rrweb.l();
            ((io.sentry.rrweb.b) lVar).y = gVar.c().getTime();
            lVar.A = "resource.http";
            Object obj5 = gVar.b().get("url");
            obj5.getClass();
            lVar.B = (String) obj5;
            if (obj3 instanceof Double) {
                dLongValue = ((Number) obj3).doubleValue();
            } else {
                obj3.getClass();
                dLongValue = ((Long) obj3).longValue();
            }
            lVar.C = dLongValue / 1000.0d;
            if (obj4 instanceof Double) {
                dLongValue2 = ((Number) obj4).doubleValue();
            } else {
                obj4.getClass();
                dLongValue2 = ((Long) obj4).longValue();
            }
            lVar.D = dLongValue2 / 1000.0d;
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            if (this.b.remove(gVar) != null) {
                q80.b();
                return null;
            }
            Map mapB3 = gVar.b();
            mapB3.getClass();
            for (Map.Entry entry : mapB3.entrySet()) {
                String str3 = (String) entry.getKey();
                Object value = entry.getValue();
                if (d.contains(str3)) {
                    str3.getClass();
                    String strF0 = u17.f0(str3, "content_length", "body_size");
                    String strG0 = m17.G0(strF0, ".", strF0);
                    wz5 wz5Var = (wz5) c.getValue();
                    wz5Var.getClass();
                    Matcher matcher = wz5Var.x.matcher(strG0);
                    matcher.getClass();
                    n21 n21Var = !matcher.find(0) ? null : new n21(matcher, strG0);
                    if (n21Var == null) {
                        string = strG0.toString();
                    } else {
                        int length = strG0.length();
                        StringBuilder sb = new StringBuilder(length);
                        int i = 0;
                        do {
                            Matcher matcher2 = (Matcher) n21Var.x;
                            sb.append((CharSequence) strG0, i, ((j63) j93.Y(matcher2.start(), matcher2.end())).x);
                            String strGroup = matcher2.group();
                            strGroup.getClass();
                            String upperCase = String.valueOf(m17.t0(strGroup)).toUpperCase(Locale.ROOT);
                            upperCase.getClass();
                            sb.append((CharSequence) upperCase);
                            i = ((j63) j93.Y(matcher2.start(), matcher2.end())).y + 1;
                            CharSequence charSequence = (CharSequence) n21Var.y;
                            int iEnd = matcher2.end() + (matcher2.end() != matcher2.start() ? 0 : 1);
                            if (iEnd <= charSequence.length()) {
                                Matcher matcher3 = matcher2.pattern().matcher(charSequence);
                                matcher3.getClass();
                                n21Var = !matcher3.find(iEnd) ? null : new n21(matcher3, charSequence);
                            } else {
                                n21Var = null;
                            }
                            if (i >= length) {
                                break;
                            }
                        } while (n21Var != null);
                        if (i < length) {
                            sb.append((CharSequence) strG0, i, length);
                        }
                        string = sb.toString();
                    }
                    linkedHashMap2.put(string, value);
                }
            }
            lVar.E = new ConcurrentHashMap(linkedHashMap2);
            return lVar;
        }
        String str4 = "navigation";
        if (t73.d(gVar.B, "navigation") && t73.d(gVar.D, "app.lifecycle")) {
            str4 = "app." + gVar.b().get("state");
        } else if (t73.d(gVar.B, "navigation") && t73.d(gVar.D, "device.orientation")) {
            str4 = gVar.D;
            str4.getClass();
            Object obj6 = gVar.b().get("position");
            if (!t73.d(obj6, "landscape") && !t73.d(obj6, "portrait")) {
                return null;
            }
            linkedHashMap.put("position", obj6);
        } else {
            if (!t73.d(gVar.B, "navigation")) {
                if (t73.d(gVar.D, "ui.click")) {
                    Object obj7 = gVar.b().get("view.id");
                    if (obj7 == null && (obj7 = gVar.b().get("view.tag")) == null) {
                        obj7 = gVar.b().get("view.class");
                    }
                    str = obj7 instanceof String ? (String) obj7 : null;
                    if (str == null) {
                        return null;
                    }
                    Map mapB4 = gVar.b();
                    mapB4.getClass();
                    linkedHashMap.putAll(mapB4);
                    str4 = "ui.tap";
                    r5Var = null;
                } else if (t73.d(gVar.B, "system") && t73.d(gVar.D, "network.event")) {
                    if (t73.d(gVar.b().get("action"), "NETWORK_LOST")) {
                        obj = "offline";
                    } else {
                        Map mapB5 = gVar.b();
                        mapB5.getClass();
                        if (!mapB5.containsKey("network_type")) {
                            return null;
                        }
                        Object obj8 = gVar.b().get("network_type");
                        String str5 = obj8 instanceof String ? (String) obj8 : null;
                        if (str5 == null || str5.length() == 0) {
                            return null;
                        }
                        obj = gVar.b().get("network_type");
                    }
                    linkedHashMap.put("state", obj);
                    if (t73.d(this.a, linkedHashMap.get("state"))) {
                        return null;
                    }
                    Object obj9 = linkedHashMap.get("state");
                    this.a = obj9 instanceof String ? (String) obj9 : null;
                    str4 = "device.connectivity";
                } else if (t73.d(gVar.b().get("action"), "BATTERY_CHANGED")) {
                    Map mapB6 = gVar.b();
                    mapB6.getClass();
                    LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                    for (Map.Entry entry2 : mapB6.entrySet()) {
                        String str6 = (String) entry2.getKey();
                        if (t73.d(str6, "level") || t73.d(str6, "charging")) {
                            linkedHashMap3.put(entry2.getKey(), entry2.getValue());
                        }
                    }
                    linkedHashMap.putAll(linkedHashMap3);
                    str4 = "device.battery";
                } else {
                    str4 = gVar.D;
                    str = gVar.A;
                    r5Var = gVar.F;
                    Map mapB7 = gVar.b();
                    mapB7.getClass();
                    linkedHashMap.putAll(mapB7);
                }
                if (str4 == null && str4.length() != 0) {
                    io.sentry.rrweb.a aVar = new io.sentry.rrweb.a();
                    ((io.sentry.rrweb.b) aVar).y = gVar.c().getTime();
                    aVar.A = gVar.c().getTime() / 1000.0d;
                    aVar.B = "default";
                    aVar.C = str4;
                    aVar.D = str;
                    aVar.E = r5Var;
                    aVar.F = new ConcurrentHashMap(linkedHashMap);
                    return aVar;
                }
            }
            if (t73.d(gVar.b().get("state"), "resumed")) {
                Object obj10 = gVar.b().get("screen");
                String str7 = obj10 instanceof String ? (String) obj10 : null;
                if (str7 != null) {
                    strH0 = m17.H0(str7, '.');
                } else {
                    strH0 = null;
                }
            } else {
                Map mapB8 = gVar.b();
                mapB8.getClass();
                if (mapB8.containsKey("to")) {
                    Object obj11 = gVar.b().get("to");
                    if (obj11 instanceof String) {
                        strH0 = (String) obj11;
                    } else {
                        strH0 = null;
                    }
                } else {
                    strH0 = null;
                }
            }
            if (strH0 == null) {
                return null;
            }
            linkedHashMap.put("to", strH0);
        }
        str = null;
        r5Var = null;
        return str4 == null ? null : null;
    }
}
