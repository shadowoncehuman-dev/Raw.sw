package defpackage;

import android.net.Uri;
import android.util.Log;
import expo.modules.notifications.service.NotificationsService;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class i02 implements mn7 {
    public static final String o = mn7.class.getSimpleName();
    public final yp1 a;
    public final UUID b;
    public final String c;
    public final Date d;
    public final String e;
    public final JSONObject f;
    public final JSONArray g;
    public final JSONObject h;
    public final Uri i;
    public final Map j;
    public final z47 k;
    public final z47 l;
    public final z47 m;
    public final z47 n;

    public i02(yp1 yp1Var, UUID uuid, String str, Date date, String str2, JSONObject jSONObject, JSONArray jSONArray, JSONObject jSONObject2, Uri uri, Map map) {
        this.a = yp1Var;
        this.b = uuid;
        this.c = str;
        this.d = date;
        this.e = str2;
        this.f = jSONObject;
        this.g = jSONArray;
        this.h = jSONObject2;
        this.i = uri;
        this.j = map;
        final int i = 0;
        this.k = new z47(new pj2(this) { // from class: h02
            public final /* synthetic */ i02 y;

            {
                this.y = this;
            }

            /* JADX WARN: Code duplicated, block: B:133:0x0201 */
            /* JADX WARN: Code duplicated, block: B:138:0x020c */
            /* JADX WARN: Code duplicated, block: B:255:0x040b */
            /* JADX WARN: Code duplicated, block: B:256:0x040e */
            /* JADX WARN: Code duplicated, block: B:258:0x0414 */
            /* JADX WARN: Code duplicated, block: B:260:0x041a */
            /* JADX WARN: Code duplicated, block: B:265:0x0427 */
            /* JADX WARN: Code duplicated, block: B:267:0x042d */
            /* JADX WARN: Code duplicated, block: B:268:0x0438 */
            /* JADX WARN: Code duplicated, block: B:270:0x043e */
            /* JADX WARN: Code duplicated, block: B:271:0x0449 */
            /* JADX WARN: Code duplicated, block: B:273:0x044f */
            /* JADX WARN: Code duplicated, block: B:274:0x045a */
            /* JADX WARN: Code duplicated, block: B:276:0x0460 */
            /* JADX WARN: Code duplicated, block: B:277:0x046b */
            /* JADX WARN: Code duplicated, block: B:279:0x0471 */
            /* JADX WARN: Code duplicated, block: B:281:0x0477 */
            /* JADX WARN: Code duplicated, block: B:284:0x0480 */
            /* JADX WARN: Code duplicated, block: B:286:0x0486 */
            /* JADX WARN: Code duplicated, block: B:288:0x048c */
            /* JADX WARN: Code duplicated, block: B:291:0x0495 */
            /* JADX WARN: Code duplicated, block: B:293:0x049b */
            /* JADX WARN: Code duplicated, block: B:296:0x04a5 */
            /* JADX WARN: Code duplicated, block: B:297:0x04a8 */
            /* JADX WARN: Code duplicated, block: B:299:0x04ae */
            /* JADX WARN: Code duplicated, block: B:301:0x04b4 */
            /* JADX WARN: Code duplicated, block: B:304:0x04bc */
            /* JADX WARN: Code duplicated, block: B:306:0x04c2 */
            /* JADX WARN: Code duplicated, block: B:307:0x04cd */
            /* JADX WARN: Code duplicated, block: B:309:0x04d3 */
            /* JADX WARN: Code duplicated, block: B:310:0x04de */
            /* JADX WARN: Code duplicated, block: B:312:0x04e4 */
            /* JADX WARN: Code duplicated, block: B:313:0x04ef */
            /* JADX WARN: Code duplicated, block: B:315:0x04f5 */
            /* JADX WARN: Code duplicated, block: B:316:0x0500 */
            /* JADX WARN: Code duplicated, block: B:318:0x0506 */
            /* JADX WARN: Code duplicated, block: B:320:0x050c */
            /* JADX WARN: Code duplicated, block: B:323:0x0515 */
            /* JADX WARN: Code duplicated, block: B:325:0x051b */
            /* JADX WARN: Code duplicated, block: B:327:0x0521 */
            /* JADX WARN: Code duplicated, block: B:330:0x052a */
            /* JADX WARN: Code duplicated, block: B:332:0x0530 */
            /* JADX WARN: Code duplicated, block: B:446:0x03cc */
            /* JADX WARN: Code duplicated, block: B:454:0x041c */
            /* JADX WARN: Code duplicated, block: B:455:0x047a */
            /* JADX WARN: Code duplicated, block: B:456:0x048f */
            /* JADX WARN: Code duplicated, block: B:457:0x0546 */
            /* JADX WARN: Code duplicated, block: B:458:0x04b6 */
            /* JADX WARN: Code duplicated, block: B:459:0x050f */
            /* JADX WARN: Code duplicated, block: B:460:0x0524 */
            /* JADX WARN: Code duplicated, block: B:461:0x053e */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r1v10 */
            /* JADX WARN: Type inference failed for: r1v11 */
            /* JADX WARN: Type inference failed for: r1v12 */
            /* JADX WARN: Type inference failed for: r1v49, types: [java.util.ArrayList] */
            /* JADX WARN: Type inference failed for: r1v53 */
            /* JADX WARN: Type inference failed for: r1v54 */
            /* JADX WARN: Type inference failed for: r1v55 */
            /* JADX WARN: Type inference failed for: r1v56 */
            /* JADX WARN: Type inference failed for: r1v7, types: [java.util.ArrayList] */
            /* JADX WARN: Type inference failed for: r1v8, types: [java.lang.Object] */
            /* JADX WARN: Type inference failed for: r1v9 */
            /* JADX WARN: Type inference failed for: r21v0 */
            public final Object invoke() throws JSONException {
                JSONObject jSONObject3;
                JSONObject jSONObject4;
                JSONException e;
                String str3;
                i02 i02Var;
                String str4;
                JSONArray jSONArray2;
                int length;
                String str5;
                int i2;
                JSONException e2;
                JSONArray jSONArray3;
                int i3;
                int i4;
                String str6;
                ?? r1;
                String str7;
                JSONObject jSONObject5;
                ql qlVar;
                ?? r21;
                Object obj;
                String string;
                Object jSONObject6;
                Object jSONArray4;
                Object obj2;
                String string2;
                Object jSONObject7;
                Object jSONArray5;
                String string3;
                String str8;
                String string4;
                JSONObject jSONObject8;
                JSONObject jSONObject9;
                boolean zBooleanValue;
                boolean z;
                Boolean boolValueOf;
                Boolean bool;
                int i5 = i;
                i02 i02Var2 = this.y;
                switch (i5) {
                    case NotificationsService.SUCCESS_CODE /* 0 */:
                        rn7 rn7Var = new rn7(i02Var2.b, i02Var2.d, i02Var2.e, i02Var2.c, (JSONObject) ((ko8) i02Var2.a).y, i02Var2.i, i02Var2.j);
                        if (i02Var2.c()) {
                            rn7Var.i = vn7.A;
                        }
                        return rn7Var;
                    case NotificationsService.ERROR_CODE /* 1 */:
                        JSONObject jSONObject10 = i02Var2.h;
                        if (jSONObject10 == null) {
                            jSONObject10 = new JSONObject();
                        }
                        if (jSONObject10.has("assetRequestHeaders")) {
                            if (JSONObject.class.equals(String.class)) {
                                Object string5 = jSONObject10.getString("assetRequestHeaders");
                                if (string5 != null) {
                                    jSONObject3 = (JSONObject) string5;
                                } else {
                                    of7.p("null cannot be cast to non-null type org.json.JSONObject");
                                }
                            } else if (JSONObject.class.equals(Double.class)) {
                                jSONObject3 = (JSONObject) Double.valueOf(jSONObject10.getDouble("assetRequestHeaders"));
                            } else if (JSONObject.class.equals(Integer.class)) {
                                jSONObject3 = (JSONObject) Integer.valueOf(jSONObject10.getInt("assetRequestHeaders"));
                            } else if (JSONObject.class.equals(Long.class)) {
                                jSONObject3 = (JSONObject) Long.valueOf(jSONObject10.getLong("assetRequestHeaders"));
                            } else if (JSONObject.class.equals(Boolean.class)) {
                                jSONObject3 = (JSONObject) Boolean.valueOf(jSONObject10.getBoolean("assetRequestHeaders"));
                            } else if (JSONObject.class.equals(JSONArray.class)) {
                                Object jSONArray6 = jSONObject10.getJSONArray("assetRequestHeaders");
                                if (jSONArray6 != null) {
                                    jSONObject3 = (JSONObject) jSONArray6;
                                } else {
                                    of7.p("null cannot be cast to non-null type org.json.JSONObject");
                                }
                            } else if (JSONObject.class.equals(JSONObject.class)) {
                                jSONObject3 = jSONObject10.getJSONObject("assetRequestHeaders");
                                if (jSONObject3 == null) {
                                    of7.p("null cannot be cast to non-null type org.json.JSONObject");
                                }
                            } else {
                                Object obj3 = jSONObject10.get("assetRequestHeaders");
                                if (obj3 != null) {
                                    jSONObject3 = (JSONObject) obj3;
                                } else {
                                    of7.p("null cannot be cast to non-null type org.json.JSONObject");
                                }
                            }
                            return null;
                        }
                        jSONObject3 = null;
                        if (jSONObject3 == null) {
                            return er1.x;
                        }
                        Iterator<String> itKeys = jSONObject3.keys();
                        itKeys.getClass();
                        dj6 dj6VarN = ij6.N(itKeys);
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        for (Object obj4 : (rq0) dj6VarN) {
                            String str9 = (String) obj4;
                            if (JSONObject.class.equals(String.class)) {
                                Object string6 = jSONObject3.getString(str9);
                                if (string6 == null) {
                                    of7.p("null cannot be cast to non-null type org.json.JSONObject");
                                    return null;
                                }
                                jSONObject4 = (JSONObject) string6;
                                linkedHashMap.put(obj4, jSONObject4);
                            } else {
                                if (JSONObject.class.equals(Double.class)) {
                                    jSONObject4 = (JSONObject) Double.valueOf(jSONObject3.getDouble(str9));
                                } else if (JSONObject.class.equals(Integer.class)) {
                                    jSONObject4 = (JSONObject) Integer.valueOf(jSONObject3.getInt(str9));
                                } else if (JSONObject.class.equals(Long.class)) {
                                    jSONObject4 = (JSONObject) Long.valueOf(jSONObject3.getLong(str9));
                                } else if (JSONObject.class.equals(Boolean.class)) {
                                    jSONObject4 = (JSONObject) Boolean.valueOf(jSONObject3.getBoolean(str9));
                                } else if (JSONObject.class.equals(JSONArray.class)) {
                                    Object jSONArray7 = jSONObject3.getJSONArray(str9);
                                    if (jSONArray7 == null) {
                                        of7.p("null cannot be cast to non-null type org.json.JSONObject");
                                        return null;
                                    }
                                    jSONObject4 = (JSONObject) jSONArray7;
                                } else if (JSONObject.class.equals(JSONObject.class)) {
                                    jSONObject4 = jSONObject3.getJSONObject(str9);
                                    if (jSONObject4 == null) {
                                        of7.p("null cannot be cast to non-null type org.json.JSONObject");
                                        return null;
                                    }
                                } else {
                                    Object obj5 = jSONObject3.get(str9);
                                    if (obj5 == null) {
                                        of7.p("null cannot be cast to non-null type org.json.JSONObject");
                                        return null;
                                    }
                                    jSONObject4 = (JSONObject) obj5;
                                }
                                linkedHashMap.put(obj4, jSONObject4);
                            }
                        }
                        return linkedHashMap;
                    case 2:
                        z47 z47Var = i02Var2.l;
                        String str10 = i02.o;
                        String str11 = "fileExtension";
                        ?? arrayList = new ArrayList();
                        try {
                            str3 = str10;
                            try {
                                JSONObject jSONObject11 = i02Var2.f;
                                i02Var = i02Var2;
                                try {
                                    String string7 = jSONObject11.getString("key");
                                    try {
                                        if (jSONObject11.has("fileExtension")) {
                                            if (String.class.equals(String.class)) {
                                                string3 = jSONObject11.getString("fileExtension");
                                                if (string3 == null) {
                                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                                }
                                            } else if (String.class.equals(Double.class)) {
                                                string3 = (String) Double.valueOf(jSONObject11.getDouble("fileExtension"));
                                            } else if (String.class.equals(Integer.class)) {
                                                string3 = (String) Integer.valueOf(jSONObject11.getInt("fileExtension"));
                                            } else if (String.class.equals(Long.class)) {
                                                string3 = (String) Long.valueOf(jSONObject11.getLong("fileExtension"));
                                            } else if (String.class.equals(Boolean.class)) {
                                                string3 = (String) Boolean.valueOf(jSONObject11.getBoolean("fileExtension"));
                                            } else if (String.class.equals(JSONArray.class)) {
                                                Object jSONArray8 = jSONObject11.getJSONArray("fileExtension");
                                                if (jSONArray8 == null) {
                                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                                }
                                                string3 = (String) jSONArray8;
                                            } else if (String.class.equals(JSONObject.class)) {
                                                Object jSONObject12 = jSONObject11.getJSONObject("fileExtension");
                                                if (jSONObject12 == null) {
                                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                                }
                                                string3 = (String) jSONObject12;
                                            } else {
                                                Object obj6 = jSONObject11.get("fileExtension");
                                                if (obj6 == null) {
                                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                                }
                                                string3 = (String) obj6;
                                            }
                                            str8 = string3;
                                        } else {
                                            str8 = null;
                                        }
                                        ql qlVar2 = new ql(string7, str8);
                                        qlVar2.d = Uri.parse(jSONObject11.getString("url"));
                                        qlVar2.f = (JSONObject) ((Map) z47Var.getValue()).get(jSONObject11.getString("key"));
                                        qlVar2.m = true;
                                        qlVar2.n = "app.bundle";
                                        if (!jSONObject11.has("hash")) {
                                            string4 = null;
                                        } else if (String.class.equals(String.class)) {
                                            string4 = jSONObject11.getString("hash");
                                            if (string4 == null) {
                                                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                            }
                                        } else if (String.class.equals(Double.class)) {
                                            string4 = (String) Double.valueOf(jSONObject11.getDouble("hash"));
                                        } else if (String.class.equals(Integer.class)) {
                                            string4 = (String) Integer.valueOf(jSONObject11.getInt("hash"));
                                        } else if (String.class.equals(Long.class)) {
                                            string4 = (String) Long.valueOf(jSONObject11.getLong("hash"));
                                        } else if (String.class.equals(Boolean.class)) {
                                            string4 = (String) Boolean.valueOf(jSONObject11.getBoolean("hash"));
                                        } else if (String.class.equals(JSONArray.class)) {
                                            Object jSONArray9 = jSONObject11.getJSONArray("hash");
                                            if (jSONArray9 == null) {
                                                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                            }
                                            string4 = (String) jSONArray9;
                                        } else if (String.class.equals(JSONObject.class)) {
                                            Object jSONObject13 = jSONObject11.getJSONObject("hash");
                                            if (jSONObject13 == null) {
                                                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                            }
                                            string4 = (String) jSONObject13;
                                        } else {
                                            Object obj7 = jSONObject11.get("hash");
                                            if (obj7 == null) {
                                                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                            }
                                            string4 = (String) obj7;
                                        }
                                        qlVar2.k = string4;
                                        arrayList.add(qlVar2);
                                        str4 = str3;
                                    } catch (JSONException e3) {
                                        e = e3;
                                        str4 = str3;
                                        Log.e(str4, "Could not read launch asset from manifest", e);
                                    }
                                } catch (JSONException e4) {
                                    e = e4;
                                    str11 = "fileExtension";
                                }
                            } catch (JSONException e5) {
                                e = e5;
                                i02Var = i02Var2;
                                str4 = str3;
                                Log.e(str4, "Could not read launch asset from manifest", e);
                                jSONArray2 = i02Var.g;
                                if (jSONArray2 != null) {
                                    length = jSONArray2.length();
                                    str5 = str4;
                                    i2 = 0;
                                    arrayList = arrayList;
                                    while (i2 < length) {
                                        try {
                                            jSONObject5 = jSONArray2.getJSONObject(i2);
                                            jSONArray3 = jSONArray2;
                                            try {
                                                i3 = i2;
                                                try {
                                                    r21 = arrayList;
                                                    i4 = length;
                                                    str6 = str11;
                                                    try {
                                                        qlVar = new ql(jSONObject5.getString("key"), jSONObject5.getString(str6));
                                                        qlVar.d = Uri.parse(jSONObject5.getString("url"));
                                                        qlVar.f = (JSONObject) ((Map) z47Var.getValue()).get(jSONObject5.getString("key"));
                                                        try {
                                                            if (!jSONObject5.has("embeddedAssetFilename")) {
                                                                string = null;
                                                            } else if (String.class.equals(String.class)) {
                                                                string = jSONObject5.getString("embeddedAssetFilename");
                                                                if (string != null) {
                                                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                                                }
                                                            } else if (String.class.equals(Double.class)) {
                                                                string = (String) Double.valueOf(jSONObject5.getDouble("embeddedAssetFilename"));
                                                            } else if (String.class.equals(Integer.class)) {
                                                                string = (String) Integer.valueOf(jSONObject5.getInt("embeddedAssetFilename"));
                                                            } else if (String.class.equals(Long.class)) {
                                                                string = (String) Long.valueOf(jSONObject5.getLong("embeddedAssetFilename"));
                                                            } else if (String.class.equals(Boolean.class)) {
                                                                string = (String) Boolean.valueOf(jSONObject5.getBoolean("embeddedAssetFilename"));
                                                            } else if (String.class.equals(JSONArray.class)) {
                                                                jSONArray4 = jSONObject5.getJSONArray("embeddedAssetFilename");
                                                                if (jSONArray4 != null) {
                                                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                                                }
                                                                string = (String) jSONArray4;
                                                            } else if (String.class.equals(JSONObject.class)) {
                                                                jSONObject6 = jSONObject5.getJSONObject("embeddedAssetFilename");
                                                                if (jSONObject6 != null) {
                                                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                                                }
                                                                string = (String) jSONObject6;
                                                            } else {
                                                                obj = jSONObject5.get("embeddedAssetFilename");
                                                                if (obj != null) {
                                                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                                                }
                                                                string = (String) obj;
                                                            }
                                                            qlVar.n = string;
                                                            if (!jSONObject5.has("hash")) {
                                                                string2 = null;
                                                            } else if (String.class.equals(String.class)) {
                                                                string2 = jSONObject5.getString("hash");
                                                                if (string2 != null) {
                                                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                                                }
                                                            } else if (String.class.equals(Double.class)) {
                                                                string2 = (String) Double.valueOf(jSONObject5.getDouble("hash"));
                                                            } else if (String.class.equals(Integer.class)) {
                                                                string2 = (String) Integer.valueOf(jSONObject5.getInt("hash"));
                                                            } else if (String.class.equals(Long.class)) {
                                                                string2 = (String) Long.valueOf(jSONObject5.getLong("hash"));
                                                            } else if (String.class.equals(Boolean.class)) {
                                                                string2 = (String) Boolean.valueOf(jSONObject5.getBoolean("hash"));
                                                            } else if (String.class.equals(JSONArray.class)) {
                                                                jSONArray5 = jSONObject5.getJSONArray("hash");
                                                                if (jSONArray5 != null) {
                                                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                                                }
                                                                string2 = (String) jSONArray5;
                                                            } else if (String.class.equals(JSONObject.class)) {
                                                                jSONObject7 = jSONObject5.getJSONObject("hash");
                                                                if (jSONObject7 != null) {
                                                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                                                }
                                                                string2 = (String) jSONObject7;
                                                            } else {
                                                                obj2 = jSONObject5.get("hash");
                                                                if (obj2 != null) {
                                                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                                                }
                                                                string2 = (String) obj2;
                                                            }
                                                            qlVar.k = string2;
                                                            r1 = r21;
                                                            r1.add(qlVar);
                                                            str7 = str5;
                                                        } catch (JSONException e6) {
                                                            e2 = e6;
                                                            r1 = "embeddedAssetFilename";
                                                            str7 = str5;
                                                            Log.e(str7, "Could not read asset from manifest", e2);
                                                        }
                                                    } catch (JSONException e7) {
                                                        e2 = e7;
                                                        r1 = r21;
                                                    }
                                                } catch (JSONException e8) {
                                                    e2 = e8;
                                                    i4 = length;
                                                    str6 = str11;
                                                    r1 = arrayList;
                                                    str7 = str5;
                                                    Log.e(str7, "Could not read asset from manifest", e2);
                                                    str5 = str7;
                                                    str11 = str6;
                                                    jSONArray2 = jSONArray3;
                                                    length = i4;
                                                    i2 = i3 + 1;
                                                    arrayList = r1;
                                                }
                                            } catch (JSONException e9) {
                                                e2 = e9;
                                                i3 = i2;
                                                i4 = length;
                                                str6 = str11;
                                                r1 = arrayList;
                                                str7 = str5;
                                                Log.e(str7, "Could not read asset from manifest", e2);
                                                str5 = str7;
                                                str11 = str6;
                                                jSONArray2 = jSONArray3;
                                                length = i4;
                                                i2 = i3 + 1;
                                                arrayList = r1;
                                            }
                                        } catch (JSONException e10) {
                                            e2 = e10;
                                            jSONArray3 = jSONArray2;
                                        }
                                        str5 = str7;
                                        str11 = str6;
                                        jSONArray2 = jSONArray3;
                                        length = i4;
                                        i2 = i3 + 1;
                                        arrayList = r1;
                                    }
                                }
                                return arrayList;
                            }
                        } catch (JSONException e11) {
                            e = e11;
                            str3 = str10;
                        }
                        jSONArray2 = i02Var.g;
                        if (jSONArray2 != null && jSONArray2.length() > 0) {
                            length = jSONArray2.length();
                            str5 = str4;
                            i2 = 0;
                            arrayList = arrayList;
                            while (i2 < length) {
                                try {
                                    jSONObject5 = jSONArray2.getJSONObject(i2);
                                    jSONArray3 = jSONArray2;
                                    try {
                                        i3 = i2;
                                        try {
                                            r21 = arrayList;
                                            i4 = length;
                                            str6 = str11;
                                            try {
                                                qlVar = new ql(jSONObject5.getString("key"), jSONObject5.getString(str6));
                                                qlVar.d = Uri.parse(jSONObject5.getString("url"));
                                                qlVar.f = (JSONObject) ((Map) z47Var.getValue()).get(jSONObject5.getString("key"));
                                                try {
                                                    if (!jSONObject5.has("embeddedAssetFilename")) {
                                                        string = null;
                                                    } else if (String.class.equals(String.class)) {
                                                        string = jSONObject5.getString("embeddedAssetFilename");
                                                        if (string != null) {
                                                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                                        }
                                                    } else if (String.class.equals(Double.class)) {
                                                        string = (String) Double.valueOf(jSONObject5.getDouble("embeddedAssetFilename"));
                                                    } else if (String.class.equals(Integer.class)) {
                                                        string = (String) Integer.valueOf(jSONObject5.getInt("embeddedAssetFilename"));
                                                    } else if (String.class.equals(Long.class)) {
                                                        string = (String) Long.valueOf(jSONObject5.getLong("embeddedAssetFilename"));
                                                    } else if (String.class.equals(Boolean.class)) {
                                                        string = (String) Boolean.valueOf(jSONObject5.getBoolean("embeddedAssetFilename"));
                                                    } else if (String.class.equals(JSONArray.class)) {
                                                        jSONArray4 = jSONObject5.getJSONArray("embeddedAssetFilename");
                                                        if (jSONArray4 != null) {
                                                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                                        }
                                                        string = (String) jSONArray4;
                                                    } else if (String.class.equals(JSONObject.class)) {
                                                        jSONObject6 = jSONObject5.getJSONObject("embeddedAssetFilename");
                                                        if (jSONObject6 != null) {
                                                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                                        }
                                                        string = (String) jSONObject6;
                                                    } else {
                                                        obj = jSONObject5.get("embeddedAssetFilename");
                                                        if (obj != null) {
                                                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                                        }
                                                        string = (String) obj;
                                                    }
                                                    qlVar.n = string;
                                                    if (!jSONObject5.has("hash")) {
                                                        string2 = null;
                                                    } else if (String.class.equals(String.class)) {
                                                        string2 = jSONObject5.getString("hash");
                                                        if (string2 != null) {
                                                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                                        }
                                                    } else if (String.class.equals(Double.class)) {
                                                        string2 = (String) Double.valueOf(jSONObject5.getDouble("hash"));
                                                    } else if (String.class.equals(Integer.class)) {
                                                        string2 = (String) Integer.valueOf(jSONObject5.getInt("hash"));
                                                    } else if (String.class.equals(Long.class)) {
                                                        string2 = (String) Long.valueOf(jSONObject5.getLong("hash"));
                                                    } else if (String.class.equals(Boolean.class)) {
                                                        string2 = (String) Boolean.valueOf(jSONObject5.getBoolean("hash"));
                                                    } else if (String.class.equals(JSONArray.class)) {
                                                        jSONArray5 = jSONObject5.getJSONArray("hash");
                                                        if (jSONArray5 != null) {
                                                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                                        }
                                                        string2 = (String) jSONArray5;
                                                    } else if (String.class.equals(JSONObject.class)) {
                                                        jSONObject7 = jSONObject5.getJSONObject("hash");
                                                        if (jSONObject7 != null) {
                                                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                                        }
                                                        string2 = (String) jSONObject7;
                                                    } else {
                                                        obj2 = jSONObject5.get("hash");
                                                        if (obj2 != null) {
                                                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                                        }
                                                        string2 = (String) obj2;
                                                    }
                                                    qlVar.k = string2;
                                                    r1 = r21;
                                                    r1.add(qlVar);
                                                    str7 = str5;
                                                } catch (JSONException e12) {
                                                    e2 = e12;
                                                    r1 = "embeddedAssetFilename";
                                                    str7 = str5;
                                                    Log.e(str7, "Could not read asset from manifest", e2);
                                                }
                                            } catch (JSONException e13) {
                                                e2 = e13;
                                                r1 = r21;
                                            }
                                        } catch (JSONException e14) {
                                            e2 = e14;
                                            i4 = length;
                                            str6 = str11;
                                            r1 = arrayList;
                                            str7 = str5;
                                            Log.e(str7, "Could not read asset from manifest", e2);
                                            str5 = str7;
                                            str11 = str6;
                                            jSONArray2 = jSONArray3;
                                            length = i4;
                                            i2 = i3 + 1;
                                            arrayList = r1;
                                        }
                                    } catch (JSONException e15) {
                                        e2 = e15;
                                        i3 = i2;
                                        i4 = length;
                                        str6 = str11;
                                        r1 = arrayList;
                                        str7 = str5;
                                        Log.e(str7, "Could not read asset from manifest", e2);
                                        str5 = str7;
                                        str11 = str6;
                                        jSONArray2 = jSONArray3;
                                        length = i4;
                                        i2 = i3 + 1;
                                        arrayList = r1;
                                    }
                                } catch (JSONException e16) {
                                    e2 = e16;
                                    jSONArray3 = jSONArray2;
                                }
                                str5 = str7;
                                str11 = str6;
                                jSONArray2 = jSONArray3;
                                length = i4;
                                i2 = i3 + 1;
                                arrayList = r1;
                            }
                        }
                        return arrayList;
                    default:
                        JSONObject jSONObjectJ1 = i02Var2.a.j1();
                        if (jSONObjectJ1 == null || !jSONObjectJ1.has("expoGo")) {
                            jSONObject8 = null;
                        } else if (JSONObject.class.equals(String.class)) {
                            Object string8 = jSONObjectJ1.getString("expoGo");
                            if (string8 == null) {
                                of7.p("null cannot be cast to non-null type org.json.JSONObject");
                                return null;
                            }
                            jSONObject8 = (JSONObject) string8;
                        } else if (JSONObject.class.equals(Double.class)) {
                            jSONObject8 = (JSONObject) Double.valueOf(jSONObjectJ1.getDouble("expoGo"));
                        } else if (JSONObject.class.equals(Integer.class)) {
                            jSONObject8 = (JSONObject) Integer.valueOf(jSONObjectJ1.getInt("expoGo"));
                        } else if (JSONObject.class.equals(Long.class)) {
                            jSONObject8 = (JSONObject) Long.valueOf(jSONObjectJ1.getLong("expoGo"));
                        } else if (JSONObject.class.equals(Boolean.class)) {
                            jSONObject8 = (JSONObject) Boolean.valueOf(jSONObjectJ1.getBoolean("expoGo"));
                        } else if (JSONObject.class.equals(JSONArray.class)) {
                            Object jSONArray10 = jSONObjectJ1.getJSONArray("expoGo");
                            if (jSONArray10 == null) {
                                of7.p("null cannot be cast to non-null type org.json.JSONObject");
                                return null;
                            }
                            jSONObject8 = (JSONObject) jSONArray10;
                        } else if (JSONObject.class.equals(JSONObject.class)) {
                            jSONObject8 = jSONObjectJ1.getJSONObject("expoGo");
                            if (jSONObject8 == null) {
                                of7.p("null cannot be cast to non-null type org.json.JSONObject");
                                return null;
                            }
                        } else {
                            Object obj8 = jSONObjectJ1.get("expoGo");
                            if (obj8 == null) {
                                of7.p("null cannot be cast to non-null type org.json.JSONObject");
                                return null;
                            }
                            jSONObject8 = (JSONObject) obj8;
                        }
                        if (jSONObject8 == null) {
                            z = false;
                        } else {
                            try {
                                if (jSONObject8.has("developer")) {
                                    if (!jSONObject8.has("packagerOpts")) {
                                        jSONObject9 = null;
                                    } else if (JSONObject.class.equals(String.class)) {
                                        Object string9 = jSONObject8.getString("packagerOpts");
                                        if (string9 == null) {
                                            throw new NullPointerException("null cannot be cast to non-null type org.json.JSONObject");
                                        }
                                        jSONObject9 = (JSONObject) string9;
                                    } else if (JSONObject.class.equals(Double.class)) {
                                        jSONObject9 = (JSONObject) Double.valueOf(jSONObject8.getDouble("packagerOpts"));
                                    } else if (JSONObject.class.equals(Integer.class)) {
                                        jSONObject9 = (JSONObject) Integer.valueOf(jSONObject8.getInt("packagerOpts"));
                                    } else if (JSONObject.class.equals(Long.class)) {
                                        jSONObject9 = (JSONObject) Long.valueOf(jSONObject8.getLong("packagerOpts"));
                                    } else if (JSONObject.class.equals(Boolean.class)) {
                                        jSONObject9 = (JSONObject) Boolean.valueOf(jSONObject8.getBoolean("packagerOpts"));
                                    } else if (JSONObject.class.equals(JSONArray.class)) {
                                        Object jSONArray11 = jSONObject8.getJSONArray("packagerOpts");
                                        if (jSONArray11 == null) {
                                            throw new NullPointerException("null cannot be cast to non-null type org.json.JSONObject");
                                        }
                                        jSONObject9 = (JSONObject) jSONArray11;
                                    } else if (JSONObject.class.equals(JSONObject.class)) {
                                        jSONObject9 = jSONObject8.getJSONObject("packagerOpts");
                                        if (jSONObject9 == null) {
                                            throw new NullPointerException("null cannot be cast to non-null type org.json.JSONObject");
                                        }
                                    } else {
                                        Object obj9 = jSONObject8.get("packagerOpts");
                                        if (obj9 == null) {
                                            throw new NullPointerException("null cannot be cast to non-null type org.json.JSONObject");
                                        }
                                        jSONObject9 = (JSONObject) obj9;
                                    }
                                    if (jSONObject9 == null) {
                                        zBooleanValue = false;
                                    } else {
                                        if (jSONObject9.has("dev")) {
                                            if (Boolean.class.equals(String.class)) {
                                                Object string10 = jSONObject9.getString("dev");
                                                if (string10 == null) {
                                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                                                }
                                                boolValueOf = (Boolean) string10;
                                            } else if (Boolean.class.equals(Double.class)) {
                                                boolValueOf = (Boolean) Double.valueOf(jSONObject9.getDouble("dev"));
                                            } else if (Boolean.class.equals(Integer.class)) {
                                                boolValueOf = (Boolean) Integer.valueOf(jSONObject9.getInt("dev"));
                                            } else if (Boolean.class.equals(Long.class)) {
                                                boolValueOf = (Boolean) Long.valueOf(jSONObject9.getLong("dev"));
                                            } else if (Boolean.class.equals(Boolean.class)) {
                                                boolValueOf = Boolean.valueOf(jSONObject9.getBoolean("dev"));
                                            } else if (Boolean.class.equals(JSONArray.class)) {
                                                Object jSONArray12 = jSONObject9.getJSONArray("dev");
                                                if (jSONArray12 == null) {
                                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                                                }
                                                boolValueOf = (Boolean) jSONArray12;
                                            } else if (Boolean.class.equals(JSONObject.class)) {
                                                Object jSONObject14 = jSONObject9.getJSONObject("dev");
                                                if (jSONObject14 == null) {
                                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                                                }
                                                boolValueOf = (Boolean) jSONObject14;
                                            } else {
                                                Object obj10 = jSONObject9.get("dev");
                                                if (obj10 == null) {
                                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                                                }
                                                boolValueOf = (Boolean) obj10;
                                            }
                                            bool = boolValueOf;
                                        } else {
                                            bool = null;
                                        }
                                        if (bool != null) {
                                            zBooleanValue = bool.booleanValue();
                                        } else {
                                            zBooleanValue = false;
                                        }
                                    }
                                    if (zBooleanValue) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                } else {
                                    z = false;
                                }
                            } catch (JSONException unused) {
                            }
                        }
                        return Boolean.valueOf(z);
                }
            }
        });
        final int i2 = 1;
        this.l = new z47(new pj2(this) { // from class: h02
            public final /* synthetic */ i02 y;

            {
                this.y = this;
            }

            /* JADX WARN: Code duplicated, block: B:133:0x0201 */
            /* JADX WARN: Code duplicated, block: B:138:0x020c */
            /* JADX WARN: Code duplicated, block: B:255:0x040b */
            /* JADX WARN: Code duplicated, block: B:256:0x040e */
            /* JADX WARN: Code duplicated, block: B:258:0x0414 */
            /* JADX WARN: Code duplicated, block: B:260:0x041a */
            /* JADX WARN: Code duplicated, block: B:265:0x0427 */
            /* JADX WARN: Code duplicated, block: B:267:0x042d */
            /* JADX WARN: Code duplicated, block: B:268:0x0438 */
            /* JADX WARN: Code duplicated, block: B:270:0x043e */
            /* JADX WARN: Code duplicated, block: B:271:0x0449 */
            /* JADX WARN: Code duplicated, block: B:273:0x044f */
            /* JADX WARN: Code duplicated, block: B:274:0x045a */
            /* JADX WARN: Code duplicated, block: B:276:0x0460 */
            /* JADX WARN: Code duplicated, block: B:277:0x046b */
            /* JADX WARN: Code duplicated, block: B:279:0x0471 */
            /* JADX WARN: Code duplicated, block: B:281:0x0477 */
            /* JADX WARN: Code duplicated, block: B:284:0x0480 */
            /* JADX WARN: Code duplicated, block: B:286:0x0486 */
            /* JADX WARN: Code duplicated, block: B:288:0x048c */
            /* JADX WARN: Code duplicated, block: B:291:0x0495 */
            /* JADX WARN: Code duplicated, block: B:293:0x049b */
            /* JADX WARN: Code duplicated, block: B:296:0x04a5 */
            /* JADX WARN: Code duplicated, block: B:297:0x04a8 */
            /* JADX WARN: Code duplicated, block: B:299:0x04ae */
            /* JADX WARN: Code duplicated, block: B:301:0x04b4 */
            /* JADX WARN: Code duplicated, block: B:304:0x04bc */
            /* JADX WARN: Code duplicated, block: B:306:0x04c2 */
            /* JADX WARN: Code duplicated, block: B:307:0x04cd */
            /* JADX WARN: Code duplicated, block: B:309:0x04d3 */
            /* JADX WARN: Code duplicated, block: B:310:0x04de */
            /* JADX WARN: Code duplicated, block: B:312:0x04e4 */
            /* JADX WARN: Code duplicated, block: B:313:0x04ef */
            /* JADX WARN: Code duplicated, block: B:315:0x04f5 */
            /* JADX WARN: Code duplicated, block: B:316:0x0500 */
            /* JADX WARN: Code duplicated, block: B:318:0x0506 */
            /* JADX WARN: Code duplicated, block: B:320:0x050c */
            /* JADX WARN: Code duplicated, block: B:323:0x0515 */
            /* JADX WARN: Code duplicated, block: B:325:0x051b */
            /* JADX WARN: Code duplicated, block: B:327:0x0521 */
            /* JADX WARN: Code duplicated, block: B:330:0x052a */
            /* JADX WARN: Code duplicated, block: B:332:0x0530 */
            /* JADX WARN: Code duplicated, block: B:446:0x03cc */
            /* JADX WARN: Code duplicated, block: B:454:0x041c */
            /* JADX WARN: Code duplicated, block: B:455:0x047a */
            /* JADX WARN: Code duplicated, block: B:456:0x048f */
            /* JADX WARN: Code duplicated, block: B:457:0x0546 */
            /* JADX WARN: Code duplicated, block: B:458:0x04b6 */
            /* JADX WARN: Code duplicated, block: B:459:0x050f */
            /* JADX WARN: Code duplicated, block: B:460:0x0524 */
            /* JADX WARN: Code duplicated, block: B:461:0x053e */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r1v10 */
            /* JADX WARN: Type inference failed for: r1v11 */
            /* JADX WARN: Type inference failed for: r1v12 */
            /* JADX WARN: Type inference failed for: r1v49, types: [java.util.ArrayList] */
            /* JADX WARN: Type inference failed for: r1v53 */
            /* JADX WARN: Type inference failed for: r1v54 */
            /* JADX WARN: Type inference failed for: r1v55 */
            /* JADX WARN: Type inference failed for: r1v56 */
            /* JADX WARN: Type inference failed for: r1v7, types: [java.util.ArrayList] */
            /* JADX WARN: Type inference failed for: r1v8, types: [java.lang.Object] */
            /* JADX WARN: Type inference failed for: r1v9 */
            /* JADX WARN: Type inference failed for: r21v0 */
            public final Object invoke() throws JSONException {
                JSONObject jSONObject3;
                JSONObject jSONObject4;
                JSONException e;
                String str3;
                i02 i02Var;
                String str4;
                JSONArray jSONArray2;
                int length;
                String str5;
                int i3;
                JSONException e2;
                JSONArray jSONArray3;
                int i4;
                int i5;
                String str6;
                ?? r1;
                String str7;
                JSONObject jSONObject5;
                ql qlVar;
                ?? r21;
                Object obj;
                String string;
                Object jSONObject6;
                Object jSONArray4;
                Object obj2;
                String string2;
                Object jSONObject7;
                Object jSONArray5;
                String string3;
                String str8;
                String string4;
                JSONObject jSONObject8;
                JSONObject jSONObject9;
                boolean zBooleanValue;
                boolean z;
                Boolean boolValueOf;
                Boolean bool;
                int i6 = i2;
                i02 i02Var2 = this.y;
                switch (i6) {
                    case NotificationsService.SUCCESS_CODE /* 0 */:
                        rn7 rn7Var = new rn7(i02Var2.b, i02Var2.d, i02Var2.e, i02Var2.c, (JSONObject) ((ko8) i02Var2.a).y, i02Var2.i, i02Var2.j);
                        if (i02Var2.c()) {
                            rn7Var.i = vn7.A;
                        }
                        return rn7Var;
                    case NotificationsService.ERROR_CODE /* 1 */:
                        JSONObject jSONObject10 = i02Var2.h;
                        if (jSONObject10 == null) {
                            jSONObject10 = new JSONObject();
                        }
                        if (jSONObject10.has("assetRequestHeaders")) {
                            if (JSONObject.class.equals(String.class)) {
                                Object string5 = jSONObject10.getString("assetRequestHeaders");
                                if (string5 != null) {
                                    jSONObject3 = (JSONObject) string5;
                                } else {
                                    of7.p("null cannot be cast to non-null type org.json.JSONObject");
                                }
                            } else if (JSONObject.class.equals(Double.class)) {
                                jSONObject3 = (JSONObject) Double.valueOf(jSONObject10.getDouble("assetRequestHeaders"));
                            } else if (JSONObject.class.equals(Integer.class)) {
                                jSONObject3 = (JSONObject) Integer.valueOf(jSONObject10.getInt("assetRequestHeaders"));
                            } else if (JSONObject.class.equals(Long.class)) {
                                jSONObject3 = (JSONObject) Long.valueOf(jSONObject10.getLong("assetRequestHeaders"));
                            } else if (JSONObject.class.equals(Boolean.class)) {
                                jSONObject3 = (JSONObject) Boolean.valueOf(jSONObject10.getBoolean("assetRequestHeaders"));
                            } else if (JSONObject.class.equals(JSONArray.class)) {
                                Object jSONArray6 = jSONObject10.getJSONArray("assetRequestHeaders");
                                if (jSONArray6 != null) {
                                    jSONObject3 = (JSONObject) jSONArray6;
                                } else {
                                    of7.p("null cannot be cast to non-null type org.json.JSONObject");
                                }
                            } else if (JSONObject.class.equals(JSONObject.class)) {
                                jSONObject3 = jSONObject10.getJSONObject("assetRequestHeaders");
                                if (jSONObject3 == null) {
                                    of7.p("null cannot be cast to non-null type org.json.JSONObject");
                                }
                            } else {
                                Object obj3 = jSONObject10.get("assetRequestHeaders");
                                if (obj3 != null) {
                                    jSONObject3 = (JSONObject) obj3;
                                } else {
                                    of7.p("null cannot be cast to non-null type org.json.JSONObject");
                                }
                            }
                            return null;
                        }
                        jSONObject3 = null;
                        if (jSONObject3 == null) {
                            return er1.x;
                        }
                        Iterator<String> itKeys = jSONObject3.keys();
                        itKeys.getClass();
                        dj6 dj6VarN = ij6.N(itKeys);
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        for (Object obj4 : (rq0) dj6VarN) {
                            String str9 = (String) obj4;
                            if (JSONObject.class.equals(String.class)) {
                                Object string6 = jSONObject3.getString(str9);
                                if (string6 == null) {
                                    of7.p("null cannot be cast to non-null type org.json.JSONObject");
                                    return null;
                                }
                                jSONObject4 = (JSONObject) string6;
                                linkedHashMap.put(obj4, jSONObject4);
                            } else {
                                if (JSONObject.class.equals(Double.class)) {
                                    jSONObject4 = (JSONObject) Double.valueOf(jSONObject3.getDouble(str9));
                                } else if (JSONObject.class.equals(Integer.class)) {
                                    jSONObject4 = (JSONObject) Integer.valueOf(jSONObject3.getInt(str9));
                                } else if (JSONObject.class.equals(Long.class)) {
                                    jSONObject4 = (JSONObject) Long.valueOf(jSONObject3.getLong(str9));
                                } else if (JSONObject.class.equals(Boolean.class)) {
                                    jSONObject4 = (JSONObject) Boolean.valueOf(jSONObject3.getBoolean(str9));
                                } else if (JSONObject.class.equals(JSONArray.class)) {
                                    Object jSONArray7 = jSONObject3.getJSONArray(str9);
                                    if (jSONArray7 == null) {
                                        of7.p("null cannot be cast to non-null type org.json.JSONObject");
                                        return null;
                                    }
                                    jSONObject4 = (JSONObject) jSONArray7;
                                } else if (JSONObject.class.equals(JSONObject.class)) {
                                    jSONObject4 = jSONObject3.getJSONObject(str9);
                                    if (jSONObject4 == null) {
                                        of7.p("null cannot be cast to non-null type org.json.JSONObject");
                                        return null;
                                    }
                                } else {
                                    Object obj5 = jSONObject3.get(str9);
                                    if (obj5 == null) {
                                        of7.p("null cannot be cast to non-null type org.json.JSONObject");
                                        return null;
                                    }
                                    jSONObject4 = (JSONObject) obj5;
                                }
                                linkedHashMap.put(obj4, jSONObject4);
                            }
                        }
                        return linkedHashMap;
                    case 2:
                        z47 z47Var = i02Var2.l;
                        String str10 = i02.o;
                        String str11 = "fileExtension";
                        ?? arrayList = new ArrayList();
                        try {
                            str3 = str10;
                            try {
                                JSONObject jSONObject11 = i02Var2.f;
                                i02Var = i02Var2;
                                try {
                                    String string7 = jSONObject11.getString("key");
                                    try {
                                        if (jSONObject11.has("fileExtension")) {
                                            if (String.class.equals(String.class)) {
                                                string3 = jSONObject11.getString("fileExtension");
                                                if (string3 == null) {
                                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                                }
                                            } else if (String.class.equals(Double.class)) {
                                                string3 = (String) Double.valueOf(jSONObject11.getDouble("fileExtension"));
                                            } else if (String.class.equals(Integer.class)) {
                                                string3 = (String) Integer.valueOf(jSONObject11.getInt("fileExtension"));
                                            } else if (String.class.equals(Long.class)) {
                                                string3 = (String) Long.valueOf(jSONObject11.getLong("fileExtension"));
                                            } else if (String.class.equals(Boolean.class)) {
                                                string3 = (String) Boolean.valueOf(jSONObject11.getBoolean("fileExtension"));
                                            } else if (String.class.equals(JSONArray.class)) {
                                                Object jSONArray8 = jSONObject11.getJSONArray("fileExtension");
                                                if (jSONArray8 == null) {
                                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                                }
                                                string3 = (String) jSONArray8;
                                            } else if (String.class.equals(JSONObject.class)) {
                                                Object jSONObject12 = jSONObject11.getJSONObject("fileExtension");
                                                if (jSONObject12 == null) {
                                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                                }
                                                string3 = (String) jSONObject12;
                                            } else {
                                                Object obj6 = jSONObject11.get("fileExtension");
                                                if (obj6 == null) {
                                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                                }
                                                string3 = (String) obj6;
                                            }
                                            str8 = string3;
                                        } else {
                                            str8 = null;
                                        }
                                        ql qlVar2 = new ql(string7, str8);
                                        qlVar2.d = Uri.parse(jSONObject11.getString("url"));
                                        qlVar2.f = (JSONObject) ((Map) z47Var.getValue()).get(jSONObject11.getString("key"));
                                        qlVar2.m = true;
                                        qlVar2.n = "app.bundle";
                                        if (!jSONObject11.has("hash")) {
                                            string4 = null;
                                        } else if (String.class.equals(String.class)) {
                                            string4 = jSONObject11.getString("hash");
                                            if (string4 == null) {
                                                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                            }
                                        } else if (String.class.equals(Double.class)) {
                                            string4 = (String) Double.valueOf(jSONObject11.getDouble("hash"));
                                        } else if (String.class.equals(Integer.class)) {
                                            string4 = (String) Integer.valueOf(jSONObject11.getInt("hash"));
                                        } else if (String.class.equals(Long.class)) {
                                            string4 = (String) Long.valueOf(jSONObject11.getLong("hash"));
                                        } else if (String.class.equals(Boolean.class)) {
                                            string4 = (String) Boolean.valueOf(jSONObject11.getBoolean("hash"));
                                        } else if (String.class.equals(JSONArray.class)) {
                                            Object jSONArray9 = jSONObject11.getJSONArray("hash");
                                            if (jSONArray9 == null) {
                                                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                            }
                                            string4 = (String) jSONArray9;
                                        } else if (String.class.equals(JSONObject.class)) {
                                            Object jSONObject13 = jSONObject11.getJSONObject("hash");
                                            if (jSONObject13 == null) {
                                                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                            }
                                            string4 = (String) jSONObject13;
                                        } else {
                                            Object obj7 = jSONObject11.get("hash");
                                            if (obj7 == null) {
                                                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                            }
                                            string4 = (String) obj7;
                                        }
                                        qlVar2.k = string4;
                                        arrayList.add(qlVar2);
                                        str4 = str3;
                                    } catch (JSONException e3) {
                                        e = e3;
                                        str4 = str3;
                                        Log.e(str4, "Could not read launch asset from manifest", e);
                                    }
                                } catch (JSONException e4) {
                                    e = e4;
                                    str11 = "fileExtension";
                                }
                            } catch (JSONException e5) {
                                e = e5;
                                i02Var = i02Var2;
                                str4 = str3;
                                Log.e(str4, "Could not read launch asset from manifest", e);
                                jSONArray2 = i02Var.g;
                                if (jSONArray2 != null) {
                                    length = jSONArray2.length();
                                    str5 = str4;
                                    i3 = 0;
                                    arrayList = arrayList;
                                    while (i3 < length) {
                                        try {
                                            jSONObject5 = jSONArray2.getJSONObject(i3);
                                            jSONArray3 = jSONArray2;
                                            try {
                                                i4 = i3;
                                                try {
                                                    r21 = arrayList;
                                                    i5 = length;
                                                    str6 = str11;
                                                    try {
                                                        qlVar = new ql(jSONObject5.getString("key"), jSONObject5.getString(str6));
                                                        qlVar.d = Uri.parse(jSONObject5.getString("url"));
                                                        qlVar.f = (JSONObject) ((Map) z47Var.getValue()).get(jSONObject5.getString("key"));
                                                        try {
                                                            if (!jSONObject5.has("embeddedAssetFilename")) {
                                                                string = null;
                                                            } else if (String.class.equals(String.class)) {
                                                                string = jSONObject5.getString("embeddedAssetFilename");
                                                                if (string != null) {
                                                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                                                }
                                                            } else if (String.class.equals(Double.class)) {
                                                                string = (String) Double.valueOf(jSONObject5.getDouble("embeddedAssetFilename"));
                                                            } else if (String.class.equals(Integer.class)) {
                                                                string = (String) Integer.valueOf(jSONObject5.getInt("embeddedAssetFilename"));
                                                            } else if (String.class.equals(Long.class)) {
                                                                string = (String) Long.valueOf(jSONObject5.getLong("embeddedAssetFilename"));
                                                            } else if (String.class.equals(Boolean.class)) {
                                                                string = (String) Boolean.valueOf(jSONObject5.getBoolean("embeddedAssetFilename"));
                                                            } else if (String.class.equals(JSONArray.class)) {
                                                                jSONArray4 = jSONObject5.getJSONArray("embeddedAssetFilename");
                                                                if (jSONArray4 != null) {
                                                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                                                }
                                                                string = (String) jSONArray4;
                                                            } else if (String.class.equals(JSONObject.class)) {
                                                                jSONObject6 = jSONObject5.getJSONObject("embeddedAssetFilename");
                                                                if (jSONObject6 != null) {
                                                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                                                }
                                                                string = (String) jSONObject6;
                                                            } else {
                                                                obj = jSONObject5.get("embeddedAssetFilename");
                                                                if (obj != null) {
                                                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                                                }
                                                                string = (String) obj;
                                                            }
                                                            qlVar.n = string;
                                                            if (!jSONObject5.has("hash")) {
                                                                string2 = null;
                                                            } else if (String.class.equals(String.class)) {
                                                                string2 = jSONObject5.getString("hash");
                                                                if (string2 != null) {
                                                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                                                }
                                                            } else if (String.class.equals(Double.class)) {
                                                                string2 = (String) Double.valueOf(jSONObject5.getDouble("hash"));
                                                            } else if (String.class.equals(Integer.class)) {
                                                                string2 = (String) Integer.valueOf(jSONObject5.getInt("hash"));
                                                            } else if (String.class.equals(Long.class)) {
                                                                string2 = (String) Long.valueOf(jSONObject5.getLong("hash"));
                                                            } else if (String.class.equals(Boolean.class)) {
                                                                string2 = (String) Boolean.valueOf(jSONObject5.getBoolean("hash"));
                                                            } else if (String.class.equals(JSONArray.class)) {
                                                                jSONArray5 = jSONObject5.getJSONArray("hash");
                                                                if (jSONArray5 != null) {
                                                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                                                }
                                                                string2 = (String) jSONArray5;
                                                            } else if (String.class.equals(JSONObject.class)) {
                                                                jSONObject7 = jSONObject5.getJSONObject("hash");
                                                                if (jSONObject7 != null) {
                                                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                                                }
                                                                string2 = (String) jSONObject7;
                                                            } else {
                                                                obj2 = jSONObject5.get("hash");
                                                                if (obj2 != null) {
                                                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                                                }
                                                                string2 = (String) obj2;
                                                            }
                                                            qlVar.k = string2;
                                                            r1 = r21;
                                                            r1.add(qlVar);
                                                            str7 = str5;
                                                        } catch (JSONException e12) {
                                                            e2 = e12;
                                                            r1 = "embeddedAssetFilename";
                                                            str7 = str5;
                                                            Log.e(str7, "Could not read asset from manifest", e2);
                                                        }
                                                    } catch (JSONException e13) {
                                                        e2 = e13;
                                                        r1 = r21;
                                                    }
                                                } catch (JSONException e14) {
                                                    e2 = e14;
                                                    i5 = length;
                                                    str6 = str11;
                                                    r1 = arrayList;
                                                    str7 = str5;
                                                    Log.e(str7, "Could not read asset from manifest", e2);
                                                    str5 = str7;
                                                    str11 = str6;
                                                    jSONArray2 = jSONArray3;
                                                    length = i5;
                                                    i3 = i4 + 1;
                                                    arrayList = r1;
                                                }
                                            } catch (JSONException e15) {
                                                e2 = e15;
                                                i4 = i3;
                                                i5 = length;
                                                str6 = str11;
                                                r1 = arrayList;
                                                str7 = str5;
                                                Log.e(str7, "Could not read asset from manifest", e2);
                                                str5 = str7;
                                                str11 = str6;
                                                jSONArray2 = jSONArray3;
                                                length = i5;
                                                i3 = i4 + 1;
                                                arrayList = r1;
                                            }
                                        } catch (JSONException e16) {
                                            e2 = e16;
                                            jSONArray3 = jSONArray2;
                                        }
                                        str5 = str7;
                                        str11 = str6;
                                        jSONArray2 = jSONArray3;
                                        length = i5;
                                        i3 = i4 + 1;
                                        arrayList = r1;
                                    }
                                }
                                return arrayList;
                            }
                        } catch (JSONException e11) {
                            e = e11;
                            str3 = str10;
                        }
                        jSONArray2 = i02Var.g;
                        if (jSONArray2 != null && jSONArray2.length() > 0) {
                            length = jSONArray2.length();
                            str5 = str4;
                            i3 = 0;
                            arrayList = arrayList;
                            while (i3 < length) {
                                try {
                                    jSONObject5 = jSONArray2.getJSONObject(i3);
                                    jSONArray3 = jSONArray2;
                                    try {
                                        i4 = i3;
                                        try {
                                            r21 = arrayList;
                                            i5 = length;
                                            str6 = str11;
                                            try {
                                                qlVar = new ql(jSONObject5.getString("key"), jSONObject5.getString(str6));
                                                qlVar.d = Uri.parse(jSONObject5.getString("url"));
                                                qlVar.f = (JSONObject) ((Map) z47Var.getValue()).get(jSONObject5.getString("key"));
                                                try {
                                                    if (!jSONObject5.has("embeddedAssetFilename")) {
                                                        string = null;
                                                    } else if (String.class.equals(String.class)) {
                                                        string = jSONObject5.getString("embeddedAssetFilename");
                                                        if (string != null) {
                                                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                                        }
                                                    } else if (String.class.equals(Double.class)) {
                                                        string = (String) Double.valueOf(jSONObject5.getDouble("embeddedAssetFilename"));
                                                    } else if (String.class.equals(Integer.class)) {
                                                        string = (String) Integer.valueOf(jSONObject5.getInt("embeddedAssetFilename"));
                                                    } else if (String.class.equals(Long.class)) {
                                                        string = (String) Long.valueOf(jSONObject5.getLong("embeddedAssetFilename"));
                                                    } else if (String.class.equals(Boolean.class)) {
                                                        string = (String) Boolean.valueOf(jSONObject5.getBoolean("embeddedAssetFilename"));
                                                    } else if (String.class.equals(JSONArray.class)) {
                                                        jSONArray4 = jSONObject5.getJSONArray("embeddedAssetFilename");
                                                        if (jSONArray4 != null) {
                                                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                                        }
                                                        string = (String) jSONArray4;
                                                    } else if (String.class.equals(JSONObject.class)) {
                                                        jSONObject6 = jSONObject5.getJSONObject("embeddedAssetFilename");
                                                        if (jSONObject6 != null) {
                                                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                                        }
                                                        string = (String) jSONObject6;
                                                    } else {
                                                        obj = jSONObject5.get("embeddedAssetFilename");
                                                        if (obj != null) {
                                                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                                        }
                                                        string = (String) obj;
                                                    }
                                                    qlVar.n = string;
                                                    if (!jSONObject5.has("hash")) {
                                                        string2 = null;
                                                    } else if (String.class.equals(String.class)) {
                                                        string2 = jSONObject5.getString("hash");
                                                        if (string2 != null) {
                                                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                                        }
                                                    } else if (String.class.equals(Double.class)) {
                                                        string2 = (String) Double.valueOf(jSONObject5.getDouble("hash"));
                                                    } else if (String.class.equals(Integer.class)) {
                                                        string2 = (String) Integer.valueOf(jSONObject5.getInt("hash"));
                                                    } else if (String.class.equals(Long.class)) {
                                                        string2 = (String) Long.valueOf(jSONObject5.getLong("hash"));
                                                    } else if (String.class.equals(Boolean.class)) {
                                                        string2 = (String) Boolean.valueOf(jSONObject5.getBoolean("hash"));
                                                    } else if (String.class.equals(JSONArray.class)) {
                                                        jSONArray5 = jSONObject5.getJSONArray("hash");
                                                        if (jSONArray5 != null) {
                                                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                                        }
                                                        string2 = (String) jSONArray5;
                                                    } else if (String.class.equals(JSONObject.class)) {
                                                        jSONObject7 = jSONObject5.getJSONObject("hash");
                                                        if (jSONObject7 != null) {
                                                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                                        }
                                                        string2 = (String) jSONObject7;
                                                    } else {
                                                        obj2 = jSONObject5.get("hash");
                                                        if (obj2 != null) {
                                                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                                        }
                                                        string2 = (String) obj2;
                                                    }
                                                    qlVar.k = string2;
                                                    r1 = r21;
                                                    r1.add(qlVar);
                                                    str7 = str5;
                                                } catch (JSONException e17) {
                                                    e2 = e17;
                                                    r1 = "embeddedAssetFilename";
                                                    str7 = str5;
                                                    Log.e(str7, "Could not read asset from manifest", e2);
                                                }
                                            } catch (JSONException e18) {
                                                e2 = e18;
                                                r1 = r21;
                                            }
                                        } catch (JSONException e19) {
                                            e2 = e19;
                                            i5 = length;
                                            str6 = str11;
                                            r1 = arrayList;
                                            str7 = str5;
                                            Log.e(str7, "Could not read asset from manifest", e2);
                                            str5 = str7;
                                            str11 = str6;
                                            jSONArray2 = jSONArray3;
                                            length = i5;
                                            i3 = i4 + 1;
                                            arrayList = r1;
                                        }
                                    } catch (JSONException e110) {
                                        e2 = e110;
                                        i4 = i3;
                                        i5 = length;
                                        str6 = str11;
                                        r1 = arrayList;
                                        str7 = str5;
                                        Log.e(str7, "Could not read asset from manifest", e2);
                                        str5 = str7;
                                        str11 = str6;
                                        jSONArray2 = jSONArray3;
                                        length = i5;
                                        i3 = i4 + 1;
                                        arrayList = r1;
                                    }
                                } catch (JSONException e111) {
                                    e2 = e111;
                                    jSONArray3 = jSONArray2;
                                }
                                str5 = str7;
                                str11 = str6;
                                jSONArray2 = jSONArray3;
                                length = i5;
                                i3 = i4 + 1;
                                arrayList = r1;
                            }
                        }
                        return arrayList;
                    default:
                        JSONObject jSONObjectJ1 = i02Var2.a.j1();
                        if (jSONObjectJ1 == null || !jSONObjectJ1.has("expoGo")) {
                            jSONObject8 = null;
                        } else if (JSONObject.class.equals(String.class)) {
                            Object string8 = jSONObjectJ1.getString("expoGo");
                            if (string8 == null) {
                                of7.p("null cannot be cast to non-null type org.json.JSONObject");
                                return null;
                            }
                            jSONObject8 = (JSONObject) string8;
                        } else if (JSONObject.class.equals(Double.class)) {
                            jSONObject8 = (JSONObject) Double.valueOf(jSONObjectJ1.getDouble("expoGo"));
                        } else if (JSONObject.class.equals(Integer.class)) {
                            jSONObject8 = (JSONObject) Integer.valueOf(jSONObjectJ1.getInt("expoGo"));
                        } else if (JSONObject.class.equals(Long.class)) {
                            jSONObject8 = (JSONObject) Long.valueOf(jSONObjectJ1.getLong("expoGo"));
                        } else if (JSONObject.class.equals(Boolean.class)) {
                            jSONObject8 = (JSONObject) Boolean.valueOf(jSONObjectJ1.getBoolean("expoGo"));
                        } else if (JSONObject.class.equals(JSONArray.class)) {
                            Object jSONArray10 = jSONObjectJ1.getJSONArray("expoGo");
                            if (jSONArray10 == null) {
                                of7.p("null cannot be cast to non-null type org.json.JSONObject");
                                return null;
                            }
                            jSONObject8 = (JSONObject) jSONArray10;
                        } else if (JSONObject.class.equals(JSONObject.class)) {
                            jSONObject8 = jSONObjectJ1.getJSONObject("expoGo");
                            if (jSONObject8 == null) {
                                of7.p("null cannot be cast to non-null type org.json.JSONObject");
                                return null;
                            }
                        } else {
                            Object obj8 = jSONObjectJ1.get("expoGo");
                            if (obj8 == null) {
                                of7.p("null cannot be cast to non-null type org.json.JSONObject");
                                return null;
                            }
                            jSONObject8 = (JSONObject) obj8;
                        }
                        if (jSONObject8 == null) {
                            z = false;
                        } else {
                            try {
                                if (jSONObject8.has("developer")) {
                                    if (!jSONObject8.has("packagerOpts")) {
                                        jSONObject9 = null;
                                    } else if (JSONObject.class.equals(String.class)) {
                                        Object string9 = jSONObject8.getString("packagerOpts");
                                        if (string9 == null) {
                                            throw new NullPointerException("null cannot be cast to non-null type org.json.JSONObject");
                                        }
                                        jSONObject9 = (JSONObject) string9;
                                    } else if (JSONObject.class.equals(Double.class)) {
                                        jSONObject9 = (JSONObject) Double.valueOf(jSONObject8.getDouble("packagerOpts"));
                                    } else if (JSONObject.class.equals(Integer.class)) {
                                        jSONObject9 = (JSONObject) Integer.valueOf(jSONObject8.getInt("packagerOpts"));
                                    } else if (JSONObject.class.equals(Long.class)) {
                                        jSONObject9 = (JSONObject) Long.valueOf(jSONObject8.getLong("packagerOpts"));
                                    } else if (JSONObject.class.equals(Boolean.class)) {
                                        jSONObject9 = (JSONObject) Boolean.valueOf(jSONObject8.getBoolean("packagerOpts"));
                                    } else if (JSONObject.class.equals(JSONArray.class)) {
                                        Object jSONArray11 = jSONObject8.getJSONArray("packagerOpts");
                                        if (jSONArray11 == null) {
                                            throw new NullPointerException("null cannot be cast to non-null type org.json.JSONObject");
                                        }
                                        jSONObject9 = (JSONObject) jSONArray11;
                                    } else if (JSONObject.class.equals(JSONObject.class)) {
                                        jSONObject9 = jSONObject8.getJSONObject("packagerOpts");
                                        if (jSONObject9 == null) {
                                            throw new NullPointerException("null cannot be cast to non-null type org.json.JSONObject");
                                        }
                                    } else {
                                        Object obj9 = jSONObject8.get("packagerOpts");
                                        if (obj9 == null) {
                                            throw new NullPointerException("null cannot be cast to non-null type org.json.JSONObject");
                                        }
                                        jSONObject9 = (JSONObject) obj9;
                                    }
                                    if (jSONObject9 == null) {
                                        zBooleanValue = false;
                                    } else {
                                        if (jSONObject9.has("dev")) {
                                            if (Boolean.class.equals(String.class)) {
                                                Object string10 = jSONObject9.getString("dev");
                                                if (string10 == null) {
                                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                                                }
                                                boolValueOf = (Boolean) string10;
                                            } else if (Boolean.class.equals(Double.class)) {
                                                boolValueOf = (Boolean) Double.valueOf(jSONObject9.getDouble("dev"));
                                            } else if (Boolean.class.equals(Integer.class)) {
                                                boolValueOf = (Boolean) Integer.valueOf(jSONObject9.getInt("dev"));
                                            } else if (Boolean.class.equals(Long.class)) {
                                                boolValueOf = (Boolean) Long.valueOf(jSONObject9.getLong("dev"));
                                            } else if (Boolean.class.equals(Boolean.class)) {
                                                boolValueOf = Boolean.valueOf(jSONObject9.getBoolean("dev"));
                                            } else if (Boolean.class.equals(JSONArray.class)) {
                                                Object jSONArray12 = jSONObject9.getJSONArray("dev");
                                                if (jSONArray12 == null) {
                                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                                                }
                                                boolValueOf = (Boolean) jSONArray12;
                                            } else if (Boolean.class.equals(JSONObject.class)) {
                                                Object jSONObject14 = jSONObject9.getJSONObject("dev");
                                                if (jSONObject14 == null) {
                                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                                                }
                                                boolValueOf = (Boolean) jSONObject14;
                                            } else {
                                                Object obj10 = jSONObject9.get("dev");
                                                if (obj10 == null) {
                                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                                                }
                                                boolValueOf = (Boolean) obj10;
                                            }
                                            bool = boolValueOf;
                                        } else {
                                            bool = null;
                                        }
                                        if (bool != null) {
                                            zBooleanValue = bool.booleanValue();
                                        } else {
                                            zBooleanValue = false;
                                        }
                                    }
                                    if (zBooleanValue) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                } else {
                                    z = false;
                                }
                            } catch (JSONException unused) {
                            }
                        }
                        return Boolean.valueOf(z);
                }
            }
        });
        final int i3 = 2;
        this.m = new z47(new pj2(this) { // from class: h02
            public final /* synthetic */ i02 y;

            {
                this.y = this;
            }

            /* JADX WARN: Code duplicated, block: B:133:0x0201 */
            /* JADX WARN: Code duplicated, block: B:138:0x020c */
            /* JADX WARN: Code duplicated, block: B:255:0x040b */
            /* JADX WARN: Code duplicated, block: B:256:0x040e */
            /* JADX WARN: Code duplicated, block: B:258:0x0414 */
            /* JADX WARN: Code duplicated, block: B:260:0x041a */
            /* JADX WARN: Code duplicated, block: B:265:0x0427 */
            /* JADX WARN: Code duplicated, block: B:267:0x042d */
            /* JADX WARN: Code duplicated, block: B:268:0x0438 */
            /* JADX WARN: Code duplicated, block: B:270:0x043e */
            /* JADX WARN: Code duplicated, block: B:271:0x0449 */
            /* JADX WARN: Code duplicated, block: B:273:0x044f */
            /* JADX WARN: Code duplicated, block: B:274:0x045a */
            /* JADX WARN: Code duplicated, block: B:276:0x0460 */
            /* JADX WARN: Code duplicated, block: B:277:0x046b */
            /* JADX WARN: Code duplicated, block: B:279:0x0471 */
            /* JADX WARN: Code duplicated, block: B:281:0x0477 */
            /* JADX WARN: Code duplicated, block: B:284:0x0480 */
            /* JADX WARN: Code duplicated, block: B:286:0x0486 */
            /* JADX WARN: Code duplicated, block: B:288:0x048c */
            /* JADX WARN: Code duplicated, block: B:291:0x0495 */
            /* JADX WARN: Code duplicated, block: B:293:0x049b */
            /* JADX WARN: Code duplicated, block: B:296:0x04a5 */
            /* JADX WARN: Code duplicated, block: B:297:0x04a8 */
            /* JADX WARN: Code duplicated, block: B:299:0x04ae */
            /* JADX WARN: Code duplicated, block: B:301:0x04b4 */
            /* JADX WARN: Code duplicated, block: B:304:0x04bc */
            /* JADX WARN: Code duplicated, block: B:306:0x04c2 */
            /* JADX WARN: Code duplicated, block: B:307:0x04cd */
            /* JADX WARN: Code duplicated, block: B:309:0x04d3 */
            /* JADX WARN: Code duplicated, block: B:310:0x04de */
            /* JADX WARN: Code duplicated, block: B:312:0x04e4 */
            /* JADX WARN: Code duplicated, block: B:313:0x04ef */
            /* JADX WARN: Code duplicated, block: B:315:0x04f5 */
            /* JADX WARN: Code duplicated, block: B:316:0x0500 */
            /* JADX WARN: Code duplicated, block: B:318:0x0506 */
            /* JADX WARN: Code duplicated, block: B:320:0x050c */
            /* JADX WARN: Code duplicated, block: B:323:0x0515 */
            /* JADX WARN: Code duplicated, block: B:325:0x051b */
            /* JADX WARN: Code duplicated, block: B:327:0x0521 */
            /* JADX WARN: Code duplicated, block: B:330:0x052a */
            /* JADX WARN: Code duplicated, block: B:332:0x0530 */
            /* JADX WARN: Code duplicated, block: B:446:0x03cc */
            /* JADX WARN: Code duplicated, block: B:454:0x041c */
            /* JADX WARN: Code duplicated, block: B:455:0x047a */
            /* JADX WARN: Code duplicated, block: B:456:0x048f */
            /* JADX WARN: Code duplicated, block: B:457:0x0546 */
            /* JADX WARN: Code duplicated, block: B:458:0x04b6 */
            /* JADX WARN: Code duplicated, block: B:459:0x050f */
            /* JADX WARN: Code duplicated, block: B:460:0x0524 */
            /* JADX WARN: Code duplicated, block: B:461:0x053e */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r1v10 */
            /* JADX WARN: Type inference failed for: r1v11 */
            /* JADX WARN: Type inference failed for: r1v12 */
            /* JADX WARN: Type inference failed for: r1v49, types: [java.util.ArrayList] */
            /* JADX WARN: Type inference failed for: r1v53 */
            /* JADX WARN: Type inference failed for: r1v54 */
            /* JADX WARN: Type inference failed for: r1v55 */
            /* JADX WARN: Type inference failed for: r1v56 */
            /* JADX WARN: Type inference failed for: r1v7, types: [java.util.ArrayList] */
            /* JADX WARN: Type inference failed for: r1v8, types: [java.lang.Object] */
            /* JADX WARN: Type inference failed for: r1v9 */
            /* JADX WARN: Type inference failed for: r21v0 */
            public final Object invoke() throws JSONException {
                JSONObject jSONObject3;
                JSONObject jSONObject4;
                JSONException e;
                String str3;
                i02 i02Var;
                String str4;
                JSONArray jSONArray2;
                int length;
                String str5;
                int i4;
                JSONException e2;
                JSONArray jSONArray3;
                int i5;
                int i6;
                String str6;
                ?? r1;
                String str7;
                JSONObject jSONObject5;
                ql qlVar;
                ?? r21;
                Object obj;
                String string;
                Object jSONObject6;
                Object jSONArray4;
                Object obj2;
                String string2;
                Object jSONObject7;
                Object jSONArray5;
                String string3;
                String str8;
                String string4;
                JSONObject jSONObject8;
                JSONObject jSONObject9;
                boolean zBooleanValue;
                boolean z;
                Boolean boolValueOf;
                Boolean bool;
                int i7 = i3;
                i02 i02Var2 = this.y;
                switch (i7) {
                    case NotificationsService.SUCCESS_CODE /* 0 */:
                        rn7 rn7Var = new rn7(i02Var2.b, i02Var2.d, i02Var2.e, i02Var2.c, (JSONObject) ((ko8) i02Var2.a).y, i02Var2.i, i02Var2.j);
                        if (i02Var2.c()) {
                            rn7Var.i = vn7.A;
                        }
                        return rn7Var;
                    case NotificationsService.ERROR_CODE /* 1 */:
                        JSONObject jSONObject10 = i02Var2.h;
                        if (jSONObject10 == null) {
                            jSONObject10 = new JSONObject();
                        }
                        if (jSONObject10.has("assetRequestHeaders")) {
                            if (JSONObject.class.equals(String.class)) {
                                Object string5 = jSONObject10.getString("assetRequestHeaders");
                                if (string5 != null) {
                                    jSONObject3 = (JSONObject) string5;
                                } else {
                                    of7.p("null cannot be cast to non-null type org.json.JSONObject");
                                }
                            } else if (JSONObject.class.equals(Double.class)) {
                                jSONObject3 = (JSONObject) Double.valueOf(jSONObject10.getDouble("assetRequestHeaders"));
                            } else if (JSONObject.class.equals(Integer.class)) {
                                jSONObject3 = (JSONObject) Integer.valueOf(jSONObject10.getInt("assetRequestHeaders"));
                            } else if (JSONObject.class.equals(Long.class)) {
                                jSONObject3 = (JSONObject) Long.valueOf(jSONObject10.getLong("assetRequestHeaders"));
                            } else if (JSONObject.class.equals(Boolean.class)) {
                                jSONObject3 = (JSONObject) Boolean.valueOf(jSONObject10.getBoolean("assetRequestHeaders"));
                            } else if (JSONObject.class.equals(JSONArray.class)) {
                                Object jSONArray6 = jSONObject10.getJSONArray("assetRequestHeaders");
                                if (jSONArray6 != null) {
                                    jSONObject3 = (JSONObject) jSONArray6;
                                } else {
                                    of7.p("null cannot be cast to non-null type org.json.JSONObject");
                                }
                            } else if (JSONObject.class.equals(JSONObject.class)) {
                                jSONObject3 = jSONObject10.getJSONObject("assetRequestHeaders");
                                if (jSONObject3 == null) {
                                    of7.p("null cannot be cast to non-null type org.json.JSONObject");
                                }
                            } else {
                                Object obj3 = jSONObject10.get("assetRequestHeaders");
                                if (obj3 != null) {
                                    jSONObject3 = (JSONObject) obj3;
                                } else {
                                    of7.p("null cannot be cast to non-null type org.json.JSONObject");
                                }
                            }
                            return null;
                        }
                        jSONObject3 = null;
                        if (jSONObject3 == null) {
                            return er1.x;
                        }
                        Iterator<String> itKeys = jSONObject3.keys();
                        itKeys.getClass();
                        dj6 dj6VarN = ij6.N(itKeys);
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        for (Object obj4 : (rq0) dj6VarN) {
                            String str9 = (String) obj4;
                            if (JSONObject.class.equals(String.class)) {
                                Object string6 = jSONObject3.getString(str9);
                                if (string6 == null) {
                                    of7.p("null cannot be cast to non-null type org.json.JSONObject");
                                    return null;
                                }
                                jSONObject4 = (JSONObject) string6;
                                linkedHashMap.put(obj4, jSONObject4);
                            } else {
                                if (JSONObject.class.equals(Double.class)) {
                                    jSONObject4 = (JSONObject) Double.valueOf(jSONObject3.getDouble(str9));
                                } else if (JSONObject.class.equals(Integer.class)) {
                                    jSONObject4 = (JSONObject) Integer.valueOf(jSONObject3.getInt(str9));
                                } else if (JSONObject.class.equals(Long.class)) {
                                    jSONObject4 = (JSONObject) Long.valueOf(jSONObject3.getLong(str9));
                                } else if (JSONObject.class.equals(Boolean.class)) {
                                    jSONObject4 = (JSONObject) Boolean.valueOf(jSONObject3.getBoolean(str9));
                                } else if (JSONObject.class.equals(JSONArray.class)) {
                                    Object jSONArray7 = jSONObject3.getJSONArray(str9);
                                    if (jSONArray7 == null) {
                                        of7.p("null cannot be cast to non-null type org.json.JSONObject");
                                        return null;
                                    }
                                    jSONObject4 = (JSONObject) jSONArray7;
                                } else if (JSONObject.class.equals(JSONObject.class)) {
                                    jSONObject4 = jSONObject3.getJSONObject(str9);
                                    if (jSONObject4 == null) {
                                        of7.p("null cannot be cast to non-null type org.json.JSONObject");
                                        return null;
                                    }
                                } else {
                                    Object obj5 = jSONObject3.get(str9);
                                    if (obj5 == null) {
                                        of7.p("null cannot be cast to non-null type org.json.JSONObject");
                                        return null;
                                    }
                                    jSONObject4 = (JSONObject) obj5;
                                }
                                linkedHashMap.put(obj4, jSONObject4);
                            }
                        }
                        return linkedHashMap;
                    case 2:
                        z47 z47Var = i02Var2.l;
                        String str10 = i02.o;
                        String str11 = "fileExtension";
                        ?? arrayList = new ArrayList();
                        try {
                            str3 = str10;
                            try {
                                JSONObject jSONObject11 = i02Var2.f;
                                i02Var = i02Var2;
                                try {
                                    String string7 = jSONObject11.getString("key");
                                    try {
                                        if (jSONObject11.has("fileExtension")) {
                                            if (String.class.equals(String.class)) {
                                                string3 = jSONObject11.getString("fileExtension");
                                                if (string3 == null) {
                                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                                }
                                            } else if (String.class.equals(Double.class)) {
                                                string3 = (String) Double.valueOf(jSONObject11.getDouble("fileExtension"));
                                            } else if (String.class.equals(Integer.class)) {
                                                string3 = (String) Integer.valueOf(jSONObject11.getInt("fileExtension"));
                                            } else if (String.class.equals(Long.class)) {
                                                string3 = (String) Long.valueOf(jSONObject11.getLong("fileExtension"));
                                            } else if (String.class.equals(Boolean.class)) {
                                                string3 = (String) Boolean.valueOf(jSONObject11.getBoolean("fileExtension"));
                                            } else if (String.class.equals(JSONArray.class)) {
                                                Object jSONArray8 = jSONObject11.getJSONArray("fileExtension");
                                                if (jSONArray8 == null) {
                                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                                }
                                                string3 = (String) jSONArray8;
                                            } else if (String.class.equals(JSONObject.class)) {
                                                Object jSONObject12 = jSONObject11.getJSONObject("fileExtension");
                                                if (jSONObject12 == null) {
                                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                                }
                                                string3 = (String) jSONObject12;
                                            } else {
                                                Object obj6 = jSONObject11.get("fileExtension");
                                                if (obj6 == null) {
                                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                                }
                                                string3 = (String) obj6;
                                            }
                                            str8 = string3;
                                        } else {
                                            str8 = null;
                                        }
                                        ql qlVar2 = new ql(string7, str8);
                                        qlVar2.d = Uri.parse(jSONObject11.getString("url"));
                                        qlVar2.f = (JSONObject) ((Map) z47Var.getValue()).get(jSONObject11.getString("key"));
                                        qlVar2.m = true;
                                        qlVar2.n = "app.bundle";
                                        if (!jSONObject11.has("hash")) {
                                            string4 = null;
                                        } else if (String.class.equals(String.class)) {
                                            string4 = jSONObject11.getString("hash");
                                            if (string4 == null) {
                                                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                            }
                                        } else if (String.class.equals(Double.class)) {
                                            string4 = (String) Double.valueOf(jSONObject11.getDouble("hash"));
                                        } else if (String.class.equals(Integer.class)) {
                                            string4 = (String) Integer.valueOf(jSONObject11.getInt("hash"));
                                        } else if (String.class.equals(Long.class)) {
                                            string4 = (String) Long.valueOf(jSONObject11.getLong("hash"));
                                        } else if (String.class.equals(Boolean.class)) {
                                            string4 = (String) Boolean.valueOf(jSONObject11.getBoolean("hash"));
                                        } else if (String.class.equals(JSONArray.class)) {
                                            Object jSONArray9 = jSONObject11.getJSONArray("hash");
                                            if (jSONArray9 == null) {
                                                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                            }
                                            string4 = (String) jSONArray9;
                                        } else if (String.class.equals(JSONObject.class)) {
                                            Object jSONObject13 = jSONObject11.getJSONObject("hash");
                                            if (jSONObject13 == null) {
                                                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                            }
                                            string4 = (String) jSONObject13;
                                        } else {
                                            Object obj7 = jSONObject11.get("hash");
                                            if (obj7 == null) {
                                                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                            }
                                            string4 = (String) obj7;
                                        }
                                        qlVar2.k = string4;
                                        arrayList.add(qlVar2);
                                        str4 = str3;
                                    } catch (JSONException e3) {
                                        e = e3;
                                        str4 = str3;
                                        Log.e(str4, "Could not read launch asset from manifest", e);
                                    }
                                } catch (JSONException e4) {
                                    e = e4;
                                    str11 = "fileExtension";
                                }
                            } catch (JSONException e5) {
                                e = e5;
                                i02Var = i02Var2;
                                str4 = str3;
                                Log.e(str4, "Could not read launch asset from manifest", e);
                                jSONArray2 = i02Var.g;
                                if (jSONArray2 != null) {
                                    length = jSONArray2.length();
                                    str5 = str4;
                                    i4 = 0;
                                    arrayList = arrayList;
                                    while (i4 < length) {
                                        try {
                                            jSONObject5 = jSONArray2.getJSONObject(i4);
                                            jSONArray3 = jSONArray2;
                                            try {
                                                i5 = i4;
                                                try {
                                                    r21 = arrayList;
                                                    i6 = length;
                                                    str6 = str11;
                                                    try {
                                                        qlVar = new ql(jSONObject5.getString("key"), jSONObject5.getString(str6));
                                                        qlVar.d = Uri.parse(jSONObject5.getString("url"));
                                                        qlVar.f = (JSONObject) ((Map) z47Var.getValue()).get(jSONObject5.getString("key"));
                                                        try {
                                                            if (!jSONObject5.has("embeddedAssetFilename")) {
                                                                string = null;
                                                            } else if (String.class.equals(String.class)) {
                                                                string = jSONObject5.getString("embeddedAssetFilename");
                                                                if (string != null) {
                                                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                                                }
                                                            } else if (String.class.equals(Double.class)) {
                                                                string = (String) Double.valueOf(jSONObject5.getDouble("embeddedAssetFilename"));
                                                            } else if (String.class.equals(Integer.class)) {
                                                                string = (String) Integer.valueOf(jSONObject5.getInt("embeddedAssetFilename"));
                                                            } else if (String.class.equals(Long.class)) {
                                                                string = (String) Long.valueOf(jSONObject5.getLong("embeddedAssetFilename"));
                                                            } else if (String.class.equals(Boolean.class)) {
                                                                string = (String) Boolean.valueOf(jSONObject5.getBoolean("embeddedAssetFilename"));
                                                            } else if (String.class.equals(JSONArray.class)) {
                                                                jSONArray4 = jSONObject5.getJSONArray("embeddedAssetFilename");
                                                                if (jSONArray4 != null) {
                                                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                                                }
                                                                string = (String) jSONArray4;
                                                            } else if (String.class.equals(JSONObject.class)) {
                                                                jSONObject6 = jSONObject5.getJSONObject("embeddedAssetFilename");
                                                                if (jSONObject6 != null) {
                                                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                                                }
                                                                string = (String) jSONObject6;
                                                            } else {
                                                                obj = jSONObject5.get("embeddedAssetFilename");
                                                                if (obj != null) {
                                                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                                                }
                                                                string = (String) obj;
                                                            }
                                                            qlVar.n = string;
                                                            if (!jSONObject5.has("hash")) {
                                                                string2 = null;
                                                            } else if (String.class.equals(String.class)) {
                                                                string2 = jSONObject5.getString("hash");
                                                                if (string2 != null) {
                                                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                                                }
                                                            } else if (String.class.equals(Double.class)) {
                                                                string2 = (String) Double.valueOf(jSONObject5.getDouble("hash"));
                                                            } else if (String.class.equals(Integer.class)) {
                                                                string2 = (String) Integer.valueOf(jSONObject5.getInt("hash"));
                                                            } else if (String.class.equals(Long.class)) {
                                                                string2 = (String) Long.valueOf(jSONObject5.getLong("hash"));
                                                            } else if (String.class.equals(Boolean.class)) {
                                                                string2 = (String) Boolean.valueOf(jSONObject5.getBoolean("hash"));
                                                            } else if (String.class.equals(JSONArray.class)) {
                                                                jSONArray5 = jSONObject5.getJSONArray("hash");
                                                                if (jSONArray5 != null) {
                                                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                                                }
                                                                string2 = (String) jSONArray5;
                                                            } else if (String.class.equals(JSONObject.class)) {
                                                                jSONObject7 = jSONObject5.getJSONObject("hash");
                                                                if (jSONObject7 != null) {
                                                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                                                }
                                                                string2 = (String) jSONObject7;
                                                            } else {
                                                                obj2 = jSONObject5.get("hash");
                                                                if (obj2 != null) {
                                                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                                                }
                                                                string2 = (String) obj2;
                                                            }
                                                            qlVar.k = string2;
                                                            r1 = r21;
                                                            r1.add(qlVar);
                                                            str7 = str5;
                                                        } catch (JSONException e17) {
                                                            e2 = e17;
                                                            r1 = "embeddedAssetFilename";
                                                            str7 = str5;
                                                            Log.e(str7, "Could not read asset from manifest", e2);
                                                        }
                                                    } catch (JSONException e18) {
                                                        e2 = e18;
                                                        r1 = r21;
                                                    }
                                                } catch (JSONException e19) {
                                                    e2 = e19;
                                                    i6 = length;
                                                    str6 = str11;
                                                    r1 = arrayList;
                                                    str7 = str5;
                                                    Log.e(str7, "Could not read asset from manifest", e2);
                                                    str5 = str7;
                                                    str11 = str6;
                                                    jSONArray2 = jSONArray3;
                                                    length = i6;
                                                    i4 = i5 + 1;
                                                    arrayList = r1;
                                                }
                                            } catch (JSONException e110) {
                                                e2 = e110;
                                                i5 = i4;
                                                i6 = length;
                                                str6 = str11;
                                                r1 = arrayList;
                                                str7 = str5;
                                                Log.e(str7, "Could not read asset from manifest", e2);
                                                str5 = str7;
                                                str11 = str6;
                                                jSONArray2 = jSONArray3;
                                                length = i6;
                                                i4 = i5 + 1;
                                                arrayList = r1;
                                            }
                                        } catch (JSONException e111) {
                                            e2 = e111;
                                            jSONArray3 = jSONArray2;
                                        }
                                        str5 = str7;
                                        str11 = str6;
                                        jSONArray2 = jSONArray3;
                                        length = i6;
                                        i4 = i5 + 1;
                                        arrayList = r1;
                                    }
                                }
                                return arrayList;
                            }
                        } catch (JSONException e11) {
                            e = e11;
                            str3 = str10;
                        }
                        jSONArray2 = i02Var.g;
                        if (jSONArray2 != null && jSONArray2.length() > 0) {
                            length = jSONArray2.length();
                            str5 = str4;
                            i4 = 0;
                            arrayList = arrayList;
                            while (i4 < length) {
                                try {
                                    jSONObject5 = jSONArray2.getJSONObject(i4);
                                    jSONArray3 = jSONArray2;
                                    try {
                                        i5 = i4;
                                        try {
                                            r21 = arrayList;
                                            i6 = length;
                                            str6 = str11;
                                            try {
                                                qlVar = new ql(jSONObject5.getString("key"), jSONObject5.getString(str6));
                                                qlVar.d = Uri.parse(jSONObject5.getString("url"));
                                                qlVar.f = (JSONObject) ((Map) z47Var.getValue()).get(jSONObject5.getString("key"));
                                                try {
                                                    if (!jSONObject5.has("embeddedAssetFilename")) {
                                                        string = null;
                                                    } else if (String.class.equals(String.class)) {
                                                        string = jSONObject5.getString("embeddedAssetFilename");
                                                        if (string != null) {
                                                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                                        }
                                                    } else if (String.class.equals(Double.class)) {
                                                        string = (String) Double.valueOf(jSONObject5.getDouble("embeddedAssetFilename"));
                                                    } else if (String.class.equals(Integer.class)) {
                                                        string = (String) Integer.valueOf(jSONObject5.getInt("embeddedAssetFilename"));
                                                    } else if (String.class.equals(Long.class)) {
                                                        string = (String) Long.valueOf(jSONObject5.getLong("embeddedAssetFilename"));
                                                    } else if (String.class.equals(Boolean.class)) {
                                                        string = (String) Boolean.valueOf(jSONObject5.getBoolean("embeddedAssetFilename"));
                                                    } else if (String.class.equals(JSONArray.class)) {
                                                        jSONArray4 = jSONObject5.getJSONArray("embeddedAssetFilename");
                                                        if (jSONArray4 != null) {
                                                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                                        }
                                                        string = (String) jSONArray4;
                                                    } else if (String.class.equals(JSONObject.class)) {
                                                        jSONObject6 = jSONObject5.getJSONObject("embeddedAssetFilename");
                                                        if (jSONObject6 != null) {
                                                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                                        }
                                                        string = (String) jSONObject6;
                                                    } else {
                                                        obj = jSONObject5.get("embeddedAssetFilename");
                                                        if (obj != null) {
                                                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                                        }
                                                        string = (String) obj;
                                                    }
                                                    qlVar.n = string;
                                                    if (!jSONObject5.has("hash")) {
                                                        string2 = null;
                                                    } else if (String.class.equals(String.class)) {
                                                        string2 = jSONObject5.getString("hash");
                                                        if (string2 != null) {
                                                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                                        }
                                                    } else if (String.class.equals(Double.class)) {
                                                        string2 = (String) Double.valueOf(jSONObject5.getDouble("hash"));
                                                    } else if (String.class.equals(Integer.class)) {
                                                        string2 = (String) Integer.valueOf(jSONObject5.getInt("hash"));
                                                    } else if (String.class.equals(Long.class)) {
                                                        string2 = (String) Long.valueOf(jSONObject5.getLong("hash"));
                                                    } else if (String.class.equals(Boolean.class)) {
                                                        string2 = (String) Boolean.valueOf(jSONObject5.getBoolean("hash"));
                                                    } else if (String.class.equals(JSONArray.class)) {
                                                        jSONArray5 = jSONObject5.getJSONArray("hash");
                                                        if (jSONArray5 != null) {
                                                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                                        }
                                                        string2 = (String) jSONArray5;
                                                    } else if (String.class.equals(JSONObject.class)) {
                                                        jSONObject7 = jSONObject5.getJSONObject("hash");
                                                        if (jSONObject7 != null) {
                                                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                                        }
                                                        string2 = (String) jSONObject7;
                                                    } else {
                                                        obj2 = jSONObject5.get("hash");
                                                        if (obj2 != null) {
                                                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                                        }
                                                        string2 = (String) obj2;
                                                    }
                                                    qlVar.k = string2;
                                                    r1 = r21;
                                                    r1.add(qlVar);
                                                    str7 = str5;
                                                } catch (JSONException e112) {
                                                    e2 = e112;
                                                    r1 = "embeddedAssetFilename";
                                                    str7 = str5;
                                                    Log.e(str7, "Could not read asset from manifest", e2);
                                                }
                                            } catch (JSONException e113) {
                                                e2 = e113;
                                                r1 = r21;
                                            }
                                        } catch (JSONException e114) {
                                            e2 = e114;
                                            i6 = length;
                                            str6 = str11;
                                            r1 = arrayList;
                                            str7 = str5;
                                            Log.e(str7, "Could not read asset from manifest", e2);
                                            str5 = str7;
                                            str11 = str6;
                                            jSONArray2 = jSONArray3;
                                            length = i6;
                                            i4 = i5 + 1;
                                            arrayList = r1;
                                        }
                                    } catch (JSONException e115) {
                                        e2 = e115;
                                        i5 = i4;
                                        i6 = length;
                                        str6 = str11;
                                        r1 = arrayList;
                                        str7 = str5;
                                        Log.e(str7, "Could not read asset from manifest", e2);
                                        str5 = str7;
                                        str11 = str6;
                                        jSONArray2 = jSONArray3;
                                        length = i6;
                                        i4 = i5 + 1;
                                        arrayList = r1;
                                    }
                                } catch (JSONException e116) {
                                    e2 = e116;
                                    jSONArray3 = jSONArray2;
                                }
                                str5 = str7;
                                str11 = str6;
                                jSONArray2 = jSONArray3;
                                length = i6;
                                i4 = i5 + 1;
                                arrayList = r1;
                            }
                        }
                        return arrayList;
                    default:
                        JSONObject jSONObjectJ1 = i02Var2.a.j1();
                        if (jSONObjectJ1 == null || !jSONObjectJ1.has("expoGo")) {
                            jSONObject8 = null;
                        } else if (JSONObject.class.equals(String.class)) {
                            Object string8 = jSONObjectJ1.getString("expoGo");
                            if (string8 == null) {
                                of7.p("null cannot be cast to non-null type org.json.JSONObject");
                                return null;
                            }
                            jSONObject8 = (JSONObject) string8;
                        } else if (JSONObject.class.equals(Double.class)) {
                            jSONObject8 = (JSONObject) Double.valueOf(jSONObjectJ1.getDouble("expoGo"));
                        } else if (JSONObject.class.equals(Integer.class)) {
                            jSONObject8 = (JSONObject) Integer.valueOf(jSONObjectJ1.getInt("expoGo"));
                        } else if (JSONObject.class.equals(Long.class)) {
                            jSONObject8 = (JSONObject) Long.valueOf(jSONObjectJ1.getLong("expoGo"));
                        } else if (JSONObject.class.equals(Boolean.class)) {
                            jSONObject8 = (JSONObject) Boolean.valueOf(jSONObjectJ1.getBoolean("expoGo"));
                        } else if (JSONObject.class.equals(JSONArray.class)) {
                            Object jSONArray10 = jSONObjectJ1.getJSONArray("expoGo");
                            if (jSONArray10 == null) {
                                of7.p("null cannot be cast to non-null type org.json.JSONObject");
                                return null;
                            }
                            jSONObject8 = (JSONObject) jSONArray10;
                        } else if (JSONObject.class.equals(JSONObject.class)) {
                            jSONObject8 = jSONObjectJ1.getJSONObject("expoGo");
                            if (jSONObject8 == null) {
                                of7.p("null cannot be cast to non-null type org.json.JSONObject");
                                return null;
                            }
                        } else {
                            Object obj8 = jSONObjectJ1.get("expoGo");
                            if (obj8 == null) {
                                of7.p("null cannot be cast to non-null type org.json.JSONObject");
                                return null;
                            }
                            jSONObject8 = (JSONObject) obj8;
                        }
                        if (jSONObject8 == null) {
                            z = false;
                        } else {
                            try {
                                if (jSONObject8.has("developer")) {
                                    if (!jSONObject8.has("packagerOpts")) {
                                        jSONObject9 = null;
                                    } else if (JSONObject.class.equals(String.class)) {
                                        Object string9 = jSONObject8.getString("packagerOpts");
                                        if (string9 == null) {
                                            throw new NullPointerException("null cannot be cast to non-null type org.json.JSONObject");
                                        }
                                        jSONObject9 = (JSONObject) string9;
                                    } else if (JSONObject.class.equals(Double.class)) {
                                        jSONObject9 = (JSONObject) Double.valueOf(jSONObject8.getDouble("packagerOpts"));
                                    } else if (JSONObject.class.equals(Integer.class)) {
                                        jSONObject9 = (JSONObject) Integer.valueOf(jSONObject8.getInt("packagerOpts"));
                                    } else if (JSONObject.class.equals(Long.class)) {
                                        jSONObject9 = (JSONObject) Long.valueOf(jSONObject8.getLong("packagerOpts"));
                                    } else if (JSONObject.class.equals(Boolean.class)) {
                                        jSONObject9 = (JSONObject) Boolean.valueOf(jSONObject8.getBoolean("packagerOpts"));
                                    } else if (JSONObject.class.equals(JSONArray.class)) {
                                        Object jSONArray11 = jSONObject8.getJSONArray("packagerOpts");
                                        if (jSONArray11 == null) {
                                            throw new NullPointerException("null cannot be cast to non-null type org.json.JSONObject");
                                        }
                                        jSONObject9 = (JSONObject) jSONArray11;
                                    } else if (JSONObject.class.equals(JSONObject.class)) {
                                        jSONObject9 = jSONObject8.getJSONObject("packagerOpts");
                                        if (jSONObject9 == null) {
                                            throw new NullPointerException("null cannot be cast to non-null type org.json.JSONObject");
                                        }
                                    } else {
                                        Object obj9 = jSONObject8.get("packagerOpts");
                                        if (obj9 == null) {
                                            throw new NullPointerException("null cannot be cast to non-null type org.json.JSONObject");
                                        }
                                        jSONObject9 = (JSONObject) obj9;
                                    }
                                    if (jSONObject9 == null) {
                                        zBooleanValue = false;
                                    } else {
                                        if (jSONObject9.has("dev")) {
                                            if (Boolean.class.equals(String.class)) {
                                                Object string10 = jSONObject9.getString("dev");
                                                if (string10 == null) {
                                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                                                }
                                                boolValueOf = (Boolean) string10;
                                            } else if (Boolean.class.equals(Double.class)) {
                                                boolValueOf = (Boolean) Double.valueOf(jSONObject9.getDouble("dev"));
                                            } else if (Boolean.class.equals(Integer.class)) {
                                                boolValueOf = (Boolean) Integer.valueOf(jSONObject9.getInt("dev"));
                                            } else if (Boolean.class.equals(Long.class)) {
                                                boolValueOf = (Boolean) Long.valueOf(jSONObject9.getLong("dev"));
                                            } else if (Boolean.class.equals(Boolean.class)) {
                                                boolValueOf = Boolean.valueOf(jSONObject9.getBoolean("dev"));
                                            } else if (Boolean.class.equals(JSONArray.class)) {
                                                Object jSONArray12 = jSONObject9.getJSONArray("dev");
                                                if (jSONArray12 == null) {
                                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                                                }
                                                boolValueOf = (Boolean) jSONArray12;
                                            } else if (Boolean.class.equals(JSONObject.class)) {
                                                Object jSONObject14 = jSONObject9.getJSONObject("dev");
                                                if (jSONObject14 == null) {
                                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                                                }
                                                boolValueOf = (Boolean) jSONObject14;
                                            } else {
                                                Object obj10 = jSONObject9.get("dev");
                                                if (obj10 == null) {
                                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                                                }
                                                boolValueOf = (Boolean) obj10;
                                            }
                                            bool = boolValueOf;
                                        } else {
                                            bool = null;
                                        }
                                        if (bool != null) {
                                            zBooleanValue = bool.booleanValue();
                                        } else {
                                            zBooleanValue = false;
                                        }
                                    }
                                    if (zBooleanValue) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                } else {
                                    z = false;
                                }
                            } catch (JSONException unused) {
                            }
                        }
                        return Boolean.valueOf(z);
                }
            }
        });
        final int i4 = 3;
        this.n = new z47(new pj2(this) { // from class: h02
            public final /* synthetic */ i02 y;

            {
                this.y = this;
            }

            /* JADX WARN: Code duplicated, block: B:133:0x0201 */
            /* JADX WARN: Code duplicated, block: B:138:0x020c */
            /* JADX WARN: Code duplicated, block: B:255:0x040b */
            /* JADX WARN: Code duplicated, block: B:256:0x040e */
            /* JADX WARN: Code duplicated, block: B:258:0x0414 */
            /* JADX WARN: Code duplicated, block: B:260:0x041a */
            /* JADX WARN: Code duplicated, block: B:265:0x0427 */
            /* JADX WARN: Code duplicated, block: B:267:0x042d */
            /* JADX WARN: Code duplicated, block: B:268:0x0438 */
            /* JADX WARN: Code duplicated, block: B:270:0x043e */
            /* JADX WARN: Code duplicated, block: B:271:0x0449 */
            /* JADX WARN: Code duplicated, block: B:273:0x044f */
            /* JADX WARN: Code duplicated, block: B:274:0x045a */
            /* JADX WARN: Code duplicated, block: B:276:0x0460 */
            /* JADX WARN: Code duplicated, block: B:277:0x046b */
            /* JADX WARN: Code duplicated, block: B:279:0x0471 */
            /* JADX WARN: Code duplicated, block: B:281:0x0477 */
            /* JADX WARN: Code duplicated, block: B:284:0x0480 */
            /* JADX WARN: Code duplicated, block: B:286:0x0486 */
            /* JADX WARN: Code duplicated, block: B:288:0x048c */
            /* JADX WARN: Code duplicated, block: B:291:0x0495 */
            /* JADX WARN: Code duplicated, block: B:293:0x049b */
            /* JADX WARN: Code duplicated, block: B:296:0x04a5 */
            /* JADX WARN: Code duplicated, block: B:297:0x04a8 */
            /* JADX WARN: Code duplicated, block: B:299:0x04ae */
            /* JADX WARN: Code duplicated, block: B:301:0x04b4 */
            /* JADX WARN: Code duplicated, block: B:304:0x04bc */
            /* JADX WARN: Code duplicated, block: B:306:0x04c2 */
            /* JADX WARN: Code duplicated, block: B:307:0x04cd */
            /* JADX WARN: Code duplicated, block: B:309:0x04d3 */
            /* JADX WARN: Code duplicated, block: B:310:0x04de */
            /* JADX WARN: Code duplicated, block: B:312:0x04e4 */
            /* JADX WARN: Code duplicated, block: B:313:0x04ef */
            /* JADX WARN: Code duplicated, block: B:315:0x04f5 */
            /* JADX WARN: Code duplicated, block: B:316:0x0500 */
            /* JADX WARN: Code duplicated, block: B:318:0x0506 */
            /* JADX WARN: Code duplicated, block: B:320:0x050c */
            /* JADX WARN: Code duplicated, block: B:323:0x0515 */
            /* JADX WARN: Code duplicated, block: B:325:0x051b */
            /* JADX WARN: Code duplicated, block: B:327:0x0521 */
            /* JADX WARN: Code duplicated, block: B:330:0x052a */
            /* JADX WARN: Code duplicated, block: B:332:0x0530 */
            /* JADX WARN: Code duplicated, block: B:446:0x03cc */
            /* JADX WARN: Code duplicated, block: B:454:0x041c */
            /* JADX WARN: Code duplicated, block: B:455:0x047a */
            /* JADX WARN: Code duplicated, block: B:456:0x048f */
            /* JADX WARN: Code duplicated, block: B:457:0x0546 */
            /* JADX WARN: Code duplicated, block: B:458:0x04b6 */
            /* JADX WARN: Code duplicated, block: B:459:0x050f */
            /* JADX WARN: Code duplicated, block: B:460:0x0524 */
            /* JADX WARN: Code duplicated, block: B:461:0x053e */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r1v10 */
            /* JADX WARN: Type inference failed for: r1v11 */
            /* JADX WARN: Type inference failed for: r1v12 */
            /* JADX WARN: Type inference failed for: r1v49, types: [java.util.ArrayList] */
            /* JADX WARN: Type inference failed for: r1v53 */
            /* JADX WARN: Type inference failed for: r1v54 */
            /* JADX WARN: Type inference failed for: r1v55 */
            /* JADX WARN: Type inference failed for: r1v56 */
            /* JADX WARN: Type inference failed for: r1v7, types: [java.util.ArrayList] */
            /* JADX WARN: Type inference failed for: r1v8, types: [java.lang.Object] */
            /* JADX WARN: Type inference failed for: r1v9 */
            /* JADX WARN: Type inference failed for: r21v0 */
            public final Object invoke() throws JSONException {
                JSONObject jSONObject3;
                JSONObject jSONObject4;
                JSONException e;
                String str3;
                i02 i02Var;
                String str4;
                JSONArray jSONArray2;
                int length;
                String str5;
                int i5;
                JSONException e2;
                JSONArray jSONArray3;
                int i6;
                int i7;
                String str6;
                ?? r1;
                String str7;
                JSONObject jSONObject5;
                ql qlVar;
                ?? r21;
                Object obj;
                String string;
                Object jSONObject6;
                Object jSONArray4;
                Object obj2;
                String string2;
                Object jSONObject7;
                Object jSONArray5;
                String string3;
                String str8;
                String string4;
                JSONObject jSONObject8;
                JSONObject jSONObject9;
                boolean zBooleanValue;
                boolean z;
                Boolean boolValueOf;
                Boolean bool;
                int i8 = i4;
                i02 i02Var2 = this.y;
                switch (i8) {
                    case NotificationsService.SUCCESS_CODE /* 0 */:
                        rn7 rn7Var = new rn7(i02Var2.b, i02Var2.d, i02Var2.e, i02Var2.c, (JSONObject) ((ko8) i02Var2.a).y, i02Var2.i, i02Var2.j);
                        if (i02Var2.c()) {
                            rn7Var.i = vn7.A;
                        }
                        return rn7Var;
                    case NotificationsService.ERROR_CODE /* 1 */:
                        JSONObject jSONObject10 = i02Var2.h;
                        if (jSONObject10 == null) {
                            jSONObject10 = new JSONObject();
                        }
                        if (jSONObject10.has("assetRequestHeaders")) {
                            if (JSONObject.class.equals(String.class)) {
                                Object string5 = jSONObject10.getString("assetRequestHeaders");
                                if (string5 != null) {
                                    jSONObject3 = (JSONObject) string5;
                                } else {
                                    of7.p("null cannot be cast to non-null type org.json.JSONObject");
                                }
                            } else if (JSONObject.class.equals(Double.class)) {
                                jSONObject3 = (JSONObject) Double.valueOf(jSONObject10.getDouble("assetRequestHeaders"));
                            } else if (JSONObject.class.equals(Integer.class)) {
                                jSONObject3 = (JSONObject) Integer.valueOf(jSONObject10.getInt("assetRequestHeaders"));
                            } else if (JSONObject.class.equals(Long.class)) {
                                jSONObject3 = (JSONObject) Long.valueOf(jSONObject10.getLong("assetRequestHeaders"));
                            } else if (JSONObject.class.equals(Boolean.class)) {
                                jSONObject3 = (JSONObject) Boolean.valueOf(jSONObject10.getBoolean("assetRequestHeaders"));
                            } else if (JSONObject.class.equals(JSONArray.class)) {
                                Object jSONArray6 = jSONObject10.getJSONArray("assetRequestHeaders");
                                if (jSONArray6 != null) {
                                    jSONObject3 = (JSONObject) jSONArray6;
                                } else {
                                    of7.p("null cannot be cast to non-null type org.json.JSONObject");
                                }
                            } else if (JSONObject.class.equals(JSONObject.class)) {
                                jSONObject3 = jSONObject10.getJSONObject("assetRequestHeaders");
                                if (jSONObject3 == null) {
                                    of7.p("null cannot be cast to non-null type org.json.JSONObject");
                                }
                            } else {
                                Object obj3 = jSONObject10.get("assetRequestHeaders");
                                if (obj3 != null) {
                                    jSONObject3 = (JSONObject) obj3;
                                } else {
                                    of7.p("null cannot be cast to non-null type org.json.JSONObject");
                                }
                            }
                            return null;
                        }
                        jSONObject3 = null;
                        if (jSONObject3 == null) {
                            return er1.x;
                        }
                        Iterator<String> itKeys = jSONObject3.keys();
                        itKeys.getClass();
                        dj6 dj6VarN = ij6.N(itKeys);
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        for (Object obj4 : (rq0) dj6VarN) {
                            String str9 = (String) obj4;
                            if (JSONObject.class.equals(String.class)) {
                                Object string6 = jSONObject3.getString(str9);
                                if (string6 == null) {
                                    of7.p("null cannot be cast to non-null type org.json.JSONObject");
                                    return null;
                                }
                                jSONObject4 = (JSONObject) string6;
                                linkedHashMap.put(obj4, jSONObject4);
                            } else {
                                if (JSONObject.class.equals(Double.class)) {
                                    jSONObject4 = (JSONObject) Double.valueOf(jSONObject3.getDouble(str9));
                                } else if (JSONObject.class.equals(Integer.class)) {
                                    jSONObject4 = (JSONObject) Integer.valueOf(jSONObject3.getInt(str9));
                                } else if (JSONObject.class.equals(Long.class)) {
                                    jSONObject4 = (JSONObject) Long.valueOf(jSONObject3.getLong(str9));
                                } else if (JSONObject.class.equals(Boolean.class)) {
                                    jSONObject4 = (JSONObject) Boolean.valueOf(jSONObject3.getBoolean(str9));
                                } else if (JSONObject.class.equals(JSONArray.class)) {
                                    Object jSONArray7 = jSONObject3.getJSONArray(str9);
                                    if (jSONArray7 == null) {
                                        of7.p("null cannot be cast to non-null type org.json.JSONObject");
                                        return null;
                                    }
                                    jSONObject4 = (JSONObject) jSONArray7;
                                } else if (JSONObject.class.equals(JSONObject.class)) {
                                    jSONObject4 = jSONObject3.getJSONObject(str9);
                                    if (jSONObject4 == null) {
                                        of7.p("null cannot be cast to non-null type org.json.JSONObject");
                                        return null;
                                    }
                                } else {
                                    Object obj5 = jSONObject3.get(str9);
                                    if (obj5 == null) {
                                        of7.p("null cannot be cast to non-null type org.json.JSONObject");
                                        return null;
                                    }
                                    jSONObject4 = (JSONObject) obj5;
                                }
                                linkedHashMap.put(obj4, jSONObject4);
                            }
                        }
                        return linkedHashMap;
                    case 2:
                        z47 z47Var = i02Var2.l;
                        String str10 = i02.o;
                        String str11 = "fileExtension";
                        ?? arrayList = new ArrayList();
                        try {
                            str3 = str10;
                            try {
                                JSONObject jSONObject11 = i02Var2.f;
                                i02Var = i02Var2;
                                try {
                                    String string7 = jSONObject11.getString("key");
                                    try {
                                        if (jSONObject11.has("fileExtension")) {
                                            if (String.class.equals(String.class)) {
                                                string3 = jSONObject11.getString("fileExtension");
                                                if (string3 == null) {
                                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                                }
                                            } else if (String.class.equals(Double.class)) {
                                                string3 = (String) Double.valueOf(jSONObject11.getDouble("fileExtension"));
                                            } else if (String.class.equals(Integer.class)) {
                                                string3 = (String) Integer.valueOf(jSONObject11.getInt("fileExtension"));
                                            } else if (String.class.equals(Long.class)) {
                                                string3 = (String) Long.valueOf(jSONObject11.getLong("fileExtension"));
                                            } else if (String.class.equals(Boolean.class)) {
                                                string3 = (String) Boolean.valueOf(jSONObject11.getBoolean("fileExtension"));
                                            } else if (String.class.equals(JSONArray.class)) {
                                                Object jSONArray8 = jSONObject11.getJSONArray("fileExtension");
                                                if (jSONArray8 == null) {
                                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                                }
                                                string3 = (String) jSONArray8;
                                            } else if (String.class.equals(JSONObject.class)) {
                                                Object jSONObject12 = jSONObject11.getJSONObject("fileExtension");
                                                if (jSONObject12 == null) {
                                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                                }
                                                string3 = (String) jSONObject12;
                                            } else {
                                                Object obj6 = jSONObject11.get("fileExtension");
                                                if (obj6 == null) {
                                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                                }
                                                string3 = (String) obj6;
                                            }
                                            str8 = string3;
                                        } else {
                                            str8 = null;
                                        }
                                        ql qlVar2 = new ql(string7, str8);
                                        qlVar2.d = Uri.parse(jSONObject11.getString("url"));
                                        qlVar2.f = (JSONObject) ((Map) z47Var.getValue()).get(jSONObject11.getString("key"));
                                        qlVar2.m = true;
                                        qlVar2.n = "app.bundle";
                                        if (!jSONObject11.has("hash")) {
                                            string4 = null;
                                        } else if (String.class.equals(String.class)) {
                                            string4 = jSONObject11.getString("hash");
                                            if (string4 == null) {
                                                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                            }
                                        } else if (String.class.equals(Double.class)) {
                                            string4 = (String) Double.valueOf(jSONObject11.getDouble("hash"));
                                        } else if (String.class.equals(Integer.class)) {
                                            string4 = (String) Integer.valueOf(jSONObject11.getInt("hash"));
                                        } else if (String.class.equals(Long.class)) {
                                            string4 = (String) Long.valueOf(jSONObject11.getLong("hash"));
                                        } else if (String.class.equals(Boolean.class)) {
                                            string4 = (String) Boolean.valueOf(jSONObject11.getBoolean("hash"));
                                        } else if (String.class.equals(JSONArray.class)) {
                                            Object jSONArray9 = jSONObject11.getJSONArray("hash");
                                            if (jSONArray9 == null) {
                                                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                            }
                                            string4 = (String) jSONArray9;
                                        } else if (String.class.equals(JSONObject.class)) {
                                            Object jSONObject13 = jSONObject11.getJSONObject("hash");
                                            if (jSONObject13 == null) {
                                                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                            }
                                            string4 = (String) jSONObject13;
                                        } else {
                                            Object obj7 = jSONObject11.get("hash");
                                            if (obj7 == null) {
                                                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                            }
                                            string4 = (String) obj7;
                                        }
                                        qlVar2.k = string4;
                                        arrayList.add(qlVar2);
                                        str4 = str3;
                                    } catch (JSONException e3) {
                                        e = e3;
                                        str4 = str3;
                                        Log.e(str4, "Could not read launch asset from manifest", e);
                                    }
                                } catch (JSONException e4) {
                                    e = e4;
                                    str11 = "fileExtension";
                                }
                            } catch (JSONException e5) {
                                e = e5;
                                i02Var = i02Var2;
                                str4 = str3;
                                Log.e(str4, "Could not read launch asset from manifest", e);
                                jSONArray2 = i02Var.g;
                                if (jSONArray2 != null) {
                                    length = jSONArray2.length();
                                    str5 = str4;
                                    i5 = 0;
                                    arrayList = arrayList;
                                    while (i5 < length) {
                                        try {
                                            jSONObject5 = jSONArray2.getJSONObject(i5);
                                            jSONArray3 = jSONArray2;
                                            try {
                                                i6 = i5;
                                                try {
                                                    r21 = arrayList;
                                                    i7 = length;
                                                    str6 = str11;
                                                    try {
                                                        qlVar = new ql(jSONObject5.getString("key"), jSONObject5.getString(str6));
                                                        qlVar.d = Uri.parse(jSONObject5.getString("url"));
                                                        qlVar.f = (JSONObject) ((Map) z47Var.getValue()).get(jSONObject5.getString("key"));
                                                        try {
                                                            if (!jSONObject5.has("embeddedAssetFilename")) {
                                                                string = null;
                                                            } else if (String.class.equals(String.class)) {
                                                                string = jSONObject5.getString("embeddedAssetFilename");
                                                                if (string != null) {
                                                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                                                }
                                                            } else if (String.class.equals(Double.class)) {
                                                                string = (String) Double.valueOf(jSONObject5.getDouble("embeddedAssetFilename"));
                                                            } else if (String.class.equals(Integer.class)) {
                                                                string = (String) Integer.valueOf(jSONObject5.getInt("embeddedAssetFilename"));
                                                            } else if (String.class.equals(Long.class)) {
                                                                string = (String) Long.valueOf(jSONObject5.getLong("embeddedAssetFilename"));
                                                            } else if (String.class.equals(Boolean.class)) {
                                                                string = (String) Boolean.valueOf(jSONObject5.getBoolean("embeddedAssetFilename"));
                                                            } else if (String.class.equals(JSONArray.class)) {
                                                                jSONArray4 = jSONObject5.getJSONArray("embeddedAssetFilename");
                                                                if (jSONArray4 != null) {
                                                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                                                }
                                                                string = (String) jSONArray4;
                                                            } else if (String.class.equals(JSONObject.class)) {
                                                                jSONObject6 = jSONObject5.getJSONObject("embeddedAssetFilename");
                                                                if (jSONObject6 != null) {
                                                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                                                }
                                                                string = (String) jSONObject6;
                                                            } else {
                                                                obj = jSONObject5.get("embeddedAssetFilename");
                                                                if (obj != null) {
                                                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                                                }
                                                                string = (String) obj;
                                                            }
                                                            qlVar.n = string;
                                                            if (!jSONObject5.has("hash")) {
                                                                string2 = null;
                                                            } else if (String.class.equals(String.class)) {
                                                                string2 = jSONObject5.getString("hash");
                                                                if (string2 != null) {
                                                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                                                }
                                                            } else if (String.class.equals(Double.class)) {
                                                                string2 = (String) Double.valueOf(jSONObject5.getDouble("hash"));
                                                            } else if (String.class.equals(Integer.class)) {
                                                                string2 = (String) Integer.valueOf(jSONObject5.getInt("hash"));
                                                            } else if (String.class.equals(Long.class)) {
                                                                string2 = (String) Long.valueOf(jSONObject5.getLong("hash"));
                                                            } else if (String.class.equals(Boolean.class)) {
                                                                string2 = (String) Boolean.valueOf(jSONObject5.getBoolean("hash"));
                                                            } else if (String.class.equals(JSONArray.class)) {
                                                                jSONArray5 = jSONObject5.getJSONArray("hash");
                                                                if (jSONArray5 != null) {
                                                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                                                }
                                                                string2 = (String) jSONArray5;
                                                            } else if (String.class.equals(JSONObject.class)) {
                                                                jSONObject7 = jSONObject5.getJSONObject("hash");
                                                                if (jSONObject7 != null) {
                                                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                                                }
                                                                string2 = (String) jSONObject7;
                                                            } else {
                                                                obj2 = jSONObject5.get("hash");
                                                                if (obj2 != null) {
                                                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                                                }
                                                                string2 = (String) obj2;
                                                            }
                                                            qlVar.k = string2;
                                                            r1 = r21;
                                                            r1.add(qlVar);
                                                            str7 = str5;
                                                        } catch (JSONException e112) {
                                                            e2 = e112;
                                                            r1 = "embeddedAssetFilename";
                                                            str7 = str5;
                                                            Log.e(str7, "Could not read asset from manifest", e2);
                                                        }
                                                    } catch (JSONException e113) {
                                                        e2 = e113;
                                                        r1 = r21;
                                                    }
                                                } catch (JSONException e114) {
                                                    e2 = e114;
                                                    i7 = length;
                                                    str6 = str11;
                                                    r1 = arrayList;
                                                    str7 = str5;
                                                    Log.e(str7, "Could not read asset from manifest", e2);
                                                    str5 = str7;
                                                    str11 = str6;
                                                    jSONArray2 = jSONArray3;
                                                    length = i7;
                                                    i5 = i6 + 1;
                                                    arrayList = r1;
                                                }
                                            } catch (JSONException e115) {
                                                e2 = e115;
                                                i6 = i5;
                                                i7 = length;
                                                str6 = str11;
                                                r1 = arrayList;
                                                str7 = str5;
                                                Log.e(str7, "Could not read asset from manifest", e2);
                                                str5 = str7;
                                                str11 = str6;
                                                jSONArray2 = jSONArray3;
                                                length = i7;
                                                i5 = i6 + 1;
                                                arrayList = r1;
                                            }
                                        } catch (JSONException e116) {
                                            e2 = e116;
                                            jSONArray3 = jSONArray2;
                                        }
                                        str5 = str7;
                                        str11 = str6;
                                        jSONArray2 = jSONArray3;
                                        length = i7;
                                        i5 = i6 + 1;
                                        arrayList = r1;
                                    }
                                }
                                return arrayList;
                            }
                        } catch (JSONException e11) {
                            e = e11;
                            str3 = str10;
                        }
                        jSONArray2 = i02Var.g;
                        if (jSONArray2 != null && jSONArray2.length() > 0) {
                            length = jSONArray2.length();
                            str5 = str4;
                            i5 = 0;
                            arrayList = arrayList;
                            while (i5 < length) {
                                try {
                                    jSONObject5 = jSONArray2.getJSONObject(i5);
                                    jSONArray3 = jSONArray2;
                                    try {
                                        i6 = i5;
                                        try {
                                            r21 = arrayList;
                                            i7 = length;
                                            str6 = str11;
                                            try {
                                                qlVar = new ql(jSONObject5.getString("key"), jSONObject5.getString(str6));
                                                qlVar.d = Uri.parse(jSONObject5.getString("url"));
                                                qlVar.f = (JSONObject) ((Map) z47Var.getValue()).get(jSONObject5.getString("key"));
                                                try {
                                                    if (!jSONObject5.has("embeddedAssetFilename")) {
                                                        string = null;
                                                    } else if (String.class.equals(String.class)) {
                                                        string = jSONObject5.getString("embeddedAssetFilename");
                                                        if (string != null) {
                                                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                                        }
                                                    } else if (String.class.equals(Double.class)) {
                                                        string = (String) Double.valueOf(jSONObject5.getDouble("embeddedAssetFilename"));
                                                    } else if (String.class.equals(Integer.class)) {
                                                        string = (String) Integer.valueOf(jSONObject5.getInt("embeddedAssetFilename"));
                                                    } else if (String.class.equals(Long.class)) {
                                                        string = (String) Long.valueOf(jSONObject5.getLong("embeddedAssetFilename"));
                                                    } else if (String.class.equals(Boolean.class)) {
                                                        string = (String) Boolean.valueOf(jSONObject5.getBoolean("embeddedAssetFilename"));
                                                    } else if (String.class.equals(JSONArray.class)) {
                                                        jSONArray4 = jSONObject5.getJSONArray("embeddedAssetFilename");
                                                        if (jSONArray4 != null) {
                                                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                                        }
                                                        string = (String) jSONArray4;
                                                    } else if (String.class.equals(JSONObject.class)) {
                                                        jSONObject6 = jSONObject5.getJSONObject("embeddedAssetFilename");
                                                        if (jSONObject6 != null) {
                                                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                                        }
                                                        string = (String) jSONObject6;
                                                    } else {
                                                        obj = jSONObject5.get("embeddedAssetFilename");
                                                        if (obj != null) {
                                                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                                        }
                                                        string = (String) obj;
                                                    }
                                                    qlVar.n = string;
                                                    if (!jSONObject5.has("hash")) {
                                                        string2 = null;
                                                    } else if (String.class.equals(String.class)) {
                                                        string2 = jSONObject5.getString("hash");
                                                        if (string2 != null) {
                                                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                                        }
                                                    } else if (String.class.equals(Double.class)) {
                                                        string2 = (String) Double.valueOf(jSONObject5.getDouble("hash"));
                                                    } else if (String.class.equals(Integer.class)) {
                                                        string2 = (String) Integer.valueOf(jSONObject5.getInt("hash"));
                                                    } else if (String.class.equals(Long.class)) {
                                                        string2 = (String) Long.valueOf(jSONObject5.getLong("hash"));
                                                    } else if (String.class.equals(Boolean.class)) {
                                                        string2 = (String) Boolean.valueOf(jSONObject5.getBoolean("hash"));
                                                    } else if (String.class.equals(JSONArray.class)) {
                                                        jSONArray5 = jSONObject5.getJSONArray("hash");
                                                        if (jSONArray5 != null) {
                                                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                                        }
                                                        string2 = (String) jSONArray5;
                                                    } else if (String.class.equals(JSONObject.class)) {
                                                        jSONObject7 = jSONObject5.getJSONObject("hash");
                                                        if (jSONObject7 != null) {
                                                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                                        }
                                                        string2 = (String) jSONObject7;
                                                    } else {
                                                        obj2 = jSONObject5.get("hash");
                                                        if (obj2 != null) {
                                                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                                        }
                                                        string2 = (String) obj2;
                                                    }
                                                    qlVar.k = string2;
                                                    r1 = r21;
                                                    r1.add(qlVar);
                                                    str7 = str5;
                                                } catch (JSONException e117) {
                                                    e2 = e117;
                                                    r1 = "embeddedAssetFilename";
                                                    str7 = str5;
                                                    Log.e(str7, "Could not read asset from manifest", e2);
                                                }
                                            } catch (JSONException e118) {
                                                e2 = e118;
                                                r1 = r21;
                                            }
                                        } catch (JSONException e119) {
                                            e2 = e119;
                                            i7 = length;
                                            str6 = str11;
                                            r1 = arrayList;
                                            str7 = str5;
                                            Log.e(str7, "Could not read asset from manifest", e2);
                                            str5 = str7;
                                            str11 = str6;
                                            jSONArray2 = jSONArray3;
                                            length = i7;
                                            i5 = i6 + 1;
                                            arrayList = r1;
                                        }
                                    } catch (JSONException e1110) {
                                        e2 = e1110;
                                        i6 = i5;
                                        i7 = length;
                                        str6 = str11;
                                        r1 = arrayList;
                                        str7 = str5;
                                        Log.e(str7, "Could not read asset from manifest", e2);
                                        str5 = str7;
                                        str11 = str6;
                                        jSONArray2 = jSONArray3;
                                        length = i7;
                                        i5 = i6 + 1;
                                        arrayList = r1;
                                    }
                                } catch (JSONException e1111) {
                                    e2 = e1111;
                                    jSONArray3 = jSONArray2;
                                }
                                str5 = str7;
                                str11 = str6;
                                jSONArray2 = jSONArray3;
                                length = i7;
                                i5 = i6 + 1;
                                arrayList = r1;
                            }
                        }
                        return arrayList;
                    default:
                        JSONObject jSONObjectJ1 = i02Var2.a.j1();
                        if (jSONObjectJ1 == null || !jSONObjectJ1.has("expoGo")) {
                            jSONObject8 = null;
                        } else if (JSONObject.class.equals(String.class)) {
                            Object string8 = jSONObjectJ1.getString("expoGo");
                            if (string8 == null) {
                                of7.p("null cannot be cast to non-null type org.json.JSONObject");
                                return null;
                            }
                            jSONObject8 = (JSONObject) string8;
                        } else if (JSONObject.class.equals(Double.class)) {
                            jSONObject8 = (JSONObject) Double.valueOf(jSONObjectJ1.getDouble("expoGo"));
                        } else if (JSONObject.class.equals(Integer.class)) {
                            jSONObject8 = (JSONObject) Integer.valueOf(jSONObjectJ1.getInt("expoGo"));
                        } else if (JSONObject.class.equals(Long.class)) {
                            jSONObject8 = (JSONObject) Long.valueOf(jSONObjectJ1.getLong("expoGo"));
                        } else if (JSONObject.class.equals(Boolean.class)) {
                            jSONObject8 = (JSONObject) Boolean.valueOf(jSONObjectJ1.getBoolean("expoGo"));
                        } else if (JSONObject.class.equals(JSONArray.class)) {
                            Object jSONArray10 = jSONObjectJ1.getJSONArray("expoGo");
                            if (jSONArray10 == null) {
                                of7.p("null cannot be cast to non-null type org.json.JSONObject");
                                return null;
                            }
                            jSONObject8 = (JSONObject) jSONArray10;
                        } else if (JSONObject.class.equals(JSONObject.class)) {
                            jSONObject8 = jSONObjectJ1.getJSONObject("expoGo");
                            if (jSONObject8 == null) {
                                of7.p("null cannot be cast to non-null type org.json.JSONObject");
                                return null;
                            }
                        } else {
                            Object obj8 = jSONObjectJ1.get("expoGo");
                            if (obj8 == null) {
                                of7.p("null cannot be cast to non-null type org.json.JSONObject");
                                return null;
                            }
                            jSONObject8 = (JSONObject) obj8;
                        }
                        if (jSONObject8 == null) {
                            z = false;
                        } else {
                            try {
                                if (jSONObject8.has("developer")) {
                                    if (!jSONObject8.has("packagerOpts")) {
                                        jSONObject9 = null;
                                    } else if (JSONObject.class.equals(String.class)) {
                                        Object string9 = jSONObject8.getString("packagerOpts");
                                        if (string9 == null) {
                                            throw new NullPointerException("null cannot be cast to non-null type org.json.JSONObject");
                                        }
                                        jSONObject9 = (JSONObject) string9;
                                    } else if (JSONObject.class.equals(Double.class)) {
                                        jSONObject9 = (JSONObject) Double.valueOf(jSONObject8.getDouble("packagerOpts"));
                                    } else if (JSONObject.class.equals(Integer.class)) {
                                        jSONObject9 = (JSONObject) Integer.valueOf(jSONObject8.getInt("packagerOpts"));
                                    } else if (JSONObject.class.equals(Long.class)) {
                                        jSONObject9 = (JSONObject) Long.valueOf(jSONObject8.getLong("packagerOpts"));
                                    } else if (JSONObject.class.equals(Boolean.class)) {
                                        jSONObject9 = (JSONObject) Boolean.valueOf(jSONObject8.getBoolean("packagerOpts"));
                                    } else if (JSONObject.class.equals(JSONArray.class)) {
                                        Object jSONArray11 = jSONObject8.getJSONArray("packagerOpts");
                                        if (jSONArray11 == null) {
                                            throw new NullPointerException("null cannot be cast to non-null type org.json.JSONObject");
                                        }
                                        jSONObject9 = (JSONObject) jSONArray11;
                                    } else if (JSONObject.class.equals(JSONObject.class)) {
                                        jSONObject9 = jSONObject8.getJSONObject("packagerOpts");
                                        if (jSONObject9 == null) {
                                            throw new NullPointerException("null cannot be cast to non-null type org.json.JSONObject");
                                        }
                                    } else {
                                        Object obj9 = jSONObject8.get("packagerOpts");
                                        if (obj9 == null) {
                                            throw new NullPointerException("null cannot be cast to non-null type org.json.JSONObject");
                                        }
                                        jSONObject9 = (JSONObject) obj9;
                                    }
                                    if (jSONObject9 == null) {
                                        zBooleanValue = false;
                                    } else {
                                        if (jSONObject9.has("dev")) {
                                            if (Boolean.class.equals(String.class)) {
                                                Object string10 = jSONObject9.getString("dev");
                                                if (string10 == null) {
                                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                                                }
                                                boolValueOf = (Boolean) string10;
                                            } else if (Boolean.class.equals(Double.class)) {
                                                boolValueOf = (Boolean) Double.valueOf(jSONObject9.getDouble("dev"));
                                            } else if (Boolean.class.equals(Integer.class)) {
                                                boolValueOf = (Boolean) Integer.valueOf(jSONObject9.getInt("dev"));
                                            } else if (Boolean.class.equals(Long.class)) {
                                                boolValueOf = (Boolean) Long.valueOf(jSONObject9.getLong("dev"));
                                            } else if (Boolean.class.equals(Boolean.class)) {
                                                boolValueOf = Boolean.valueOf(jSONObject9.getBoolean("dev"));
                                            } else if (Boolean.class.equals(JSONArray.class)) {
                                                Object jSONArray12 = jSONObject9.getJSONArray("dev");
                                                if (jSONArray12 == null) {
                                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                                                }
                                                boolValueOf = (Boolean) jSONArray12;
                                            } else if (Boolean.class.equals(JSONObject.class)) {
                                                Object jSONObject14 = jSONObject9.getJSONObject("dev");
                                                if (jSONObject14 == null) {
                                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                                                }
                                                boolValueOf = (Boolean) jSONObject14;
                                            } else {
                                                Object obj10 = jSONObject9.get("dev");
                                                if (obj10 == null) {
                                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                                                }
                                                boolValueOf = (Boolean) obj10;
                                            }
                                            bool = boolValueOf;
                                        } else {
                                            bool = null;
                                        }
                                        if (bool != null) {
                                            zBooleanValue = bool.booleanValue();
                                        } else {
                                            zBooleanValue = false;
                                        }
                                    }
                                    if (zBooleanValue) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                } else {
                                    z = false;
                                }
                            } catch (JSONException unused) {
                            }
                        }
                        return Boolean.valueOf(z);
                }
            }
        });
    }

    public final ko8 a() {
        return this.a;
    }

    public final List b() {
        return (List) this.m.getValue();
    }

    public final boolean c() {
        return ((Boolean) this.n.getValue()).booleanValue();
    }

    public final rn7 d() {
        return (rn7) this.k.getValue();
    }
}
