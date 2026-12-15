package defpackage;

import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class kn4 {
    public static final Set a = zk.z0(new String[]{"GET", "HEAD", "POST", "PUT", "DELETE", "CONNECT", "OPTIONS", "TRACE", "PATCH", "QUERY"});
    public static final Set b = zk.z0(new String[]{"awsaccesskeyid", "signature", "sig", "x-amz-signature", "x-amz-credential", "x-amz-security-token", "x-goog-signature"});

    /* JADX WARN: Code duplicated, block: B:69:0x014e */
    public static final ht6 a(an4 an4Var, String str) throws JSONException {
        jv2 jv2VarB;
        String strJ0;
        String string;
        String str2;
        String str3 = an4Var.j;
        String str4 = an4Var.l;
        boolean z = an4Var.k;
        String str5 = an4Var.b;
        Integer num = an4Var.d;
        String str6 = an4Var.c;
        str.getClass();
        zm4 zm4Var = an4Var.h;
        Long lValueOf = Long.valueOf(zm4Var.a.getTime());
        Long lValueOf2 = Long.valueOf(zm4Var.k.getTime());
        long jLongValue = lValueOf.longValue();
        long jLongValue2 = lValueOf2.longValue();
        JSONObject jSONObject = new JSONObject();
        boolean zContains = a.contains(str6);
        jSONObject.put("http.request.method", zContains ? str6 : "_OTHER");
        if (!zContains) {
            jSONObject.put("http.request.method_original", str6);
        }
        boolean z2 = false;
        try {
            iv2 iv2Var = new iv2(0);
            iv2Var.g(null, str5);
            jv2VarB = iv2Var.b();
        } catch (IllegalArgumentException unused) {
            jv2VarB = null;
        }
        if (jv2VarB == null) {
            strJ0 = m17.J0(str5, '?');
        } else {
            iv2 iv2VarF = jv2VarB.f();
            if (jv2VarB.e().length() > 0 || jv2VarB.a().length() > 0) {
                iv2VarF.e = wo4.i("REDACTED", 0, 0, " \"':;<=>@[]^`{}|/\\?#", 251);
                iv2VarF.f = wo4.i("REDACTED", 0, 0, " \"':;<=>@[]^`{}|/\\?#", 251);
            }
            String strD = jv2VarB.d();
            if (strD != null) {
                String strH0 = gl0.H0(m17.E0(strD, new char[]{'&'}), "&", null, null, new w53(14), 30);
                if (!strH0.equals(strD)) {
                    iv2VarF.d(strH0);
                }
            }
            strJ0 = iv2VarF.b().i;
        }
        jSONObject.put("url.full", strJ0);
        if (jv2VarB != null && (str2 = jv2VarB.d) != null) {
            jSONObject.put("server.address", str2);
        }
        if (jv2VarB != null) {
            jSONObject.put("server.port", jv2VarB.e);
        }
        if (num != null) {
            jSONObject.put("http.response.status_code", num.intValue());
        }
        String strZ0 = an4Var.e;
        if (strZ0 == null) {
            strZ0 = null;
        } else if (strZ0.equals("h2")) {
            strZ0 = "2";
        } else if (strZ0.equals("h3")) {
            strZ0 = "3";
        } else if (u17.h0(strZ0, "http/", false)) {
            strZ0 = m17.z0(strZ0, "http/");
        }
        if (strZ0 != null) {
            jSONObject.put("network.protocol.version", strZ0);
        }
        Long l = an4Var.f;
        if (l != null) {
            jSONObject.put("http.request.size", l.longValue());
        }
        Long l2 = an4Var.g;
        if (l2 != null) {
            jSONObject.put("http.response.size", l2.longValue());
        }
        xm4 xm4Var = an4Var.i;
        if (xm4Var != null) {
            jSONObject.put("expo.http.resource.fetch_type", xm4Var.x);
        }
        boolean z3 = (num != null ? num.intValue() : 0) >= 400;
        if (z) {
            string = null;
        } else if (!z3) {
            string = str4;
        } else if (num != null) {
            string = num.toString();
        } else {
            string = null;
        }
        if (string != null) {
            jSONObject.put("error.type", string);
        }
        if (!z && (str3 != null || str4 != null || z3)) {
            z2 = true;
        }
        JSONArray jSONArray = new JSONArray();
        for (ym4 ym4Var : an4Var.m) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("name", "expo.http.redirect");
            Long l3 = ym4Var.d;
            if (l3 != null) {
                long jLongValue3 = l3.longValue();
                if (jLongValue > jLongValue3 || jLongValue3 > jLongValue2) {
                    l3 = null;
                }
                if (l3 != null) {
                    jSONObject2.put("timeMs", l3.longValue());
                }
            }
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("expo.http.redirect.from", ym4Var.a);
            jSONObject3.put("expo.http.redirect.to", ym4Var.b);
            jSONObject3.put("http.response.status_code", ym4Var.c);
            jSONObject2.put("attributes", jSONObject3);
            jSONArray.put(jSONObject2);
        }
        if (!zContains) {
            str6 = "HTTP";
        }
        return new ht6(0L, str, hm5.Q(2), hm5.Q(1), null, str6, 3, jLongValue, jLongValue2, z2 ? 2 : null, z2 ? str3 : null, jSONObject.toString(), jSONArray.length() > 0 ? jSONArray.toString() : null);
    }
}
